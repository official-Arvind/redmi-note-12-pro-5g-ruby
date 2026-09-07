package com.google.protobuf;

import com.xiaomi.onetrack.util.r;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
final class MessageSchema<T> implements Schema<T> {
    private static final int ENFORCE_UTF8_MASK = 536870912;
    private static final int FIELD_TYPE_MASK = 267386880;
    private static final int INTS_PER_FIELD = 3;
    private static final int OFFSET_BITS = 20;
    private static final int OFFSET_MASK = 1048575;
    static final int ONEOF_TYPE_OFFSET = 51;
    private static final int REQUIRED_MASK = 268435456;
    private final int[] buffer;
    private final int checkInitializedCount;
    private final MessageLite defaultInstance;
    private final ExtensionSchema<?> extensionSchema;
    private final boolean hasExtensions;
    private final int[] intArray;
    private final ListFieldSchema listFieldSchema;
    private final boolean lite;
    private final MapFieldSchema mapFieldSchema;
    private final int maxFieldNumber;
    private final int minFieldNumber;
    private final NewInstanceSchema newInstanceSchema;
    private final Object[] objects;
    private final boolean proto3;
    private final int repeatedFieldOffsetStart;
    private final UnknownFieldSchema<?, ?> unknownFieldSchema;
    private final boolean useCachedSizeField;
    private static final int[] EMPTY_INT_ARRAY = new int[0];
    private static final Unsafe UNSAFE = UnsafeUtil.getUnsafe();

