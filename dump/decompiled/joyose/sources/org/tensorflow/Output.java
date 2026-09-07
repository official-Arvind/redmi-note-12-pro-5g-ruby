package org.tensorflow;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class Output<T> implements Operand<T> {
    private final int index;
    private final Operation operation;

    public Output(Operation operation, int i2) {
        this.operation = operation;
        this.index = i2;
    }

    @Override // org.tensorflow.Operand
    public Output<T> asOutput() {
        return this;
    }

    public DataType dataType() {
        return this.operation.dtype(this.index);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Output)) {
            return false;
        }
        Output output = (Output) obj;
        return this.index == output.index && this.operation.equals(output.operation);
    }

    public int hashCode() {
        return Objects.hash(this.operation, Integer.valueOf(this.index));
    }

    public int index() {
        return this.index;
    }

    public Operation op() {
        return this.operation;
    }

    public Shape shape() {
        return new Shape(this.operation.shape(this.index));
    }

    public String toString() {
        return String.format("<%s '%s:%d' shape=%s dtype=%s>", this.operation.type(), this.operation.name(), Integer.valueOf(this.index), shape().toString(), dataType());
    }
}
