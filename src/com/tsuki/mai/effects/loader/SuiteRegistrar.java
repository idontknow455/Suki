package com.tsuki.mai.effects.loader;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import support.SupportG6qht2s_f472d8;
import support.Support_1c669a;
import support.Support_dbadaf;
import support.SupportCgcjahsiim_3c7454;
import support.SupportCgcjahsiim_c76828;
import support.Support_fc5c8d;
import support.Support_e72be8;
import support.SupportCgcjahsiim_3f2a06;
import support.SupportCgcjahsiim_4fe41c;

/* JADX INFO: loaded from: classes3.dex */
public final class SuiteRegistrar {
    public static Map CGCJaHsiIM;
    public static ArrayList GNJJJSAf;
    public static List VjuiSz15;
    public static final HashMap gF9zmS4 = new HashMap();
    public static final HashMap UHRdfFZU = new HashMap();
    public static final Set GKq38MfC = SupportCgcjahsiim_3c7454.oS1pctgTVU("Custom", "Warna", "Distorsi", "Stilisasi", "Blur", "Simulasi", "Generator", "Gerak");

    public static final synchronized void CGCJaHsiIM(Support_dbadaf rVOPG4v9f) {
        if (rVOPG4v9f != null) {
            try {
                if (VjuiSz15()) {
                    ArrayList arrayList = GNJJJSAf;
                    if (arrayList == null) {
                        return;
                    }
                    Map map = CGCJaHsiIM;
                    if (map == null) {
                        return;
                    }
                    List list = (List) gF9zmS4.remove(rVOPG4v9f.UHRdfFZU);
                    if (list != null) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            map.remove((String) it.next());
                        }
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            Object next = it2.next();
                            if (next != null) {
                                String string = next.toString();
                                if (!list.isEmpty()) {
                                    Iterator it3 = list.iterator();
                                    while (it3.hasNext()) {
                                        if (SupportG6qht2s_f472d8.RgszFzzQd(string, (String) it3.next())) {
                                            it2.remove();
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    List list2 = VjuiSz15;
                    if (list2 != null) {
                        list2.remove(rVOPG4v9f.GKq38MfC);
                        list2.remove("520 Pro FX");
                        list2.remove("Tsuki Ultimate 520 Pro FX Suite");
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final synchronized void GNJJJSAf(Support_dbadaf rVOPG4v9f) {
        List listBe1UVu8;
        if (rVOPG4v9f != null) {
            try {
                if (VjuiSz15()) {
                    List list = VjuiSz15;
                    if (list == null) {
                        return;
                    }
                    ArrayList arrayList = GNJJJSAf;
                    if (arrayList == null) {
                        return;
                    }
                    Map map = CGCJaHsiIM;
                    if (map == null) {
                        return;
                    }
                    String str = rVOPG4v9f.GKq38MfC;
                    if (SupportCgcjahsiim_3c7454.GNJJJSAf(str, "Tsuki Ultimate 520 Pro FX Suite") || SupportCgcjahsiim_3c7454.GNJJJSAf(rVOPG4v9f.UHRdfFZU, "tsuki_ultimate_520_pro_suite")) {
                        str = "520 Pro FX";
                        rVOPG4v9f.GKq38MfC = "520 Pro FX";
                    }
                    if (!list.contains(str)) {
                        list.add(str);
                    }
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = rVOPG4v9f.gF9zmS4;
                    int size = arrayList3.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList3.get(i);
                        i++;
                        Support_1c669a m4FSz2N1fE = (Support_1c669a) obj;
                        String str2 = "suite_" + rVOPG4v9f.UHRdfFZU + '_' + m4FSz2N1fE.CGCJaHsiIM;
                        ArrayList arrayList4 = m4FSz2N1fE.UHRdfFZU;
                        ArrayList arrayList5 = new ArrayList();
                        int size2 = arrayList4.size();
                        int i2 = 0;
                        while (i2 < size2) {
                            Object obj2 = arrayList4.get(i2);
                            i2++;
                            String str3 = str;
                            Object objGNJJJSAf = SupportCgcjahsiim_4fe41c.GNJJJSAf((Support_fc5c8d) obj2);
                            if (objGNJJJSAf != null) {
                                arrayList5.add(objGNJJJSAf);
                            }
                            str = str3;
                        }
                        String str4 = str;
                        if (m4FSz2N1fE.GKq38MfC.isEmpty()) {
                            listBe1UVu8 = SupportCgcjahsiim_c76828.be1UVu8(SupportCgcjahsiim_4fe41c.CGCJaHsiIM(m4FSz2N1fE.GNJJJSAf));
                        } else {
                            ArrayList arrayList6 = m4FSz2N1fE.GKq38MfC;
                            SupportCgcjahsiim_3c7454.GKq38MfC(arrayList6, "<this>");
                            ArrayList arrayList7 = new ArrayList(arrayList6.size());
                            int size3 = arrayList6.size();
                            int i3 = 0;
                            while (i3 < size3) {
                                Object obj3 = arrayList6.get(i3);
                                i3++;
                                arrayList7.add(SupportCgcjahsiim_4fe41c.CGCJaHsiIM((String) obj3));
                                arrayList6 = arrayList6;
                            }
                            listBe1UVu8 = arrayList7;
                        }
                        String str5 = m4FSz2N1fE.VjuiSz15;
                        if (str5 == null || str5.length() == 0 || GKq38MfC.contains(str5)) {
                            str5 = str4;
                        }
                        if (!list.contains(str5)) {
                            list.add(str5);
                        }
                        Object objVjuiSz15 = SupportCgcjahsiim_4fe41c.VjuiSz15(str2, m4FSz2N1fE.gF9zmS4, str5, arrayList5, listBe1UVu8);
                        arrayList.add(objVjuiSz15);
                        map.put(str2, objVjuiSz15);
                        HashMap map2 = UHRdfFZU;
                        map2.put(m4FSz2N1fE.CGCJaHsiIM, m4FSz2N1fE);
                        map2.put(str2, m4FSz2N1fE);
                        arrayList2.add(str2);
                        str = str4;
                    }
                    gF9zmS4.put(rVOPG4v9f.UHRdfFZU, arrayList2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final synchronized boolean VjuiSz15() {
        return (GNJJJSAf == null || CGCJaHsiIM == null || VjuiSz15 == null) ? false : true;
    }

    public static final synchronized void onCatalogReady(ArrayList arrayList, Map map, List list) {
        try {
            GNJJJSAf = arrayList;
            CGCJaHsiIM = map;
            if (list == null || (list instanceof ArrayList)) {
                if (list == null || (list instanceof Support_e72be8)) {
                    list = null;
                }
                VjuiSz15 = list;
            } else {
                ArrayList arrayList2 = new ArrayList(list);
                VjuiSz15 = arrayList2;
                SupportCgcjahsiim_4fe41c.GKq38MfC(arrayList2);
            }
            SupportCgcjahsiim_3f2a06.IIZXRTC();
        } catch (Throwable th) {
            throw th;
        }
    }
}
