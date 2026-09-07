package com.xiaomi.gpuprofile.manager;

import com.google.protobuf.AbstractMessage;
import com.google.protobuf.AbstractParser;
import com.google.protobuf.Any;
import com.google.protobuf.AnyOrBuilder;
import com.google.protobuf.AnyProto;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Message;
import com.google.protobuf.MessageOrBuilder;
import com.google.protobuf.Parser;
import com.google.protobuf.ProtocolMessageEnum;
import com.google.protobuf.RepeatedFieldBuilderV3;
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.UnknownFieldSet;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Descriptors.Descriptor f929a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final GeneratedMessageV3.FieldAccessorTable f930b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Descriptors.Descriptor f931c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final GeneratedMessageV3.FieldAccessorTable f932d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Descriptors.Descriptor f933e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final GeneratedMessageV3.FieldAccessorTable f934f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Descriptors.Descriptor f935g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final GeneratedMessageV3.FieldAccessorTable f936h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Descriptors.Descriptor f937i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final GeneratedMessageV3.FieldAccessorTable f938j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static Descriptors.FileDescriptor f939k = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\u001bGraphicsProfilePublic.proto\u001a\u0019google/protobuf/any.proto\"\u009c\u0001\n\fVersionRange\u00120\n\bversions\u0018\u0001 \u0003(\u000b2\u001e.VersionRange.VersionCondition\u001aZ\n\u0010VersionCondition\u0012\u0013\n\u000bversionCode\u0018\u0001 \u0001(\r\u00121\n\u0013versionComparisonOp\u0018\u0002 \u0001(\u000e2\u0014.ComparisonOperation\"\u0083\u0001\n\u001aGraphicsProfileBaseMessage\u0012\u001c\n\u0014internalSsettingName\u0018\u0001 \u0001(\t\u0012\r\n\u0005value\u0018\u0002 \u0001(\t\u0012\r\n\u0005gpuId\u0018\u0003 \u0003(\r\u0012)\n\u0012validVersionRanges\u0018\u0004 \u0003(\u000b2\r.VersionRange\"\u0088\u0001\n\u000fGraphicsProfile\u0012)\n\u000bprivateData\u0018\u0001 \u0001(\u000b2\u0014.google.protobuf.Any\u00123\n\u000epublicSettings\u0018\u0002 \u0003(\u000b2\u001b.GraphicsProfileBaseMessage\u0012\u0015\n\u0003api\u0018\u0003 \u0001(\u000e2\b.ApiType\"6\n\u0010GraphicsProfiles\u0012\"\n\bprofiles\u0018\u0001 \u0003(\u000b2\u0010.GraphicsProfile*r\n\u0013ComparisonOperation\u0012\f\n\bLessThan\u0010\u0000\u0012\u0015\n\u0011LessThanOrEqualTo\u0010\u0001\u0012\u000b\n\u0007EqualTo\u0010\u0002\u0012\u0018\n\u0014GreaterThanOrEqualTo\u0010\u0003\u0012\u000f\n\u000bGreaterThan\u0010\u0004*\u001f\n\u0007ApiType\u0012\b\n\u0004GLES\u0010\u0000\u0012\n\n\u0006Vulkan\u0010\u0001b\u0006proto3"}, new Descriptors.FileDescriptor[]{AnyProto.getDescriptor()});

    /* JADX INFO: renamed from: com.xiaomi.gpuprofile.manager.a$a, reason: collision with other inner class name */
    public enum EnumC0002a implements ProtocolMessageEnum {
        GLES(0),
        Vulkan(1),
        UNRECOGNIZED(-1);


        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final Internal.EnumLiteMap<EnumC0002a> f943e = new C0003a();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final EnumC0002a[] f944f = values();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f946a;

        /* JADX INFO: renamed from: com.xiaomi.gpuprofile.manager.a$a$a, reason: collision with other inner class name */
        class C0003a implements Internal.EnumLiteMap<EnumC0002a> {
            C0003a() {
            }

            @Override // com.google.protobuf.Internal.EnumLiteMap
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public EnumC0002a findValueByNumber(int i2) {
                return EnumC0002a.a(i2);
            }
        }

        EnumC0002a(int i2) {
            this.f946a = i2;
        }

        public static EnumC0002a a(int i2) {
            if (i2 == 0) {
                return GLES;
            }
            if (i2 != 1) {
                return null;
            }
            return Vulkan;
        }

        public static final Descriptors.EnumDescriptor b() {
            return a.k().getEnumTypes().get(1);
        }

        @Deprecated
        public static EnumC0002a c(int i2) {
            return a(i2);
        }

        @Override // com.google.protobuf.ProtocolMessageEnum
        public final Descriptors.EnumDescriptor getDescriptorForType() {
            return b();
        }

        @Override // com.google.protobuf.ProtocolMessageEnum, com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.f946a;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Override // com.google.protobuf.ProtocolMessageEnum
        public final Descriptors.EnumValueDescriptor getValueDescriptor() {
            return b().getValues().get(ordinal());
        }
    }

    public enum b implements ProtocolMessageEnum {
        LessThan(0),
        LessThanOrEqualTo(1),
        EqualTo(2),
        GreaterThanOrEqualTo(3),
        GreaterThan(4),
        UNRECOGNIZED(-1);


        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final Internal.EnumLiteMap<b> f953h = new C0004a();

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final b[] f954i = values();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f956a;

        /* JADX INFO: renamed from: com.xiaomi.gpuprofile.manager.a$b$a, reason: collision with other inner class name */
        class C0004a implements Internal.EnumLiteMap<b> {
            C0004a() {
            }

            @Override // com.google.protobuf.Internal.EnumLiteMap
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public b findValueByNumber(int i2) {
                return b.a(i2);
            }
        }

        b(int i2) {
            this.f956a = i2;
        }

        public static b a(int i2) {
            if (i2 == 0) {
                return LessThan;
            }
            if (i2 == 1) {
                return LessThanOrEqualTo;
            }
            if (i2 == 2) {
                return EqualTo;
            }
            if (i2 == 3) {
                return GreaterThanOrEqualTo;
            }
            if (i2 != 4) {
                return null;
            }
            return GreaterThan;
        }

        public static final Descriptors.EnumDescriptor b() {
            return a.k().getEnumTypes().get(0);
        }

        @Override // com.google.protobuf.ProtocolMessageEnum
        public final Descriptors.EnumDescriptor getDescriptorForType() {
            return b();
        }

        @Override // com.google.protobuf.ProtocolMessageEnum, com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.f956a;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Override // com.google.protobuf.ProtocolMessageEnum
        public final Descriptors.EnumValueDescriptor getValueDescriptor() {
            return b().getValues().get(ordinal());
        }
    }

    public static final class f extends GeneratedMessageV3 implements MessageOrBuilder {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final f f990c = new f();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final Parser<f> f991d = new C0008a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private List<c> f992a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private byte f993b;

        /* JADX INFO: renamed from: com.xiaomi.gpuprofile.manager.a$f$a, reason: collision with other inner class name */
        class C0008a extends AbstractParser<f> {
            C0008a() {
            }

            @Override // com.google.protobuf.Parser
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public f parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new f(codedInputStream, extensionRegistryLite);
            }
        }

        private f(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.f993b = (byte) -1;
        }

        public static f g() {
            return f990c;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return a.f929a;
        }

        public static b k() {
            return f990c.toBuilder();
        }

        public static Parser<f> parser() {
            return f991d;
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof f)) {
                return super.equals(obj);
            }
            f fVar = (f) obj;
            return j().equals(fVar.j()) && this.unknownFields.equals(fVar.unknownFields);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Parser<f> getParserForType() {
            return f991d;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i2 = this.memoizedSize;
            if (i2 != -1) {
                return i2;
            }
            int iComputeMessageSize = 0;
            for (int i3 = 0; i3 < this.f992a.size(); i3++) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(1, this.f992a.get(i3));
            }
            int serializedSize = iComputeMessageSize + this.unknownFields.getSerializedSize();
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public f getDefaultInstanceForType() {
            return f990c;
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public int hashCode() {
            int i2 = this.memoizedHashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (i() > 0) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + j().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        public int i() {
            return this.f992a.size();
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return a.f930b.ensureFieldAccessorsInitialized(f.class, b.class);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b2 = this.f993b;
            if (b2 == 1) {
                return true;
            }
            if (b2 == 0) {
                return false;
            }
            this.f993b = (byte) 1;
            return true;
        }

        public List<c> j() {
            return this.f992a;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public b newBuilderForType() {
            return k();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.GeneratedMessageV3
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public b newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new b(builderParent);
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public b toBuilder() {
            return this == f990c ? new b() : new b().m(this);
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new f();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) {
            for (int i2 = 0; i2 < this.f992a.size(); i2++) {
                codedOutputStream.writeMessage(1, this.f992a.get(i2));
            }
            this.unknownFields.writeTo(codedOutputStream);
        }

        public static final class c extends GeneratedMessageV3 implements MessageOrBuilder {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private static final c f997d = new c();

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private static final Parser<c> f998e = new C0009a();

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f999a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f1000b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private byte f1001c;

            /* JADX INFO: renamed from: com.xiaomi.gpuprofile.manager.a$f$c$a, reason: collision with other inner class name */
            class C0009a extends AbstractParser<c> {
                C0009a() {
                }

                @Override // com.google.protobuf.Parser
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public c parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                    return new c(codedInputStream, extensionRegistryLite);
                }
            }

            private c(GeneratedMessageV3.Builder<?> builder) {
                super(builder);
                this.f1001c = (byte) -1;
            }

            public static c g() {
                return f997d;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return a.f931c;
            }

            public static b k() {
                return f997d.toBuilder();
            }

            public static Parser<c> parser() {
                return f998e;
            }

            @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof c)) {
                    return super.equals(obj);
                }
                c cVar = (c) obj;
                return i() == cVar.i() && this.f1000b == cVar.f1000b && this.unknownFields.equals(cVar.unknownFields);
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
            public Parser<c> getParserForType() {
                return f998e;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
            public int getSerializedSize() {
                int i2 = this.memoizedSize;
                if (i2 != -1) {
                    return i2;
                }
                int i3 = this.f999a;
                int iComputeUInt32Size = i3 != 0 ? 0 + CodedOutputStream.computeUInt32Size(1, i3) : 0;
                if (this.f1000b != b.LessThan.getNumber()) {
                    iComputeUInt32Size += CodedOutputStream.computeEnumSize(2, this.f1000b);
                }
                int serializedSize = iComputeUInt32Size + this.unknownFields.getSerializedSize();
                this.memoizedSize = serializedSize;
                return serializedSize;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
            public final UnknownFieldSet getUnknownFields() {
                return this.unknownFields;
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
            /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
            public c getDefaultInstanceForType() {
                return f997d;
            }

            @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
            public int hashCode() {
                int i2 = this.memoizedHashCode;
                if (i2 != 0) {
                    return i2;
                }
                int iHashCode = ((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + i()) * 37) + 2) * 53) + this.f1000b) * 29) + this.unknownFields.hashCode();
                this.memoizedHashCode = iHashCode;
                return iHashCode;
            }

            public int i() {
                return this.f999a;
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return a.f932d.ensureFieldAccessorsInitialized(c.class, b.class);
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder
            public final boolean isInitialized() {
                byte b2 = this.f1001c;
                if (b2 == 1) {
                    return true;
                }
                if (b2 == 0) {
                    return false;
                }
                this.f1001c = (byte) 1;
                return true;
            }

            public int j() {
                return this.f1000b;
            }

            @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
            /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
            public b newBuilderForType() {
                return k();
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.protobuf.GeneratedMessageV3
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public b newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
                return new b(builderParent);
            }

            @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
            /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
            public b toBuilder() {
                return this == f997d ? new b() : new b().k(this);
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
                return new c();
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
            public void writeTo(CodedOutputStream codedOutputStream) {
                int i2 = this.f999a;
                if (i2 != 0) {
                    codedOutputStream.writeUInt32(1, i2);
                }
                if (this.f1000b != b.LessThan.getNumber()) {
                    codedOutputStream.writeEnum(2, this.f1000b);
                }
                this.unknownFields.writeTo(codedOutputStream);
            }

            public static final class b extends GeneratedMessageV3.Builder<b> implements MessageOrBuilder {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                private int f1002a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                private int f1003b;

                private b() {
                    this.f1003b = 0;
                    maybeForceBuilderInitialization();
                }

                private void maybeForceBuilderInitialization() {
                    boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public b addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (b) super.addRepeatedField(fieldDescriptor, obj);
                }

                @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public c build() {
                    c cVarBuildPartial = buildPartial();
                    if (cVarBuildPartial.isInitialized()) {
                        return cVarBuildPartial;
                    }
                    throw AbstractMessage.Builder.newUninitializedMessageException((Message) cVarBuildPartial);
                }

                @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
                /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                public c buildPartial() {
                    c cVar = new c(this);
                    cVar.f999a = this.f1002a;
                    cVar.f1000b = this.f1003b;
                    onBuilt();
                    return cVar;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
                /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
                public b clear() {
                    super.clear();
                    this.f1002a = 0;
                    this.f1003b = 0;
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
                public b clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                    return (b) super.clearField(fieldDescriptor);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
                /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
                public b clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                    return (b) super.clearOneof(oneofDescriptor);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
                /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
                public b mo1clone() {
                    return (b) super.mo1clone();
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
                public Descriptors.Descriptor getDescriptorForType() {
                    return a.f931c;
                }

                @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
                /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
                public c getDefaultInstanceForType() {
                    return c.g();
                }

                /* JADX WARN: Code duplicated, block: B:16:0x0023  */
                @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
                /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
                public b mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                    c cVar = null;
                    try {
                        try {
                            c cVar2 = (c) c.f998e.parsePartialFrom(codedInputStream, extensionRegistryLite);
                            if (cVar2 != null) {
                                k(cVar2);
                            }
                            return this;
                        } catch (InvalidProtocolBufferException e2) {
                            c cVar3 = (c) e2.getUnfinishedMessage();
                            try {
                                throw e2.unwrapIOException();
                            } catch (Throwable th) {
                                th = th;
                                cVar = cVar3;
                                if (cVar != null) {
                                    k(cVar);
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (cVar != null) {
                            k(cVar);
                        }
                        throw th;
                    }
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder
                protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                    return a.f932d.ensureFieldAccessorsInitialized(c.class, b.class);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
                public final boolean isInitialized() {
                    return true;
                }

                @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
                /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                public b mergeFrom(Message message) {
                    if (message instanceof c) {
                        return k((c) message);
                    }
                    super.mergeFrom(message);
                    return this;
                }

                public b k(c cVar) {
                    if (cVar == c.g()) {
                        return this;
                    }
                    if (cVar.i() != 0) {
                        p(cVar.i());
                    }
                    if (cVar.f1000b != 0) {
                        q(cVar.j());
                    }
                    mergeUnknownFields(((GeneratedMessageV3) cVar).unknownFields);
                    onChanged();
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
                /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
                public final b mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                    return (b) super.mergeUnknownFields(unknownFieldSet);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
                public b setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (b) super.setField(fieldDescriptor, obj);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
                public b setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2, Object obj) {
                    return (b) super.setRepeatedField(fieldDescriptor, i2, obj);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
                public final b setUnknownFields(UnknownFieldSet unknownFieldSet) {
                    return (b) super.setUnknownFields(unknownFieldSet);
                }

                public b p(int i2) {
                    this.f1002a = i2;
                    onChanged();
                    return this;
                }

                public b q(int i2) {
                    this.f1003b = i2;
                    onChanged();
                    return this;
                }

                private b(GeneratedMessageV3.BuilderParent builderParent) {
                    super(builderParent);
                    this.f1003b = 0;
                    maybeForceBuilderInitialization();
                }
            }

            private c() {
                this.f1001c = (byte) -1;
                this.f1000b = 0;
            }

            private c(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                this();
                extensionRegistryLite.getClass();
                UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
                boolean z2 = false;
                while (!z2) {
                    try {
                        try {
                            try {
                                int tag = codedInputStream.readTag();
                                if (tag != 0) {
                                    if (tag == 8) {
                                        this.f999a = codedInputStream.readUInt32();
                                    } else if (tag != 16) {
                                        if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, tag)) {
                                        }
                                    } else {
                                        this.f1000b = codedInputStream.readEnum();
                                    }
                                }
                                z2 = true;
                            } catch (IOException e2) {
                                throw new InvalidProtocolBufferException(e2).setUnfinishedMessage(this);
                            }
                        } catch (InvalidProtocolBufferException e3) {
                            throw e3.setUnfinishedMessage(this);
                        }
                    } catch (Throwable th) {
                        this.unknownFields = builderNewBuilder.build();
                        makeExtensionsImmutable();
                        throw th;
                    }
                }
                this.unknownFields = builderNewBuilder.build();
                makeExtensionsImmutable();
            }
        }

        public static final class b extends GeneratedMessageV3.Builder<b> implements MessageOrBuilder {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f994a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private List<c> f995b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private RepeatedFieldBuilderV3<c, c.b, Object> f996c;

            private b() {
                this.f995b = Collections.emptyList();
                maybeForceBuilderInitialization();
            }

            private void h() {
                if ((this.f994a & 1) == 0) {
                    this.f995b = new ArrayList(this.f995b);
                    this.f994a |= 1;
                }
            }

            private RepeatedFieldBuilderV3<c, c.b, Object> j() {
                if (this.f996c == null) {
                    this.f996c = new RepeatedFieldBuilderV3<>(this.f995b, (this.f994a & 1) != 0, getParentForChildren(), isClean());
                    this.f995b = null;
                }
                return this.f996c;
            }

            private void maybeForceBuilderInitialization() {
                if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                    j();
                }
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public b addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (b) super.addRepeatedField(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public f build() {
                f fVarBuildPartial = buildPartial();
                if (fVarBuildPartial.isInitialized()) {
                    return fVarBuildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) fVarBuildPartial);
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public f buildPartial() {
                f fVar = new f(this);
                int i2 = this.f994a;
                RepeatedFieldBuilderV3<c, c.b, Object> repeatedFieldBuilderV3 = this.f996c;
                if (repeatedFieldBuilderV3 == null) {
                    if ((i2 & 1) != 0) {
                        this.f995b = Collections.unmodifiableList(this.f995b);
                        this.f994a &= -2;
                    }
                    fVar.f992a = this.f995b;
                } else {
                    fVar.f992a = repeatedFieldBuilderV3.build();
                }
                onBuilt();
                return fVar;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public b clear() {
                super.clear();
                RepeatedFieldBuilderV3<c, c.b, Object> repeatedFieldBuilderV3 = this.f996c;
                if (repeatedFieldBuilderV3 == null) {
                    this.f995b = Collections.emptyList();
                    this.f994a &= -2;
                } else {
                    repeatedFieldBuilderV3.clear();
                }
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public b clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (b) super.clearField(fieldDescriptor);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public b clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (b) super.clearOneof(oneofDescriptor);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
            /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
            public b mo1clone() {
                return (b) super.mo1clone();
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return a.f929a;
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
            /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
            public f getDefaultInstanceForType() {
                return f.g();
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return a.f930b.ensureFieldAccessorsInitialized(f.class, b.class);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            /* JADX WARN: Code duplicated, block: B:16:0x0023  */
            @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
            public b mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                f fVar = null;
                try {
                    try {
                        f fVar2 = (f) f.f991d.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        if (fVar2 != null) {
                            m(fVar2);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e2) {
                        f fVar3 = (f) e2.getUnfinishedMessage();
                        try {
                            throw e2.unwrapIOException();
                        } catch (Throwable th) {
                            th = th;
                            fVar = fVar3;
                            if (fVar != null) {
                                m(fVar);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (fVar != null) {
                        m(fVar);
                    }
                    throw th;
                }
            }

            @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
            /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
            public b mergeFrom(Message message) {
                if (message instanceof f) {
                    return m((f) message);
                }
                super.mergeFrom(message);
                return this;
            }

            public b m(f fVar) {
                if (fVar == f.g()) {
                    return this;
                }
                if (this.f996c == null) {
                    if (!fVar.f992a.isEmpty()) {
                        if (this.f995b.isEmpty()) {
                            this.f995b = fVar.f992a;
                            this.f994a &= -2;
                        } else {
                            h();
                            this.f995b.addAll(fVar.f992a);
                        }
                        onChanged();
                    }
                } else if (!fVar.f992a.isEmpty()) {
                    if (this.f996c.isEmpty()) {
                        this.f996c.dispose();
                        this.f996c = null;
                        this.f995b = fVar.f992a;
                        this.f994a &= -2;
                        this.f996c = GeneratedMessageV3.alwaysUseFieldBuilders ? j() : null;
                    } else {
                        this.f996c.addAllMessages(fVar.f992a);
                    }
                }
                mergeUnknownFields(((GeneratedMessageV3) fVar).unknownFields);
                onChanged();
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
            /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
            public final b mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (b) super.mergeUnknownFields(unknownFieldSet);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
            public b setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (b) super.setField(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
            public b setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2, Object obj) {
                return (b) super.setRepeatedField(fieldDescriptor, i2, obj);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
            public final b setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (b) super.setUnknownFields(unknownFieldSet);
            }

            private b(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.f995b = Collections.emptyList();
                maybeForceBuilderInitialization();
            }
        }

        private f() {
            this.f993b = (byte) -1;
            this.f992a = Collections.emptyList();
        }

        private f(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this();
            extensionRegistryLite.getClass();
            UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
            boolean z2 = false;
            boolean z3 = false;
            while (!z2) {
                try {
                    try {
                        int tag = codedInputStream.readTag();
                        if (tag != 0) {
                            if (tag != 10) {
                                if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, tag)) {
                                }
                            } else {
                                if (!(z3 & true)) {
                                    this.f992a = new ArrayList();
                                    z3 |= true;
                                }
                                this.f992a.add((c) codedInputStream.readMessage(c.parser(), extensionRegistryLite));
                            }
                        }
                        z2 = true;
                    } catch (InvalidProtocolBufferException e2) {
                        throw e2.setUnfinishedMessage(this);
                    } catch (IOException e3) {
                        throw new InvalidProtocolBufferException(e3).setUnfinishedMessage(this);
                    }
                } catch (Throwable th) {
                    if (z3 & true) {
                        this.f992a = Collections.unmodifiableList(this.f992a);
                    }
                    this.unknownFields = builderNewBuilder.build();
                    makeExtensionsImmutable();
                    throw th;
                }
            }
            if (z3 & true) {
                this.f992a = Collections.unmodifiableList(this.f992a);
            }
            this.unknownFields = builderNewBuilder.build();
            makeExtensionsImmutable();
        }
    }

    static {
        Descriptors.Descriptor descriptor = k().getMessageTypes().get(0);
        f929a = descriptor;
        f930b = new GeneratedMessageV3.FieldAccessorTable(descriptor, new String[]{"Versions"});
        Descriptors.Descriptor descriptor2 = descriptor.getNestedTypes().get(0);
        f931c = descriptor2;
        f932d = new GeneratedMessageV3.FieldAccessorTable(descriptor2, new String[]{"VersionCode", "VersionComparisonOp"});
        Descriptors.Descriptor descriptor3 = k().getMessageTypes().get(1);
        f933e = descriptor3;
        f934f = new GeneratedMessageV3.FieldAccessorTable(descriptor3, new String[]{"InternalSsettingName", "Value", "GpuId", "ValidVersionRanges"});
        Descriptors.Descriptor descriptor4 = k().getMessageTypes().get(2);
        f935g = descriptor4;
        f936h = new GeneratedMessageV3.FieldAccessorTable(descriptor4, new String[]{"PrivateData", "PublicSettings", "Api"});
        Descriptors.Descriptor descriptor5 = k().getMessageTypes().get(3);
        f937i = descriptor5;
        f938j = new GeneratedMessageV3.FieldAccessorTable(descriptor5, new String[]{"Profiles"});
        AnyProto.getDescriptor();
    }

    public static Descriptors.FileDescriptor k() {
        return f939k;
    }

    public static final class c extends GeneratedMessageV3 implements MessageOrBuilder {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final c f957e = new c();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final Parser<c> f958f = new C0005a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Any f959a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<d> f960b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f961c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte f962d;

        /* JADX INFO: renamed from: com.xiaomi.gpuprofile.manager.a$c$a, reason: collision with other inner class name */
        class C0005a extends AbstractParser<c> {
            C0005a() {
            }

            @Override // com.google.protobuf.Parser
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public c parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new c(codedInputStream, extensionRegistryLite);
            }
        }

        private c(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.f962d = (byte) -1;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return a.f935g;
        }

        public static c l() {
            return f957e;
        }

        public static Parser<c> parser() {
            return f958f;
        }

        public static b r() {
            return f957e.toBuilder();
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof c)) {
                return super.equals(obj);
            }
            c cVar = (c) obj;
            if (q() != cVar.q()) {
                return false;
            }
            return (!q() || n().equals(cVar.n())) && p().equals(cVar.p()) && this.f961c == cVar.f961c && this.unknownFields.equals(cVar.unknownFields);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Parser<c> getParserForType() {
            return f958f;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i2 = this.memoizedSize;
            if (i2 != -1) {
                return i2;
            }
            int iComputeMessageSize = this.f959a != null ? CodedOutputStream.computeMessageSize(1, n()) + 0 : 0;
            for (int i3 = 0; i3 < this.f960b.size(); i3++) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(2, this.f960b.get(i3));
            }
            if (this.f961c != EnumC0002a.GLES.getNumber()) {
                iComputeMessageSize += CodedOutputStream.computeEnumSize(3, this.f961c);
            }
            int serializedSize = iComputeMessageSize + this.unknownFields.getSerializedSize();
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public int hashCode() {
            int i2 = this.memoizedHashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (q()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + n().hashCode();
            }
            if (o() > 0) {
                iHashCode = (((iHashCode * 37) + 2) * 53) + p().hashCode();
            }
            int iHashCode2 = (((((iHashCode * 37) + 3) * 53) + this.f961c) * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return a.f936h.ensureFieldAccessorsInitialized(c.class, b.class);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b2 = this.f962d;
            if (b2 == 1) {
                return true;
            }
            if (b2 == 0) {
                return false;
            }
            this.f962d = (byte) 1;
            return true;
        }

        public EnumC0002a j() {
            EnumC0002a enumC0002aC = EnumC0002a.c(this.f961c);
            return enumC0002aC == null ? EnumC0002a.UNRECOGNIZED : enumC0002aC;
        }

        public int k() {
            return this.f961c;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public c getDefaultInstanceForType() {
            return f957e;
        }

        public Any n() {
            Any any = this.f959a;
            return any == null ? Any.getDefaultInstance() : any;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new c();
        }

        public int o() {
            return this.f960b.size();
        }

        public List<d> p() {
            return this.f960b;
        }

        public boolean q() {
            return this.f959a != null;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public b newBuilderForType() {
            return r();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.GeneratedMessageV3
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public b newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new b(builderParent);
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public b toBuilder() {
            return this == f957e ? new b() : new b().o(this);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) {
            if (this.f959a != null) {
                codedOutputStream.writeMessage(1, n());
            }
            for (int i2 = 0; i2 < this.f960b.size(); i2++) {
                codedOutputStream.writeMessage(2, this.f960b.get(i2));
            }
            if (this.f961c != EnumC0002a.GLES.getNumber()) {
                codedOutputStream.writeEnum(3, this.f961c);
            }
            this.unknownFields.writeTo(codedOutputStream);
        }

        private c() {
            this.f962d = (byte) -1;
            this.f960b = Collections.emptyList();
            this.f961c = 0;
        }

        public static final class b extends GeneratedMessageV3.Builder<b> implements MessageOrBuilder {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f963a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private Any f964b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private SingleFieldBuilderV3<Any, Any.Builder, AnyOrBuilder> f965c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private List<d> f966d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private RepeatedFieldBuilderV3<d, d.b, Object> f967e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private int f968f;

            private b() {
                this.f966d = Collections.emptyList();
                this.f968f = 0;
                maybeForceBuilderInitialization();
            }

            private void j() {
                if ((this.f963a & 1) == 0) {
                    this.f966d = new ArrayList(this.f966d);
                    this.f963a |= 1;
                }
            }

            private RepeatedFieldBuilderV3<d, d.b, Object> l() {
                if (this.f967e == null) {
                    this.f967e = new RepeatedFieldBuilderV3<>(this.f966d, (this.f963a & 1) != 0, getParentForChildren(), isClean());
                    this.f966d = null;
                }
                return this.f967e;
            }

            private void maybeForceBuilderInitialization() {
                if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                    l();
                }
            }

            public b a(d.b bVar) {
                RepeatedFieldBuilderV3<d, d.b, Object> repeatedFieldBuilderV3 = this.f967e;
                if (repeatedFieldBuilderV3 == null) {
                    j();
                    this.f966d.add(bVar.build());
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addMessage(bVar.build());
                }
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public b addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (b) super.addRepeatedField(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public c build() {
                c cVarBuildPartial = buildPartial();
                if (cVarBuildPartial.isInitialized()) {
                    return cVarBuildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) cVarBuildPartial);
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public c buildPartial() {
                c cVar = new c(this);
                SingleFieldBuilderV3<Any, Any.Builder, AnyOrBuilder> singleFieldBuilderV3 = this.f965c;
                if (singleFieldBuilderV3 == null) {
                    cVar.f959a = this.f964b;
                } else {
                    cVar.f959a = (Any) singleFieldBuilderV3.build();
                }
                RepeatedFieldBuilderV3<d, d.b, Object> repeatedFieldBuilderV3 = this.f967e;
                if (repeatedFieldBuilderV3 == null) {
                    if ((this.f963a & 1) != 0) {
                        this.f966d = Collections.unmodifiableList(this.f966d);
                        this.f963a &= -2;
                    }
                    cVar.f960b = this.f966d;
                } else {
                    cVar.f960b = repeatedFieldBuilderV3.build();
                }
                cVar.f961c = this.f968f;
                onBuilt();
                return cVar;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public b clear() {
                super.clear();
                if (this.f965c == null) {
                    this.f964b = null;
                } else {
                    this.f964b = null;
                    this.f965c = null;
                }
                RepeatedFieldBuilderV3<d, d.b, Object> repeatedFieldBuilderV3 = this.f967e;
                if (repeatedFieldBuilderV3 == null) {
                    this.f966d = Collections.emptyList();
                    this.f963a &= -2;
                } else {
                    repeatedFieldBuilderV3.clear();
                }
                this.f968f = 0;
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public b clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (b) super.clearField(fieldDescriptor);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
            /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
            public b clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (b) super.clearOneof(oneofDescriptor);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return a.f935g;
            }

            public b h() {
                RepeatedFieldBuilderV3<d, d.b, Object> repeatedFieldBuilderV3 = this.f967e;
                if (repeatedFieldBuilderV3 == null) {
                    this.f966d = Collections.emptyList();
                    this.f963a &= -2;
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.clear();
                }
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
            /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
            public b mo1clone() {
                return (b) super.mo1clone();
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return a.f936h.ensureFieldAccessorsInitialized(c.class, b.class);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
            /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
            public c getDefaultInstanceForType() {
                return c.l();
            }

            /* JADX WARN: Code duplicated, block: B:16:0x0023  */
            @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public b mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                c cVar = null;
                try {
                    try {
                        c cVar2 = (c) c.f958f.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        if (cVar2 != null) {
                            o(cVar2);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e2) {
                        c cVar3 = (c) e2.getUnfinishedMessage();
                        try {
                            throw e2.unwrapIOException();
                        } catch (Throwable th) {
                            th = th;
                            cVar = cVar3;
                            if (cVar != null) {
                                o(cVar);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (cVar != null) {
                        o(cVar);
                    }
                    throw th;
                }
            }

            @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
            /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
            public b mergeFrom(Message message) {
                if (message instanceof c) {
                    return o((c) message);
                }
                super.mergeFrom(message);
                return this;
            }

            public b o(c cVar) {
                if (cVar == c.l()) {
                    return this;
                }
                if (cVar.q()) {
                    p(cVar.n());
                }
                if (this.f967e == null) {
                    if (!cVar.f960b.isEmpty()) {
                        if (this.f966d.isEmpty()) {
                            this.f966d = cVar.f960b;
                            this.f963a &= -2;
                        } else {
                            j();
                            this.f966d.addAll(cVar.f960b);
                        }
                        onChanged();
                    }
                } else if (!cVar.f960b.isEmpty()) {
                    if (this.f967e.isEmpty()) {
                        this.f967e.dispose();
                        this.f967e = null;
                        this.f966d = cVar.f960b;
                        this.f963a &= -2;
                        this.f967e = GeneratedMessageV3.alwaysUseFieldBuilders ? l() : null;
                    } else {
                        this.f967e.addAllMessages(cVar.f960b);
                    }
                }
                if (cVar.f961c != 0) {
                    s(cVar.k());
                }
                mergeUnknownFields(((GeneratedMessageV3) cVar).unknownFields);
                onChanged();
                return this;
            }

            public b p(Any any) {
                SingleFieldBuilderV3<Any, Any.Builder, AnyOrBuilder> singleFieldBuilderV3 = this.f965c;
                if (singleFieldBuilderV3 == null) {
                    Any any2 = this.f964b;
                    if (any2 != null) {
                        this.f964b = Any.newBuilder(any2).mergeFrom(any).buildPartial();
                    } else {
                        this.f964b = any;
                    }
                    onChanged();
                } else {
                    singleFieldBuilderV3.mergeFrom(any);
                }
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
            /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
            public final b mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (b) super.mergeUnknownFields(unknownFieldSet);
            }

            public b r(EnumC0002a enumC0002a) {
                enumC0002a.getClass();
                this.f968f = enumC0002a.getNumber();
                onChanged();
                return this;
            }

            public b s(int i2) {
                this.f968f = i2;
                onChanged();
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
            public b setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (b) super.setField(fieldDescriptor, obj);
            }

            public b u(Any any) {
                SingleFieldBuilderV3<Any, Any.Builder, AnyOrBuilder> singleFieldBuilderV3 = this.f965c;
                if (singleFieldBuilderV3 == null) {
                    any.getClass();
                    this.f964b = any;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(any);
                }
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
            public b setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2, Object obj) {
                return (b) super.setRepeatedField(fieldDescriptor, i2, obj);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
            public final b setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (b) super.setUnknownFields(unknownFieldSet);
            }

            private b(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.f966d = Collections.emptyList();
                this.f968f = 0;
                maybeForceBuilderInitialization();
            }
        }

        private c(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this();
            extensionRegistryLite.getClass();
            UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
            boolean z2 = false;
            boolean z3 = false;
            while (!z2) {
                try {
                    try {
                        int tag = codedInputStream.readTag();
                        if (tag != 0) {
                            if (tag == 10) {
                                Any any = this.f959a;
                                Any.Builder builder = any != null ? any.toBuilder() : null;
                                Any any2 = (Any) codedInputStream.readMessage(Any.parser(), extensionRegistryLite);
                                this.f959a = any2;
                                if (builder != null) {
                                    builder.mergeFrom(any2);
                                    this.f959a = builder.buildPartial();
                                }
                            } else if (tag == 18) {
                                if (!(z3 & true)) {
                                    this.f960b = new ArrayList();
                                    z3 |= true;
                                }
                                this.f960b.add((d) codedInputStream.readMessage(d.parser(), extensionRegistryLite));
                            } else if (tag != 24) {
                                if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, tag)) {
                                }
                            } else {
                                this.f961c = codedInputStream.readEnum();
                            }
                        }
                        z2 = true;
                    } catch (InvalidProtocolBufferException e2) {
                        throw e2.setUnfinishedMessage(this);
                    } catch (IOException e3) {
                        throw new InvalidProtocolBufferException(e3).setUnfinishedMessage(this);
                    }
                } catch (Throwable th) {
                    if (z3 & true) {
                        this.f960b = Collections.unmodifiableList(this.f960b);
                    }
                    this.unknownFields = builderNewBuilder.build();
                    makeExtensionsImmutable();
                    throw th;
                }
            }
            if (z3 & true) {
                this.f960b = Collections.unmodifiableList(this.f960b);
            }
            this.unknownFields = builderNewBuilder.build();
            makeExtensionsImmutable();
        }
    }

    public static final class e extends GeneratedMessageV3 implements MessageOrBuilder {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final e f983c = new e();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final Parser<e> f984d = new C0007a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private List<c> f985a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private byte f986b;

        /* JADX INFO: renamed from: com.xiaomi.gpuprofile.manager.a$e$a, reason: collision with other inner class name */
        class C0007a extends AbstractParser<e> {
            C0007a() {
            }

            @Override // com.google.protobuf.Parser
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public e parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new e(codedInputStream, extensionRegistryLite);
            }
        }

        private e(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.f986b = (byte) -1;
        }

        public static e f() {
            return f983c;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return a.f937i;
        }

        public static b j() {
            return f983c.toBuilder();
        }

        public static e m(InputStream inputStream) {
            return (e) GeneratedMessageV3.parseWithIOException(f984d, inputStream);
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof e)) {
                return super.equals(obj);
            }
            e eVar = (e) obj;
            return i().equals(eVar.i()) && this.unknownFields.equals(eVar.unknownFields);
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public e getDefaultInstanceForType() {
            return f983c;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Parser<e> getParserForType() {
            return f984d;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i2 = this.memoizedSize;
            if (i2 != -1) {
                return i2;
            }
            int iComputeMessageSize = 0;
            for (int i3 = 0; i3 < this.f985a.size(); i3++) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(1, this.f985a.get(i3));
            }
            int serializedSize = iComputeMessageSize + this.unknownFields.getSerializedSize();
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        public int h() {
            return this.f985a.size();
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public int hashCode() {
            int i2 = this.memoizedHashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (h() > 0) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + i().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        public List<c> i() {
            return this.f985a;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return a.f938j.ensureFieldAccessorsInitialized(e.class, b.class);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b2 = this.f986b;
            if (b2 == 1) {
                return true;
            }
            if (b2 == 0) {
                return false;
            }
            this.f986b = (byte) 1;
            return true;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public b newBuilderForType() {
            return j();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.GeneratedMessageV3
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public b newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new b(builderParent);
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public b toBuilder() {
            return this == f983c ? new b() : new b().p(this);
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new e();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) {
            for (int i2 = 0; i2 < this.f985a.size(); i2++) {
                codedOutputStream.writeMessage(1, this.f985a.get(i2));
            }
            this.unknownFields.writeTo(codedOutputStream);
        }

        public static final class b extends GeneratedMessageV3.Builder<b> implements MessageOrBuilder {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f987a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private List<c> f988b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private RepeatedFieldBuilderV3<c, c.b, Object> f989c;

            private b() {
                this.f988b = Collections.emptyList();
                maybeForceBuilderInitialization();
            }

            private void i() {
                if ((this.f987a & 1) == 0) {
                    this.f988b = new ArrayList(this.f988b);
                    this.f987a |= 1;
                }
            }

            private RepeatedFieldBuilderV3<c, c.b, Object> m() {
                if (this.f989c == null) {
                    this.f989c = new RepeatedFieldBuilderV3<>(this.f988b, (this.f987a & 1) != 0, getParentForChildren(), isClean());
                    this.f988b = null;
                }
                return this.f989c;
            }

            private void maybeForceBuilderInitialization() {
                if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                    m();
                }
            }

            public b a(c.b bVar) {
                RepeatedFieldBuilderV3<c, c.b, Object> repeatedFieldBuilderV3 = this.f989c;
                if (repeatedFieldBuilderV3 == null) {
                    i();
                    this.f988b.add(bVar.build());
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addMessage(bVar.build());
                }
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public b addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (b) super.addRepeatedField(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public e build() {
                e eVarBuildPartial = buildPartial();
                if (eVarBuildPartial.isInitialized()) {
                    return eVarBuildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) eVarBuildPartial);
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public e buildPartial() {
                e eVar = new e(this);
                int i2 = this.f987a;
                RepeatedFieldBuilderV3<c, c.b, Object> repeatedFieldBuilderV3 = this.f989c;
                if (repeatedFieldBuilderV3 == null) {
                    if ((i2 & 1) != 0) {
                        this.f988b = Collections.unmodifiableList(this.f988b);
                        this.f987a &= -2;
                    }
                    eVar.f985a = this.f988b;
                } else {
                    eVar.f985a = repeatedFieldBuilderV3.build();
                }
                onBuilt();
                return eVar;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public b clear() {
                super.clear();
                RepeatedFieldBuilderV3<c, c.b, Object> repeatedFieldBuilderV3 = this.f989c;
                if (repeatedFieldBuilderV3 == null) {
                    this.f988b = Collections.emptyList();
                    this.f987a &= -2;
                } else {
                    repeatedFieldBuilderV3.clear();
                }
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public b clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (b) super.clearField(fieldDescriptor);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
            /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
            public b clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (b) super.clearOneof(oneofDescriptor);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return a.f937i;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
            /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
            public b mo1clone() {
                return (b) super.mo1clone();
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return a.f938j.ensureFieldAccessorsInitialized(e.class, b.class);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public e getDefaultInstanceForType() {
                return e.f();
            }

            public c k(int i2) {
                RepeatedFieldBuilderV3<c, c.b, Object> repeatedFieldBuilderV3 = this.f989c;
                return repeatedFieldBuilderV3 == null ? this.f988b.get(i2) : (c) repeatedFieldBuilderV3.getMessage(i2);
            }

            public int l() {
                RepeatedFieldBuilderV3<c, c.b, Object> repeatedFieldBuilderV3 = this.f989c;
                return repeatedFieldBuilderV3 == null ? this.f988b.size() : repeatedFieldBuilderV3.getCount();
            }

            /* JADX WARN: Code duplicated, block: B:16:0x0023  */
            @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
            public b mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                e eVar = null;
                try {
                    try {
                        e eVar2 = (e) e.f984d.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        if (eVar2 != null) {
                            p(eVar2);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e2) {
                        e eVar3 = (e) e2.getUnfinishedMessage();
                        try {
                            throw e2.unwrapIOException();
                        } catch (Throwable th) {
                            th = th;
                            eVar = eVar3;
                            if (eVar != null) {
                                p(eVar);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (eVar != null) {
                        p(eVar);
                    }
                    throw th;
                }
            }

            @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
            /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
            public b mergeFrom(Message message) {
                if (message instanceof e) {
                    return p((e) message);
                }
                super.mergeFrom(message);
                return this;
            }

            public b p(e eVar) {
                if (eVar == e.f()) {
                    return this;
                }
                if (this.f989c == null) {
                    if (!eVar.f985a.isEmpty()) {
                        if (this.f988b.isEmpty()) {
                            this.f988b = eVar.f985a;
                            this.f987a &= -2;
                        } else {
                            i();
                            this.f988b.addAll(eVar.f985a);
                        }
                        onChanged();
                    }
                } else if (!eVar.f985a.isEmpty()) {
                    if (this.f989c.isEmpty()) {
                        this.f989c.dispose();
                        this.f989c = null;
                        this.f988b = eVar.f985a;
                        this.f987a &= -2;
                        this.f989c = GeneratedMessageV3.alwaysUseFieldBuilders ? m() : null;
                    } else {
                        this.f989c.addAllMessages(eVar.f985a);
                    }
                }
                mergeUnknownFields(((GeneratedMessageV3) eVar).unknownFields);
                onChanged();
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
            /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
            public final b mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (b) super.mergeUnknownFields(unknownFieldSet);
            }

            public b r(int i2) {
                RepeatedFieldBuilderV3<c, c.b, Object> repeatedFieldBuilderV3 = this.f989c;
                if (repeatedFieldBuilderV3 == null) {
                    i();
                    this.f988b.remove(i2);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.remove(i2);
                }
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
            public b setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (b) super.setField(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
            public b setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2, Object obj) {
                return (b) super.setRepeatedField(fieldDescriptor, i2, obj);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
            public final b setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (b) super.setUnknownFields(unknownFieldSet);
            }

            private b(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.f988b = Collections.emptyList();
                maybeForceBuilderInitialization();
            }
        }

        private e() {
            this.f986b = (byte) -1;
            this.f985a = Collections.emptyList();
        }

        private e(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this();
            extensionRegistryLite.getClass();
            UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
            boolean z2 = false;
            boolean z3 = false;
            while (!z2) {
                try {
                    try {
                        int tag = codedInputStream.readTag();
                        if (tag != 0) {
                            if (tag != 10) {
                                if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, tag)) {
                                }
                            } else {
                                if (!(z3 & true)) {
                                    this.f985a = new ArrayList();
                                    z3 |= true;
                                }
                                this.f985a.add((c) codedInputStream.readMessage(c.parser(), extensionRegistryLite));
                            }
                        }
                        z2 = true;
                    } catch (InvalidProtocolBufferException e2) {
                        throw e2.setUnfinishedMessage(this);
                    } catch (IOException e3) {
                        throw new InvalidProtocolBufferException(e3).setUnfinishedMessage(this);
                    }
                } catch (Throwable th) {
                    if (z3 & true) {
                        this.f985a = Collections.unmodifiableList(this.f985a);
                    }
                    this.unknownFields = builderNewBuilder.build();
                    makeExtensionsImmutable();
                    throw th;
                }
            }
            if (z3 & true) {
                this.f985a = Collections.unmodifiableList(this.f985a);
            }
            this.unknownFields = builderNewBuilder.build();
            makeExtensionsImmutable();
        }
    }

    public static final class d extends GeneratedMessageV3 implements MessageOrBuilder {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final d f969g = new d();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final Parser<d> f970h = new C0006a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private volatile Object f971a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile Object f972b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Internal.IntList f973c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f974d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private List<f> f975e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private byte f976f;

        /* JADX INFO: renamed from: com.xiaomi.gpuprofile.manager.a$d$a, reason: collision with other inner class name */
        class C0006a extends AbstractParser<d> {
            C0006a() {
            }

            @Override // com.google.protobuf.Parser
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public d parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new d(codedInputStream, extensionRegistryLite);
            }
        }

        private d(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.f974d = -1;
            this.f976f = (byte) -1;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return a.f933e;
        }

        public static d p() {
            return f969g;
        }

        public static Parser<d> parser() {
            return f970h;
        }

        public static b x() {
            return f969g.toBuilder();
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
        public b toBuilder() {
            return this == f969g ? new b() : new b().n(this);
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof d)) {
                return super.equals(obj);
            }
            d dVar = (d) obj;
            return t().equals(dVar.t()) && getValue().equals(dVar.getValue()) && s().equals(dVar.s()) && w().equals(dVar.w()) && this.unknownFields.equals(dVar.unknownFields);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Parser<d> getParserForType() {
            return f970h;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i2 = this.memoizedSize;
            if (i2 != -1) {
                return i2;
            }
            int iComputeStringSize = !u().isEmpty() ? GeneratedMessageV3.computeStringSize(1, this.f971a) + 0 : 0;
            if (!getValueBytes().isEmpty()) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(2, this.f972b);
            }
            int iComputeUInt32SizeNoTag = 0;
            for (int i3 = 0; i3 < this.f973c.size(); i3++) {
                iComputeUInt32SizeNoTag += CodedOutputStream.computeUInt32SizeNoTag(this.f973c.getInt(i3));
            }
            int iComputeMessageSize = iComputeStringSize + iComputeUInt32SizeNoTag;
            if (!s().isEmpty()) {
                iComputeMessageSize = iComputeMessageSize + 1 + CodedOutputStream.computeInt32SizeNoTag(iComputeUInt32SizeNoTag);
            }
            this.f974d = iComputeUInt32SizeNoTag;
            for (int i4 = 0; i4 < this.f975e.size(); i4++) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(4, this.f975e.get(i4));
            }
            int serializedSize = iComputeMessageSize + this.unknownFields.getSerializedSize();
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        public String getValue() {
            Object obj = this.f972b;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.f972b = stringUtf8;
            return stringUtf8;
        }

        public ByteString getValueBytes() {
            Object obj = this.f972b;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.f972b = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public int hashCode() {
            int i2 = this.memoizedHashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = ((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + t().hashCode()) * 37) + 2) * 53) + getValue().hashCode();
            if (r() > 0) {
                iHashCode = (((iHashCode * 37) + 3) * 53) + s().hashCode();
            }
            if (v() > 0) {
                iHashCode = (((iHashCode * 37) + 4) * 53) + w().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return a.f934f.ensureFieldAccessorsInitialized(d.class, b.class);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b2 = this.f976f;
            if (b2 == 1) {
                return true;
            }
            if (b2 == 0) {
                return false;
            }
            this.f976f = (byte) 1;
            return true;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new d();
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public d getDefaultInstanceForType() {
            return f969g;
        }

        public int r() {
            return this.f973c.size();
        }

        public List<Integer> s() {
            return this.f973c;
        }

        public String t() {
            Object obj = this.f971a;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.f971a = stringUtf8;
            return stringUtf8;
        }

        public ByteString u() {
            Object obj = this.f971a;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.f971a = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        public int v() {
            return this.f975e.size();
        }

        public List<f> w() {
            return this.f975e;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            if (!u().isEmpty()) {
                GeneratedMessageV3.writeString(codedOutputStream, 1, this.f971a);
            }
            if (!getValueBytes().isEmpty()) {
                GeneratedMessageV3.writeString(codedOutputStream, 2, this.f972b);
            }
            if (s().size() > 0) {
                codedOutputStream.writeUInt32NoTag(26);
                codedOutputStream.writeUInt32NoTag(this.f974d);
            }
            for (int i2 = 0; i2 < this.f973c.size(); i2++) {
                codedOutputStream.writeUInt32NoTag(this.f973c.getInt(i2));
            }
            for (int i3 = 0; i3 < this.f975e.size(); i3++) {
                codedOutputStream.writeMessage(4, this.f975e.get(i3));
            }
            this.unknownFields.writeTo(codedOutputStream);
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public b newBuilderForType() {
            return x();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.GeneratedMessageV3
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public b newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new b(builderParent);
        }

        private d() {
            this.f974d = -1;
            this.f976f = (byte) -1;
            this.f971a = "";
            this.f972b = "";
            this.f973c = GeneratedMessageV3.emptyIntList();
            this.f975e = Collections.emptyList();
        }

        public static final class b extends GeneratedMessageV3.Builder<b> implements MessageOrBuilder {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f977a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private Object f978b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private Object f979c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private Internal.IntList f980d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private List<f> f981e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private RepeatedFieldBuilderV3<f, f.b, Object> f982f;

            private b() {
                this.f978b = "";
                this.f979c = "";
                this.f980d = GeneratedMessageV3.emptyIntList();
                this.f981e = Collections.emptyList();
                maybeForceBuilderInitialization();
            }

            private void h() {
                if ((this.f977a & 1) == 0) {
                    this.f980d = GeneratedMessageV3.mutableCopy(this.f980d);
                    this.f977a |= 1;
                }
            }

            private void i() {
                if ((this.f977a & 2) == 0) {
                    this.f981e = new ArrayList(this.f981e);
                    this.f977a |= 2;
                }
            }

            private RepeatedFieldBuilderV3<f, f.b, Object> k() {
                if (this.f982f == null) {
                    this.f982f = new RepeatedFieldBuilderV3<>(this.f981e, (this.f977a & 2) != 0, getParentForChildren(), isClean());
                    this.f981e = null;
                }
                return this.f982f;
            }

            private void maybeForceBuilderInitialization() {
                if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                    k();
                }
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public b addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (b) super.addRepeatedField(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public d build() {
                d dVarBuildPartial = buildPartial();
                if (dVarBuildPartial.isInitialized()) {
                    return dVarBuildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) dVarBuildPartial);
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public d buildPartial() {
                d dVar = new d(this);
                dVar.f971a = this.f978b;
                dVar.f972b = this.f979c;
                if ((this.f977a & 1) != 0) {
                    this.f980d.makeImmutable();
                    this.f977a &= -2;
                }
                dVar.f973c = this.f980d;
                RepeatedFieldBuilderV3<f, f.b, Object> repeatedFieldBuilderV3 = this.f982f;
                if (repeatedFieldBuilderV3 == null) {
                    if ((this.f977a & 2) != 0) {
                        this.f981e = Collections.unmodifiableList(this.f981e);
                        this.f977a &= -3;
                    }
                    dVar.f975e = this.f981e;
                } else {
                    dVar.f975e = repeatedFieldBuilderV3.build();
                }
                onBuilt();
                return dVar;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public b clear() {
                super.clear();
                this.f978b = "";
                this.f979c = "";
                this.f980d = GeneratedMessageV3.emptyIntList();
                this.f977a &= -2;
                RepeatedFieldBuilderV3<f, f.b, Object> repeatedFieldBuilderV3 = this.f982f;
                if (repeatedFieldBuilderV3 == null) {
                    this.f981e = Collections.emptyList();
                    this.f977a &= -3;
                } else {
                    repeatedFieldBuilderV3.clear();
                }
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public b clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (b) super.clearField(fieldDescriptor);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public b clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (b) super.clearOneof(oneofDescriptor);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
            /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
            public b mo1clone() {
                return (b) super.mo1clone();
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return a.f933e;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return a.f934f.ensureFieldAccessorsInitialized(d.class, b.class);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public d getDefaultInstanceForType() {
                return d.p();
            }

            /* JADX WARN: Code duplicated, block: B:16:0x0023  */
            @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
            public b mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                d dVar = null;
                try {
                    try {
                        d dVar2 = (d) d.f970h.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        if (dVar2 != null) {
                            n(dVar2);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e2) {
                        d dVar3 = (d) e2.getUnfinishedMessage();
                        try {
                            throw e2.unwrapIOException();
                        } catch (Throwable th) {
                            th = th;
                            dVar = dVar3;
                            if (dVar != null) {
                                n(dVar);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (dVar != null) {
                        n(dVar);
                    }
                    throw th;
                }
            }

            @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public b mergeFrom(Message message) {
                if (message instanceof d) {
                    return n((d) message);
                }
                super.mergeFrom(message);
                return this;
            }

            public b n(d dVar) {
                if (dVar == d.p()) {
                    return this;
                }
                if (!dVar.t().isEmpty()) {
                    this.f978b = dVar.f971a;
                    onChanged();
                }
                if (!dVar.getValue().isEmpty()) {
                    this.f979c = dVar.f972b;
                    onChanged();
                }
                if (!dVar.f973c.isEmpty()) {
                    if (this.f980d.isEmpty()) {
                        this.f980d = dVar.f973c;
                        this.f977a &= -2;
                    } else {
                        h();
                        this.f980d.addAll(dVar.f973c);
                    }
                    onChanged();
                }
                if (this.f982f == null) {
                    if (!dVar.f975e.isEmpty()) {
                        if (this.f981e.isEmpty()) {
                            this.f981e = dVar.f975e;
                            this.f977a &= -3;
                        } else {
                            i();
                            this.f981e.addAll(dVar.f975e);
                        }
                        onChanged();
                    }
                } else if (!dVar.f975e.isEmpty()) {
                    if (this.f982f.isEmpty()) {
                        this.f982f.dispose();
                        this.f982f = null;
                        this.f981e = dVar.f975e;
                        this.f977a &= -3;
                        this.f982f = GeneratedMessageV3.alwaysUseFieldBuilders ? k() : null;
                    } else {
                        this.f982f.addAllMessages(dVar.f975e);
                    }
                }
                mergeUnknownFields(((GeneratedMessageV3) dVar).unknownFields);
                onChanged();
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
            /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
            public final b mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (b) super.mergeUnknownFields(unknownFieldSet);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
            public b setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (b) super.setField(fieldDescriptor, obj);
            }

            public b q(String str) {
                str.getClass();
                this.f978b = str;
                onChanged();
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
            public b setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2, Object obj) {
                return (b) super.setRepeatedField(fieldDescriptor, i2, obj);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
            public final b setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (b) super.setUnknownFields(unknownFieldSet);
            }

            public b t(String str) {
                str.getClass();
                this.f979c = str;
                onChanged();
                return this;
            }

            private b(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.f978b = "";
                this.f979c = "";
                this.f980d = GeneratedMessageV3.emptyIntList();
                this.f981e = Collections.emptyList();
                maybeForceBuilderInitialization();
            }
        }

        private d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this();
            extensionRegistryLite.getClass();
            UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
            boolean z2 = false;
            int i2 = 0;
            while (!z2) {
                try {
                    try {
                        int tag = codedInputStream.readTag();
                        if (tag != 0) {
                            if (tag == 10) {
                                this.f971a = codedInputStream.readStringRequireUtf8();
                            } else if (tag == 18) {
                                this.f972b = codedInputStream.readStringRequireUtf8();
                            } else if (tag == 24) {
                                if ((i2 & 1) == 0) {
                                    this.f973c = GeneratedMessageV3.newIntList();
                                    i2 |= 1;
                                }
                                this.f973c.addInt(codedInputStream.readUInt32());
                            } else if (tag == 26) {
                                int iPushLimit = codedInputStream.pushLimit(codedInputStream.readRawVarint32());
                                if ((i2 & 1) == 0 && codedInputStream.getBytesUntilLimit() > 0) {
                                    this.f973c = GeneratedMessageV3.newIntList();
                                    i2 |= 1;
                                }
                                while (codedInputStream.getBytesUntilLimit() > 0) {
                                    this.f973c.addInt(codedInputStream.readUInt32());
                                }
                                codedInputStream.popLimit(iPushLimit);
                            } else if (tag != 34) {
                                if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, tag)) {
                                }
                            } else {
                                if ((i2 & 2) == 0) {
                                    this.f975e = new ArrayList();
                                    i2 |= 2;
                                }
                                this.f975e.add((f) codedInputStream.readMessage(f.parser(), extensionRegistryLite));
                            }
                        }
                        z2 = true;
                    } catch (InvalidProtocolBufferException e2) {
                        throw e2.setUnfinishedMessage(this);
                    } catch (IOException e3) {
                        throw new InvalidProtocolBufferException(e3).setUnfinishedMessage(this);
                    }
                } catch (Throwable th) {
                    if ((i2 & 1) != 0) {
                        this.f973c.makeImmutable();
                    }
                    if ((i2 & 2) != 0) {
                        this.f975e = Collections.unmodifiableList(this.f975e);
                    }
                    this.unknownFields = builderNewBuilder.build();
                    makeExtensionsImmutable();
                    throw th;
                }
            }
            if ((i2 & 1) != 0) {
                this.f973c.makeImmutable();
            }
            if ((i2 & 2) != 0) {
                this.f975e = Collections.unmodifiableList(this.f975e);
            }
            this.unknownFields = builderNewBuilder.build();
            makeExtensionsImmutable();
        }
    }
}
