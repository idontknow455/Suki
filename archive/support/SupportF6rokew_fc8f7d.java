package support;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Surface;
import com.tsuki.mai.export.ExportCodecCompatHelper;
import java.io.IOException;
import java.nio.ByteBuffer;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class SupportF6rokew_fc8f7d {
    public final Object HFMOOd6dn;
    public final Object UgSSdblux;
    public final boolean ezDzCv6;
    public final boolean f6rOkeW;
    public final Object l844Z;
    public final Object pCMOplmOO;
    public int ul9uLJUM;
    public boolean whjgU;

    /* JADX WARN: Unreachable blocks removed: 5, instructions: 21 */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:295)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public SupportF6rokew_fc8f7d(int r18, int r19, int SupportA05t2pmh_9846f2, int r21, java.lang.String r22, int r23, java.lang.String r24, boolean r25, support.SupportL844z_588ee1 r26, int r27) {
        /*
            Method dump skipped, instruction units count: 623
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: support.SupportF6rokew_fc8f7d.<init>(int, int, int, int, java.lang.String, int, java.lang.String, boolean, SupportL844z_588ee1, int):void");
    }

    public static final MediaCodec f6rOkeW(SupportL844z_588ee1 jFQRMx, String str, SupportF6rokew_fc8f7d gaELp) throws IOException {
        Object qTFpCLH;
        SupportEquals_443990 qdfvj;
        if (jFQRMx != null && (qdfvj = (SupportEquals_443990) jFQRMx.ETXmI) != null) {
            str = qdfvj.f6rOkeW;
        }
        if (str != null) {
            try {
                qTFpCLH = MediaCodec.createByCodecName(str);
            } catch (Throwable th) {
                qTFpCLH = new SupportEquals_de7c31(th);
            }
            if (qTFpCLH instanceof SupportEquals_de7c31) {
                qTFpCLH = null;
            }
            MediaCodec mediaCodec = (MediaCodec) qTFpCLH;
            if (mediaCodec != null) {
                return mediaCodec;
            }
        }
        MediaCodec mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType("video/avc");
        mediaCodecCreateEncoderByType.getClass();
        return mediaCodecCreateEncoderByType;
    }

    public static final void ul9uLJUM(MediaFormat mediaFormat, String str) {
        Object qTFpCLH;
        try {
            qTFpCLH = mediaFormat.containsKey(str) ? String.valueOf(mediaFormat.getInteger(str)) : "not reported";
        } catch (Throwable th) {
            qTFpCLH = new SupportEquals_de7c31(th);
        }
    }

    public static final MediaFormat whjgU(int i, int i2, int i3, int i4) {
        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat("video/avc", i, i2);
        mediaFormatCreateVideoFormat.setInteger("color-format", 2130708361);
        mediaFormatCreateVideoFormat.setInteger("bitrate", i3);
        mediaFormatCreateVideoFormat.setInteger("frame-rate", i4);
        mediaFormatCreateVideoFormat.setInteger("i-frame-interval", 1);
        mediaFormatCreateVideoFormat.setInteger("color-standard", 1);
        mediaFormatCreateVideoFormat.setInteger("color-transfer", 3);
        mediaFormatCreateVideoFormat.setInteger("color-range", 2);
        return mediaFormatCreateVideoFormat;
    }

    public void ezDzCv6(boolean z) {
        MediaMuxer mediaMuxer = (MediaMuxer) this.HFMOOd6dn;
        MediaCodec.BufferInfo bufferInfo = (MediaCodec.BufferInfo) this.pCMOplmOO;
        MediaCodec mediaCodec = (MediaCodec) this.l844Z;
        long j = (!this.f6rOkeW || z) ? 10000L : 0L;
        while (true) {
            int iDequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, j);
            if (iDequeueOutputBuffer == -1) {
                if (!z) {
                    return;
                }
            } else if (iDequeueOutputBuffer == -2) {
                if (this.whjgU) {
                    xd5R7wH.UgSSdblux("output format changed twice");
                    return;
                }
                if (this.ezDzCv6) {
                    MediaFormat outputFormat = mediaCodec.getOutputFormat();
                    outputFormat.getClass();
                    mediaCodec.getName();
                    ul9uLJUM(outputFormat, "profile");
                    ul9uLJUM(outputFormat, "level");
                    ul9uLJUM(outputFormat, "bitrate-mode");
                    ul9uLJUM(outputFormat, "bitrate");
                    ul9uLJUM(outputFormat, "color-standard");
                    ul9uLJUM(outputFormat, "color-transfer");
                    ul9uLJUM(outputFormat, "color-range");
                }
                this.ul9uLJUM = mediaMuxer.addTrack(mediaCodec.getOutputFormat());
                mediaMuxer.start();
                this.whjgU = true;
            } else if (iDequeueOutputBuffer < 0) {
                continue;
            } else {
                ByteBuffer outputBuffer = mediaCodec.getOutputBuffer(iDequeueOutputBuffer);
                if (outputBuffer == null) {
                    w0AmcI.QVd7WzeM(lwH0w.ADIKda(iDequeueOutputBuffer, "encoder output buffer ", " was null"));
                    return;
                }
                if ((bufferInfo.flags & 2) != 0) {
                    bufferInfo.size = 0;
                }
                if (bufferInfo.size > 0 && this.whjgU) {
                    outputBuffer.position(bufferInfo.offset);
                    outputBuffer.limit(bufferInfo.offset + bufferInfo.size);
                    mediaMuxer.writeSampleData(this.ul9uLJUM, outputBuffer, bufferInfo);
                }
                mediaCodec.releaseOutputBuffer(iDequeueOutputBuffer, false);
                if ((bufferInfo.flags & 4) != 0) {
                    return;
                }
            }
        }
    }

    public void l844Z() {
        ExportCodecCompatHelper.releaseSession(this);
        MediaMuxer mediaMuxer = (MediaMuxer) this.HFMOOd6dn;
        MediaCodec mediaCodec = (MediaCodec) this.l844Z;
        try {
            mediaCodec.stop();
        } catch (Throwable unused) {
        }
        try {
            mediaCodec.release();
        } catch (Throwable unused2) {
        }
        try {
            ((Surface) this.UgSSdblux).release();
        } catch (Throwable unused3) {
        }
        if (this.whjgU) {
            try {
                mediaMuxer.stop();
            } catch (Throwable unused4) {
            }
        }
        try {
            mediaMuxer.release();
        } catch (Throwable unused5) {
        }
    }

    public SupportF6rokew_fc8f7d(boolean z, String str, boolean z2, boolean z3, String str2, int i, String str3, String str4) {
        this.f6rOkeW = z;
        this.l844Z = str;
        this.whjgU = z2;
        this.ezDzCv6 = z3;
        this.UgSSdblux = str2;
        this.ul9uLJUM = i;
        this.HFMOOd6dn = str3;
        Bundle bundleWDcZsq = null;
        if (!TextUtils.isEmpty(str4)) {
            try {
                bundleWDcZsq = N1wyc.wDcZsq(new JSONObject(str4));
            } catch (JSONException e) {
                h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("PlayPrewarmOptions.parseHsdpExtraQueryParams", e);
            }
        }
        this.pCMOplmOO = bundleWDcZsq;
    }
}
