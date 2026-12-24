package support;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class SupportEtxmi_0ad8ed implements Support_340a26, GDlMcAC, vcdmTr, kmkB5Mu2w, YsV9M, DMmlvZrp, uuCIKQ, InrBp, opumC, nPAygCndc, XXCGk6r, WV2aqH, UftsY, VIdnNesEt, a9Ig0kYq, V23xdQX, DTLZnwC3, AE07N0, ouRKf1 {
    public final boolean AAWjF6fH;
    public final int ADIKda;
    public SupportEzdzcv6_cbba2d ETXmI;
    public Object QVd7WzeM;
    public ArrayList yzolvGg;

    public SupportEtxmi_0ad8ed(Object obj, boolean z, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = z;
        this.QVd7WzeM = obj;
    }

    @Override // p000.uuCIKQ
    public final /* bridge */ /* synthetic */ Object AAWjF6fH(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Integer num) {
        return wZgCypW(obj, obj2, obj3, obj4, obj5, obj6, (SupportUhkhm3qdn_117c78) obj7, num.intValue());
    }

    @Override // p000.nPAygCndc
    public final /* bridge */ /* synthetic */ Object ADIKda(Object obj, Float f, Long l, Long l2, Float f2, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Number number) {
        return QVd7WzeM(obj, f, l, l2, f2, obj2, obj3, obj4, obj5, (SupportUhkhm3qdn_117c78) obj6, number.intValue());
    }

    public final Object ETXmI(Object obj, Object obj2, SupportUhkhm3qdn_117c78 a9wpCYS, int i) {
        a9wpCYS.tGbU5au(this.ADIKda);
        K9OlLG(a9wpCYS);
        int iKYyJL6z = a9wpCYS.HFMOOd6dn(this) ? ViewClickListener_5f63a4.kYyJL6z(2, 2) : ViewClickListener_5f63a4.kYyJL6z(1, 2);
        Object obj3 = this.QVd7WzeM;
        obj3.getClass();
        Nah0nt.QVd7WzeM(4, obj3);
        Object objL844Z = ((vcdmTr) obj3).l844Z(obj, obj2, a9wpCYS, Integer.valueOf(iKYyJL6z | i));
        SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS = a9wpCYS.v1apS();
        if (d1j8kzvblVarV1apS != null) {
            d1j8kzvblVarV1apS.ul9uLJUM = new p5pMSR(this, obj, obj2, i, 5);
        }
        return objL844Z;
    }

    @Override // p000.kmkB5Mu2w
    public final /* bridge */ /* synthetic */ Object HFMOOd6dn(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return yzolvGg(obj, obj2, obj3, (SupportUhkhm3qdn_117c78) obj4, ((Number) obj5).intValue());
    }

    public final void K9OlLG(SupportUhkhm3qdn_117c78 a9wpCYS) {
        SupportEzdzcv6_cbba2d d1j8kzvblVarWG8XtF;
        if (!this.AAWjF6fH || (d1j8kzvblVarWG8XtF = a9wpCYS.wG8XtF()) == null) {
            return;
        }
        d1j8kzvblVarWG8XtF.whjgU |= 1;
        SupportEzdzcv6_cbba2d d1j8kzvblVar = this.ETXmI;
        if (d1j8kzvblVar == null || !d1j8kzvblVar.f6rOkeW() || d1j8kzvblVar == d1j8kzvblVarWG8XtF || NetworkCallback_011370.efpUr(d1j8kzvblVar.ezDzCv6, d1j8kzvblVarWG8XtF.ezDzCv6)) {
            this.ETXmI = d1j8kzvblVarWG8XtF;
            return;
        }
        ArrayList arrayList = this.yzolvGg;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList();
            this.yzolvGg = arrayList2;
            arrayList2.add(d1j8kzvblVarWG8XtF);
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            SupportEzdzcv6_cbba2d d1j8kzvblVar2 = (SupportEzdzcv6_cbba2d) arrayList.get(i);
            if (d1j8kzvblVar2 == null || !d1j8kzvblVar2.f6rOkeW() || d1j8kzvblVar2 == d1j8kzvblVarWG8XtF || NetworkCallback_011370.efpUr(d1j8kzvblVar2.ezDzCv6, d1j8kzvblVarWG8XtF.ezDzCv6)) {
                arrayList.set(i, d1j8kzvblVarWG8XtF);
                return;
            }
        }
        arrayList.add(d1j8kzvblVarWG8XtF);
    }

    public final Object LyrUgTu(Object obj, Object obj2, Object obj3, Object obj4, SupportUhkhm3qdn_117c78 a9wpCYS, int i) {
        a9wpCYS.tGbU5au(this.ADIKda);
        K9OlLG(a9wpCYS);
        int iKYyJL6z = a9wpCYS.HFMOOd6dn(this) ? ViewClickListener_5f63a4.kYyJL6z(2, 4) : ViewClickListener_5f63a4.kYyJL6z(1, 4);
        Object obj5 = this.QVd7WzeM;
        obj5.getClass();
        Nah0nt.QVd7WzeM(6, obj5);
        Object objUgSSdblux = ((YsV9M) obj5).UgSSdblux(obj, obj2, obj3, obj4, a9wpCYS, Integer.valueOf(i | iKYyJL6z));
        SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS = a9wpCYS.v1apS();
        if (d1j8kzvblVarV1apS != null) {
            d1j8kzvblVarV1apS.ul9uLJUM = new Bg9QtG(this, obj, obj2, obj3, obj4, i, 0);
        }
        return objUgSSdblux;
    }

    public final Object QVd7WzeM(Object obj, Float f, Long l, Long l2, Float f2, Object obj2, Object obj3, Object obj4, Object obj5, SupportUhkhm3qdn_117c78 a9wpCYS, int i) {
        a9wpCYS.tGbU5au(this.ADIKda);
        K9OlLG(a9wpCYS);
        int iKYyJL6z = a9wpCYS.HFMOOd6dn(this) ? ViewClickListener_5f63a4.kYyJL6z(2, 9) : ViewClickListener_5f63a4.kYyJL6z(1, 9);
        Object obj6 = this.QVd7WzeM;
        obj6.getClass();
        Nah0nt.QVd7WzeM(11, obj6);
        Object objADIKda = ((nPAygCndc) obj6).ADIKda(obj, f, l, l2, f2, obj2, obj3, obj4, obj5, a9wpCYS, Integer.valueOf(i | iKYyJL6z));
        SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS = a9wpCYS.v1apS();
        if (d1j8kzvblVarV1apS != null) {
            d1j8kzvblVarV1apS.ul9uLJUM = new kK68jSJK(this, obj, f, l, l2, f2, obj2, obj3, obj4, obj5, i);
        }
        return objADIKda;
    }

    @Override // p000.YsV9M
    public final /* bridge */ /* synthetic */ Object UgSSdblux(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        return LyrUgTu(obj, obj2, obj3, obj4, (SupportUhkhm3qdn_117c78) obj5, ((Number) obj6).intValue());
    }

    @Override // support.Support_340a26
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ul9uLJUM(((Number) obj2).intValue(), (SupportUhkhm3qdn_117c78) obj);
    }

    @Override // p000.vcdmTr
    public final /* bridge */ /* synthetic */ Object l844Z(Object obj, Object obj2, Object obj3, Object obj4) {
        return ETXmI(obj, obj2, (SupportUhkhm3qdn_117c78) obj3, ((Number) obj4).intValue());
    }

    public final Object pCMOplmOO(Object obj, SupportUhkhm3qdn_117c78 a9wpCYS, int i) {
        a9wpCYS.tGbU5au(this.ADIKda);
        K9OlLG(a9wpCYS);
        int iKYyJL6z = a9wpCYS.HFMOOd6dn(this) ? ViewClickListener_5f63a4.kYyJL6z(2, 1) : ViewClickListener_5f63a4.kYyJL6z(1, 1);
        Object obj2 = this.QVd7WzeM;
        obj2.getClass();
        Nah0nt.QVd7WzeM(3, obj2);
        Object objWhjgU = ((GDlMcAC) obj2).whjgU(obj, a9wpCYS, Integer.valueOf(iKYyJL6z | i));
        SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS = a9wpCYS.v1apS();
        if (d1j8kzvblVarV1apS != null) {
            d1j8kzvblVarV1apS.ul9uLJUM = new xPNig(this, obj, i, 0);
        }
        return objWhjgU;
    }

    public final Object ul9uLJUM(int i, SupportUhkhm3qdn_117c78 a9wpCYS) {
        a9wpCYS.tGbU5au(this.ADIKda);
        K9OlLG(a9wpCYS);
        int iKYyJL6z = i | (a9wpCYS.HFMOOd6dn(this) ? ViewClickListener_5f63a4.kYyJL6z(2, 0) : ViewClickListener_5f63a4.kYyJL6z(1, 0));
        Object obj = this.QVd7WzeM;
        obj.getClass();
        Nah0nt.QVd7WzeM(2, obj);
        Object objInvoke = ((Support_340a26) obj).invoke(a9wpCYS, Integer.valueOf(iKYyJL6z));
        SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS = a9wpCYS.v1apS();
        if (d1j8kzvblVarV1apS != null) {
            d1j8kzvblVarV1apS.ul9uLJUM = new kd8oJ(2, this, SupportEtxmi_0ad8ed.class, "invoke", "invoke(Landroidx/compose/runtime/Composer;I)Ljava/lang/Object;", 8, 0);
        }
        return objInvoke;
    }

    public final Object wZgCypW(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, SupportUhkhm3qdn_117c78 a9wpCYS, int i) {
        a9wpCYS.tGbU5au(this.ADIKda);
        K9OlLG(a9wpCYS);
        int iKYyJL6z = a9wpCYS.HFMOOd6dn(this) ? ViewClickListener_5f63a4.kYyJL6z(2, 6) : ViewClickListener_5f63a4.kYyJL6z(1, 6);
        Object obj7 = this.QVd7WzeM;
        obj7.getClass();
        Nah0nt.QVd7WzeM(8, obj7);
        Object objAAWjF6fH = ((uuCIKQ) obj7).AAWjF6fH(obj, obj2, obj3, obj4, obj5, obj6, a9wpCYS, Integer.valueOf(i | iKYyJL6z));
        SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS = a9wpCYS.v1apS();
        if (d1j8kzvblVarV1apS != null) {
            d1j8kzvblVarV1apS.ul9uLJUM = new hHIvn(this, obj, obj2, obj3, obj4, obj5, obj6, i);
        }
        return objAAWjF6fH;
    }

    @Override // p000.GDlMcAC
    public final /* bridge */ /* synthetic */ Object whjgU(Object obj, Object obj2, Object obj3) {
        return pCMOplmOO(obj, (SupportUhkhm3qdn_117c78) obj2, ((Number) obj3).intValue());
    }

    public final Object yzolvGg(Object obj, Object obj2, Object obj3, SupportUhkhm3qdn_117c78 a9wpCYS, int i) {
        a9wpCYS.tGbU5au(this.ADIKda);
        K9OlLG(a9wpCYS);
        int iKYyJL6z = a9wpCYS.HFMOOd6dn(this) ? ViewClickListener_5f63a4.kYyJL6z(2, 3) : ViewClickListener_5f63a4.kYyJL6z(1, 3);
        Object obj4 = this.QVd7WzeM;
        obj4.getClass();
        Nah0nt.QVd7WzeM(5, obj4);
        Object objHFMOOd6dn = ((kmkB5Mu2w) obj4).HFMOOd6dn(obj, obj2, obj3, a9wpCYS, Integer.valueOf(iKYyJL6z | i));
        SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS = a9wpCYS.v1apS();
        if (d1j8kzvblVarV1apS != null) {
            d1j8kzvblVarV1apS.ul9uLJUM = new my2ujXwbl(this, obj, obj2, obj3, i);
        }
        return objHFMOOd6dn;
    }
}
