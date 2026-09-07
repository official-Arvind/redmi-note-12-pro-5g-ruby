package org.tensorflow;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class Graph implements AutoCloseable {
    private long nativeHandle;
    private final Object nativeHandleLock;
    private int refcount;

    private static final class OperationIterator implements Iterator<Operation> {
        private final Graph graph;
        private Operation operation = null;
        private int position = 0;

        OperationIterator(Graph graph) {
            this.graph = graph;
            advance();
        }

        private final void advance() {
            Reference referenceRef = this.graph.ref();
            this.operation = null;
            try {
                long[] jArrNextOperation = Graph.nextOperation(referenceRef.nativeHandle(), this.position);
                if (jArrNextOperation != null) {
                    long j2 = jArrNextOperation[0];
                    if (j2 != 0) {
                        this.operation = new Operation(this.graph, j2);
                        this.position = (int) jArrNextOperation[1];
                    }
                }
            } finally {
                referenceRef.close();
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.operation != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("remove() is unsupported.");
        }

        @Override // java.util.Iterator
        public Operation next() {
            Operation operation = this.operation;
            advance();
            return operation;
        }
    }

    class Reference implements AutoCloseable {
        private boolean active;

        @Override // java.lang.AutoCloseable
        public void close() {
            synchronized (Graph.this.nativeHandleLock) {
                if (this.active) {
                    this.active = false;
                    if (Graph.access$206(Graph.this) == 0) {
                        Graph.this.nativeHandleLock.notifyAll();
                    }
                }
            }
        }

        public long nativeHandle() {
            long j2;
            synchronized (Graph.this.nativeHandleLock) {
                j2 = this.active ? Graph.this.nativeHandle : 0L;
            }
            return j2;
        }

        private Reference() {
            synchronized (Graph.this.nativeHandleLock) {
                boolean z2 = Graph.this.nativeHandle != 0;
                this.active = z2;
                if (!z2) {
                    throw new IllegalStateException("close() has been called on the Graph");
                }
                this.active = true;
                Graph.access$208(Graph.this);
            }
        }
    }

    static {
        TensorFlow.init();
    }

    public Graph() {
        this.nativeHandleLock = new Object();
        this.refcount = 0;
        this.nativeHandle = allocate();
    }

    static /* synthetic */ int access$206(Graph graph) {
        int i2 = graph.refcount - 1;
        graph.refcount = i2;
        return i2;
    }

    static /* synthetic */ int access$208(Graph graph) {
        int i2 = graph.refcount;
        graph.refcount = i2 + 1;
        return i2;
    }

    private static native long allocate();

    private static native void delete(long j2);

    private static native void importGraphDef(long j2, byte[] bArr, String str);

    /* JADX INFO: Access modifiers changed from: private */
    public static native long[] nextOperation(long j2, int i2);

    private static native long operation(long j2, String str);

    private static native byte[] toGraphDef(long j2);

    @Override // java.lang.AutoCloseable
    public void close() {
        synchronized (this.nativeHandleLock) {
            if (this.nativeHandle == 0) {
                return;
            }
            while (this.refcount > 0) {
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

    public void importGraphDef(byte[] bArr) {
        importGraphDef(bArr, "");
    }

    public OperationBuilder opBuilder(String str, String str2) {
        return new OperationBuilder(this, str, str2);
    }

    public Operation operation(String str) {
        synchronized (this.nativeHandleLock) {
            long jOperation = operation(this.nativeHandle, str);
            if (jOperation == 0) {
                return null;
            }
            return new Operation(this, jOperation);
        }
    }

    public Iterator<Operation> operations() {
        return new OperationIterator(this);
    }

    Reference ref() {
        return new Reference();
    }

    public byte[] toGraphDef() {
        byte[] graphDef;
        synchronized (this.nativeHandleLock) {
            graphDef = toGraphDef(this.nativeHandle);
        }
        return graphDef;
    }

    public void importGraphDef(byte[] bArr, String str) {
        if (bArr == null || str == null) {
            throw new IllegalArgumentException("graphDef and prefix cannot be null");
        }
        synchronized (this.nativeHandleLock) {
            importGraphDef(this.nativeHandle, bArr, str);
        }
    }

    Graph(long j2) {
        this.nativeHandleLock = new Object();
        this.refcount = 0;
        this.nativeHandle = j2;
    }
}
