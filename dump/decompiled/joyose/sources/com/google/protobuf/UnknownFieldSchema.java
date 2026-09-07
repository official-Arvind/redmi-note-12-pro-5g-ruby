package com.google.protobuf;

/* JADX INFO: loaded from: classes.dex */
abstract class UnknownFieldSchema<T, B> {
    UnknownFieldSchema() {
    }

    abstract void addFixed32(B b2, int i2, int i3);

    abstract void addFixed64(B b2, int i2, long j2);

    abstract void addGroup(B b2, int i2, T t2);

    abstract void addLengthDelimited(B b2, int i2, ByteString byteString);

    abstract void addVarint(B b2, int i2, long j2);

    abstract B getBuilderFromMessage(Object obj);

    abstract T getFromMessage(Object obj);

    abstract int getSerializedSize(T t2);

    abstract int getSerializedSizeAsMessageSet(T t2);

    abstract void makeImmutable(Object obj);

    abstract T merge(T t2, T t3);

    final void mergeFrom(B b2, Reader reader) {
        while (reader.getFieldNumber() != Integer.MAX_VALUE && mergeOneFieldFrom(b2, reader)) {
        }
    }

    final boolean mergeOneFieldFrom(B b2, Reader reader) throws InvalidProtocolBufferException {
        int tag = reader.getTag();
        int tagFieldNumber = WireFormat.getTagFieldNumber(tag);
        int tagWireType = WireFormat.getTagWireType(tag);
        if (tagWireType == 0) {
            addVarint(b2, tagFieldNumber, reader.readInt64());
            return true;
        }
        if (tagWireType == 1) {
            addFixed64(b2, tagFieldNumber, reader.readFixed64());
            return true;
        }
        if (tagWireType == 2) {
            addLengthDelimited(b2, tagFieldNumber, reader.readBytes());
            return true;
        }
        if (tagWireType != 3) {
            if (tagWireType == 4) {
                return false;
            }
            if (tagWireType != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            addFixed32(b2, tagFieldNumber, reader.readFixed32());
            return true;
        }
        B bNewBuilder = newBuilder();
        int iMakeTag = WireFormat.makeTag(tagFieldNumber, 4);
        mergeFrom(bNewBuilder, reader);
        if (iMakeTag != reader.getTag()) {
            throw InvalidProtocolBufferException.invalidEndTag();
        }
        addGroup(b2, tagFieldNumber, toImmutable(bNewBuilder));
        return true;
    }

    abstract B newBuilder();

    abstract void setBuilderToMessage(Object obj, B b2);

    abstract void setToMessage(Object obj, T t2);

    abstract boolean shouldDiscardUnknownFields(Reader reader);

    abstract T toImmutable(B b2);

    abstract void writeAsMessageSetTo(T t2, Writer writer);

    abstract void writeTo(T t2, Writer writer);
}
