package com.google.mediapipe.formats.proto;

import com.google.protobuf.V1u4irID;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;
import p000.G07r1S;
import p000.JXUfVj;
import p000.K6SP5uRv;
import p000.KZyfnzK;
import p000.MKhzAcm;
import p000.OHcOk;
import p000.Pya3MTG;
import p000.bJD8g;
import p000.fYtANAXOh;
import p000.iCCvwEy;
import p000.mm4JTE;
import p000.ocRHAsFW;
import p000.u4mgNn;
import p000.xd5R7wH;
import p000.ySi0j;

/* JADX INFO: loaded from: classes2.dex */
public final class ClassificationProto {

    /* JADX INFO: renamed from: com.google.mediapipe.formats.proto.ClassificationProto$1 */
    public static /* synthetic */ class C01211 {

        /* JADX INFO: renamed from: $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke */
        static final /* synthetic */ int[] f9xa1df5c61;

        static {
            int[] iArr = new int[mm4JTE.values().length];
            f9xa1df5c61 = iArr;
            try {
                iArr[3] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9xa1df5c61[4] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9xa1df5c61[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f9xa1df5c61[5] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f9xa1df5c61[6] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f9xa1df5c61[0] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f9xa1df5c61[1] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public interface ClassificationListCollectionOrBuilder extends ocRHAsFW {
        ClassificationList getClassificationList(int i);

        int getClassificationListCount();

        List<ClassificationList> getClassificationListList();

        @Override // p000.ocRHAsFW
        /* synthetic */ fYtANAXOh getDefaultInstanceForType();

        @Override // p000.ocRHAsFW
        /* synthetic */ boolean isInitialized();
    }

    public interface ClassificationListOrBuilder extends ocRHAsFW {
        Classification getClassification(int i);

        int getClassificationCount();

        List<Classification> getClassificationList();

        @Override // p000.ocRHAsFW
        /* synthetic */ fYtANAXOh getDefaultInstanceForType();

        @Override // p000.ocRHAsFW
        /* synthetic */ boolean isInitialized();
    }

    public interface ClassificationOrBuilder extends ocRHAsFW {
        @Override // p000.ocRHAsFW
        /* synthetic */ fYtANAXOh getDefaultInstanceForType();

        String getDisplayName();

        OHcOk getDisplayNameBytes();

        int getIndex();

        String getLabel();

        OHcOk getLabelBytes();

        float getScore();

        boolean hasDisplayName();

        boolean hasIndex();

        boolean hasLabel();

        boolean hasScore();

        @Override // p000.ocRHAsFW
        /* synthetic */ boolean isInitialized();
    }

    private ClassificationProto() {
    }

    public static void registerAllExtensions(MKhzAcm mKhzAcm) {
    }

    public static final class Classification extends V1u4irID implements ClassificationOrBuilder {
        private static final Classification DEFAULT_INSTANCE;
        public static final int DISPLAY_NAME_FIELD_NUMBER = 4;
        public static final int INDEX_FIELD_NUMBER = 1;
        public static final int LABEL_FIELD_NUMBER = 3;
        private static volatile JXUfVj PARSER = null;
        public static final int SCORE_FIELD_NUMBER = 2;
        private int bitField0_;
        private int index_;
        private float score_;
        private String label_ = "";
        private String displayName_ = "";

        static {
            Classification classification = new Classification();
            DEFAULT_INSTANCE = classification;
            V1u4irID.registerDefaultInstance(Classification.class, classification);
        }

        private Classification() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDisplayName() {
            this.bitField0_ &= -9;
            this.displayName_ = getDefaultInstance().getDisplayName();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIndex() {
            this.bitField0_ &= -2;
            this.index_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearLabel() {
            this.bitField0_ &= -5;
            this.label_ = getDefaultInstance().getLabel();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearScore() {
            this.bitField0_ &= -3;
            this.score_ = 0.0f;
        }

        public static Classification getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static Classification parseDelimitedFrom(InputStream inputStream) {
            return (Classification) V1u4irID.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Classification parseFrom(ByteBuffer byteBuffer) {
            return (Classification) V1u4irID.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static JXUfVj parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDisplayName(String str) {
            str.getClass();
            this.bitField0_ |= 8;
            this.displayName_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDisplayNameBytes(OHcOk oHcOk) {
            this.displayName_ = oHcOk.rGxYDgGQl();
            this.bitField0_ |= 8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIndex(int i) {
            this.bitField0_ |= 1;
            this.index_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setLabel(String str) {
            str.getClass();
            this.bitField0_ |= 4;
            this.label_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setLabelBytes(OHcOk oHcOk) {
            this.label_ = oHcOk.rGxYDgGQl();
            this.bitField0_ |= 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setScore(float f) {
            this.bitField0_ |= 2;
            this.score_ = f;
        }

        @Override // com.google.protobuf.V1u4irID
        public final Object dynamicMethod(mm4JTE mm4jte, Object obj, Object obj2) {
            JXUfVj u4mgnn;
            int iOrdinal = mm4jte.ordinal();
            C01211 c01211 = null;
            switch (iOrdinal) {
                case 0:
                    return (byte) 1;
                case 1:
                    return null;
                case 2:
                    return V1u4irID.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002ခ\u0001\u0003ဈ\u0002\u0004ဈ\u0003", new Object[]{"bitField0_", "index_", "score_", "label_", "displayName_"});
                case 3:
                    return new Classification();
                case 4:
                    return new Builder(c01211);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    JXUfVj jXUfVj = PARSER;
                    if (jXUfVj != null) {
                        return jXUfVj;
                    }
                    synchronized (Classification.class) {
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

        @Override // com.google.mediapipe.formats.proto.ClassificationProto.ClassificationOrBuilder
        public String getDisplayName() {
            return this.displayName_;
        }

        @Override // com.google.mediapipe.formats.proto.ClassificationProto.ClassificationOrBuilder
        public OHcOk getDisplayNameBytes() {
            return OHcOk.ETXmI(this.displayName_);
        }

        @Override // com.google.mediapipe.formats.proto.ClassificationProto.ClassificationOrBuilder
        public int getIndex() {
            return this.index_;
        }

        @Override // com.google.mediapipe.formats.proto.ClassificationProto.ClassificationOrBuilder
        public String getLabel() {
            return this.label_;
        }

        @Override // com.google.mediapipe.formats.proto.ClassificationProto.ClassificationOrBuilder
        public OHcOk getLabelBytes() {
            return OHcOk.ETXmI(this.label_);
        }

        @Override // com.google.mediapipe.formats.proto.ClassificationProto.ClassificationOrBuilder
        public float getScore() {
            return this.score_;
        }

        @Override // com.google.mediapipe.formats.proto.ClassificationProto.ClassificationOrBuilder
        public boolean hasDisplayName() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // com.google.mediapipe.formats.proto.ClassificationProto.ClassificationOrBuilder
        public boolean hasIndex() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.mediapipe.formats.proto.ClassificationProto.ClassificationOrBuilder
        public boolean hasLabel() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.google.mediapipe.formats.proto.ClassificationProto.ClassificationOrBuilder
        public boolean hasScore() {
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

        public static final class Builder extends G07r1S implements ClassificationOrBuilder {
            private Builder() {
                super(Classification.DEFAULT_INSTANCE);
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

            public Builder clearDisplayName() {
                copyOnWrite();
                ((Classification) this.instance).clearDisplayName();
                return this;
            }

            public Builder clearIndex() {
                copyOnWrite();
                ((Classification) this.instance).clearIndex();
                return this;
            }

            public Builder clearLabel() {
                copyOnWrite();
                ((Classification) this.instance).clearLabel();
                return this;
            }

            public Builder clearScore() {
                copyOnWrite();
                ((Classification) this.instance).clearScore();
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

            @Override // com.google.mediapipe.formats.proto.ClassificationProto.ClassificationOrBuilder
            public String getDisplayName() {
                return ((Classification) this.instance).getDisplayName();
            }

            @Override // com.google.mediapipe.formats.proto.ClassificationProto.ClassificationOrBuilder
            public OHcOk getDisplayNameBytes() {
                return ((Classification) this.instance).getDisplayNameBytes();
            }

            @Override // com.google.mediapipe.formats.proto.ClassificationProto.ClassificationOrBuilder
            public int getIndex() {
                return ((Classification) this.instance).getIndex();
            }

            @Override // com.google.mediapipe.formats.proto.ClassificationProto.ClassificationOrBuilder
            public String getLabel() {
                return ((Classification) this.instance).getLabel();
            }

            @Override // com.google.mediapipe.formats.proto.ClassificationProto.ClassificationOrBuilder
            public OHcOk getLabelBytes() {
                return ((Classification) this.instance).getLabelBytes();
            }

            @Override // com.google.mediapipe.formats.proto.ClassificationProto.ClassificationOrBuilder
            public float getScore() {
                return ((Classification) this.instance).getScore();
            }

            @Override // com.google.mediapipe.formats.proto.ClassificationProto.ClassificationOrBuilder
            public boolean hasDisplayName() {
                return ((Classification) this.instance).hasDisplayName();
            }

            @Override // com.google.mediapipe.formats.proto.ClassificationProto.ClassificationOrBuilder
            public boolean hasIndex() {
                return ((Classification) this.instance).hasIndex();
            }

            @Override // com.google.mediapipe.formats.proto.ClassificationProto.ClassificationOrBuilder
            public boolean hasLabel() {
                return ((Classification) this.instance).hasLabel();
            }

            @Override // com.google.mediapipe.formats.proto.ClassificationProto.ClassificationOrBuilder
            public boolean hasScore() {
                return ((Classification) this.instance).hasScore();
            }

            @Override // p000.G07r1S, p000.Pya3MTG
            public /* bridge */ /* synthetic */ Pya3MTG internalMergeFrom(K6SP5uRv k6SP5uRv) {
                return super.internalMergeFrom((V1u4irID) k6SP5uRv);
            }

            @Override // p000.G07r1S, p000.Pya3MTG, p000.iCCvwEy
            public /* bridge */ /* synthetic */ Pya3MTG mergeFrom(KZyfnzK kZyfnzK, MKhzAcm mKhzAcm) {
                return super.mergeFrom(kZyfnzK, mKhzAcm);
            }

            public Builder setDisplayName(String str) {
                copyOnWrite();
                ((Classification) this.instance).setDisplayName(str);
                return this;
            }

            public Builder setDisplayNameBytes(OHcOk oHcOk) {
                copyOnWrite();
                ((Classification) this.instance).setDisplayNameBytes(oHcOk);
                return this;
            }

            public Builder setIndex(int i) {
                copyOnWrite();
                ((Classification) this.instance).setIndex(i);
                return this;
            }

            public Builder setLabel(String str) {
                copyOnWrite();
                ((Classification) this.instance).setLabel(str);
                return this;
            }

            public Builder setLabelBytes(OHcOk oHcOk) {
                copyOnWrite();
                ((Classification) this.instance).setLabelBytes(oHcOk);
                return this;
            }

            public Builder setScore(float f) {
                copyOnWrite();
                ((Classification) this.instance).setScore(f);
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

            public /* synthetic */ Builder(C01211 c01211) {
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
            public /* bridge */ /* synthetic */ iCCvwEy m131mergeFrom(byte[] bArr, int i, int i2) {
                return super.mergeFrom(bArr, i, i2);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: collision with other method in class */
            public /* bridge */ /* synthetic */ iCCvwEy m132mergeFrom(byte[] bArr, int i, int i2, MKhzAcm mKhzAcm) {
                return super.mergeFrom(bArr, i, i2, mKhzAcm);
            }

            public /* bridge */ /* synthetic */ iCCvwEy mergeFrom(byte[] bArr, MKhzAcm mKhzAcm) {
                return super.mergeFrom(bArr, mKhzAcm);
            }
        }

        public static Builder newBuilder(Classification classification) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(classification);
        }

        public static Classification parseDelimitedFrom(InputStream inputStream, MKhzAcm mKhzAcm) {
            return (Classification) V1u4irID.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, mKhzAcm);
        }

        public static Classification parseFrom(ByteBuffer byteBuffer, MKhzAcm mKhzAcm) {
            return (Classification) V1u4irID.parseFrom(DEFAULT_INSTANCE, byteBuffer, mKhzAcm);
        }

        public static Classification parseFrom(OHcOk oHcOk) {
            return (Classification) V1u4irID.parseFrom(DEFAULT_INSTANCE, oHcOk);
        }

        public static Classification parseFrom(OHcOk oHcOk, MKhzAcm mKhzAcm) {
            return (Classification) V1u4irID.parseFrom(DEFAULT_INSTANCE, oHcOk, mKhzAcm);
        }

        public static Classification parseFrom(byte[] bArr) {
            return (Classification) V1u4irID.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static Classification parseFrom(byte[] bArr, MKhzAcm mKhzAcm) {
            return (Classification) V1u4irID.parseFrom(DEFAULT_INSTANCE, bArr, mKhzAcm);
        }

        public static Classification parseFrom(InputStream inputStream) {
            return (Classification) V1u4irID.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Classification parseFrom(InputStream inputStream, MKhzAcm mKhzAcm) {
            return (Classification) V1u4irID.parseFrom(DEFAULT_INSTANCE, inputStream, mKhzAcm);
        }

        public static Classification parseFrom(KZyfnzK kZyfnzK) {
            return (Classification) V1u4irID.parseFrom(DEFAULT_INSTANCE, kZyfnzK);
        }

        public static Classification parseFrom(KZyfnzK kZyfnzK, MKhzAcm mKhzAcm) {
            return (Classification) V1u4irID.parseFrom(DEFAULT_INSTANCE, kZyfnzK, mKhzAcm);
        }
    }

    public static final class ClassificationList extends V1u4irID implements ClassificationListOrBuilder {
        public static final int CLASSIFICATION_FIELD_NUMBER = 1;
        private static final ClassificationList DEFAULT_INSTANCE;
        private static volatile JXUfVj PARSER;
        private ySi0j classification_ = V1u4irID.emptyProtobufList();

        static {
            ClassificationList classificationList = new ClassificationList();
            DEFAULT_INSTANCE = classificationList;
            V1u4irID.registerDefaultInstance(ClassificationList.class, classificationList);
        }

        private ClassificationList() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllClassification(Iterable<? extends Classification> iterable) {
            ensureClassificationIsMutable();
            K6SP5uRv.addAll(iterable, this.classification_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addClassification(Classification classification) {
            classification.getClass();
            ensureClassificationIsMutable();
            this.classification_.add(classification);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearClassification() {
            this.classification_ = V1u4irID.emptyProtobufList();
        }

        private void ensureClassificationIsMutable() {
            ySi0j ysi0j = this.classification_;
            if (((bJD8g) ysi0j).ADIKda) {
                return;
            }
            this.classification_ = V1u4irID.mutableCopy(ysi0j);
        }

        public static ClassificationList getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static ClassificationList parseDelimitedFrom(InputStream inputStream) {
            return (ClassificationList) V1u4irID.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ClassificationList parseFrom(ByteBuffer byteBuffer) {
            return (ClassificationList) V1u4irID.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static JXUfVj parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeClassification(int i) {
            ensureClassificationIsMutable();
            this.classification_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setClassification(int i, Classification classification) {
            classification.getClass();
            ensureClassificationIsMutable();
            this.classification_.set(i, classification);
        }

        @Override // com.google.protobuf.V1u4irID
        public final Object dynamicMethod(mm4JTE mm4jte, Object obj, Object obj2) {
            JXUfVj u4mgnn;
            int iOrdinal = mm4jte.ordinal();
            C01211 c01211 = null;
            switch (iOrdinal) {
                case 0:
                    return (byte) 1;
                case 1:
                    return null;
                case 2:
                    return V1u4irID.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"classification_", Classification.class});
                case 3:
                    return new ClassificationList();
                case 4:
                    return new Builder(c01211);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    JXUfVj jXUfVj = PARSER;
                    if (jXUfVj != null) {
                        return jXUfVj;
                    }
                    synchronized (ClassificationList.class) {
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

        @Override // com.google.mediapipe.formats.proto.ClassificationProto.ClassificationListOrBuilder
        public Classification getClassification(int i) {
            return (Classification) this.classification_.get(i);
        }

        @Override // com.google.mediapipe.formats.proto.ClassificationProto.ClassificationListOrBuilder
        public int getClassificationCount() {
            return this.classification_.size();
        }

        @Override // com.google.mediapipe.formats.proto.ClassificationProto.ClassificationListOrBuilder
        public List<Classification> getClassificationList() {
            return this.classification_;
        }

        public ClassificationOrBuilder getClassificationOrBuilder(int i) {
            return (ClassificationOrBuilder) this.classification_.get(i);
        }

        public List<? extends ClassificationOrBuilder> getClassificationOrBuilderList() {
            return this.classification_;
        }

        @Override // com.google.protobuf.V1u4irID, p000.ocRHAsFW
        public /* bridge */ /* synthetic */ fYtANAXOh getDefaultInstanceForType() {
            return getDefaultInstanceForType();
        }

        @Override // com.google.protobuf.V1u4irID, p000.fYtANAXOh
        public /* bridge */ /* synthetic */ iCCvwEy newBuilderForType() {
            return newBuilderForType();
        }

        @Override // com.google.protobuf.V1u4irID, p000.fYtANAXOh
        public /* bridge */ /* synthetic */ iCCvwEy toBuilder() {
            return toBuilder();
        }

        public static final class Builder extends G07r1S implements ClassificationListOrBuilder {
            private Builder() {
                super(ClassificationList.DEFAULT_INSTANCE);
            }

            public Builder addAllClassification(Iterable<? extends Classification> iterable) {
                copyOnWrite();
                ((ClassificationList) this.instance).addAllClassification(iterable);
                return this;
            }

            public Builder addClassification(Classification.Builder builder) {
                copyOnWrite();
                ((ClassificationList) this.instance).addClassification((Classification) builder.build());
                return this;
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

            public Builder clearClassification() {
                copyOnWrite();
                ((ClassificationList) this.instance).clearClassification();
                return this;
            }

            @Override // p000.G07r1S
            /* JADX INFO: renamed from: clone */
            public /* bridge */ /* synthetic */ Pya3MTG mo90clone() {
                return super.mo90clone();
            }

            @Override // com.google.mediapipe.formats.proto.ClassificationProto.ClassificationListOrBuilder
            public Classification getClassification(int i) {
                return ((ClassificationList) this.instance).getClassification(i);
            }

            @Override // com.google.mediapipe.formats.proto.ClassificationProto.ClassificationListOrBuilder
            public int getClassificationCount() {
                return ((ClassificationList) this.instance).getClassificationCount();
            }

            @Override // com.google.mediapipe.formats.proto.ClassificationProto.ClassificationListOrBuilder
            public List<Classification> getClassificationList() {
                return Collections.unmodifiableList(((ClassificationList) this.instance).getClassificationList());
            }

            @Override // p000.G07r1S, p000.ocRHAsFW
            public /* bridge */ /* synthetic */ fYtANAXOh getDefaultInstanceForType() {
                return super.getDefaultInstanceForType();
            }

            @Override // p000.G07r1S, p000.Pya3MTG
            public /* bridge */ /* synthetic */ Pya3MTG internalMergeFrom(K6SP5uRv k6SP5uRv) {
                return super.internalMergeFrom((V1u4irID) k6SP5uRv);
            }

            @Override // p000.G07r1S, p000.Pya3MTG, p000.iCCvwEy
            public /* bridge */ /* synthetic */ Pya3MTG mergeFrom(KZyfnzK kZyfnzK, MKhzAcm mKhzAcm) {
                return super.mergeFrom(kZyfnzK, mKhzAcm);
            }

            public Builder removeClassification(int i) {
                copyOnWrite();
                ((ClassificationList) this.instance).removeClassification(i);
                return this;
            }

            public Builder setClassification(int i, Classification.Builder builder) {
                copyOnWrite();
                ((ClassificationList) this.instance).setClassification(i, (Classification) builder.build());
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

            public /* synthetic */ Builder(C01211 c01211) {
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
            public /* bridge */ /* synthetic */ iCCvwEy m133mergeFrom(byte[] bArr, int i, int i2) {
                return super.mergeFrom(bArr, i, i2);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: collision with other method in class */
            public /* bridge */ /* synthetic */ iCCvwEy m134mergeFrom(byte[] bArr, int i, int i2, MKhzAcm mKhzAcm) {
                return super.mergeFrom(bArr, i, i2, mKhzAcm);
            }

            public Builder addClassification(int i, Classification classification) {
                copyOnWrite();
                ((ClassificationList) this.instance).addClassification(i, classification);
                return this;
            }

            public /* bridge */ /* synthetic */ iCCvwEy mergeFrom(byte[] bArr, MKhzAcm mKhzAcm) {
                return super.mergeFrom(bArr, mKhzAcm);
            }

            public Builder setClassification(int i, Classification classification) {
                copyOnWrite();
                ((ClassificationList) this.instance).setClassification(i, classification);
                return this;
            }

            public Builder addClassification(Classification classification) {
                copyOnWrite();
                ((ClassificationList) this.instance).addClassification(classification);
                return this;
            }

            public Builder addClassification(int i, Classification.Builder builder) {
                copyOnWrite();
                ((ClassificationList) this.instance).addClassification(i, (Classification) builder.build());
                return this;
            }
        }

        public static Builder newBuilder(ClassificationList classificationList) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(classificationList);
        }

        public static ClassificationList parseDelimitedFrom(InputStream inputStream, MKhzAcm mKhzAcm) {
            return (ClassificationList) V1u4irID.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, mKhzAcm);
        }

        public static ClassificationList parseFrom(ByteBuffer byteBuffer, MKhzAcm mKhzAcm) {
            return (ClassificationList) V1u4irID.parseFrom(DEFAULT_INSTANCE, byteBuffer, mKhzAcm);
        }

        public static ClassificationList parseFrom(OHcOk oHcOk) {
            return (ClassificationList) V1u4irID.parseFrom(DEFAULT_INSTANCE, oHcOk);
        }

        public static ClassificationList parseFrom(OHcOk oHcOk, MKhzAcm mKhzAcm) {
            return (ClassificationList) V1u4irID.parseFrom(DEFAULT_INSTANCE, oHcOk, mKhzAcm);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addClassification(int i, Classification classification) {
            classification.getClass();
            ensureClassificationIsMutable();
            this.classification_.add(i, classification);
        }

        public static ClassificationList parseFrom(byte[] bArr) {
            return (ClassificationList) V1u4irID.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ClassificationList parseFrom(byte[] bArr, MKhzAcm mKhzAcm) {
            return (ClassificationList) V1u4irID.parseFrom(DEFAULT_INSTANCE, bArr, mKhzAcm);
        }

        public static ClassificationList parseFrom(InputStream inputStream) {
            return (ClassificationList) V1u4irID.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ClassificationList parseFrom(InputStream inputStream, MKhzAcm mKhzAcm) {
            return (ClassificationList) V1u4irID.parseFrom(DEFAULT_INSTANCE, inputStream, mKhzAcm);
        }

        public static ClassificationList parseFrom(KZyfnzK kZyfnzK) {
            return (ClassificationList) V1u4irID.parseFrom(DEFAULT_INSTANCE, kZyfnzK);
        }

        public static ClassificationList parseFrom(KZyfnzK kZyfnzK, MKhzAcm mKhzAcm) {
            return (ClassificationList) V1u4irID.parseFrom(DEFAULT_INSTANCE, kZyfnzK, mKhzAcm);
        }
    }

    public static final class ClassificationListCollection extends V1u4irID implements ClassificationListCollectionOrBuilder {
        public static final int CLASSIFICATION_LIST_FIELD_NUMBER = 1;
        private static final ClassificationListCollection DEFAULT_INSTANCE;
        private static volatile JXUfVj PARSER;
        private ySi0j classificationList_ = V1u4irID.emptyProtobufList();

        static {
            ClassificationListCollection classificationListCollection = new ClassificationListCollection();
            DEFAULT_INSTANCE = classificationListCollection;
            V1u4irID.registerDefaultInstance(ClassificationListCollection.class, classificationListCollection);
        }

        private ClassificationListCollection() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllClassificationList(Iterable<? extends ClassificationList> iterable) {
            ensureClassificationListIsMutable();
            K6SP5uRv.addAll(iterable, this.classificationList_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addClassificationList(ClassificationList classificationList) {
            classificationList.getClass();
            ensureClassificationListIsMutable();
            this.classificationList_.add(classificationList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearClassificationList() {
            this.classificationList_ = V1u4irID.emptyProtobufList();
        }

        private void ensureClassificationListIsMutable() {
            ySi0j ysi0j = this.classificationList_;
            if (((bJD8g) ysi0j).ADIKda) {
                return;
            }
            this.classificationList_ = V1u4irID.mutableCopy(ysi0j);
        }

        public static ClassificationListCollection getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static ClassificationListCollection parseDelimitedFrom(InputStream inputStream) {
            return (ClassificationListCollection) V1u4irID.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ClassificationListCollection parseFrom(ByteBuffer byteBuffer) {
            return (ClassificationListCollection) V1u4irID.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static JXUfVj parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeClassificationList(int i) {
            ensureClassificationListIsMutable();
            this.classificationList_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setClassificationList(int i, ClassificationList classificationList) {
            classificationList.getClass();
            ensureClassificationListIsMutable();
            this.classificationList_.set(i, classificationList);
        }

        @Override // com.google.protobuf.V1u4irID
        public final Object dynamicMethod(mm4JTE mm4jte, Object obj, Object obj2) {
            JXUfVj u4mgnn;
            int iOrdinal = mm4jte.ordinal();
            C01211 c01211 = null;
            switch (iOrdinal) {
                case 0:
                    return (byte) 1;
                case 1:
                    return null;
                case 2:
                    return V1u4irID.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"classificationList_", ClassificationList.class});
                case 3:
                    return new ClassificationListCollection();
                case 4:
                    return new Builder(c01211);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    JXUfVj jXUfVj = PARSER;
                    if (jXUfVj != null) {
                        return jXUfVj;
                    }
                    synchronized (ClassificationListCollection.class) {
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

        @Override // com.google.mediapipe.formats.proto.ClassificationProto.ClassificationListCollectionOrBuilder
        public ClassificationList getClassificationList(int i) {
            return (ClassificationList) this.classificationList_.get(i);
        }

        @Override // com.google.mediapipe.formats.proto.ClassificationProto.ClassificationListCollectionOrBuilder
        public int getClassificationListCount() {
            return this.classificationList_.size();
        }

        @Override // com.google.mediapipe.formats.proto.ClassificationProto.ClassificationListCollectionOrBuilder
        public List<ClassificationList> getClassificationListList() {
            return this.classificationList_;
        }

        public ClassificationListOrBuilder getClassificationListOrBuilder(int i) {
            return (ClassificationListOrBuilder) this.classificationList_.get(i);
        }

        public List<? extends ClassificationListOrBuilder> getClassificationListOrBuilderList() {
            return this.classificationList_;
        }

        @Override // com.google.protobuf.V1u4irID, p000.ocRHAsFW
        public /* bridge */ /* synthetic */ fYtANAXOh getDefaultInstanceForType() {
            return getDefaultInstanceForType();
        }

        @Override // com.google.protobuf.V1u4irID, p000.fYtANAXOh
        public /* bridge */ /* synthetic */ iCCvwEy newBuilderForType() {
            return newBuilderForType();
        }

        @Override // com.google.protobuf.V1u4irID, p000.fYtANAXOh
        public /* bridge */ /* synthetic */ iCCvwEy toBuilder() {
            return toBuilder();
        }

        public static final class Builder extends G07r1S implements ClassificationListCollectionOrBuilder {
            private Builder() {
                super(ClassificationListCollection.DEFAULT_INSTANCE);
            }

            public Builder addAllClassificationList(Iterable<? extends ClassificationList> iterable) {
                copyOnWrite();
                ((ClassificationListCollection) this.instance).addAllClassificationList(iterable);
                return this;
            }

            public Builder addClassificationList(ClassificationList.Builder builder) {
                copyOnWrite();
                ((ClassificationListCollection) this.instance).addClassificationList((ClassificationList) builder.build());
                return this;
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

            public Builder clearClassificationList() {
                copyOnWrite();
                ((ClassificationListCollection) this.instance).clearClassificationList();
                return this;
            }

            @Override // p000.G07r1S
            /* JADX INFO: renamed from: clone */
            public /* bridge */ /* synthetic */ Pya3MTG mo90clone() {
                return super.mo90clone();
            }

            @Override // com.google.mediapipe.formats.proto.ClassificationProto.ClassificationListCollectionOrBuilder
            public ClassificationList getClassificationList(int i) {
                return ((ClassificationListCollection) this.instance).getClassificationList(i);
            }

            @Override // com.google.mediapipe.formats.proto.ClassificationProto.ClassificationListCollectionOrBuilder
            public int getClassificationListCount() {
                return ((ClassificationListCollection) this.instance).getClassificationListCount();
            }

            @Override // com.google.mediapipe.formats.proto.ClassificationProto.ClassificationListCollectionOrBuilder
            public List<ClassificationList> getClassificationListList() {
                return Collections.unmodifiableList(((ClassificationListCollection) this.instance).getClassificationListList());
            }

            @Override // p000.G07r1S, p000.ocRHAsFW
            public /* bridge */ /* synthetic */ fYtANAXOh getDefaultInstanceForType() {
                return super.getDefaultInstanceForType();
            }

            @Override // p000.G07r1S, p000.Pya3MTG
            public /* bridge */ /* synthetic */ Pya3MTG internalMergeFrom(K6SP5uRv k6SP5uRv) {
                return super.internalMergeFrom((V1u4irID) k6SP5uRv);
            }

            @Override // p000.G07r1S, p000.Pya3MTG, p000.iCCvwEy
            public /* bridge */ /* synthetic */ Pya3MTG mergeFrom(KZyfnzK kZyfnzK, MKhzAcm mKhzAcm) {
                return super.mergeFrom(kZyfnzK, mKhzAcm);
            }

            public Builder removeClassificationList(int i) {
                copyOnWrite();
                ((ClassificationListCollection) this.instance).removeClassificationList(i);
                return this;
            }

            public Builder setClassificationList(int i, ClassificationList.Builder builder) {
                copyOnWrite();
                ((ClassificationListCollection) this.instance).setClassificationList(i, (ClassificationList) builder.build());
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

            public /* synthetic */ Builder(C01211 c01211) {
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
            public /* bridge */ /* synthetic */ iCCvwEy m135mergeFrom(byte[] bArr, int i, int i2) {
                return super.mergeFrom(bArr, i, i2);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: collision with other method in class */
            public /* bridge */ /* synthetic */ iCCvwEy m136mergeFrom(byte[] bArr, int i, int i2, MKhzAcm mKhzAcm) {
                return super.mergeFrom(bArr, i, i2, mKhzAcm);
            }

            public Builder addClassificationList(int i, ClassificationList classificationList) {
                copyOnWrite();
                ((ClassificationListCollection) this.instance).addClassificationList(i, classificationList);
                return this;
            }

            public /* bridge */ /* synthetic */ iCCvwEy mergeFrom(byte[] bArr, MKhzAcm mKhzAcm) {
                return super.mergeFrom(bArr, mKhzAcm);
            }

            public Builder setClassificationList(int i, ClassificationList classificationList) {
                copyOnWrite();
                ((ClassificationListCollection) this.instance).setClassificationList(i, classificationList);
                return this;
            }

            public Builder addClassificationList(ClassificationList classificationList) {
                copyOnWrite();
                ((ClassificationListCollection) this.instance).addClassificationList(classificationList);
                return this;
            }

            public Builder addClassificationList(int i, ClassificationList.Builder builder) {
                copyOnWrite();
                ((ClassificationListCollection) this.instance).addClassificationList(i, (ClassificationList) builder.build());
                return this;
            }
        }

        public static Builder newBuilder(ClassificationListCollection classificationListCollection) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(classificationListCollection);
        }

        public static ClassificationListCollection parseDelimitedFrom(InputStream inputStream, MKhzAcm mKhzAcm) {
            return (ClassificationListCollection) V1u4irID.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, mKhzAcm);
        }

        public static ClassificationListCollection parseFrom(ByteBuffer byteBuffer, MKhzAcm mKhzAcm) {
            return (ClassificationListCollection) V1u4irID.parseFrom(DEFAULT_INSTANCE, byteBuffer, mKhzAcm);
        }

        public static ClassificationListCollection parseFrom(OHcOk oHcOk) {
            return (ClassificationListCollection) V1u4irID.parseFrom(DEFAULT_INSTANCE, oHcOk);
        }

        public static ClassificationListCollection parseFrom(OHcOk oHcOk, MKhzAcm mKhzAcm) {
            return (ClassificationListCollection) V1u4irID.parseFrom(DEFAULT_INSTANCE, oHcOk, mKhzAcm);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addClassificationList(int i, ClassificationList classificationList) {
            classificationList.getClass();
            ensureClassificationListIsMutable();
            this.classificationList_.add(i, classificationList);
        }

        public static ClassificationListCollection parseFrom(byte[] bArr) {
            return (ClassificationListCollection) V1u4irID.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ClassificationListCollection parseFrom(byte[] bArr, MKhzAcm mKhzAcm) {
            return (ClassificationListCollection) V1u4irID.parseFrom(DEFAULT_INSTANCE, bArr, mKhzAcm);
        }

        public static ClassificationListCollection parseFrom(InputStream inputStream) {
            return (ClassificationListCollection) V1u4irID.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ClassificationListCollection parseFrom(InputStream inputStream, MKhzAcm mKhzAcm) {
            return (ClassificationListCollection) V1u4irID.parseFrom(DEFAULT_INSTANCE, inputStream, mKhzAcm);
        }

        public static ClassificationListCollection parseFrom(KZyfnzK kZyfnzK) {
            return (ClassificationListCollection) V1u4irID.parseFrom(DEFAULT_INSTANCE, kZyfnzK);
        }

        public static ClassificationListCollection parseFrom(KZyfnzK kZyfnzK, MKhzAcm mKhzAcm) {
            return (ClassificationListCollection) V1u4irID.parseFrom(DEFAULT_INSTANCE, kZyfnzK, mKhzAcm);
        }
    }
}
