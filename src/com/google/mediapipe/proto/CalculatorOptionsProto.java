package com.google.mediapipe.proto;

import com.google.protobuf.Suki_930144;
import com.google.protobuf.Suki_32756f;
import com.google.protobuf.V1u4irID;
import java.io.InputStream;
import java.nio.ByteBuffer;
import p000.JXUfVj;
import p000.K6SP5uRv;
import p000.KZyfnzK;
import p000.MKhzAcm;
import p000.OHcOk;
import p000.PckWl;
import p000.Pya3MTG;
import p000.fYtANAXOh;
import p000.iCCvwEy;
import p000.mm4JTE;
import p000.ocRHAsFW;
import p000.u4mgNn;
import p000.xd5R7wH;

/* JADX INFO: loaded from: classes2.dex */
public final class CalculatorOptionsProto {

    /* JADX INFO: renamed from: com.google.mediapipe.proto.CalculatorOptionsProto$1 */
    public static /* synthetic */ class C01341 {

        /* JADX INFO: renamed from: $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke */
        static final /* synthetic */ int[] f25xa1df5c61;

        static {
            int[] iArr = new int[mm4JTE.values().length];
            f25xa1df5c61 = iArr;
            try {
                iArr[3] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f25xa1df5c61[4] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f25xa1df5c61[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f25xa1df5c61[5] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f25xa1df5c61[6] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f25xa1df5c61[0] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f25xa1df5c61[1] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public interface CalculatorOptionsOrBuilder extends ocRHAsFW {
        @Override // p000.ocRHAsFW
        /* synthetic */ fYtANAXOh getDefaultInstanceForType();

        /* synthetic */ Object getExtension(PckWl pckWl);

        /* synthetic */ Object getExtension(PckWl pckWl, int i);

        /* synthetic */ int getExtensionCount(PckWl pckWl);

        @Deprecated
        boolean getMergeFields();

        /* synthetic */ boolean hasExtension(PckWl pckWl);

        @Deprecated
        boolean hasMergeFields();

        @Override // p000.ocRHAsFW
        /* synthetic */ boolean isInitialized();
    }

    private CalculatorOptionsProto() {
    }

    public static void registerAllExtensions(MKhzAcm mKhzAcm) {
    }

    public static final class CalculatorOptions extends Suki_32756f implements CalculatorOptionsOrBuilder {
        private static final CalculatorOptions DEFAULT_INSTANCE;
        public static final int MERGE_FIELDS_FIELD_NUMBER = 1;
        private static volatile JXUfVj PARSER;
        private int bitField0_;
        private byte memoizedIsInitialized = 2;
        private boolean mergeFields_;

        static {
            CalculatorOptions calculatorOptions = new CalculatorOptions();
            DEFAULT_INSTANCE = calculatorOptions;
            V1u4irID.registerDefaultInstance(CalculatorOptions.class, calculatorOptions);
        }

        private CalculatorOptions() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMergeFields() {
            this.bitField0_ &= -2;
            this.mergeFields_ = false;
        }

        public static CalculatorOptions getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static CalculatorOptions parseDelimitedFrom(InputStream inputStream) {
            return (CalculatorOptions) V1u4irID.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static CalculatorOptions parseFrom(ByteBuffer byteBuffer) {
            return (CalculatorOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static JXUfVj parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMergeFields(boolean z) {
            this.bitField0_ |= 1;
            this.mergeFields_ = z;
        }

        @Override // com.google.protobuf.V1u4irID
        public final Object dynamicMethod(mm4JTE mm4jte, Object obj, Object obj2) {
            JXUfVj u4mgnn;
            C01341 c01341 = null;
            switch (mm4jte.ordinal()) {
                case 0:
                    return Byte.valueOf(this.memoizedIsInitialized);
                case 1:
                    this.memoizedIsInitialized = (byte) (obj == null ? 0 : 1);
                    return null;
                case 2:
                    return V1u4irID.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001痼Ⅸu0000", new Object[]{"bitField0_", "mergeFields_"});
                case 3:
                    return new CalculatorOptions();
                case 4:
                    return new Builder(c01341);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    JXUfVj jXUfVj = PARSER;
                    if (jXUfVj != null) {
                        return jXUfVj;
                    }
                    synchronized (CalculatorOptions.class) {
                        try {
                            u4mgnn = PARSER;
                            if (u4mgnn == null) {
                                u4mgnn = new u4mgNn(DEFAULT_INSTANCE);
                                PARSER = u4mgnn;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    return u4mgnn;
                default:
                    xd5R7wH.whjgU();
                    return null;
            }
        }

        @Override // com.google.protobuf.V1u4irID, p000.ocRHAsFW
        public /* bridge */ /* synthetic */ fYtANAXOh getDefaultInstanceForType() {
            return getDefaultInstanceForType();
        }

        @Override // com.google.mediapipe.proto.CalculatorOptionsProto.CalculatorOptionsOrBuilder
        @Deprecated
        public boolean getMergeFields() {
            return this.mergeFields_;
        }

        @Override // com.google.mediapipe.proto.CalculatorOptionsProto.CalculatorOptionsOrBuilder
        @Deprecated
        public boolean hasMergeFields() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.protobuf.V1u4irID, p000.fYtANAXOh
        public /* bridge */ /* synthetic */ iCCvwEy newBuilderForType() {
            return newBuilderForType();
        }

        @Override // com.google.protobuf.V1u4irID, p000.fYtANAXOh
        public /* bridge */ /* synthetic */ iCCvwEy toBuilder() {
            return toBuilder();
        }

        public static final class Builder extends Suki_930144 implements CalculatorOptionsOrBuilder {
            private Builder() {
                super(CalculatorOptions.DEFAULT_INSTANCE);
            }

            @Override // p000.G07r1S, p000.iCCvwEy
            public /* bridge */ /* synthetic */ fYtANAXOh build() {
                return build();
            }

            @Override // p000.G07r1S, p000.iCCvwEy
            public /* bridge */ /* synthetic */ fYtANAXOh buildPartial() {
                return buildPartial();
            }

            public /* bridge */ /* synthetic */ iCCvwEy clear() {
                return clear();
            }

            @Deprecated
            public Builder clearMergeFields() {
                copyOnWrite();
                ((CalculatorOptions) this.instance).clearMergeFields();
                return this;
            }

            @Override // p000.G07r1S
            /* JADX INFO: renamed from: clone */
            public /* bridge */ /* synthetic */ Pya3MTG mo90clone() {
                return super.mo90clone();
            }

            @Override // p000.G07r1S, p000.ocRHAsFW
            public /* bridge */ /* synthetic */ fYtANAXOh getDefaultInstanceForType() {
                return super.getDefaultInstanceForType();
            }

            @Override // com.google.mediapipe.proto.CalculatorOptionsProto.CalculatorOptionsOrBuilder
            @Deprecated
            public boolean getMergeFields() {
                return ((CalculatorOptions) this.instance).getMergeFields();
            }

            @Override // com.google.mediapipe.proto.CalculatorOptionsProto.CalculatorOptionsOrBuilder
            @Deprecated
            public boolean hasMergeFields() {
                return ((CalculatorOptions) this.instance).hasMergeFields();
            }

            @Override // p000.G07r1S, p000.Pya3MTG
            public /* bridge */ /* synthetic */ Pya3MTG internalMergeFrom(K6SP5uRv k6SP5uRv) {
                return super.internalMergeFrom((V1u4irID) k6SP5uRv);
            }

            @Override // p000.G07r1S, p000.Pya3MTG, p000.iCCvwEy
            public /* bridge */ /* synthetic */ Pya3MTG mergeFrom(KZyfnzK kZyfnzK, MKhzAcm mKhzAcm) {
                return super.mergeFrom(kZyfnzK, mKhzAcm);
            }

            @Deprecated
            public Builder setMergeFields(boolean z) {
                copyOnWrite();
                ((CalculatorOptions) this.instance).setMergeFields(z);
                return this;
            }

            @Override // p000.G07r1S, p000.iCCvwEy
            public /* bridge */ /* synthetic */ V1u4irID buildPartial() {
                return buildPartial();
            }

            @Override // p000.G07r1S
            /* JADX INFO: renamed from: clone */
            public /* bridge */ /* synthetic */ iCCvwEy mo90clone() {
                return super.mo90clone();
            }

            @Override // p000.G07r1S, p000.Pya3MTG
            public /* bridge */ /* synthetic */ Pya3MTG mergeFrom(byte[] bArr, int i, int i2) {
                return super.mergeFrom(bArr, i, i2);
            }

            @Override // p000.G07r1S
            /* JADX INFO: renamed from: clone */
            public /* bridge */ /* synthetic */ Object mo90clone() {
                return super.mo90clone();
            }

            @Override // p000.G07r1S, p000.Pya3MTG
            public /* bridge */ /* synthetic */ Pya3MTG mergeFrom(byte[] bArr, int i, int i2, MKhzAcm mKhzAcm) {
                return super.mergeFrom(bArr, i, i2, mKhzAcm);
            }

            public /* bridge */ /* synthetic */ iCCvwEy mergeFrom(OHcOk oHcOk) {
                return super.mergeFrom(oHcOk);
            }

            public /* synthetic */ Builder(C01341 c01341) {
                this();
            }

            @Override // p000.Pya3MTG, p000.iCCvwEy
            public /* bridge */ /* synthetic */ iCCvwEy mergeFrom(OHcOk oHcOk, MKhzAcm mKhzAcm) {
                return super.mergeFrom(oHcOk, mKhzAcm);
            }

            public /* bridge */ /* synthetic */ iCCvwEy mergeFrom(KZyfnzK kZyfnzK) {
                return super.mergeFrom(kZyfnzK);
            }

            @Override // p000.G07r1S, p000.iCCvwEy
            public /* bridge */ /* synthetic */ iCCvwEy mergeFrom(KZyfnzK kZyfnzK, MKhzAcm mKhzAcm) {
                return super.mergeFrom(kZyfnzK, mKhzAcm);
            }

            @Override // p000.Pya3MTG, p000.iCCvwEy
            public /* bridge */ /* synthetic */ iCCvwEy mergeFrom(fYtANAXOh fytanaxoh) {
                return super.mergeFrom(fytanaxoh);
            }

            public /* bridge */ /* synthetic */ iCCvwEy mergeFrom(InputStream inputStream) {
                return super.mergeFrom(inputStream);
            }

            public /* bridge */ /* synthetic */ iCCvwEy mergeFrom(InputStream inputStream, MKhzAcm mKhzAcm) {
                return super.mergeFrom(inputStream, mKhzAcm);
            }

            public /* bridge */ /* synthetic */ iCCvwEy mergeFrom(byte[] bArr) {
                return super.mergeFrom(bArr);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: collision with other method in class */
            public /* bridge */ /* synthetic */ iCCvwEy m173mergeFrom(byte[] bArr, int i, int i2) {
                return super.mergeFrom(bArr, i, i2);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: collision with other method in class */
            public /* bridge */ /* synthetic */ iCCvwEy m174mergeFrom(byte[] bArr, int i, int i2, MKhzAcm mKhzAcm) {
                return super.mergeFrom(bArr, i, i2, mKhzAcm);
            }

            public /* bridge */ /* synthetic */ iCCvwEy mergeFrom(byte[] bArr, MKhzAcm mKhzAcm) {
                return super.mergeFrom(bArr, mKhzAcm);
            }
        }

        public static Builder newBuilder(CalculatorOptions calculatorOptions) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(calculatorOptions);
        }

        public static CalculatorOptions parseDelimitedFrom(InputStream inputStream, MKhzAcm mKhzAcm) {
            return (CalculatorOptions) V1u4irID.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, mKhzAcm);
        }

        public static CalculatorOptions parseFrom(ByteBuffer byteBuffer, MKhzAcm mKhzAcm) {
            return (CalculatorOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, byteBuffer, mKhzAcm);
        }

        public static CalculatorOptions parseFrom(OHcOk oHcOk) {
            return (CalculatorOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, oHcOk);
        }

        public static CalculatorOptions parseFrom(OHcOk oHcOk, MKhzAcm mKhzAcm) {
            return (CalculatorOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, oHcOk, mKhzAcm);
        }

        public static CalculatorOptions parseFrom(byte[] bArr) {
            return (CalculatorOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static CalculatorOptions parseFrom(byte[] bArr, MKhzAcm mKhzAcm) {
            return (CalculatorOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, bArr, mKhzAcm);
        }

        public static CalculatorOptions parseFrom(InputStream inputStream) {
            return (CalculatorOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static CalculatorOptions parseFrom(InputStream inputStream, MKhzAcm mKhzAcm) {
            return (CalculatorOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, inputStream, mKhzAcm);
        }

        public static CalculatorOptions parseFrom(KZyfnzK kZyfnzK) {
            return (CalculatorOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, kZyfnzK);
        }

        public static CalculatorOptions parseFrom(KZyfnzK kZyfnzK, MKhzAcm mKhzAcm) {
            return (CalculatorOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, kZyfnzK, mKhzAcm);
        }
    }
}
