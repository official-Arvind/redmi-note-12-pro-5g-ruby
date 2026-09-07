package org.tensorflow;

/* JADX INFO: loaded from: classes.dex */
public final class Operation {
    private final Graph graph;
    private final long unsafeNativeHandle;

    Operation(Graph graph, long j2) {
        this.graph = graph;
        this.unsafeNativeHandle = j2;
    }

    private static native int dtype(long j2, long j3, int i2);

    private static native int inputListLength(long j2, String str);

    private static native String name(long j2);

    private static native int numOutputs(long j2);

    private static native int outputListLength(long j2, String str);

    private static native long[] shape(long j2, long j3, int i2);

    private static native String type(long j2);

    DataType dtype(int i2) {
        Graph.Reference referenceRef = this.graph.ref();
        try {
            return DataType.fromC(dtype(referenceRef.nativeHandle(), this.unsafeNativeHandle, i2));
        } finally {
            referenceRef.close();
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Operation)) {
            return false;
        }
        Operation operation = (Operation) obj;
        Graph graph = this.graph;
        if (graph != operation.graph) {
            return false;
        }
        Graph.Reference referenceRef = graph.ref();
        try {
            return this.unsafeNativeHandle == operation.unsafeNativeHandle;
        } finally {
            referenceRef.close();
        }
    }

    long getUnsafeNativeHandle() {
        return this.unsafeNativeHandle;
    }

    public int hashCode() {
        return Long.valueOf(this.unsafeNativeHandle).hashCode();
    }

    public int inputListLength(String str) {
        Graph.Reference referenceRef = this.graph.ref();
        try {
            return inputListLength(this.unsafeNativeHandle, str);
        } finally {
            referenceRef.close();
        }
    }

    public String name() {
        Graph.Reference referenceRef = this.graph.ref();
        try {
            return name(this.unsafeNativeHandle);
        } finally {
            referenceRef.close();
        }
    }

    public int numOutputs() {
        Graph.Reference referenceRef = this.graph.ref();
        try {
            return numOutputs(this.unsafeNativeHandle);
        } finally {
            referenceRef.close();
        }
    }

    public <T> Output<T> output(int i2) {
        return new Output<>(this, i2);
    }

    public Output<?>[] outputList(int i2, int i3) {
        Output<?>[] outputArr = new Output[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            outputArr[i4] = output(i2 + i4);
        }
        return outputArr;
    }

    public int outputListLength(String str) {
        Graph.Reference referenceRef = this.graph.ref();
        try {
            return outputListLength(this.unsafeNativeHandle, str);
        } finally {
            referenceRef.close();
        }
    }

    long[] shape(int i2) {
        Graph.Reference referenceRef = this.graph.ref();
        try {
            return shape(referenceRef.nativeHandle(), this.unsafeNativeHandle, i2);
        } finally {
            referenceRef.close();
        }
    }

    public String toString() {
        return String.format("<%s '%s'>", type(), name());
    }

    public String type() {
        Graph.Reference referenceRef = this.graph.ref();
        try {
            return type(this.unsafeNativeHandle);
        } finally {
            referenceRef.close();
        }
    }
}
