package support;

/* JADX INFO: loaded from: classes.dex */
public abstract class SupportEzdzcv6_ed8c25 {
    public static final SupportWhjgu_85cffe f6rOkeW = f6rOkeW(50);

    public static SupportWhjgu_85cffe ezDzCv6(float f, float f2, int i) {
        if ((i & 1) != 0) {
            f = 0.0f;
        }
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        return new SupportWhjgu_85cffe(new nI6Tmvb39(f), new nI6Tmvb39(f2), new nI6Tmvb39((i & 4) != 0 ? 0.0f : 7.0f), new nI6Tmvb39((i & 8) == 0 ? 7.0f : 0.0f));
    }

    public static final SupportWhjgu_85cffe f6rOkeW(int i) {
        rPZWtM rpzwtm = new rPZWtM(i);
        return new SupportWhjgu_85cffe(rpzwtm, rpzwtm, rpzwtm, rpzwtm);
    }

    public static final SupportWhjgu_85cffe ul9uLJUM() {
        return f6rOkeW;
    }

    public static final SupportWhjgu_85cffe whjgU(float f) {
        nI6Tmvb39 ni6tmvb39 = new nI6Tmvb39(f);
        return new SupportWhjgu_85cffe(ni6tmvb39, ni6tmvb39, ni6tmvb39, ni6tmvb39);
    }
}
