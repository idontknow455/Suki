package support;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes2.dex */
public final class SupportAawjf6fh_69b418 extends xAhCtUKWB implements nioH8zx, AFxkXTn2, w53NJuo74, Y5jj7 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater LyrUgTu = AtomicReferenceFieldUpdater.newUpdater(SupportAawjf6fh_69b418.class, Object.class, "_state$volatile");
    public static final /* synthetic */ long wZgCypW = eRfEIjhl.f6rOkeW.objectFieldOffset(SupportAawjf6fh_69b418.class.getDeclaredField("_state$volatile"));
    private volatile /* synthetic */ Object _state$volatile;
    public int yzolvGg;

    public SupportAawjf6fh_69b418(Object obj) {
        this._state$volatile = obj;
    }

    public final boolean AAWjF6fH(Object obj, Object obj2) {
        int i;
        L92UM8Ei[] l92UM8EiArr;
        ba1 ba1Var;
        synchronized (this) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = LyrUgTu;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (obj != null && !NetworkCallback_011370.efpUr(obj3, obj)) {
                return false;
            }
            if (NetworkCallback_011370.efpUr(obj3, obj2)) {
                return true;
            }
            atomicReferenceFieldUpdater.set(this, obj2);
            int i2 = this.yzolvGg;
            if ((i2 & 1) != 0) {
                this.yzolvGg = i2 + 2;
                return true;
            }
            int i3 = i2 + 1;
            this.yzolvGg = i3;
            L92UM8Ei[] l92UM8EiArr2 = this.ADIKda;
            while (true) {
                xOwrEHl3[] xowrehl3Arr = (xOwrEHl3[]) l92UM8EiArr2;
                if (xowrehl3Arr != null) {
                    for (xOwrEHl3 xowrehl3 : xowrehl3Arr) {
                        if (xowrehl3 != null) {
                            AtomicReference atomicReference = xowrehl3.f6rOkeW;
                            while (true) {
                                Object obj4 = atomicReference.get();
                                if (obj4 == null || obj4 == (ba1Var = Nah0nt.HFMOOd6dn)) {
                                    break;
                                }
                                ba1 ba1Var2 = Nah0nt.UgSSdblux;
                                if (obj4 != ba1Var2) {
                                    if (lwH0w.u7AVZt5(atomicReference, obj4, ba1Var2)) {
                                        ((fPHcPXCO) obj4).resumeWith(SupportTostring_a86e5b.f6rOkeW);
                                        break;
                                    }
                                } else {
                                    if (lwH0w.u7AVZt5(atomicReference, obj4, ba1Var)) {
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
                synchronized (this) {
                    i = this.yzolvGg;
                    if (i == i3) {
                        this.yzolvGg = i3 + 1;
                        return true;
                    }
                    l92UM8EiArr = this.ADIKda;
                }
                l92UM8EiArr2 = l92UM8EiArr;
                i3 = i;
            }
        }
    }

    public final void ADIKda(Object obj) {
        if (obj == null) {
            obj = NetworkCallback_011370.K9OlLG;
        }
        AAWjF6fH(null, obj);
    }

    @Override // p000.xAhCtUKWB
    public final L92UM8Ei[] UgSSdblux() {
        return new xOwrEHl3[2];
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0080 A[Catch: all -> 0x0038, TryCatch #0 {all -> 0x0038, blocks: (B:14:0x0034, B:31:0x0078, B:33:0x0080, B:35:0x0085, B:45:0x00a6, B:48:0x00b6, B:50:0x00d8, B:51:0x00db, B:37:0x008b, B:41:0x0092, B:21:0x004b), top: B:58:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0085 A[Catch: all -> 0x0038, TryCatch #0 {all -> 0x0038, blocks: (B:14:0x0034, B:31:0x0078, B:33:0x0080, B:35:0x0085, B:45:0x00a6, B:48:0x00b6, B:50:0x00d8, B:51:0x00db, B:37:0x008b, B:41:0x0092, B:21:0x004b), top: B:58:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x008b A[Catch: all -> 0x0038, TryCatch #0 {all -> 0x0038, blocks: (B:14:0x0034, B:31:0x0078, B:33:0x0080, B:35:0x0085, B:45:0x00a6, B:48:0x00b6, B:50:0x00d8, B:51:0x00db, B:37:0x008b, B:41:0x0092, B:21:0x004b), top: B:58:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x008f  */
    /* JADX WARN: Code duplicated, block: B:40:0x0091  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b6 A[Catch: all -> 0x0038, TryCatch #0 {all -> 0x0038, blocks: (B:14:0x0034, B:31:0x0078, B:33:0x0080, B:35:0x0085, B:45:0x00a6, B:48:0x00b6, B:50:0x00d8, B:51:0x00db, B:37:0x008b, B:41:0x0092, B:21:0x004b), top: B:58:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00d8 A[Catch: all -> 0x0038, TryCatch #0 {all -> 0x0038, blocks: (B:14:0x0034, B:31:0x0078, B:33:0x0080, B:35:0x0085, B:45:0x00a6, B:48:0x00b6, B:50:0x00d8, B:51:0x00db, B:37:0x008b, B:41:0x0092, B:21:0x004b), top: B:58:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10, types: [xOwrEHl3] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v2, types: [L92UM8Ei] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [xOwrEHl3] */
    /* JADX WARN: Type inference failed for: r1v7, types: [xOwrEHl3] */
    /* JADX WARN: Type inference failed for: r1v8, types: [xOwrEHl3] */
    /* JADX WARN: Type inference failed for: r8v1, types: [xAhCtUKWB] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [SupportAawjf6fh_69b418] */
    /* JADX WARN: Type inference failed for: r8v5, types: [SupportAawjf6fh_69b418, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v7, types: [SupportAawjf6fh_69b418] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x00b5 -> B:31:0x0078). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p000.nioH8zx
    public final java.lang.Object f6rOkeW(p000.YwNa7r r13, support.Support_205ba0 r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: support.SupportAawjf6fh_69b418.f6rOkeW(YwNa7r, Support_205ba0):java.lang.Object");
    }

    @Override // p000.w53NJuo74
    public final Object getValue() {
        ba1 ba1Var = NetworkCallback_011370.K9OlLG;
        LyrUgTu.getClass();
        Object objectVolatile = eRfEIjhl.f6rOkeW.getObjectVolatile(this, wZgCypW);
        if (objectVolatile == ba1Var) {
            return null;
        }
        return objectVolatile;
    }

    @Override // p000.xAhCtUKWB
    public final L92UM8Ei l844Z() {
        return new xOwrEHl3();
    }

    @Override // p000.YwNa7r
    public final Object ul9uLJUM(Object obj, Support_205ba0 skjdi) {
        ADIKda(obj);
        return SupportTostring_a86e5b.f6rOkeW;
    }

    @Override // p000.AFxkXTn2
    public final nioH8zx whjgU(URTwCe9Pt uRTwCe9Pt, int i, cLucnww clucnww) {
        return (((i < 0 || i >= 2) && i != -2) || clucnww != cLucnww.AAWjF6fH) ? SupportAawjf6fh_019c81.yzolvGg(this, uRTwCe9Pt, i, clucnww) : this;
    }
}
