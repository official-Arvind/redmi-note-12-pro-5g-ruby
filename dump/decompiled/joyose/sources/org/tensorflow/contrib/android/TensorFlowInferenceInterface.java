package org.tensorflow.contrib.android;

import android.content.res.AssetManager;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.DoubleBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.LongBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.tensorflow.Graph;
import org.tensorflow.Operation;
import org.tensorflow.Session;
import org.tensorflow.Tensor;
import org.tensorflow.TensorFlow;
import org.tensorflow.Tensors;
import org.tensorflow.types.UInt8;

/* JADX INFO: loaded from: classes.dex */
public class TensorFlowInferenceInterface {
    private static final String ASSET_FILE_PREFIX = "file:///android_asset/";
    private static final String TAG = "TensorFlowInferenceInterface";
    private List<String> feedNames = new ArrayList();
    private List<Tensor<?>> feedTensors = new ArrayList();
    private List<String> fetchNames = new ArrayList();
    private List<Tensor<?>> fetchTensors = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Graph f3519g;
    private final String modelName;
    private RunStats runStats;
    private Session.Runner runner;
    private final Session sess;

    private static class TensorId {
        String name;
        int outputIndex;

        private TensorId() {
        }

        public static TensorId parse(String str) {
            TensorId tensorId = new TensorId();
            int iLastIndexOf = str.lastIndexOf(58);
            if (iLastIndexOf < 0) {
                tensorId.outputIndex = 0;
                tensorId.name = str;
                return tensorId;
            }
            try {
                tensorId.outputIndex = Integer.parseInt(str.substring(iLastIndexOf + 1));
                tensorId.name = str.substring(0, iLastIndexOf);
            } catch (NumberFormatException unused) {
                tensorId.outputIndex = 0;
                tensorId.name = str;
            }
            return tensorId;
        }
    }

    public TensorFlowInferenceInterface(AssetManager assetManager, String str) {
        String str2;
        InputStream fileInputStream;
        prepareNativeRuntime();
        this.modelName = str;
        Graph graph = new Graph();
        this.f3519g = graph;
        Session session = new Session(graph);
        this.sess = session;
        this.runner = session.runner();
        boolean zStartsWith = str.startsWith(ASSET_FILE_PREFIX);
        if (zStartsWith) {
            try {
                str2 = str.split(ASSET_FILE_PREFIX)[1];
            } catch (IOException e2) {
                if (zStartsWith) {
                    throw new RuntimeException("Failed to load model from '" + str + "'", e2);
                }
                try {
                    fileInputStream = new FileInputStream(str);
                } catch (IOException unused) {
                    throw new RuntimeException("Failed to load model from '" + str + "'", e2);
                }
            }
        } else {
            str2 = str;
        }
        fileInputStream = assetManager.open(str2);
        try {
            Trace.beginSection("initializeTensorFlow");
            Trace.beginSection("readGraphDef");
            int iAvailable = fileInputStream.available();
            byte[] bArr = new byte[iAvailable];
            int i2 = fileInputStream.read(bArr);
            if (i2 != iAvailable) {
                throw new IOException("read error: read only " + i2 + " of the graph, expected to read " + iAvailable);
            }
            Trace.endSection();
            loadGraph(bArr, this.f3519g);
            fileInputStream.close();
            Log.i(TAG, "Successfully loaded model from '" + str + "'");
            Trace.endSection();
        } catch (IOException e3) {
            throw new RuntimeException("Failed to load model from '" + str + "'", e3);
        }
    }

    private void addFeed(String str, Tensor<?> tensor) {
        TensorId tensorId = TensorId.parse(str);
        this.runner.feed(tensorId.name, tensorId.outputIndex, tensor);
        this.feedNames.add(str);
        this.feedTensors.add(tensor);
    }

    private void closeFeeds() {
        Iterator<Tensor<?>> it = this.feedTensors.iterator();
        while (it.hasNext()) {
            it.next().close();
        }
        this.feedTensors.clear();
        this.feedNames.clear();
    }

    private void closeFetches() {
        Iterator<Tensor<?>> it = this.fetchTensors.iterator();
        while (it.hasNext()) {
            it.next().close();
        }
        this.fetchTensors.clear();
        this.fetchNames.clear();
    }

