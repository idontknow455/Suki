package com.tsuki.mai.playback;

import android.media.AudioTrack;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicReference;
import support.Support_f90228;
import support.Support_19f52c;
import support.Support_7befa3;

/* JADX INFO: loaded from: classes3.dex */
public final class PlaybackScrubHelper {
    public static WeakReference GNJJJSAf;
    public static WeakReference VjuiSz15;

    public static void VjuiSz15() {
        Support_f90228 bRbRmh4;
        try {
            WeakReference weakReference = GNJJJSAf;
            if (weakReference != null && (bRbRmh4 = (Support_f90228) weakReference.get()) != null) {
                AtomicReference atomicReference = bRbRmh4.ul9uLJUM;
                if (atomicReference != null) {
                    Object obj = atomicReference.get();
                    if ((obj instanceof Support_7befa3) && ((Support_7befa3) obj).ezDzCv6) {
                        atomicReference.set(new Support_7befa3(((Support_7befa3) obj).f6rOkeW, ((Support_7befa3) obj).whjgU, false, ((Support_7befa3) obj).ul9uLJUM));
                    }
                }
                AudioTrack audioTrack = bRbRmh4.UgSSdblux;
                if (audioTrack == null || audioTrack.getPlayState() != 3) {
                    return;
                }
                audioTrack.pause();
            }
        } catch (Throwable unused) {
        }
    }

    public static final void pauseOnSeek(Support_19f52c nvu1i76t) {
        if (nvu1i76t != null) {
            try {
                VjuiSz15 = new WeakReference(nvu1i76t);
                if (nvu1i76t.pCMOplmOO()) {
                    nvu1i76t.AAWjF6fH();
                    VjuiSz15();
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static final void pausePlaybackIfPlaying() {
        try {
            WeakReference weakReference = VjuiSz15;
            Support_19f52c nvu1i76t = weakReference != null ? (Support_19f52c) weakReference.get() : null;
            if (nvu1i76t == null || !nvu1i76t.pCMOplmOO()) {
                return;
            }
            nvu1i76t.AAWjF6fH();
            VjuiSz15();
        } catch (Throwable unused) {
        }
    }

    public static final void setAudioEngine(Object obj) {
        if (obj instanceof Support_f90228) {
            GNJJJSAf = new WeakReference(obj);
        }
    }

    public static final void setPlaybackController(Object obj) {
        if (obj instanceof Support_19f52c) {
            VjuiSz15 = new WeakReference(obj);
        }
    }
}
