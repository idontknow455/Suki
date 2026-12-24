package com.google.mediapipe.tasks.vision.imagesegmenter.proto;

import com.google.protobuf.V1u4irID;
import java.io.InputStream;
import java.nio.ByteBuffer;
import p000.G07r1S;
import p000.GfFprWvyJ;
import p000.JXUfVj;
import p000.K6SP5uRv;
import p000.KKZpE3;
import p000.KZyfnzK;
import p000.MKhzAcm;
import p000.OHcOk;
import p000.Pya3MTG;
import p000.fYtANAXOh;
import p000.iCCvwEy;
import p000.mm4JTE;
import p000.ocRHAsFW;
import p000.sBfYaYQtX;
import p000.u4mgNn;
import p000.xd5R7wH;

/* JADX INFO: loaded from: classes2.dex */
public final class SegmenterOptionsProto {

    /* JADX INFO: renamed from: com.google.mediapipe.tasks.vision.imagesegmenter.proto.SegmenterOptionsProto$1 */
    public static /* synthetic */ class C02171 {

        /* JADX INFO: renamed from: $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke */
        static final /* synthetic */ int[] f76xa1df5c61;

        static {
            int[] iArr = new int[mm4JTE.values().length];
            f76xa1df5c61 = iArr;
            try {
                iArr[3] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f76xa1df5c61[4] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f76xa1df5c61[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f76xa1df5c61[5] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f76xa1df5c61[6] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f76xa1df5c61[0] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f76xa1df5c61[1] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public interface SegmenterOptionsOrBuilder extends ocRHAsFW {
        SegmenterOptions.Activation getActivation();

        @Override // p000.ocRHAsFW
        /* synthetic */ fYtANAXOh getDefaultInstanceForType();

        @Deprecated
        SegmenterOptions.OutputType getOutputType();

        boolean hasActivation();

        @Deprecated
        boolean hasOutputType();

        @Override // p000.ocRHAsFW
        /* synthetic */ boolean isInitialized();
    }

    private SegmenterOptionsProto() {
    }

    public static void registerAllExtensions(MKhzAcm mKhzAcm) {
    }

    public static final class SegmenterOptions extends V1u4irID implements SegmenterOptionsOrBuilder {
        public static final int ACTIVATION_FIELD_NUMBER = 2;
        private static final SegmenterOptions DEFAULT_INSTANCE;
        public static final int OUTPUT_TYPE_FIELD_NUMBER = 1;
        private static volatile JXUfVj PARSER;
        private int activation_;
        private int bitField0_;
        private int outputType_;

        static {
            SegmenterOptions segmenterOptions = new SegmenterOptions();
            DEFAULT_INSTANCE = segmenterOptions;
            V1u4irID.registerDefaultInstance(SegmenterOptions.class, segmenterOptions);
        }

        private SegmenterOptions() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearActivation() {
            this.bitField0_ &= -3;
            this.activation_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOutputType() {
            this.bitField0_ &= -2;
            this.outputType_ = 0;
        }

        public static SegmenterOptions getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static SegmenterOptions parseDelimitedFrom(InputStream inputStream) {
            return (SegmenterOptions) V1u4irID.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SegmenterOptions parseFrom(ByteBuffer byteBuffer) {
            return (SegmenterOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static JXUfVj parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setActivation(Activation activation) {
            this.activation_ = activation.getNumber();
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOutputType(OutputType outputType) {
            this.outputType_ = outputType.getNumber();
            this.bitField0_ |= 1;
        }

        @Override // com.google.protobuf.V1u4irID
        public final Object dynamicMethod(mm4JTE mm4jte, Object obj, Object obj2) {
            JXUfVj u4mgnn;
            int iOrdinal = mm4jte.ordinal();
            C02171 c02171 = null;
            switch (iOrdinal) {
                case 0:
                    return (byte) 1;
                case 1:
                    return null;
                case 2:
                    return V1u4irID.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"bitField0_", "outputType_", OutputType.internalGetVerifier(), "activation_", Activation.internalGetVerifier()});
                case 3:
                    return new SegmenterOptions();
                case 4:
                    return new Builder(c02171);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    JXUfVj jXUfVj = PARSER;
                    if (jXUfVj != null) {
                        return jXUfVj;
                    }
                    synchronized (SegmenterOptions.class) {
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

        @Override // com.google.mediapipe.tasks.vision.imagesegmenter.proto.SegmenterOptionsProto.SegmenterOptionsOrBuilder
        public Activation getActivation() {
            Activation activationForNumber = Activation.forNumber(this.activation_);
            return activationForNumber == null ? Activation.NONE : activationForNumber;
        }

        @Override // com.google.protobuf.V1u4irID, p000.ocRHAsFW
        public /* bridge */ /* synthetic */ fYtANAXOh getDefaultInstanceForType() {
            return getDefaultInstanceForType();
        }

        @Override // com.google.mediapipe.tasks.vision.imagesegmenter.proto.SegmenterOptionsProto.SegmenterOptionsOrBuilder
        @Deprecated
        public OutputType getOutputType() {
            OutputType outputTypeForNumber = OutputType.forNumber(this.outputType_);
            return outputTypeForNumber == null ? OutputType.UNSPECIFIED : outputTypeForNumber;
        }

        @Override // com.google.mediapipe.tasks.vision.imagesegmenter.proto.SegmenterOptionsProto.SegmenterOptionsOrBuilder
        public boolean hasActivation() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.mediapipe.tasks.vision.imagesegmenter.proto.SegmenterOptionsProto.SegmenterOptionsOrBuilder
        @Deprecated
        public boolean hasOutputType() {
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

        public static final class Builder extends G07r1S implements SegmenterOptionsOrBuilder {
            private Builder() {
                super(SegmenterOptions.DEFAULT_INSTANCE);
            }

            @Override // p000.G07r1S, p000.iCCvwEy
            public /* bridge */ /* synthetic */ fYtANAXOh build() {
                return build();
            }

            @Override // p000.G07r1S, p000.iCCvwEy
            public /* bridge */ /* synthetic */ fYtANAXOh buildPartial() {
                return super.buildPartial();
            }

            public /* bridge */ /* synthetic */ iCCvwEy clear() {
                return clear();
            }

            public Builder clearActivation() {
                copyOnWrite();
                ((SegmenterOptions) this.instance).clearActivation();
                return this;
            }

            @Deprecated
            public Builder clearOutputType() {
                copyOnWrite();
                ((SegmenterOptions) this.instance).clearOutputType();
                return this;
            }

            @Override // p000.G07r1S
            /* JADX INFO: renamed from: clone */
            public /* bridge */ /* synthetic */ Pya3MTG mo90clone() {
                return super.mo90clone();
            }

            @Override // com.google.mediapipe.tasks.vision.imagesegmenter.proto.SegmenterOptionsProto.SegmenterOptionsOrBuilder
            public Activation getActivation() {
                return ((SegmenterOptions) this.instance).getActivation();
            }

            @Override // p000.G07r1S, p000.ocRHAsFW
            public /* bridge */ /* synthetic */ fYtANAXOh getDefaultInstanceForType() {
                return super.getDefaultInstanceForType();
            }

            @Override // com.google.mediapipe.tasks.vision.imagesegmenter.proto.SegmenterOptionsProto.SegmenterOptionsOrBuilder
            @Deprecated
            public OutputType getOutputType() {
                return ((SegmenterOptions) this.instance).getOutputType();
            }

            @Override // com.google.mediapipe.tasks.vision.imagesegmenter.proto.SegmenterOptionsProto.SegmenterOptionsOrBuilder
            public boolean hasActivation() {
                return ((SegmenterOptions) this.instance).hasActivation();
            }

            @Override // com.google.mediapipe.tasks.vision.imagesegmenter.proto.SegmenterOptionsProto.SegmenterOptionsOrBuilder
            @Deprecated
            public boolean hasOutputType() {
                return ((SegmenterOptions) this.instance).hasOutputType();
            }

            @Override // p000.G07r1S, p000.Pya3MTG
            public /* bridge */ /* synthetic */ Pya3MTG internalMergeFrom(K6SP5uRv k6SP5uRv) {
                return super.internalMergeFrom((V1u4irID) k6SP5uRv);
            }

            @Override // p000.G07r1S, p000.Pya3MTG, p000.iCCvwEy
            public /* bridge */ /* synthetic */ Pya3MTG mergeFrom(KZyfnzK kZyfnzK, MKhzAcm mKhzAcm) {
                return super.mergeFrom(kZyfnzK, mKhzAcm);
            }

            public Builder setActivation(Activation activation) {
                copyOnWrite();
                ((SegmenterOptions) this.instance).setActivation(activation);
                return this;
            }

            @Deprecated
            public Builder setOutputType(OutputType outputType) {
                copyOnWrite();
                ((SegmenterOptions) this.instance).setOutputType(outputType);
                return this;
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

            public /* synthetic */ Builder(C02171 c02171) {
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
            public /* bridge */ /* synthetic */ iCCvwEy m319mergeFrom(byte[] bArr, int i, int i2) {
                return super.mergeFrom(bArr, i, i2);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: collision with other method in class */
            public /* bridge */ /* synthetic */ iCCvwEy m320mergeFrom(byte[] bArr, int i, int i2, MKhzAcm mKhzAcm) {
                return super.mergeFrom(bArr, i, i2, mKhzAcm);
            }

            public /* bridge */ /* synthetic */ iCCvwEy mergeFrom(byte[] bArr, MKhzAcm mKhzAcm) {
                return super.mergeFrom(bArr, mKhzAcm);
            }
        }

        public enum Activation implements sBfYaYQtX {
            NONE(0),
            SIGMOID(1),
            SOFTMAX(2);

            public static final int NONE_VALUE = 0;
            public static final int SIGMOID_VALUE = 1;
            public static final int SOFTMAX_VALUE = 2;
            private static final GfFprWvyJ internalValueMap = new GfFprWvyJ() { // from class: com.google.mediapipe.tasks.vision.imagesegmenter.proto.SegmenterOptionsProto.SegmenterOptions.Activation.1
                @Override // p000.GfFprWvyJ
                public Activation findValueByNumber(int i) {
                    return Activation.forNumber(i);
                }
            };
            private final int value;

            public static final class ActivationVerifier implements KKZpE3 {
                static final KKZpE3 INSTANCE = new ActivationVerifier();

                private ActivationVerifier() {
                }

                @Override // p000.KKZpE3
                public boolean isInRange(int i) {
                    return Activation.forNumber(i) != null;
                }
            }

            Activation(int i) {
                this.value = i;
            }

            public static Activation forNumber(int i) {
                if (i == 0) {
                    return NONE;
                }
                if (i == 1) {
                    return SIGMOID;
                }
                if (i != 2) {
                    return null;
                }
                return SOFTMAX;
            }

            public static GfFprWvyJ internalGetValueMap() {
                return internalValueMap;
            }

            public static KKZpE3 internalGetVerifier() {
                return ActivationVerifier.INSTANCE;
            }

            @Override // p000.sBfYaYQtX
            public final int getNumber() {
                return this.value;
            }

            @Deprecated
            public static Activation valueOf(int i) {
                return forNumber(i);
            }
        }

        public enum OutputType implements sBfYaYQtX {
            UNSPECIFIED(0),
            CATEGORY_MASK(1),
            CONFIDENCE_MASK(2);

            public static final int CATEGORY_MASK_VALUE = 1;
            public static final int CONFIDENCE_MASK_VALUE = 2;
            public static final int UNSPECIFIED_VALUE = 0;
            private static final GfFprWvyJ internalValueMap = new GfFprWvyJ() { // from class: com.google.mediapipe.tasks.vision.imagesegmenter.proto.SegmenterOptionsProto.SegmenterOptions.OutputType.1
                @Override // p000.GfFprWvyJ
                public OutputType findValueByNumber(int i) {
                    return OutputType.forNumber(i);
                }
            };
            private final int value;

            public static final class OutputTypeVerifier implements KKZpE3 {
                static final KKZpE3 INSTANCE = new OutputTypeVerifier();

                private OutputTypeVerifier() {
                }

                @Override // p000.KKZpE3
                public boolean isInRange(int i) {
                    return OutputType.forNumber(i) != null;
                }
            }

            OutputType(int i) {
                this.value = i;
            }

            public static OutputType forNumber(int i) {
                if (i == 0) {
                    return UNSPECIFIED;
                }
                if (i == 1) {
                    return CATEGORY_MASK;
                }
                if (i != 2) {
                    return null;
                }
                return CONFIDENCE_MASK;
            }

            public static GfFprWvyJ internalGetValueMap() {
                return internalValueMap;
            }

            public static KKZpE3 internalGetVerifier() {
                return OutputTypeVerifier.INSTANCE;
            }

            @Override // p000.sBfYaYQtX
            public final int getNumber() {
                return this.value;
            }

            @Deprecated
            public static OutputType valueOf(int i) {
                return forNumber(i);
            }
        }

        public static Builder newBuilder(SegmenterOptions segmenterOptions) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(segmenterOptions);
        }

        public static SegmenterOptions parseDelimitedFrom(InputStream inputStream, MKhzAcm mKhzAcm) {
            return (SegmenterOptions) V1u4irID.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, mKhzAcm);
        }

        public static SegmenterOptions parseFrom(ByteBuffer byteBuffer, MKhzAcm mKhzAcm) {
            return (SegmenterOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, byteBuffer, mKhzAcm);
        }

        public static SegmenterOptions parseFrom(OHcOk oHcOk) {
            return (SegmenterOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, oHcOk);
        }

        public static SegmenterOptions parseFrom(OHcOk oHcOk, MKhzAcm mKhzAcm) {
            return (SegmenterOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, oHcOk, mKhzAcm);
        }

        public static SegmenterOptions parseFrom(byte[] bArr) {
            return (SegmenterOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static SegmenterOptions parseFrom(byte[] bArr, MKhzAcm mKhzAcm) {
            return (SegmenterOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, bArr, mKhzAcm);
        }

        public static SegmenterOptions parseFrom(InputStream inputStream) {
            return (SegmenterOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SegmenterOptions parseFrom(InputStream inputStream, MKhzAcm mKhzAcm) {
            return (SegmenterOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, inputStream, mKhzAcm);
        }

        public static SegmenterOptions parseFrom(KZyfnzK kZyfnzK) {
            return (SegmenterOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, kZyfnzK);
        }

        public static SegmenterOptions parseFrom(KZyfnzK kZyfnzK, MKhzAcm mKhzAcm) {
            return (SegmenterOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, kZyfnzK, mKhzAcm);
        }
    }
}
