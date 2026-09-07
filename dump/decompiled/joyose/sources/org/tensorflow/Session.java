package org.tensorflow;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class Session implements AutoCloseable {
    private final Graph graph;
    private final Graph.Reference graphRef;
    private long nativeHandle;
    private final Object nativeHandleLock;
    private int numActiveRuns;

    public static final class Run {
        public byte[] metadata;
        public List<Tensor<?>> outputs;
    }

    public final class Runner {
        private ArrayList<Output<?>> inputs = new ArrayList<>();
        private ArrayList<Tensor<?>> inputTensors = new ArrayList<>();
        private ArrayList<Output<?>> outputs = new ArrayList<>();
        private ArrayList<Operation> targets = new ArrayList<>();
        private byte[] runOptions = null;

        private class Reference implements AutoCloseable {
            public Reference() {
                synchronized (Session.this.nativeHandleLock) {
                    if (Session.this.nativeHandle == 0) {
                        throw new IllegalStateException("run() cannot be called on the Session after close()");
                    }
                    Session.access$304(Session.this);
                }
            }

            @Override // java.lang.AutoCloseable
            public void close() {
                synchronized (Session.this.nativeHandleLock) {
                    if (Session.this.nativeHandle == 0) {
                        return;
                    }
                    if (Session.access$306(Session.this) == 0) {
                        Session.this.nativeHandleLock.notifyAll();
                    }
                }
            }
        }

        public Runner() {
        }

        private Operation operationByName(String str) {
            Operation operation = Session.this.graph.operation(str);
            if (operation != null) {
                return operation;
            }
            throw new IllegalArgumentException("No Operation named [" + str + "] in the Graph");
        }

        private Output<?> parseOutput(String str) {
            int iLastIndexOf = str.lastIndexOf(58);
            if (iLastIndexOf == -1 || iLastIndexOf == str.length() - 1) {
                return new Output<>(operationByName(str), 0);
            }
            try {
                return new Output<>(operationByName(str.substring(0, iLastIndexOf)), Integer.parseInt(str.substring(iLastIndexOf + 1)));
            } catch (NumberFormatException unused) {
                return new Output<>(operationByName(str), 0);
            }
        }

        private Run runHelper(boolean z2) throws Exception {
            long[] jArr = new long[this.inputTensors.size()];
            long[] jArr2 = new long[this.inputs.size()];
            int[] iArr = new int[this.inputs.size()];
            long[] jArr3 = new long[this.outputs.size()];
            int[] iArr2 = new int[this.outputs.size()];
            long[] jArr4 = new long[this.targets.size()];
            int size = this.outputs.size();
            long[] jArr5 = new long[size];
            Iterator<Tensor<?>> it = this.inputTensors.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                jArr[i2] = it.next().getNativeHandle();
                i2++;
            }
            int i3 = 0;
            for (Output<?> output : this.inputs) {
                jArr2[i3] = output.op().getUnsafeNativeHandle();
                iArr[i3] = output.index();
                i3++;
            }
            int i4 = 0;
            for (Output<?> output2 : this.outputs) {
                jArr3[i4] = output2.op().getUnsafeNativeHandle();
                iArr2[i4] = output2.index();
                i4++;
            }
            Iterator<Operation> it2 = this.targets.iterator();
            int i5 = 0;
            while (it2.hasNext()) {
                jArr4[i5] = it2.next().getUnsafeNativeHandle();
                i5++;
            }
            Reference reference = new Reference();
            try {
                byte[] bArrRun = Session.run(Session.this.nativeHandle, this.runOptions, jArr, jArr2, iArr, jArr3, iArr2, jArr4, z2, jArr5);
                reference.close();
                ArrayList arrayList = new ArrayList();
                for (int i6 = 0; i6 < size; i6++) {
                    try {
                        arrayList.add(Tensor.fromHandle(jArr5[i6]));
                    } catch (Exception e2) {
                        Iterator it3 = arrayList.iterator();
                        while (it3.hasNext()) {
                            ((Tensor) it3.next()).close();
                        }
                        arrayList.clear();
                        throw e2;
                    }
                }
                Run run = new Run();
                run.outputs = arrayList;
                run.metadata = bArrRun;
                return run;
            } catch (Throwable th) {
                reference.close();
                throw th;
            }
        }

        public Runner addTarget(String str) {
            Operation operationOperationByName = operationByName(str);
            if (operationOperationByName != null) {
                this.targets.add(operationOperationByName);
            }
            return this;
        }

        public Runner feed(String str, Tensor<?> tensor) {
            return feed(parseOutput(str), tensor);
        }

        public Runner fetch(String str) {
            return fetch(parseOutput(str));
        }

        public List<Tensor<?>> run() {
            return runHelper(false).outputs;
        }

        public Run runAndFetchMetadata() {
            return runHelper(true);
        }

        public Runner setOptions(byte[] bArr) {
            this.runOptions = bArr;
            return this;
        }

        public Runner feed(String str, int i2, Tensor<?> tensor) {
            Operation operationOperationByName = operationByName(str);
            if (operationOperationByName != null) {
                this.inputs.add(operationOperationByName.output(i2));
                this.inputTensors.add(tensor);
            }
            return this;
        }

        public Runner fetch(String str, int i2) {
            Operation operationOperationByName = operationByName(str);
            if (operationOperationByName != null) {
                this.outputs.add(operationOperationByName.output(i2));
            }
            return this;
        }

        public Runner addTarget(Operation operation) {
            this.targets.add(operation);
            return this;
        }

        public Runner fetch(Output<?> output) {
            this.outputs.add(output);
            return this;
        }

        public Runner feed(Output<?> output, Tensor<?> tensor) {
            this.inputs.add(output);
            this.inputTensors.add(tensor);
            return this;
        }
    }

    public Session(Graph graph) {
        this(graph, (byte[]) null);
    }

    static /* synthetic */ int access$304(Session session) {
        int i2 = session.numActiveRuns + 1;
        session.numActiveRuns = i2;
        return i2;
    }

    static /* synthetic */ int access$306(Session session) {
        int i2 = session.numActiveRuns - 1;
        session.numActiveRuns = i2;
        return i2;
    }

    private static native long allocate(long j2);

    private static native long allocate2(long j2, String str, byte[] bArr);

    private static native void delete(long j2);

    /* JADX INFO: Access modifiers changed from: private */
    public static native byte[] run(long j2, byte[] bArr, long[] jArr, long[] jArr2, int[] iArr, long[] jArr3, int[] iArr2, long[] jArr4, boolean z2, long[] jArr5);

    @Override // java.lang.AutoCloseable
    public void close() {
        this.graphRef.close();
        synchronized (this.nativeHandleLock) {
            if (this.nativeHandle == 0) {
                return;
            }
            while (this.numActiveRuns > 0) {
                try {
                    this.nativeHandleLock.wait();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
            delete(this.nativeHandle);
            this.nativeHandle = 0L;
        }
    }

    public Runner runner() {
        return new Runner();
    }

    public Session(Graph graph, byte[] bArr) {
        this.nativeHandleLock = new Object();
        this.graph = graph;
        Graph.Reference referenceRef = graph.ref();
        try {
            this.nativeHandle = bArr == null ? allocate(referenceRef.nativeHandle()) : allocate2(referenceRef.nativeHandle(), null, bArr);
            this.graphRef = graph.ref();
            referenceRef.close();
        } catch (Throwable th) {
            referenceRef.close();
            throw th;
        }
    }

    Session(Graph graph, long j2) {
        this.nativeHandleLock = new Object();
        this.graph = graph;
        this.nativeHandle = j2;
        this.graphRef = graph.ref();
    }
}
