package org.tensorflow;

import java.lang.reflect.Array;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.DoubleBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.LongBuffer;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class Tensor<T> implements AutoCloseable {
    private static HashMap<Class<?>, DataType> classDataTypes;
    private DataType dtype;
    private long nativeHandle;
    private long[] shapeCopy = null;

    /* JADX INFO: renamed from: org.tensorflow.Tensor$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$tensorflow$DataType;

        static {
            int[] iArr = new int[DataType.values().length];
            $SwitchMap$org$tensorflow$DataType = iArr;
            try {
                iArr[DataType.FLOAT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$tensorflow$DataType[DataType.INT32.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$org$tensorflow$DataType[DataType.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$org$tensorflow$DataType[DataType.INT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$org$tensorflow$DataType[DataType.BOOL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$org$tensorflow$DataType[DataType.UINT8.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$org$tensorflow$DataType[DataType.STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    static {
        HashMap<Class<?>, DataType> map = new HashMap<>();
        classDataTypes = map;
        Class<?> cls = Integer.TYPE;
        DataType dataType = DataType.INT32;
        map.put(cls, dataType);
        classDataTypes.put(Integer.class, dataType);
        HashMap<Class<?>, DataType> map2 = classDataTypes;
        Class<?> cls2 = Long.TYPE;
        DataType dataType2 = DataType.INT64;
        map2.put(cls2, dataType2);
        classDataTypes.put(Long.class, dataType2);
        HashMap<Class<?>, DataType> map3 = classDataTypes;
        Class<?> cls3 = Float.TYPE;
        DataType dataType3 = DataType.FLOAT;
        map3.put(cls3, dataType3);
        classDataTypes.put(Float.class, dataType3);
        HashMap<Class<?>, DataType> map4 = classDataTypes;
        Class<?> cls4 = Double.TYPE;
        DataType dataType4 = DataType.DOUBLE;
        map4.put(cls4, dataType4);
        classDataTypes.put(Double.class, dataType4);
        HashMap<Class<?>, DataType> map5 = classDataTypes;
        Class<?> cls5 = Byte.TYPE;
        DataType dataType5 = DataType.STRING;
        map5.put(cls5, dataType5);
        classDataTypes.put(Byte.class, dataType5);
        HashMap<Class<?>, DataType> map6 = classDataTypes;
        Class<?> cls6 = Boolean.TYPE;
        DataType dataType6 = DataType.BOOL;
        map6.put(cls6, dataType6);
        classDataTypes.put(Boolean.class, dataType6);
        TensorFlow.init();
    }

    private Tensor(DataType dataType) {
        this.dtype = dataType;
    }

    private static native long allocate(int i2, long[] jArr, long j2);

    private static <T> Tensor<T> allocateForBuffer(DataType dataType, long[] jArr, int i2) {
        int iNumElements = numElements(jArr);
        if (dataType != DataType.STRING) {
            if (i2 != iNumElements) {
                throw incompatibleBuffer(i2, jArr);
            }
            i2 = elemByteSize(dataType) * iNumElements;
        }
        Tensor<T> tensor = new Tensor<>(dataType);
        ((Tensor) tensor).shapeCopy = Arrays.copyOf(jArr, jArr.length);
        ((Tensor) tensor).nativeHandle = allocate(((Tensor) tensor).dtype.c(), ((Tensor) tensor).shapeCopy, i2);
        return tensor;
    }

    private static native long allocateNonScalarBytes(long[] jArr, Object[] objArr);

    private static native long allocateScalarBytes(byte[] bArr);

    private static Class<?> baseObjType(Object obj) {
        Class<?> componentType = obj.getClass();
        while (componentType.isArray()) {
            componentType = componentType.getComponentType();
        }
        return componentType;
    }

    private ByteBuffer buffer() {
        return buffer(this.nativeHandle).order(ByteOrder.nativeOrder());
    }

    private static native ByteBuffer buffer(long j2);

    public static <T> Tensor<T> create(Object obj, Class<T> cls) {
        DataType dataTypeFromClass = DataType.fromClass(cls);
        if (objectCompatWithType(obj, dataTypeFromClass)) {
            return (Tensor<T>) create(obj, dataTypeFromClass);
        }
        throw new IllegalArgumentException("DataType of object does not match T (expected " + dataTypeFromClass + ", got " + dataTypeOf(obj) + ")");
    }

    private static DataType dataTypeFromClass(Class<?> cls) {
        DataType dataType = classDataTypes.get(cls);
        if (dataType != null) {
            return dataType;
        }
        throw new IllegalArgumentException("cannot create Tensors of type " + cls.getName());
    }

    private static DataType dataTypeOf(Object obj) {
        return dataTypeFromClass(baseObjType(obj));
    }

    private static native void delete(long j2);

    private static native int dtype(long j2);

    private static int elemByteSize(DataType dataType) {
        switch (AnonymousClass1.$SwitchMap$org$tensorflow$DataType[dataType.ordinal()]) {
            case 1:
            case 2:
                return 4;
            case 3:
            case 4:
                return 8;
            case 5:
            case 6:
                return 1;
            case 7:
                throw new IllegalArgumentException("STRING tensors do not have a fixed element size");
            default:
                throw new IllegalArgumentException("DataType " + dataType + " is not supported yet");
        }
    }

    private static void fillShape(Object obj, int i2, long[] jArr) {
        if (jArr == null || i2 == jArr.length) {
            return;
        }
        int length = Array.getLength(obj);
        if (length == 0) {
            throw new IllegalArgumentException("cannot create Tensors with a 0 dimension");
        }
        long j2 = jArr[i2];
        if (j2 == 0) {
            jArr[i2] = length;
        } else if (j2 != length) {
            throw new IllegalArgumentException(String.format("mismatched lengths (%d and %d) in dimension %d", Long.valueOf(jArr[i2]), Integer.valueOf(length), Integer.valueOf(i2)));
        }
        for (int i3 = 0; i3 < length; i3++) {
            fillShape(Array.get(obj, i3), i2 + 1, jArr);
        }
    }

    static Tensor<?> fromHandle(long j2) {
        Tensor<?> tensor = new Tensor<>(DataType.fromC(dtype(j2)));
        ((Tensor) tensor).shapeCopy = shape(j2);
        ((Tensor) tensor).nativeHandle = j2;
        return tensor;
    }

    private static IllegalArgumentException incompatibleBuffer(Buffer buffer, DataType dataType) {
        return new IllegalArgumentException(String.format("cannot use %s with Tensor of type %s", buffer.getClass().getName(), dataType));
    }

    private static int numArrayDimensions(Object obj) {
        Class<?> componentType = obj.getClass();
        int i2 = 0;
        while (componentType.isArray()) {
            componentType = componentType.getComponentType();
            i2++;
        }
        return i2;
    }

    private static boolean objectCompatWithType(Object obj, DataType dataType) {
        Class<?> clsBaseObjType = baseObjType(obj);
        DataType dataTypeDataTypeFromClass = dataTypeFromClass(clsBaseObjType);
        int iNumDimensions = numDimensions(obj, dataTypeDataTypeFromClass);
        if (!clsBaseObjType.isPrimitive() && clsBaseObjType != String.class && iNumDimensions != 0) {
            throw new IllegalArgumentException("cannot create non-scalar Tensors from arrays of boxed values");
        }
        if (dataTypeDataTypeFromClass.equals(dataType)) {
            return true;
        }
        return dataTypeDataTypeFromClass == DataType.STRING && dataType == DataType.UINT8;
    }

    private static native void readNDArray(long j2, Object obj);

    private static native boolean scalarBoolean(long j2);

    private static native byte[] scalarBytes(long j2);

    private static native double scalarDouble(long j2);

    private static native float scalarFloat(long j2);

    private static native int scalarInt(long j2);

    private static native long scalarLong(long j2);

    private static native void setValue(long j2, Object obj);

    private static native long[] shape(long j2);

    private static void throwExceptionIfNotByteOfByteArrays(Object obj) {
        if (!obj.getClass().getName().equals("[[B")) {
            throw new IllegalArgumentException("object cannot be converted to a Tensor as it includes an array with null elements");
        }
    }

    private void throwExceptionIfTypeIsIncompatible(Object obj) {
        int iNumDimensions = numDimensions();
        int iNumDimensions2 = numDimensions(obj, this.dtype);
        if (iNumDimensions2 != iNumDimensions) {
            throw new IllegalArgumentException(String.format("cannot copy Tensor with %d dimensions into an object with %d", Integer.valueOf(iNumDimensions), Integer.valueOf(iNumDimensions2)));
        }
        if (!objectCompatWithType(obj, this.dtype)) {
            throw new IllegalArgumentException(String.format("cannot copy Tensor with DataType %s into an object of type %s", this.dtype.toString(), obj.getClass().getName()));
        }
        long[] jArr = new long[iNumDimensions];
        fillShape(obj, 0, jArr);
        for (int i2 = 0; i2 < iNumDimensions; i2++) {
            if (jArr[i2] != shape()[i2]) {
                throw new IllegalArgumentException(String.format("cannot copy Tensor with shape %s into object with shape %s", Arrays.toString(shape()), Arrays.toString(jArr)));
            }
        }
    }

    public boolean booleanValue() {
        return scalarBoolean(this.nativeHandle);
    }

    public byte[] bytesValue() {
        return scalarBytes(this.nativeHandle);
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        long j2 = this.nativeHandle;
        if (j2 != 0) {
            delete(j2);
            this.nativeHandle = 0L;
        }
    }

    public <U> U copyTo(U u2) {
        throwExceptionIfTypeIsIncompatible(u2);
        readNDArray(this.nativeHandle, u2);
        return u2;
    }

    public DataType dataType() {
        return this.dtype;
    }

    public double doubleValue() {
        return scalarDouble(this.nativeHandle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <U> Tensor<U> expect(Class<U> cls) {
        DataType dataTypeFromClass = DataType.fromClass(cls);
        if (dataTypeFromClass.equals(this.dtype)) {
            return this;
        }
        throw new IllegalArgumentException("Cannot cast from tensor of " + this.dtype + " to tensor of " + dataTypeFromClass);
    }

    public float floatValue() {
        return scalarFloat(this.nativeHandle);
    }

    long getNativeHandle() {
        return this.nativeHandle;
    }

    public int intValue() {
        return scalarInt(this.nativeHandle);
    }

    public long longValue() {
        return scalarLong(this.nativeHandle);
    }

    public int numBytes() {
        return buffer().remaining();
    }

    public int numDimensions() {
        return this.shapeCopy.length;
    }

    public int numElements() {
        return numElements(this.shapeCopy);
    }

    public long[] shape() {
        return this.shapeCopy;
    }

    public String toString() {
        return String.format("%s tensor with shape %s", this.dtype.toString(), Arrays.toString(shape()));
    }

    public void writeTo(IntBuffer intBuffer) {
        DataType dataType = this.dtype;
        if (dataType != DataType.INT32) {
            throw incompatibleBuffer(intBuffer, dataType);
        }
        intBuffer.put(buffer().asIntBuffer());
    }

    private static int numDimensions(Object obj, DataType dataType) {
        int iNumArrayDimensions = numArrayDimensions(obj);
        return (dataType != DataType.STRING || iNumArrayDimensions <= 0) ? iNumArrayDimensions : iNumArrayDimensions - 1;
    }

    private static int numElements(long[] jArr) {
        int i2 = 1;
        for (long j2 : jArr) {
            i2 *= (int) j2;
        }
        return i2;
    }

    private static IllegalArgumentException incompatibleBuffer(int i2, long[] jArr) {
        return new IllegalArgumentException(String.format("buffer with %d elements is not compatible with a Tensor with shape %s", Integer.valueOf(i2), Arrays.toString(jArr)));
    }

    public void writeTo(FloatBuffer floatBuffer) {
        DataType dataType = this.dtype;
        if (dataType == DataType.FLOAT) {
            floatBuffer.put(buffer().asFloatBuffer());
            return;
        }
        throw incompatibleBuffer(floatBuffer, dataType);
    }

    public static Tensor<?> create(Object obj) {
        return create(obj, dataTypeOf(obj));
    }

    private static Tensor<?> create(Object obj, DataType dataType) {
        Tensor<?> tensor = new Tensor<>(dataType);
        long[] jArr = new long[numDimensions(obj, dataType)];
        ((Tensor) tensor).shapeCopy = jArr;
        fillShape(obj, 0, jArr);
        DataType dataType2 = ((Tensor) tensor).dtype;
        if (dataType2 != DataType.STRING) {
            long jAllocate = allocate(((Tensor) tensor).dtype.c(), ((Tensor) tensor).shapeCopy, elemByteSize(dataType2) * numElements(((Tensor) tensor).shapeCopy));
            ((Tensor) tensor).nativeHandle = jAllocate;
            setValue(jAllocate, obj);
        } else {
            long[] jArr2 = ((Tensor) tensor).shapeCopy;
            if (jArr2.length != 0) {
                ((Tensor) tensor).nativeHandle = allocateNonScalarBytes(jArr2, (Object[]) obj);
            } else {
                ((Tensor) tensor).nativeHandle = allocateScalarBytes((byte[]) obj);
            }
        }
        return tensor;
    }

    public void writeTo(DoubleBuffer doubleBuffer) {
        DataType dataType = this.dtype;
        if (dataType == DataType.DOUBLE) {
            doubleBuffer.put(buffer().asDoubleBuffer());
            return;
        }
        throw incompatibleBuffer(doubleBuffer, dataType);
    }

    public void writeTo(LongBuffer longBuffer) {
        DataType dataType = this.dtype;
        if (dataType == DataType.INT64) {
            longBuffer.put(buffer().asLongBuffer());
            return;
        }
        throw incompatibleBuffer(longBuffer, dataType);
    }

    public static Tensor<Integer> create(long[] jArr, IntBuffer intBuffer) {
        Tensor<Integer> tensorAllocateForBuffer = allocateForBuffer(DataType.INT32, jArr, intBuffer.remaining());
        tensorAllocateForBuffer.buffer().asIntBuffer().put(intBuffer);
        return tensorAllocateForBuffer;
    }

    public void writeTo(ByteBuffer byteBuffer) {
        byteBuffer.put(buffer());
    }

    public static Tensor<Float> create(long[] jArr, FloatBuffer floatBuffer) {
        Tensor<Float> tensorAllocateForBuffer = allocateForBuffer(DataType.FLOAT, jArr, floatBuffer.remaining());
        tensorAllocateForBuffer.buffer().asFloatBuffer().put(floatBuffer);
        return tensorAllocateForBuffer;
    }

    public static Tensor<Double> create(long[] jArr, DoubleBuffer doubleBuffer) {
        Tensor<Double> tensorAllocateForBuffer = allocateForBuffer(DataType.DOUBLE, jArr, doubleBuffer.remaining());
        tensorAllocateForBuffer.buffer().asDoubleBuffer().put(doubleBuffer);
        return tensorAllocateForBuffer;
    }

    public static Tensor<Long> create(long[] jArr, LongBuffer longBuffer) {
        Tensor<Long> tensorAllocateForBuffer = allocateForBuffer(DataType.INT64, jArr, longBuffer.remaining());
        tensorAllocateForBuffer.buffer().asLongBuffer().put(longBuffer);
        return tensorAllocateForBuffer;
    }

    public static <T> Tensor<T> create(Class<T> cls, long[] jArr, ByteBuffer byteBuffer) {
        return (Tensor<T>) create(DataType.fromClass(cls), jArr, byteBuffer);
    }

    private static Tensor<?> create(DataType dataType, long[] jArr, ByteBuffer byteBuffer) {
        int iRemaining;
        if (dataType != DataType.STRING) {
            int iElemByteSize = elemByteSize(dataType);
            if (byteBuffer.remaining() % iElemByteSize == 0) {
                iRemaining = byteBuffer.remaining() / iElemByteSize;
            } else {
                throw new IllegalArgumentException(String.format("ByteBuffer with %d bytes is not compatible with a %s Tensor (%d bytes/element)", Integer.valueOf(byteBuffer.remaining()), dataType.toString(), Integer.valueOf(iElemByteSize)));
            }
        } else {
            iRemaining = byteBuffer.remaining();
        }
        Tensor<?> tensorAllocateForBuffer = allocateForBuffer(dataType, jArr, iRemaining);
        tensorAllocateForBuffer.buffer().put(byteBuffer);
        return tensorAllocateForBuffer;
    }
}
