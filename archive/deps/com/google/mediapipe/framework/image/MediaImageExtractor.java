package com.google.mediapipe.framework.image;

import android.media.Image;
import support.NetworkCallback_dd8298;

/* JADX INFO: loaded from: classes2.dex */
public class MediaImageExtractor {
    private MediaImageExtractor() {
    }

    public static Image extract(MPImage mPImage) {
        MPImageContainer container = mPImage.getContainer(3);
        if (container != null) {
            return ((MediaImageContainer) container).getImage();
        }
        NetworkCallback_dd8298.wZgCypW("Extract Media Image from a MPImage created by objects other than Media Image is not supported");
        return null;
    }
}
