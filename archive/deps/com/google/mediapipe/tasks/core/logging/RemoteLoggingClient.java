package com.google.mediapipe.tasks.core.logging;

import android.content.Context;
import com.google.mediapipe.proto.MediaPipeLoggingProto;
import p000.HJNK3PWbq;
import p000.Kuj6h;
import p000.VfGLH9F;
import p000.W2tgegDL;
import p000.XPtua;
import p000.kXHpHa;
import p000.lQsc9bML5;
import p000.w0AmcI;

/* JADX INFO: loaded from: classes2.dex */
public class RemoteLoggingClient implements LoggingClient {
    private static final String LOG_SOURCE = "COREML_ON_DEVICE_SOLUTIONS";
    private static final String TAG = "RemoteLoggingClient";
    private final W2tgegDL transport;

    public RemoteLoggingClient(Context context) {
        HJNK3PWbq.whjgU(context.getApplicationContext());
        this.transport = HJNK3PWbq.f6rOkeW().ezDzCv6(XPtua.l844Z).f6rOkeW(LOG_SOURCE, new kXHpHa("proto"), new w0AmcI(11));
    }

    @Override // com.google.mediapipe.tasks.core.logging.LoggingClient
    public void logEvent(MediaPipeLoggingProto.MediaPipeLogExtension mediaPipeLogExtension) {
        ((VfGLH9F) this.transport).K9OlLG(new Kuj6h(mediaPipeLogExtension, lQsc9bML5.ADIKda), new w0AmcI(29));
    }
}
