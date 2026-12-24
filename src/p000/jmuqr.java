package p000;

import androidx.compose.foundation.layout.LayoutWeightElement;

/* JADX INFO: loaded from: classes.dex */
public final class jmuqr {
    public static final jmuqr f6rOkeW = new jmuqr();

    public final xxxBs8 f6rOkeW(xxxBs8 xxxbs8, float f, boolean z) {
        if (f <= 0.0d) {
            v5QFy.f6rOkeW("invalid weight; must be greater than zero");
        }
        if (f > Float.MAX_VALUE) {
            f = Float.MAX_VALUE;
        }
        return xxxbs8.l844Z(new LayoutWeightElement(f, z));
    }
}
