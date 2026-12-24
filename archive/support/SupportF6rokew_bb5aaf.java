package support;

import android.content.Context;
import org.mozilla.javascript.Token;

/* JADX INFO: loaded from: classes.dex */
public final class SupportF6rokew_bb5aaf {
    public volatile SupportUgssdblux_0a7f2d ezDzCv6;
    public volatile SupportJdp16_a28fab f6rOkeW;
    public volatile boolean ul9uLJUM;
    public final Context whjgU;

    public /* synthetic */ SupportF6rokew_bb5aaf(Context context) {
        this.whjgU = context;
    }

    public final boolean f6rOkeW() {
        try {
            Context context = this.whjgU;
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), Token.CATCH).metaData.getBoolean("com.google.android.play.billingclient.enableBillingOverridesTesting", false);
        } catch (Exception unused) {
            AbstractC1163xl.pCMOplmOO("BillingClient");
            return false;
        }
    }
}
