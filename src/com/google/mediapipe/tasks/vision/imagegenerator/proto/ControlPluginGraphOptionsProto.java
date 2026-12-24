package com.google.mediapipe.tasks.vision.imagegenerator.proto;

import com.google.mediapipe.tasks.core.proto.BaseOptionsProto;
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
public final class ControlPluginGraphOptionsProto {

    /* JADX INFO: renamed from: com.google.mediapipe.tasks.vision.imagegenerator.proto.ControlPluginGraphOptionsProto$1 */
    public static /* synthetic */ class C02111 {

        /* JADX INFO: renamed from: $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke */
        static final /* synthetic */ int[] f73xa1df5c61;

        static {
            int[] iArr = new int[mm4JTE.values().length];
            f73xa1df5c61 = iArr;
            try {
                iArr[3] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f73xa1df5c61[4] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f73xa1df5c61[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f73xa1df5c61[5] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f73xa1df5c61[6] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f73xa1df5c61[0] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f73xa1df5c61[1] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public interface ControlPluginGraphOptionsOrBuilder extends ocRHAsFW {
        BaseOptionsProto.BaseOptions getBaseOptions();

        ConditionedImageGraphOptionsProto.ConditionedImageGraphOptions getConditionedImageGraphOptions();

        @Override // p000.ocRHAsFW
        /* synthetic */ fYtANAXOh getDefaultInstanceForType();

        boolean hasBaseOptions();

        boolean hasConditionedImageGraphOptions();

        @Override // p000.ocRHAsFW
        /* synthetic */ boolean isInitialized();
    }

    private ControlPluginGraphOptionsProto() {
    }

    public static void registerAllExtensions(MKhzAcm mKhzAcm) {
    }

    public static final class ControlPluginGraphOptions extends V1u4irID implements ControlPluginGraphOptionsOrBuilder {
        public static final int BASE_OPTIONS_FIELD_NUMBER = 1;
        public static final int CONDITIONED_IMAGE_GRAPH_OPTIONS_FIELD_NUMBER = 2;
        private static final ControlPluginGraphOptions DEFAULT_INSTANCE;
        private static volatile JXUfVj PARSER;
        private BaseOptionsProto.BaseOptions baseOptions_;
        private int bitField0_;
        private ConditionedImageGraphOptionsProto.ConditionedImageGraphOptions conditionedImageGraphOptions_;

        static {
            ControlPluginGraphOptions controlPluginGraphOptions = new ControlPluginGraphOptions();
            DEFAULT_INSTANCE = controlPluginGraphOptions;
            V1u4irID.registerDefaultInstance(ControlPluginGraphOptions.class, controlPluginGraphOptions);
        }

        private ControlPluginGraphOptions() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearBaseOptions() {
            this.baseOptions_ = null;
            this.bitField0_ &= -2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearConditionedImageGraphOptions() {
            this.conditionedImageGraphOptions_ = null;
            this.bitField0_ &= -3;
        }

        public static ControlPluginGraphOptions getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeBaseOptions(BaseOptionsProto.BaseOptions baseOptions) {
            baseOptions.getClass();
            BaseOptionsProto.BaseOptions baseOptions2 = this.baseOptions_;
            if (baseOptions2 == null || baseOptions2 == BaseOptionsProto.BaseOptions.getDefaultInstance()) {
                this.baseOptions_ = baseOptions;
            } else {
                this.baseOptions_ = (BaseOptionsProto.BaseOptions) ((BaseOptionsProto.BaseOptions.Builder) BaseOptionsProto.BaseOptions.newBuilder(this.baseOptions_).mergeFrom((V1u4irID) baseOptions)).buildPartial();
            }
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeConditionedImageGraphOptions(ConditionedImageGraphOptionsProto.ConditionedImageGraphOptions conditionedImageGraphOptions) {
            conditionedImageGraphOptions.getClass();
            ConditionedImageGraphOptionsProto.ConditionedImageGraphOptions conditionedImageGraphOptions2 = this.conditionedImageGraphOptions_;
            if (conditionedImageGraphOptions2 == null || conditionedImageGraphOptions2 == ConditionedImageGraphOptionsProto.ConditionedImageGraphOptions.getDefaultInstance()) {
                this.conditionedImageGraphOptions_ = conditionedImageGraphOptions;
            } else {
                this.conditionedImageGraphOptions_ = (ConditionedImageGraphOptionsProto.ConditionedImageGraphOptions) ((ConditionedImageGraphOptionsProto.ConditionedImageGraphOptions.Builder) ConditionedImageGraphOptionsProto.ConditionedImageGraphOptions.newBuilder(this.conditionedImageGraphOptions_).mergeFrom((V1u4irID) conditionedImageGraphOptions)).buildPartial();
            }
            this.bitField0_ |= 2;
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static ControlPluginGraphOptions parseDelimitedFrom(InputStream inputStream) {
            return (ControlPluginGraphOptions) V1u4irID.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ControlPluginGraphOptions parseFrom(ByteBuffer byteBuffer) {
            return (ControlPluginGraphOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static JXUfVj parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBaseOptions(BaseOptionsProto.BaseOptions baseOptions) {
            baseOptions.getClass();
            this.baseOptions_ = baseOptions;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setConditionedImageGraphOptions(ConditionedImageGraphOptionsProto.ConditionedImageGraphOptions conditionedImageGraphOptions) {
            conditionedImageGraphOptions.getClass();
            this.conditionedImageGraphOptions_ = conditionedImageGraphOptions;
            this.bitField0_ |= 2;
        }

        @Override // com.google.protobuf.V1u4irID
        public final Object dynamicMethod(mm4JTE mm4jte, Object obj, Object obj2) {
            JXUfVj u4mgnn;
            int iOrdinal = mm4jte.ordinal();
            C02111 c02111 = null;
            switch (iOrdinal) {
                case 0:
                    return (byte) 1;
                case 1:
                    return null;
                case 2:
                    return V1u4irID.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"bitField0_", "baseOptions_", "conditionedImageGraphOptions_"});
                case 3:
                    return new ControlPluginGraphOptions();
                case 4:
                    return new Builder(c02111);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    JXUfVj jXUfVj = PARSER;
                    if (jXUfVj != null) {
                        return jXUfVj;
                    }
                    synchronized (ControlPluginGraphOptions.class) {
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

        @Override // com.google.mediapipe.tasks.vision.imagegenerator.proto.ControlPluginGraphOptionsProto.ControlPluginGraphOptionsOrBuilder
        public BaseOptionsProto.BaseOptions getBaseOptions() {
            BaseOptionsProto.BaseOptions baseOptions = this.baseOptions_;
            return baseOptions == null ? BaseOptionsProto.BaseOptions.getDefaultInstance() : baseOptions;
        }

        @Override // com.google.mediapipe.tasks.vision.imagegenerator.proto.ControlPluginGraphOptionsProto.ControlPluginGraphOptionsOrBuilder
        public ConditionedImageGraphOptionsProto.ConditionedImageGraphOptions getConditionedImageGraphOptions() {
            ConditionedImageGraphOptionsProto.ConditionedImageGraphOptions conditionedImageGraphOptions = this.conditionedImageGraphOptions_;
            return conditionedImageGraphOptions == null ? ConditionedImageGraphOptionsProto.ConditionedImageGraphOptions.getDefaultInstance() : conditionedImageGraphOptions;
        }

        @Override // com.google.protobuf.V1u4irID, p000.ocRHAsFW
        public /* bridge */ /* synthetic */ fYtANAXOh getDefaultInstanceForType() {
            return getDefaultInstanceForType();
        }

        @Override // com.google.mediapipe.tasks.vision.imagegenerator.proto.ControlPluginGraphOptionsProto.ControlPluginGraphOptionsOrBuilder
        public boolean hasBaseOptions() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.mediapipe.tasks.vision.imagegenerator.proto.ControlPluginGraphOptionsProto.ControlPluginGraphOptionsOrBuilder
        public boolean hasConditionedImageGraphOptions() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.protobuf.V1u4irID, p000.fYtANAXOh
        public /* bridge */ /* synthetic */ iCCvwEy newBuilderForType() {
            return newBuilderForType();
        }

        @Override // com.google.protobuf.V1u4irID, p000.fYtANAXOh
        public /* bridge */ /* synthetic */ iCCvwEy toBuilder() {
            return toBuilder();
        }

        public static final class Builder extends G07r1S implements ControlPluginGraphOptionsOrBuilder {
            private Builder() {
                super(ControlPluginGraphOptions.DEFAULT_INSTANCE);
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

            public Builder clearBaseOptions() {
                copyOnWrite();
                ((ControlPluginGraphOptions) this.instance).clearBaseOptions();
                return this;
            }

            public Builder clearConditionedImageGraphOptions() {
                copyOnWrite();
                ((ControlPluginGraphOptions) this.instance).clearConditionedImageGraphOptions();
                return this;
            }

            @Override // p000.G07r1S
            /* JADX INFO: renamed from: clone */
            public /* bridge */ /* synthetic */ Pya3MTG mo90clone() {
                return super.mo90clone();
            }

            @Override // com.google.mediapipe.tasks.vision.imagegenerator.proto.ControlPluginGraphOptionsProto.ControlPluginGraphOptionsOrBuilder
            public BaseOptionsProto.BaseOptions getBaseOptions() {
                return ((ControlPluginGraphOptions) this.instance).getBaseOptions();
            }

            @Override // com.google.mediapipe.tasks.vision.imagegenerator.proto.ControlPluginGraphOptionsProto.ControlPluginGraphOptionsOrBuilder
            public ConditionedImageGraphOptionsProto.ConditionedImageGraphOptions getConditionedImageGraphOptions() {
                return ((ControlPluginGraphOptions) this.instance).getConditionedImageGraphOptions();
            }

            @Override // p000.G07r1S, p000.ocRHAsFW
            public /* bridge */ /* synthetic */ fYtANAXOh getDefaultInstanceForType() {
                return super.getDefaultInstanceForType();
            }

            @Override // com.google.mediapipe.tasks.vision.imagegenerator.proto.ControlPluginGraphOptionsProto.ControlPluginGraphOptionsOrBuilder
            public boolean hasBaseOptions() {
                return ((ControlPluginGraphOptions) this.instance).hasBaseOptions();
            }

            @Override // com.google.mediapipe.tasks.vision.imagegenerator.proto.ControlPluginGraphOptionsProto.ControlPluginGraphOptionsOrBuilder
            public boolean hasConditionedImageGraphOptions() {
                return ((ControlPluginGraphOptions) this.instance).hasConditionedImageGraphOptions();
            }

            @Override // p000.G07r1S, p000.Pya3MTG
            public /* bridge */ /* synthetic */ Pya3MTG internalMergeFrom(K6SP5uRv k6SP5uRv) {
                return super.internalMergeFrom((V1u4irID) k6SP5uRv);
            }

            public Builder mergeBaseOptions(BaseOptionsProto.BaseOptions baseOptions) {
                copyOnWrite();
                ((ControlPluginGraphOptions) this.instance).mergeBaseOptions(baseOptions);
                return this;
            }

            public Builder mergeConditionedImageGraphOptions(ConditionedImageGraphOptionsProto.ConditionedImageGraphOptions conditionedImageGraphOptions) {
                copyOnWrite();
                ((ControlPluginGraphOptions) this.instance).mergeConditionedImageGraphOptions(conditionedImageGraphOptions);
                return this;
            }

            @Override // p000.G07r1S, p000.Pya3MTG, p000.iCCvwEy
            public /* bridge */ /* synthetic */ Pya3MTG mergeFrom(KZyfnzK kZyfnzK, MKhzAcm mKhzAcm) {
                return super.mergeFrom(kZyfnzK, mKhzAcm);
            }

            public Builder setBaseOptions(BaseOptionsProto.BaseOptions.Builder builder) {
                copyOnWrite();
                ((ControlPluginGraphOptions) this.instance).setBaseOptions((BaseOptionsProto.BaseOptions) builder.build());
                return this;
            }

            public Builder setConditionedImageGraphOptions(ConditionedImageGraphOptionsProto.ConditionedImageGraphOptions.Builder builder) {
                copyOnWrite();
                ((ControlPluginGraphOptions) this.instance).setConditionedImageGraphOptions((ConditionedImageGraphOptionsProto.ConditionedImageGraphOptions) builder.build());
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

            public /* synthetic */ Builder(C02111 c02111) {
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
            public /* bridge */ /* synthetic */ iCCvwEy m313mergeFrom(byte[] bArr, int i, int i2) {
                return super.mergeFrom(bArr, i, i2);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: collision with other method in class */
            public /* bridge */ /* synthetic */ iCCvwEy m314mergeFrom(byte[] bArr, int i, int i2, MKhzAcm mKhzAcm) {
                return super.mergeFrom(bArr, i, i2, mKhzAcm);
            }

            public /* bridge */ /* synthetic */ iCCvwEy mergeFrom(byte[] bArr, MKhzAcm mKhzAcm) {
                return super.mergeFrom(bArr, mKhzAcm);
            }

            public Builder setBaseOptions(BaseOptionsProto.BaseOptions baseOptions) {
                copyOnWrite();
                ((ControlPluginGraphOptions) this.instance).setBaseOptions(baseOptions);
                return this;
            }

            public Builder setConditionedImageGraphOptions(ConditionedImageGraphOptionsProto.ConditionedImageGraphOptions conditionedImageGraphOptions) {
                copyOnWrite();
                ((ControlPluginGraphOptions) this.instance).setConditionedImageGraphOptions(conditionedImageGraphOptions);
                return this;
            }
        }

        public static Builder newBuilder(ControlPluginGraphOptions controlPluginGraphOptions) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(controlPluginGraphOptions);
        }

        public static ControlPluginGraphOptions parseDelimitedFrom(InputStream inputStream, MKhzAcm mKhzAcm) {
            return (ControlPluginGraphOptions) V1u4irID.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, mKhzAcm);
        }

        public static ControlPluginGraphOptions parseFrom(ByteBuffer byteBuffer, MKhzAcm mKhzAcm) {
            return (ControlPluginGraphOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, byteBuffer, mKhzAcm);
        }

        public static ControlPluginGraphOptions parseFrom(OHcOk oHcOk) {
            return (ControlPluginGraphOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, oHcOk);
        }

        public static ControlPluginGraphOptions parseFrom(OHcOk oHcOk, MKhzAcm mKhzAcm) {
            return (ControlPluginGraphOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, oHcOk, mKhzAcm);
        }

        public static ControlPluginGraphOptions parseFrom(byte[] bArr) {
            return (ControlPluginGraphOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ControlPluginGraphOptions parseFrom(byte[] bArr, MKhzAcm mKhzAcm) {
            return (ControlPluginGraphOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, bArr, mKhzAcm);
        }

        public static ControlPluginGraphOptions parseFrom(InputStream inputStream) {
            return (ControlPluginGraphOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ControlPluginGraphOptions parseFrom(InputStream inputStream, MKhzAcm mKhzAcm) {
            return (ControlPluginGraphOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, inputStream, mKhzAcm);
        }

        public static ControlPluginGraphOptions parseFrom(KZyfnzK kZyfnzK) {
            return (ControlPluginGraphOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, kZyfnzK);
        }

        public static ControlPluginGraphOptions parseFrom(KZyfnzK kZyfnzK, MKhzAcm mKhzAcm) {
            return (ControlPluginGraphOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, kZyfnzK, mKhzAcm);
        }
    }
}
