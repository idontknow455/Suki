package support;

import com.tsuki.mai.auth.AccountPolicyManager;

/* JADX INFO: loaded from: classes.dex */
public final class Support_b7adf3 {
    public static final NetworkCallback_2ac33d AAWjF6fH;
    public static volatile qv0 ADIKda;
    public static final Support_69b418 HFMOOd6dn;
    public static volatile Support_082aa7 UgSSdblux;
    public static final Support_69b418 ezDzCv6;
    public static final Support_69b418 f6rOkeW;
    public static volatile boolean l844Z;
    public static final Support_9139f4 pCMOplmOO;
    public static final Support_9139f4 ul9uLJUM;
    public static final Support_9139f4 whjgU;

    static {
        Support_69b418 bw8tfppL844Z = Nah0nt.l844Z(Boolean.TRUE);
        f6rOkeW = bw8tfppL844Z;
        whjgU = new Support_9139f4(bw8tfppL844Z);
        Support_69b418 bw8tfppL844Z2 = Nah0nt.l844Z(Boolean.TRUE);
        ezDzCv6 = bw8tfppL844Z2;
        ul9uLJUM = new Support_9139f4(bw8tfppL844Z2);
        Support_69b418 bw8tfppL844Z3 = Nah0nt.l844Z(0L);
        HFMOOd6dn = bw8tfppL844Z3;
        pCMOplmOO = new Support_9139f4(bw8tfppL844Z3);
        AAWjF6fH = new NetworkCallback_2ac33d(7);
    }

    public static void ezDzCv6() {
        Support_69b418 bw8tfpp = f6rOkeW;
        Boolean boolValueOf = Boolean.valueOf((l844Z && ((Boolean) ezDzCv6.getValue()).booleanValue()) ? true : AccountPolicyManager.isProUnlocked());
        bw8tfpp.getClass();
        bw8tfpp.AAWjF6fH(null, boolValueOf);
    }

    public static Support_082aa7 f6rOkeW() {
        if (((Boolean) f6rOkeW.getValue()).booleanValue()) {
            return UgSSdblux;
        }
        return null;
    }

    public static void l844Z() {
    }

    public static void ul9uLJUM(Support_082aa7 zb4pml1uz) {
    }

    public static void whjgU() {
    }
}
