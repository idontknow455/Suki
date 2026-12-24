package com.google.mediapipe.proto;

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
public final class MediaPipeLoggingProto {

    /* JADX INFO: renamed from: com.google.mediapipe.proto.MediaPipeLoggingProto$1 */
    public static /* synthetic */ class C01441 {

        /* JADX INFO: renamed from: $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke */
        static final /* synthetic */ int[] f27xa1df5c61;

        static {
            int[] iArr = new int[mm4JTE.values().length];
            f27xa1df5c61 = iArr;
            try {
                iArr[3] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f27xa1df5c61[4] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f27xa1df5c61[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f27xa1df5c61[5] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f27xa1df5c61[6] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f27xa1df5c61[0] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f27xa1df5c61[1] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public interface MediaPipeLogExtensionOrBuilder extends ocRHAsFW {
        @Override // p000.ocRHAsFW
        /* synthetic */ fYtANAXOh getDefaultInstanceForType();

        SolutionEvent getSolutionEvent();

        SystemInfo getSystemInfo();

        boolean hasSolutionEvent();

        boolean hasSystemInfo();

        @Override // p000.ocRHAsFW
        /* synthetic */ boolean isInitialized();
    }

    public interface SolutionErrorOrBuilder extends ocRHAsFW {
        @Override // p000.ocRHAsFW
        /* synthetic */ fYtANAXOh getDefaultInstanceForType();

        MediaPipeLoggingEnumsProto.ErrorCode getErrorCode();

        boolean hasErrorCode();

        @Override // p000.ocRHAsFW
        /* synthetic */ boolean isInitialized();
    }

    public interface SolutionEventOrBuilder extends ocRHAsFW {
        @Override // p000.ocRHAsFW
        /* synthetic */ fYtANAXOh getDefaultInstanceForType();

        SolutionError getErrorDetails();

        SolutionEvent.EventDetailsCase getEventDetailsCase();

        MediaPipeLoggingEnumsProto.EventName getEventName();

        SolutionInvocationReport getInvocationReport();

        SolutionSessionClone getSessionClone();

        SolutionSessionEnd getSessionEnd();

        SolutionSessionStart getSessionStart();

        MediaPipeLoggingEnumsProto.SolutionName getSolutionName();

        boolean hasErrorDetails();

        boolean hasEventName();

        boolean hasInvocationReport();

        boolean hasSessionClone();

        boolean hasSessionEnd();

        boolean hasSessionStart();

        boolean hasSolutionName();

        @Override // p000.ocRHAsFW
        /* synthetic */ boolean isInitialized();
    }

    public interface SolutionInvocationCountOrBuilder extends ocRHAsFW {
        long getCount();

        @Override // p000.ocRHAsFW
        /* synthetic */ fYtANAXOh getDefaultInstanceForType();

        MediaPipeLoggingEnumsProto.InputDataType getInputDataType();

        boolean hasCount();

        boolean hasInputDataType();

        @Override // p000.ocRHAsFW
        /* synthetic */ boolean isInitialized();
    }

    public interface SolutionInvocationReportOrBuilder extends ocRHAsFW {
        @Override // p000.ocRHAsFW
        /* synthetic */ fYtANAXOh getDefaultInstanceForType();

        long getDropped();

        long getElapsedTimeMs();

        SolutionInvocationCount getInvocationCount(int i);

        int getInvocationCountCount();

        List<SolutionInvocationCount> getInvocationCountList();

        MediaPipeLoggingEnumsProto.SolutionMode getMode();

        long getPipelineAverageLatencyMs();

        long getPipelinePeakLatencyMs();

        boolean hasDropped();

        boolean hasElapsedTimeMs();

        boolean hasMode();

        boolean hasPipelineAverageLatencyMs();

        boolean hasPipelinePeakLatencyMs();

        @Override // p000.ocRHAsFW
        /* synthetic */ boolean isInitialized();
    }

    public interface SolutionSessionCloneOrBuilder extends ocRHAsFW {
        @Override // p000.ocRHAsFW
        /* synthetic */ fYtANAXOh getDefaultInstanceForType();

        String getGraphName();

        OHcOk getGraphNameBytes();

        long getInitLatencyMs();

        MediaPipeLoggingEnumsProto.SolutionMode getMode();

        boolean hasGraphName();

        boolean hasInitLatencyMs();

        boolean hasMode();

        @Override // p000.ocRHAsFW
        /* synthetic */ boolean isInitialized();
    }

    public interface SolutionSessionEndOrBuilder extends ocRHAsFW {
        @Override // p000.ocRHAsFW
        /* synthetic */ fYtANAXOh getDefaultInstanceForType();

        SolutionInvocationReport getInvocationReport();

        boolean hasInvocationReport();

        @Override // p000.ocRHAsFW
        /* synthetic */ boolean isInitialized();
    }

    public interface SolutionSessionStartOrBuilder extends ocRHAsFW {
        @Override // p000.ocRHAsFW
        /* synthetic */ fYtANAXOh getDefaultInstanceForType();

        String getGraphName();

        OHcOk getGraphNameBytes();

        long getInitLatencyMs();

        MediaPipeLoggingEnumsProto.SolutionMode getMode();

        boolean hasGraphName();

        boolean hasInitLatencyMs();

        boolean hasMode();

        @Override // p000.ocRHAsFW
        /* synthetic */ boolean isInitialized();
    }

    public interface SystemInfoOrBuilder extends ocRHAsFW {
        String getAppId();

        OHcOk getAppIdBytes();

        String getAppVersion();

        OHcOk getAppVersionBytes();

        @Override // p000.ocRHAsFW
        /* synthetic */ fYtANAXOh getDefaultInstanceForType();

        MediaPipeLoggingEnumsProto.HostEnvironment getHostEnvironment();

        String getHostVersion();

        OHcOk getHostVersionBytes();

        String getMediapipeVersion();

        OHcOk getMediapipeVersionBytes();

        MediaPipeLoggingEnumsProto.Platform getPlatform();

        boolean hasAppId();

        boolean hasAppVersion();

        boolean hasHostEnvironment();

        boolean hasHostVersion();

        boolean hasMediapipeVersion();

        boolean hasPlatform();

        @Override // p000.ocRHAsFW
        /* synthetic */ boolean isInitialized();
    }

    private MediaPipeLoggingProto() {
    }

    public static void registerAllExtensions(MKhzAcm mKhzAcm) {
    }

    public static final class MediaPipeLogExtension extends V1u4irID implements MediaPipeLogExtensionOrBuilder {
        private static final MediaPipeLogExtension DEFAULT_INSTANCE;
        private static volatile JXUfVj PARSER = null;
        public static final int SOLUTION_EVENT_FIELD_NUMBER = 2;
        public static final int SYSTEM_INFO_FIELD_NUMBER = 1;
        private int bitField0_;
        private SolutionEvent solutionEvent_;
        private SystemInfo systemInfo_;

        static {
            MediaPipeLogExtension mediaPipeLogExtension = new MediaPipeLogExtension();
            DEFAULT_INSTANCE = mediaPipeLogExtension;
            V1u4irID.registerDefaultInstance(MediaPipeLogExtension.class, mediaPipeLogExtension);
        }

        private MediaPipeLogExtension() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSolutionEvent() {
            this.solutionEvent_ = null;
            this.bitField0_ &= -3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSystemInfo() {
            this.systemInfo_ = null;
            this.bitField0_ &= -2;
        }

        public static MediaPipeLogExtension getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeSolutionEvent(SolutionEvent solutionEvent) {
            solutionEvent.getClass();
            SolutionEvent solutionEvent2 = this.solutionEvent_;
            if (solutionEvent2 == null || solutionEvent2 == SolutionEvent.getDefaultInstance()) {
                this.solutionEvent_ = solutionEvent;
            } else {
                this.solutionEvent_ = (SolutionEvent) ((SolutionEvent.Builder) SolutionEvent.newBuilder(this.solutionEvent_).mergeFrom((V1u4irID) solutionEvent)).buildPartial();
            }
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeSystemInfo(SystemInfo systemInfo) {
            systemInfo.getClass();
            SystemInfo systemInfo2 = this.systemInfo_;
            if (systemInfo2 == null || systemInfo2 == SystemInfo.getDefaultInstance()) {
                this.systemInfo_ = systemInfo;
            } else {
                this.systemInfo_ = (SystemInfo) ((SystemInfo.Builder) SystemInfo.newBuilder(this.systemInfo_).mergeFrom((V1u4irID) systemInfo)).buildPartial();
            }
            this.bitField0_ |= 1;
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static MediaPipeLogExtension parseDelimitedFrom(InputStream inputStream) {
            return (MediaPipeLogExtension) V1u4irID.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static MediaPipeLogExtension parseFrom(ByteBuffer byteBuffer) {
            return (MediaPipeLogExtension) V1u4irID.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static JXUfVj parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSolutionEvent(SolutionEvent solutionEvent) {
            solutionEvent.getClass();
            this.solutionEvent_ = solutionEvent;
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSystemInfo(SystemInfo systemInfo) {
            systemInfo.getClass();
            this.systemInfo_ = systemInfo;
            this.bitField0_ |= 1;
        }

        @Override // com.google.protobuf.V1u4irID
        public final Object dynamicMethod(mm4JTE mm4jte, Object obj, Object obj2) {
            JXUfVj u4mgnn;
            int iOrdinal = mm4jte.ordinal();
            C01441 c01441 = null;
            switch (iOrdinal) {
                case 0:
                    return (byte) 1;
                case 1:
                    return null;
                case 2:
                    return V1u4irID.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"bitField0_", "systemInfo_", "solutionEvent_"});
                case 3:
                    return new MediaPipeLogExtension();
                case 4:
                    return new Builder(c01441);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    JXUfVj jXUfVj = PARSER;
                    if (jXUfVj != null) {
                        return jXUfVj;
                    }
                    synchronized (MediaPipeLogExtension.class) {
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

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.MediaPipeLogExtensionOrBuilder
        public SolutionEvent getSolutionEvent() {
            SolutionEvent solutionEvent = this.solutionEvent_;
            return solutionEvent == null ? SolutionEvent.getDefaultInstance() : solutionEvent;
        }

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.MediaPipeLogExtensionOrBuilder
        public SystemInfo getSystemInfo() {
            SystemInfo systemInfo = this.systemInfo_;
            return systemInfo == null ? SystemInfo.getDefaultInstance() : systemInfo;
        }

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.MediaPipeLogExtensionOrBuilder
        public boolean hasSolutionEvent() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.MediaPipeLogExtensionOrBuilder
        public boolean hasSystemInfo() {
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

        public static final class Builder extends G07r1S implements MediaPipeLogExtensionOrBuilder {
            private Builder() {
                super(MediaPipeLogExtension.DEFAULT_INSTANCE);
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

            public Builder clearSolutionEvent() {
                copyOnWrite();
                ((MediaPipeLogExtension) this.instance).clearSolutionEvent();
                return this;
            }

            public Builder clearSystemInfo() {
                copyOnWrite();
                ((MediaPipeLogExtension) this.instance).clearSystemInfo();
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

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.MediaPipeLogExtensionOrBuilder
            public SolutionEvent getSolutionEvent() {
                return ((MediaPipeLogExtension) this.instance).getSolutionEvent();
            }

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.MediaPipeLogExtensionOrBuilder
            public SystemInfo getSystemInfo() {
                return ((MediaPipeLogExtension) this.instance).getSystemInfo();
            }

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.MediaPipeLogExtensionOrBuilder
            public boolean hasSolutionEvent() {
                return ((MediaPipeLogExtension) this.instance).hasSolutionEvent();
            }

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.MediaPipeLogExtensionOrBuilder
            public boolean hasSystemInfo() {
                return ((MediaPipeLogExtension) this.instance).hasSystemInfo();
            }

            @Override // p000.G07r1S, p000.Pya3MTG
            public /* bridge */ /* synthetic */ Pya3MTG internalMergeFrom(K6SP5uRv k6SP5uRv) {
                return super.internalMergeFrom((V1u4irID) k6SP5uRv);
            }

            @Override // p000.G07r1S, p000.Pya3MTG, p000.iCCvwEy
            public /* bridge */ /* synthetic */ Pya3MTG mergeFrom(KZyfnzK kZyfnzK, MKhzAcm mKhzAcm) {
                return super.mergeFrom(kZyfnzK, mKhzAcm);
            }

            public Builder mergeSolutionEvent(SolutionEvent solutionEvent) {
                copyOnWrite();
                ((MediaPipeLogExtension) this.instance).mergeSolutionEvent(solutionEvent);
                return this;
            }

            public Builder mergeSystemInfo(SystemInfo systemInfo) {
                copyOnWrite();
                ((MediaPipeLogExtension) this.instance).mergeSystemInfo(systemInfo);
                return this;
            }

            public Builder setSolutionEvent(SolutionEvent.Builder builder) {
                copyOnWrite();
                ((MediaPipeLogExtension) this.instance).setSolutionEvent((SolutionEvent) builder.build());
                return this;
            }

            public Builder setSystemInfo(SystemInfo.Builder builder) {
                copyOnWrite();
                ((MediaPipeLogExtension) this.instance).setSystemInfo((SystemInfo) builder.build());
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

            public /* synthetic */ Builder(C01441 c01441) {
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
            public /* bridge */ /* synthetic */ iCCvwEy m191mergeFrom(byte[] bArr, int i, int i2) {
                return super.mergeFrom(bArr, i, i2);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: collision with other method in class */
            public /* bridge */ /* synthetic */ iCCvwEy m192mergeFrom(byte[] bArr, int i, int i2, MKhzAcm mKhzAcm) {
                return super.mergeFrom(bArr, i, i2, mKhzAcm);
            }

            public /* bridge */ /* synthetic */ iCCvwEy mergeFrom(byte[] bArr, MKhzAcm mKhzAcm) {
                return super.mergeFrom(bArr, mKhzAcm);
            }

            public Builder setSolutionEvent(SolutionEvent solutionEvent) {
                copyOnWrite();
                ((MediaPipeLogExtension) this.instance).setSolutionEvent(solutionEvent);
                return this;
            }

            public Builder setSystemInfo(SystemInfo systemInfo) {
                copyOnWrite();
                ((MediaPipeLogExtension) this.instance).setSystemInfo(systemInfo);
                return this;
            }
        }

        public static Builder newBuilder(MediaPipeLogExtension mediaPipeLogExtension) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(mediaPipeLogExtension);
        }

        public static MediaPipeLogExtension parseDelimitedFrom(InputStream inputStream, MKhzAcm mKhzAcm) {
            return (MediaPipeLogExtension) V1u4irID.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, mKhzAcm);
        }

        public static MediaPipeLogExtension parseFrom(ByteBuffer byteBuffer, MKhzAcm mKhzAcm) {
            return (MediaPipeLogExtension) V1u4irID.parseFrom(DEFAULT_INSTANCE, byteBuffer, mKhzAcm);
        }

        public static MediaPipeLogExtension parseFrom(OHcOk oHcOk) {
            return (MediaPipeLogExtension) V1u4irID.parseFrom(DEFAULT_INSTANCE, oHcOk);
        }

        public static MediaPipeLogExtension parseFrom(OHcOk oHcOk, MKhzAcm mKhzAcm) {
            return (MediaPipeLogExtension) V1u4irID.parseFrom(DEFAULT_INSTANCE, oHcOk, mKhzAcm);
        }

        public static MediaPipeLogExtension parseFrom(byte[] bArr) {
            return (MediaPipeLogExtension) V1u4irID.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static MediaPipeLogExtension parseFrom(byte[] bArr, MKhzAcm mKhzAcm) {
            return (MediaPipeLogExtension) V1u4irID.parseFrom(DEFAULT_INSTANCE, bArr, mKhzAcm);
        }

        public static MediaPipeLogExtension parseFrom(InputStream inputStream) {
            return (MediaPipeLogExtension) V1u4irID.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static MediaPipeLogExtension parseFrom(InputStream inputStream, MKhzAcm mKhzAcm) {
            return (MediaPipeLogExtension) V1u4irID.parseFrom(DEFAULT_INSTANCE, inputStream, mKhzAcm);
        }

        public static MediaPipeLogExtension parseFrom(KZyfnzK kZyfnzK) {
            return (MediaPipeLogExtension) V1u4irID.parseFrom(DEFAULT_INSTANCE, kZyfnzK);
        }

        public static MediaPipeLogExtension parseFrom(KZyfnzK kZyfnzK, MKhzAcm mKhzAcm) {
            return (MediaPipeLogExtension) V1u4irID.parseFrom(DEFAULT_INSTANCE, kZyfnzK, mKhzAcm);
        }
    }

    public static final class SolutionError extends V1u4irID implements SolutionErrorOrBuilder {
        private static final SolutionError DEFAULT_INSTANCE;
        public static final int ERROR_CODE_FIELD_NUMBER = 1;
        private static volatile JXUfVj PARSER;
        private int bitField0_;
        private int errorCode_;

        static {
            SolutionError solutionError = new SolutionError();
            DEFAULT_INSTANCE = solutionError;
            V1u4irID.registerDefaultInstance(SolutionError.class, solutionError);
        }

        private SolutionError() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearErrorCode() {
            this.bitField0_ &= -2;
            this.errorCode_ = 0;
        }

        public static SolutionError getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static SolutionError parseDelimitedFrom(InputStream inputStream) {
            return (SolutionError) V1u4irID.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SolutionError parseFrom(ByteBuffer byteBuffer) {
            return (SolutionError) V1u4irID.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static JXUfVj parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setErrorCode(MediaPipeLoggingEnumsProto.ErrorCode errorCode) {
            this.errorCode_ = errorCode.getNumber();
            this.bitField0_ |= 1;
        }

        @Override // com.google.protobuf.V1u4irID
        public final Object dynamicMethod(mm4JTE mm4jte, Object obj, Object obj2) {
            JXUfVj u4mgnn;
            int iOrdinal = mm4jte.ordinal();
            C01441 c01441 = null;
            switch (iOrdinal) {
                case 0:
                    return (byte) 1;
                case 1:
                    return null;
                case 2:
                    return V1u4irID.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"bitField0_", "errorCode_", MediaPipeLoggingEnumsProto.ErrorCode.internalGetVerifier()});
                case 3:
                    return new SolutionError();
                case 4:
                    return new Builder(c01441);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    JXUfVj jXUfVj = PARSER;
                    if (jXUfVj != null) {
                        return jXUfVj;
                    }
                    synchronized (SolutionError.class) {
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

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionErrorOrBuilder
        public MediaPipeLoggingEnumsProto.ErrorCode getErrorCode() {
            MediaPipeLoggingEnumsProto.ErrorCode errorCodeForNumber = MediaPipeLoggingEnumsProto.ErrorCode.forNumber(this.errorCode_);
            return errorCodeForNumber == null ? MediaPipeLoggingEnumsProto.ErrorCode.ERROR_UNKNOWN : errorCodeForNumber;
        }

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionErrorOrBuilder
        public boolean hasErrorCode() {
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

        public static final class Builder extends G07r1S implements SolutionErrorOrBuilder {
            private Builder() {
                super(SolutionError.DEFAULT_INSTANCE);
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

            public Builder clearErrorCode() {
                copyOnWrite();
                ((SolutionError) this.instance).clearErrorCode();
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

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionErrorOrBuilder
            public MediaPipeLoggingEnumsProto.ErrorCode getErrorCode() {
                return ((SolutionError) this.instance).getErrorCode();
            }

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionErrorOrBuilder
            public boolean hasErrorCode() {
                return ((SolutionError) this.instance).hasErrorCode();
            }

            @Override // p000.G07r1S, p000.Pya3MTG
            public /* bridge */ /* synthetic */ Pya3MTG internalMergeFrom(K6SP5uRv k6SP5uRv) {
                return super.internalMergeFrom((V1u4irID) k6SP5uRv);
            }

            @Override // p000.G07r1S, p000.Pya3MTG, p000.iCCvwEy
            public /* bridge */ /* synthetic */ Pya3MTG mergeFrom(KZyfnzK kZyfnzK, MKhzAcm mKhzAcm) {
                return super.mergeFrom(kZyfnzK, mKhzAcm);
            }

            public Builder setErrorCode(MediaPipeLoggingEnumsProto.ErrorCode errorCode) {
                copyOnWrite();
                ((SolutionError) this.instance).setErrorCode(errorCode);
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

            public /* synthetic */ Builder(C01441 c01441) {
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
            public /* bridge */ /* synthetic */ iCCvwEy m193mergeFrom(byte[] bArr, int i, int i2) {
                return super.mergeFrom(bArr, i, i2);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: collision with other method in class */
            public /* bridge */ /* synthetic */ iCCvwEy m194mergeFrom(byte[] bArr, int i, int i2, MKhzAcm mKhzAcm) {
                return super.mergeFrom(bArr, i, i2, mKhzAcm);
            }

            public /* bridge */ /* synthetic */ iCCvwEy mergeFrom(byte[] bArr, MKhzAcm mKhzAcm) {
                return super.mergeFrom(bArr, mKhzAcm);
            }
        }

        public static Builder newBuilder(SolutionError solutionError) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(solutionError);
        }

        public static SolutionError parseDelimitedFrom(InputStream inputStream, MKhzAcm mKhzAcm) {
            return (SolutionError) V1u4irID.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, mKhzAcm);
        }

        public static SolutionError parseFrom(ByteBuffer byteBuffer, MKhzAcm mKhzAcm) {
            return (SolutionError) V1u4irID.parseFrom(DEFAULT_INSTANCE, byteBuffer, mKhzAcm);
        }

        public static SolutionError parseFrom(OHcOk oHcOk) {
            return (SolutionError) V1u4irID.parseFrom(DEFAULT_INSTANCE, oHcOk);
        }

        public static SolutionError parseFrom(OHcOk oHcOk, MKhzAcm mKhzAcm) {
            return (SolutionError) V1u4irID.parseFrom(DEFAULT_INSTANCE, oHcOk, mKhzAcm);
        }

        public static SolutionError parseFrom(byte[] bArr) {
            return (SolutionError) V1u4irID.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static SolutionError parseFrom(byte[] bArr, MKhzAcm mKhzAcm) {
            return (SolutionError) V1u4irID.parseFrom(DEFAULT_INSTANCE, bArr, mKhzAcm);
        }

        public static SolutionError parseFrom(InputStream inputStream) {
            return (SolutionError) V1u4irID.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SolutionError parseFrom(InputStream inputStream, MKhzAcm mKhzAcm) {
            return (SolutionError) V1u4irID.parseFrom(DEFAULT_INSTANCE, inputStream, mKhzAcm);
        }

        public static SolutionError parseFrom(KZyfnzK kZyfnzK) {
            return (SolutionError) V1u4irID.parseFrom(DEFAULT_INSTANCE, kZyfnzK);
        }

        public static SolutionError parseFrom(KZyfnzK kZyfnzK, MKhzAcm mKhzAcm) {
            return (SolutionError) V1u4irID.parseFrom(DEFAULT_INSTANCE, kZyfnzK, mKhzAcm);
        }
    }

    public static final class SolutionEvent extends V1u4irID implements SolutionEventOrBuilder {
        private static final SolutionEvent DEFAULT_INSTANCE;
        public static final int ERROR_DETAILS_FIELD_NUMBER = 6;
        public static final int EVENT_NAME_FIELD_NUMBER = 2;
        public static final int INVOCATION_REPORT_FIELD_NUMBER = 4;
        private static volatile JXUfVj PARSER = null;
        public static final int SESSION_CLONE_FIELD_NUMBER = 7;
        public static final int SESSION_END_FIELD_NUMBER = 5;
        public static final int SESSION_START_FIELD_NUMBER = 3;
        public static final int SOLUTION_NAME_FIELD_NUMBER = 1;
        private int bitField0_;
        private int eventDetailsCase_ = 0;
        private Object eventDetails_;
        private int eventName_;
        private int solutionName_;

        static {
            SolutionEvent solutionEvent = new SolutionEvent();
            DEFAULT_INSTANCE = solutionEvent;
            V1u4irID.registerDefaultInstance(SolutionEvent.class, solutionEvent);
        }

        private SolutionEvent() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearErrorDetails() {
            if (this.eventDetailsCase_ == 6) {
                this.eventDetailsCase_ = 0;
                this.eventDetails_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearEventDetails() {
            this.eventDetailsCase_ = 0;
            this.eventDetails_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearEventName() {
            this.bitField0_ &= -3;
            this.eventName_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearInvocationReport() {
            if (this.eventDetailsCase_ == 4) {
                this.eventDetailsCase_ = 0;
                this.eventDetails_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSessionClone() {
            if (this.eventDetailsCase_ == 7) {
                this.eventDetailsCase_ = 0;
                this.eventDetails_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSessionEnd() {
            if (this.eventDetailsCase_ == 5) {
                this.eventDetailsCase_ = 0;
                this.eventDetails_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSessionStart() {
            if (this.eventDetailsCase_ == 3) {
                this.eventDetailsCase_ = 0;
                this.eventDetails_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSolutionName() {
            this.bitField0_ &= -2;
            this.solutionName_ = 0;
        }

        public static SolutionEvent getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeErrorDetails(SolutionError solutionError) {
            solutionError.getClass();
            if (this.eventDetailsCase_ != 6 || this.eventDetails_ == SolutionError.getDefaultInstance()) {
                this.eventDetails_ = solutionError;
            } else {
                this.eventDetails_ = ((SolutionError.Builder) SolutionError.newBuilder((SolutionError) this.eventDetails_).mergeFrom((V1u4irID) solutionError)).buildPartial();
            }
            this.eventDetailsCase_ = 6;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeInvocationReport(SolutionInvocationReport solutionInvocationReport) {
            solutionInvocationReport.getClass();
            if (this.eventDetailsCase_ != 4 || this.eventDetails_ == SolutionInvocationReport.getDefaultInstance()) {
                this.eventDetails_ = solutionInvocationReport;
            } else {
                this.eventDetails_ = ((SolutionInvocationReport.Builder) SolutionInvocationReport.newBuilder((SolutionInvocationReport) this.eventDetails_).mergeFrom((V1u4irID) solutionInvocationReport)).buildPartial();
            }
            this.eventDetailsCase_ = 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeSessionClone(SolutionSessionClone solutionSessionClone) {
            solutionSessionClone.getClass();
            if (this.eventDetailsCase_ != 7 || this.eventDetails_ == SolutionSessionClone.getDefaultInstance()) {
                this.eventDetails_ = solutionSessionClone;
            } else {
                this.eventDetails_ = ((SolutionSessionClone.Builder) SolutionSessionClone.newBuilder((SolutionSessionClone) this.eventDetails_).mergeFrom((V1u4irID) solutionSessionClone)).buildPartial();
            }
            this.eventDetailsCase_ = 7;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeSessionEnd(SolutionSessionEnd solutionSessionEnd) {
            solutionSessionEnd.getClass();
            if (this.eventDetailsCase_ != 5 || this.eventDetails_ == SolutionSessionEnd.getDefaultInstance()) {
                this.eventDetails_ = solutionSessionEnd;
            } else {
                this.eventDetails_ = ((SolutionSessionEnd.Builder) SolutionSessionEnd.newBuilder((SolutionSessionEnd) this.eventDetails_).mergeFrom((V1u4irID) solutionSessionEnd)).buildPartial();
            }
            this.eventDetailsCase_ = 5;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeSessionStart(SolutionSessionStart solutionSessionStart) {
            solutionSessionStart.getClass();
            if (this.eventDetailsCase_ != 3 || this.eventDetails_ == SolutionSessionStart.getDefaultInstance()) {
                this.eventDetails_ = solutionSessionStart;
            } else {
                this.eventDetails_ = ((SolutionSessionStart.Builder) SolutionSessionStart.newBuilder((SolutionSessionStart) this.eventDetails_).mergeFrom((V1u4irID) solutionSessionStart)).buildPartial();
            }
            this.eventDetailsCase_ = 3;
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static SolutionEvent parseDelimitedFrom(InputStream inputStream) {
            return (SolutionEvent) V1u4irID.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SolutionEvent parseFrom(ByteBuffer byteBuffer) {
            return (SolutionEvent) V1u4irID.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static JXUfVj parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setErrorDetails(SolutionError solutionError) {
            solutionError.getClass();
            this.eventDetails_ = solutionError;
            this.eventDetailsCase_ = 6;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEventName(MediaPipeLoggingEnumsProto.EventName eventName) {
            this.eventName_ = eventName.getNumber();
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setInvocationReport(SolutionInvocationReport solutionInvocationReport) {
            solutionInvocationReport.getClass();
            this.eventDetails_ = solutionInvocationReport;
            this.eventDetailsCase_ = 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSessionClone(SolutionSessionClone solutionSessionClone) {
            solutionSessionClone.getClass();
            this.eventDetails_ = solutionSessionClone;
            this.eventDetailsCase_ = 7;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSessionEnd(SolutionSessionEnd solutionSessionEnd) {
            solutionSessionEnd.getClass();
            this.eventDetails_ = solutionSessionEnd;
            this.eventDetailsCase_ = 5;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSessionStart(SolutionSessionStart solutionSessionStart) {
            solutionSessionStart.getClass();
            this.eventDetails_ = solutionSessionStart;
            this.eventDetailsCase_ = 3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSolutionName(MediaPipeLoggingEnumsProto.SolutionName solutionName) {
            this.solutionName_ = solutionName.getNumber();
            this.bitField0_ |= 1;
        }

        @Override // com.google.protobuf.V1u4irID
        public final Object dynamicMethod(mm4JTE mm4jte, Object obj, Object obj2) {
            JXUfVj u4mgnn;
            int iOrdinal = mm4jte.ordinal();
            C01441 c01441 = null;
            switch (iOrdinal) {
                case 0:
                    return (byte) 1;
                case 1:
                    return null;
                case 2:
                    return V1u4irID.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0007\u0001\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006<\u0000\u0007<\u0000", new Object[]{"eventDetails_", "eventDetailsCase_", "bitField0_", "solutionName_", MediaPipeLoggingEnumsProto.SolutionName.internalGetVerifier(), "eventName_", MediaPipeLoggingEnumsProto.EventName.internalGetVerifier(), SolutionSessionStart.class, SolutionInvocationReport.class, SolutionSessionEnd.class, SolutionError.class, SolutionSessionClone.class});
                case 3:
                    return new SolutionEvent();
                case 4:
                    return new Builder(c01441);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    JXUfVj jXUfVj = PARSER;
                    if (jXUfVj != null) {
                        return jXUfVj;
                    }
                    synchronized (SolutionEvent.class) {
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

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionEventOrBuilder
        public SolutionError getErrorDetails() {
            return this.eventDetailsCase_ == 6 ? (SolutionError) this.eventDetails_ : SolutionError.getDefaultInstance();
        }

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionEventOrBuilder
        public EventDetailsCase getEventDetailsCase() {
            return EventDetailsCase.forNumber(this.eventDetailsCase_);
        }

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionEventOrBuilder
        public MediaPipeLoggingEnumsProto.EventName getEventName() {
            MediaPipeLoggingEnumsProto.EventName eventNameForNumber = MediaPipeLoggingEnumsProto.EventName.forNumber(this.eventName_);
            return eventNameForNumber == null ? MediaPipeLoggingEnumsProto.EventName.EVENT_START : eventNameForNumber;
        }

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionEventOrBuilder
        public SolutionInvocationReport getInvocationReport() {
            return this.eventDetailsCase_ == 4 ? (SolutionInvocationReport) this.eventDetails_ : SolutionInvocationReport.getDefaultInstance();
        }

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionEventOrBuilder
        public SolutionSessionClone getSessionClone() {
            return this.eventDetailsCase_ == 7 ? (SolutionSessionClone) this.eventDetails_ : SolutionSessionClone.getDefaultInstance();
        }

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionEventOrBuilder
        public SolutionSessionEnd getSessionEnd() {
            return this.eventDetailsCase_ == 5 ? (SolutionSessionEnd) this.eventDetails_ : SolutionSessionEnd.getDefaultInstance();
        }

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionEventOrBuilder
        public SolutionSessionStart getSessionStart() {
            return this.eventDetailsCase_ == 3 ? (SolutionSessionStart) this.eventDetails_ : SolutionSessionStart.getDefaultInstance();
        }

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionEventOrBuilder
        public MediaPipeLoggingEnumsProto.SolutionName getSolutionName() {
            MediaPipeLoggingEnumsProto.SolutionName solutionNameForNumber = MediaPipeLoggingEnumsProto.SolutionName.forNumber(this.solutionName_);
            return solutionNameForNumber == null ? MediaPipeLoggingEnumsProto.SolutionName.SOLUTION_UNKNOWN : solutionNameForNumber;
        }

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionEventOrBuilder
        public boolean hasErrorDetails() {
            return this.eventDetailsCase_ == 6;
        }

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionEventOrBuilder
        public boolean hasEventName() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionEventOrBuilder
        public boolean hasInvocationReport() {
            return this.eventDetailsCase_ == 4;
        }

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionEventOrBuilder
        public boolean hasSessionClone() {
            return this.eventDetailsCase_ == 7;
        }

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionEventOrBuilder
        public boolean hasSessionEnd() {
            return this.eventDetailsCase_ == 5;
        }

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionEventOrBuilder
        public boolean hasSessionStart() {
            return this.eventDetailsCase_ == 3;
        }

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionEventOrBuilder
        public boolean hasSolutionName() {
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

        public static final class Builder extends G07r1S implements SolutionEventOrBuilder {
            private Builder() {
                super(SolutionEvent.DEFAULT_INSTANCE);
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

            public Builder clearErrorDetails() {
                copyOnWrite();
                ((SolutionEvent) this.instance).clearErrorDetails();
                return this;
            }

            public Builder clearEventDetails() {
                copyOnWrite();
                ((SolutionEvent) this.instance).clearEventDetails();
                return this;
            }

            public Builder clearEventName() {
                copyOnWrite();
                ((SolutionEvent) this.instance).clearEventName();
                return this;
            }

            public Builder clearInvocationReport() {
                copyOnWrite();
                ((SolutionEvent) this.instance).clearInvocationReport();
                return this;
            }

            public Builder clearSessionClone() {
                copyOnWrite();
                ((SolutionEvent) this.instance).clearSessionClone();
                return this;
            }

            public Builder clearSessionEnd() {
                copyOnWrite();
                ((SolutionEvent) this.instance).clearSessionEnd();
                return this;
            }

            public Builder clearSessionStart() {
                copyOnWrite();
                ((SolutionEvent) this.instance).clearSessionStart();
                return this;
            }

            public Builder clearSolutionName() {
                copyOnWrite();
                ((SolutionEvent) this.instance).clearSolutionName();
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

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionEventOrBuilder
            public SolutionError getErrorDetails() {
                return ((SolutionEvent) this.instance).getErrorDetails();
            }

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionEventOrBuilder
            public EventDetailsCase getEventDetailsCase() {
                return ((SolutionEvent) this.instance).getEventDetailsCase();
            }

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionEventOrBuilder
            public MediaPipeLoggingEnumsProto.EventName getEventName() {
                return ((SolutionEvent) this.instance).getEventName();
            }

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionEventOrBuilder
            public SolutionInvocationReport getInvocationReport() {
                return ((SolutionEvent) this.instance).getInvocationReport();
            }

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionEventOrBuilder
            public SolutionSessionClone getSessionClone() {
                return ((SolutionEvent) this.instance).getSessionClone();
            }

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionEventOrBuilder
            public SolutionSessionEnd getSessionEnd() {
                return ((SolutionEvent) this.instance).getSessionEnd();
            }

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionEventOrBuilder
            public SolutionSessionStart getSessionStart() {
                return ((SolutionEvent) this.instance).getSessionStart();
            }

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionEventOrBuilder
            public MediaPipeLoggingEnumsProto.SolutionName getSolutionName() {
                return ((SolutionEvent) this.instance).getSolutionName();
            }

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionEventOrBuilder
            public boolean hasErrorDetails() {
                return ((SolutionEvent) this.instance).hasErrorDetails();
            }

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionEventOrBuilder
            public boolean hasEventName() {
                return ((SolutionEvent) this.instance).hasEventName();
            }

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionEventOrBuilder
            public boolean hasInvocationReport() {
                return ((SolutionEvent) this.instance).hasInvocationReport();
            }

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionEventOrBuilder
            public boolean hasSessionClone() {
                return ((SolutionEvent) this.instance).hasSessionClone();
            }

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionEventOrBuilder
            public boolean hasSessionEnd() {
                return ((SolutionEvent) this.instance).hasSessionEnd();
            }

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionEventOrBuilder
            public boolean hasSessionStart() {
                return ((SolutionEvent) this.instance).hasSessionStart();
            }

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionEventOrBuilder
            public boolean hasSolutionName() {
                return ((SolutionEvent) this.instance).hasSolutionName();
            }

            @Override // p000.G07r1S, p000.Pya3MTG
            public /* bridge */ /* synthetic */ Pya3MTG internalMergeFrom(K6SP5uRv k6SP5uRv) {
                return super.internalMergeFrom((V1u4irID) k6SP5uRv);
            }

            public Builder mergeErrorDetails(SolutionError solutionError) {
                copyOnWrite();
                ((SolutionEvent) this.instance).mergeErrorDetails(solutionError);
                return this;
            }

            @Override // p000.G07r1S, p000.Pya3MTG, p000.iCCvwEy
            public /* bridge */ /* synthetic */ Pya3MTG mergeFrom(KZyfnzK kZyfnzK, MKhzAcm mKhzAcm) {
                return super.mergeFrom(kZyfnzK, mKhzAcm);
            }

            public Builder mergeInvocationReport(SolutionInvocationReport solutionInvocationReport) {
                copyOnWrite();
                ((SolutionEvent) this.instance).mergeInvocationReport(solutionInvocationReport);
                return this;
            }

            public Builder mergeSessionClone(SolutionSessionClone solutionSessionClone) {
                copyOnWrite();
                ((SolutionEvent) this.instance).mergeSessionClone(solutionSessionClone);
                return this;
            }

            public Builder mergeSessionEnd(SolutionSessionEnd solutionSessionEnd) {
                copyOnWrite();
                ((SolutionEvent) this.instance).mergeSessionEnd(solutionSessionEnd);
                return this;
            }

            public Builder mergeSessionStart(SolutionSessionStart solutionSessionStart) {
                copyOnWrite();
                ((SolutionEvent) this.instance).mergeSessionStart(solutionSessionStart);
                return this;
            }

            public Builder setErrorDetails(SolutionError.Builder builder) {
                copyOnWrite();
                ((SolutionEvent) this.instance).setErrorDetails((SolutionError) builder.build());
                return this;
            }

            public Builder setEventName(MediaPipeLoggingEnumsProto.EventName eventName) {
                copyOnWrite();
                ((SolutionEvent) this.instance).setEventName(eventName);
                return this;
            }

            public Builder setInvocationReport(SolutionInvocationReport.Builder builder) {
                copyOnWrite();
                ((SolutionEvent) this.instance).setInvocationReport((SolutionInvocationReport) builder.build());
                return this;
            }

            public Builder setSessionClone(SolutionSessionClone.Builder builder) {
                copyOnWrite();
                ((SolutionEvent) this.instance).setSessionClone((SolutionSessionClone) builder.build());
                return this;
            }

            public Builder setSessionEnd(SolutionSessionEnd.Builder builder) {
                copyOnWrite();
                ((SolutionEvent) this.instance).setSessionEnd((SolutionSessionEnd) builder.build());
                return this;
            }

            public Builder setSessionStart(SolutionSessionStart.Builder builder) {
                copyOnWrite();
                ((SolutionEvent) this.instance).setSessionStart((SolutionSessionStart) builder.build());
                return this;
            }

            public Builder setSolutionName(MediaPipeLoggingEnumsProto.SolutionName solutionName) {
                copyOnWrite();
                ((SolutionEvent) this.instance).setSolutionName(solutionName);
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

            public /* synthetic */ Builder(C01441 c01441) {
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
            public /* bridge */ /* synthetic */ iCCvwEy m195mergeFrom(byte[] bArr, int i, int i2) {
                return super.mergeFrom(bArr, i, i2);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: collision with other method in class */
            public /* bridge */ /* synthetic */ iCCvwEy m196mergeFrom(byte[] bArr, int i, int i2, MKhzAcm mKhzAcm) {
                return super.mergeFrom(bArr, i, i2, mKhzAcm);
            }

            public /* bridge */ /* synthetic */ iCCvwEy mergeFrom(byte[] bArr, MKhzAcm mKhzAcm) {
                return super.mergeFrom(bArr, mKhzAcm);
            }

            public Builder setErrorDetails(SolutionError solutionError) {
                copyOnWrite();
                ((SolutionEvent) this.instance).setErrorDetails(solutionError);
                return this;
            }

            public Builder setInvocationReport(SolutionInvocationReport solutionInvocationReport) {
                copyOnWrite();
                ((SolutionEvent) this.instance).setInvocationReport(solutionInvocationReport);
                return this;
            }

            public Builder setSessionClone(SolutionSessionClone solutionSessionClone) {
                copyOnWrite();
                ((SolutionEvent) this.instance).setSessionClone(solutionSessionClone);
                return this;
            }

            public Builder setSessionEnd(SolutionSessionEnd solutionSessionEnd) {
                copyOnWrite();
                ((SolutionEvent) this.instance).setSessionEnd(solutionSessionEnd);
                return this;
            }

            public Builder setSessionStart(SolutionSessionStart solutionSessionStart) {
                copyOnWrite();
                ((SolutionEvent) this.instance).setSessionStart(solutionSessionStart);
                return this;
            }
        }

        public enum EventDetailsCase {
            SESSION_START(3),
            INVOCATION_REPORT(4),
            SESSION_END(5),
            ERROR_DETAILS(6),
            SESSION_CLONE(7),
            EVENTDETAILS_NOT_SET(0);

            private final int value;

            EventDetailsCase(int i) {
                this.value = i;
            }

            public static EventDetailsCase forNumber(int i) {
                if (i == 0) {
                    return EVENTDETAILS_NOT_SET;
                }
                if (i == 3) {
                    return SESSION_START;
                }
                if (i == 4) {
                    return INVOCATION_REPORT;
                }
                if (i == 5) {
                    return SESSION_END;
                }
                if (i == 6) {
                    return ERROR_DETAILS;
                }
                if (i != 7) {
                    return null;
                }
                return SESSION_CLONE;
            }

            public int getNumber() {
                return this.value;
            }

            @Deprecated
            public static EventDetailsCase valueOf(int i) {
                return forNumber(i);
            }
        }

        public static Builder newBuilder(SolutionEvent solutionEvent) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(solutionEvent);
        }

        public static SolutionEvent parseDelimitedFrom(InputStream inputStream, MKhzAcm mKhzAcm) {
            return (SolutionEvent) V1u4irID.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, mKhzAcm);
        }

        public static SolutionEvent parseFrom(ByteBuffer byteBuffer, MKhzAcm mKhzAcm) {
            return (SolutionEvent) V1u4irID.parseFrom(DEFAULT_INSTANCE, byteBuffer, mKhzAcm);
        }

        public static SolutionEvent parseFrom(OHcOk oHcOk) {
            return (SolutionEvent) V1u4irID.parseFrom(DEFAULT_INSTANCE, oHcOk);
        }

        public static SolutionEvent parseFrom(OHcOk oHcOk, MKhzAcm mKhzAcm) {
            return (SolutionEvent) V1u4irID.parseFrom(DEFAULT_INSTANCE, oHcOk, mKhzAcm);
        }

        public static SolutionEvent parseFrom(byte[] bArr) {
            return (SolutionEvent) V1u4irID.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static SolutionEvent parseFrom(byte[] bArr, MKhzAcm mKhzAcm) {
            return (SolutionEvent) V1u4irID.parseFrom(DEFAULT_INSTANCE, bArr, mKhzAcm);
        }

        public static SolutionEvent parseFrom(InputStream inputStream) {
            return (SolutionEvent) V1u4irID.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SolutionEvent parseFrom(InputStream inputStream, MKhzAcm mKhzAcm) {
            return (SolutionEvent) V1u4irID.parseFrom(DEFAULT_INSTANCE, inputStream, mKhzAcm);
        }

        public static SolutionEvent parseFrom(KZyfnzK kZyfnzK) {
            return (SolutionEvent) V1u4irID.parseFrom(DEFAULT_INSTANCE, kZyfnzK);
        }

        public static SolutionEvent parseFrom(KZyfnzK kZyfnzK, MKhzAcm mKhzAcm) {
            return (SolutionEvent) V1u4irID.parseFrom(DEFAULT_INSTANCE, kZyfnzK, mKhzAcm);
        }
    }

    public static final class SolutionInvocationCount extends V1u4irID implements SolutionInvocationCountOrBuilder {
        public static final int COUNT_FIELD_NUMBER = 2;
        private static final SolutionInvocationCount DEFAULT_INSTANCE;
        public static final int INPUT_DATA_TYPE_FIELD_NUMBER = 1;
        private static volatile JXUfVj PARSER;
        private int bitField0_;
        private long count_;
        private int inputDataType_;

        static {
            SolutionInvocationCount solutionInvocationCount = new SolutionInvocationCount();
            DEFAULT_INSTANCE = solutionInvocationCount;
            V1u4irID.registerDefaultInstance(SolutionInvocationCount.class, solutionInvocationCount);
        }

        private SolutionInvocationCount() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCount() {
            this.bitField0_ &= -3;
            this.count_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearInputDataType() {
            this.bitField0_ &= -2;
            this.inputDataType_ = 0;
        }

        public static SolutionInvocationCount getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static SolutionInvocationCount parseDelimitedFrom(InputStream inputStream) {
            return (SolutionInvocationCount) V1u4irID.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SolutionInvocationCount parseFrom(ByteBuffer byteBuffer) {
            return (SolutionInvocationCount) V1u4irID.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static JXUfVj parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCount(long j) {
            this.bitField0_ |= 2;
            this.count_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setInputDataType(MediaPipeLoggingEnumsProto.InputDataType inputDataType) {
            this.inputDataType_ = inputDataType.getNumber();
            this.bitField0_ |= 1;
        }

        @Override // com.google.protobuf.V1u4irID
        public final Object dynamicMethod(mm4JTE mm4jte, Object obj, Object obj2) {
            JXUfVj u4mgnn;
            int iOrdinal = mm4jte.ordinal();
            C01441 c01441 = null;
            switch (iOrdinal) {
                case 0:
                    return (byte) 1;
                case 1:
                    return null;
                case 2:
                    return V1u4irID.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဂ\u0001", new Object[]{"bitField0_", "inputDataType_", MediaPipeLoggingEnumsProto.InputDataType.internalGetVerifier(), "count_"});
                case 3:
                    return new SolutionInvocationCount();
                case 4:
                    return new Builder(c01441);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    JXUfVj jXUfVj = PARSER;
                    if (jXUfVj != null) {
                        return jXUfVj;
                    }
                    synchronized (SolutionInvocationCount.class) {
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

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionInvocationCountOrBuilder
        public long getCount() {
            return this.count_;
        }

        @Override // com.google.protobuf.V1u4irID, p000.ocRHAsFW
        public /* bridge */ /* synthetic */ fYtANAXOh getDefaultInstanceForType() {
            return getDefaultInstanceForType();
        }

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionInvocationCountOrBuilder
        public MediaPipeLoggingEnumsProto.InputDataType getInputDataType() {
            MediaPipeLoggingEnumsProto.InputDataType inputDataTypeForNumber = MediaPipeLoggingEnumsProto.InputDataType.forNumber(this.inputDataType_);
            return inputDataTypeForNumber == null ? MediaPipeLoggingEnumsProto.InputDataType.INPUT_TYPE_UNKNOWN : inputDataTypeForNumber;
        }

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionInvocationCountOrBuilder
        public boolean hasCount() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionInvocationCountOrBuilder
        public boolean hasInputDataType() {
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

        public static final class Builder extends G07r1S implements SolutionInvocationCountOrBuilder {
            private Builder() {
                super(SolutionInvocationCount.DEFAULT_INSTANCE);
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

            public Builder clearCount() {
                copyOnWrite();
                ((SolutionInvocationCount) this.instance).clearCount();
                return this;
            }

            public Builder clearInputDataType() {
                copyOnWrite();
                ((SolutionInvocationCount) this.instance).clearInputDataType();
                return this;
            }

            @Override // p000.G07r1S
            /* JADX INFO: renamed from: clone */
            public /* bridge */ /* synthetic */ Pya3MTG mo90clone() {
                return super.mo90clone();
            }

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionInvocationCountOrBuilder
            public long getCount() {
                return ((SolutionInvocationCount) this.instance).getCount();
            }

            @Override // p000.G07r1S, p000.ocRHAsFW
            public /* bridge */ /* synthetic */ fYtANAXOh getDefaultInstanceForType() {
                return super.getDefaultInstanceForType();
            }

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionInvocationCountOrBuilder
            public MediaPipeLoggingEnumsProto.InputDataType getInputDataType() {
                return ((SolutionInvocationCount) this.instance).getInputDataType();
            }

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionInvocationCountOrBuilder
            public boolean hasCount() {
                return ((SolutionInvocationCount) this.instance).hasCount();
            }

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionInvocationCountOrBuilder
            public boolean hasInputDataType() {
                return ((SolutionInvocationCount) this.instance).hasInputDataType();
            }

            @Override // p000.G07r1S, p000.Pya3MTG
            public /* bridge */ /* synthetic */ Pya3MTG internalMergeFrom(K6SP5uRv k6SP5uRv) {
                return super.internalMergeFrom((V1u4irID) k6SP5uRv);
            }

            @Override // p000.G07r1S, p000.Pya3MTG, p000.iCCvwEy
            public /* bridge */ /* synthetic */ Pya3MTG mergeFrom(KZyfnzK kZyfnzK, MKhzAcm mKhzAcm) {
                return super.mergeFrom(kZyfnzK, mKhzAcm);
            }

            public Builder setCount(long j) {
                copyOnWrite();
                ((SolutionInvocationCount) this.instance).setCount(j);
                return this;
            }

            public Builder setInputDataType(MediaPipeLoggingEnumsProto.InputDataType inputDataType) {
                copyOnWrite();
                ((SolutionInvocationCount) this.instance).setInputDataType(inputDataType);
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

            public /* synthetic */ Builder(C01441 c01441) {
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
            public /* bridge */ /* synthetic */ iCCvwEy m197mergeFrom(byte[] bArr, int i, int i2) {
                return super.mergeFrom(bArr, i, i2);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: collision with other method in class */
            public /* bridge */ /* synthetic */ iCCvwEy m198mergeFrom(byte[] bArr, int i, int i2, MKhzAcm mKhzAcm) {
                return super.mergeFrom(bArr, i, i2, mKhzAcm);
            }

            public /* bridge */ /* synthetic */ iCCvwEy mergeFrom(byte[] bArr, MKhzAcm mKhzAcm) {
                return super.mergeFrom(bArr, mKhzAcm);
            }
        }

        public static Builder newBuilder(SolutionInvocationCount solutionInvocationCount) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(solutionInvocationCount);
        }

        public static SolutionInvocationCount parseDelimitedFrom(InputStream inputStream, MKhzAcm mKhzAcm) {
            return (SolutionInvocationCount) V1u4irID.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, mKhzAcm);
        }

        public static SolutionInvocationCount parseFrom(ByteBuffer byteBuffer, MKhzAcm mKhzAcm) {
            return (SolutionInvocationCount) V1u4irID.parseFrom(DEFAULT_INSTANCE, byteBuffer, mKhzAcm);
        }

        public static SolutionInvocationCount parseFrom(OHcOk oHcOk) {
            return (SolutionInvocationCount) V1u4irID.parseFrom(DEFAULT_INSTANCE, oHcOk);
        }

        public static SolutionInvocationCount parseFrom(OHcOk oHcOk, MKhzAcm mKhzAcm) {
            return (SolutionInvocationCount) V1u4irID.parseFrom(DEFAULT_INSTANCE, oHcOk, mKhzAcm);
        }

        public static SolutionInvocationCount parseFrom(byte[] bArr) {
            return (SolutionInvocationCount) V1u4irID.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static SolutionInvocationCount parseFrom(byte[] bArr, MKhzAcm mKhzAcm) {
            return (SolutionInvocationCount) V1u4irID.parseFrom(DEFAULT_INSTANCE, bArr, mKhzAcm);
        }

        public static SolutionInvocationCount parseFrom(InputStream inputStream) {
            return (SolutionInvocationCount) V1u4irID.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SolutionInvocationCount parseFrom(InputStream inputStream, MKhzAcm mKhzAcm) {
            return (SolutionInvocationCount) V1u4irID.parseFrom(DEFAULT_INSTANCE, inputStream, mKhzAcm);
        }

        public static SolutionInvocationCount parseFrom(KZyfnzK kZyfnzK) {
            return (SolutionInvocationCount) V1u4irID.parseFrom(DEFAULT_INSTANCE, kZyfnzK);
        }

        public static SolutionInvocationCount parseFrom(KZyfnzK kZyfnzK, MKhzAcm mKhzAcm) {
            return (SolutionInvocationCount) V1u4irID.parseFrom(DEFAULT_INSTANCE, kZyfnzK, mKhzAcm);
        }
    }

    public static final class SolutionInvocationReport extends V1u4irID implements SolutionInvocationReportOrBuilder {
        private static final SolutionInvocationReport DEFAULT_INSTANCE;
        public static final int DROPPED_FIELD_NUMBER = 7;
        public static final int ELAPSED_TIME_MS_FIELD_NUMBER = 6;
        public static final int INVOCATION_COUNT_FIELD_NUMBER = 8;
        public static final int MODE_FIELD_NUMBER = 1;
        private static volatile JXUfVj PARSER = null;
        public static final int PIPELINE_AVERAGE_LATENCY_MS_FIELD_NUMBER = 4;
        public static final int PIPELINE_PEAK_LATENCY_MS_FIELD_NUMBER = 5;
        private int bitField0_;
        private long dropped_;
        private long elapsedTimeMs_;
        private ySi0j invocationCount_ = V1u4irID.emptyProtobufList();
        private int mode_;
        private long pipelineAverageLatencyMs_;
        private long pipelinePeakLatencyMs_;

        static {
            SolutionInvocationReport solutionInvocationReport = new SolutionInvocationReport();
            DEFAULT_INSTANCE = solutionInvocationReport;
            V1u4irID.registerDefaultInstance(SolutionInvocationReport.class, solutionInvocationReport);
        }

        private SolutionInvocationReport() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllInvocationCount(Iterable<? extends SolutionInvocationCount> iterable) {
            ensureInvocationCountIsMutable();
            K6SP5uRv.addAll(iterable, this.invocationCount_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addInvocationCount(SolutionInvocationCount solutionInvocationCount) {
            solutionInvocationCount.getClass();
            ensureInvocationCountIsMutable();
            this.invocationCount_.add(solutionInvocationCount);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDropped() {
            this.bitField0_ &= -17;
            this.dropped_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearElapsedTimeMs() {
            this.bitField0_ &= -9;
            this.elapsedTimeMs_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearInvocationCount() {
            this.invocationCount_ = V1u4irID.emptyProtobufList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMode() {
            this.bitField0_ &= -2;
            this.mode_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPipelineAverageLatencyMs() {
            this.bitField0_ &= -3;
            this.pipelineAverageLatencyMs_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPipelinePeakLatencyMs() {
            this.bitField0_ &= -5;
            this.pipelinePeakLatencyMs_ = 0L;
        }

        private void ensureInvocationCountIsMutable() {
            ySi0j ysi0j = this.invocationCount_;
            if (((bJD8g) ysi0j).ADIKda) {
                return;
            }
            this.invocationCount_ = V1u4irID.mutableCopy(ysi0j);
        }

        public static SolutionInvocationReport getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static SolutionInvocationReport parseDelimitedFrom(InputStream inputStream) {
            return (SolutionInvocationReport) V1u4irID.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SolutionInvocationReport parseFrom(ByteBuffer byteBuffer) {
            return (SolutionInvocationReport) V1u4irID.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static JXUfVj parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeInvocationCount(int i) {
            ensureInvocationCountIsMutable();
            this.invocationCount_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDropped(long j) {
            this.bitField0_ |= 16;
            this.dropped_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setElapsedTimeMs(long j) {
            this.bitField0_ |= 8;
            this.elapsedTimeMs_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setInvocationCount(int i, SolutionInvocationCount solutionInvocationCount) {
            solutionInvocationCount.getClass();
            ensureInvocationCountIsMutable();
            this.invocationCount_.set(i, solutionInvocationCount);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMode(MediaPipeLoggingEnumsProto.SolutionMode solutionMode) {
            this.mode_ = solutionMode.getNumber();
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPipelineAverageLatencyMs(long j) {
            this.bitField0_ |= 2;
            this.pipelineAverageLatencyMs_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPipelinePeakLatencyMs(long j) {
            this.bitField0_ |= 4;
            this.pipelinePeakLatencyMs_ = j;
        }

        @Override // com.google.protobuf.V1u4irID
        public final Object dynamicMethod(mm4JTE mm4jte, Object obj, Object obj2) {
            JXUfVj u4mgnn;
            int iOrdinal = mm4jte.ordinal();
            C01441 c01441 = null;
            switch (iOrdinal) {
                case 0:
                    return (byte) 1;
                case 1:
                    return null;
                case 2:
                    return V1u4irID.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0006\u0000\u0001\u0001\b\u0006\u0000\u0001\u0000\u0001᠌\u0000\u0004ဃ\u0001\u0005ဃ\u0002\u0006ဃ\u0003\u0007ဂ\u0004\b\u001b", new Object[]{"bitField0_", "mode_", MediaPipeLoggingEnumsProto.SolutionMode.internalGetVerifier(), "pipelineAverageLatencyMs_", "pipelinePeakLatencyMs_", "elapsedTimeMs_", "dropped_", "invocationCount_", SolutionInvocationCount.class});
                case 3:
                    return new SolutionInvocationReport();
                case 4:
                    return new Builder(c01441);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    JXUfVj jXUfVj = PARSER;
                    if (jXUfVj != null) {
                        return jXUfVj;
                    }
                    synchronized (SolutionInvocationReport.class) {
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

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionInvocationReportOrBuilder
        public long getDropped() {
            return this.dropped_;
        }

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionInvocationReportOrBuilder
        public long getElapsedTimeMs() {
            return this.elapsedTimeMs_;
        }

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionInvocationReportOrBuilder
        public SolutionInvocationCount getInvocationCount(int i) {
            return (SolutionInvocationCount) this.invocationCount_.get(i);
        }

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionInvocationReportOrBuilder
        public int getInvocationCountCount() {
            return this.invocationCount_.size();
        }

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionInvocationReportOrBuilder
        public List<SolutionInvocationCount> getInvocationCountList() {
            return this.invocationCount_;
        }

        public SolutionInvocationCountOrBuilder getInvocationCountOrBuilder(int i) {
            return (SolutionInvocationCountOrBuilder) this.invocationCount_.get(i);
        }

        public List<? extends SolutionInvocationCountOrBuilder> getInvocationCountOrBuilderList() {
            return this.invocationCount_;
        }

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionInvocationReportOrBuilder
        public MediaPipeLoggingEnumsProto.SolutionMode getMode() {
            MediaPipeLoggingEnumsProto.SolutionMode solutionModeForNumber = MediaPipeLoggingEnumsProto.SolutionMode.forNumber(this.mode_);
            return solutionModeForNumber == null ? MediaPipeLoggingEnumsProto.SolutionMode.MODE_UNKNOWN : solutionModeForNumber;
        }

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionInvocationReportOrBuilder
        public long getPipelineAverageLatencyMs() {
            return this.pipelineAverageLatencyMs_;
        }

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionInvocationReportOrBuilder
        public long getPipelinePeakLatencyMs() {
            return this.pipelinePeakLatencyMs_;
        }

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionInvocationReportOrBuilder
        public boolean hasDropped() {
            return (this.bitField0_ & 16) != 0;
        }

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionInvocationReportOrBuilder
        public boolean hasElapsedTimeMs() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionInvocationReportOrBuilder
        public boolean hasMode() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionInvocationReportOrBuilder
        public boolean hasPipelineAverageLatencyMs() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionInvocationReportOrBuilder
        public boolean hasPipelinePeakLatencyMs() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.google.protobuf.V1u4irID, p000.fYtANAXOh
        public /* bridge */ /* synthetic */ iCCvwEy newBuilderForType() {
            return newBuilderForType();
        }

        @Override // com.google.protobuf.V1u4irID, p000.fYtANAXOh
        public /* bridge */ /* synthetic */ iCCvwEy toBuilder() {
            return toBuilder();
        }

        public static final class Builder extends G07r1S implements SolutionInvocationReportOrBuilder {
            private Builder() {
                super(SolutionInvocationReport.DEFAULT_INSTANCE);
            }

            public Builder addAllInvocationCount(Iterable<? extends SolutionInvocationCount> iterable) {
                copyOnWrite();
                ((SolutionInvocationReport) this.instance).addAllInvocationCount(iterable);
                return this;
            }

            public Builder addInvocationCount(SolutionInvocationCount.Builder builder) {
                copyOnWrite();
                ((SolutionInvocationReport) this.instance).addInvocationCount((SolutionInvocationCount) builder.build());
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

            public Builder clearDropped() {
                copyOnWrite();
                ((SolutionInvocationReport) this.instance).clearDropped();
                return this;
            }

            public Builder clearElapsedTimeMs() {
                copyOnWrite();
                ((SolutionInvocationReport) this.instance).clearElapsedTimeMs();
                return this;
            }

            public Builder clearInvocationCount() {
                copyOnWrite();
                ((SolutionInvocationReport) this.instance).clearInvocationCount();
                return this;
            }

            public Builder clearMode() {
                copyOnWrite();
                ((SolutionInvocationReport) this.instance).clearMode();
                return this;
            }

            public Builder clearPipelineAverageLatencyMs() {
                copyOnWrite();
                ((SolutionInvocationReport) this.instance).clearPipelineAverageLatencyMs();
                return this;
            }

            public Builder clearPipelinePeakLatencyMs() {
                copyOnWrite();
                ((SolutionInvocationReport) this.instance).clearPipelinePeakLatencyMs();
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

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionInvocationReportOrBuilder
            public long getDropped() {
                return ((SolutionInvocationReport) this.instance).getDropped();
            }

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionInvocationReportOrBuilder
            public long getElapsedTimeMs() {
                return ((SolutionInvocationReport) this.instance).getElapsedTimeMs();
            }

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionInvocationReportOrBuilder
            public SolutionInvocationCount getInvocationCount(int i) {
                return ((SolutionInvocationReport) this.instance).getInvocationCount(i);
            }

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionInvocationReportOrBuilder
            public int getInvocationCountCount() {
                return ((SolutionInvocationReport) this.instance).getInvocationCountCount();
            }

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionInvocationReportOrBuilder
            public List<SolutionInvocationCount> getInvocationCountList() {
                return Collections.unmodifiableList(((SolutionInvocationReport) this.instance).getInvocationCountList());
            }

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionInvocationReportOrBuilder
            public MediaPipeLoggingEnumsProto.SolutionMode getMode() {
                return ((SolutionInvocationReport) this.instance).getMode();
            }

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionInvocationReportOrBuilder
            public long getPipelineAverageLatencyMs() {
                return ((SolutionInvocationReport) this.instance).getPipelineAverageLatencyMs();
            }

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionInvocationReportOrBuilder
            public long getPipelinePeakLatencyMs() {
                return ((SolutionInvocationReport) this.instance).getPipelinePeakLatencyMs();
            }

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionInvocationReportOrBuilder
            public boolean hasDropped() {
                return ((SolutionInvocationReport) this.instance).hasDropped();
            }

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionInvocationReportOrBuilder
            public boolean hasElapsedTimeMs() {
                return ((SolutionInvocationReport) this.instance).hasElapsedTimeMs();
            }

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionInvocationReportOrBuilder
            public boolean hasMode() {
                return ((SolutionInvocationReport) this.instance).hasMode();
            }

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionInvocationReportOrBuilder
            public boolean hasPipelineAverageLatencyMs() {
                return ((SolutionInvocationReport) this.instance).hasPipelineAverageLatencyMs();
            }

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionInvocationReportOrBuilder
            public boolean hasPipelinePeakLatencyMs() {
                return ((SolutionInvocationReport) this.instance).hasPipelinePeakLatencyMs();
            }

            @Override // p000.G07r1S, p000.Pya3MTG
            public /* bridge */ /* synthetic */ Pya3MTG internalMergeFrom(K6SP5uRv k6SP5uRv) {
                return super.internalMergeFrom((V1u4irID) k6SP5uRv);
            }

            @Override // p000.G07r1S, p000.Pya3MTG, p000.iCCvwEy
            public /* bridge */ /* synthetic */ Pya3MTG mergeFrom(KZyfnzK kZyfnzK, MKhzAcm mKhzAcm) {
                return super.mergeFrom(kZyfnzK, mKhzAcm);
            }

            public Builder removeInvocationCount(int i) {
                copyOnWrite();
                ((SolutionInvocationReport) this.instance).removeInvocationCount(i);
                return this;
            }

            public Builder setDropped(long j) {
                copyOnWrite();
                ((SolutionInvocationReport) this.instance).setDropped(j);
                return this;
            }

            public Builder setElapsedTimeMs(long j) {
                copyOnWrite();
                ((SolutionInvocationReport) this.instance).setElapsedTimeMs(j);
                return this;
            }

            public Builder setInvocationCount(int i, SolutionInvocationCount.Builder builder) {
                copyOnWrite();
                ((SolutionInvocationReport) this.instance).setInvocationCount(i, (SolutionInvocationCount) builder.build());
                return this;
            }

            public Builder setMode(MediaPipeLoggingEnumsProto.SolutionMode solutionMode) {
                copyOnWrite();
                ((SolutionInvocationReport) this.instance).setMode(solutionMode);
                return this;
            }

            public Builder setPipelineAverageLatencyMs(long j) {
                copyOnWrite();
                ((SolutionInvocationReport) this.instance).setPipelineAverageLatencyMs(j);
                return this;
            }

            public Builder setPipelinePeakLatencyMs(long j) {
                copyOnWrite();
                ((SolutionInvocationReport) this.instance).setPipelinePeakLatencyMs(j);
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

            public /* synthetic */ Builder(C01441 c01441) {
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
            public /* bridge */ /* synthetic */ iCCvwEy m199mergeFrom(byte[] bArr, int i, int i2) {
                return super.mergeFrom(bArr, i, i2);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: collision with other method in class */
            public /* bridge */ /* synthetic */ iCCvwEy m200mergeFrom(byte[] bArr, int i, int i2, MKhzAcm mKhzAcm) {
                return super.mergeFrom(bArr, i, i2, mKhzAcm);
            }

            public Builder addInvocationCount(int i, SolutionInvocationCount solutionInvocationCount) {
                copyOnWrite();
                ((SolutionInvocationReport) this.instance).addInvocationCount(i, solutionInvocationCount);
                return this;
            }

            public /* bridge */ /* synthetic */ iCCvwEy mergeFrom(byte[] bArr, MKhzAcm mKhzAcm) {
                return super.mergeFrom(bArr, mKhzAcm);
            }

            public Builder setInvocationCount(int i, SolutionInvocationCount solutionInvocationCount) {
                copyOnWrite();
                ((SolutionInvocationReport) this.instance).setInvocationCount(i, solutionInvocationCount);
                return this;
            }

            public Builder addInvocationCount(SolutionInvocationCount solutionInvocationCount) {
                copyOnWrite();
                ((SolutionInvocationReport) this.instance).addInvocationCount(solutionInvocationCount);
                return this;
            }

            public Builder addInvocationCount(int i, SolutionInvocationCount.Builder builder) {
                copyOnWrite();
                ((SolutionInvocationReport) this.instance).addInvocationCount(i, (SolutionInvocationCount) builder.build());
                return this;
            }
        }

        public static Builder newBuilder(SolutionInvocationReport solutionInvocationReport) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(solutionInvocationReport);
        }

        public static SolutionInvocationReport parseDelimitedFrom(InputStream inputStream, MKhzAcm mKhzAcm) {
            return (SolutionInvocationReport) V1u4irID.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, mKhzAcm);
        }

        public static SolutionInvocationReport parseFrom(ByteBuffer byteBuffer, MKhzAcm mKhzAcm) {
            return (SolutionInvocationReport) V1u4irID.parseFrom(DEFAULT_INSTANCE, byteBuffer, mKhzAcm);
        }

        public static SolutionInvocationReport parseFrom(OHcOk oHcOk) {
            return (SolutionInvocationReport) V1u4irID.parseFrom(DEFAULT_INSTANCE, oHcOk);
        }

        public static SolutionInvocationReport parseFrom(OHcOk oHcOk, MKhzAcm mKhzAcm) {
            return (SolutionInvocationReport) V1u4irID.parseFrom(DEFAULT_INSTANCE, oHcOk, mKhzAcm);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addInvocationCount(int i, SolutionInvocationCount solutionInvocationCount) {
            solutionInvocationCount.getClass();
            ensureInvocationCountIsMutable();
            this.invocationCount_.add(i, solutionInvocationCount);
        }

        public static SolutionInvocationReport parseFrom(byte[] bArr) {
            return (SolutionInvocationReport) V1u4irID.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static SolutionInvocationReport parseFrom(byte[] bArr, MKhzAcm mKhzAcm) {
            return (SolutionInvocationReport) V1u4irID.parseFrom(DEFAULT_INSTANCE, bArr, mKhzAcm);
        }

        public static SolutionInvocationReport parseFrom(InputStream inputStream) {
            return (SolutionInvocationReport) V1u4irID.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SolutionInvocationReport parseFrom(InputStream inputStream, MKhzAcm mKhzAcm) {
            return (SolutionInvocationReport) V1u4irID.parseFrom(DEFAULT_INSTANCE, inputStream, mKhzAcm);
        }

        public static SolutionInvocationReport parseFrom(KZyfnzK kZyfnzK) {
            return (SolutionInvocationReport) V1u4irID.parseFrom(DEFAULT_INSTANCE, kZyfnzK);
        }

        public static SolutionInvocationReport parseFrom(KZyfnzK kZyfnzK, MKhzAcm mKhzAcm) {
            return (SolutionInvocationReport) V1u4irID.parseFrom(DEFAULT_INSTANCE, kZyfnzK, mKhzAcm);
        }
    }

    public static final class SolutionSessionClone extends V1u4irID implements SolutionSessionCloneOrBuilder {
        private static final SolutionSessionClone DEFAULT_INSTANCE;
        public static final int GRAPH_NAME_FIELD_NUMBER = 2;
        public static final int INIT_LATENCY_MS_FIELD_NUMBER = 3;
        public static final int MODE_FIELD_NUMBER = 1;
        private static volatile JXUfVj PARSER;
        private int bitField0_;
        private String graphName_ = "";
        private long initLatencyMs_;
        private int mode_;

        static {
            SolutionSessionClone solutionSessionClone = new SolutionSessionClone();
            DEFAULT_INSTANCE = solutionSessionClone;
            V1u4irID.registerDefaultInstance(SolutionSessionClone.class, solutionSessionClone);
        }

        private SolutionSessionClone() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearGraphName() {
            this.bitField0_ &= -3;
            this.graphName_ = getDefaultInstance().getGraphName();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearInitLatencyMs() {
            this.bitField0_ &= -5;
            this.initLatencyMs_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMode() {
            this.bitField0_ &= -2;
            this.mode_ = 0;
        }

        public static SolutionSessionClone getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static SolutionSessionClone parseDelimitedFrom(InputStream inputStream) {
            return (SolutionSessionClone) V1u4irID.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SolutionSessionClone parseFrom(ByteBuffer byteBuffer) {
            return (SolutionSessionClone) V1u4irID.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static JXUfVj parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setGraphName(String str) {
            str.getClass();
            this.bitField0_ |= 2;
            this.graphName_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setGraphNameBytes(OHcOk oHcOk) {
            this.graphName_ = oHcOk.rGxYDgGQl();
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setInitLatencyMs(long j) {
            this.bitField0_ |= 4;
            this.initLatencyMs_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMode(MediaPipeLoggingEnumsProto.SolutionMode solutionMode) {
            this.mode_ = solutionMode.getNumber();
            this.bitField0_ |= 1;
        }

        @Override // com.google.protobuf.V1u4irID
        public final Object dynamicMethod(mm4JTE mm4jte, Object obj, Object obj2) {
            JXUfVj u4mgnn;
            int iOrdinal = mm4jte.ordinal();
            C01441 c01441 = null;
            switch (iOrdinal) {
                case 0:
                    return (byte) 1;
                case 1:
                    return null;
                case 2:
                    return V1u4irID.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003ဃ\u0002", new Object[]{"bitField0_", "mode_", MediaPipeLoggingEnumsProto.SolutionMode.internalGetVerifier(), "graphName_", "initLatencyMs_"});
                case 3:
                    return new SolutionSessionClone();
                case 4:
                    return new Builder(c01441);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    JXUfVj jXUfVj = PARSER;
                    if (jXUfVj != null) {
                        return jXUfVj;
                    }
                    synchronized (SolutionSessionClone.class) {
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

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionSessionCloneOrBuilder
        public String getGraphName() {
            return this.graphName_;
        }

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionSessionCloneOrBuilder
        public OHcOk getGraphNameBytes() {
            return OHcOk.ETXmI(this.graphName_);
        }

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionSessionCloneOrBuilder
        public long getInitLatencyMs() {
            return this.initLatencyMs_;
        }

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionSessionCloneOrBuilder
        public MediaPipeLoggingEnumsProto.SolutionMode getMode() {
            MediaPipeLoggingEnumsProto.SolutionMode solutionModeForNumber = MediaPipeLoggingEnumsProto.SolutionMode.forNumber(this.mode_);
            return solutionModeForNumber == null ? MediaPipeLoggingEnumsProto.SolutionMode.MODE_UNKNOWN : solutionModeForNumber;
        }

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionSessionCloneOrBuilder
        public boolean hasGraphName() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionSessionCloneOrBuilder
        public boolean hasInitLatencyMs() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionSessionCloneOrBuilder
        public boolean hasMode() {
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

        public static final class Builder extends G07r1S implements SolutionSessionCloneOrBuilder {
            private Builder() {
                super(SolutionSessionClone.DEFAULT_INSTANCE);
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

            public Builder clearGraphName() {
                copyOnWrite();
                ((SolutionSessionClone) this.instance).clearGraphName();
                return this;
            }

            public Builder clearInitLatencyMs() {
                copyOnWrite();
                ((SolutionSessionClone) this.instance).clearInitLatencyMs();
                return this;
            }

            public Builder clearMode() {
                copyOnWrite();
                ((SolutionSessionClone) this.instance).clearMode();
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

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionSessionCloneOrBuilder
            public String getGraphName() {
                return ((SolutionSessionClone) this.instance).getGraphName();
            }

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionSessionCloneOrBuilder
            public OHcOk getGraphNameBytes() {
                return ((SolutionSessionClone) this.instance).getGraphNameBytes();
            }

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionSessionCloneOrBuilder
            public long getInitLatencyMs() {
                return ((SolutionSessionClone) this.instance).getInitLatencyMs();
            }

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionSessionCloneOrBuilder
            public MediaPipeLoggingEnumsProto.SolutionMode getMode() {
                return ((SolutionSessionClone) this.instance).getMode();
            }

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionSessionCloneOrBuilder
            public boolean hasGraphName() {
                return ((SolutionSessionClone) this.instance).hasGraphName();
            }

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionSessionCloneOrBuilder
            public boolean hasInitLatencyMs() {
                return ((SolutionSessionClone) this.instance).hasInitLatencyMs();
            }

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionSessionCloneOrBuilder
            public boolean hasMode() {
                return ((SolutionSessionClone) this.instance).hasMode();
            }

            @Override // p000.G07r1S, p000.Pya3MTG
            public /* bridge */ /* synthetic */ Pya3MTG internalMergeFrom(K6SP5uRv k6SP5uRv) {
                return super.internalMergeFrom((V1u4irID) k6SP5uRv);
            }

            @Override // p000.G07r1S, p000.Pya3MTG, p000.iCCvwEy
            public /* bridge */ /* synthetic */ Pya3MTG mergeFrom(KZyfnzK kZyfnzK, MKhzAcm mKhzAcm) {
                return super.mergeFrom(kZyfnzK, mKhzAcm);
            }

            public Builder setGraphName(String str) {
                copyOnWrite();
                ((SolutionSessionClone) this.instance).setGraphName(str);
                return this;
            }

            public Builder setGraphNameBytes(OHcOk oHcOk) {
                copyOnWrite();
                ((SolutionSessionClone) this.instance).setGraphNameBytes(oHcOk);
                return this;
            }

            public Builder setInitLatencyMs(long j) {
                copyOnWrite();
                ((SolutionSessionClone) this.instance).setInitLatencyMs(j);
                return this;
            }

            public Builder setMode(MediaPipeLoggingEnumsProto.SolutionMode solutionMode) {
                copyOnWrite();
                ((SolutionSessionClone) this.instance).setMode(solutionMode);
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

            public /* synthetic */ Builder(C01441 c01441) {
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
            public /* bridge */ /* synthetic */ iCCvwEy m201mergeFrom(byte[] bArr, int i, int i2) {
                return super.mergeFrom(bArr, i, i2);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: collision with other method in class */
            public /* bridge */ /* synthetic */ iCCvwEy m202mergeFrom(byte[] bArr, int i, int i2, MKhzAcm mKhzAcm) {
                return super.mergeFrom(bArr, i, i2, mKhzAcm);
            }

            public /* bridge */ /* synthetic */ iCCvwEy mergeFrom(byte[] bArr, MKhzAcm mKhzAcm) {
                return super.mergeFrom(bArr, mKhzAcm);
            }
        }

        public static Builder newBuilder(SolutionSessionClone solutionSessionClone) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(solutionSessionClone);
        }

        public static SolutionSessionClone parseDelimitedFrom(InputStream inputStream, MKhzAcm mKhzAcm) {
            return (SolutionSessionClone) V1u4irID.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, mKhzAcm);
        }

        public static SolutionSessionClone parseFrom(ByteBuffer byteBuffer, MKhzAcm mKhzAcm) {
            return (SolutionSessionClone) V1u4irID.parseFrom(DEFAULT_INSTANCE, byteBuffer, mKhzAcm);
        }

        public static SolutionSessionClone parseFrom(OHcOk oHcOk) {
            return (SolutionSessionClone) V1u4irID.parseFrom(DEFAULT_INSTANCE, oHcOk);
        }

        public static SolutionSessionClone parseFrom(OHcOk oHcOk, MKhzAcm mKhzAcm) {
            return (SolutionSessionClone) V1u4irID.parseFrom(DEFAULT_INSTANCE, oHcOk, mKhzAcm);
        }

        public static SolutionSessionClone parseFrom(byte[] bArr) {
            return (SolutionSessionClone) V1u4irID.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static SolutionSessionClone parseFrom(byte[] bArr, MKhzAcm mKhzAcm) {
            return (SolutionSessionClone) V1u4irID.parseFrom(DEFAULT_INSTANCE, bArr, mKhzAcm);
        }

        public static SolutionSessionClone parseFrom(InputStream inputStream) {
            return (SolutionSessionClone) V1u4irID.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SolutionSessionClone parseFrom(InputStream inputStream, MKhzAcm mKhzAcm) {
            return (SolutionSessionClone) V1u4irID.parseFrom(DEFAULT_INSTANCE, inputStream, mKhzAcm);
        }

        public static SolutionSessionClone parseFrom(KZyfnzK kZyfnzK) {
            return (SolutionSessionClone) V1u4irID.parseFrom(DEFAULT_INSTANCE, kZyfnzK);
        }

        public static SolutionSessionClone parseFrom(KZyfnzK kZyfnzK, MKhzAcm mKhzAcm) {
            return (SolutionSessionClone) V1u4irID.parseFrom(DEFAULT_INSTANCE, kZyfnzK, mKhzAcm);
        }
    }

    public static final class SolutionSessionEnd extends V1u4irID implements SolutionSessionEndOrBuilder {
        private static final SolutionSessionEnd DEFAULT_INSTANCE;
        public static final int INVOCATION_REPORT_FIELD_NUMBER = 2;
        private static volatile JXUfVj PARSER;
        private int bitField0_;
        private SolutionInvocationReport invocationReport_;

        static {
            SolutionSessionEnd solutionSessionEnd = new SolutionSessionEnd();
            DEFAULT_INSTANCE = solutionSessionEnd;
            V1u4irID.registerDefaultInstance(SolutionSessionEnd.class, solutionSessionEnd);
        }

        private SolutionSessionEnd() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearInvocationReport() {
            this.invocationReport_ = null;
            this.bitField0_ &= -2;
        }

        public static SolutionSessionEnd getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeInvocationReport(SolutionInvocationReport solutionInvocationReport) {
            solutionInvocationReport.getClass();
            SolutionInvocationReport solutionInvocationReport2 = this.invocationReport_;
            if (solutionInvocationReport2 == null || solutionInvocationReport2 == SolutionInvocationReport.getDefaultInstance()) {
                this.invocationReport_ = solutionInvocationReport;
            } else {
                this.invocationReport_ = (SolutionInvocationReport) ((SolutionInvocationReport.Builder) SolutionInvocationReport.newBuilder(this.invocationReport_).mergeFrom((V1u4irID) solutionInvocationReport)).buildPartial();
            }
            this.bitField0_ |= 1;
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static SolutionSessionEnd parseDelimitedFrom(InputStream inputStream) {
            return (SolutionSessionEnd) V1u4irID.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SolutionSessionEnd parseFrom(ByteBuffer byteBuffer) {
            return (SolutionSessionEnd) V1u4irID.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static JXUfVj parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setInvocationReport(SolutionInvocationReport solutionInvocationReport) {
            solutionInvocationReport.getClass();
            this.invocationReport_ = solutionInvocationReport;
            this.bitField0_ |= 1;
        }

        @Override // com.google.protobuf.V1u4irID
        public final Object dynamicMethod(mm4JTE mm4jte, Object obj, Object obj2) {
            JXUfVj u4mgnn;
            int iOrdinal = mm4jte.ordinal();
            C01441 c01441 = null;
            switch (iOrdinal) {
                case 0:
                    return (byte) 1;
                case 1:
                    return null;
                case 2:
                    return V1u4irID.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0001\u0002\u0002\u0001\u0000\u0000\u0000\u0002ဉ\u0000", new Object[]{"bitField0_", "invocationReport_"});
                case 3:
                    return new SolutionSessionEnd();
                case 4:
                    return new Builder(c01441);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    JXUfVj jXUfVj = PARSER;
                    if (jXUfVj != null) {
                        return jXUfVj;
                    }
                    synchronized (SolutionSessionEnd.class) {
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

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionSessionEndOrBuilder
        public SolutionInvocationReport getInvocationReport() {
            SolutionInvocationReport solutionInvocationReport = this.invocationReport_;
            return solutionInvocationReport == null ? SolutionInvocationReport.getDefaultInstance() : solutionInvocationReport;
        }

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionSessionEndOrBuilder
        public boolean hasInvocationReport() {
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

        public static final class Builder extends G07r1S implements SolutionSessionEndOrBuilder {
            private Builder() {
                super(SolutionSessionEnd.DEFAULT_INSTANCE);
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

            public Builder clearInvocationReport() {
                copyOnWrite();
                ((SolutionSessionEnd) this.instance).clearInvocationReport();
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

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionSessionEndOrBuilder
            public SolutionInvocationReport getInvocationReport() {
                return ((SolutionSessionEnd) this.instance).getInvocationReport();
            }

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionSessionEndOrBuilder
            public boolean hasInvocationReport() {
                return ((SolutionSessionEnd) this.instance).hasInvocationReport();
            }

            @Override // p000.G07r1S, p000.Pya3MTG
            public /* bridge */ /* synthetic */ Pya3MTG internalMergeFrom(K6SP5uRv k6SP5uRv) {
                return super.internalMergeFrom((V1u4irID) k6SP5uRv);
            }

            @Override // p000.G07r1S, p000.Pya3MTG, p000.iCCvwEy
            public /* bridge */ /* synthetic */ Pya3MTG mergeFrom(KZyfnzK kZyfnzK, MKhzAcm mKhzAcm) {
                return super.mergeFrom(kZyfnzK, mKhzAcm);
            }

            public Builder mergeInvocationReport(SolutionInvocationReport solutionInvocationReport) {
                copyOnWrite();
                ((SolutionSessionEnd) this.instance).mergeInvocationReport(solutionInvocationReport);
                return this;
            }

            public Builder setInvocationReport(SolutionInvocationReport.Builder builder) {
                copyOnWrite();
                ((SolutionSessionEnd) this.instance).setInvocationReport((SolutionInvocationReport) builder.build());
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

            public /* synthetic */ Builder(C01441 c01441) {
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
            public /* bridge */ /* synthetic */ iCCvwEy m203mergeFrom(byte[] bArr, int i, int i2) {
                return super.mergeFrom(bArr, i, i2);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: collision with other method in class */
            public /* bridge */ /* synthetic */ iCCvwEy m204mergeFrom(byte[] bArr, int i, int i2, MKhzAcm mKhzAcm) {
                return super.mergeFrom(bArr, i, i2, mKhzAcm);
            }

            public /* bridge */ /* synthetic */ iCCvwEy mergeFrom(byte[] bArr, MKhzAcm mKhzAcm) {
                return super.mergeFrom(bArr, mKhzAcm);
            }

            public Builder setInvocationReport(SolutionInvocationReport solutionInvocationReport) {
                copyOnWrite();
                ((SolutionSessionEnd) this.instance).setInvocationReport(solutionInvocationReport);
                return this;
            }
        }

        public static Builder newBuilder(SolutionSessionEnd solutionSessionEnd) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(solutionSessionEnd);
        }

        public static SolutionSessionEnd parseDelimitedFrom(InputStream inputStream, MKhzAcm mKhzAcm) {
            return (SolutionSessionEnd) V1u4irID.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, mKhzAcm);
        }

        public static SolutionSessionEnd parseFrom(ByteBuffer byteBuffer, MKhzAcm mKhzAcm) {
            return (SolutionSessionEnd) V1u4irID.parseFrom(DEFAULT_INSTANCE, byteBuffer, mKhzAcm);
        }

        public static SolutionSessionEnd parseFrom(OHcOk oHcOk) {
            return (SolutionSessionEnd) V1u4irID.parseFrom(DEFAULT_INSTANCE, oHcOk);
        }

        public static SolutionSessionEnd parseFrom(OHcOk oHcOk, MKhzAcm mKhzAcm) {
            return (SolutionSessionEnd) V1u4irID.parseFrom(DEFAULT_INSTANCE, oHcOk, mKhzAcm);
        }

        public static SolutionSessionEnd parseFrom(byte[] bArr) {
            return (SolutionSessionEnd) V1u4irID.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static SolutionSessionEnd parseFrom(byte[] bArr, MKhzAcm mKhzAcm) {
            return (SolutionSessionEnd) V1u4irID.parseFrom(DEFAULT_INSTANCE, bArr, mKhzAcm);
        }

        public static SolutionSessionEnd parseFrom(InputStream inputStream) {
            return (SolutionSessionEnd) V1u4irID.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SolutionSessionEnd parseFrom(InputStream inputStream, MKhzAcm mKhzAcm) {
            return (SolutionSessionEnd) V1u4irID.parseFrom(DEFAULT_INSTANCE, inputStream, mKhzAcm);
        }

        public static SolutionSessionEnd parseFrom(KZyfnzK kZyfnzK) {
            return (SolutionSessionEnd) V1u4irID.parseFrom(DEFAULT_INSTANCE, kZyfnzK);
        }

        public static SolutionSessionEnd parseFrom(KZyfnzK kZyfnzK, MKhzAcm mKhzAcm) {
            return (SolutionSessionEnd) V1u4irID.parseFrom(DEFAULT_INSTANCE, kZyfnzK, mKhzAcm);
        }
    }

    public static final class SolutionSessionStart extends V1u4irID implements SolutionSessionStartOrBuilder {
        private static final SolutionSessionStart DEFAULT_INSTANCE;
        public static final int GRAPH_NAME_FIELD_NUMBER = 2;
        public static final int INIT_LATENCY_MS_FIELD_NUMBER = 3;
        public static final int MODE_FIELD_NUMBER = 1;
        private static volatile JXUfVj PARSER;
        private int bitField0_;
        private String graphName_ = "";
        private long initLatencyMs_;
        private int mode_;

        static {
            SolutionSessionStart solutionSessionStart = new SolutionSessionStart();
            DEFAULT_INSTANCE = solutionSessionStart;
            V1u4irID.registerDefaultInstance(SolutionSessionStart.class, solutionSessionStart);
        }

        private SolutionSessionStart() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearGraphName() {
            this.bitField0_ &= -3;
            this.graphName_ = getDefaultInstance().getGraphName();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearInitLatencyMs() {
            this.bitField0_ &= -5;
            this.initLatencyMs_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMode() {
            this.bitField0_ &= -2;
            this.mode_ = 0;
        }

        public static SolutionSessionStart getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static SolutionSessionStart parseDelimitedFrom(InputStream inputStream) {
            return (SolutionSessionStart) V1u4irID.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SolutionSessionStart parseFrom(ByteBuffer byteBuffer) {
            return (SolutionSessionStart) V1u4irID.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static JXUfVj parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setGraphName(String str) {
            str.getClass();
            this.bitField0_ |= 2;
            this.graphName_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setGraphNameBytes(OHcOk oHcOk) {
            this.graphName_ = oHcOk.rGxYDgGQl();
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setInitLatencyMs(long j) {
            this.bitField0_ |= 4;
            this.initLatencyMs_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMode(MediaPipeLoggingEnumsProto.SolutionMode solutionMode) {
            this.mode_ = solutionMode.getNumber();
            this.bitField0_ |= 1;
        }

        @Override // com.google.protobuf.V1u4irID
        public final Object dynamicMethod(mm4JTE mm4jte, Object obj, Object obj2) {
            JXUfVj u4mgnn;
            int iOrdinal = mm4jte.ordinal();
            C01441 c01441 = null;
            switch (iOrdinal) {
                case 0:
                    return (byte) 1;
                case 1:
                    return null;
                case 2:
                    return V1u4irID.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003ဃ\u0002", new Object[]{"bitField0_", "mode_", MediaPipeLoggingEnumsProto.SolutionMode.internalGetVerifier(), "graphName_", "initLatencyMs_"});
                case 3:
                    return new SolutionSessionStart();
                case 4:
                    return new Builder(c01441);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    JXUfVj jXUfVj = PARSER;
                    if (jXUfVj != null) {
                        return jXUfVj;
                    }
                    synchronized (SolutionSessionStart.class) {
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

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionSessionStartOrBuilder
        public String getGraphName() {
            return this.graphName_;
        }

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionSessionStartOrBuilder
        public OHcOk getGraphNameBytes() {
            return OHcOk.ETXmI(this.graphName_);
        }

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionSessionStartOrBuilder
        public long getInitLatencyMs() {
            return this.initLatencyMs_;
        }

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionSessionStartOrBuilder
        public MediaPipeLoggingEnumsProto.SolutionMode getMode() {
            MediaPipeLoggingEnumsProto.SolutionMode solutionModeForNumber = MediaPipeLoggingEnumsProto.SolutionMode.forNumber(this.mode_);
            return solutionModeForNumber == null ? MediaPipeLoggingEnumsProto.SolutionMode.MODE_UNKNOWN : solutionModeForNumber;
        }

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionSessionStartOrBuilder
        public boolean hasGraphName() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionSessionStartOrBuilder
        public boolean hasInitLatencyMs() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionSessionStartOrBuilder
        public boolean hasMode() {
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

        public static final class Builder extends G07r1S implements SolutionSessionStartOrBuilder {
            private Builder() {
                super(SolutionSessionStart.DEFAULT_INSTANCE);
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

            public Builder clearGraphName() {
                copyOnWrite();
                ((SolutionSessionStart) this.instance).clearGraphName();
                return this;
            }

            public Builder clearInitLatencyMs() {
                copyOnWrite();
                ((SolutionSessionStart) this.instance).clearInitLatencyMs();
                return this;
            }

            public Builder clearMode() {
                copyOnWrite();
                ((SolutionSessionStart) this.instance).clearMode();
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

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionSessionStartOrBuilder
            public String getGraphName() {
                return ((SolutionSessionStart) this.instance).getGraphName();
            }

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionSessionStartOrBuilder
            public OHcOk getGraphNameBytes() {
                return ((SolutionSessionStart) this.instance).getGraphNameBytes();
            }

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionSessionStartOrBuilder
            public long getInitLatencyMs() {
                return ((SolutionSessionStart) this.instance).getInitLatencyMs();
            }

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionSessionStartOrBuilder
            public MediaPipeLoggingEnumsProto.SolutionMode getMode() {
                return ((SolutionSessionStart) this.instance).getMode();
            }

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionSessionStartOrBuilder
            public boolean hasGraphName() {
                return ((SolutionSessionStart) this.instance).hasGraphName();
            }

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionSessionStartOrBuilder
            public boolean hasInitLatencyMs() {
                return ((SolutionSessionStart) this.instance).hasInitLatencyMs();
            }

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SolutionSessionStartOrBuilder
            public boolean hasMode() {
                return ((SolutionSessionStart) this.instance).hasMode();
            }

            @Override // p000.G07r1S, p000.Pya3MTG
            public /* bridge */ /* synthetic */ Pya3MTG internalMergeFrom(K6SP5uRv k6SP5uRv) {
                return super.internalMergeFrom((V1u4irID) k6SP5uRv);
            }

            @Override // p000.G07r1S, p000.Pya3MTG, p000.iCCvwEy
            public /* bridge */ /* synthetic */ Pya3MTG mergeFrom(KZyfnzK kZyfnzK, MKhzAcm mKhzAcm) {
                return super.mergeFrom(kZyfnzK, mKhzAcm);
            }

            public Builder setGraphName(String str) {
                copyOnWrite();
                ((SolutionSessionStart) this.instance).setGraphName(str);
                return this;
            }

            public Builder setGraphNameBytes(OHcOk oHcOk) {
                copyOnWrite();
                ((SolutionSessionStart) this.instance).setGraphNameBytes(oHcOk);
                return this;
            }

            public Builder setInitLatencyMs(long j) {
                copyOnWrite();
                ((SolutionSessionStart) this.instance).setInitLatencyMs(j);
                return this;
            }

            public Builder setMode(MediaPipeLoggingEnumsProto.SolutionMode solutionMode) {
                copyOnWrite();
                ((SolutionSessionStart) this.instance).setMode(solutionMode);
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

            public /* synthetic */ Builder(C01441 c01441) {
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
            public /* bridge */ /* synthetic */ iCCvwEy m205mergeFrom(byte[] bArr, int i, int i2) {
                return super.mergeFrom(bArr, i, i2);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: collision with other method in class */
            public /* bridge */ /* synthetic */ iCCvwEy m206mergeFrom(byte[] bArr, int i, int i2, MKhzAcm mKhzAcm) {
                return super.mergeFrom(bArr, i, i2, mKhzAcm);
            }

            public /* bridge */ /* synthetic */ iCCvwEy mergeFrom(byte[] bArr, MKhzAcm mKhzAcm) {
                return super.mergeFrom(bArr, mKhzAcm);
            }
        }

        public static Builder newBuilder(SolutionSessionStart solutionSessionStart) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(solutionSessionStart);
        }

        public static SolutionSessionStart parseDelimitedFrom(InputStream inputStream, MKhzAcm mKhzAcm) {
            return (SolutionSessionStart) V1u4irID.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, mKhzAcm);
        }

        public static SolutionSessionStart parseFrom(ByteBuffer byteBuffer, MKhzAcm mKhzAcm) {
            return (SolutionSessionStart) V1u4irID.parseFrom(DEFAULT_INSTANCE, byteBuffer, mKhzAcm);
        }

        public static SolutionSessionStart parseFrom(OHcOk oHcOk) {
            return (SolutionSessionStart) V1u4irID.parseFrom(DEFAULT_INSTANCE, oHcOk);
        }

        public static SolutionSessionStart parseFrom(OHcOk oHcOk, MKhzAcm mKhzAcm) {
            return (SolutionSessionStart) V1u4irID.parseFrom(DEFAULT_INSTANCE, oHcOk, mKhzAcm);
        }

        public static SolutionSessionStart parseFrom(byte[] bArr) {
            return (SolutionSessionStart) V1u4irID.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static SolutionSessionStart parseFrom(byte[] bArr, MKhzAcm mKhzAcm) {
            return (SolutionSessionStart) V1u4irID.parseFrom(DEFAULT_INSTANCE, bArr, mKhzAcm);
        }

        public static SolutionSessionStart parseFrom(InputStream inputStream) {
            return (SolutionSessionStart) V1u4irID.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SolutionSessionStart parseFrom(InputStream inputStream, MKhzAcm mKhzAcm) {
            return (SolutionSessionStart) V1u4irID.parseFrom(DEFAULT_INSTANCE, inputStream, mKhzAcm);
        }

        public static SolutionSessionStart parseFrom(KZyfnzK kZyfnzK) {
            return (SolutionSessionStart) V1u4irID.parseFrom(DEFAULT_INSTANCE, kZyfnzK);
        }

        public static SolutionSessionStart parseFrom(KZyfnzK kZyfnzK, MKhzAcm mKhzAcm) {
            return (SolutionSessionStart) V1u4irID.parseFrom(DEFAULT_INSTANCE, kZyfnzK, mKhzAcm);
        }
    }

    public static final class SystemInfo extends V1u4irID implements SystemInfoOrBuilder {
        public static final int APP_ID_FIELD_NUMBER = 2;
        public static final int APP_VERSION_FIELD_NUMBER = 3;
        private static final SystemInfo DEFAULT_INSTANCE;
        public static final int HOST_ENVIRONMENT_FIELD_NUMBER = 6;
        public static final int HOST_VERSION_FIELD_NUMBER = 5;
        public static final int MEDIAPIPE_VERSION_FIELD_NUMBER = 4;
        private static volatile JXUfVj PARSER = null;
        public static final int PLATFORM_FIELD_NUMBER = 1;
        private int bitField0_;
        private int hostEnvironment_;
        private int platform_;
        private String appId_ = "";
        private String appVersion_ = "";
        private String mediapipeVersion_ = "";
        private String hostVersion_ = "";

        static {
            SystemInfo systemInfo = new SystemInfo();
            DEFAULT_INSTANCE = systemInfo;
            V1u4irID.registerDefaultInstance(SystemInfo.class, systemInfo);
        }

        private SystemInfo() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAppId() {
            this.bitField0_ &= -3;
            this.appId_ = getDefaultInstance().getAppId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAppVersion() {
            this.bitField0_ &= -5;
            this.appVersion_ = getDefaultInstance().getAppVersion();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearHostEnvironment() {
            this.bitField0_ &= -33;
            this.hostEnvironment_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearHostVersion() {
            this.bitField0_ &= -17;
            this.hostVersion_ = getDefaultInstance().getHostVersion();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMediapipeVersion() {
            this.bitField0_ &= -9;
            this.mediapipeVersion_ = getDefaultInstance().getMediapipeVersion();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPlatform() {
            this.bitField0_ &= -2;
            this.platform_ = 0;
        }

        public static SystemInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static SystemInfo parseDelimitedFrom(InputStream inputStream) {
            return (SystemInfo) V1u4irID.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SystemInfo parseFrom(ByteBuffer byteBuffer) {
            return (SystemInfo) V1u4irID.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static JXUfVj parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAppId(String str) {
            str.getClass();
            this.bitField0_ |= 2;
            this.appId_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAppIdBytes(OHcOk oHcOk) {
            this.appId_ = oHcOk.rGxYDgGQl();
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAppVersion(String str) {
            str.getClass();
            this.bitField0_ |= 4;
            this.appVersion_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAppVersionBytes(OHcOk oHcOk) {
            this.appVersion_ = oHcOk.rGxYDgGQl();
            this.bitField0_ |= 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHostEnvironment(MediaPipeLoggingEnumsProto.HostEnvironment hostEnvironment) {
            this.hostEnvironment_ = hostEnvironment.getNumber();
            this.bitField0_ |= 32;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHostVersion(String str) {
            str.getClass();
            this.bitField0_ |= 16;
            this.hostVersion_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHostVersionBytes(OHcOk oHcOk) {
            this.hostVersion_ = oHcOk.rGxYDgGQl();
            this.bitField0_ |= 16;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMediapipeVersion(String str) {
            str.getClass();
            this.bitField0_ |= 8;
            this.mediapipeVersion_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMediapipeVersionBytes(OHcOk oHcOk) {
            this.mediapipeVersion_ = oHcOk.rGxYDgGQl();
            this.bitField0_ |= 8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPlatform(MediaPipeLoggingEnumsProto.Platform platform) {
            this.platform_ = platform.getNumber();
            this.bitField0_ |= 1;
        }

        @Override // com.google.protobuf.V1u4irID
        public final Object dynamicMethod(mm4JTE mm4jte, Object obj, Object obj2) {
            JXUfVj u4mgnn;
            int iOrdinal = mm4jte.ordinal();
            C01441 c01441 = null;
            switch (iOrdinal) {
                case 0:
                    return (byte) 1;
                case 1:
                    return null;
                case 2:
                    return V1u4irID.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006᠌\u0005", new Object[]{"bitField0_", "platform_", MediaPipeLoggingEnumsProto.Platform.internalGetVerifier(), "appId_", "appVersion_", "mediapipeVersion_", "hostVersion_", "hostEnvironment_", MediaPipeLoggingEnumsProto.HostEnvironment.internalGetVerifier()});
                case 3:
                    return new SystemInfo();
                case 4:
                    return new Builder(c01441);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    JXUfVj jXUfVj = PARSER;
                    if (jXUfVj != null) {
                        return jXUfVj;
                    }
                    synchronized (SystemInfo.class) {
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

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SystemInfoOrBuilder
        public String getAppId() {
            return this.appId_;
        }

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SystemInfoOrBuilder
        public OHcOk getAppIdBytes() {
            return OHcOk.ETXmI(this.appId_);
        }

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SystemInfoOrBuilder
        public String getAppVersion() {
            return this.appVersion_;
        }

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SystemInfoOrBuilder
        public OHcOk getAppVersionBytes() {
            return OHcOk.ETXmI(this.appVersion_);
        }

        @Override // com.google.protobuf.V1u4irID, p000.ocRHAsFW
        public /* bridge */ /* synthetic */ fYtANAXOh getDefaultInstanceForType() {
            return getDefaultInstanceForType();
        }

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SystemInfoOrBuilder
        public MediaPipeLoggingEnumsProto.HostEnvironment getHostEnvironment() {
            MediaPipeLoggingEnumsProto.HostEnvironment hostEnvironmentForNumber = MediaPipeLoggingEnumsProto.HostEnvironment.forNumber(this.hostEnvironment_);
            return hostEnvironmentForNumber == null ? MediaPipeLoggingEnumsProto.HostEnvironment.HOST_ENVIRONMENT_UNKNOWN : hostEnvironmentForNumber;
        }

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SystemInfoOrBuilder
        public String getHostVersion() {
            return this.hostVersion_;
        }

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SystemInfoOrBuilder
        public OHcOk getHostVersionBytes() {
            return OHcOk.ETXmI(this.hostVersion_);
        }

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SystemInfoOrBuilder
        public String getMediapipeVersion() {
            return this.mediapipeVersion_;
        }

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SystemInfoOrBuilder
        public OHcOk getMediapipeVersionBytes() {
            return OHcOk.ETXmI(this.mediapipeVersion_);
        }

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SystemInfoOrBuilder
        public MediaPipeLoggingEnumsProto.Platform getPlatform() {
            MediaPipeLoggingEnumsProto.Platform platformForNumber = MediaPipeLoggingEnumsProto.Platform.forNumber(this.platform_);
            return platformForNumber == null ? MediaPipeLoggingEnumsProto.Platform.PLATFORM_UNKNOWN : platformForNumber;
        }

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SystemInfoOrBuilder
        public boolean hasAppId() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SystemInfoOrBuilder
        public boolean hasAppVersion() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SystemInfoOrBuilder
        public boolean hasHostEnvironment() {
            return (this.bitField0_ & 32) != 0;
        }

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SystemInfoOrBuilder
        public boolean hasHostVersion() {
            return (this.bitField0_ & 16) != 0;
        }

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SystemInfoOrBuilder
        public boolean hasMediapipeVersion() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SystemInfoOrBuilder
        public boolean hasPlatform() {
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

        public static final class Builder extends G07r1S implements SystemInfoOrBuilder {
            private Builder() {
                super(SystemInfo.DEFAULT_INSTANCE);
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

            public Builder clearAppId() {
                copyOnWrite();
                ((SystemInfo) this.instance).clearAppId();
                return this;
            }

            public Builder clearAppVersion() {
                copyOnWrite();
                ((SystemInfo) this.instance).clearAppVersion();
                return this;
            }

            public Builder clearHostEnvironment() {
                copyOnWrite();
                ((SystemInfo) this.instance).clearHostEnvironment();
                return this;
            }

            public Builder clearHostVersion() {
                copyOnWrite();
                ((SystemInfo) this.instance).clearHostVersion();
                return this;
            }

            public Builder clearMediapipeVersion() {
                copyOnWrite();
                ((SystemInfo) this.instance).clearMediapipeVersion();
                return this;
            }

            public Builder clearPlatform() {
                copyOnWrite();
                ((SystemInfo) this.instance).clearPlatform();
                return this;
            }

            @Override // p000.G07r1S
            /* JADX INFO: renamed from: clone */
            public /* bridge */ /* synthetic */ Pya3MTG mo90clone() {
                return super.mo90clone();
            }

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SystemInfoOrBuilder
            public String getAppId() {
                return ((SystemInfo) this.instance).getAppId();
            }

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SystemInfoOrBuilder
            public OHcOk getAppIdBytes() {
                return ((SystemInfo) this.instance).getAppIdBytes();
            }

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SystemInfoOrBuilder
            public String getAppVersion() {
                return ((SystemInfo) this.instance).getAppVersion();
            }

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SystemInfoOrBuilder
            public OHcOk getAppVersionBytes() {
                return ((SystemInfo) this.instance).getAppVersionBytes();
            }

            @Override // p000.G07r1S, p000.ocRHAsFW
            public /* bridge */ /* synthetic */ fYtANAXOh getDefaultInstanceForType() {
                return super.getDefaultInstanceForType();
            }

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SystemInfoOrBuilder
            public MediaPipeLoggingEnumsProto.HostEnvironment getHostEnvironment() {
                return ((SystemInfo) this.instance).getHostEnvironment();
            }

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SystemInfoOrBuilder
            public String getHostVersion() {
                return ((SystemInfo) this.instance).getHostVersion();
            }

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SystemInfoOrBuilder
            public OHcOk getHostVersionBytes() {
                return ((SystemInfo) this.instance).getHostVersionBytes();
            }

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SystemInfoOrBuilder
            public String getMediapipeVersion() {
                return ((SystemInfo) this.instance).getMediapipeVersion();
            }

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SystemInfoOrBuilder
            public OHcOk getMediapipeVersionBytes() {
                return ((SystemInfo) this.instance).getMediapipeVersionBytes();
            }

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SystemInfoOrBuilder
            public MediaPipeLoggingEnumsProto.Platform getPlatform() {
                return ((SystemInfo) this.instance).getPlatform();
            }

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SystemInfoOrBuilder
            public boolean hasAppId() {
                return ((SystemInfo) this.instance).hasAppId();
            }

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SystemInfoOrBuilder
            public boolean hasAppVersion() {
                return ((SystemInfo) this.instance).hasAppVersion();
            }

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SystemInfoOrBuilder
            public boolean hasHostEnvironment() {
                return ((SystemInfo) this.instance).hasHostEnvironment();
            }

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SystemInfoOrBuilder
            public boolean hasHostVersion() {
                return ((SystemInfo) this.instance).hasHostVersion();
            }

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SystemInfoOrBuilder
            public boolean hasMediapipeVersion() {
                return ((SystemInfo) this.instance).hasMediapipeVersion();
            }

            @Override // com.google.mediapipe.proto.MediaPipeLoggingProto.SystemInfoOrBuilder
            public boolean hasPlatform() {
                return ((SystemInfo) this.instance).hasPlatform();
            }

            @Override // p000.G07r1S, p000.Pya3MTG
            public /* bridge */ /* synthetic */ Pya3MTG internalMergeFrom(K6SP5uRv k6SP5uRv) {
                return super.internalMergeFrom((V1u4irID) k6SP5uRv);
            }

            @Override // p000.G07r1S, p000.Pya3MTG, p000.iCCvwEy
            public /* bridge */ /* synthetic */ Pya3MTG mergeFrom(KZyfnzK kZyfnzK, MKhzAcm mKhzAcm) {
                return super.mergeFrom(kZyfnzK, mKhzAcm);
            }

            public Builder setAppId(String str) {
                copyOnWrite();
                ((SystemInfo) this.instance).setAppId(str);
                return this;
            }

            public Builder setAppIdBytes(OHcOk oHcOk) {
                copyOnWrite();
                ((SystemInfo) this.instance).setAppIdBytes(oHcOk);
                return this;
            }

            public Builder setAppVersion(String str) {
                copyOnWrite();
                ((SystemInfo) this.instance).setAppVersion(str);
                return this;
            }

            public Builder setAppVersionBytes(OHcOk oHcOk) {
                copyOnWrite();
                ((SystemInfo) this.instance).setAppVersionBytes(oHcOk);
                return this;
            }

            public Builder setHostEnvironment(MediaPipeLoggingEnumsProto.HostEnvironment hostEnvironment) {
                copyOnWrite();
                ((SystemInfo) this.instance).setHostEnvironment(hostEnvironment);
                return this;
            }

            public Builder setHostVersion(String str) {
                copyOnWrite();
                ((SystemInfo) this.instance).setHostVersion(str);
                return this;
            }

            public Builder setHostVersionBytes(OHcOk oHcOk) {
                copyOnWrite();
                ((SystemInfo) this.instance).setHostVersionBytes(oHcOk);
                return this;
            }

            public Builder setMediapipeVersion(String str) {
                copyOnWrite();
                ((SystemInfo) this.instance).setMediapipeVersion(str);
                return this;
            }

            public Builder setMediapipeVersionBytes(OHcOk oHcOk) {
                copyOnWrite();
                ((SystemInfo) this.instance).setMediapipeVersionBytes(oHcOk);
                return this;
            }

            public Builder setPlatform(MediaPipeLoggingEnumsProto.Platform platform) {
                copyOnWrite();
                ((SystemInfo) this.instance).setPlatform(platform);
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

            public /* synthetic */ Builder(C01441 c01441) {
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
            public /* bridge */ /* synthetic */ iCCvwEy m207mergeFrom(byte[] bArr, int i, int i2) {
                return super.mergeFrom(bArr, i, i2);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: collision with other method in class */
            public /* bridge */ /* synthetic */ iCCvwEy m208mergeFrom(byte[] bArr, int i, int i2, MKhzAcm mKhzAcm) {
                return super.mergeFrom(bArr, i, i2, mKhzAcm);
            }

            public /* bridge */ /* synthetic */ iCCvwEy mergeFrom(byte[] bArr, MKhzAcm mKhzAcm) {
                return super.mergeFrom(bArr, mKhzAcm);
            }
        }

        public static Builder newBuilder(SystemInfo systemInfo) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(systemInfo);
        }

        public static SystemInfo parseDelimitedFrom(InputStream inputStream, MKhzAcm mKhzAcm) {
            return (SystemInfo) V1u4irID.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, mKhzAcm);
        }

        public static SystemInfo parseFrom(ByteBuffer byteBuffer, MKhzAcm mKhzAcm) {
            return (SystemInfo) V1u4irID.parseFrom(DEFAULT_INSTANCE, byteBuffer, mKhzAcm);
        }

        public static SystemInfo parseFrom(OHcOk oHcOk) {
            return (SystemInfo) V1u4irID.parseFrom(DEFAULT_INSTANCE, oHcOk);
        }

        public static SystemInfo parseFrom(OHcOk oHcOk, MKhzAcm mKhzAcm) {
            return (SystemInfo) V1u4irID.parseFrom(DEFAULT_INSTANCE, oHcOk, mKhzAcm);
        }

        public static SystemInfo parseFrom(byte[] bArr) {
            return (SystemInfo) V1u4irID.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static SystemInfo parseFrom(byte[] bArr, MKhzAcm mKhzAcm) {
            return (SystemInfo) V1u4irID.parseFrom(DEFAULT_INSTANCE, bArr, mKhzAcm);
        }

        public static SystemInfo parseFrom(InputStream inputStream) {
            return (SystemInfo) V1u4irID.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SystemInfo parseFrom(InputStream inputStream, MKhzAcm mKhzAcm) {
            return (SystemInfo) V1u4irID.parseFrom(DEFAULT_INSTANCE, inputStream, mKhzAcm);
        }

        public static SystemInfo parseFrom(KZyfnzK kZyfnzK) {
            return (SystemInfo) V1u4irID.parseFrom(DEFAULT_INSTANCE, kZyfnzK);
        }

        public static SystemInfo parseFrom(KZyfnzK kZyfnzK, MKhzAcm mKhzAcm) {
            return (SystemInfo) V1u4irID.parseFrom(DEFAULT_INSTANCE, kZyfnzK, mKhzAcm);
        }
    }
}