    /* JADX INFO: renamed from: com.google.protobuf.MessageSchema$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$WireFormat$FieldType;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            $SwitchMap$com$google$protobuf$WireFormat$FieldType = iArr;
            try {
                iArr[WireFormat.FieldType.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.BYTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED32.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED64.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FLOAT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.ENUM.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.INT32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT32.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.INT64.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.MESSAGE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT32.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT64.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.STRING.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    private MessageSchema(int[] iArr, Object[] objArr, int i2, int i3, MessageLite messageLite, boolean z2, boolean z3, int[] iArr2, int i4, int i5, NewInstanceSchema newInstanceSchema, ListFieldSchema listFieldSchema, UnknownFieldSchema<?, ?> unknownFieldSchema, ExtensionSchema<?> extensionSchema, MapFieldSchema mapFieldSchema) {
        this.buffer = iArr;
        this.objects = objArr;
        this.minFieldNumber = i2;
        this.maxFieldNumber = i3;
        this.lite = messageLite instanceof GeneratedMessageLite;
        this.proto3 = z2;
        this.hasExtensions = extensionSchema != null && extensionSchema.hasExtensions(messageLite);
        this.useCachedSizeField = z3;
        this.intArray = iArr2;
        this.checkInitializedCount = i4;
        this.repeatedFieldOffsetStart = i5;
        this.newInstanceSchema = newInstanceSchema;
        this.listFieldSchema = listFieldSchema;
        this.unknownFieldSchema = unknownFieldSchema;
        this.extensionSchema = extensionSchema;
        this.defaultInstance = messageLite;
        this.mapFieldSchema = mapFieldSchema;
    }

    private boolean arePresentForEquals(T t2, T t3, int i2) {
        return isFieldPresent(t2, i2) == isFieldPresent(t3, i2);
    }

    private static <T> boolean booleanAt(T t2, long j2) {
        return UnsafeUtil.getBoolean(t2, j2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <K, V> int decodeMapEntry(byte[] bArr, int i2, int i3, MapEntryLite.Metadata<K, V> metadata, Map<K, V> map, ArrayDecoders.Registers registers) throws InvalidProtocolBufferException {
        int iDecodeVarint32;
        int iDecodeVarint33 = ArrayDecoders.decodeVarint32(bArr, i2, registers);
        int i4 = registers.int1;
        if (i4 < 0 || i4 > i3 - iDecodeVarint33) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        int i5 = iDecodeVarint33 + i4;
        Object obj = metadata.defaultKey;
        Object obj2 = metadata.defaultValue;
        while (iDecodeVarint33 < i5) {
            int i6 = iDecodeVarint33 + 1;
            int i7 = bArr[iDecodeVarint33];
            if (i7 < 0) {
                iDecodeVarint32 = ArrayDecoders.decodeVarint32(i7, bArr, i6, registers);
                i7 = registers.int1;
            } else {
                iDecodeVarint32 = i6;
            }
            int i8 = i7 >>> 3;
            int i9 = i7 & 7;
            if (i8 != 1) {
                if (i8 == 2 && i9 == metadata.valueType.getWireType()) {
                    iDecodeVarint33 = decodeMapEntryValue(bArr, iDecodeVarint32, i3, metadata.valueType, metadata.defaultValue.getClass(), registers);
                    obj2 = registers.object1;
                } else {
                    iDecodeVarint33 = ArrayDecoders.skipField(i7, bArr, iDecodeVarint32, i3, registers);
                }
            } else if (i9 == metadata.keyType.getWireType()) {
                iDecodeVarint33 = decodeMapEntryValue(bArr, iDecodeVarint32, i3, metadata.keyType, null, registers);
                obj = registers.object1;
            } else {
                iDecodeVarint33 = ArrayDecoders.skipField(i7, bArr, iDecodeVarint32, i3, registers);
            }
        }
        if (iDecodeVarint33 != i5) {
            throw InvalidProtocolBufferException.parseFailure();
        }
        map.put(obj, obj2);
        return i5;
    }

    private int decodeMapEntryValue(byte[] bArr, int i2, int i3, WireFormat.FieldType fieldType, Class<?> cls, ArrayDecoders.Registers registers) {
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[fieldType.ordinal()]) {
            case 1:
                int iDecodeVarint64 = ArrayDecoders.decodeVarint64(bArr, i2, registers);
                registers.object1 = Boolean.valueOf(registers.long1 != 0);
                return iDecodeVarint64;
            case 2:
                return ArrayDecoders.decodeBytes(bArr, i2, registers);
            case 3:
                registers.object1 = Double.valueOf(ArrayDecoders.decodeDouble(bArr, i2));
                return i2 + 8;
            case 4:
            case 5:
                registers.object1 = Integer.valueOf(ArrayDecoders.decodeFixed32(bArr, i2));
                return i2 + 4;
            case 6:
            case 7:
                registers.object1 = Long.valueOf(ArrayDecoders.decodeFixed64(bArr, i2));
                return i2 + 8;
            case 8:
                registers.object1 = Float.valueOf(ArrayDecoders.decodeFloat(bArr, i2));
                return i2 + 4;
            case 9:
            case 10:
            case 11:
                int iDecodeVarint32 = ArrayDecoders.decodeVarint32(bArr, i2, registers);
                registers.object1 = Integer.valueOf(registers.int1);
                return iDecodeVarint32;
            case 12:
            case 13:
                int iDecodeVarint65 = ArrayDecoders.decodeVarint64(bArr, i2, registers);
                registers.object1 = Long.valueOf(registers.long1);
                return iDecodeVarint65;
            case 14:
                return ArrayDecoders.decodeMessageField(Protobuf.getInstance().schemaFor((Class) cls), bArr, i2, i3, registers);
            case 15:
                int iDecodeVarint33 = ArrayDecoders.decodeVarint32(bArr, i2, registers);
                registers.object1 = Integer.valueOf(CodedInputStream.decodeZigZag32(registers.int1));
                return iDecodeVarint33;
            case 16:
                int iDecodeVarint66 = ArrayDecoders.decodeVarint64(bArr, i2, registers);
                registers.object1 = Long.valueOf(CodedInputStream.decodeZigZag64(registers.long1));
                return iDecodeVarint66;
            case 17:
                return ArrayDecoders.decodeStringRequireUtf8(bArr, i2, registers);
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    private static <T> double doubleAt(T t2, long j2) {
        return UnsafeUtil.getDouble(t2, j2);
    }

    private final <UT, UB> UB filterMapUnknownEnumValues(Object obj, int i2, UB ub, UnknownFieldSchema<UT, UB> unknownFieldSchema) {
        Internal.EnumVerifier enumFieldVerifier;
        int iNumberAt = numberAt(i2);
        Object object = UnsafeUtil.getObject(obj, offset(typeAndOffsetAt(i2)));
        return (object == null || (enumFieldVerifier = getEnumFieldVerifier(i2)) == null) ? ub : (UB) filterUnknownEnumMap(i2, iNumberAt, this.mapFieldSchema.forMutableMapData(object), enumFieldVerifier, ub, unknownFieldSchema);
    }

    private final <K, V, UT, UB> UB filterUnknownEnumMap(int i2, int i3, Map<K, V> map, Internal.EnumVerifier enumVerifier, UB ub, UnknownFieldSchema<UT, UB> unknownFieldSchema) {
        MapEntryLite.Metadata<?, ?> metadataForMapMetadata = this.mapFieldSchema.forMapMetadata(getMapFieldDefaultEntry(i2));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!enumVerifier.isInRange(((Integer) next.getValue()).intValue())) {
                if (ub == null) {
                    ub = unknownFieldSchema.newBuilder();
                }
                ByteString.CodedBuilder codedBuilderNewCodedBuilder = ByteString.newCodedBuilder(MapEntryLite.computeSerializedSize(metadataForMapMetadata, next.getKey(), next.getValue()));
                try {
                    MapEntryLite.writeTo(codedBuilderNewCodedBuilder.getCodedOutput(), metadataForMapMetadata, next.getKey(), next.getValue());
                    unknownFieldSchema.addLengthDelimited(ub, i3, codedBuilderNewCodedBuilder.build());
                    it.remove();
                } catch (IOException e2) {
                    throw new RuntimeException(e2);
                }
            }
        }
        return ub;
    }

    private static <T> float floatAt(T t2, long j2) {
        return UnsafeUtil.getFloat(t2, j2);
    }

    private Internal.EnumVerifier getEnumFieldVerifier(int i2) {
        return (Internal.EnumVerifier) this.objects[((i2 / 3) * 2) + 1];
    }

    private Object getMapFieldDefaultEntry(int i2) {
        return this.objects[(i2 / 3) * 2];
    }

    private Schema getMessageFieldSchema(int i2) {
        int i3 = (i2 / 3) * 2;
        Schema schema = (Schema) this.objects[i3];
        if (schema != null) {
            return schema;
        }
        Schema<T> schemaSchemaFor = Protobuf.getInstance().schemaFor((Class) this.objects[i3 + 1]);
        this.objects[i3] = schemaSchemaFor;
        return schemaSchemaFor;
    }

    static UnknownFieldSetLite getMutableUnknownFields(Object obj) {
        GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) obj;
        UnknownFieldSetLite unknownFieldSetLite = generatedMessageLite.unknownFields;
        if (unknownFieldSetLite != UnknownFieldSetLite.getDefaultInstance()) {
            return unknownFieldSetLite;
        }
        UnknownFieldSetLite unknownFieldSetLiteNewInstance = UnknownFieldSetLite.newInstance();
        generatedMessageLite.unknownFields = unknownFieldSetLiteNewInstance;
        return unknownFieldSetLiteNewInstance;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:186:0x0423 A[PHI: r6
  0x0423: PHI (r6v4 int) = 
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v8 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v9 int)
  (r6v1 int)
 binds: [B:21:0x0060, B:225:0x04ca, B:222:0x04bf, B:216:0x04a3, B:213:0x0492, B:210:0x0483, B:207:0x0476, B:204:0x0469, B:200:0x045e, B:197:0x0455, B:194:0x0448, B:191:0x043b, B:188:0x0428, B:161:0x0335, B:155:0x0318, B:149:0x02fb, B:143:0x02de, B:137:0x02c0, B:131:0x02a2, B:125:0x0284, B:119:0x0266, B:113:0x0248, B:107:0x022a, B:101:0x020c, B:95:0x01ee, B:89:0x01d0, B:83:0x01b2, B:78:0x017e, B:75:0x0172, B:72:0x0162, B:69:0x0152, B:66:0x0142, B:63:0x0136, B:60:0x0129, B:57:0x011c, B:51:0x00fe, B:48:0x00ea, B:45:0x00d8, B:42:0x00c8, B:39:0x00b8, B:202:0x0465, B:36:0x00ab, B:33:0x009f, B:30:0x008f, B:27:0x007f, B:185:0x0422, B:24:0x0069] A[DONT_GENERATE, DONT_INLINE]] */
    private int getSerializedSizeProto2(T t2) {
        int i2;
        int i3;
        int iComputeDoubleSize;
        int iComputeBoolSize;
        int iComputeSFixed32Size;
        boolean z2;
        int iComputeSizeFixed32List;
        int iComputeSizeFixed64ListNoTag;
        int iComputeTagSize;
        int iComputeUInt32SizeNoTag;
        Unsafe unsafe = UNSAFE;
        int i4 = -1;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (i5 < this.buffer.length) {
            int iTypeAndOffsetAt = typeAndOffsetAt(i5);
            int iNumberAt = numberAt(i5);
            int iType = type(iTypeAndOffsetAt);
            if (iType <= 17) {
                i2 = this.buffer[i5 + 2];
                int i8 = OFFSET_MASK & i2;
                int i9 = 1 << (i2 >>> 20);
                if (i8 != i4) {
                    i7 = unsafe.getInt(t2, i8);
                    i4 = i8;
                }
                i3 = i9;
            } else {
                i2 = (!this.useCachedSizeField || iType < FieldType.DOUBLE_LIST_PACKED.id() || iType > FieldType.SINT64_LIST_PACKED.id()) ? 0 : this.buffer[i5 + 2] & OFFSET_MASK;
                i3 = 0;
            }
            long jOffset = offset(iTypeAndOffsetAt);
            int i10 = i4;
            switch (iType) {
                case 0:
                    if ((i7 & i3) != 0) {
                        iComputeDoubleSize = CodedOutputStream.computeDoubleSize(iNumberAt, 0.0d);
                        i6 += iComputeDoubleSize;
                    }
                    break;
                case 1:
                    if ((i7 & i3) != 0) {
                        iComputeDoubleSize = CodedOutputStream.computeFloatSize(iNumberAt, 0.0f);
                        i6 += iComputeDoubleSize;
                    }
                    break;
                case 2:
                    if ((i7 & i3) != 0) {
                        iComputeDoubleSize = CodedOutputStream.computeInt64Size(iNumberAt, unsafe.getLong(t2, jOffset));
                        i6 += iComputeDoubleSize;
                    }
                    break;
                case 3:
                    if ((i7 & i3) != 0) {
                        iComputeDoubleSize = CodedOutputStream.computeUInt64Size(iNumberAt, unsafe.getLong(t2, jOffset));
                        i6 += iComputeDoubleSize;
                    }
                    break;
                case 4:
                    if ((i7 & i3) != 0) {
                        iComputeDoubleSize = CodedOutputStream.computeInt32Size(iNumberAt, unsafe.getInt(t2, jOffset));
                        i6 += iComputeDoubleSize;
                    }
                    break;
                case 5:
                    if ((i7 & i3) != 0) {
                        iComputeDoubleSize = CodedOutputStream.computeFixed64Size(iNumberAt, 0L);
                        i6 += iComputeDoubleSize;
                    }
                    break;
                case 6:
                    if ((i7 & i3) != 0) {
                        iComputeDoubleSize = CodedOutputStream.computeFixed32Size(iNumberAt, 0);
                        i6 += iComputeDoubleSize;
                    }
                    break;
                case 7:
                    if ((i7 & i3) != 0) {
                        iComputeBoolSize = CodedOutputStream.computeBoolSize(iNumberAt, true);
                        i6 += iComputeBoolSize;
                    }
                    break;
                case 8:
                    if ((i7 & i3) != 0) {
                        Object object = unsafe.getObject(t2, jOffset);
                        iComputeBoolSize = object instanceof ByteString ? CodedOutputStream.computeBytesSize(iNumberAt, (ByteString) object) : CodedOutputStream.computeStringSize(iNumberAt, (String) object);
                        i6 += iComputeBoolSize;
                    }
                    break;
                case 9:
                    if ((i7 & i3) != 0) {
                        iComputeBoolSize = SchemaUtil.computeSizeMessage(iNumberAt, unsafe.getObject(t2, jOffset), getMessageFieldSchema(i5));
                        i6 += iComputeBoolSize;
                    }
                    break;
                case 10:
                    if ((i7 & i3) != 0) {
                        iComputeBoolSize = CodedOutputStream.computeBytesSize(iNumberAt, (ByteString) unsafe.getObject(t2, jOffset));
                        i6 += iComputeBoolSize;
                    }
                    break;
                case 11:
                    if ((i7 & i3) != 0) {
                        iComputeBoolSize = CodedOutputStream.computeUInt32Size(iNumberAt, unsafe.getInt(t2, jOffset));
                        i6 += iComputeBoolSize;
                    }
                    break;
                case 12:
                    if ((i7 & i3) != 0) {
                        iComputeBoolSize = CodedOutputStream.computeEnumSize(iNumberAt, unsafe.getInt(t2, jOffset));
                        i6 += iComputeBoolSize;
                    }
                    break;
                case 13:
                    if ((i7 & i3) != 0) {
                        iComputeSFixed32Size = CodedOutputStream.computeSFixed32Size(iNumberAt, 0);
                        i6 += iComputeSFixed32Size;
                    }
                    break;
                case 14:
                    if ((i7 & i3) != 0) {
                        iComputeBoolSize = CodedOutputStream.computeSFixed64Size(iNumberAt, 0L);
                        i6 += iComputeBoolSize;
                    }
                    break;
                case 15:
                    if ((i7 & i3) != 0) {
                        iComputeBoolSize = CodedOutputStream.computeSInt32Size(iNumberAt, unsafe.getInt(t2, jOffset));
                        i6 += iComputeBoolSize;
                    }
                    break;
                case 16:
                    if ((i7 & i3) != 0) {
                        iComputeBoolSize = CodedOutputStream.computeSInt64Size(iNumberAt, unsafe.getLong(t2, jOffset));
                        i6 += iComputeBoolSize;
                    }
                    break;
                case 17:
                    if ((i7 & i3) != 0) {
                        iComputeBoolSize = CodedOutputStream.computeGroupSize(iNumberAt, (MessageLite) unsafe.getObject(t2, jOffset), getMessageFieldSchema(i5));
                        i6 += iComputeBoolSize;
                    }
                    break;
                case 18:
                    iComputeBoolSize = SchemaUtil.computeSizeFixed64List(iNumberAt, (List) unsafe.getObject(t2, jOffset), false);
                    i6 += iComputeBoolSize;
                    break;
                case 19:
                    z2 = false;
                    iComputeSizeFixed32List = SchemaUtil.computeSizeFixed32List(iNumberAt, (List) unsafe.getObject(t2, jOffset), false);
                    i6 += iComputeSizeFixed32List;
                    break;
                case 20:
                    z2 = false;
                    iComputeSizeFixed32List = SchemaUtil.computeSizeInt64List(iNumberAt, (List) unsafe.getObject(t2, jOffset), false);
                    i6 += iComputeSizeFixed32List;
                    break;
                case 21:
                    z2 = false;
                    iComputeSizeFixed32List = SchemaUtil.computeSizeUInt64List(iNumberAt, (List) unsafe.getObject(t2, jOffset), false);
                    i6 += iComputeSizeFixed32List;
                    break;
                case 22:
                    z2 = false;
                    iComputeSizeFixed32List = SchemaUtil.computeSizeInt32List(iNumberAt, (List) unsafe.getObject(t2, jOffset), false);
                    i6 += iComputeSizeFixed32List;
                    break;
                case 23:
                    z2 = false;
                    iComputeSizeFixed32List = SchemaUtil.computeSizeFixed64List(iNumberAt, (List) unsafe.getObject(t2, jOffset), false);
                    i6 += iComputeSizeFixed32List;
                    break;
                case 24:
                    z2 = false;
                    iComputeSizeFixed32List = SchemaUtil.computeSizeFixed32List(iNumberAt, (List) unsafe.getObject(t2, jOffset), false);
                    i6 += iComputeSizeFixed32List;
                    break;
                case 25:
                    z2 = false;
                    iComputeSizeFixed32List = SchemaUtil.computeSizeBoolList(iNumberAt, (List) unsafe.getObject(t2, jOffset), false);
                    i6 += iComputeSizeFixed32List;
                    break;
                case 26:
                    iComputeBoolSize = SchemaUtil.computeSizeStringList(iNumberAt, (List) unsafe.getObject(t2, jOffset));
                    i6 += iComputeBoolSize;
                    break;
                case DescriptorProtos.FileOptions.JAVA_STRING_CHECK_UTF8_FIELD_NUMBER /* 27 */:
                    iComputeBoolSize = SchemaUtil.computeSizeMessageList(iNumberAt, (List) unsafe.getObject(t2, jOffset), getMessageFieldSchema(i5));
                    i6 += iComputeBoolSize;
                    break;
                case r.f2680j /* 28 */:
                    iComputeBoolSize = SchemaUtil.computeSizeByteStringList(iNumberAt, (List) unsafe.getObject(t2, jOffset));
                    i6 += iComputeBoolSize;
                    break;
                case 29:
                    iComputeBoolSize = SchemaUtil.computeSizeUInt32List(iNumberAt, (List) unsafe.getObject(t2, jOffset), false);
                    i6 += iComputeBoolSize;
                    break;
                case 30:
                    z2 = false;
                    iComputeSizeFixed32List = SchemaUtil.computeSizeEnumList(iNumberAt, (List) unsafe.getObject(t2, jOffset), false);
                    i6 += iComputeSizeFixed32List;
                    break;
                case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                    z2 = false;
                    iComputeSizeFixed32List = SchemaUtil.computeSizeFixed32List(iNumberAt, (List) unsafe.getObject(t2, jOffset), false);
                    i6 += iComputeSizeFixed32List;
                    break;
                case 32:
                    z2 = false;
                    iComputeSizeFixed32List = SchemaUtil.computeSizeFixed64List(iNumberAt, (List) unsafe.getObject(t2, jOffset), false);
                    i6 += iComputeSizeFixed32List;
                    break;
                case 33:
                    z2 = false;
                    iComputeSizeFixed32List = SchemaUtil.computeSizeSInt32List(iNumberAt, (List) unsafe.getObject(t2, jOffset), false);
                    i6 += iComputeSizeFixed32List;
                    break;
                case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                    z2 = false;
                    iComputeSizeFixed32List = SchemaUtil.computeSizeSInt64List(iNumberAt, (List) unsafe.getObject(t2, jOffset), false);
                    i6 += iComputeSizeFixed32List;
                    break;
                case 35:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeFixed64ListNoTag((List) unsafe.getObject(t2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t2, i2, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i6 += iComputeSFixed32Size;
                    }
                    break;
                case DescriptorProtos.FileOptions.OBJC_CLASS_PREFIX_FIELD_NUMBER /* 36 */:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeFixed32ListNoTag((List) unsafe.getObject(t2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t2, i2, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i6 += iComputeSFixed32Size;
                    }
                    break;
                case DescriptorProtos.FileOptions.CSHARP_NAMESPACE_FIELD_NUMBER /* 37 */:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeInt64ListNoTag((List) unsafe.getObject(t2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t2, i2, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i6 += iComputeSFixed32Size;
                    }
                    break;
                case 38:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeUInt64ListNoTag((List) unsafe.getObject(t2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t2, i2, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i6 += iComputeSFixed32Size;
                    }
                    break;
                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeInt32ListNoTag((List) unsafe.getObject(t2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t2, i2, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i6 += iComputeSFixed32Size;
                    }
                    break;
                case DescriptorProtos.FileOptions.PHP_CLASS_PREFIX_FIELD_NUMBER /* 40 */:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeFixed64ListNoTag((List) unsafe.getObject(t2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t2, i2, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i6 += iComputeSFixed32Size;
                    }
                    break;
                case DescriptorProtos.FileOptions.PHP_NAMESPACE_FIELD_NUMBER /* 41 */:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeFixed32ListNoTag((List) unsafe.getObject(t2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t2, i2, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i6 += iComputeSFixed32Size;
                    }
                    break;
                case DescriptorProtos.FileOptions.PHP_GENERIC_SERVICES_FIELD_NUMBER /* 42 */:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeBoolListNoTag((List) unsafe.getObject(t2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t2, i2, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i6 += iComputeSFixed32Size;
                    }
                    break;
                case 43:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeUInt32ListNoTag((List) unsafe.getObject(t2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t2, i2, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i6 += iComputeSFixed32Size;
                    }
                    break;
                case DescriptorProtos.FileOptions.PHP_METADATA_NAMESPACE_FIELD_NUMBER /* 44 */:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeEnumListNoTag((List) unsafe.getObject(t2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t2, i2, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i6 += iComputeSFixed32Size;
                    }
                    break;
                case DescriptorProtos.FileOptions.RUBY_PACKAGE_FIELD_NUMBER /* 45 */:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeFixed32ListNoTag((List) unsafe.getObject(t2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t2, i2, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i6 += iComputeSFixed32Size;
                    }
                    break;
                case 46:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeFixed64ListNoTag((List) unsafe.getObject(t2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t2, i2, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i6 += iComputeSFixed32Size;
                    }
                    break;
                case 47:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeSInt32ListNoTag((List) unsafe.getObject(t2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t2, i2, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i6 += iComputeSFixed32Size;
                    }
                    break;
                case 48:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeSInt64ListNoTag((List) unsafe.getObject(t2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t2, i2, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i6 += iComputeSFixed32Size;
                    }
                    break;
                case 49:
                    iComputeBoolSize = SchemaUtil.computeSizeGroupList(iNumberAt, (List) unsafe.getObject(t2, jOffset), getMessageFieldSchema(i5));
                    i6 += iComputeBoolSize;
                    break;
                case 50:
                    iComputeBoolSize = this.mapFieldSchema.getSerializedSize(iNumberAt, unsafe.getObject(t2, jOffset), getMapFieldDefaultEntry(i5));
                    i6 += iComputeBoolSize;
                    break;
                case ONEOF_TYPE_OFFSET /* 51 */:
                    if (isOneofPresent(t2, iNumberAt, i5)) {
                        iComputeBoolSize = CodedOutputStream.computeDoubleSize(iNumberAt, 0.0d);
                        i6 += iComputeBoolSize;
                    }
                    break;
                case 52:
                    if (isOneofPresent(t2, iNumberAt, i5)) {
                        iComputeBoolSize = CodedOutputStream.computeFloatSize(iNumberAt, 0.0f);
                        i6 += iComputeBoolSize;
                    }
                    break;
                case 53:
                    if (isOneofPresent(t2, iNumberAt, i5)) {
                        iComputeBoolSize = CodedOutputStream.computeInt64Size(iNumberAt, oneofLongAt(t2, jOffset));
                        i6 += iComputeBoolSize;
                    }
                    break;
                case 54:
                    if (isOneofPresent(t2, iNumberAt, i5)) {
                        iComputeBoolSize = CodedOutputStream.computeUInt64Size(iNumberAt, oneofLongAt(t2, jOffset));
                        i6 += iComputeBoolSize;
                    }
                    break;
                case 55:
                    if (isOneofPresent(t2, iNumberAt, i5)) {
                        iComputeBoolSize = CodedOutputStream.computeInt32Size(iNumberAt, oneofIntAt(t2, jOffset));
                        i6 += iComputeBoolSize;
                    }
                    break;
                case 56:
                    if (isOneofPresent(t2, iNumberAt, i5)) {
                        iComputeBoolSize = CodedOutputStream.computeFixed64Size(iNumberAt, 0L);
                        i6 += iComputeBoolSize;
                    }
                    break;
                case 57:
                    if (isOneofPresent(t2, iNumberAt, i5)) {
                        iComputeSFixed32Size = CodedOutputStream.computeFixed32Size(iNumberAt, 0);
                        i6 += iComputeSFixed32Size;
                    }
                    break;
                case 58:
                    if (isOneofPresent(t2, iNumberAt, i5)) {
                        iComputeBoolSize = CodedOutputStream.computeBoolSize(iNumberAt, true);
                        i6 += iComputeBoolSize;
                    }
                    break;
                case 59:
                    if (isOneofPresent(t2, iNumberAt, i5)) {
                        Object object2 = unsafe.getObject(t2, jOffset);
                        iComputeBoolSize = object2 instanceof ByteString ? CodedOutputStream.computeBytesSize(iNumberAt, (ByteString) object2) : CodedOutputStream.computeStringSize(iNumberAt, (String) object2);
                        i6 += iComputeBoolSize;
                    }
                    break;
                case 60:
                    if (isOneofPresent(t2, iNumberAt, i5)) {
                        iComputeBoolSize = SchemaUtil.computeSizeMessage(iNumberAt, unsafe.getObject(t2, jOffset), getMessageFieldSchema(i5));
                        i6 += iComputeBoolSize;
                    }
                    break;
                case 61:
                    if (isOneofPresent(t2, iNumberAt, i5)) {
                        iComputeBoolSize = CodedOutputStream.computeBytesSize(iNumberAt, (ByteString) unsafe.getObject(t2, jOffset));
                        i6 += iComputeBoolSize;
                    }
                    break;
                case 62:
                    if (isOneofPresent(t2, iNumberAt, i5)) {
                        iComputeBoolSize = CodedOutputStream.computeUInt32Size(iNumberAt, oneofIntAt(t2, jOffset));
                        i6 += iComputeBoolSize;
                    }
                    break;
                case 63:
                    if (isOneofPresent(t2, iNumberAt, i5)) {
                        iComputeBoolSize = CodedOutputStream.computeEnumSize(iNumberAt, oneofIntAt(t2, jOffset));
                        i6 += iComputeBoolSize;
                    }
                    break;
                case 64:
                    if (isOneofPresent(t2, iNumberAt, i5)) {
                        iComputeSFixed32Size = CodedOutputStream.computeSFixed32Size(iNumberAt, 0);
                        i6 += iComputeSFixed32Size;
                    }
                    break;
                case 65:
                    if (isOneofPresent(t2, iNumberAt, i5)) {
                        iComputeBoolSize = CodedOutputStream.computeSFixed64Size(iNumberAt, 0L);
                        i6 += iComputeBoolSize;
                    }
                    break;
                case 66:
                    if (isOneofPresent(t2, iNumberAt, i5)) {
                        iComputeBoolSize = CodedOutputStream.computeSInt32Size(iNumberAt, oneofIntAt(t2, jOffset));
                        i6 += iComputeBoolSize;
                    }
                    break;
                case 67:
                    if (isOneofPresent(t2, iNumberAt, i5)) {
                        iComputeBoolSize = CodedOutputStream.computeSInt64Size(iNumberAt, oneofLongAt(t2, jOffset));
                        i6 += iComputeBoolSize;
                    }
                    break;
                case 68:
                    if (isOneofPresent(t2, iNumberAt, i5)) {
                        iComputeBoolSize = CodedOutputStream.computeGroupSize(iNumberAt, (MessageLite) unsafe.getObject(t2, jOffset), getMessageFieldSchema(i5));
                        i6 += iComputeBoolSize;
                    }
                    break;
                default:
                    break;
            }
            i5 += 3;
            i4 = i10;
        }
        int unknownFieldsSerializedSize = i6 + getUnknownFieldsSerializedSize(this.unknownFieldSchema, t2);
        return this.hasExtensions ? unknownFieldsSerializedSize + this.extensionSchema.getExtensions(t2).getSerializedSize() : unknownFieldsSerializedSize;
    }

    private int getSerializedSizeProto3(T t2) {
        int iComputeDoubleSize;
        int iComputeSizeFixed64ListNoTag;
        int iComputeTagSize;
        int iComputeUInt32SizeNoTag;
        Unsafe unsafe = UNSAFE;
        int i2 = 0;
        for (int i3 = 0; i3 < this.buffer.length; i3 += 3) {
            int iTypeAndOffsetAt = typeAndOffsetAt(i3);
            int iType = type(iTypeAndOffsetAt);
            int iNumberAt = numberAt(i3);
            long jOffset = offset(iTypeAndOffsetAt);
            int i4 = (iType < FieldType.DOUBLE_LIST_PACKED.id() || iType > FieldType.SINT64_LIST_PACKED.id()) ? 0 : this.buffer[i3 + 2] & OFFSET_MASK;
            switch (iType) {
                case 0:
                    if (isFieldPresent(t2, i3)) {
                        iComputeDoubleSize = CodedOutputStream.computeDoubleSize(iNumberAt, 0.0d);
                        i2 += iComputeDoubleSize;
                    }
                    break;
                case 1:
                    if (isFieldPresent(t2, i3)) {
                        iComputeDoubleSize = CodedOutputStream.computeFloatSize(iNumberAt, 0.0f);
                        i2 += iComputeDoubleSize;
                    }
                    break;
                case 2:
                    if (isFieldPresent(t2, i3)) {
                        iComputeDoubleSize = CodedOutputStream.computeInt64Size(iNumberAt, UnsafeUtil.getLong(t2, jOffset));
                        i2 += iComputeDoubleSize;
                    }
                    break;
                case 3:
                    if (isFieldPresent(t2, i3)) {
                        iComputeDoubleSize = CodedOutputStream.computeUInt64Size(iNumberAt, UnsafeUtil.getLong(t2, jOffset));
                        i2 += iComputeDoubleSize;
                    }
                    break;
                case 4:
                    if (isFieldPresent(t2, i3)) {
                        iComputeDoubleSize = CodedOutputStream.computeInt32Size(iNumberAt, UnsafeUtil.getInt(t2, jOffset));
                        i2 += iComputeDoubleSize;
                    }
                    break;
                case 5:
                    if (isFieldPresent(t2, i3)) {
                        iComputeDoubleSize = CodedOutputStream.computeFixed64Size(iNumberAt, 0L);
                        i2 += iComputeDoubleSize;
                    }
                    break;
                case 6:
                    if (isFieldPresent(t2, i3)) {
                        iComputeDoubleSize = CodedOutputStream.computeFixed32Size(iNumberAt, 0);
                        i2 += iComputeDoubleSize;
                    }
                    break;
                case 7:
                    if (isFieldPresent(t2, i3)) {
                        iComputeDoubleSize = CodedOutputStream.computeBoolSize(iNumberAt, true);
                        i2 += iComputeDoubleSize;
                    }
                    break;
                case 8:
                    if (isFieldPresent(t2, i3)) {
                        Object object = UnsafeUtil.getObject(t2, jOffset);
                        iComputeDoubleSize = object instanceof ByteString ? CodedOutputStream.computeBytesSize(iNumberAt, (ByteString) object) : CodedOutputStream.computeStringSize(iNumberAt, (String) object);
                        i2 += iComputeDoubleSize;
                    }
                    break;
                case 9:
                    if (isFieldPresent(t2, i3)) {
                        iComputeDoubleSize = SchemaUtil.computeSizeMessage(iNumberAt, UnsafeUtil.getObject(t2, jOffset), getMessageFieldSchema(i3));
                        i2 += iComputeDoubleSize;
                    }
                    break;
                case 10:
                    if (isFieldPresent(t2, i3)) {
                        iComputeDoubleSize = CodedOutputStream.computeBytesSize(iNumberAt, (ByteString) UnsafeUtil.getObject(t2, jOffset));
                        i2 += iComputeDoubleSize;
                    }
                    break;
                case 11:
                    if (isFieldPresent(t2, i3)) {
                        iComputeDoubleSize = CodedOutputStream.computeUInt32Size(iNumberAt, UnsafeUtil.getInt(t2, jOffset));
                        i2 += iComputeDoubleSize;
                    }
                    break;
                case 12:
                    if (isFieldPresent(t2, i3)) {
                        iComputeDoubleSize = CodedOutputStream.computeEnumSize(iNumberAt, UnsafeUtil.getInt(t2, jOffset));
                        i2 += iComputeDoubleSize;
                    }
                    break;
                case 13:
                    if (isFieldPresent(t2, i3)) {
                        iComputeDoubleSize = CodedOutputStream.computeSFixed32Size(iNumberAt, 0);
                        i2 += iComputeDoubleSize;
                    }
                    break;
                case 14:
                    if (isFieldPresent(t2, i3)) {
                        iComputeDoubleSize = CodedOutputStream.computeSFixed64Size(iNumberAt, 0L);
                        i2 += iComputeDoubleSize;
                    }
                    break;
                case 15:
                    if (isFieldPresent(t2, i3)) {
                        iComputeDoubleSize = CodedOutputStream.computeSInt32Size(iNumberAt, UnsafeUtil.getInt(t2, jOffset));
                        i2 += iComputeDoubleSize;
                    }
                    break;
                case 16:
                    if (isFieldPresent(t2, i3)) {
                        iComputeDoubleSize = CodedOutputStream.computeSInt64Size(iNumberAt, UnsafeUtil.getLong(t2, jOffset));
                        i2 += iComputeDoubleSize;
                    }
                    break;
                case 17:
                    if (isFieldPresent(t2, i3)) {
                        iComputeDoubleSize = CodedOutputStream.computeGroupSize(iNumberAt, (MessageLite) UnsafeUtil.getObject(t2, jOffset), getMessageFieldSchema(i3));
                        i2 += iComputeDoubleSize;
                    }
                    break;
                case 18:
                    iComputeDoubleSize = SchemaUtil.computeSizeFixed64List(iNumberAt, listAt(t2, jOffset), false);
                    i2 += iComputeDoubleSize;
                    break;
                case 19:
                    iComputeDoubleSize = SchemaUtil.computeSizeFixed32List(iNumberAt, listAt(t2, jOffset), false);
                    i2 += iComputeDoubleSize;
                    break;
                case 20:
                    iComputeDoubleSize = SchemaUtil.computeSizeInt64List(iNumberAt, listAt(t2, jOffset), false);
                    i2 += iComputeDoubleSize;
                    break;
                case 21:
                    iComputeDoubleSize = SchemaUtil.computeSizeUInt64List(iNumberAt, listAt(t2, jOffset), false);
                    i2 += iComputeDoubleSize;
                    break;
                case 22:
                    iComputeDoubleSize = SchemaUtil.computeSizeInt32List(iNumberAt, listAt(t2, jOffset), false);
                    i2 += iComputeDoubleSize;
                    break;
                case 23:
                    iComputeDoubleSize = SchemaUtil.computeSizeFixed64List(iNumberAt, listAt(t2, jOffset), false);
                    i2 += iComputeDoubleSize;
                    break;
                case 24:
                    iComputeDoubleSize = SchemaUtil.computeSizeFixed32List(iNumberAt, listAt(t2, jOffset), false);
                    i2 += iComputeDoubleSize;
                    break;
                case 25:
                    iComputeDoubleSize = SchemaUtil.computeSizeBoolList(iNumberAt, listAt(t2, jOffset), false);
                    i2 += iComputeDoubleSize;
                    break;
                case 26:
                    iComputeDoubleSize = SchemaUtil.computeSizeStringList(iNumberAt, listAt(t2, jOffset));
                    i2 += iComputeDoubleSize;
                    break;
                case DescriptorProtos.FileOptions.JAVA_STRING_CHECK_UTF8_FIELD_NUMBER /* 27 */:
                    iComputeDoubleSize = SchemaUtil.computeSizeMessageList(iNumberAt, listAt(t2, jOffset), getMessageFieldSchema(i3));
                    i2 += iComputeDoubleSize;
                    break;
                case r.f2680j /* 28 */:
                    iComputeDoubleSize = SchemaUtil.computeSizeByteStringList(iNumberAt, listAt(t2, jOffset));
                    i2 += iComputeDoubleSize;
                    break;
                case 29:
                    iComputeDoubleSize = SchemaUtil.computeSizeUInt32List(iNumberAt, listAt(t2, jOffset), false);
                    i2 += iComputeDoubleSize;
                    break;
                case 30:
                    iComputeDoubleSize = SchemaUtil.computeSizeEnumList(iNumberAt, listAt(t2, jOffset), false);
                    i2 += iComputeDoubleSize;
                    break;
                case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                    iComputeDoubleSize = SchemaUtil.computeSizeFixed32List(iNumberAt, listAt(t2, jOffset), false);
                    i2 += iComputeDoubleSize;
                    break;
                case 32:
                    iComputeDoubleSize = SchemaUtil.computeSizeFixed64List(iNumberAt, listAt(t2, jOffset), false);
                    i2 += iComputeDoubleSize;
                    break;
                case 33:
                    iComputeDoubleSize = SchemaUtil.computeSizeSInt32List(iNumberAt, listAt(t2, jOffset), false);
                    i2 += iComputeDoubleSize;
                    break;
                case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                    iComputeDoubleSize = SchemaUtil.computeSizeSInt64List(iNumberAt, listAt(t2, jOffset), false);
                    i2 += iComputeDoubleSize;
                    break;
                case 35:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeFixed64ListNoTag((List) unsafe.getObject(t2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t2, i4, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeDoubleSize = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i2 += iComputeDoubleSize;
                    }
                    break;
                case DescriptorProtos.FileOptions.OBJC_CLASS_PREFIX_FIELD_NUMBER /* 36 */:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeFixed32ListNoTag((List) unsafe.getObject(t2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t2, i4, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeDoubleSize = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i2 += iComputeDoubleSize;
                    }
                    break;
                case DescriptorProtos.FileOptions.CSHARP_NAMESPACE_FIELD_NUMBER /* 37 */:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeInt64ListNoTag((List) unsafe.getObject(t2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t2, i4, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeDoubleSize = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i2 += iComputeDoubleSize;
                    }
                    break;
                case 38:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeUInt64ListNoTag((List) unsafe.getObject(t2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t2, i4, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeDoubleSize = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i2 += iComputeDoubleSize;
                    }
                    break;
                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeInt32ListNoTag((List) unsafe.getObject(t2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t2, i4, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeDoubleSize = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i2 += iComputeDoubleSize;
                    }
                    break;
                case DescriptorProtos.FileOptions.PHP_CLASS_PREFIX_FIELD_NUMBER /* 40 */:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeFixed64ListNoTag((List) unsafe.getObject(t2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t2, i4, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeDoubleSize = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i2 += iComputeDoubleSize;
                    }
                    break;
                case DescriptorProtos.FileOptions.PHP_NAMESPACE_FIELD_NUMBER /* 41 */:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeFixed32ListNoTag((List) unsafe.getObject(t2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t2, i4, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeDoubleSize = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i2 += iComputeDoubleSize;
                    }
                    break;
                case DescriptorProtos.FileOptions.PHP_GENERIC_SERVICES_FIELD_NUMBER /* 42 */:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeBoolListNoTag((List) unsafe.getObject(t2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t2, i4, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeDoubleSize = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i2 += iComputeDoubleSize;
                    }
                    break;
                case 43:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeUInt32ListNoTag((List) unsafe.getObject(t2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t2, i4, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeDoubleSize = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i2 += iComputeDoubleSize;
                    }
                    break;
                case DescriptorProtos.FileOptions.PHP_METADATA_NAMESPACE_FIELD_NUMBER /* 44 */:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeEnumListNoTag((List) unsafe.getObject(t2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t2, i4, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeDoubleSize = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i2 += iComputeDoubleSize;
                    }
                    break;
                case DescriptorProtos.FileOptions.RUBY_PACKAGE_FIELD_NUMBER /* 45 */:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeFixed32ListNoTag((List) unsafe.getObject(t2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t2, i4, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeDoubleSize = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i2 += iComputeDoubleSize;
                    }
                    break;
                case 46:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeFixed64ListNoTag((List) unsafe.getObject(t2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t2, i4, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeDoubleSize = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i2 += iComputeDoubleSize;
                    }
                    break;
                case 47:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeSInt32ListNoTag((List) unsafe.getObject(t2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t2, i4, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeDoubleSize = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i2 += iComputeDoubleSize;
                    }
                    break;
                case 48:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeSInt64ListNoTag((List) unsafe.getObject(t2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t2, i4, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeDoubleSize = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i2 += iComputeDoubleSize;
                    }
                    break;
                case 49:
                    iComputeDoubleSize = SchemaUtil.computeSizeGroupList(iNumberAt, listAt(t2, jOffset), getMessageFieldSchema(i3));
                    i2 += iComputeDoubleSize;
                    break;
                case 50:
                    iComputeDoubleSize = this.mapFieldSchema.getSerializedSize(iNumberAt, UnsafeUtil.getObject(t2, jOffset), getMapFieldDefaultEntry(i3));
                    i2 += iComputeDoubleSize;
                    break;
                case ONEOF_TYPE_OFFSET /* 51 */:
                    if (isOneofPresent(t2, iNumberAt, i3)) {
                        iComputeDoubleSize = CodedOutputStream.computeDoubleSize(iNumberAt, 0.0d);
                        i2 += iComputeDoubleSize;
                    }
                    break;
                case 52:
                    if (isOneofPresent(t2, iNumberAt, i3)) {
                        iComputeDoubleSize = CodedOutputStream.computeFloatSize(iNumberAt, 0.0f);
                        i2 += iComputeDoubleSize;
                    }
                    break;
                case 53:
                    if (isOneofPresent(t2, iNumberAt, i3)) {
                        iComputeDoubleSize = CodedOutputStream.computeInt64Size(iNumberAt, oneofLongAt(t2, jOffset));
                        i2 += iComputeDoubleSize;
                    }
                    break;
                case 54:
                    if (isOneofPresent(t2, iNumberAt, i3)) {
                        iComputeDoubleSize = CodedOutputStream.computeUInt64Size(iNumberAt, oneofLongAt(t2, jOffset));
                        i2 += iComputeDoubleSize;
                    }
                    break;
                case 55:
                    if (isOneofPresent(t2, iNumberAt, i3)) {
                        iComputeDoubleSize = CodedOutputStream.computeInt32Size(iNumberAt, oneofIntAt(t2, jOffset));
                        i2 += iComputeDoubleSize;
                    }
                    break;
                case 56:
                    if (isOneofPresent(t2, iNumberAt, i3)) {
                        iComputeDoubleSize = CodedOutputStream.computeFixed64Size(iNumberAt, 0L);
                        i2 += iComputeDoubleSize;
                    }
                    break;
                case 57:
                    if (isOneofPresent(t2, iNumberAt, i3)) {
                        iComputeDoubleSize = CodedOutputStream.computeFixed32Size(iNumberAt, 0);
                        i2 += iComputeDoubleSize;
                    }
                    break;
                case 58:
                    if (isOneofPresent(t2, iNumberAt, i3)) {
                        iComputeDoubleSize = CodedOutputStream.computeBoolSize(iNumberAt, true);
                        i2 += iComputeDoubleSize;
                    }
                    break;
                case 59:
                    if (isOneofPresent(t2, iNumberAt, i3)) {
                        Object object2 = UnsafeUtil.getObject(t2, jOffset);
                        iComputeDoubleSize = object2 instanceof ByteString ? CodedOutputStream.computeBytesSize(iNumberAt, (ByteString) object2) : CodedOutputStream.computeStringSize(iNumberAt, (String) object2);
                        i2 += iComputeDoubleSize;
                    }
                    break;
                case 60:
                    if (isOneofPresent(t2, iNumberAt, i3)) {
                        iComputeDoubleSize = SchemaUtil.computeSizeMessage(iNumberAt, UnsafeUtil.getObject(t2, jOffset), getMessageFieldSchema(i3));
                        i2 += iComputeDoubleSize;
                    }
                    break;
                case 61:
                    if (isOneofPresent(t2, iNumberAt, i3)) {
                        iComputeDoubleSize = CodedOutputStream.computeBytesSize(iNumberAt, (ByteString) UnsafeUtil.getObject(t2, jOffset));
                        i2 += iComputeDoubleSize;
                    }
                    break;
                case 62:
                    if (isOneofPresent(t2, iNumberAt, i3)) {
                        iComputeDoubleSize = CodedOutputStream.computeUInt32Size(iNumberAt, oneofIntAt(t2, jOffset));
                        i2 += iComputeDoubleSize;
                    }
                    break;
                case 63:
                    if (isOneofPresent(t2, iNumberAt, i3)) {
                        iComputeDoubleSize = CodedOutputStream.computeEnumSize(iNumberAt, oneofIntAt(t2, jOffset));
                        i2 += iComputeDoubleSize;
                    }
                    break;
                case 64:
                    if (isOneofPresent(t2, iNumberAt, i3)) {
                        iComputeDoubleSize = CodedOutputStream.computeSFixed32Size(iNumberAt, 0);
                        i2 += iComputeDoubleSize;
                    }
                    break;
                case 65:
                    if (isOneofPresent(t2, iNumberAt, i3)) {
                        iComputeDoubleSize = CodedOutputStream.computeSFixed64Size(iNumberAt, 0L);
                        i2 += iComputeDoubleSize;
                    }
                    break;
                case 66:
                    if (isOneofPresent(t2, iNumberAt, i3)) {
                        iComputeDoubleSize = CodedOutputStream.computeSInt32Size(iNumberAt, oneofIntAt(t2, jOffset));
                        i2 += iComputeDoubleSize;
                    }
                    break;
                case 67:
                    if (isOneofPresent(t2, iNumberAt, i3)) {
                        iComputeDoubleSize = CodedOutputStream.computeSInt64Size(iNumberAt, oneofLongAt(t2, jOffset));
                        i2 += iComputeDoubleSize;
                    }
                    break;
                case 68:
                    if (isOneofPresent(t2, iNumberAt, i3)) {
                        iComputeDoubleSize = CodedOutputStream.computeGroupSize(iNumberAt, (MessageLite) UnsafeUtil.getObject(t2, jOffset), getMessageFieldSchema(i3));
                        i2 += iComputeDoubleSize;
                    }
                    break;
            }
        }
        return i2 + getUnknownFieldsSerializedSize(this.unknownFieldSchema, t2);
    }

    private <UT, UB> int getUnknownFieldsSerializedSize(UnknownFieldSchema<UT, UB> unknownFieldSchema, T t2) {
        return unknownFieldSchema.getSerializedSize(unknownFieldSchema.getFromMessage(t2));
    }

    private static <T> int intAt(T t2, long j2) {
        return UnsafeUtil.getInt(t2, j2);
    }

    private static boolean isEnforceUtf8(int i2) {
        return (i2 & ENFORCE_UTF8_MASK) != 0;
    }

    private boolean isFieldPresent(T t2, int i2, int i3, int i4) {
        if (this.proto3) {
            return isFieldPresent(t2, i2);
        }
        return (i3 & i4) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <N> boolean isListInitialized(Object obj, int i2, int i3) {
        List list = (List) UnsafeUtil.getObject(obj, offset(i2));
        if (list.isEmpty()) {
            return true;
        }
        Schema messageFieldSchema = getMessageFieldSchema(i3);
        for (int i4 = 0; i4 < list.size(); i4++) {
            if (!messageFieldSchema.isInitialized(list.get(i4))) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [com.google.protobuf.Schema] */
    private boolean isMapInitialized(T t2, int i2, int i3) {
        Map<?, ?> mapForMapData = this.mapFieldSchema.forMapData(UnsafeUtil.getObject(t2, offset(i2)));
        if (mapForMapData.isEmpty()) {
            return true;
        }
        if (this.mapFieldSchema.forMapMetadata(getMapFieldDefaultEntry(i3)).valueType.getJavaType() != WireFormat.JavaType.MESSAGE) {
            return true;
        }
        ?? SchemaFor = 0;
        for (Object obj : mapForMapData.values()) {
            if (SchemaFor == 0) {
                SchemaFor = SchemaFor;
                SchemaFor = Protobuf.getInstance().schemaFor((Class) obj.getClass());
            }
            SchemaFor = SchemaFor;
            if (!SchemaFor.isInitialized(obj)) {
                return false;
            }
        }
        return true;
    }

    private boolean isOneofCaseEqual(T t2, T t3, int i2) {
        long jPresenceMaskAndOffsetAt = presenceMaskAndOffsetAt(i2) & OFFSET_MASK;
        return UnsafeUtil.getInt(t2, jPresenceMaskAndOffsetAt) == UnsafeUtil.getInt(t3, jPresenceMaskAndOffsetAt);
    }

    private boolean isOneofPresent(T t2, int i2, int i3) {
        return UnsafeUtil.getInt(t2, (long) (presenceMaskAndOffsetAt(i3) & OFFSET_MASK)) == i2;
    }

    private static boolean isRequired(int i2) {
        return (i2 & REQUIRED_MASK) != 0;
    }

    private static List<?> listAt(Object obj, long j2) {
        return (List) UnsafeUtil.getObject(obj, j2);
    }

    private static <T> long longAt(T t2, long j2) {
        return UnsafeUtil.getLong(t2, j2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <UT, UB, ET extends FieldSet.FieldDescriptorLite<ET>> void mergeFromHelper(UnknownFieldSchema<UT, UB> unknownFieldSchema, ExtensionSchema<ET> extensionSchema, T t2, Reader reader, ExtensionRegistryLite extensionRegistryLite) {
        Object objFilterMapUnknownEnumValues = null;
        Object mutableExtensions = null;
        while (true) {
            try {
                int fieldNumber = reader.getFieldNumber();
                int iPositionForFieldNumber = positionForFieldNumber(fieldNumber);
                if (iPositionForFieldNumber >= 0) {
                    int iTypeAndOffsetAt = typeAndOffsetAt(iPositionForFieldNumber);
                    try {
                        switch (type(iTypeAndOffsetAt)) {
                            case 0:
                                UnsafeUtil.putDouble(t2, offset(iTypeAndOffsetAt), reader.readDouble());
                                setFieldPresent(t2, iPositionForFieldNumber);
                                break;
                            case 1:
                                UnsafeUtil.putFloat(t2, offset(iTypeAndOffsetAt), reader.readFloat());
                                setFieldPresent(t2, iPositionForFieldNumber);
                                break;
                            case 2:
                                UnsafeUtil.putLong(t2, offset(iTypeAndOffsetAt), reader.readInt64());
                                setFieldPresent(t2, iPositionForFieldNumber);
                                break;
                            case 3:
                                UnsafeUtil.putLong(t2, offset(iTypeAndOffsetAt), reader.readUInt64());
                                setFieldPresent(t2, iPositionForFieldNumber);
                                break;
                            case 4:
                                UnsafeUtil.putInt(t2, offset(iTypeAndOffsetAt), reader.readInt32());
                                setFieldPresent(t2, iPositionForFieldNumber);
                                break;
                            case 5:
                                UnsafeUtil.putLong(t2, offset(iTypeAndOffsetAt), reader.readFixed64());
                                setFieldPresent(t2, iPositionForFieldNumber);
                                break;
                            case 6:
                                UnsafeUtil.putInt(t2, offset(iTypeAndOffsetAt), reader.readFixed32());
                                setFieldPresent(t2, iPositionForFieldNumber);
                                break;
                            case 7:
                                UnsafeUtil.putBoolean(t2, offset(iTypeAndOffsetAt), reader.readBool());
                                setFieldPresent(t2, iPositionForFieldNumber);
                                break;
                            case 8:
                                readString(t2, iTypeAndOffsetAt, reader);
                                setFieldPresent(t2, iPositionForFieldNumber);
                                break;
                            case 9:
                                if (isFieldPresent(t2, iPositionForFieldNumber)) {
                                    UnsafeUtil.putObject(t2, offset(iTypeAndOffsetAt), Internal.mergeMessage(UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), reader.readMessageBySchemaWithCheck(getMessageFieldSchema(iPositionForFieldNumber), extensionRegistryLite)));
                                } else {
                                    UnsafeUtil.putObject(t2, offset(iTypeAndOffsetAt), reader.readMessageBySchemaWithCheck(getMessageFieldSchema(iPositionForFieldNumber), extensionRegistryLite));
                                    setFieldPresent(t2, iPositionForFieldNumber);
                                }
                                break;
                            case 10:
                                UnsafeUtil.putObject(t2, offset(iTypeAndOffsetAt), reader.readBytes());
                                setFieldPresent(t2, iPositionForFieldNumber);
                                break;
                            case 11:
                                UnsafeUtil.putInt(t2, offset(iTypeAndOffsetAt), reader.readUInt32());
                                setFieldPresent(t2, iPositionForFieldNumber);
                                break;
                            case 12:
                                int i2 = reader.readEnum();
                                Internal.EnumVerifier enumFieldVerifier = getEnumFieldVerifier(iPositionForFieldNumber);
                                if (enumFieldVerifier == null || enumFieldVerifier.isInRange(i2)) {
                                    UnsafeUtil.putInt(t2, offset(iTypeAndOffsetAt), i2);
                                    setFieldPresent(t2, iPositionForFieldNumber);
                                } else {
                                    objFilterMapUnknownEnumValues = SchemaUtil.storeUnknownEnum(fieldNumber, i2, objFilterMapUnknownEnumValues, unknownFieldSchema);
                                }
                                break;
                            case 13:
                                UnsafeUtil.putInt(t2, offset(iTypeAndOffsetAt), reader.readSFixed32());
                                setFieldPresent(t2, iPositionForFieldNumber);
                                break;
                            case 14:
                                UnsafeUtil.putLong(t2, offset(iTypeAndOffsetAt), reader.readSFixed64());
                                setFieldPresent(t2, iPositionForFieldNumber);
                                break;
                            case 15:
                                UnsafeUtil.putInt(t2, offset(iTypeAndOffsetAt), reader.readSInt32());
                                setFieldPresent(t2, iPositionForFieldNumber);
                                break;
                            case 16:
                                UnsafeUtil.putLong(t2, offset(iTypeAndOffsetAt), reader.readSInt64());
                                setFieldPresent(t2, iPositionForFieldNumber);
                                break;
                            case 17:
                                if (isFieldPresent(t2, iPositionForFieldNumber)) {
                                    UnsafeUtil.putObject(t2, offset(iTypeAndOffsetAt), Internal.mergeMessage(UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), reader.readGroupBySchemaWithCheck(getMessageFieldSchema(iPositionForFieldNumber), extensionRegistryLite)));
                                } else {
                                    UnsafeUtil.putObject(t2, offset(iTypeAndOffsetAt), reader.readGroupBySchemaWithCheck(getMessageFieldSchema(iPositionForFieldNumber), extensionRegistryLite));
                                    setFieldPresent(t2, iPositionForFieldNumber);
                                }
                                break;
                            case 18:
                                reader.readDoubleList(this.listFieldSchema.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                break;
                            case 19:
                                reader.readFloatList(this.listFieldSchema.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                break;
                            case 20:
                                reader.readInt64List(this.listFieldSchema.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                break;
                            case 21:
                                reader.readUInt64List(this.listFieldSchema.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                break;
                            case 22:
                                reader.readInt32List(this.listFieldSchema.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                break;
                            case 23:
                                reader.readFixed64List(this.listFieldSchema.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                break;
                            case 24:
                                reader.readFixed32List(this.listFieldSchema.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                break;
                            case 25:
                                reader.readBoolList(this.listFieldSchema.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                break;
                            case 26:
                                readStringList(t2, iTypeAndOffsetAt, reader);
                                break;
                            case DescriptorProtos.FileOptions.JAVA_STRING_CHECK_UTF8_FIELD_NUMBER /* 27 */:
                                readMessageList(t2, iTypeAndOffsetAt, reader, getMessageFieldSchema(iPositionForFieldNumber), extensionRegistryLite);
                                break;
                            case r.f2680j /* 28 */:
                                reader.readBytesList(this.listFieldSchema.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                break;
                            case 29:
                                reader.readUInt32List(this.listFieldSchema.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                break;
                            case 30:
                                List<Integer> listMutableListAt = this.listFieldSchema.mutableListAt(t2, offset(iTypeAndOffsetAt));
                                reader.readEnumList(listMutableListAt);
                                objFilterMapUnknownEnumValues = SchemaUtil.filterUnknownEnumList(fieldNumber, listMutableListAt, getEnumFieldVerifier(iPositionForFieldNumber), objFilterMapUnknownEnumValues, unknownFieldSchema);
                                break;
                            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                                reader.readSFixed32List(this.listFieldSchema.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                break;
                            case 32:
                                reader.readSFixed64List(this.listFieldSchema.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                break;
                            case 33:
                                reader.readSInt32List(this.listFieldSchema.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                break;
                            case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                                reader.readSInt64List(this.listFieldSchema.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                break;
                            case 35:
                                reader.readDoubleList(this.listFieldSchema.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                break;
                            case DescriptorProtos.FileOptions.OBJC_CLASS_PREFIX_FIELD_NUMBER /* 36 */:
                                reader.readFloatList(this.listFieldSchema.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                break;
                            case DescriptorProtos.FileOptions.CSHARP_NAMESPACE_FIELD_NUMBER /* 37 */:
                                reader.readInt64List(this.listFieldSchema.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                break;
                            case 38:
                                reader.readUInt64List(this.listFieldSchema.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                break;
                            case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                                reader.readInt32List(this.listFieldSchema.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                break;
                            case DescriptorProtos.FileOptions.PHP_CLASS_PREFIX_FIELD_NUMBER /* 40 */:
                                reader.readFixed64List(this.listFieldSchema.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                break;
                            case DescriptorProtos.FileOptions.PHP_NAMESPACE_FIELD_NUMBER /* 41 */:
                                reader.readFixed32List(this.listFieldSchema.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                break;
                            case DescriptorProtos.FileOptions.PHP_GENERIC_SERVICES_FIELD_NUMBER /* 42 */:
                                reader.readBoolList(this.listFieldSchema.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                break;
                            case 43:
                                reader.readUInt32List(this.listFieldSchema.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                break;
                            case DescriptorProtos.FileOptions.PHP_METADATA_NAMESPACE_FIELD_NUMBER /* 44 */:
                                List<Integer> listMutableListAt2 = this.listFieldSchema.mutableListAt(t2, offset(iTypeAndOffsetAt));
                                reader.readEnumList(listMutableListAt2);
                                objFilterMapUnknownEnumValues = SchemaUtil.filterUnknownEnumList(fieldNumber, listMutableListAt2, getEnumFieldVerifier(iPositionForFieldNumber), objFilterMapUnknownEnumValues, unknownFieldSchema);
                                break;
                            case DescriptorProtos.FileOptions.RUBY_PACKAGE_FIELD_NUMBER /* 45 */:
                                reader.readSFixed32List(this.listFieldSchema.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                break;
                            case 46:
                                reader.readSFixed64List(this.listFieldSchema.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                break;
                            case 47:
                                reader.readSInt32List(this.listFieldSchema.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                break;
                            case 48:
                                reader.readSInt64List(this.listFieldSchema.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                break;
                            case 49:
                                readGroupList(t2, offset(iTypeAndOffsetAt), reader, getMessageFieldSchema(iPositionForFieldNumber), extensionRegistryLite);
                                break;
                            case 50:
                                mergeMap(t2, iPositionForFieldNumber, getMapFieldDefaultEntry(iPositionForFieldNumber), extensionRegistryLite, reader);
                                break;
                            case ONEOF_TYPE_OFFSET /* 51 */:
                                UnsafeUtil.putObject(t2, offset(iTypeAndOffsetAt), Double.valueOf(reader.readDouble()));
                                setOneofPresent(t2, fieldNumber, iPositionForFieldNumber);
                                break;
                            case 52:
                                UnsafeUtil.putObject(t2, offset(iTypeAndOffsetAt), Float.valueOf(reader.readFloat()));
                                setOneofPresent(t2, fieldNumber, iPositionForFieldNumber);
                                break;
                            case 53:
                                UnsafeUtil.putObject(t2, offset(iTypeAndOffsetAt), Long.valueOf(reader.readInt64()));
                                setOneofPresent(t2, fieldNumber, iPositionForFieldNumber);
                                break;
                            case 54:
                                UnsafeUtil.putObject(t2, offset(iTypeAndOffsetAt), Long.valueOf(reader.readUInt64()));
                                setOneofPresent(t2, fieldNumber, iPositionForFieldNumber);
                                break;
                            case 55:
                                UnsafeUtil.putObject(t2, offset(iTypeAndOffsetAt), Integer.valueOf(reader.readInt32()));
                                setOneofPresent(t2, fieldNumber, iPositionForFieldNumber);
                                break;
                            case 56:
                                UnsafeUtil.putObject(t2, offset(iTypeAndOffsetAt), Long.valueOf(reader.readFixed64()));
                                setOneofPresent(t2, fieldNumber, iPositionForFieldNumber);
                                break;
                            case 57:
                                UnsafeUtil.putObject(t2, offset(iTypeAndOffsetAt), Integer.valueOf(reader.readFixed32()));
                                setOneofPresent(t2, fieldNumber, iPositionForFieldNumber);
                                break;
                            case 58:
                                UnsafeUtil.putObject(t2, offset(iTypeAndOffsetAt), Boolean.valueOf(reader.readBool()));
                                setOneofPresent(t2, fieldNumber, iPositionForFieldNumber);
                                break;
                            case 59:
                                readString(t2, iTypeAndOffsetAt, reader);
                                setOneofPresent(t2, fieldNumber, iPositionForFieldNumber);
                                break;
                            case 60:
                                if (isOneofPresent(t2, fieldNumber, iPositionForFieldNumber)) {
                                    UnsafeUtil.putObject(t2, offset(iTypeAndOffsetAt), Internal.mergeMessage(UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), reader.readMessageBySchemaWithCheck(getMessageFieldSchema(iPositionForFieldNumber), extensionRegistryLite)));
                                } else {
                                    UnsafeUtil.putObject(t2, offset(iTypeAndOffsetAt), reader.readMessageBySchemaWithCheck(getMessageFieldSchema(iPositionForFieldNumber), extensionRegistryLite));
                                    setFieldPresent(t2, iPositionForFieldNumber);
                                }
                                setOneofPresent(t2, fieldNumber, iPositionForFieldNumber);
                                break;
                            case 61:
                                UnsafeUtil.putObject(t2, offset(iTypeAndOffsetAt), reader.readBytes());
                                setOneofPresent(t2, fieldNumber, iPositionForFieldNumber);
                                break;
                            case 62:
                                UnsafeUtil.putObject(t2, offset(iTypeAndOffsetAt), Integer.valueOf(reader.readUInt32()));
                                setOneofPresent(t2, fieldNumber, iPositionForFieldNumber);
                                break;
                            case 63:
                                int i3 = reader.readEnum();
                                Internal.EnumVerifier enumFieldVerifier2 = getEnumFieldVerifier(iPositionForFieldNumber);
                                if (enumFieldVerifier2 == null || enumFieldVerifier2.isInRange(i3)) {
                                    UnsafeUtil.putObject(t2, offset(iTypeAndOffsetAt), Integer.valueOf(i3));
                                    setOneofPresent(t2, fieldNumber, iPositionForFieldNumber);
                                } else {
                                    objFilterMapUnknownEnumValues = SchemaUtil.storeUnknownEnum(fieldNumber, i3, objFilterMapUnknownEnumValues, unknownFieldSchema);
                                }
                                break;
                            case 64:
                                UnsafeUtil.putObject(t2, offset(iTypeAndOffsetAt), Integer.valueOf(reader.readSFixed32()));
                                setOneofPresent(t2, fieldNumber, iPositionForFieldNumber);
                                break;
                            case 65:
                                UnsafeUtil.putObject(t2, offset(iTypeAndOffsetAt), Long.valueOf(reader.readSFixed64()));
                                setOneofPresent(t2, fieldNumber, iPositionForFieldNumber);
                                break;
                            case 66:
                                UnsafeUtil.putObject(t2, offset(iTypeAndOffsetAt), Integer.valueOf(reader.readSInt32()));
                                setOneofPresent(t2, fieldNumber, iPositionForFieldNumber);
                                break;
                            case 67:
                                UnsafeUtil.putObject(t2, offset(iTypeAndOffsetAt), Long.valueOf(reader.readSInt64()));
                                setOneofPresent(t2, fieldNumber, iPositionForFieldNumber);
                                break;
                            case 68:
                                UnsafeUtil.putObject(t2, offset(iTypeAndOffsetAt), reader.readGroupBySchemaWithCheck(getMessageFieldSchema(iPositionForFieldNumber), extensionRegistryLite));
                                setOneofPresent(t2, fieldNumber, iPositionForFieldNumber);
                                break;
                            default:
                                if (objFilterMapUnknownEnumValues == null) {
                                    objFilterMapUnknownEnumValues = unknownFieldSchema.newBuilder();
                                }
                                if (!unknownFieldSchema.mergeOneFieldFrom(objFilterMapUnknownEnumValues, reader)) {
                                    for (int i4 = this.checkInitializedCount; i4 < this.repeatedFieldOffsetStart; i4++) {
                                        objFilterMapUnknownEnumValues = filterMapUnknownEnumValues(t2, this.intArray[i4], objFilterMapUnknownEnumValues, unknownFieldSchema);
                                    }
                                    if (objFilterMapUnknownEnumValues != null) {
                                        unknownFieldSchema.setBuilderToMessage(t2, objFilterMapUnknownEnumValues);
                                        return;
                                    }
                                    return;
                                }
                                break;
                                break;
                        }
                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused) {
                        if (!unknownFieldSchema.shouldDiscardUnknownFields(reader)) {
                            if (objFilterMapUnknownEnumValues == null) {
                                objFilterMapUnknownEnumValues = unknownFieldSchema.getBuilderFromMessage(t2);
                            }
                            if (!unknownFieldSchema.mergeOneFieldFrom(objFilterMapUnknownEnumValues, reader)) {
                                for (int i5 = this.checkInitializedCount; i5 < this.repeatedFieldOffsetStart; i5++) {
                                    objFilterMapUnknownEnumValues = filterMapUnknownEnumValues(t2, this.intArray[i5], objFilterMapUnknownEnumValues, unknownFieldSchema);
                                }
                                if (objFilterMapUnknownEnumValues != null) {
                                    unknownFieldSchema.setBuilderToMessage(t2, objFilterMapUnknownEnumValues);
                                    return;
                                }
                                return;
                            }
                        } else if (!reader.skipField()) {
                            for (int i6 = this.checkInitializedCount; i6 < this.repeatedFieldOffsetStart; i6++) {
                                objFilterMapUnknownEnumValues = filterMapUnknownEnumValues(t2, this.intArray[i6], objFilterMapUnknownEnumValues, unknownFieldSchema);
                            }
                            if (objFilterMapUnknownEnumValues != null) {
                                unknownFieldSchema.setBuilderToMessage(t2, objFilterMapUnknownEnumValues);
                                return;
                            }
                            return;
                        }
                    }
                } else {
                    if (fieldNumber == Integer.MAX_VALUE) {
                        for (int i7 = this.checkInitializedCount; i7 < this.repeatedFieldOffsetStart; i7++) {
                            objFilterMapUnknownEnumValues = filterMapUnknownEnumValues(t2, this.intArray[i7], objFilterMapUnknownEnumValues, unknownFieldSchema);
                        }
                        if (objFilterMapUnknownEnumValues != null) {
                            unknownFieldSchema.setBuilderToMessage(t2, objFilterMapUnknownEnumValues);
                            return;
                        }
                        return;
                    }
                    Object objFindExtensionByNumber = !this.hasExtensions ? null : extensionSchema.findExtensionByNumber(extensionRegistryLite, this.defaultInstance, fieldNumber);
                    if (objFindExtensionByNumber != null) {
                        if (mutableExtensions == null) {
                            mutableExtensions = extensionSchema.getMutableExtensions(t2);
                        }
                        objFilterMapUnknownEnumValues = extensionSchema.parseExtension(reader, objFindExtensionByNumber, extensionRegistryLite, mutableExtensions, objFilterMapUnknownEnumValues, unknownFieldSchema);
                    } else if (!unknownFieldSchema.shouldDiscardUnknownFields(reader)) {
                        if (objFilterMapUnknownEnumValues == null) {
                            objFilterMapUnknownEnumValues = unknownFieldSchema.getBuilderFromMessage(t2);
                        }
                        if (unknownFieldSchema.mergeOneFieldFrom(objFilterMapUnknownEnumValues, reader)) {
                        }
                    } else if (reader.skipField()) {
                    }
                }
            } catch (Throwable th) {
                for (int i8 = this.checkInitializedCount; i8 < this.repeatedFieldOffsetStart; i8++) {
                    objFilterMapUnknownEnumValues = filterMapUnknownEnumValues(t2, this.intArray[i8], objFilterMapUnknownEnumValues, unknownFieldSchema);
                }
                if (objFilterMapUnknownEnumValues != null) {
                    unknownFieldSchema.setBuilderToMessage(t2, objFilterMapUnknownEnumValues);
                }
                throw th;
            }
        }
        for (int i9 = this.checkInitializedCount; i9 < this.repeatedFieldOffsetStart; i9++) {
            objFilterMapUnknownEnumValues = filterMapUnknownEnumValues(t2, this.intArray[i9], objFilterMapUnknownEnumValues, unknownFieldSchema);
        }
        if (objFilterMapUnknownEnumValues != null) {
            unknownFieldSchema.setBuilderToMessage(t2, objFilterMapUnknownEnumValues);
        }
    }

    private final <K, V> void mergeMap(Object obj, int i2, Object obj2, ExtensionRegistryLite extensionRegistryLite, Reader reader) {
        long jOffset = offset(typeAndOffsetAt(i2));
        Object object = UnsafeUtil.getObject(obj, jOffset);
        if (object == null) {
            object = this.mapFieldSchema.newMapField(obj2);
            UnsafeUtil.putObject(obj, jOffset, object);
        } else if (this.mapFieldSchema.isImmutable(object)) {
            Object objNewMapField = this.mapFieldSchema.newMapField(obj2);
            this.mapFieldSchema.mergeFrom(objNewMapField, object);
            UnsafeUtil.putObject(obj, jOffset, objNewMapField);
            object = objNewMapField;
        }
        reader.readMap(this.mapFieldSchema.forMutableMapData(object), this.mapFieldSchema.forMapMetadata(obj2), extensionRegistryLite);
    }

    private void mergeMessage(T t2, T t3, int i2) {
        long jOffset = offset(typeAndOffsetAt(i2));
        if (isFieldPresent(t3, i2)) {
            Object object = UnsafeUtil.getObject(t2, jOffset);
            Object object2 = UnsafeUtil.getObject(t3, jOffset);
            if (object != null && object2 != null) {
                UnsafeUtil.putObject(t2, jOffset, Internal.mergeMessage(object, object2));
                setFieldPresent(t2, i2);
            } else if (object2 != null) {
                UnsafeUtil.putObject(t2, jOffset, object2);
                setFieldPresent(t2, i2);
            }
        }
    }

    private void mergeOneofMessage(T t2, T t3, int i2) {
        int iTypeAndOffsetAt = typeAndOffsetAt(i2);
        int iNumberAt = numberAt(i2);
        long jOffset = offset(iTypeAndOffsetAt);
        if (isOneofPresent(t3, iNumberAt, i2)) {
            Object object = UnsafeUtil.getObject(t2, jOffset);
            Object object2 = UnsafeUtil.getObject(t3, jOffset);
            if (object != null && object2 != null) {
                UnsafeUtil.putObject(t2, jOffset, Internal.mergeMessage(object, object2));
                setOneofPresent(t2, iNumberAt, i2);
            } else if (object2 != null) {
                UnsafeUtil.putObject(t2, jOffset, object2);
                setOneofPresent(t2, iNumberAt, i2);
            }
        }
    }

    private void mergeSingleField(T t2, T t3, int i2) {
        int iTypeAndOffsetAt = typeAndOffsetAt(i2);
        long jOffset = offset(iTypeAndOffsetAt);
        int iNumberAt = numberAt(i2);
        switch (type(iTypeAndOffsetAt)) {
            case 0:
                if (isFieldPresent(t3, i2)) {
                    UnsafeUtil.putDouble(t2, jOffset, UnsafeUtil.getDouble(t3, jOffset));
                    setFieldPresent(t2, i2);
                }
                break;
            case 1:
                if (isFieldPresent(t3, i2)) {
                    UnsafeUtil.putFloat(t2, jOffset, UnsafeUtil.getFloat(t3, jOffset));
                    setFieldPresent(t2, i2);
                }
                break;
            case 2:
                if (isFieldPresent(t3, i2)) {
                    UnsafeUtil.putLong(t2, jOffset, UnsafeUtil.getLong(t3, jOffset));
                    setFieldPresent(t2, i2);
                }
                break;
            case 3:
                if (isFieldPresent(t3, i2)) {
                    UnsafeUtil.putLong(t2, jOffset, UnsafeUtil.getLong(t3, jOffset));
                    setFieldPresent(t2, i2);
                }
                break;
            case 4:
                if (isFieldPresent(t3, i2)) {
                    UnsafeUtil.putInt(t2, jOffset, UnsafeUtil.getInt(t3, jOffset));
                    setFieldPresent(t2, i2);
                }
                break;
            case 5:
                if (isFieldPresent(t3, i2)) {
                    UnsafeUtil.putLong(t2, jOffset, UnsafeUtil.getLong(t3, jOffset));
                    setFieldPresent(t2, i2);
                }
                break;
            case 6:
                if (isFieldPresent(t3, i2)) {
                    UnsafeUtil.putInt(t2, jOffset, UnsafeUtil.getInt(t3, jOffset));
                    setFieldPresent(t2, i2);
                }
                break;
            case 7:
                if (isFieldPresent(t3, i2)) {
                    UnsafeUtil.putBoolean(t2, jOffset, UnsafeUtil.getBoolean(t3, jOffset));
                    setFieldPresent(t2, i2);
                }
                break;
            case 8:
                if (isFieldPresent(t3, i2)) {
                    UnsafeUtil.putObject(t2, jOffset, UnsafeUtil.getObject(t3, jOffset));
                    setFieldPresent(t2, i2);
                }
                break;
            case 9:
                mergeMessage(t2, t3, i2);
                break;
            case 10:
                if (isFieldPresent(t3, i2)) {
                    UnsafeUtil.putObject(t2, jOffset, UnsafeUtil.getObject(t3, jOffset));
                    setFieldPresent(t2, i2);
                }
                break;
            case 11:
                if (isFieldPresent(t3, i2)) {
                    UnsafeUtil.putInt(t2, jOffset, UnsafeUtil.getInt(t3, jOffset));
                    setFieldPresent(t2, i2);
                }
                break;
            case 12:
                if (isFieldPresent(t3, i2)) {
                    UnsafeUtil.putInt(t2, jOffset, UnsafeUtil.getInt(t3, jOffset));
                    setFieldPresent(t2, i2);
                }
                break;
            case 13:
                if (isFieldPresent(t3, i2)) {
                    UnsafeUtil.putInt(t2, jOffset, UnsafeUtil.getInt(t3, jOffset));
                    setFieldPresent(t2, i2);
                }
                break;
            case 14:
                if (isFieldPresent(t3, i2)) {
                    UnsafeUtil.putLong(t2, jOffset, UnsafeUtil.getLong(t3, jOffset));
                    setFieldPresent(t2, i2);
                }
                break;
            case 15:
                if (isFieldPresent(t3, i2)) {
                    UnsafeUtil.putInt(t2, jOffset, UnsafeUtil.getInt(t3, jOffset));
                    setFieldPresent(t2, i2);
                }
                break;
            case 16:
                if (isFieldPresent(t3, i2)) {
                    UnsafeUtil.putLong(t2, jOffset, UnsafeUtil.getLong(t3, jOffset));
                    setFieldPresent(t2, i2);
                }
                break;
            case 17:
                mergeMessage(t2, t3, i2);
                break;
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case DescriptorProtos.FileOptions.JAVA_STRING_CHECK_UTF8_FIELD_NUMBER /* 27 */:
            case r.f2680j /* 28 */:
            case 29:
            case 30:
            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
            case 32:
            case 33:
            case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
            case 35:
            case DescriptorProtos.FileOptions.OBJC_CLASS_PREFIX_FIELD_NUMBER /* 36 */:
            case DescriptorProtos.FileOptions.CSHARP_NAMESPACE_FIELD_NUMBER /* 37 */:
            case 38:
            case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
            case DescriptorProtos.FileOptions.PHP_CLASS_PREFIX_FIELD_NUMBER /* 40 */:
            case DescriptorProtos.FileOptions.PHP_NAMESPACE_FIELD_NUMBER /* 41 */:
            case DescriptorProtos.FileOptions.PHP_GENERIC_SERVICES_FIELD_NUMBER /* 42 */:
            case 43:
            case DescriptorProtos.FileOptions.PHP_METADATA_NAMESPACE_FIELD_NUMBER /* 44 */:
            case DescriptorProtos.FileOptions.RUBY_PACKAGE_FIELD_NUMBER /* 45 */:
            case 46:
            case 47:
            case 48:
            case 49:
                this.listFieldSchema.mergeListsAt(t2, t3, jOffset);
                break;
            case 50:
                SchemaUtil.mergeMap(this.mapFieldSchema, t2, t3, jOffset);
                break;
            case ONEOF_TYPE_OFFSET /* 51 */:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
                if (isOneofPresent(t3, iNumberAt, i2)) {
                    UnsafeUtil.putObject(t2, jOffset, UnsafeUtil.getObject(t3, jOffset));
                    setOneofPresent(t2, iNumberAt, i2);
                }
                break;
            case 60:
                mergeOneofMessage(t2, t3, i2);
                break;
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
                if (isOneofPresent(t3, iNumberAt, i2)) {
                    UnsafeUtil.putObject(t2, jOffset, UnsafeUtil.getObject(t3, jOffset));
                    setOneofPresent(t2, iNumberAt, i2);
                }
                break;
            case 68:
                mergeOneofMessage(t2, t3, i2);
                break;
        }
    }

    static <T> MessageSchema<T> newSchema(Class<T> cls, MessageInfo messageInfo, NewInstanceSchema newInstanceSchema, ListFieldSchema listFieldSchema, UnknownFieldSchema<?, ?> unknownFieldSchema, ExtensionSchema<?> extensionSchema, MapFieldSchema mapFieldSchema) {
        return messageInfo instanceof RawMessageInfo ? newSchemaForRawMessageInfo((RawMessageInfo) messageInfo, newInstanceSchema, listFieldSchema, unknownFieldSchema, extensionSchema, mapFieldSchema) : newSchemaForMessageInfo((StructuralMessageInfo) messageInfo, newInstanceSchema, listFieldSchema, unknownFieldSchema, extensionSchema, mapFieldSchema);
    }

    static <T> MessageSchema<T> newSchemaForMessageInfo(StructuralMessageInfo structuralMessageInfo, NewInstanceSchema newInstanceSchema, ListFieldSchema listFieldSchema, UnknownFieldSchema<?, ?> unknownFieldSchema, ExtensionSchema<?> extensionSchema, MapFieldSchema mapFieldSchema) {
        int fieldNumber;
        int fieldNumber2;
        boolean z2 = structuralMessageInfo.getSyntax() == ProtoSyntax.PROTO3;
        FieldInfo[] fields = structuralMessageInfo.getFields();
        if (fields.length == 0) {
            fieldNumber = 0;
            fieldNumber2 = 0;
        } else {
            fieldNumber = fields[0].getFieldNumber();
            fieldNumber2 = fields[fields.length - 1].getFieldNumber();
        }
        int length = fields.length;
        int[] iArr = new int[length * 3];
        Object[] objArr = new Object[length * 2];
        int i2 = 0;
        int i3 = 0;
        for (FieldInfo fieldInfo : fields) {
            if (fieldInfo.getType() == FieldType.MAP) {
                i2++;
            } else if (fieldInfo.getType().id() >= 18 && fieldInfo.getType().id() <= 49) {
                i3++;
            }
        }
        int[] iArr2 = i2 > 0 ? new int[i2] : null;
        int[] iArr3 = i3 > 0 ? new int[i3] : null;
        int[] checkInitialized = structuralMessageInfo.getCheckInitialized();
        if (checkInitialized == null) {
            checkInitialized = EMPTY_INT_ARRAY;
        }
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (i4 < fields.length) {
            FieldInfo fieldInfo2 = fields[i4];
            int fieldNumber3 = fieldInfo2.getFieldNumber();
            storeFieldData(fieldInfo2, iArr, i5, z2, objArr);
            if (i6 < checkInitialized.length && checkInitialized[i6] == fieldNumber3) {
                checkInitialized[i6] = i5;
                i6++;
            }
            if (fieldInfo2.getType() == FieldType.MAP) {
                iArr2[i7] = i5;
                i7++;
            } else {
                if (fieldInfo2.getType().id() >= 18 && fieldInfo2.getType().id() <= 49) {
                    iArr3[i8] = (int) UnsafeUtil.objectFieldOffset(fieldInfo2.getField());
                    i8++;
                }
                i4++;
                i5 += 3;
            }
            i4++;
            i5 += 3;
        }
        if (iArr2 == null) {
            iArr2 = EMPTY_INT_ARRAY;
        }
        if (iArr3 == null) {
            iArr3 = EMPTY_INT_ARRAY;
        }
        int[] iArr4 = new int[checkInitialized.length + iArr2.length + iArr3.length];
        System.arraycopy(checkInitialized, 0, iArr4, 0, checkInitialized.length);
        System.arraycopy(iArr2, 0, iArr4, checkInitialized.length, iArr2.length);
        System.arraycopy(iArr3, 0, iArr4, checkInitialized.length + iArr2.length, iArr3.length);
        return new MessageSchema<>(iArr, objArr, fieldNumber, fieldNumber2, structuralMessageInfo.getDefaultInstance(), z2, true, iArr4, checkInitialized.length, checkInitialized.length + iArr2.length, newInstanceSchema, listFieldSchema, unknownFieldSchema, extensionSchema, mapFieldSchema);
    }

    /* JADX WARN: Code duplicated, block: B:124:0x0277  */
    /* JADX WARN: Code duplicated, block: B:125:0x027a  */
    /* JADX WARN: Code duplicated, block: B:128:0x0292  */
    /* JADX WARN: Code duplicated, block: B:129:0x0295  */
    /* JADX WARN: Code duplicated, block: B:163:0x033c  */
    /* JADX WARN: Code duplicated, block: B:165:0x0341  */
    /* JADX WARN: Code duplicated, block: B:167:0x034c  */
    /* JADX WARN: Code duplicated, block: B:170:0x0358 A[LOOP:6: B:168:0x0350->B:170:0x0358, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:174:0x0375  */
    /* JADX WARN: Code duplicated, block: B:175:0x0378  */
    /* JADX WARN: Code duplicated, block: B:177:0x038b  */
    /* JADX WARN: Code duplicated, block: B:178:0x0391  */
    /* JADX WARN: Code duplicated, block: B:182:0x039e  */
    /* JADX WARN: Code duplicated, block: B:205:0x0362 A[EDGE_INSN: B:205:0x0362->B:171:0x0362 BREAK  A[LOOP:6: B:168:0x0350->B:170:0x0358], SYNTHETIC] */
    static <T> MessageSchema<T> newSchemaForRawMessageInfo(RawMessageInfo rawMessageInfo, NewInstanceSchema newInstanceSchema, ListFieldSchema listFieldSchema, UnknownFieldSchema<?, ?> unknownFieldSchema, ExtensionSchema<?> extensionSchema, MapFieldSchema mapFieldSchema) {
        int i2;
        int iCharAt;
        int iCharAt2;
        int iCharAt3;
        int i3;
        int i4;
        int[] iArr;
        int i5;
        int i6;
        char cCharAt;
        int i7;
        char cCharAt2;
        int i8;
        char cCharAt3;
        int i9;
        char cCharAt4;
        int i10;
        char cCharAt5;
        int i11;
        char cCharAt6;
        int i12;
        char cCharAt7;
        int i13;
        char cCharAt8;
        int i14;
        int i15;
        boolean z2;
        int i16;
        int iObjectFieldOffset;
        int i17;
        int i18;
        int iObjectFieldOffset2;
        int i19;
        int i20;
        int iCharAt4;
        int i21;
        Object obj;
        java.lang.reflect.Field fieldReflectField;
        int i22;
        int i23;
        int i24;
        char cCharAt9;
        int i25;
        int i26;
        int i27;
        Object obj2;
        java.lang.reflect.Field fieldReflectField2;
        int i28;
        Object obj3;
        java.lang.reflect.Field fieldReflectField3;
        int i29;
        char cCharAt10;
        int i30;
        char cCharAt11;
        int i31;
        char cCharAt12;
        int i32;
        char cCharAt13;
        char cCharAt14;
        int i33 = 0;
        boolean z3 = rawMessageInfo.getSyntax() == ProtoSyntax.PROTO3;
        String stringInfo = rawMessageInfo.getStringInfo();
        int length = stringInfo.length();
        int iCharAt5 = stringInfo.charAt(0);
        if (iCharAt5 >= 55296) {
            int i34 = iCharAt5 & 8191;
            int i35 = 1;
            int i36 = 13;
            while (true) {
                i2 = i35 + 1;
                cCharAt14 = stringInfo.charAt(i35);
                if (cCharAt14 < 55296) {
                    break;
                }
                i34 |= (cCharAt14 & 8191) << i36;
                i36 += 13;
                i35 = i2;
            }
            iCharAt5 = i34 | (cCharAt14 << i36);
        } else {
            i2 = 1;
        }
        int i37 = i2 + 1;
        int iCharAt6 = stringInfo.charAt(i2);
        if (iCharAt6 >= 55296) {
            int i38 = iCharAt6 & 8191;
            int i39 = 13;
            while (true) {
                i32 = i37 + 1;
                cCharAt13 = stringInfo.charAt(i37);
                if (cCharAt13 < 55296) {
                    break;
                }
                i38 |= (cCharAt13 & 8191) << i39;
                i39 += 13;
                i37 = i32;
            }
            iCharAt6 = i38 | (cCharAt13 << i39);
            i37 = i32;
        }
        if (iCharAt6 == 0) {
            i5 = 0;
            iCharAt = 0;
            iCharAt2 = 0;
            i3 = 0;
            iCharAt3 = 0;
            iArr = EMPTY_INT_ARRAY;
            i4 = 0;
        } else {
            int i40 = i37 + 1;
            int iCharAt7 = stringInfo.charAt(i37);
            if (iCharAt7 >= 55296) {
                int i41 = iCharAt7 & 8191;
                int i42 = 13;
                while (true) {
                    i13 = i40 + 1;
                    cCharAt8 = stringInfo.charAt(i40);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i41 |= (cCharAt8 & 8191) << i42;
                    i42 += 13;
                    i40 = i13;
                }
                iCharAt7 = i41 | (cCharAt8 << i42);
                i40 = i13;
            }
            int i43 = i40 + 1;
            int iCharAt8 = stringInfo.charAt(i40);
            if (iCharAt8 >= 55296) {
                int i44 = iCharAt8 & 8191;
                int i45 = 13;
                while (true) {
                    i12 = i43 + 1;
                    cCharAt7 = stringInfo.charAt(i43);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i44 |= (cCharAt7 & 8191) << i45;
                    i45 += 13;
                    i43 = i12;
                }
                iCharAt8 = i44 | (cCharAt7 << i45);
                i43 = i12;
            }
            int i46 = i43 + 1;
            int iCharAt9 = stringInfo.charAt(i43);
            if (iCharAt9 >= 55296) {
                int i47 = iCharAt9 & 8191;
                int i48 = 13;
                while (true) {
                    i11 = i46 + 1;
                    cCharAt6 = stringInfo.charAt(i46);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i47 |= (cCharAt6 & 8191) << i48;
                    i48 += 13;
                    i46 = i11;
                }
                iCharAt9 = i47 | (cCharAt6 << i48);
                i46 = i11;
            }
            int i49 = i46 + 1;
            iCharAt = stringInfo.charAt(i46);
            if (iCharAt >= 55296) {
                int i50 = iCharAt & 8191;
                int i51 = 13;
                while (true) {
                    i10 = i49 + 1;
                    cCharAt5 = stringInfo.charAt(i49);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i50 |= (cCharAt5 & 8191) << i51;
                    i51 += 13;
                    i49 = i10;
                }
                iCharAt = i50 | (cCharAt5 << i51);
                i49 = i10;
            }
            int i52 = i49 + 1;
            iCharAt2 = stringInfo.charAt(i49);
            if (iCharAt2 >= 55296) {
                int i53 = iCharAt2 & 8191;
                int i54 = 13;
                while (true) {
                    i9 = i52 + 1;
                    cCharAt4 = stringInfo.charAt(i52);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i53 |= (cCharAt4 & 8191) << i54;
                    i54 += 13;
                    i52 = i9;
                }
                iCharAt2 = i53 | (cCharAt4 << i54);
                i52 = i9;
            }
            int i55 = i52 + 1;
            int iCharAt10 = stringInfo.charAt(i52);
            if (iCharAt10 >= 55296) {
                int i56 = iCharAt10 & 8191;
                int i57 = 13;
                while (true) {
                    i8 = i55 + 1;
                    cCharAt3 = stringInfo.charAt(i55);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i56 |= (cCharAt3 & 8191) << i57;
                    i57 += 13;
                    i55 = i8;
                }
                iCharAt10 = i56 | (cCharAt3 << i57);
                i55 = i8;
            }
            int i58 = i55 + 1;
            int iCharAt11 = stringInfo.charAt(i55);
            if (iCharAt11 >= 55296) {
                int i59 = iCharAt11 & 8191;
                int i60 = 13;
                while (true) {
                    i7 = i58 + 1;
                    cCharAt2 = stringInfo.charAt(i58);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i59 |= (cCharAt2 & 8191) << i60;
                    i60 += 13;
                    i58 = i7;
                }
                iCharAt11 = i59 | (cCharAt2 << i60);
                i58 = i7;
            }
            int i61 = i58 + 1;
            iCharAt3 = stringInfo.charAt(i58);
            if (iCharAt3 >= 55296) {
                int i62 = iCharAt3 & 8191;
                int i63 = i61;
                int i64 = 13;
                while (true) {
                    i6 = i63 + 1;
                    cCharAt = stringInfo.charAt(i63);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i62 |= (cCharAt & 8191) << i64;
                    i64 += 13;
                    i63 = i6;
                }
                iCharAt3 = i62 | (cCharAt << i64);
                i61 = i6;
            }
            int[] iArr2 = new int[iCharAt3 + iCharAt10 + iCharAt11];
            i3 = (iCharAt7 * 2) + iCharAt8;
            i4 = iCharAt7;
            i37 = i61;
            int i65 = iCharAt10;
            iArr = iArr2;
            i33 = iCharAt9;
            i5 = i65;
        }
        Unsafe unsafe = UNSAFE;
        Object[] objects = rawMessageInfo.getObjects();
        Class<?> cls = rawMessageInfo.getDefaultInstance().getClass();
        int[] iArr3 = new int[iCharAt2 * 3];
        Object[] objArr = new Object[iCharAt2 * 2];
        int i66 = iCharAt3 + i5;
        int i67 = iCharAt3;
        int i68 = i66;
        int i69 = 0;
        int i70 = 0;
        while (i37 < length) {
            int i71 = i37 + 1;
            int iCharAt12 = stringInfo.charAt(i37);
            int i72 = length;
            if (iCharAt12 >= 55296) {
                int i73 = iCharAt12 & 8191;
                int i74 = i71;
                int i75 = 13;
                while (true) {
                    i31 = i74 + 1;
                    cCharAt12 = stringInfo.charAt(i74);
                    i14 = iCharAt3;
                    if (cCharAt12 < 55296) {
                        break;
                    }
                    i73 |= (cCharAt12 & 8191) << i75;
                    i75 += 13;
                    i74 = i31;
                    iCharAt3 = i14;
                }
                iCharAt12 = i73 | (cCharAt12 << i75);
                i15 = i31;
            } else {
                i14 = iCharAt3;
                i15 = i71;
            }
            int i76 = i15 + 1;
            int iCharAt13 = stringInfo.charAt(i15);
            if (iCharAt13 >= 55296) {
                int i77 = iCharAt13 & 8191;
                int i78 = i76;
                int i79 = 13;
                while (true) {
                    i30 = i78 + 1;
                    cCharAt11 = stringInfo.charAt(i78);
                    z2 = z3;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i77 |= (cCharAt11 & 8191) << i79;
                    i79 += 13;
                    i78 = i30;
                    z3 = z2;
                }
                iCharAt13 = i77 | (cCharAt11 << i79);
                i16 = i30;
            } else {
                z2 = z3;
                i16 = i76;
            }
            int i80 = iCharAt13 & 255;
            int i81 = iCharAt;
            if ((iCharAt13 & 1024) != 0) {
                iArr[i69] = i70;
                i69++;
            }
            int i82 = i69;
            if (i80 >= ONEOF_TYPE_OFFSET) {
                int i83 = i16 + 1;
                int iCharAt14 = stringInfo.charAt(i16);
                char c2 = 55296;
                if (iCharAt14 >= 55296) {
                    int i84 = iCharAt14 & 8191;
                    int i85 = 13;
                    while (true) {
                        i29 = i83 + 1;
                        cCharAt10 = stringInfo.charAt(i83);
                        if (cCharAt10 < c2) {
                            break;
                        }
                        i84 |= (cCharAt10 & 8191) << i85;
                        i85 += 13;
                        i83 = i29;
                        c2 = 55296;
                    }
                    iCharAt14 = i84 | (cCharAt10 << i85);
                    i83 = i29;
                }
                int i86 = i80 - 51;
                int i87 = i83;
                if (i86 == 9 || i86 == 17) {
                    i26 = i3 + 1;
                    objArr[((i70 / 3) * 2) + 1] = objects[i3];
                } else {
                    if (i86 == 12 && (iCharAt5 & 1) == 1) {
                        i26 = i3 + 1;
                        objArr[((i70 / 3) * 2) + 1] = objects[i3];
                    }
                    i27 = iCharAt14 * 2;
                    obj2 = objects[i27];
                    if (obj2 instanceof java.lang.reflect.Field) {
                        fieldReflectField2 = (java.lang.reflect.Field) obj2;
                    } else {
                        fieldReflectField2 = reflectField(cls, (String) obj2);
                        objects[i27] = fieldReflectField2;
                    }
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldReflectField2);
                    i28 = i27 + 1;
                    obj3 = objects[i28];
                    if (obj3 instanceof java.lang.reflect.Field) {
                        fieldReflectField3 = (java.lang.reflect.Field) obj3;
                    } else {
                        fieldReflectField3 = reflectField(cls, (String) obj3);
                        objects[i28] = fieldReflectField3;
                    }
                    stringInfo = stringInfo;
                    cls = cls;
                    iCharAt5 = iCharAt5;
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldReflectField3);
                    i20 = iObjectFieldOffset3;
                    i17 = i80;
                    i37 = i87;
                    i19 = 0;
                }
                i3 = i26;
                i27 = iCharAt14 * 2;
                obj2 = objects[i27];
                if (obj2 instanceof java.lang.reflect.Field) {
                    fieldReflectField2 = (java.lang.reflect.Field) obj2;
                } else {
                    fieldReflectField2 = reflectField(cls, (String) obj2);
                    objects[i27] = fieldReflectField2;
                }
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldReflectField2);
                i28 = i27 + 1;
                obj3 = objects[i28];
                if (obj3 instanceof java.lang.reflect.Field) {
                    fieldReflectField3 = (java.lang.reflect.Field) obj3;
                } else {
                    fieldReflectField3 = reflectField(cls, (String) obj3);
                    objects[i28] = fieldReflectField3;
                }
                stringInfo = stringInfo;
                cls = cls;
                iCharAt5 = iCharAt5;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldReflectField3);
                i20 = iObjectFieldOffset4;
                i17 = i80;
                i37 = i87;
                i19 = 0;
            } else {
                int i88 = i3 + 1;
                java.lang.reflect.Field fieldReflectField4 = reflectField(cls, (String) objects[i3]);
                if (i80 == 9 || i80 == 17) {
                    objArr[((i70 / 3) * 2) + 1] = fieldReflectField4.getType();
                } else {
                    if (i80 == 27 || i80 == 49) {
                        i25 = i88 + 1;
                        objArr[((i70 / 3) * 2) + 1] = objects[i88];
                    } else if (i80 == 12 || i80 == 30 || i80 == 44) {
                        if ((iCharAt5 & 1) == 1) {
                            i25 = i88 + 1;
                            objArr[((i70 / 3) * 2) + 1] = objects[i88];
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldReflectField4);
                        if ((iCharAt5 & 1) == 1) {
                            i17 = i80;
                            if (i17 <= 17) {
                                i18 = i16 + 1;
                                iCharAt4 = stringInfo.charAt(i16);
                                if (iCharAt4 >= 55296) {
                                    i22 = iCharAt4 & 8191;
                                    i23 = 13;
                                    while (true) {
                                        i24 = i18 + 1;
                                        cCharAt9 = stringInfo.charAt(i18);
                                        if (cCharAt9 < 55296) {
                                            break;
                                        }
                                        i22 |= (cCharAt9 & 8191) << i23;
                                        i23 += 13;
                                        i18 = i24;
                                    }
                                    iCharAt4 = i22 | (cCharAt9 << i23);
                                    i18 = i24;
                                }
                                i21 = (i4 * 2) + (iCharAt4 / 32);
                                obj = objects[i21];
                                stringInfo = stringInfo;
                                if (obj instanceof java.lang.reflect.Field) {
                                    fieldReflectField = (java.lang.reflect.Field) obj;
                                } else {
                                    fieldReflectField = reflectField(cls, (String) obj);
                                    objects[i21] = fieldReflectField;
                                }
                                cls = cls;
                                iCharAt5 = iCharAt5;
                                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldReflectField);
                                i19 = iCharAt4 % 32;
                            }
                            if (i17 >= 18 && i17 <= 49) {
                                iArr[i68] = iObjectFieldOffset;
                                i68++;
                            }
                            int i89 = i18;
                            i3 = i88;
                            i20 = iObjectFieldOffset;
                            i37 = i89;
                        } else {
                            i17 = i80;
                        }
                        i18 = i16;
                        iObjectFieldOffset2 = 0;
                        i19 = 0;
                        if (i17 >= 18) {
                            iArr[i68] = iObjectFieldOffset;
                            i68++;
                        }
                        int i810 = i18;
                        i3 = i88;
                        i20 = iObjectFieldOffset;
                        i37 = i810;
                    } else if (i80 == 50) {
                        int i90 = i67 + 1;
                        iArr[i67] = i70;
                        int i91 = (i70 / 3) * 2;
                        int i92 = i88 + 1;
                        objArr[i91] = objects[i88];
                        if ((iCharAt13 & 2048) != 0) {
                            i88 = i92 + 1;
                            objArr[i91 + 1] = objects[i92];
                            i67 = i90;
                        } else {
                            i67 = i90;
                            i88 = i92;
                        }
                    }
                    i88 = i25;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldReflectField4);
                    if ((iCharAt5 & 1) == 1) {
                        i17 = i80;
                        if (i17 <= 17) {
                            i18 = i16 + 1;
                            iCharAt4 = stringInfo.charAt(i16);
                            if (iCharAt4 >= 55296) {
                                i22 = iCharAt4 & 8191;
                                i23 = 13;
                                while (true) {
                                    i24 = i18 + 1;
                                    cCharAt9 = stringInfo.charAt(i18);
                                    if (cCharAt9 < 55296) {
                                        break;
                                        break;
                                    }
                                    i22 |= (cCharAt9 & 8191) << i23;
                                    i23 += 13;
                                    i18 = i24;
                                }
                                iCharAt4 = i22 | (cCharAt9 << i23);
                                i18 = i24;
                            }
                            i21 = (i4 * 2) + (iCharAt4 / 32);
                            obj = objects[i21];
                            stringInfo = stringInfo;
                            if (obj instanceof java.lang.reflect.Field) {
                                fieldReflectField = (java.lang.reflect.Field) obj;
                            } else {
                                fieldReflectField = reflectField(cls, (String) obj);
                                objects[i21] = fieldReflectField;
                            }
                            cls = cls;
                            iCharAt5 = iCharAt5;
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldReflectField);
                            i19 = iCharAt4 % 32;
                        }
                        if (i17 >= 18) {
                            iArr[i68] = iObjectFieldOffset;
                            i68++;
                        }
                        int i811 = i18;
                        i3 = i88;
                        i20 = iObjectFieldOffset;
                        i37 = i811;
                    } else {
                        i17 = i80;
                    }
                    i18 = i16;
                    iObjectFieldOffset2 = 0;
                    i19 = 0;
                    if (i17 >= 18) {
                        iArr[i68] = iObjectFieldOffset;
                        i68++;
                    }
                    int i812 = i18;
                    i3 = i88;
                    i20 = iObjectFieldOffset;
                    i37 = i812;
                }
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldReflectField4);
                if ((iCharAt5 & 1) == 1) {
                    i17 = i80;
                    if (i17 <= 17) {
                        i18 = i16 + 1;
                        iCharAt4 = stringInfo.charAt(i16);
                        if (iCharAt4 >= 55296) {
                            i22 = iCharAt4 & 8191;
                            i23 = 13;
                            while (true) {
                                i24 = i18 + 1;
                                cCharAt9 = stringInfo.charAt(i18);
                                if (cCharAt9 < 55296) {
                                    break;
                                    break;
                                }
                                i22 |= (cCharAt9 & 8191) << i23;
                                i23 += 13;
                                i18 = i24;
                            }
                            iCharAt4 = i22 | (cCharAt9 << i23);
                            i18 = i24;
                        }
                        i21 = (i4 * 2) + (iCharAt4 / 32);
                        obj = objects[i21];
                        stringInfo = stringInfo;
                        if (obj instanceof java.lang.reflect.Field) {
                            fieldReflectField = (java.lang.reflect.Field) obj;
                        } else {
                            fieldReflectField = reflectField(cls, (String) obj);
                            objects[i21] = fieldReflectField;
                        }
                        cls = cls;
                        iCharAt5 = iCharAt5;
                        iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldReflectField);
                        i19 = iCharAt4 % 32;
                    }
                    if (i17 >= 18) {
                        iArr[i68] = iObjectFieldOffset;
                        i68++;
                    }
                    int i813 = i18;
                    i3 = i88;
                    i20 = iObjectFieldOffset;
                    i37 = i813;
                } else {
                    i17 = i80;
                }
                i18 = i16;
                iObjectFieldOffset2 = 0;
                i19 = 0;
                if (i17 >= 18) {
                    iArr[i68] = iObjectFieldOffset;
                    i68++;
                }
                int i814 = i18;
                i3 = i88;
                i20 = iObjectFieldOffset;
                i37 = i814;
            }
            int i93 = i70 + 1;
            iArr3[i70] = iCharAt12;
            int i94 = i93 + 1;
            int i95 = iCharAt5;
            iArr3[i93] = ((iCharAt13 & 512) != 0 ? ENFORCE_UTF8_MASK : 0) | ((iCharAt13 & 256) != 0 ? REQUIRED_MASK : 0) | (i17 << 20) | i20;
            int i96 = i94 + 1;
            iArr3[i94] = (i19 << 20) | iObjectFieldOffset2;
            iArr3 = iArr3;
            cls = cls;
            iCharAt5 = i95;
            iCharAt = i81;
            length = i72;
            iCharAt3 = i14;
            z3 = z2;
            i69 = i82;
            i70 = i96;
            stringInfo = stringInfo;
        }
        return new MessageSchema<>(iArr3, objArr, i33, iCharAt, rawMessageInfo.getDefaultInstance(), z3, false, iArr, iCharAt3, i66, newInstanceSchema, listFieldSchema, unknownFieldSchema, extensionSchema, mapFieldSchema);
    }

    private int numberAt(int i2) {
        return this.buffer[i2];
    }

    private static long offset(int i2) {
        return i2 & OFFSET_MASK;
    }

    private static <T> boolean oneofBooleanAt(T t2, long j2) {
        return ((Boolean) UnsafeUtil.getObject(t2, j2)).booleanValue();
    }

    private static <T> double oneofDoubleAt(T t2, long j2) {
        return ((Double) UnsafeUtil.getObject(t2, j2)).doubleValue();
    }

    private static <T> float oneofFloatAt(T t2, long j2) {
        return ((Float) UnsafeUtil.getObject(t2, j2)).floatValue();
    }

    private static <T> int oneofIntAt(T t2, long j2) {
        return ((Integer) UnsafeUtil.getObject(t2, j2)).intValue();
    }

    private static <T> long oneofLongAt(T t2, long j2) {
        return ((Long) UnsafeUtil.getObject(t2, j2)).longValue();
    }

    private <K, V> int parseMapField(T t2, byte[] bArr, int i2, int i3, int i4, long j2, ArrayDecoders.Registers registers) {
        Unsafe unsafe = UNSAFE;
        Object mapFieldDefaultEntry = getMapFieldDefaultEntry(i4);
        Object object = unsafe.getObject(t2, j2);
        if (this.mapFieldSchema.isImmutable(object)) {
            Object objNewMapField = this.mapFieldSchema.newMapField(mapFieldDefaultEntry);
            this.mapFieldSchema.mergeFrom(objNewMapField, object);
            unsafe.putObject(t2, j2, objNewMapField);
            object = objNewMapField;
        }
        return decodeMapEntry(bArr, i2, i3, this.mapFieldSchema.forMapMetadata(mapFieldDefaultEntry), this.mapFieldSchema.forMutableMapData(object), registers);
    }

    private int parseOneofField(T t2, byte[] bArr, int i2, int i3, int i4, int i5, int i6, int i7, int i8, long j2, int i9, ArrayDecoders.Registers registers) throws InvalidProtocolBufferException {
        Unsafe unsafe = UNSAFE;
        long j3 = this.buffer[i9 + 2] & OFFSET_MASK;
        switch (i8) {
            case ONEOF_TYPE_OFFSET /* 51 */:
                if (i6 != 1) {
                    return i2;
                }
                unsafe.putObject(t2, j2, Double.valueOf(ArrayDecoders.decodeDouble(bArr, i2)));
                int i10 = i2 + 8;
                unsafe.putInt(t2, j3, i5);
                return i10;
            case 52:
                if (i6 != 5) {
                    return i2;
                }
                unsafe.putObject(t2, j2, Float.valueOf(ArrayDecoders.decodeFloat(bArr, i2)));
                int i11 = i2 + 4;
                unsafe.putInt(t2, j3, i5);
                return i11;
            case 53:
            case 54:
                if (i6 != 0) {
                    return i2;
                }
                int iDecodeVarint64 = ArrayDecoders.decodeVarint64(bArr, i2, registers);
                unsafe.putObject(t2, j2, Long.valueOf(registers.long1));
                unsafe.putInt(t2, j3, i5);
                return iDecodeVarint64;
            case 55:
            case 62:
                if (i6 != 0) {
                    return i2;
                }
                int iDecodeVarint32 = ArrayDecoders.decodeVarint32(bArr, i2, registers);
                unsafe.putObject(t2, j2, Integer.valueOf(registers.int1));
                unsafe.putInt(t2, j3, i5);
                return iDecodeVarint32;
            case 56:
            case 65:
                if (i6 != 1) {
                    return i2;
                }
                unsafe.putObject(t2, j2, Long.valueOf(ArrayDecoders.decodeFixed64(bArr, i2)));
                int i12 = i2 + 8;
                unsafe.putInt(t2, j3, i5);
                return i12;
            case 57:
            case 64:
                if (i6 != 5) {
                    return i2;
                }
                unsafe.putObject(t2, j2, Integer.valueOf(ArrayDecoders.decodeFixed32(bArr, i2)));
                int i13 = i2 + 4;
                unsafe.putInt(t2, j3, i5);
                return i13;
            case 58:
                if (i6 != 0) {
                    return i2;
                }
                int iDecodeVarint65 = ArrayDecoders.decodeVarint64(bArr, i2, registers);
                unsafe.putObject(t2, j2, Boolean.valueOf(registers.long1 != 0));
                unsafe.putInt(t2, j3, i5);
                return iDecodeVarint65;
            case 59:
                if (i6 != 2) {
                    return i2;
                }
                int iDecodeVarint33 = ArrayDecoders.decodeVarint32(bArr, i2, registers);
                int i14 = registers.int1;
                if (i14 == 0) {
                    unsafe.putObject(t2, j2, "");
                } else {
                    if ((i7 & ENFORCE_UTF8_MASK) != 0 && !Utf8.isValidUtf8(bArr, iDecodeVarint33, iDecodeVarint33 + i14)) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    unsafe.putObject(t2, j2, new String(bArr, iDecodeVarint33, i14, Internal.UTF_8));
                    iDecodeVarint33 += i14;
                }
                unsafe.putInt(t2, j3, i5);
                return iDecodeVarint33;
            case 60:
                if (i6 != 2) {
                    return i2;
                }
                int iDecodeMessageField = ArrayDecoders.decodeMessageField(getMessageFieldSchema(i9), bArr, i2, i3, registers);
                Object object = unsafe.getInt(t2, j3) == i5 ? unsafe.getObject(t2, j2) : null;
                if (object == null) {
                    unsafe.putObject(t2, j2, registers.object1);
                } else {
                    unsafe.putObject(t2, j2, Internal.mergeMessage(object, registers.object1));
                }
                unsafe.putInt(t2, j3, i5);
                return iDecodeMessageField;
            case 61:
                if (i6 != 2) {
                    return i2;
                }
                int iDecodeBytes = ArrayDecoders.decodeBytes(bArr, i2, registers);
                unsafe.putObject(t2, j2, registers.object1);
                unsafe.putInt(t2, j3, i5);
                return iDecodeBytes;
            case 63:
                if (i6 != 0) {
                    return i2;
                }
                int iDecodeVarint34 = ArrayDecoders.decodeVarint32(bArr, i2, registers);
                int i15 = registers.int1;
                Internal.EnumVerifier enumFieldVerifier = getEnumFieldVerifier(i9);
                if (enumFieldVerifier == null || enumFieldVerifier.isInRange(i15)) {
                    unsafe.putObject(t2, j2, Integer.valueOf(i15));
                    unsafe.putInt(t2, j3, i5);
                } else {
                    getMutableUnknownFields(t2).storeField(i4, Long.valueOf(i15));
                }
                return iDecodeVarint34;
            case 66:
                if (i6 != 0) {
                    return i2;
                }
                int iDecodeVarint35 = ArrayDecoders.decodeVarint32(bArr, i2, registers);
                unsafe.putObject(t2, j2, Integer.valueOf(CodedInputStream.decodeZigZag32(registers.int1)));
                unsafe.putInt(t2, j3, i5);
                return iDecodeVarint35;
            case 67:
                if (i6 != 0) {
                    return i2;
                }
                int iDecodeVarint66 = ArrayDecoders.decodeVarint64(bArr, i2, registers);
                unsafe.putObject(t2, j2, Long.valueOf(CodedInputStream.decodeZigZag64(registers.long1)));
                unsafe.putInt(t2, j3, i5);
                return iDecodeVarint66;
            case 68:
                if (i6 != 3) {
                    return i2;
                }
                int iDecodeGroupField = ArrayDecoders.decodeGroupField(getMessageFieldSchema(i9), bArr, i2, i3, (i4 & (-8)) | 4, registers);
                Object object2 = unsafe.getInt(t2, j3) == i5 ? unsafe.getObject(t2, j2) : null;
                if (object2 == null) {
                    unsafe.putObject(t2, j2, registers.object1);
                } else {
                    unsafe.putObject(t2, j2, Internal.mergeMessage(object2, registers.object1));
                }
                unsafe.putInt(t2, j3, i5);
                return iDecodeGroupField;
            default:
                return i2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x022b, code lost:
    
        if (r0 != r15) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x022e, code lost:
    
        r2 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01de, code lost:
    
        if (r0 != r15) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x020c, code lost:
    
        if (r0 != r15) goto L106;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:18:0x005c. Please report as an issue. */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int parseProto3Message(T r28, byte[] r29, int r30, int r31, com.google.protobuf.ArrayDecoders.Registers r32) throws com.google.protobuf.InvalidProtocolBufferException {
        /*
            Method dump skipped, instruction units count: 642
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.MessageSchema.parseProto3Message(java.lang.Object, byte[], int, int, com.google.protobuf.ArrayDecoders$Registers):int");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private int parseRepeatedField(T t2, byte[] bArr, int i2, int i3, int i4, int i5, int i6, int i7, long j2, int i8, long j3, ArrayDecoders.Registers registers) throws InvalidProtocolBufferException {
        int iDecodeVarint32List;
        Unsafe unsafe = UNSAFE;
        Internal.ProtobufList protobufListMutableCopyWithCapacity2 = (Internal.ProtobufList) unsafe.getObject(t2, j3);
        if (!protobufListMutableCopyWithCapacity2.isModifiable()) {
            int size = protobufListMutableCopyWithCapacity2.size();
            protobufListMutableCopyWithCapacity2 = protobufListMutableCopyWithCapacity2.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
            unsafe.putObject(t2, j3, protobufListMutableCopyWithCapacity2);
        }
        switch (i8) {
            case 18:
            case 35:
                if (i6 == 2) {
                    return ArrayDecoders.decodePackedDoubleList(bArr, i2, protobufListMutableCopyWithCapacity2, registers);
                }
                return i6 == 1 ? ArrayDecoders.decodeDoubleList(i4, bArr, i2, i3, protobufListMutableCopyWithCapacity2, registers) : i2;
            case 19:
            case DescriptorProtos.FileOptions.OBJC_CLASS_PREFIX_FIELD_NUMBER /* 36 */:
                if (i6 == 2) {
                    return ArrayDecoders.decodePackedFloatList(bArr, i2, protobufListMutableCopyWithCapacity2, registers);
                }
                return i6 == 5 ? ArrayDecoders.decodeFloatList(i4, bArr, i2, i3, protobufListMutableCopyWithCapacity2, registers) : i2;
            case 20:
            case 21:
            case DescriptorProtos.FileOptions.CSHARP_NAMESPACE_FIELD_NUMBER /* 37 */:
            case 38:
                if (i6 == 2) {
                    return ArrayDecoders.decodePackedVarint64List(bArr, i2, protobufListMutableCopyWithCapacity2, registers);
                }
                return i6 == 0 ? ArrayDecoders.decodeVarint64List(i4, bArr, i2, i3, protobufListMutableCopyWithCapacity2, registers) : i2;
            case 22:
            case 29:
            case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
            case 43:
                if (i6 == 2) {
                    return ArrayDecoders.decodePackedVarint32List(bArr, i2, protobufListMutableCopyWithCapacity2, registers);
                }
                return i6 == 0 ? ArrayDecoders.decodeVarint32List(i4, bArr, i2, i3, protobufListMutableCopyWithCapacity2, registers) : i2;
            case 23:
            case 32:
            case DescriptorProtos.FileOptions.PHP_CLASS_PREFIX_FIELD_NUMBER /* 40 */:
            case 46:
                if (i6 == 2) {
                    return ArrayDecoders.decodePackedFixed64List(bArr, i2, protobufListMutableCopyWithCapacity2, registers);
                }
                return i6 == 1 ? ArrayDecoders.decodeFixed64List(i4, bArr, i2, i3, protobufListMutableCopyWithCapacity2, registers) : i2;
            case 24:
            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
            case DescriptorProtos.FileOptions.PHP_NAMESPACE_FIELD_NUMBER /* 41 */:
            case DescriptorProtos.FileOptions.RUBY_PACKAGE_FIELD_NUMBER /* 45 */:
                if (i6 == 2) {
                    return ArrayDecoders.decodePackedFixed32List(bArr, i2, protobufListMutableCopyWithCapacity2, registers);
                }
                return i6 == 5 ? ArrayDecoders.decodeFixed32List(i4, bArr, i2, i3, protobufListMutableCopyWithCapacity2, registers) : i2;
            case 25:
            case DescriptorProtos.FileOptions.PHP_GENERIC_SERVICES_FIELD_NUMBER /* 42 */:
                if (i6 == 2) {
                    return ArrayDecoders.decodePackedBoolList(bArr, i2, protobufListMutableCopyWithCapacity2, registers);
                }
                return i6 == 0 ? ArrayDecoders.decodeBoolList(i4, bArr, i2, i3, protobufListMutableCopyWithCapacity2, registers) : i2;
            case 26:
                if (i6 == 2) {
                    return (j2 & 536870912) == 0 ? ArrayDecoders.decodeStringList(i4, bArr, i2, i3, protobufListMutableCopyWithCapacity2, registers) : ArrayDecoders.decodeStringListRequireUtf8(i4, bArr, i2, i3, protobufListMutableCopyWithCapacity2, registers);
                }
                return i2;
            case DescriptorProtos.FileOptions.JAVA_STRING_CHECK_UTF8_FIELD_NUMBER /* 27 */:
                return i6 == 2 ? ArrayDecoders.decodeMessageList(getMessageFieldSchema(i7), i4, bArr, i2, i3, protobufListMutableCopyWithCapacity2, registers) : i2;
            case r.f2680j /* 28 */:
                return i6 == 2 ? ArrayDecoders.decodeBytesList(i4, bArr, i2, i3, protobufListMutableCopyWithCapacity2, registers) : i2;
            case 30:
            case DescriptorProtos.FileOptions.PHP_METADATA_NAMESPACE_FIELD_NUMBER /* 44 */:
                if (i6 == 2) {
                    iDecodeVarint32List = ArrayDecoders.decodePackedVarint32List(bArr, i2, protobufListMutableCopyWithCapacity2, registers);
                } else {
                    if (i6 != 0) {
                        return i2;
                    }
                    iDecodeVarint32List = ArrayDecoders.decodeVarint32List(i4, bArr, i2, i3, protobufListMutableCopyWithCapacity2, registers);
                }
                GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) t2;
                UnknownFieldSetLite unknownFieldSetLite = generatedMessageLite.unknownFields;
                if (unknownFieldSetLite == UnknownFieldSetLite.getDefaultInstance()) {
                    unknownFieldSetLite = null;
                }
                UnknownFieldSetLite unknownFieldSetLite2 = (UnknownFieldSetLite) SchemaUtil.filterUnknownEnumList(i5, (List<Integer>) protobufListMutableCopyWithCapacity2, getEnumFieldVerifier(i7), unknownFieldSetLite, (UnknownFieldSchema<UT, UnknownFieldSetLite>) this.unknownFieldSchema);
                if (unknownFieldSetLite2 != null) {
                    generatedMessageLite.unknownFields = unknownFieldSetLite2;
                }
                return iDecodeVarint32List;
            case 33:
            case 47:
                if (i6 == 2) {
                    return ArrayDecoders.decodePackedSInt32List(bArr, i2, protobufListMutableCopyWithCapacity2, registers);
                }
                return i6 == 0 ? ArrayDecoders.decodeSInt32List(i4, bArr, i2, i3, protobufListMutableCopyWithCapacity2, registers) : i2;
            case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
            case 48:
                if (i6 == 2) {
                    return ArrayDecoders.decodePackedSInt64List(bArr, i2, protobufListMutableCopyWithCapacity2, registers);
                }
                return i6 == 0 ? ArrayDecoders.decodeSInt64List(i4, bArr, i2, i3, protobufListMutableCopyWithCapacity2, registers) : i2;
            case 49:
                return i6 == 3 ? ArrayDecoders.decodeGroupList(getMessageFieldSchema(i7), i4, bArr, i2, i3, protobufListMutableCopyWithCapacity2, registers) : i2;
            default:
                return i2;
        }
    }

    private int positionForFieldNumber(int i2) {
        if (i2 < this.minFieldNumber || i2 > this.maxFieldNumber) {
            return -1;
        }
        return slowPositionForFieldNumber(i2, 0);
    }

    private int presenceMaskAndOffsetAt(int i2) {
        return this.buffer[i2 + 2];
    }

    private <E> void readGroupList(Object obj, long j2, Reader reader, Schema<E> schema, ExtensionRegistryLite extensionRegistryLite) {
        reader.readGroupList(this.listFieldSchema.mutableListAt(obj, j2), schema, extensionRegistryLite);
    }

    private <E> void readMessageList(Object obj, int i2, Reader reader, Schema<E> schema, ExtensionRegistryLite extensionRegistryLite) {
        reader.readMessageList(this.listFieldSchema.mutableListAt(obj, offset(i2)), schema, extensionRegistryLite);
    }

    private void readString(Object obj, int i2, Reader reader) {
        if (isEnforceUtf8(i2)) {
            UnsafeUtil.putObject(obj, offset(i2), reader.readStringRequireUtf8());
        } else if (this.lite) {
            UnsafeUtil.putObject(obj, offset(i2), reader.readString());
        } else {
            UnsafeUtil.putObject(obj, offset(i2), reader.readBytes());
        }
    }

    private void readStringList(Object obj, int i2, Reader reader) {
        if (isEnforceUtf8(i2)) {
            reader.readStringListRequireUtf8(this.listFieldSchema.mutableListAt(obj, offset(i2)));
        } else {
            reader.readStringList(this.listFieldSchema.mutableListAt(obj, offset(i2)));
        }
    }

    private static java.lang.reflect.Field reflectField(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            java.lang.reflect.Field[] declaredFields = cls.getDeclaredFields();
            for (java.lang.reflect.Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    private void setFieldPresent(T t2, int i2) {
        if (this.proto3) {
            return;
        }
        int iPresenceMaskAndOffsetAt = presenceMaskAndOffsetAt(i2);
        long j2 = iPresenceMaskAndOffsetAt & OFFSET_MASK;
        UnsafeUtil.putInt(t2, j2, UnsafeUtil.getInt(t2, j2) | (1 << (iPresenceMaskAndOffsetAt >>> 20)));
    }

    private void setOneofPresent(T t2, int i2, int i3) {
        UnsafeUtil.putInt(t2, presenceMaskAndOffsetAt(i3) & OFFSET_MASK, i2);
    }

    private int slowPositionForFieldNumber(int i2, int i3) {
        int length = (this.buffer.length / 3) - 1;
        while (i3 <= length) {
            int i4 = (length + i3) >>> 1;
            int i5 = i4 * 3;
            int iNumberAt = numberAt(i5);
            if (i2 == iNumberAt) {
                return i5;
            }
            if (i2 < iNumberAt) {
                length = i4 - 1;
            } else {
                i3 = i4 + 1;
            }
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0081  */
    /* JADX WARN: Code duplicated, block: B:20:0x0084  */
    /* JADX WARN: Code duplicated, block: B:23:0x008b  */
    /* JADX WARN: Code duplicated, block: B:26:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:28:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:31:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:39:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:? A[RETURN, SYNTHETIC] */
    private static void storeFieldData(FieldInfo fieldInfo, int[] iArr, int i2, boolean z2, Object[] objArr) {
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int iId;
        int iNumberOfTrailingZeros;
        int i3;
        int i4;
        int i5;
        Class<?> messageFieldClass;
        int i6;
        OneofInfo oneof = fieldInfo.getOneof();
        if (oneof == null) {
            FieldType type = fieldInfo.getType();
            iObjectFieldOffset = (int) UnsafeUtil.objectFieldOffset(fieldInfo.getField());
            int iId2 = type.id();
            if (!z2 && !type.isList() && !type.isMap()) {
                int iObjectFieldOffset3 = (int) UnsafeUtil.objectFieldOffset(fieldInfo.getPresenceField());
                iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(fieldInfo.getPresenceMask());
                iId = iId2;
                i3 = iObjectFieldOffset;
                i4 = iObjectFieldOffset3;
            } else if (fieldInfo.getCachedSizeField() == null) {
                iNumberOfTrailingZeros = 0;
                iId = iId2;
                i3 = iObjectFieldOffset;
                i4 = 0;
            } else {
                iObjectFieldOffset2 = (int) UnsafeUtil.objectFieldOffset(fieldInfo.getCachedSizeField());
                iId = iId2;
            }
            iArr[i2] = fieldInfo.getFieldNumber();
            int i7 = i2 + 1;
            if (fieldInfo.isEnforceUtf8()) {
                i5 = ENFORCE_UTF8_MASK;
            } else {
                i5 = 0;
            }
            iArr[i7] = (iId << 20) | (fieldInfo.isRequired() ? REQUIRED_MASK : 0) | i5 | i3;
            iArr[i2 + 2] = (iNumberOfTrailingZeros << 20) | i4;
            messageFieldClass = fieldInfo.getMessageFieldClass();
            if (fieldInfo.getMapDefaultEntry() != null) {
                if (messageFieldClass != null) {
                    objArr[((i2 / 3) * 2) + 1] = messageFieldClass;
                    return;
                } else {
                    if (fieldInfo.getEnumVerifier() != null) {
                        objArr[((i2 / 3) * 2) + 1] = fieldInfo.getEnumVerifier();
                        return;
                    }
                    return;
                }
            }
            i6 = (i2 / 3) * 2;
            objArr[i6] = fieldInfo.getMapDefaultEntry();
            if (messageFieldClass != null) {
                objArr[i6 + 1] = messageFieldClass;
            } else if (fieldInfo.getEnumVerifier() != null) {
                objArr[i6 + 1] = fieldInfo.getEnumVerifier();
            }
        }
        iId = fieldInfo.getType().id() + ONEOF_TYPE_OFFSET;
        iObjectFieldOffset = (int) UnsafeUtil.objectFieldOffset(oneof.getValueField());
        iObjectFieldOffset2 = (int) UnsafeUtil.objectFieldOffset(oneof.getCaseField());
        i3 = iObjectFieldOffset;
        i4 = iObjectFieldOffset2;
        iNumberOfTrailingZeros = 0;
        iArr[i2] = fieldInfo.getFieldNumber();
        int i8 = i2 + 1;
        if (fieldInfo.isEnforceUtf8()) {
            i5 = ENFORCE_UTF8_MASK;
        } else {
            i5 = 0;
        }
        iArr[i8] = (iId << 20) | (fieldInfo.isRequired() ? REQUIRED_MASK : 0) | i5 | i3;
        iArr[i2 + 2] = (iNumberOfTrailingZeros << 20) | i4;
        messageFieldClass = fieldInfo.getMessageFieldClass();
        if (fieldInfo.getMapDefaultEntry() != null) {
            if (messageFieldClass != null) {
                objArr[((i2 / 3) * 2) + 1] = messageFieldClass;
                return;
            } else {
                if (fieldInfo.getEnumVerifier() != null) {
                    objArr[((i2 / 3) * 2) + 1] = fieldInfo.getEnumVerifier();
                    return;
                }
                return;
            }
        }
        i6 = (i2 / 3) * 2;
        objArr[i6] = fieldInfo.getMapDefaultEntry();
        if (messageFieldClass != null) {
            objArr[i6 + 1] = messageFieldClass;
        } else if (fieldInfo.getEnumVerifier() != null) {
            objArr[i6 + 1] = fieldInfo.getEnumVerifier();
        }
    }

    private static int type(int i2) {
        return (i2 & FIELD_TYPE_MASK) >>> 20;
    }

    private int typeAndOffsetAt(int i2) {
        return this.buffer[i2 + 1];
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    private void writeFieldsInAscendingOrderProto2(T t2, Writer writer) {
        Iterator it;
        Map.Entry<?, ?> entry;
        Map.Entry<?, ?> entry2;
        int i2;
        if (this.hasExtensions) {
            FieldSet<T> extensions = this.extensionSchema.getExtensions(t2);
            if (extensions.isEmpty()) {
                it = null;
                entry = null;
            } else {
                it = extensions.iterator();
                entry = (Map.Entry) it.next();
            }
        } else {
            it = null;
            entry = null;
        }
        int i3 = -1;
        int length = this.buffer.length;
        Unsafe unsafe = UNSAFE;
        int i4 = 0;
        int i5 = 0;
        while (i4 < length) {
            int iTypeAndOffsetAt = typeAndOffsetAt(i4);
            int iNumberAt = numberAt(i4);
            int iType = type(iTypeAndOffsetAt);
            if (this.proto3 || iType > 17) {
                entry2 = entry;
                i2 = 0;
            } else {
                int i6 = this.buffer[i4 + 2];
                int i7 = i6 & OFFSET_MASK;
                Map.Entry<?, ?> entry3 = entry;
                if (i7 != i3) {
                    i5 = unsafe.getInt(t2, i7);
                    i3 = i7;
                }
                i2 = 1 << (i6 >>> 20);
                entry2 = entry3;
            }
            while (entry2 != null && this.extensionSchema.extensionNumber(entry2) <= iNumberAt) {
                this.extensionSchema.serializeExtension(writer, entry2);
                entry2 = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            Map.Entry<?, ?> entry4 = entry2;
            int i8 = i3;
            long jOffset = offset(iTypeAndOffsetAt);
            switch (iType) {
                case 0:
                    if ((i2 & i5) != 0) {
                        writer.writeDouble(iNumberAt, doubleAt(t2, jOffset));
                        continue;
                    }
                    i4 += 3;
                    i3 = i8;
                    entry = entry4;
                    break;
                case 1:
                    if ((i2 & i5) != 0) {
                        writer.writeFloat(iNumberAt, floatAt(t2, jOffset));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = i8;
                    entry = entry4;
                    break;
                case 2:
                    if ((i2 & i5) != 0) {
                        writer.writeInt64(iNumberAt, unsafe.getLong(t2, jOffset));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = i8;
                    entry = entry4;
                    break;
                case 3:
                    if ((i2 & i5) != 0) {
                        writer.writeUInt64(iNumberAt, unsafe.getLong(t2, jOffset));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = i8;
                    entry = entry4;
                    break;
                case 4:
                    if ((i2 & i5) != 0) {
                        writer.writeInt32(iNumberAt, unsafe.getInt(t2, jOffset));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = i8;
                    entry = entry4;
                    break;
                case 5:
                    if ((i2 & i5) != 0) {
                        writer.writeFixed64(iNumberAt, unsafe.getLong(t2, jOffset));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = i8;
                    entry = entry4;
                    break;
                case 6:
                    if ((i2 & i5) != 0) {
                        writer.writeFixed32(iNumberAt, unsafe.getInt(t2, jOffset));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = i8;
                    entry = entry4;
                    break;
                case 7:
                    if ((i2 & i5) != 0) {
                        writer.writeBool(iNumberAt, booleanAt(t2, jOffset));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = i8;
                    entry = entry4;
                    break;
                case 8:
                    if ((i2 & i5) != 0) {
                        writeString(iNumberAt, unsafe.getObject(t2, jOffset), writer);
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = i8;
                    entry = entry4;
                    break;
                case 9:
                    if ((i2 & i5) != 0) {
                        writer.writeMessage(iNumberAt, unsafe.getObject(t2, jOffset), getMessageFieldSchema(i4));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = i8;
                    entry = entry4;
                    break;
                case 10:
                    if ((i2 & i5) != 0) {
                        writer.writeBytes(iNumberAt, (ByteString) unsafe.getObject(t2, jOffset));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = i8;
                    entry = entry4;
                    break;
                case 11:
                    if ((i2 & i5) != 0) {
                        writer.writeUInt32(iNumberAt, unsafe.getInt(t2, jOffset));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = i8;
                    entry = entry4;
                    break;
                case 12:
                    if ((i2 & i5) != 0) {
                        writer.writeEnum(iNumberAt, unsafe.getInt(t2, jOffset));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = i8;
                    entry = entry4;
                    break;
                case 13:
                    if ((i2 & i5) != 0) {
                        writer.writeSFixed32(iNumberAt, unsafe.getInt(t2, jOffset));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = i8;
                    entry = entry4;
                    break;
                case 14:
                    if ((i2 & i5) != 0) {
                        writer.writeSFixed64(iNumberAt, unsafe.getLong(t2, jOffset));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = i8;
                    entry = entry4;
                    break;
                case 15:
                    if ((i2 & i5) != 0) {
                        writer.writeSInt32(iNumberAt, unsafe.getInt(t2, jOffset));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = i8;
                    entry = entry4;
                    break;
                case 16:
                    if ((i2 & i5) != 0) {
                        writer.writeSInt64(iNumberAt, unsafe.getLong(t2, jOffset));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = i8;
                    entry = entry4;
                    break;
                case 17:
                    if ((i2 & i5) != 0) {
                        writer.writeGroup(iNumberAt, unsafe.getObject(t2, jOffset), getMessageFieldSchema(i4));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = i8;
                    entry = entry4;
                    break;
                case 18:
                    SchemaUtil.writeDoubleList(numberAt(i4), (List) unsafe.getObject(t2, jOffset), writer, false);
                    continue;
                    i4 += 3;
                    i3 = i8;
                    entry = entry4;
                    break;
                case 19:
                    SchemaUtil.writeFloatList(numberAt(i4), (List) unsafe.getObject(t2, jOffset), writer, false);
                    continue;
                    i4 += 3;
                    i3 = i8;
                    entry = entry4;
                    break;
                case 20:
                    SchemaUtil.writeInt64List(numberAt(i4), (List) unsafe.getObject(t2, jOffset), writer, false);
                    continue;
                    i4 += 3;
                    i3 = i8;
                    entry = entry4;
                    break;
                case 21:
                    SchemaUtil.writeUInt64List(numberAt(i4), (List) unsafe.getObject(t2, jOffset), writer, false);
                    continue;
                    i4 += 3;
                    i3 = i8;
                    entry = entry4;
                    break;
                case 22:
                    SchemaUtil.writeInt32List(numberAt(i4), (List) unsafe.getObject(t2, jOffset), writer, false);
                    continue;
                    i4 += 3;
                    i3 = i8;
                    entry = entry4;
                    break;
                case 23:
                    SchemaUtil.writeFixed64List(numberAt(i4), (List) unsafe.getObject(t2, jOffset), writer, false);
                    continue;
                    i4 += 3;
                    i3 = i8;
                    entry = entry4;
                    break;
                case 24:
                    SchemaUtil.writeFixed32List(numberAt(i4), (List) unsafe.getObject(t2, jOffset), writer, false);
                    continue;
                    i4 += 3;
                    i3 = i8;
                    entry = entry4;
                    break;
                case 25:
                    SchemaUtil.writeBoolList(numberAt(i4), (List) unsafe.getObject(t2, jOffset), writer, false);
                    continue;
                    i4 += 3;
                    i3 = i8;
                    entry = entry4;
                    break;
                case 26:
                    SchemaUtil.writeStringList(numberAt(i4), (List) unsafe.getObject(t2, jOffset), writer);
                    break;
                case DescriptorProtos.FileOptions.JAVA_STRING_CHECK_UTF8_FIELD_NUMBER /* 27 */:
                    SchemaUtil.writeMessageList(numberAt(i4), (List) unsafe.getObject(t2, jOffset), writer, getMessageFieldSchema(i4));
                    break;
                case r.f2680j /* 28 */:
                    SchemaUtil.writeBytesList(numberAt(i4), (List) unsafe.getObject(t2, jOffset), writer);
                    break;
                case 29:
                    SchemaUtil.writeUInt32List(numberAt(i4), (List) unsafe.getObject(t2, jOffset), writer, false);
                    continue;
                    i4 += 3;
                    i3 = i8;
                    entry = entry4;
                    break;
                case 30:
                    SchemaUtil.writeEnumList(numberAt(i4), (List) unsafe.getObject(t2, jOffset), writer, false);
                    continue;
                    i4 += 3;
                    i3 = i8;
                    entry = entry4;
                    break;
                case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                    SchemaUtil.writeSFixed32List(numberAt(i4), (List) unsafe.getObject(t2, jOffset), writer, false);
                    continue;
                    i4 += 3;
                    i3 = i8;
                    entry = entry4;
                    break;
                case 32:
                    SchemaUtil.writeSFixed64List(numberAt(i4), (List) unsafe.getObject(t2, jOffset), writer, false);
                    continue;
                    i4 += 3;
                    i3 = i8;
                    entry = entry4;
                    break;
                case 33:
                    SchemaUtil.writeSInt32List(numberAt(i4), (List) unsafe.getObject(t2, jOffset), writer, false);
                    continue;
                    i4 += 3;
                    i3 = i8;
                    entry = entry4;
                    break;
                case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                    SchemaUtil.writeSInt64List(numberAt(i4), (List) unsafe.getObject(t2, jOffset), writer, false);
                    continue;
                    i4 += 3;
                    i3 = i8;
                    entry = entry4;
                    break;
                case 35:
                    SchemaUtil.writeDoubleList(numberAt(i4), (List) unsafe.getObject(t2, jOffset), writer, true);
                    break;
                case DescriptorProtos.FileOptions.OBJC_CLASS_PREFIX_FIELD_NUMBER /* 36 */:
                    SchemaUtil.writeFloatList(numberAt(i4), (List) unsafe.getObject(t2, jOffset), writer, true);
                    break;
                case DescriptorProtos.FileOptions.CSHARP_NAMESPACE_FIELD_NUMBER /* 37 */:
                    SchemaUtil.writeInt64List(numberAt(i4), (List) unsafe.getObject(t2, jOffset), writer, true);
                    break;
                case 38:
                    SchemaUtil.writeUInt64List(numberAt(i4), (List) unsafe.getObject(t2, jOffset), writer, true);
                    break;
                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                    SchemaUtil.writeInt32List(numberAt(i4), (List) unsafe.getObject(t2, jOffset), writer, true);
                    break;
                case DescriptorProtos.FileOptions.PHP_CLASS_PREFIX_FIELD_NUMBER /* 40 */:
                    SchemaUtil.writeFixed64List(numberAt(i4), (List) unsafe.getObject(t2, jOffset), writer, true);
                    break;
                case DescriptorProtos.FileOptions.PHP_NAMESPACE_FIELD_NUMBER /* 41 */:
                    SchemaUtil.writeFixed32List(numberAt(i4), (List) unsafe.getObject(t2, jOffset), writer, true);
                    break;
                case DescriptorProtos.FileOptions.PHP_GENERIC_SERVICES_FIELD_NUMBER /* 42 */:
                    SchemaUtil.writeBoolList(numberAt(i4), (List) unsafe.getObject(t2, jOffset), writer, true);
                    break;
                case 43:
                    SchemaUtil.writeUInt32List(numberAt(i4), (List) unsafe.getObject(t2, jOffset), writer, true);
                    break;
                case DescriptorProtos.FileOptions.PHP_METADATA_NAMESPACE_FIELD_NUMBER /* 44 */:
                    SchemaUtil.writeEnumList(numberAt(i4), (List) unsafe.getObject(t2, jOffset), writer, true);
                    break;
                case DescriptorProtos.FileOptions.RUBY_PACKAGE_FIELD_NUMBER /* 45 */:
                    SchemaUtil.writeSFixed32List(numberAt(i4), (List) unsafe.getObject(t2, jOffset), writer, true);
                    break;
                case 46:
                    SchemaUtil.writeSFixed64List(numberAt(i4), (List) unsafe.getObject(t2, jOffset), writer, true);
                    break;
                case 47:
                    SchemaUtil.writeSInt32List(numberAt(i4), (List) unsafe.getObject(t2, jOffset), writer, true);
                    break;
                case 48:
                    SchemaUtil.writeSInt64List(numberAt(i4), (List) unsafe.getObject(t2, jOffset), writer, true);
                    break;
                case 49:
                    SchemaUtil.writeGroupList(numberAt(i4), (List) unsafe.getObject(t2, jOffset), writer, getMessageFieldSchema(i4));
                    break;
                case 50:
                    writeMapHelper(writer, iNumberAt, unsafe.getObject(t2, jOffset), i4);
                    break;
                case ONEOF_TYPE_OFFSET /* 51 */:
                    if (isOneofPresent(t2, iNumberAt, i4)) {
                        writer.writeDouble(iNumberAt, oneofDoubleAt(t2, jOffset));
                    }
                    break;
                case 52:
                    if (isOneofPresent(t2, iNumberAt, i4)) {
                        writer.writeFloat(iNumberAt, oneofFloatAt(t2, jOffset));
                    }
                    break;
                case 53:
                    if (isOneofPresent(t2, iNumberAt, i4)) {
                        writer.writeInt64(iNumberAt, oneofLongAt(t2, jOffset));
                    }
                    break;
                case 54:
                    if (isOneofPresent(t2, iNumberAt, i4)) {
                        writer.writeUInt64(iNumberAt, oneofLongAt(t2, jOffset));
                    }
                    break;
                case 55:
                    if (isOneofPresent(t2, iNumberAt, i4)) {
                        writer.writeInt32(iNumberAt, oneofIntAt(t2, jOffset));
                    }
                    break;
                case 56:
                    if (isOneofPresent(t2, iNumberAt, i4)) {
                        writer.writeFixed64(iNumberAt, oneofLongAt(t2, jOffset));
                    }
                    break;
                case 57:
                    if (isOneofPresent(t2, iNumberAt, i4)) {
                        writer.writeFixed32(iNumberAt, oneofIntAt(t2, jOffset));
                    }
                    break;
                case 58:
                    if (isOneofPresent(t2, iNumberAt, i4)) {
                        writer.writeBool(iNumberAt, oneofBooleanAt(t2, jOffset));
                    }
                    break;
                case 59:
                    if (isOneofPresent(t2, iNumberAt, i4)) {
                        writeString(iNumberAt, unsafe.getObject(t2, jOffset), writer);
                    }
                    break;
                case 60:
                    if (isOneofPresent(t2, iNumberAt, i4)) {
                        writer.writeMessage(iNumberAt, unsafe.getObject(t2, jOffset), getMessageFieldSchema(i4));
                    }
                    break;
                case 61:
                    if (isOneofPresent(t2, iNumberAt, i4)) {
                        writer.writeBytes(iNumberAt, (ByteString) unsafe.getObject(t2, jOffset));
                    }
                    break;
                case 62:
                    if (isOneofPresent(t2, iNumberAt, i4)) {
                        writer.writeUInt32(iNumberAt, oneofIntAt(t2, jOffset));
                    }
                    break;
                case 63:
                    if (isOneofPresent(t2, iNumberAt, i4)) {
                        writer.writeEnum(iNumberAt, oneofIntAt(t2, jOffset));
                    }
                    break;
                case 64:
                    if (isOneofPresent(t2, iNumberAt, i4)) {
                        writer.writeSFixed32(iNumberAt, oneofIntAt(t2, jOffset));
                    }
                    break;
                case 65:
                    if (isOneofPresent(t2, iNumberAt, i4)) {
                        writer.writeSFixed64(iNumberAt, oneofLongAt(t2, jOffset));
                    }
                    break;
                case 66:
                    if (isOneofPresent(t2, iNumberAt, i4)) {
                        writer.writeSInt32(iNumberAt, oneofIntAt(t2, jOffset));
                    }
                    break;
                case 67:
                    if (isOneofPresent(t2, iNumberAt, i4)) {
                        writer.writeSInt64(iNumberAt, oneofLongAt(t2, jOffset));
                    }
                    break;
                case 68:
                    if (isOneofPresent(t2, iNumberAt, i4)) {
                        writer.writeGroup(iNumberAt, unsafe.getObject(t2, jOffset), getMessageFieldSchema(i4));
                    }
                    break;
            }
            i4 += 3;
            i3 = i8;
            entry = entry4;
        }
        while (entry != null) {
            this.extensionSchema.serializeExtension(writer, entry);
            entry = it.hasNext() ? (Map.Entry) it.next() : null;
        }
        writeUnknownInMessageTo(this.unknownFieldSchema, t2, writer);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    private void writeFieldsInAscendingOrderProto3(T t2, Writer writer) {
        Iterator it;
        Map.Entry<?, ?> entry;
        if (this.hasExtensions) {
            FieldSet<T> extensions = this.extensionSchema.getExtensions(t2);
            if (extensions.isEmpty()) {
                it = null;
                entry = null;
            } else {
                it = extensions.iterator();
                entry = (Map.Entry) it.next();
            }
        } else {
            it = null;
            entry = null;
        }
        int length = this.buffer.length;
        for (int i2 = 0; i2 < length; i2 += 3) {
            int iTypeAndOffsetAt = typeAndOffsetAt(i2);
            int iNumberAt = numberAt(i2);
            while (entry != null && this.extensionSchema.extensionNumber(entry) <= iNumberAt) {
                this.extensionSchema.serializeExtension(writer, entry);
                entry = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            switch (type(iTypeAndOffsetAt)) {
                case 0:
                    if (isFieldPresent(t2, i2)) {
                        writer.writeDouble(iNumberAt, doubleAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 1:
                    if (isFieldPresent(t2, i2)) {
                        writer.writeFloat(iNumberAt, floatAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 2:
                    if (isFieldPresent(t2, i2)) {
                        writer.writeInt64(iNumberAt, longAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 3:
                    if (isFieldPresent(t2, i2)) {
                        writer.writeUInt64(iNumberAt, longAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 4:
                    if (isFieldPresent(t2, i2)) {
                        writer.writeInt32(iNumberAt, intAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 5:
                    if (isFieldPresent(t2, i2)) {
                        writer.writeFixed64(iNumberAt, longAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 6:
                    if (isFieldPresent(t2, i2)) {
                        writer.writeFixed32(iNumberAt, intAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 7:
                    if (isFieldPresent(t2, i2)) {
                        writer.writeBool(iNumberAt, booleanAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 8:
                    if (isFieldPresent(t2, i2)) {
                        writeString(iNumberAt, UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer);
                    }
                    break;
                case 9:
                    if (isFieldPresent(t2, i2)) {
                        writer.writeMessage(iNumberAt, UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), getMessageFieldSchema(i2));
                    }
                    break;
                case 10:
                    if (isFieldPresent(t2, i2)) {
                        writer.writeBytes(iNumberAt, (ByteString) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 11:
                    if (isFieldPresent(t2, i2)) {
                        writer.writeUInt32(iNumberAt, intAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 12:
                    if (isFieldPresent(t2, i2)) {
                        writer.writeEnum(iNumberAt, intAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 13:
                    if (isFieldPresent(t2, i2)) {
                        writer.writeSFixed32(iNumberAt, intAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 14:
                    if (isFieldPresent(t2, i2)) {
                        writer.writeSFixed64(iNumberAt, longAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 15:
                    if (isFieldPresent(t2, i2)) {
                        writer.writeSInt32(iNumberAt, intAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 16:
                    if (isFieldPresent(t2, i2)) {
                        writer.writeSInt64(iNumberAt, longAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 17:
                    if (isFieldPresent(t2, i2)) {
                        writer.writeGroup(iNumberAt, UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), getMessageFieldSchema(i2));
                    }
                    break;
                case 18:
                    SchemaUtil.writeDoubleList(numberAt(i2), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 19:
                    SchemaUtil.writeFloatList(numberAt(i2), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 20:
                    SchemaUtil.writeInt64List(numberAt(i2), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 21:
                    SchemaUtil.writeUInt64List(numberAt(i2), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 22:
                    SchemaUtil.writeInt32List(numberAt(i2), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 23:
                    SchemaUtil.writeFixed64List(numberAt(i2), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 24:
                    SchemaUtil.writeFixed32List(numberAt(i2), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 25:
                    SchemaUtil.writeBoolList(numberAt(i2), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 26:
                    SchemaUtil.writeStringList(numberAt(i2), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer);
                    break;
                case DescriptorProtos.FileOptions.JAVA_STRING_CHECK_UTF8_FIELD_NUMBER /* 27 */:
                    SchemaUtil.writeMessageList(numberAt(i2), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, getMessageFieldSchema(i2));
                    break;
                case r.f2680j /* 28 */:
                    SchemaUtil.writeBytesList(numberAt(i2), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer);
                    break;
                case 29:
                    SchemaUtil.writeUInt32List(numberAt(i2), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 30:
                    SchemaUtil.writeEnumList(numberAt(i2), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                    SchemaUtil.writeSFixed32List(numberAt(i2), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 32:
                    SchemaUtil.writeSFixed64List(numberAt(i2), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 33:
                    SchemaUtil.writeSInt32List(numberAt(i2), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                    SchemaUtil.writeSInt64List(numberAt(i2), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 35:
                    SchemaUtil.writeDoubleList(numberAt(i2), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case DescriptorProtos.FileOptions.OBJC_CLASS_PREFIX_FIELD_NUMBER /* 36 */:
                    SchemaUtil.writeFloatList(numberAt(i2), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case DescriptorProtos.FileOptions.CSHARP_NAMESPACE_FIELD_NUMBER /* 37 */:
                    SchemaUtil.writeInt64List(numberAt(i2), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 38:
                    SchemaUtil.writeUInt64List(numberAt(i2), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                    SchemaUtil.writeInt32List(numberAt(i2), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case DescriptorProtos.FileOptions.PHP_CLASS_PREFIX_FIELD_NUMBER /* 40 */:
                    SchemaUtil.writeFixed64List(numberAt(i2), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case DescriptorProtos.FileOptions.PHP_NAMESPACE_FIELD_NUMBER /* 41 */:
                    SchemaUtil.writeFixed32List(numberAt(i2), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case DescriptorProtos.FileOptions.PHP_GENERIC_SERVICES_FIELD_NUMBER /* 42 */:
                    SchemaUtil.writeBoolList(numberAt(i2), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 43:
                    SchemaUtil.writeUInt32List(numberAt(i2), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case DescriptorProtos.FileOptions.PHP_METADATA_NAMESPACE_FIELD_NUMBER /* 44 */:
                    SchemaUtil.writeEnumList(numberAt(i2), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case DescriptorProtos.FileOptions.RUBY_PACKAGE_FIELD_NUMBER /* 45 */:
                    SchemaUtil.writeSFixed32List(numberAt(i2), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 46:
                    SchemaUtil.writeSFixed64List(numberAt(i2), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 47:
                    SchemaUtil.writeSInt32List(numberAt(i2), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 48:
                    SchemaUtil.writeSInt64List(numberAt(i2), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 49:
                    SchemaUtil.writeGroupList(numberAt(i2), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, getMessageFieldSchema(i2));
                    break;
                case 50:
                    writeMapHelper(writer, iNumberAt, UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), i2);
                    break;
                case ONEOF_TYPE_OFFSET /* 51 */:
                    if (isOneofPresent(t2, iNumberAt, i2)) {
                        writer.writeDouble(iNumberAt, oneofDoubleAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 52:
                    if (isOneofPresent(t2, iNumberAt, i2)) {
                        writer.writeFloat(iNumberAt, oneofFloatAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 53:
                    if (isOneofPresent(t2, iNumberAt, i2)) {
                        writer.writeInt64(iNumberAt, oneofLongAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 54:
                    if (isOneofPresent(t2, iNumberAt, i2)) {
                        writer.writeUInt64(iNumberAt, oneofLongAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 55:
                    if (isOneofPresent(t2, iNumberAt, i2)) {
                        writer.writeInt32(iNumberAt, oneofIntAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 56:
                    if (isOneofPresent(t2, iNumberAt, i2)) {
                        writer.writeFixed64(iNumberAt, oneofLongAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 57:
                    if (isOneofPresent(t2, iNumberAt, i2)) {
                        writer.writeFixed32(iNumberAt, oneofIntAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 58:
                    if (isOneofPresent(t2, iNumberAt, i2)) {
                        writer.writeBool(iNumberAt, oneofBooleanAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 59:
                    if (isOneofPresent(t2, iNumberAt, i2)) {
                        writeString(iNumberAt, UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer);
                    }
                    break;
                case 60:
                    if (isOneofPresent(t2, iNumberAt, i2)) {
                        writer.writeMessage(iNumberAt, UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), getMessageFieldSchema(i2));
                    }
                    break;
                case 61:
                    if (isOneofPresent(t2, iNumberAt, i2)) {
                        writer.writeBytes(iNumberAt, (ByteString) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 62:
                    if (isOneofPresent(t2, iNumberAt, i2)) {
                        writer.writeUInt32(iNumberAt, oneofIntAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 63:
                    if (isOneofPresent(t2, iNumberAt, i2)) {
                        writer.writeEnum(iNumberAt, oneofIntAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 64:
                    if (isOneofPresent(t2, iNumberAt, i2)) {
                        writer.writeSFixed32(iNumberAt, oneofIntAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 65:
                    if (isOneofPresent(t2, iNumberAt, i2)) {
                        writer.writeSFixed64(iNumberAt, oneofLongAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 66:
                    if (isOneofPresent(t2, iNumberAt, i2)) {
                        writer.writeSInt32(iNumberAt, oneofIntAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 67:
                    if (isOneofPresent(t2, iNumberAt, i2)) {
                        writer.writeSInt64(iNumberAt, oneofLongAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 68:
                    if (isOneofPresent(t2, iNumberAt, i2)) {
                        writer.writeGroup(iNumberAt, UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), getMessageFieldSchema(i2));
                    }
                    break;
            }
        }
        while (entry != null) {
            this.extensionSchema.serializeExtension(writer, entry);
            entry = it.hasNext() ? (Map.Entry) it.next() : null;
        }
        writeUnknownInMessageTo(this.unknownFieldSchema, t2, writer);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    private void writeFieldsInDescendingOrder(T t2, Writer writer) {
        Iterator itDescendingIterator;
        Map.Entry<?, ?> entry;
        writeUnknownInMessageTo(this.unknownFieldSchema, t2, writer);
        if (this.hasExtensions) {
            FieldSet<T> extensions = this.extensionSchema.getExtensions(t2);
            if (extensions.isEmpty()) {
                itDescendingIterator = null;
                entry = null;
            } else {
                itDescendingIterator = extensions.descendingIterator();
                entry = (Map.Entry) itDescendingIterator.next();
            }
        } else {
            itDescendingIterator = null;
            entry = null;
        }
        for (int length = this.buffer.length - 3; length >= 0; length -= 3) {
            int iTypeAndOffsetAt = typeAndOffsetAt(length);
            int iNumberAt = numberAt(length);
            while (entry != null && this.extensionSchema.extensionNumber(entry) > iNumberAt) {
                this.extensionSchema.serializeExtension(writer, entry);
                entry = itDescendingIterator.hasNext() ? (Map.Entry) itDescendingIterator.next() : null;
            }
            switch (type(iTypeAndOffsetAt)) {
                case 0:
                    if (isFieldPresent(t2, length)) {
                        writer.writeDouble(iNumberAt, doubleAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 1:
                    if (isFieldPresent(t2, length)) {
                        writer.writeFloat(iNumberAt, floatAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 2:
                    if (isFieldPresent(t2, length)) {
                        writer.writeInt64(iNumberAt, longAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 3:
                    if (isFieldPresent(t2, length)) {
                        writer.writeUInt64(iNumberAt, longAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 4:
                    if (isFieldPresent(t2, length)) {
                        writer.writeInt32(iNumberAt, intAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 5:
                    if (isFieldPresent(t2, length)) {
                        writer.writeFixed64(iNumberAt, longAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 6:
                    if (isFieldPresent(t2, length)) {
                        writer.writeFixed32(iNumberAt, intAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 7:
                    if (isFieldPresent(t2, length)) {
                        writer.writeBool(iNumberAt, booleanAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 8:
                    if (isFieldPresent(t2, length)) {
                        writeString(iNumberAt, UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer);
                    }
                    break;
                case 9:
                    if (isFieldPresent(t2, length)) {
                        writer.writeMessage(iNumberAt, UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), getMessageFieldSchema(length));
                    }
                    break;
                case 10:
                    if (isFieldPresent(t2, length)) {
                        writer.writeBytes(iNumberAt, (ByteString) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 11:
                    if (isFieldPresent(t2, length)) {
                        writer.writeUInt32(iNumberAt, intAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 12:
                    if (isFieldPresent(t2, length)) {
                        writer.writeEnum(iNumberAt, intAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 13:
                    if (isFieldPresent(t2, length)) {
                        writer.writeSFixed32(iNumberAt, intAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 14:
                    if (isFieldPresent(t2, length)) {
                        writer.writeSFixed64(iNumberAt, longAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 15:
                    if (isFieldPresent(t2, length)) {
                        writer.writeSInt32(iNumberAt, intAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 16:
                    if (isFieldPresent(t2, length)) {
                        writer.writeSInt64(iNumberAt, longAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 17:
                    if (isFieldPresent(t2, length)) {
                        writer.writeGroup(iNumberAt, UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), getMessageFieldSchema(length));
                    }
                    break;
                case 18:
                    SchemaUtil.writeDoubleList(numberAt(length), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 19:
                    SchemaUtil.writeFloatList(numberAt(length), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 20:
                    SchemaUtil.writeInt64List(numberAt(length), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 21:
                    SchemaUtil.writeUInt64List(numberAt(length), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 22:
                    SchemaUtil.writeInt32List(numberAt(length), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 23:
                    SchemaUtil.writeFixed64List(numberAt(length), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 24:
                    SchemaUtil.writeFixed32List(numberAt(length), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 25:
                    SchemaUtil.writeBoolList(numberAt(length), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 26:
                    SchemaUtil.writeStringList(numberAt(length), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer);
                    break;
                case DescriptorProtos.FileOptions.JAVA_STRING_CHECK_UTF8_FIELD_NUMBER /* 27 */:
                    SchemaUtil.writeMessageList(numberAt(length), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, getMessageFieldSchema(length));
                    break;
                case r.f2680j /* 28 */:
                    SchemaUtil.writeBytesList(numberAt(length), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer);
                    break;
                case 29:
                    SchemaUtil.writeUInt32List(numberAt(length), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 30:
                    SchemaUtil.writeEnumList(numberAt(length), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                    SchemaUtil.writeSFixed32List(numberAt(length), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 32:
                    SchemaUtil.writeSFixed64List(numberAt(length), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 33:
                    SchemaUtil.writeSInt32List(numberAt(length), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                    SchemaUtil.writeSInt64List(numberAt(length), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 35:
                    SchemaUtil.writeDoubleList(numberAt(length), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case DescriptorProtos.FileOptions.OBJC_CLASS_PREFIX_FIELD_NUMBER /* 36 */:
                    SchemaUtil.writeFloatList(numberAt(length), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case DescriptorProtos.FileOptions.CSHARP_NAMESPACE_FIELD_NUMBER /* 37 */:
                    SchemaUtil.writeInt64List(numberAt(length), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 38:
                    SchemaUtil.writeUInt64List(numberAt(length), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                    SchemaUtil.writeInt32List(numberAt(length), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case DescriptorProtos.FileOptions.PHP_CLASS_PREFIX_FIELD_NUMBER /* 40 */:
                    SchemaUtil.writeFixed64List(numberAt(length), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case DescriptorProtos.FileOptions.PHP_NAMESPACE_FIELD_NUMBER /* 41 */:
                    SchemaUtil.writeFixed32List(numberAt(length), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case DescriptorProtos.FileOptions.PHP_GENERIC_SERVICES_FIELD_NUMBER /* 42 */:
                    SchemaUtil.writeBoolList(numberAt(length), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 43:
                    SchemaUtil.writeUInt32List(numberAt(length), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case DescriptorProtos.FileOptions.PHP_METADATA_NAMESPACE_FIELD_NUMBER /* 44 */:
                    SchemaUtil.writeEnumList(numberAt(length), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case DescriptorProtos.FileOptions.RUBY_PACKAGE_FIELD_NUMBER /* 45 */:
                    SchemaUtil.writeSFixed32List(numberAt(length), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 46:
                    SchemaUtil.writeSFixed64List(numberAt(length), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 47:
                    SchemaUtil.writeSInt32List(numberAt(length), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 48:
                    SchemaUtil.writeSInt64List(numberAt(length), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 49:
                    SchemaUtil.writeGroupList(numberAt(length), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, getMessageFieldSchema(length));
                    break;
                case 50:
                    writeMapHelper(writer, iNumberAt, UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), length);
                    break;
                case ONEOF_TYPE_OFFSET /* 51 */:
                    if (isOneofPresent(t2, iNumberAt, length)) {
                        writer.writeDouble(iNumberAt, oneofDoubleAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 52:
                    if (isOneofPresent(t2, iNumberAt, length)) {
                        writer.writeFloat(iNumberAt, oneofFloatAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 53:
                    if (isOneofPresent(t2, iNumberAt, length)) {
                        writer.writeInt64(iNumberAt, oneofLongAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 54:
                    if (isOneofPresent(t2, iNumberAt, length)) {
                        writer.writeUInt64(iNumberAt, oneofLongAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 55:
                    if (isOneofPresent(t2, iNumberAt, length)) {
                        writer.writeInt32(iNumberAt, oneofIntAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 56:
                    if (isOneofPresent(t2, iNumberAt, length)) {
                        writer.writeFixed64(iNumberAt, oneofLongAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 57:
                    if (isOneofPresent(t2, iNumberAt, length)) {
                        writer.writeFixed32(iNumberAt, oneofIntAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 58:
                    if (isOneofPresent(t2, iNumberAt, length)) {
                        writer.writeBool(iNumberAt, oneofBooleanAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 59:
                    if (isOneofPresent(t2, iNumberAt, length)) {
                        writeString(iNumberAt, UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer);
                    }
                    break;
                case 60:
                    if (isOneofPresent(t2, iNumberAt, length)) {
                        writer.writeMessage(iNumberAt, UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), getMessageFieldSchema(length));
                    }
                    break;
                case 61:
                    if (isOneofPresent(t2, iNumberAt, length)) {
                        writer.writeBytes(iNumberAt, (ByteString) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 62:
                    if (isOneofPresent(t2, iNumberAt, length)) {
                        writer.writeUInt32(iNumberAt, oneofIntAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 63:
                    if (isOneofPresent(t2, iNumberAt, length)) {
                        writer.writeEnum(iNumberAt, oneofIntAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 64:
                    if (isOneofPresent(t2, iNumberAt, length)) {
                        writer.writeSFixed32(iNumberAt, oneofIntAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 65:
                    if (isOneofPresent(t2, iNumberAt, length)) {
                        writer.writeSFixed64(iNumberAt, oneofLongAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 66:
                    if (isOneofPresent(t2, iNumberAt, length)) {
                        writer.writeSInt32(iNumberAt, oneofIntAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 67:
                    if (isOneofPresent(t2, iNumberAt, length)) {
                        writer.writeSInt64(iNumberAt, oneofLongAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 68:
                    if (isOneofPresent(t2, iNumberAt, length)) {
                        writer.writeGroup(iNumberAt, UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), getMessageFieldSchema(length));
                    }
                    break;
            }
        }
        while (entry != null) {
            this.extensionSchema.serializeExtension(writer, entry);
            entry = itDescendingIterator.hasNext() ? (Map.Entry) itDescendingIterator.next() : null;
        }
    }

    private <K, V> void writeMapHelper(Writer writer, int i2, Object obj, int i3) {
        if (obj != null) {
            writer.writeMap(i2, this.mapFieldSchema.forMapMetadata(getMapFieldDefaultEntry(i3)), this.mapFieldSchema.forMapData(obj));
        }
    }

    private void writeString(int i2, Object obj, Writer writer) {
        if (obj instanceof String) {
            writer.writeString(i2, (String) obj);
        } else {
            writer.writeBytes(i2, (ByteString) obj);
        }
    }

    private <UT, UB> void writeUnknownInMessageTo(UnknownFieldSchema<UT, UB> unknownFieldSchema, T t2, Writer writer) {
        unknownFieldSchema.writeTo(unknownFieldSchema.getFromMessage(t2), writer);
    }

    @Override // com.google.protobuf.Schema
    public boolean equals(T t2, T t3) {
        int length = this.buffer.length;
        for (int i2 = 0; i2 < length; i2 += 3) {
            if (!equals(t2, t3, i2)) {
                return false;
            }
        }
        if (!this.unknownFieldSchema.getFromMessage(t2).equals(this.unknownFieldSchema.getFromMessage(t3))) {
            return false;
        }
        if (this.hasExtensions) {
            return this.extensionSchema.getExtensions(t2).equals(this.extensionSchema.getExtensions(t3));
        }
        return true;
    }

    int getSchemaSize() {
        return this.buffer.length * 3;
    }

    @Override // com.google.protobuf.Schema
    public int getSerializedSize(T t2) {
        return this.proto3 ? getSerializedSizeProto3(t2) : getSerializedSizeProto2(t2);
    }

    @Override // com.google.protobuf.Schema
    public int hashCode(T t2) {
        int i2;
        int iHashLong;
        int length = this.buffer.length;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4 += 3) {
            int iTypeAndOffsetAt = typeAndOffsetAt(i4);
            int iNumberAt = numberAt(i4);
            long jOffset = offset(iTypeAndOffsetAt);
            int iHashCode = 37;
            switch (type(iTypeAndOffsetAt)) {
                case 0:
                    i2 = i3 * 53;
                    iHashLong = Internal.hashLong(Double.doubleToLongBits(UnsafeUtil.getDouble(t2, jOffset)));
                    i3 = i2 + iHashLong;
                    break;
                case 1:
                    i2 = i3 * 53;
                    iHashLong = Float.floatToIntBits(UnsafeUtil.getFloat(t2, jOffset));
                    i3 = i2 + iHashLong;
                    break;
                case 2:
                    i2 = i3 * 53;
                    iHashLong = Internal.hashLong(UnsafeUtil.getLong(t2, jOffset));
                    i3 = i2 + iHashLong;
                    break;
                case 3:
                    i2 = i3 * 53;
                    iHashLong = Internal.hashLong(UnsafeUtil.getLong(t2, jOffset));
                    i3 = i2 + iHashLong;
                    break;
                case 4:
                    i2 = i3 * 53;
                    iHashLong = UnsafeUtil.getInt(t2, jOffset);
                    i3 = i2 + iHashLong;
                    break;
                case 5:
                    i2 = i3 * 53;
                    iHashLong = Internal.hashLong(UnsafeUtil.getLong(t2, jOffset));
                    i3 = i2 + iHashLong;
                    break;
                case 6:
                    i2 = i3 * 53;
                    iHashLong = UnsafeUtil.getInt(t2, jOffset);
                    i3 = i2 + iHashLong;
                    break;
                case 7:
                    i2 = i3 * 53;
                    iHashLong = Internal.hashBoolean(UnsafeUtil.getBoolean(t2, jOffset));
                    i3 = i2 + iHashLong;
                    break;
                case 8:
                    i2 = i3 * 53;
                    iHashLong = ((String) UnsafeUtil.getObject(t2, jOffset)).hashCode();
                    i3 = i2 + iHashLong;
                    break;
                case 9:
                    Object object = UnsafeUtil.getObject(t2, jOffset);
                    if (object != null) {
                        iHashCode = object.hashCode();
                    }
                    i3 = (i3 * 53) + iHashCode;
                    break;
                case 10:
                    i2 = i3 * 53;
                    iHashLong = UnsafeUtil.getObject(t2, jOffset).hashCode();
                    i3 = i2 + iHashLong;
                    break;
                case 11:
                    i2 = i3 * 53;
                    iHashLong = UnsafeUtil.getInt(t2, jOffset);
                    i3 = i2 + iHashLong;
                    break;
                case 12:
                    i2 = i3 * 53;
                    iHashLong = UnsafeUtil.getInt(t2, jOffset);
                    i3 = i2 + iHashLong;
                    break;
                case 13:
                    i2 = i3 * 53;
                    iHashLong = UnsafeUtil.getInt(t2, jOffset);
                    i3 = i2 + iHashLong;
                    break;
                case 14:
                    i2 = i3 * 53;
                    iHashLong = Internal.hashLong(UnsafeUtil.getLong(t2, jOffset));
                    i3 = i2 + iHashLong;
                    break;
                case 15:
                    i2 = i3 * 53;
                    iHashLong = UnsafeUtil.getInt(t2, jOffset);
                    i3 = i2 + iHashLong;
                    break;
                case 16:
                    i2 = i3 * 53;
                    iHashLong = Internal.hashLong(UnsafeUtil.getLong(t2, jOffset));
                    i3 = i2 + iHashLong;
                    break;
                case 17:
                    Object object2 = UnsafeUtil.getObject(t2, jOffset);
                    if (object2 != null) {
                        iHashCode = object2.hashCode();
                    }
                    i3 = (i3 * 53) + iHashCode;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case DescriptorProtos.FileOptions.JAVA_STRING_CHECK_UTF8_FIELD_NUMBER /* 27 */:
                case r.f2680j /* 28 */:
                case 29:
                case 30:
                case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                case 32:
                case 33:
                case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                case 35:
                case DescriptorProtos.FileOptions.OBJC_CLASS_PREFIX_FIELD_NUMBER /* 36 */:
                case DescriptorProtos.FileOptions.CSHARP_NAMESPACE_FIELD_NUMBER /* 37 */:
                case 38:
                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                case DescriptorProtos.FileOptions.PHP_CLASS_PREFIX_FIELD_NUMBER /* 40 */:
                case DescriptorProtos.FileOptions.PHP_NAMESPACE_FIELD_NUMBER /* 41 */:
                case DescriptorProtos.FileOptions.PHP_GENERIC_SERVICES_FIELD_NUMBER /* 42 */:
                case 43:
                case DescriptorProtos.FileOptions.PHP_METADATA_NAMESPACE_FIELD_NUMBER /* 44 */:
                case DescriptorProtos.FileOptions.RUBY_PACKAGE_FIELD_NUMBER /* 45 */:
                case 46:
                case 47:
                case 48:
                case 49:
                    i2 = i3 * 53;
                    iHashLong = UnsafeUtil.getObject(t2, jOffset).hashCode();
                    i3 = i2 + iHashLong;
                    break;
                case 50:
                    i2 = i3 * 53;
                    iHashLong = UnsafeUtil.getObject(t2, jOffset).hashCode();
                    i3 = i2 + iHashLong;
                    break;
                case ONEOF_TYPE_OFFSET /* 51 */:
                    if (isOneofPresent(t2, iNumberAt, i4)) {
                        i2 = i3 * 53;
                        iHashLong = Internal.hashLong(Double.doubleToLongBits(oneofDoubleAt(t2, jOffset)));
                        i3 = i2 + iHashLong;
                    }
                    break;
                case 52:
                    if (isOneofPresent(t2, iNumberAt, i4)) {
                        i2 = i3 * 53;
                        iHashLong = Float.floatToIntBits(oneofFloatAt(t2, jOffset));
                        i3 = i2 + iHashLong;
                    }
                    break;
                case 53:
                    if (isOneofPresent(t2, iNumberAt, i4)) {
                        i2 = i3 * 53;
                        iHashLong = Internal.hashLong(oneofLongAt(t2, jOffset));
                        i3 = i2 + iHashLong;
                    }
                    break;
                case 54:
                    if (isOneofPresent(t2, iNumberAt, i4)) {
                        i2 = i3 * 53;
                        iHashLong = Internal.hashLong(oneofLongAt(t2, jOffset));
                        i3 = i2 + iHashLong;
                    }
                    break;
                case 55:
                    if (isOneofPresent(t2, iNumberAt, i4)) {
                        i2 = i3 * 53;
                        iHashLong = oneofIntAt(t2, jOffset);
                        i3 = i2 + iHashLong;
                    }
                    break;
                case 56:
                    if (isOneofPresent(t2, iNumberAt, i4)) {
                        i2 = i3 * 53;
                        iHashLong = Internal.hashLong(oneofLongAt(t2, jOffset));
                        i3 = i2 + iHashLong;
                    }
                    break;
                case 57:
                    if (isOneofPresent(t2, iNumberAt, i4)) {
                        i2 = i3 * 53;
                        iHashLong = oneofIntAt(t2, jOffset);
                        i3 = i2 + iHashLong;
                    }
                    break;
                case 58:
                    if (isOneofPresent(t2, iNumberAt, i4)) {
                        i2 = i3 * 53;
                        iHashLong = Internal.hashBoolean(oneofBooleanAt(t2, jOffset));
                        i3 = i2 + iHashLong;
                    }
                    break;
                case 59:
                    if (isOneofPresent(t2, iNumberAt, i4)) {
                        i2 = i3 * 53;
                        iHashLong = ((String) UnsafeUtil.getObject(t2, jOffset)).hashCode();
                        i3 = i2 + iHashLong;
                    }
                    break;
                case 60:
                    if (isOneofPresent(t2, iNumberAt, i4)) {
                        i2 = i3 * 53;
                        iHashLong = UnsafeUtil.getObject(t2, jOffset).hashCode();
                        i3 = i2 + iHashLong;
                    }
                    break;
                case 61:
                    if (isOneofPresent(t2, iNumberAt, i4)) {
                        i2 = i3 * 53;
                        iHashLong = UnsafeUtil.getObject(t2, jOffset).hashCode();
                        i3 = i2 + iHashLong;
                    }
                    break;
                case 62:
                    if (isOneofPresent(t2, iNumberAt, i4)) {
                        i2 = i3 * 53;
                        iHashLong = oneofIntAt(t2, jOffset);
                        i3 = i2 + iHashLong;
                    }
                    break;
                case 63:
                    if (isOneofPresent(t2, iNumberAt, i4)) {
                        i2 = i3 * 53;
                        iHashLong = oneofIntAt(t2, jOffset);
                        i3 = i2 + iHashLong;
                    }
                    break;
                case 64:
                    if (isOneofPresent(t2, iNumberAt, i4)) {
                        i2 = i3 * 53;
                        iHashLong = oneofIntAt(t2, jOffset);
                        i3 = i2 + iHashLong;
                    }
                    break;
                case 65:
                    if (isOneofPresent(t2, iNumberAt, i4)) {
                        i2 = i3 * 53;
                        iHashLong = Internal.hashLong(oneofLongAt(t2, jOffset));
                        i3 = i2 + iHashLong;
                    }
                    break;
                case 66:
                    if (isOneofPresent(t2, iNumberAt, i4)) {
                        i2 = i3 * 53;
                        iHashLong = oneofIntAt(t2, jOffset);
                        i3 = i2 + iHashLong;
                    }
                    break;
                case 67:
                    if (isOneofPresent(t2, iNumberAt, i4)) {
                        i2 = i3 * 53;
                        iHashLong = Internal.hashLong(oneofLongAt(t2, jOffset));
                        i3 = i2 + iHashLong;
                    }
                    break;
                case 68:
                    if (isOneofPresent(t2, iNumberAt, i4)) {
                        i2 = i3 * 53;
                        iHashLong = UnsafeUtil.getObject(t2, jOffset).hashCode();
                        i3 = i2 + iHashLong;
                    }
                    break;
            }
        }
        int iHashCode2 = (i3 * 53) + this.unknownFieldSchema.getFromMessage(t2).hashCode();
        return this.hasExtensions ? (iHashCode2 * 53) + this.extensionSchema.getExtensions(t2).hashCode() : iHashCode2;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0078  */
    /* JADX WARN: Code duplicated, block: B:58:0x007e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0090 A[SYNTHETIC] */
    @Override // com.google.protobuf.Schema
    public final boolean isInitialized(T t2) {
        int i2;
        int i3 = -1;
        int i4 = 0;
        for (int i5 = 0; i5 < this.checkInitializedCount; i5++) {
            int i6 = this.intArray[i5];
            int iNumberAt = numberAt(i6);
            int iTypeAndOffsetAt = typeAndOffsetAt(i6);
            if (this.proto3) {
                i2 = 0;
            } else {
                int i7 = this.buffer[i6 + 2];
                int i8 = OFFSET_MASK & i7;
                i2 = 1 << (i7 >>> 20);
                if (i8 != i3) {
                    i4 = UNSAFE.getInt(t2, i8);
                    i3 = i8;
                }
            }
            if (isRequired(iTypeAndOffsetAt) && !isFieldPresent(t2, i6, i4, i2)) {
                return false;
            }
            int iType = type(iTypeAndOffsetAt);
            if (iType == 9 || iType == 17) {
                if (isFieldPresent(t2, i6, i4, i2) && !isInitialized(t2, iTypeAndOffsetAt, getMessageFieldSchema(i6))) {
                    return false;
                }
            } else if (iType == 27) {
                if (!isListInitialized(t2, iTypeAndOffsetAt, i6)) {
                    return false;
                }
            } else if (iType == 60 || iType == 68) {
                if (isOneofPresent(t2, iNumberAt, i6) && !isInitialized(t2, iTypeAndOffsetAt, getMessageFieldSchema(i6))) {
                    return false;
                }
            } else if (iType != 49) {
                if (iType == 50 && !isMapInitialized(t2, iTypeAndOffsetAt, i6)) {
                    return false;
                }
            } else if (!isListInitialized(t2, iTypeAndOffsetAt, i6)) {
                return false;
            }
        }
        return !this.hasExtensions || this.extensionSchema.getExtensions(t2).isInitialized();
    }

    @Override // com.google.protobuf.Schema
    public void makeImmutable(T t2) {
        int i2;
        int i3 = this.checkInitializedCount;
        while (true) {
            i2 = this.repeatedFieldOffsetStart;
            if (i3 >= i2) {
                break;
            }
            long jOffset = offset(typeAndOffsetAt(this.intArray[i3]));
            Object object = UnsafeUtil.getObject(t2, jOffset);
            if (object != null) {
                UnsafeUtil.putObject(t2, jOffset, this.mapFieldSchema.toImmutable(object));
            }
            i3++;
        }
        int length = this.intArray.length;
        while (i2 < length) {
            this.listFieldSchema.makeImmutableListAt(t2, this.intArray[i2]);
            i2++;
        }
        this.unknownFieldSchema.makeImmutable(t2);
        if (this.hasExtensions) {
            this.extensionSchema.makeImmutable(t2);
        }
    }

    @Override // com.google.protobuf.Schema
    public void mergeFrom(T t2, T t3) {
        t3.getClass();
        for (int i2 = 0; i2 < this.buffer.length; i2 += 3) {
            mergeSingleField(t2, t3, i2);
        }
        if (this.proto3) {
            return;
        }
        SchemaUtil.mergeUnknownFields(this.unknownFieldSchema, t2, t3);
        if (this.hasExtensions) {
            SchemaUtil.mergeExtensions(this.extensionSchema, t2, t3);
        }
    }

    @Override // com.google.protobuf.Schema
    public T newInstance() {
        return (T) this.newInstanceSchema.newInstance(this.defaultInstance);
    }

    /* JADX WARN: Code duplicated, block: B:120:0x035b A[PHI: r0 r18 r19 r28
  0x035b: PHI (r0v27 int) = (r0v21 int), (r0v24 int), (r0v29 int) binds: [B:131:0x03c5, B:127:0x03a2, B:119:0x0359] A[DONT_GENERATE, DONT_INLINE]
  0x035b: PHI (r18v5 int) = (r18v3 int), (r18v3 int), (r18v6 int) binds: [B:131:0x03c5, B:127:0x03a2, B:119:0x0359] A[DONT_GENERATE, DONT_INLINE]
  0x035b: PHI (r19v6 int) = (r19v4 int), (r19v4 int), (r19v7 int) binds: [B:131:0x03c5, B:127:0x03a2, B:119:0x0359] A[DONT_GENERATE, DONT_INLINE]
  0x035b: PHI (r28v7 sun.misc.Unsafe) = (r28v5 sun.misc.Unsafe), (r28v5 sun.misc.Unsafe), (r28v8 sun.misc.Unsafe) binds: [B:131:0x03c5, B:127:0x03a2, B:119:0x0359] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:133:0x03c8 A[PHI: r0 r18 r19 r28
  0x03c8: PHI (r0v25 int) = (r0v21 int), (r0v24 int), (r0v29 int) binds: [B:131:0x03c5, B:127:0x03a2, B:119:0x0359] A[DONT_GENERATE, DONT_INLINE]
  0x03c8: PHI (r18v4 int) = (r18v3 int), (r18v3 int), (r18v6 int) binds: [B:131:0x03c5, B:127:0x03a2, B:119:0x0359] A[DONT_GENERATE, DONT_INLINE]
  0x03c8: PHI (r19v5 int) = (r19v4 int), (r19v4 int), (r19v7 int) binds: [B:131:0x03c5, B:127:0x03a2, B:119:0x0359] A[DONT_GENERATE, DONT_INLINE]
  0x03c8: PHI (r28v6 sun.misc.Unsafe) = (r28v5 sun.misc.Unsafe), (r28v5 sun.misc.Unsafe), (r28v8 sun.misc.Unsafe) binds: [B:131:0x03c5, B:127:0x03a2, B:119:0x0359] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Failed to find 'out' block for switch in B:25:0x008b. Please report as an issue. */
    int parseProto2Message(T t2, byte[] bArr, int i2, int i3, int i4, ArrayDecoders.Registers registers) {
        Unsafe unsafe;
        int i5;
        MessageSchema<T> messageSchema;
        T t3;
        int i6;
        int iDecodeVarint32;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        byte b2;
        int i16;
        int i17;
        int i18;
        int iDecodeVarint64;
        int i19;
        MessageSchema<T> messageSchema2 = this;
        t2 = t2;
        bArr = bArr;
        i3 = i3;
        i4 = i4;
        ArrayDecoders.Registers registers2 = registers;
        Unsafe unsafe2 = UNSAFE;
        int iDecodeUnknownField = i2;
        int i20 = 0;
        int i21 = 0;
        int i22 = 0;
        int i23 = -1;
        int i24 = -1;
        while (true) {
            if (iDecodeUnknownField < i3) {
                int i25 = iDecodeUnknownField + 1;
                byte b3 = bArr[iDecodeUnknownField];
                if (b3 < 0) {
                    iDecodeVarint32 = ArrayDecoders.decodeVarint32(b3, bArr, i25, registers2);
                    i6 = registers2.int1;
                } else {
                    i6 = b3;
                    iDecodeVarint32 = i25;
                }
                int i26 = i6 >>> 3;
                int i27 = i6 & 7;
                int iPositionForFieldNumber = i26 > i23 ? messageSchema2.positionForFieldNumber(i26, i20 / 3) : messageSchema2.positionForFieldNumber(i26);
                if (iPositionForFieldNumber == -1) {
                    i7 = i26;
                    i8 = iDecodeVarint32;
                    i9 = i6;
                    i10 = i22;
                    i11 = i24;
                    unsafe = unsafe2;
                    i12 = i4;
                    i13 = 0;
                } else {
                    int i28 = messageSchema2.buffer[iPositionForFieldNumber + 1];
                    int iType = type(i28);
                    long jOffset = offset(i28);
                    int i29 = i6;
                    if (iType <= 17) {
                        int i30 = messageSchema2.buffer[iPositionForFieldNumber + 2];
                        int i31 = 1 << (i30 >>> 20);
                        int i32 = i30 & OFFSET_MASK;
                        if (i32 != i24) {
                            b2 = -1;
                            if (i24 != -1) {
                                unsafe2.putInt(t2, i24, i22);
                            }
                            i22 = unsafe2.getInt(t2, i32);
                            i24 = i32;
                        } else {
                            b2 = -1;
                        }
                        switch (iType) {
                            case 0:
                                i16 = iPositionForFieldNumber;
                                i7 = i26;
                                bArr = bArr;
                                i17 = iDecodeVarint32;
                                i18 = i29;
                                if (i27 == 1) {
                                    UnsafeUtil.putDouble(t2, jOffset, ArrayDecoders.decodeDouble(bArr, i17));
                                    iDecodeUnknownField = i17 + 8;
                                    i22 |= i31;
                                    i20 = i16;
                                    i21 = i18;
                                    i23 = i7;
                                    i3 = i3;
                                } else {
                                    i12 = i4;
                                    i10 = i22;
                                    i11 = i24;
                                    i13 = i16;
                                    unsafe = unsafe2;
                                    i8 = i17;
                                    i9 = i18;
                                }
                                break;
                            case 1:
                                i16 = iPositionForFieldNumber;
                                i7 = i26;
                                bArr = bArr;
                                i17 = iDecodeVarint32;
                                i18 = i29;
                                if (i27 == 5) {
                                    UnsafeUtil.putFloat(t2, jOffset, ArrayDecoders.decodeFloat(bArr, i17));
                                    iDecodeUnknownField = i17 + 4;
                                    i22 |= i31;
                                    i20 = i16;
                                    i21 = i18;
                                    i23 = i7;
                                    i3 = i3;
                                } else {
                                    i12 = i4;
                                    i10 = i22;
                                    i11 = i24;
                                    i13 = i16;
                                    unsafe = unsafe2;
                                    i8 = i17;
                                    i9 = i18;
                                }
                                break;
                            case 2:
                            case 3:
                                i16 = iPositionForFieldNumber;
                                i7 = i26;
                                bArr = bArr;
                                i17 = iDecodeVarint32;
                                i18 = i29;
                                if (i27 == 0) {
                                    iDecodeVarint64 = ArrayDecoders.decodeVarint64(bArr, i17, registers2);
                                    unsafe2.putLong(t2, jOffset, registers2.long1);
                                    i22 |= i31;
                                    i20 = i16;
                                    iDecodeUnknownField = iDecodeVarint64;
                                    i21 = i18;
                                    i23 = i7;
                                    i3 = i3;
                                    i4 = i4;
                                } else {
                                    i12 = i4;
                                    i10 = i22;
                                    i11 = i24;
                                    i13 = i16;
                                    unsafe = unsafe2;
                                    i8 = i17;
                                    i9 = i18;
                                }
                                break;
                            case 4:
                            case 11:
                                i16 = iPositionForFieldNumber;
                                i7 = i26;
                                bArr = bArr;
                                i17 = iDecodeVarint32;
                                i18 = i29;
                                if (i27 == 0) {
                                    iDecodeUnknownField = ArrayDecoders.decodeVarint32(bArr, i17, registers2);
                                    unsafe2.putInt(t2, jOffset, registers2.int1);
                                    i22 |= i31;
                                    i20 = i16;
                                    i21 = i18;
                                    i23 = i7;
                                    i3 = i3;
                                } else {
                                    i12 = i4;
                                    i10 = i22;
                                    i11 = i24;
                                    i13 = i16;
                                    unsafe = unsafe2;
                                    i8 = i17;
                                    i9 = i18;
                                }
                                break;
                            case 5:
                            case 14:
                                i16 = iPositionForFieldNumber;
                                i7 = i26;
                                bArr = bArr;
                                i18 = i29;
                                if (i27 == 1) {
                                    i17 = iDecodeVarint32;
                                    unsafe2.putLong(t2, jOffset, ArrayDecoders.decodeFixed64(bArr, iDecodeVarint32));
                                    iDecodeUnknownField = i17 + 8;
                                    i22 |= i31;
                                    i20 = i16;
                                    i21 = i18;
                                    i23 = i7;
                                    i3 = i3;
                                } else {
                                    i17 = iDecodeVarint32;
                                    i12 = i4;
                                    i10 = i22;
                                    i11 = i24;
                                    i13 = i16;
                                    unsafe = unsafe2;
                                    i8 = i17;
                                    i9 = i18;
                                }
                                break;
                            case 6:
                            case 13:
                                i16 = iPositionForFieldNumber;
                                i7 = i26;
                                bArr = bArr;
                                i19 = i3;
                                i18 = i29;
                                if (i27 == 5) {
                                    unsafe2.putInt(t2, jOffset, ArrayDecoders.decodeFixed32(bArr, iDecodeVarint32));
                                    iDecodeUnknownField = iDecodeVarint32 + 4;
                                    i22 |= i31;
                                    i20 = i16;
                                    i21 = i18;
                                    i23 = i7;
                                    i3 = i19;
                                    i4 = i4;
                                } else {
                                    i17 = iDecodeVarint32;
                                    i12 = i4;
                                    i10 = i22;
                                    i11 = i24;
                                    i13 = i16;
                                    unsafe = unsafe2;
                                    i8 = i17;
                                    i9 = i18;
                                }
                                break;
                            case 7:
                                i16 = iPositionForFieldNumber;
                                i7 = i26;
                                bArr = bArr;
                                i19 = i3;
                                i18 = i29;
                                if (i27 == 0) {
                                    iDecodeUnknownField = ArrayDecoders.decodeVarint64(bArr, iDecodeVarint32, registers2);
                                    UnsafeUtil.putBoolean(t2, jOffset, registers2.long1 != 0);
                                    i22 |= i31;
                                    i20 = i16;
                                    i21 = i18;
                                    i23 = i7;
                                    i3 = i19;
                                    i4 = i4;
                                } else {
                                    i17 = iDecodeVarint32;
                                    i12 = i4;
                                    i10 = i22;
                                    i11 = i24;
                                    i13 = i16;
                                    unsafe = unsafe2;
                                    i8 = i17;
                                    i9 = i18;
                                }
                                break;
                            case 8:
                                i16 = iPositionForFieldNumber;
                                i7 = i26;
                                bArr = bArr;
                                i19 = i3;
                                i18 = i29;
                                if (i27 == 2) {
                                    iDecodeUnknownField = (i28 & ENFORCE_UTF8_MASK) == 0 ? ArrayDecoders.decodeString(bArr, iDecodeVarint32, registers2) : ArrayDecoders.decodeStringRequireUtf8(bArr, iDecodeVarint32, registers2);
                                    unsafe2.putObject(t2, jOffset, registers2.object1);
                                    i22 |= i31;
                                    i20 = i16;
                                    i21 = i18;
                                    i23 = i7;
                                    i3 = i19;
                                    i4 = i4;
                                } else {
                                    i17 = iDecodeVarint32;
                                    i12 = i4;
                                    i10 = i22;
                                    i11 = i24;
                                    i13 = i16;
                                    unsafe = unsafe2;
                                    i8 = i17;
                                    i9 = i18;
                                }
                                break;
                            case 9:
                                i16 = iPositionForFieldNumber;
                                i18 = i29;
                                i7 = i26;
                                bArr = bArr;
                                if (i27 == 2) {
                                    i19 = i3;
                                    iDecodeUnknownField = ArrayDecoders.decodeMessageField(messageSchema2.getMessageFieldSchema(i16), bArr, iDecodeVarint32, i19, registers2);
                                    if ((i22 & i31) == 0) {
                                        unsafe2.putObject(t2, jOffset, registers2.object1);
                                    } else {
                                        unsafe2.putObject(t2, jOffset, Internal.mergeMessage(unsafe2.getObject(t2, jOffset), registers2.object1));
                                    }
                                    i22 |= i31;
                                    i20 = i16;
                                    i21 = i18;
                                    i23 = i7;
                                    i3 = i19;
                                    i4 = i4;
                                } else {
                                    i17 = iDecodeVarint32;
                                    i12 = i4;
                                    i10 = i22;
                                    i11 = i24;
                                    i13 = i16;
                                    unsafe = unsafe2;
                                    i8 = i17;
                                    i9 = i18;
                                }
                                break;
                            case 10:
                                i16 = iPositionForFieldNumber;
                                i18 = i29;
                                i7 = i26;
                                bArr = bArr;
                                if (i27 == 2) {
                                    iDecodeUnknownField = ArrayDecoders.decodeBytes(bArr, iDecodeVarint32, registers2);
                                    unsafe2.putObject(t2, jOffset, registers2.object1);
                                    i22 |= i31;
                                    i20 = i16;
                                    i21 = i18;
                                    i23 = i7;
                                    i3 = i3;
                                } else {
                                    i17 = iDecodeVarint32;
                                    i12 = i4;
                                    i10 = i22;
                                    i11 = i24;
                                    i13 = i16;
                                    unsafe = unsafe2;
                                    i8 = i17;
                                    i9 = i18;
                                }
                                break;
                            case 12:
                                i16 = iPositionForFieldNumber;
                                i18 = i29;
                                i7 = i26;
                                bArr = bArr;
                                if (i27 == 0) {
                                    iDecodeUnknownField = ArrayDecoders.decodeVarint32(bArr, iDecodeVarint32, registers2);
                                    int i33 = registers2.int1;
                                    Internal.EnumVerifier enumFieldVerifier = messageSchema2.getEnumFieldVerifier(i16);
                                    if (enumFieldVerifier == null || enumFieldVerifier.isInRange(i33)) {
                                        unsafe2.putInt(t2, jOffset, i33);
                                        i22 |= i31;
                                    } else {
                                        getMutableUnknownFields(t2).storeField(i18, Long.valueOf(i33));
                                    }
                                    i20 = i16;
                                    i21 = i18;
                                    i23 = i7;
                                    i3 = i3;
                                } else {
                                    i17 = iDecodeVarint32;
                                    i12 = i4;
                                    i10 = i22;
                                    i11 = i24;
                                    i13 = i16;
                                    unsafe = unsafe2;
                                    i8 = i17;
                                    i9 = i18;
                                }
                                break;
                            case 15:
                                i16 = iPositionForFieldNumber;
                                i18 = i29;
                                i7 = i26;
                                bArr = bArr;
                                if (i27 == 0) {
                                    iDecodeUnknownField = ArrayDecoders.decodeVarint32(bArr, iDecodeVarint32, registers2);
                                    unsafe2.putInt(t2, jOffset, CodedInputStream.decodeZigZag32(registers2.int1));
                                    i22 |= i31;
                                    i20 = i16;
                                    i21 = i18;
                                    i23 = i7;
                                    i3 = i3;
                                } else {
                                    i17 = iDecodeVarint32;
                                    i12 = i4;
                                    i10 = i22;
                                    i11 = i24;
                                    i13 = i16;
                                    unsafe = unsafe2;
                                    i8 = i17;
                                    i9 = i18;
                                }
                                break;
                            case 16:
                                i16 = iPositionForFieldNumber;
                                i18 = i29;
                                i7 = i26;
                                if (i27 == 0) {
                                    bArr = bArr;
                                    iDecodeVarint64 = ArrayDecoders.decodeVarint64(bArr, iDecodeVarint32, registers2);
                                    unsafe2.putLong(t2, jOffset, CodedInputStream.decodeZigZag64(registers2.long1));
                                    i22 |= i31;
                                    i20 = i16;
                                    iDecodeUnknownField = iDecodeVarint64;
                                    i21 = i18;
                                    i23 = i7;
                                    i3 = i3;
                                    i4 = i4;
                                } else {
                                    i17 = iDecodeVarint32;
                                    i12 = i4;
                                    i10 = i22;
                                    i11 = i24;
                                    i13 = i16;
                                    unsafe = unsafe2;
                                    i8 = i17;
                                    i9 = i18;
                                }
                                break;
                            case 17:
                                if (i27 == 3) {
                                    i16 = iPositionForFieldNumber;
                                    i7 = i26;
                                    i18 = i29;
                                    iDecodeUnknownField = ArrayDecoders.decodeGroupField(messageSchema2.getMessageFieldSchema(iPositionForFieldNumber), bArr, iDecodeVarint32, i3, (i26 << 3) | 4, registers);
                                    if ((i22 & i31) == 0) {
                                        unsafe2.putObject(t2, jOffset, registers2.object1);
                                    } else {
                                        unsafe2.putObject(t2, jOffset, Internal.mergeMessage(unsafe2.getObject(t2, jOffset), registers2.object1));
                                    }
                                    i22 |= i31;
                                    bArr = bArr;
                                    i20 = i16;
                                    i21 = i18;
                                    i23 = i7;
                                    i3 = i3;
                                } else {
                                    i16 = iPositionForFieldNumber;
                                    i18 = i29;
                                    i7 = i26;
                                    i17 = iDecodeVarint32;
                                    i12 = i4;
                                    i10 = i22;
                                    i11 = i24;
                                    i13 = i16;
                                    unsafe = unsafe2;
                                    i8 = i17;
                                    i9 = i18;
                                }
                                break;
                            default:
                                i17 = iDecodeVarint32;
                                i16 = iPositionForFieldNumber;
                                i7 = i26;
                                i18 = i29;
                                i12 = i4;
                                i10 = i22;
                                i11 = i24;
                                i13 = i16;
                                unsafe = unsafe2;
                                i8 = i17;
                                i9 = i18;
                                break;
                        }
                    } else {
                        i7 = i26;
                        bArr = bArr;
                        int i34 = iDecodeVarint32;
                        if (iType != 27) {
                            i13 = iPositionForFieldNumber;
                            i10 = i22;
                            if (iType <= 49) {
                                i11 = i24;
                                unsafe = unsafe2;
                                iDecodeUnknownField = parseRepeatedField(t2, bArr, i34, i3, i29, i7, i27, i13, i28, iType, jOffset, registers);
                                if (iDecodeUnknownField != i34) {
                                    i15 = i29;
                                    i15 = i29;
                                    i15 = i29;
                                    messageSchema2 = this;
                                    i4 = i4;
                                    registers2 = registers;
                                    i23 = i7;
                                    i21 = i15;
                                    i24 = i11;
                                    i20 = i13;
                                    i22 = i10;
                                } else {
                                    i15 = i29;
                                    i15 = i29;
                                    i15 = i29;
                                    i8 = iDecodeUnknownField;
                                    i9 = i15;
                                    i12 = i4;
                                }
                                unsafe2 = unsafe;
                            } else {
                                unsafe = unsafe2;
                                i14 = i34;
                                i11 = i24;
                                if (iType != 50) {
                                    iDecodeUnknownField = parseOneofField(t2, bArr, i14, i3, i15, i7, i27, i28, iType, jOffset, i13, registers);
                                    if (iDecodeUnknownField != i14) {
                                        i15 = i29;
                                        i15 = i29;
                                        i15 = i29;
                                        messageSchema2 = this;
                                        i4 = i4;
                                        registers2 = registers;
                                        i23 = i7;
                                        i21 = i15;
                                        i24 = i11;
                                        i20 = i13;
                                        i22 = i10;
                                    } else {
                                        i15 = i29;
                                        i15 = i29;
                                        i15 = i29;
                                        i8 = iDecodeUnknownField;
                                        i9 = i15;
                                        i12 = i4;
                                    }
                                    unsafe2 = unsafe;
                                } else if (i27 == 2) {
                                    iDecodeUnknownField = parseMapField(t2, bArr, i14, i3, i13, jOffset, registers);
                                    if (iDecodeUnknownField != i14) {
                                        i15 = i29;
                                        i15 = i29;
                                        i15 = i29;
                                        messageSchema2 = this;
                                        i4 = i4;
                                        registers2 = registers;
                                        i23 = i7;
                                        i21 = i15;
                                        i24 = i11;
                                        i20 = i13;
                                        i22 = i10;
                                    } else {
                                        i15 = i29;
                                        i15 = i29;
                                        i15 = i29;
                                        i8 = iDecodeUnknownField;
                                        i9 = i15;
                                        i12 = i4;
                                    }
                                    unsafe2 = unsafe;
                                }
                            }
                        } else if (i27 == 2) {
                            Internal.ProtobufList protobufListMutableCopyWithCapacity2 = (Internal.ProtobufList) unsafe2.getObject(t2, jOffset);
                            if (!protobufListMutableCopyWithCapacity2.isModifiable()) {
                                int size = protobufListMutableCopyWithCapacity2.size();
                                protobufListMutableCopyWithCapacity2 = protobufListMutableCopyWithCapacity2.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
                                unsafe2.putObject(t2, jOffset, protobufListMutableCopyWithCapacity2);
                            }
                            iDecodeUnknownField = ArrayDecoders.decodeMessageList(messageSchema2.getMessageFieldSchema(iPositionForFieldNumber), i29, bArr, i34, i3, protobufListMutableCopyWithCapacity2, registers);
                            i21 = i29;
                            i23 = i7;
                            i20 = iPositionForFieldNumber;
                            i22 = i22;
                            i3 = i3;
                        } else {
                            i13 = iPositionForFieldNumber;
                            i10 = i22;
                            i11 = i24;
                            unsafe = unsafe2;
                            i14 = i34;
                            i15 = i29;
                        }
                        i15 = i29;
                        i12 = i4;
                        i8 = i14;
                        i9 = i15;
                    }
                }
                if (i9 != i12 || i12 == 0) {
                    int i35 = i12;
                    iDecodeUnknownField = (!this.hasExtensions || registers.extensionRegistry == ExtensionRegistryLite.getEmptyRegistry()) ? ArrayDecoders.decodeUnknownField(i9, bArr, i8, i3, getMutableUnknownFields(t2), registers) : ArrayDecoders.decodeExtensionOrUnknownField(i9, bArr, i8, i3, t2, this.defaultInstance, this.unknownFieldSchema, registers);
                    i21 = i9;
                    messageSchema2 = this;
                    registers2 = registers;
                    i23 = i7;
                    i24 = i11;
                    i20 = i13;
                    i22 = i10;
                    i4 = i35;
                    unsafe2 = unsafe;
                } else {
                    messageSchema = this;
                    i5 = i12;
                    iDecodeUnknownField = i8;
                    i21 = i9;
                    i24 = i11;
                    i22 = i10;
                }
            } else {
                unsafe = unsafe2;
                i5 = i4;
                messageSchema = messageSchema2;
            }
        }
        if (i24 != -1) {
            t3 = t2;
            unsafe.putInt(t3, i24, i22);
        } else {
            t3 = t2;
        }
        UnknownFieldSetLite unknownFieldSetLite = null;
        for (int i36 = messageSchema.checkInitializedCount; i36 < messageSchema.repeatedFieldOffsetStart; i36++) {
            unknownFieldSetLite = (UnknownFieldSetLite) messageSchema.filterMapUnknownEnumValues(t3, messageSchema.intArray[i36], unknownFieldSetLite, messageSchema.unknownFieldSchema);
        }
        if (unknownFieldSetLite != null) {
            messageSchema.unknownFieldSchema.setBuilderToMessage(t3, unknownFieldSetLite);
        }
        if (i5 == 0) {
            if (iDecodeUnknownField != i3) {
                throw InvalidProtocolBufferException.parseFailure();
            }
        } else if (iDecodeUnknownField > i3 || i21 != i5) {
            throw InvalidProtocolBufferException.parseFailure();
        }
        return iDecodeUnknownField;
    }

    @Override // com.google.protobuf.Schema
    public void writeTo(T t2, Writer writer) {
        if (writer.fieldOrder() == Writer.FieldOrder.DESCENDING) {
            writeFieldsInDescendingOrder(t2, writer);
        } else if (this.proto3) {
            writeFieldsInAscendingOrderProto3(t2, writer);
        } else {
            writeFieldsInAscendingOrderProto2(t2, writer);
        }
    }

    private boolean isFieldPresent(T t2, int i2) {
        if (this.proto3) {
            int iTypeAndOffsetAt = typeAndOffsetAt(i2);
            long jOffset = offset(iTypeAndOffsetAt);
            switch (type(iTypeAndOffsetAt)) {
                case 0:
                    return UnsafeUtil.getDouble(t2, jOffset) != 0.0d;
                case 1:
                    return UnsafeUtil.getFloat(t2, jOffset) != 0.0f;
                case 2:
                    return UnsafeUtil.getLong(t2, jOffset) != 0;
                case 3:
                    return UnsafeUtil.getLong(t2, jOffset) != 0;
                case 4:
                    return UnsafeUtil.getInt(t2, jOffset) != 0;
                case 5:
                    return UnsafeUtil.getLong(t2, jOffset) != 0;
                case 6:
                    return UnsafeUtil.getInt(t2, jOffset) != 0;
                case 7:
                    return UnsafeUtil.getBoolean(t2, jOffset);
                case 8:
                    Object object = UnsafeUtil.getObject(t2, jOffset);
                    if (object instanceof String) {
                        return !((String) object).isEmpty();
                    }
                    if (object instanceof ByteString) {
                        return !ByteString.EMPTY.equals(object);
                    }
                    throw new IllegalArgumentException();
                case 9:
                    return UnsafeUtil.getObject(t2, jOffset) != null;
                case 10:
                    return !ByteString.EMPTY.equals(UnsafeUtil.getObject(t2, jOffset));
                case 11:
                    return UnsafeUtil.getInt(t2, jOffset) != 0;
                case 12:
                    return UnsafeUtil.getInt(t2, jOffset) != 0;
                case 13:
                    return UnsafeUtil.getInt(t2, jOffset) != 0;
                case 14:
                    return UnsafeUtil.getLong(t2, jOffset) != 0;
                case 15:
                    return UnsafeUtil.getInt(t2, jOffset) != 0;
                case 16:
                    return UnsafeUtil.getLong(t2, jOffset) != 0;
                case 17:
                    return UnsafeUtil.getObject(t2, jOffset) != null;
                default:
                    throw new IllegalArgumentException();
            }
        }
        int iPresenceMaskAndOffsetAt = presenceMaskAndOffsetAt(i2);
        return (UnsafeUtil.getInt(t2, (long) (iPresenceMaskAndOffsetAt & OFFSET_MASK)) & (1 << (iPresenceMaskAndOffsetAt >>> 20))) != 0;
    }

    private int positionForFieldNumber(int i2, int i3) {
        if (i2 < this.minFieldNumber || i2 > this.maxFieldNumber) {
            return -1;
        }
        return slowPositionForFieldNumber(i2, i3);
    }

    @Override // com.google.protobuf.Schema
    public void mergeFrom(T t2, Reader reader, ExtensionRegistryLite extensionRegistryLite) {
        extensionRegistryLite.getClass();
        mergeFromHelper(this.unknownFieldSchema, this.extensionSchema, t2, reader, extensionRegistryLite);
    }

    private boolean equals(T t2, T t3, int i2) {
        int iTypeAndOffsetAt = typeAndOffsetAt(i2);
        long jOffset = offset(iTypeAndOffsetAt);
        switch (type(iTypeAndOffsetAt)) {
            case 0:
                return arePresentForEquals(t2, t3, i2) && Double.doubleToLongBits(UnsafeUtil.getDouble(t2, jOffset)) == Double.doubleToLongBits(UnsafeUtil.getDouble(t3, jOffset));
            case 1:
                return arePresentForEquals(t2, t3, i2) && Float.floatToIntBits(UnsafeUtil.getFloat(t2, jOffset)) == Float.floatToIntBits(UnsafeUtil.getFloat(t3, jOffset));
            case 2:
                return arePresentForEquals(t2, t3, i2) && UnsafeUtil.getLong(t2, jOffset) == UnsafeUtil.getLong(t3, jOffset);
            case 3:
                return arePresentForEquals(t2, t3, i2) && UnsafeUtil.getLong(t2, jOffset) == UnsafeUtil.getLong(t3, jOffset);
            case 4:
                return arePresentForEquals(t2, t3, i2) && UnsafeUtil.getInt(t2, jOffset) == UnsafeUtil.getInt(t3, jOffset);
            case 5:
                return arePresentForEquals(t2, t3, i2) && UnsafeUtil.getLong(t2, jOffset) == UnsafeUtil.getLong(t3, jOffset);
            case 6:
                return arePresentForEquals(t2, t3, i2) && UnsafeUtil.getInt(t2, jOffset) == UnsafeUtil.getInt(t3, jOffset);
            case 7:
                return arePresentForEquals(t2, t3, i2) && UnsafeUtil.getBoolean(t2, jOffset) == UnsafeUtil.getBoolean(t3, jOffset);
            case 8:
                return arePresentForEquals(t2, t3, i2) && SchemaUtil.safeEquals(UnsafeUtil.getObject(t2, jOffset), UnsafeUtil.getObject(t3, jOffset));
            case 9:
                return arePresentForEquals(t2, t3, i2) && SchemaUtil.safeEquals(UnsafeUtil.getObject(t2, jOffset), UnsafeUtil.getObject(t3, jOffset));
            case 10:
                return arePresentForEquals(t2, t3, i2) && SchemaUtil.safeEquals(UnsafeUtil.getObject(t2, jOffset), UnsafeUtil.getObject(t3, jOffset));
            case 11:
                return arePresentForEquals(t2, t3, i2) && UnsafeUtil.getInt(t2, jOffset) == UnsafeUtil.getInt(t3, jOffset);
            case 12:
                return arePresentForEquals(t2, t3, i2) && UnsafeUtil.getInt(t2, jOffset) == UnsafeUtil.getInt(t3, jOffset);
            case 13:
                return arePresentForEquals(t2, t3, i2) && UnsafeUtil.getInt(t2, jOffset) == UnsafeUtil.getInt(t3, jOffset);
            case 14:
                return arePresentForEquals(t2, t3, i2) && UnsafeUtil.getLong(t2, jOffset) == UnsafeUtil.getLong(t3, jOffset);
            case 15:
                return arePresentForEquals(t2, t3, i2) && UnsafeUtil.getInt(t2, jOffset) == UnsafeUtil.getInt(t3, jOffset);
            case 16:
                return arePresentForEquals(t2, t3, i2) && UnsafeUtil.getLong(t2, jOffset) == UnsafeUtil.getLong(t3, jOffset);
            case 17:
                return arePresentForEquals(t2, t3, i2) && SchemaUtil.safeEquals(UnsafeUtil.getObject(t2, jOffset), UnsafeUtil.getObject(t3, jOffset));
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case DescriptorProtos.FileOptions.JAVA_STRING_CHECK_UTF8_FIELD_NUMBER /* 27 */:
            case r.f2680j /* 28 */:
            case 29:
            case 30:
            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
            case 32:
            case 33:
            case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
            case 35:
            case DescriptorProtos.FileOptions.OBJC_CLASS_PREFIX_FIELD_NUMBER /* 36 */:
            case DescriptorProtos.FileOptions.CSHARP_NAMESPACE_FIELD_NUMBER /* 37 */:
            case 38:
            case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
            case DescriptorProtos.FileOptions.PHP_CLASS_PREFIX_FIELD_NUMBER /* 40 */:
            case DescriptorProtos.FileOptions.PHP_NAMESPACE_FIELD_NUMBER /* 41 */:
            case DescriptorProtos.FileOptions.PHP_GENERIC_SERVICES_FIELD_NUMBER /* 42 */:
            case 43:
            case DescriptorProtos.FileOptions.PHP_METADATA_NAMESPACE_FIELD_NUMBER /* 44 */:
            case DescriptorProtos.FileOptions.RUBY_PACKAGE_FIELD_NUMBER /* 45 */:
            case 46:
            case 47:
            case 48:
            case 49:
                return SchemaUtil.safeEquals(UnsafeUtil.getObject(t2, jOffset), UnsafeUtil.getObject(t3, jOffset));
            case 50:
                return SchemaUtil.safeEquals(UnsafeUtil.getObject(t2, jOffset), UnsafeUtil.getObject(t3, jOffset));
            case ONEOF_TYPE_OFFSET /* 51 */:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 68:
                return isOneofCaseEqual(t2, t3, i2) && SchemaUtil.safeEquals(UnsafeUtil.getObject(t2, jOffset), UnsafeUtil.getObject(t3, jOffset));
            default:
                return true;
        }
    }

    @Override // com.google.protobuf.Schema
    public void mergeFrom(T t2, byte[] bArr, int i2, int i3, ArrayDecoders.Registers registers) throws InvalidProtocolBufferException {
        if (this.proto3) {
            parseProto3Message(t2, bArr, i2, i3, registers);
        } else {
            parseProto2Message(t2, bArr, i2, i3, 0, registers);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean isInitialized(Object obj, int i2, Schema schema) {
        return schema.isInitialized(UnsafeUtil.getObject(obj, offset(i2)));
    }
}
