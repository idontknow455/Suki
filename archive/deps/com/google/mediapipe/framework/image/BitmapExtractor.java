package com.google.mediapipe.framework.image;

import android.graphics.Bitmap;
import support.NetworkCallback_dd8298;

/* JADX INFO: loaded from: classes2.dex */
public final class BitmapExtractor {
    private BitmapExtractor() {
    }

    public static Bitmap extract(MPImage mPImage) {
        MPImageContainer container = mPImage.getContainer(1);
        if (container != null) {
            return ((BitmapImageContainer) container).getBitmap();
        }
        NetworkCallback_dd8298.wZgCypW("Extracting Bitmap from a MPImage created by objects other than Bitmap is not supported");
        return null;
    }
}
