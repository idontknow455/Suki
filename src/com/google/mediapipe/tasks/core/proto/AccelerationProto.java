package com.google.mediapipe.tasks.core.proto;

import com.google.mediapipe.calculator.proto.InferenceCalculatorProto;
import com.google.protobuf.V1u4irID;
import java.io.InputStream;
import java.nio.ByteBuffer;
import p000.G07r1S;
import p000.JXUfVj;
import p000.K6SP5uRv;
import p000.KZyfnzK;
import p000.MKhzAcm;
import p000.OHcOk;
import p000.Pya3MTG;
import p000.fYtANAXOh;
import p000.iCCvwEy;
import p000.mm4JTE;
import p000.ocRHAsFW;
import p000.u4mgNn;
import p000.xd5R7wH;

/* JADX INFO: loaded from: classes2.dex */
public final class AccelerationProto {

    /* JADX INFO: renamed from: com.google.mediapipe.tasks.core.proto.AccelerationProto$1 */
    public static /* synthetic */ class C01681 {

        /* JADX INFO: renamed from: $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke */
        static final /* synthetic */ int[] f48xa1df5c61;

        static {
            int[] iArr = new int[mm4JTE.values().length];
            f48xa1df5c61 = iArr;
            try {
                iArr[3] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f48xa1df5c61[4] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f48xa1df5c61[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f48xa1df5c61[5] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f48xa1df5c61[6] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f48xa1df5c61[0] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f48xa1df5c61[1] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public interface AccelerationOrBuilder extends ocRHAsFW {
        @Override // p000.ocRHAsFW
        /* synthetic */ fYtANAXOh getDefaultInstanceForType();

        Acceleration.DelegateCase getDelegateCase();

        InferenceCalculatorProto.InferenceCalculatorOptions.Delegate.Gpu getGpu();

        InferenceCalculatorProto.InferenceCalculatorOptions.Delegate.Nnapi getNnapi();

        InferenceCalculatorProto.InferenceCalculatorOptions.Delegate.TfLite getTflite();

        InferenceCalculatorProto.InferenceCalculatorOptions.Delegate.Xnnpack getXnnpack();

        boolean hasGpu();

        boolean hasNnapi();

        boolean hasTflite();

        boolean hasXnnpack();

        @Override // p000.ocRHAsFW
        /* synthetic */ boolean isInitialized();
    }

    private AccelerationProto() {
    }

    public static void registerAllExtensions(MKhzAcm mKhzAcm) {
    }

    public static final class Acceleration extends V1u4irID implements AccelerationOrBuilder {
        private static final Acceleration DEFAULT_INSTANCE;
        public static final int GPU_FIELD_NUMBER = 2;
        public static final int NNAPI_FIELD_NUMBER = 5;
        private static volatile JXUfVj PARSER = null;
        public static final int TFLITE_FIELD_NUMBER = 4;
        public static final int XNNPACK_FIELD_NUMBER = 1;
        private int delegateCase_ = 0;
        private Object delegate_;

        static {
            Acceleration acceleration = new Acceleration();
            DEFAULT_INSTANCE = acceleration;
            V1u4irID.registerDefaultInstance(Acceleration.class, acceleration);
        }

        private Acceleration() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDelegate() {
            this.delegateCase_ = 0;
            this.delegate_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearGpu() {
            if (this.delegateCase_ == 2) {
                this.delegateCase_ = 0;
                this.delegate_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearNnapi() {
            if (this.delegateCase_ == 5) {
                this.delegateCase_ = 0;
                this.delegate_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTflite() {
            if (this.delegateCase_ == 4) {
                this.delegateCase_ = 0;
                this.delegate_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearXnnpack() {
            if (this.delegateCase_ == 1) {
                this.delegateCase_ = 0;
                this.delegate_ = null;
            }
        }

        public static Acceleration getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeGpu(InferenceCalculatorProto.InferenceCalculatorOptions.Delegate.Gpu gpu) {
            gpu.getClass();
            if (this.delegateCase_ != 2 || this.delegate_ == InferenceCalculatorProto.InferenceCalculatorOptions.Delegate.Gpu.getDefaultInstance()) {
                this.delegate_ = gpu;
            } else {
                this.delegate_ = ((InferenceCalculatorProto.InferenceCalculatorOptions.Delegate.Gpu.Builder) InferenceCalculatorProto.InferenceCalculatorOptions.Delegate.Gpu.newBuilder((InferenceCalculatorProto.InferenceCalculatorOptions.Delegate.Gpu) this.delegate_).mergeFrom((V1u4irID) gpu)).buildPartial();
            }
            this.delegateCase_ = 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeNnapi(InferenceCalculatorProto.InferenceCalculatorOptions.Delegate.Nnapi nnapi) {
            nnapi.getClass();
            if (this.delegateCase_ != 5 || this.delegate_ == InferenceCalculatorProto.InferenceCalculatorOptions.Delegate.Nnapi.getDefaultInstance()) {
                this.delegate_ = nnapi;
            } else {
                this.delegate_ = ((InferenceCalculatorProto.InferenceCalculatorOptions.Delegate.Nnapi.Builder) InferenceCalculatorProto.InferenceCalculatorOptions.Delegate.Nnapi.newBuilder((InferenceCalculatorProto.InferenceCalculatorOptions.Delegate.Nnapi) this.delegate_).mergeFrom((V1u4irID) nnapi)).buildPartial();
            }
            this.delegateCase_ = 5;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeTflite(InferenceCalculatorProto.InferenceCalculatorOptions.Delegate.TfLite tfLite) {
            tfLite.getClass();
            if (this.delegateCase_ != 4 || this.delegate_ == InferenceCalculatorProto.InferenceCalculatorOptions.Delegate.TfLite.getDefaultInstance()) {
                this.delegate_ = tfLite;
            } else {
                this.delegate_ = ((InferenceCalculatorProto.InferenceCalculatorOptions.Delegate.TfLite.Builder) InferenceCalculatorProto.InferenceCalculatorOptions.Delegate.TfLite.newBuilder((InferenceCalculatorProto.InferenceCalculatorOptions.Delegate.TfLite) this.delegate_).mergeFrom((V1u4irID) tfLite)).buildPartial();
            }
            this.delegateCase_ = 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeXnnpack(InferenceCalculatorProto.InferenceCalculatorOptions.Delegate.Xnnpack xnnpack) {
            xnnpack.getClass();
            if (this.delegateCase_ != 1 || this.delegate_ == InferenceCalculatorProto.InferenceCalculatorOptions.Delegate.Xnnpack.getDefaultInstance()) {
                this.delegate_ = xnnpack;
            } else {
                this.delegate_ = ((InferenceCalculatorProto.InferenceCalculatorOptions.Delegate.Xnnpack.Builder) InferenceCalculatorProto.InferenceCalculatorOptions.Delegate.Xnnpack.newBuilder((InferenceCalculatorProto.InferenceCalculatorOptions.Delegate.Xnnpack) this.delegate_).mergeFrom((V1u4irID) xnnpack)).buildPartial();
            }
            this.delegateCase_ = 1;
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static Acceleration parseDelimitedFrom(InputStream inputStream) {
            return (Acceleration) V1u4irID.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Acceleration parseFrom(ByteBuffer byteBuffer) {
            return (Acceleration) V1u4irID.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static JXUfVj parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setGpu(InferenceCalculatorProto.InferenceCalculatorOptions.Delegate.Gpu gpu) {
            gpu.getClass();
            this.delegate_ = gpu;
            this.delegateCase_ = 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setNnapi(InferenceCalculatorProto.InferenceCalculatorOptions.Delegate.Nnapi nnapi) {
            nnapi.getClass();
            this.delegate_ = nnapi;
            this.delegateCase_ = 5;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTflite(InferenceCalculatorProto.InferenceCalculatorOptions.Delegate.TfLite tfLite) {
            tfLite.getClass();
            this.delegate_ = tfLite;
            this.delegateCase_ = 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setXnnpack(InferenceCalculatorProto.InferenceCalculatorOptions.Delegate.Xnnpack xnnpack) {
            xnnpack.getClass();
            this.delegate_ = xnnpack;
            this.delegateCase_ = 1;
        }

        @Override // com.google.protobuf.V1u4irID
        public final Object dynamicMethod(mm4JTE mm4jte, Object obj, Object obj2) {
            JXUfVj u4mgnn;
            int iOrdinal = mm4jte.ordinal();
            C01681 c01681 = null;
            switch (iOrdinal) {
                case 0:
                    return (byte) 1;
                case 1:
                    return null;
                case 2:
                    return V1u4irID.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0004\u0001\u0000\u0001\u0005\u0004\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0004<\u0000\u0005<\u0000", new Object[]{"delegate_", "delegateCase_", InferenceCalculatorProto.InferenceCalculatorOptions.Delegate.Xnnpack.class, InferenceCalculatorProto.InferenceCalculatorOptions.Delegate.Gpu.class, InferenceCalculatorProto.InferenceCalculatorOptions.Delegate.TfLite.class, InferenceCalculatorProto.InferenceCalculatorOptions.Delegate.Nnapi.class});
                case 3:
                    return new Acceleration();
                case 4:
                    return new Builder(c01681);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    JXUfVj jXUfVj = PARSER;
                    if (jXUfVj != null) {
                        return jXUfVj;
                    }
                    synchronized (Acceleration.class) {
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

        @Override // com.google.mediapipe.tasks.core.proto.AccelerationProto.AccelerationOrBuilder
        public DelegateCase getDelegateCase() {
            return DelegateCase.forNumber(this.delegateCase_);
        }

        @Override // com.google.mediapipe.tasks.core.proto.AccelerationProto.AccelerationOrBuilder
        public InferenceCalculatorProto.InferenceCalculatorOptions.Delegate.Gpu getGpu() {
            return this.delegateCase_ == 2 ? (InferenceCalculatorProto.InferenceCalculatorOptions.Delegate.Gpu) this.delegate_ : InferenceCalculatorProto.InferenceCalculatorOptions.Delegate.Gpu.getDefaultInstance();
        }

        @Override // com.google.mediapipe.tasks.core.proto.AccelerationProto.AccelerationOrBuilder
        public InferenceCalculatorProto.InferenceCalculatorOptions.Delegate.Nnapi getNnapi() {
            return this.delegateCase_ == 5 ? (InferenceCalculatorProto.InferenceCalculatorOptions.Delegate.Nnapi) this.delegate_ : InferenceCalculatorProto.InferenceCalculatorOptions.Delegate.Nnapi.getDefaultInstance();
        }

        @Override // com.google.mediapipe.tasks.core.proto.AccelerationProto.AccelerationOrBuilder
        public InferenceCalculatorProto.InferenceCalculatorOptions.Delegate.TfLite getTflite() {
            return this.delegateCase_ == 4 ? (InferenceCalculatorProto.InferenceCalculatorOptions.Delegate.TfLite) this.delegate_ : InferenceCalculatorProto.InferenceCalculatorOptions.Delegate.TfLite.getDefaultInstance();
        }

        @Override // com.google.mediapipe.tasks.core.proto.AccelerationProto.AccelerationOrBuilder
        public InferenceCalculatorProto.InferenceCalculatorOptions.Delegate.Xnnpack getXnnpack() {
            return this.delegateCase_ == 1 ? (InferenceCalculatorProto.InferenceCalculatorOptions.Delegate.Xnnpack) this.delegate_ : InferenceCalculatorProto.InferenceCalculatorOptions.Delegate.Xnnpack.getDefaultInstance();
        }

        @Override // com.google.mediapipe.tasks.core.proto.AccelerationProto.AccelerationOrBuilder
        public boolean hasGpu() {
            return this.delegateCase_ == 2;
        }

        @Override // com.google.mediapipe.tasks.core.proto.AccelerationProto.AccelerationOrBuilder
        public boolean hasNnapi() {
            return this.delegateCase_ == 5;
        }

        @Override // com.google.mediapipe.tasks.core.proto.AccelerationProto.AccelerationOrBuilder
        public boolean hasTflite() {
            return this.delegateCase_ == 4;
        }

        @Override // com.google.mediapipe.tasks.core.proto.AccelerationProto.AccelerationOrBuilder
        public boolean hasXnnpack() {
            return this.delegateCase_ == 1;
        }

        @Override // com.google.protobuf.V1u4irID, p000.fYtANAXOh
        public /* bridge */ /* synthetic */ iCCvwEy newBuilderForType() {
            return newBuilderForType();
        }

        @Override // com.google.protobuf.V1u4irID, p000.fYtANAXOh
        public /* bridge */ /* synthetic */ iCCvwEy toBuilder() {
            return toBuilder();
        }

        public static final class Builder extends G07r1S implements AccelerationOrBuilder {
            private Builder() {
                super(Acceleration.DEFAULT_INSTANCE);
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

            public Builder clearDelegate() {
                copyOnWrite();
                ((Acceleration) this.instance).clearDelegate();
                return this;
            }

            public Builder clearGpu() {
                copyOnWrite();
                ((Acceleration) this.instance).clearGpu();
                return this;
            }

            public Builder clearNnapi() {
                copyOnWrite();
                ((Acceleration) this.instance).clearNnapi();
                return this;
            }

            public Builder clearTflite() {
                copyOnWrite();
                ((Acceleration) this.instance).clearTflite();
                return this;
            }

            public Builder clearXnnpack() {
                copyOnWrite();
                ((Acceleration) this.instance).clearXnnpack();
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

            @Override // com.google.mediapipe.tasks.core.proto.AccelerationProto.AccelerationOrBuilder
            public DelegateCase getDelegateCase() {
                return ((Acceleration) this.instance).getDelegateCase();
            }

            @Override // com.google.mediapipe.tasks.core.proto.AccelerationProto.AccelerationOrBuilder
            public InferenceCalculatorProto.InferenceCalculatorOptions.Delegate.Gpu getGpu() {
                return ((Acceleration) this.instance).getGpu();
            }

            @Override // com.google.mediapipe.tasks.core.proto.AccelerationProto.AccelerationOrBuilder
            public InferenceCalculatorProto.InferenceCalculatorOptions.Delegate.Nnapi getNnapi() {
                return ((Acceleration) this.instance).getNnapi();
            }

            @Override // com.google.mediapipe.tasks.core.proto.AccelerationProto.AccelerationOrBuilder
            public InferenceCalculatorProto.InferenceCalculatorOptions.Delegate.TfLite getTflite() {
                return ((Acceleration) this.instance).getTflite();
            }

            @Override // com.google.mediapipe.tasks.core.proto.AccelerationProto.AccelerationOrBuilder
            public InferenceCalculatorProto.InferenceCalculatorOptions.Delegate.Xnnpack getXnnpack() {
                return ((Acceleration) this.instance).getXnnpack();
            }

            @Override // com.google.mediapipe.tasks.core.proto.AccelerationProto.AccelerationOrBuilder
            public boolean hasGpu() {
                return ((Acceleration) this.instance).hasGpu();
            }

            @Override // com.google.mediapipe.tasks.core.proto.AccelerationProto.AccelerationOrBuilder
            public boolean hasNnapi() {
                return ((Acceleration) this.instance).hasNnapi();
            }

            @Override // com.google.mediapipe.tasks.core.proto.AccelerationProto.AccelerationOrBuilder
            public boolean hasTflite() {
                return ((Acceleration) this.instance).hasTflite();
            }

            @Override // com.google.mediapipe.tasks.core.proto.AccelerationProto.AccelerationOrBuilder
            public boolean hasXnnpack() {
                return ((Acceleration) this.instance).hasXnnpack();
            }

            @Override // p000.G07r1S, p000.Pya3MTG
            public /* bridge */ /* synthetic */ Pya3MTG internalMergeFrom(K6SP5uRv k6SP5uRv) {
                return super.internalMergeFrom((V1u4irID) k6SP5uRv);
            }

            @Override // p000.G07r1S, p000.Pya3MTG, p000.iCCvwEy
            public /* bridge */ /* synthetic */ Pya3MTG mergeFrom(KZyfnzK kZyfnzK, MKhzAcm mKhzAcm) {
                return super.mergeFrom(kZyfnzK, mKhzAcm);
            }

            public Builder mergeGpu(InferenceCalculatorProto.InferenceCalculatorOptions.Delegate.Gpu gpu) {
                copyOnWrite();
                ((Acceleration) this.instance).mergeGpu(gpu);
                return this;
            }

            public Builder mergeNnapi(InferenceCalculatorProto.InferenceCalculatorOptions.Delegate.Nnapi nnapi) {
                copyOnWrite();
                ((Acceleration) this.instance).mergeNnapi(nnapi);
                return this;
            }

            public Builder mergeTflite(InferenceCalculatorProto.InferenceCalculatorOptions.Delegate.TfLite tfLite) {
                copyOnWrite();
                ((Acceleration) this.instance).mergeTflite(tfLite);
                return this;
            }

            public Builder mergeXnnpack(InferenceCalculatorProto.InferenceCalculatorOptions.Delegate.Xnnpack xnnpack) {
                copyOnWrite();
                ((Acceleration) this.instance).mergeXnnpack(xnnpack);
                return this;
            }

            public Builder setGpu(InferenceCalculatorProto.InferenceCalculatorOptions.Delegate.Gpu.Builder builder) {
                copyOnWrite();
                ((Acceleration) this.instance).setGpu((InferenceCalculatorProto.InferenceCalculatorOptions.Delegate.Gpu) builder.build());
                return this;
            }

            public Builder setNnapi(InferenceCalculatorProto.InferenceCalculatorOptions.Delegate.Nnapi.Builder builder) {
                copyOnWrite();
                ((Acceleration) this.instance).setNnapi((InferenceCalculatorProto.InferenceCalculatorOptions.Delegate.Nnapi) builder.build());
                return this;
            }

            public Builder setTflite(InferenceCalculatorProto.InferenceCalculatorOptions.Delegate.TfLite.Builder builder) {
                copyOnWrite();
                ((Acceleration) this.instance).setTflite((InferenceCalculatorProto.InferenceCalculatorOptions.Delegate.TfLite) builder.build());
                return this;
            }

            public Builder setXnnpack(InferenceCalculatorProto.InferenceCalculatorOptions.Delegate.Xnnpack.Builder builder) {
                copyOnWrite();
                ((Acceleration) this.instance).setXnnpack((InferenceCalculatorProto.InferenceCalculatorOptions.Delegate.Xnnpack) builder.build());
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

            public /* synthetic */ Builder(C01681 c01681) {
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
            public /* bridge */ /* synthetic */ iCCvwEy m253mergeFrom(byte[] bArr, int i, int i2) {
                return super.mergeFrom(bArr, i, i2);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: collision with other method in class */
            public /* bridge */ /* synthetic */ iCCvwEy m254mergeFrom(byte[] bArr, int i, int i2, MKhzAcm mKhzAcm) {
                return super.mergeFrom(bArr, i, i2, mKhzAcm);
            }

            public /* bridge */ /* synthetic */ iCCvwEy mergeFrom(byte[] bArr, MKhzAcm mKhzAcm) {
                return super.mergeFrom(bArr, mKhzAcm);
            }

            public Builder setGpu(InferenceCalculatorProto.InferenceCalculatorOptions.Delegate.Gpu gpu) {
                copyOnWrite();
                ((Acceleration) this.instance).setGpu(gpu);
                return this;
            }

            public Builder setNnapi(InferenceCalculatorProto.InferenceCalculatorOptions.Delegate.Nnapi nnapi) {
                copyOnWrite();
                ((Acceleration) this.instance).setNnapi(nnapi);
                return this;
            }

            public Builder setTflite(InferenceCalculatorProto.InferenceCalculatorOptions.Delegate.TfLite tfLite) {
                copyOnWrite();
                ((Acceleration) this.instance).setTflite(tfLite);
                return this;
            }

            public Builder setXnnpack(InferenceCalculatorProto.InferenceCalculatorOptions.Delegate.Xnnpack xnnpack) {
                copyOnWrite();
                ((Acceleration) this.instance).setXnnpack(xnnpack);
                return this;
            }
        }

        public enum DelegateCase {
            XNNPACK(1),
            GPU(2),
            TFLITE(4),
            NNAPI(5),
            DELEGATE_NOT_SET(0);

            private final int value;

            DelegateCase(int i) {
                this.value = i;
            }

            public static DelegateCase forNumber(int i) {
                if (i == 0) {
                    return DELEGATE_NOT_SET;
                }
                if (i == 1) {
                    return XNNPACK;
                }
                if (i == 2) {
                    return GPU;
                }
                if (i == 4) {
                    return TFLITE;
                }
                if (i != 5) {
                    return null;
                }
                return NNAPI;
            }

            public int getNumber() {
                return this.value;
            }

            @Deprecated
            public static DelegateCase valueOf(int i) {
                return forNumber(i);
            }
        }

        public static Builder newBuilder(Acceleration acceleration) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(acceleration);
        }

        public static Acceleration parseDelimitedFrom(InputStream inputStream, MKhzAcm mKhzAcm) {
            return (Acceleration) V1u4irID.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, mKhzAcm);
        }

        public static Acceleration parseFrom(ByteBuffer byteBuffer, MKhzAcm mKhzAcm) {
            return (Acceleration) V1u4irID.parseFrom(DEFAULT_INSTANCE, byteBuffer, mKhzAcm);
        }

        public static Acceleration parseFrom(OHcOk oHcOk) {
            return (Acceleration) V1u4irID.parseFrom(DEFAULT_INSTANCE, oHcOk);
        }

        public static Acceleration parseFrom(OHcOk oHcOk, MKhzAcm mKhzAcm) {
            return (Acceleration) V1u4irID.parseFrom(DEFAULT_INSTANCE, oHcOk, mKhzAcm);
        }

        public static Acceleration parseFrom(byte[] bArr) {
            return (Acceleration) V1u4irID.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static Acceleration parseFrom(byte[] bArr, MKhzAcm mKhzAcm) {
            return (Acceleration) V1u4irID.parseFrom(DEFAULT_INSTANCE, bArr, mKhzAcm);
        }

        public static Acceleration parseFrom(InputStream inputStream) {
            return (Acceleration) V1u4irID.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Acceleration parseFrom(InputStream inputStream, MKhzAcm mKhzAcm) {
            return (Acceleration) V1u4irID.parseFrom(DEFAULT_INSTANCE, inputStream, mKhzAcm);
        }

        public static Acceleration parseFrom(KZyfnzK kZyfnzK) {
            return (Acceleration) V1u4irID.parseFrom(DEFAULT_INSTANCE, kZyfnzK);
        }

        public static Acceleration parseFrom(KZyfnzK kZyfnzK, MKhzAcm mKhzAcm) {
            return (Acceleration) V1u4irID.parseFrom(DEFAULT_INSTANCE, kZyfnzK, mKhzAcm);
        }
    }
}
