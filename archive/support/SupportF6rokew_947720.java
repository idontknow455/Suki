package support;

/* JADX INFO: loaded from: classes.dex */
public final class SupportF6rokew_947720 implements Support_428db6 {
    public final /* synthetic */ int f6rOkeW;
    public static final SupportF6rokew_947720 whjgU = new SupportF6rokew_947720(0);
    public static final SupportF6rokew_947720 ezDzCv6 = new SupportF6rokew_947720(1);

    public /* synthetic */ SupportF6rokew_947720(int i) {
        this.f6rOkeW = i;
    }

    @Override // support.Support_428db6
    public final ZbzY8 f6rOkeW(long j, bf7HG bf7hg, RIs4oPKOG rIs4oPKOG) {
        switch (this.f6rOkeW) {
            case 0:
                float fTbvUv = rIs4oPKOG.tbvUv(30.0f);
                return new f0T4Eu(new G47j96X(0.0f, -fTbvUv, Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)) + fTbvUv));
            case 1:
                float fTbvUv2 = rIs4oPKOG.tbvUv(30.0f);
                return new f0T4Eu(new G47j96X(-fTbvUv2, 0.0f, Float.intBitsToFloat((int) (j >> 32)) + fTbvUv2, Float.intBitsToFloat((int) (j & 4294967295L))));
            default:
                return new f0T4Eu(SupportAawjf6fh_635ea6.ezDzCv6(0L, j));
        }
    }

    public String toString() {
        switch (this.f6rOkeW) {
            case 2:
                return "RectangleShape";
            default:
                return super.toString();
        }
    }
}
