package support;

import androidx.compose.foundation.layout.LayoutWeightElement;

/* JADX INFO: loaded from: classes.dex */
public final class SupportF6rokew_a741e4 {
    public static final SupportF6rokew_a741e4 f6rOkeW = new SupportF6rokew_a741e4();

    public final Support_1d9714 f6rOkeW(Support_1d9714 xxxbs8, float f, boolean z) {
        if (f <= 0.0d) {
            v5QFy.f6rOkeW("invalid weight; must be greater than zero");
        }
        if (f > Float.MAX_VALUE) {
            f = Float.MAX_VALUE;
        }
        return xxxbs8.l844Z(new LayoutWeightElement(f, z));
    }
}
