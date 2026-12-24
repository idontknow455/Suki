package support;

/* JADX INFO: loaded from: classes.dex */
public final class SupportUgssdblux_0b671b extends XlxuYhds9 implements x2n37pS {
    public static final SupportUgssdblux_0b671b LyrUgTu = new SupportUgssdblux_0b671b(QP2v47NP8.l844Z, 0);

    @Override // p000.XlxuYhds9
    public final dfMed UgSSdblux() {
        EvFWE1Xom evFWE1Xom = new EvFWE1Xom(this);
        evFWE1Xom.wZgCypW = this;
        return evFWE1Xom;
    }

    @Override // p000.XlxuYhds9, p000.suym7, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof GYt7G) {
            return super.containsKey((GYt7G) obj);
        }
        return false;
    }

    @Override // p000.suym7, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof qSmQx) {
            return super.containsValue((qSmQx) obj);
        }
        return false;
    }

    @Override // p000.XlxuYhds9, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj instanceof GYt7G) {
            return (qSmQx) super.get((GYt7G) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof GYt7G) ? obj2 : (qSmQx) super.getOrDefault((GYt7G) obj, (qSmQx) obj2);
    }

    @Override // p000.XlxuYhds9
    public final dfMed l844Z() {
        EvFWE1Xom evFWE1Xom = new EvFWE1Xom(this);
        evFWE1Xom.wZgCypW = this;
        return evFWE1Xom;
    }

    public final SupportUgssdblux_0b671b pCMOplmOO(GYt7G gYt7G, qSmQx qsmqx) {
        C0877pv c0877pvO6GpiiET = this.QVd7WzeM.O6GpiiET(gYt7G.hashCode(), gYt7G, qsmqx, 0);
        return c0877pvO6GpiiET == null ? this : new SupportUgssdblux_0b671b((QP2v47NP8) c0877pvO6GpiiET.QVd7WzeM, this.ETXmI + c0877pvO6GpiiET.AAWjF6fH);
    }
}
