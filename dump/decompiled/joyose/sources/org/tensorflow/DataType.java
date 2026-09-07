package org.tensorflow;

import java.util.HashMap;
import java.util.Map;
import org.tensorflow.types.UInt8;

/* JADX INFO: loaded from: classes.dex */
public enum DataType {
    FLOAT(1),
    DOUBLE(2),
    INT32(3),
    UINT8(4),
    STRING(7),
    INT64(9),
    BOOL(10);

    private static final Map<Class<?>, DataType> typeCodes;
    private static final DataType[] values;
    private final int value;

    static {
        DataType dataType = FLOAT;
        DataType dataType2 = DOUBLE;
        DataType dataType3 = INT32;
        DataType dataType4 = UINT8;
        DataType dataType5 = STRING;
        DataType dataType6 = INT64;
        DataType dataType7 = BOOL;
        values = values();
        HashMap map = new HashMap();
        typeCodes = map;
        map.put(Float.class, dataType);
        map.put(Double.class, dataType2);
        map.put(Integer.class, dataType3);
        map.put(UInt8.class, dataType4);
        map.put(Long.class, dataType6);
        map.put(Boolean.class, dataType7);
        map.put(String.class, dataType5);
    }

    DataType(int i2) {
        this.value = i2;
    }

    static DataType fromC(int i2) {
        for (DataType dataType : values) {
            if (dataType.value == i2) {
                return dataType;
            }
        }
        throw new IllegalArgumentException("DataType " + i2 + " is not recognized in Java (version " + TensorFlow.version() + ")");
    }

    public static DataType fromClass(Class<?> cls) {
        DataType dataType = typeCodes.get(cls);
        if (dataType != null) {
            return dataType;
        }
        throw new IllegalArgumentException(cls.getName() + " objects cannot be used as elements in a TensorFlow Tensor");
    }

    int c() {
        return this.value;
    }
}