    private Tensor<?> getTensor(String str) {
        Iterator<String> it = this.fetchNames.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            if (it.next().equals(str)) {
                return this.fetchTensors.get(i2);
            }
            i2++;
        }
        throw new RuntimeException("Node '" + str + "' was not provided to run(), so it cannot be read");
    }

    private void loadGraph(byte[] bArr, Graph graph) throws IOException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Trace.beginSection("importGraphDef");
        try {
            graph.importGraphDef(bArr);
            Trace.endSection();
            Log.i(TAG, "Model load took " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms, TensorFlow version: " + TensorFlow.version());
        } catch (IllegalArgumentException e2) {
            throw new IOException("Not a valid TensorFlow Graph serialization: " + e2.getMessage());
        }
    }

    private void prepareNativeRuntime() {
        Log.i(TAG, "Checking to see if TensorFlow native methods are already loaded");
        try {
            new RunStats();
            Log.i(TAG, "TensorFlow native methods already loaded");
        } catch (UnsatisfiedLinkError unused) {
            Log.i(TAG, "TensorFlow native methods not found, attempting to load via tensorflow_inference");
            try {
                System.loadLibrary("tensorflow_inference");
                Log.i(TAG, "Successfully loaded TensorFlow native methods (RunStats error may be ignored)");
            } catch (UnsatisfiedLinkError unused2) {
                throw new RuntimeException("Native TF methods not found; check that the correct native libraries are present in the APK.");
            }
        }
    }

    public void close() {
        closeFeeds();
        closeFetches();
        this.sess.close();
        this.f3519g.close();
        RunStats runStats = this.runStats;
        if (runStats != null) {
            runStats.close();
        }
        this.runStats = null;
    }

    public void feed(String str, boolean[] zArr, long... jArr) {
        byte[] bArr = new byte[zArr.length];
        for (int i2 = 0; i2 < zArr.length; i2++) {
            bArr[i2] = zArr[i2] ? (byte) 1 : (byte) 0;
        }
        addFeed(str, Tensor.create(Boolean.class, jArr, ByteBuffer.wrap(bArr)));
    }

    public void feedString(String str, byte[] bArr) {
        addFeed(str, Tensors.create(bArr));
    }

    public void fetch(String str, float[] fArr) {
        fetch(str, FloatBuffer.wrap(fArr));
    }

    protected void finalize() throws Throwable {
        try {
            close();
        } finally {
            super.finalize();
        }
    }

    public String getStatString() {
        RunStats runStats = this.runStats;
        return runStats == null ? "" : runStats.summary();
    }

    public Graph graph() {
        return this.f3519g;
    }

    public Operation graphOperation(String str) {
        Operation operation = this.f3519g.operation(str);
        if (operation != null) {
            return operation;
        }
        throw new RuntimeException("Node '" + str + "' does not exist in model '" + this.modelName + "'");
    }

    public void run(String[] strArr) {
        run(strArr, false);
    }

    public void feedString(String str, byte[][] bArr) {
        addFeed(str, Tensors.create(bArr));
    }

    public void fetch(String str, int[] iArr) {
        fetch(str, IntBuffer.wrap(iArr));
    }

    public void run(String[] strArr, boolean z2) {
        closeFetches();
        for (String str : strArr) {
            this.fetchNames.add(str);
            TensorId tensorId = TensorId.parse(str);
            this.runner.fetch(tensorId.name, tensorId.outputIndex);
        }
        try {
            try {
                if (z2) {
                    Session.Run runRunAndFetchMetadata = this.runner.setOptions(RunStats.runOptions()).runAndFetchMetadata();
                    this.fetchTensors = runRunAndFetchMetadata.outputs;
                    if (this.runStats == null) {
                        this.runStats = new RunStats();
                    }
                    this.runStats.add(runRunAndFetchMetadata.metadata);
                } else {
                    this.fetchTensors = this.runner.run();
                }
                closeFeeds();
                this.runner = this.sess.runner();
            } catch (RuntimeException e2) {
                Log.e(TAG, "Failed to run TensorFlow inference with inputs:[" + TextUtils.join(", ", this.feedNames) + "], outputs:[" + TextUtils.join(", ", this.fetchNames) + "]");
                throw e2;
            }
        } catch (Throwable th) {
            closeFeeds();
            this.runner = this.sess.runner();
            throw th;
        }
    }

    public void fetch(String str, long[] jArr) {
        fetch(str, LongBuffer.wrap(jArr));
    }

    public void fetch(String str, double[] dArr) {
        fetch(str, DoubleBuffer.wrap(dArr));
    }

    public void feed(String str, float[] fArr, long... jArr) {
        addFeed(str, Tensor.create(jArr, FloatBuffer.wrap(fArr)));
    }

    public void fetch(String str, byte[] bArr) {
        fetch(str, ByteBuffer.wrap(bArr));
    }

    public void feed(String str, int[] iArr, long... jArr) {
        addFeed(str, Tensor.create(jArr, IntBuffer.wrap(iArr)));
    }

    public void fetch(String str, FloatBuffer floatBuffer) {
        getTensor(str).writeTo(floatBuffer);
    }

    public void feed(String str, long[] jArr, long... jArr2) {
        addFeed(str, Tensor.create(jArr2, LongBuffer.wrap(jArr)));
    }

    public void fetch(String str, IntBuffer intBuffer) {
        getTensor(str).writeTo(intBuffer);
    }

    public void feed(String str, double[] dArr, long... jArr) {
        addFeed(str, Tensor.create(jArr, DoubleBuffer.wrap(dArr)));
    }

    public void fetch(String str, LongBuffer longBuffer) {
        getTensor(str).writeTo(longBuffer);
    }

    public void feed(String str, byte[] bArr, long... jArr) {
        addFeed(str, Tensor.create(UInt8.class, jArr, ByteBuffer.wrap(bArr)));
    }

    public void fetch(String str, DoubleBuffer doubleBuffer) {
        getTensor(str).writeTo(doubleBuffer);
    }

    public void feed(String str, FloatBuffer floatBuffer, long... jArr) {
        addFeed(str, Tensor.create(jArr, floatBuffer));
    }

    public void fetch(String str, ByteBuffer byteBuffer) {
        getTensor(str).writeTo(byteBuffer);
    }

    public void feed(String str, IntBuffer intBuffer, long... jArr) {
        addFeed(str, Tensor.create(jArr, intBuffer));
    }

    public void feed(String str, LongBuffer longBuffer, long... jArr) {
        addFeed(str, Tensor.create(jArr, longBuffer));
    }

    public void feed(String str, DoubleBuffer doubleBuffer, long... jArr) {
        addFeed(str, Tensor.create(jArr, doubleBuffer));
    }

    public void feed(String str, ByteBuffer byteBuffer, long... jArr) {
        addFeed(str, Tensor.create(UInt8.class, jArr, byteBuffer));
    }

    public TensorFlowInferenceInterface(InputStream inputStream) {
        prepareNativeRuntime();
        this.modelName = "";
        Graph graph = new Graph();
        this.f3519g = graph;
        Session session = new Session(graph);
        this.sess = session;
        this.runner = session.runner();
        try {
            Trace.beginSection("initializeTensorFlow");
            Trace.beginSection("readGraphDef");
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(inputStream.available() > 16384 ? inputStream.available() : 16384);
            byte[] bArr = new byte[16384];
            while (true) {
                int i2 = inputStream.read(bArr, 0, 16384);
                if (i2 != -1) {
                    byteArrayOutputStream.write(bArr, 0, i2);
                } else {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    Trace.endSection();
                    loadGraph(byteArray, this.f3519g);
                    Log.i(TAG, "Successfully loaded model from the input stream");
                    Trace.endSection();
                    return;
                }
            }
        } catch (IOException e2) {
            throw new RuntimeException("Failed to load model from the input stream", e2);
        }
    }

    public TensorFlowInferenceInterface(Graph graph) {
        prepareNativeRuntime();
        this.modelName = "";
        this.f3519g = graph;
        Session session = new Session(graph);
        this.sess = session;
        this.runner = session.runner();
    }
}
