package support;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Binder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes2.dex */
public final class SupportL844z_588ee1 implements y71 {
    public boolean AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public Object ETXmI;
    public Object QVd7WzeM;

    public SupportL844z_588ee1(int i) {
        this.ADIKda = i;
        switch (i) {
            case 9:
                this.ETXmI = AbstractC0752o4.whjgU;
                break;
            case 13:
                this.QVd7WzeM = new Object();
                break;
            default:
                this.QVd7WzeM = new Object();
                this.ETXmI = null;
                this.AAWjF6fH = false;
                break;
        }
    }

    public static SupportL844z_588ee1 l844Z(d21 d21Var) {
        return new SupportL844z_588ee1(new C0585jm(14, d21Var));
    }

    public void AAWjF6fH(InterfaceC0463g9 interfaceC0463g9) {
        synchronized (this.QVd7WzeM) {
            try {
                if (((C0426f9) this.ETXmI) == null) {
                    this.ETXmI = new C0426f9();
                }
                C0426f9 c0426f9 = (C0426f9) this.ETXmI;
                synchronized (c0426f9.QVd7WzeM) {
                    c0426f9.LyrUgTu.add(interfaceC0463g9);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized void ADIKda(int i) {
        if (this.AAWjF6fH) {
            return;
        }
        this.AAWjF6fH = true;
        wZgCypW(new q90(i, og0.ezDzCv6(i, ((re0) this.QVd7WzeM).f6rOkeW), "undefined", null, null));
    }

    public void ETXmI(InterfaceC0463g9 interfaceC0463g9) {
        synchronized (this.QVd7WzeM) {
            try {
                C0426f9 c0426f9 = (C0426f9) this.ETXmI;
                if (c0426f9 == null) {
                    return;
                }
                synchronized (c0426f9.QVd7WzeM) {
                    c0426f9.LyrUgTu.remove(interfaceC0463g9);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void HFMOOd6dn(b02 b02Var) {
        synchronized (this.QVd7WzeM) {
            try {
                if (((ArrayDeque) this.ETXmI) == null) {
                    this.ETXmI = new ArrayDeque();
                }
                ((ArrayDeque) this.ETXmI).add(b02Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean K9OlLG() {
        synchronized (this.QVd7WzeM) {
            try {
                C0426f9 c0426f9 = (C0426f9) this.ETXmI;
                if (c0426f9 == null) {
                    return false;
                }
                return c0426f9.ETXmI.get();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public SupportL844z_588ee1 LyrUgTu(c21 c21Var) {
        c21Var.getClass();
        return new SupportL844z_588ee1((s21) this.ETXmI, this.AAWjF6fH, c21Var);
    }

    public void QVd7WzeM(w42 w42Var) {
        b02 b02Var;
        synchronized (this.QVd7WzeM) {
            if (((ArrayDeque) this.ETXmI) != null && !this.AAWjF6fH) {
                this.AAWjF6fH = true;
                while (true) {
                    synchronized (this.QVd7WzeM) {
                        try {
                            b02Var = (b02) ((ArrayDeque) this.ETXmI).poll();
                            if (b02Var == null) {
                                this.AAWjF6fH = false;
                                return;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    b02Var.f6rOkeW(w42Var);
                }
            }
        }
    }

    public void UgSSdblux(Context context) {
        synchronized (this.QVd7WzeM) {
            try {
                if (!this.AAWjF6fH) {
                    Context applicationContext = context.getApplicationContext();
                    if (applicationContext == null) {
                        applicationContext = context;
                    }
                    Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
                    if (application == null) {
                        int i = s90.whjgU;
                        s90.HFMOOd6dn("Can not cast Context to Application");
                        return;
                    }
                    if (((C0426f9) this.ETXmI) == null) {
                        this.ETXmI = new C0426f9();
                    }
                    C0426f9 c0426f9 = (C0426f9) this.ETXmI;
                    if (!c0426f9.VqSO4Lt) {
                        application.registerActivityLifecycleCallbacks(c0426f9);
                        if (context instanceof Activity) {
                            c0426f9.f6rOkeW((Activity) context);
                        }
                        c0426f9.AAWjF6fH = application;
                        c0426f9.qLct9R1Ik = ((Long) C0459g5.l844Z.ezDzCv6.f6rOkeW(AbstractC1006tc.sUIDbO)).longValue();
                        c0426f9.VqSO4Lt = true;
                    }
                    this.AAWjF6fH = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public List VqSO4Lt(CharSequence charSequence) {
        charSequence.getClass();
        Iterator itQVd7WzeM = ((s21) this.ETXmI).QVd7WzeM(this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (true) {
            r21 r21Var = (r21) itQVd7WzeM;
            if (!r21Var.hasNext()) {
                return Collections.unmodifiableList(arrayList);
            }
            arrayList.add((String) r21Var.next());
        }
    }

    @Override // p000.y71
    public void efpUr(Throwable th) {
        hp0 hp0Var = (hp0) this.ETXmI;
        if (hp0Var.ul9uLJUM()) {
            kp0 kp0Var = (kp0) this.QVd7WzeM;
            hp0Var.l844Z(th);
            hp0Var.whjgU(false);
            kp0Var.f6rOkeW(hp0Var);
            if (this.AAWjF6fH) {
                kp0Var.pCMOplmOO();
            }
        }
    }

    public void ezDzCv6() {
        if (this.AAWjF6fH) {
            FfwSpBk.f6rOkeW((FfwSpBk) this.ETXmI, (daAp3zg) this.QVd7WzeM);
        }
    }

    public boolean f6rOkeW(long j) {
        Object obj;
        List list = (List) ((kKz4q) this.ETXmI).AAWjF6fH;
        int size = list.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = list.get(i);
            if (VVuLd.rGxYDgGQl(((xF2UsvG) obj).f6rOkeW, j)) {
                break;
            }
            i++;
        }
        xF2UsvG xf2usvg = (xF2UsvG) obj;
        if (xf2usvg != null) {
            return xf2usvg.pCMOplmOO;
        }
        return false;
    }

    public /* synthetic */ void pCMOplmOO() {
        synchronized (this.ETXmI) {
            try {
                C0089ca c0089ca = (C0089ca) this.QVd7WzeM;
                if (c0089ca == null) {
                    return;
                }
                c0089ca.wZgCypW();
                this.QVd7WzeM = null;
                Binder.flushPendingCommands();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.y71
    /* JADX INFO: renamed from: rGxYDgGQl */
    public void mo477rGxYDgGQl(Object obj) {
        hp0 hp0Var = (hp0) this.ETXmI;
        hp0Var.whjgU(true);
        kp0 kp0Var = (kp0) this.QVd7WzeM;
        kp0Var.f6rOkeW(hp0Var);
        if (this.AAWjF6fH) {
            kp0Var.pCMOplmOO();
        }
    }

    public String toString() {
        switch (this.ADIKda) {
            case 4:
                return "SingleSelectionLayout(isStartHandle=" + this.AAWjF6fH + ", crossed=" + whjgU() + ", info=\n\t" + ((ZsGXTw2sM) this.ETXmI) + ')';
            default:
                return super.toString();
        }
    }

    public long ul9uLJUM(TYxuuP tYxuuP, long j, boolean z, w0AmcI w0amci) {
        FfwSpBk ffwSpBk = (FfwSpBk) this.ETXmI;
        long jEzDzCv6 = FfwSpBk.ezDzCv6(ffwSpBk, tYxuuP, j, z, false, w0amci, false);
        if (!daAp3zg.f6rOkeW(jEzDzCv6, (daAp3zg) this.QVd7WzeM)) {
            this.AAWjF6fH = false;
        }
        ffwSpBk.K9OlLG(daAp3zg.ezDzCv6(jEzDzCv6) ? g6ImBxL5.QVd7WzeM : g6ImBxL5.AAWjF6fH);
        return jEzDzCv6;
    }

    public synchronized void wZgCypW(q90 q90Var) {
        int i = 1;
        if (true == ((Boolean) C0459g5.l844Z.ezDzCv6.f6rOkeW(AbstractC1006tc.RuFVU)).booleanValue()) {
            i = 3;
        }
        ((C0872pq) this.ETXmI).whjgU(new se0(i, q90Var));
    }

    public khNjx whjgU() {
        ZsGXTw2sM zsGXTw2sM = (ZsGXTw2sM) this.ETXmI;
        int i = zsGXTw2sM.AAWjF6fH;
        int i2 = zsGXTw2sM.QVd7WzeM;
        if (i < i2) {
            return khNjx.AAWjF6fH;
        }
        return i > i2 ? khNjx.ADIKda : khNjx.QVd7WzeM;
    }

    public Activity yzolvGg() {
        synchronized (this.QVd7WzeM) {
            try {
                C0426f9 c0426f9 = (C0426f9) this.ETXmI;
                if (c0426f9 == null) {
                    return null;
                }
                return c0426f9.ADIKda;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public SupportL844z_588ee1(Context context, int i) {
        this.ADIKda = i;
        switch (i) {
            case 9:
                ExecutorService executorService = AbstractC0752o4.whjgU;
                this.ETXmI = executorService;
                executorService.execute(new d10(this, 21, context));
                break;
            default:
                this.ETXmI = new Object();
                break;
        }
    }

    public /* synthetic */ SupportL844z_588ee1(Cloneable cloneable, Object obj, int i) {
        this.ADIKda = i;
        this.QVd7WzeM = cloneable;
        this.ETXmI = obj;
    }

    public SupportL844z_588ee1(kp0 kp0Var, hp0 hp0Var, boolean z) {
        this.ADIKda = 11;
        this.QVd7WzeM = kp0Var;
        this.ETXmI = hp0Var;
        this.AAWjF6fH = z;
    }

    public SupportL844z_588ee1(s21 s21Var, boolean z, c21 c21Var) {
        this.ADIKda = 12;
        this.ETXmI = s21Var;
        this.AAWjF6fH = z;
        this.QVd7WzeM = c21Var;
    }

    public SupportL844z_588ee1(C1181y2 c1181y2) {
        this.ADIKda = 6;
        this.QVd7WzeM = c1181y2.nccOKIk2y();
        this.AAWjF6fH = c1181y2.efpUr();
        this.ETXmI = c1181y2.wG8XtF();
        c1181y2.YjE2wtb2();
    }

    public SupportL844z_588ee1(og0 og0Var, re0 re0Var, C0872pq c0872pq) {
        this.ADIKda = 10;
        this.QVd7WzeM = re0Var;
        this.ETXmI = c0872pq;
        this.AAWjF6fH = false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SupportL844z_588ee1(s21 s21Var) {
        this(s21Var, false, (c21) f21.AAWjF6fH);
        this.ADIKda = 12;
    }

    public SupportL844z_588ee1(boolean z, SupportF6rokew_543f96 ov6mvb) {
        this.ADIKda = 0;
        ov6mvb.getClass();
        this.AAWjF6fH = z;
        this.QVd7WzeM = ov6mvb;
    }

    public SupportL844z_588ee1(wa7yqk wa7yqkVar, wIsBA wisba) {
        this.ADIKda = 1;
        this.QVd7WzeM = new Object();
        this.ETXmI = new ArrayList();
    }

    public SupportL844z_588ee1(boolean z, hgDwR hgdwr, ZsGXTw2sM zsGXTw2sM) {
        this.ADIKda = 4;
        this.AAWjF6fH = z;
        this.QVd7WzeM = hgdwr;
        this.ETXmI = zsGXTw2sM;
    }

    public SupportL844z_588ee1(FfwSpBk ffwSpBk) {
        this.ADIKda = 5;
        this.ETXmI = ffwSpBk;
        this.AAWjF6fH = true;
    }
}
