package com.tsuki.mai.compat;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import support.SupportF6rokew_8c6358;
import support.SupportF6rokew_45c9ae;
import support.SupportG6qht2s_f472d8;
import support.SupportWhjgu_76cf8f;
import support.SupportCgcjahsiim_3c7454;
import support.SupportCgcjahsiim_c76828;

/* JADX INFO: loaded from: classes3.dex */
public final class ProjectCompatMigrator {
    public static String CGCJaHsiIM(Object obj, HashSet hashSet) {
        int length;
        if (!(obj instanceof String) || hashSet == null || hashSet.isEmpty()) {
            return null;
        }
        String str = (String) obj;
        if (!SupportG6qht2s_f472d8.Zzys6L4(str, "fx:") || !str.endsWith(":crop") || (length = str.length() - 5) <= 3) {
            return null;
        }
        String strSubstring = str.substring(3, length);
        SupportCgcjahsiim_3c7454.UHRdfFZU(strSubstring, "substring(...)");
        if (hashSet.contains(strSubstring)) {
            return strSubstring;
        }
        return null;
    }

    public static LinkedHashMap GNJJJSAf(Map map, Object obj) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(map.size());
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (key == obj || (key != null && key.equals(obj))) {
                break;
            }
            linkedHashMap.put(key, value);
        }
        return linkedHashMap;
    }

    public static final float VjuiSz15(float f) {
        if (Float.isNaN(f) || Float.isInfinite(f) || f <= 0.001f) {
            return -0.5f;
        }
        return SupportCgcjahsiim_c76828.gF9zmS4((1.0f - (1.0f / f)) * 0.5f, -0.5f, 0.49f);
    }

    public static final boolean gF9zmS4(float f) {
        return (Float.isNaN(f) || Float.isInfinite(f) || f <= 0.495f) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:134:0x01ff A[Catch: all -> 0x0419, LOOP:7: B:133:0x01fd->B:134:0x01ff, LOOP_END, TryCatch #0 {all -> 0x0419, blocks: (B:5:0x0006, B:8:0x000c, B:11:0x0014, B:12:0x001e, B:15:0x0028, B:17:0x0030, B:21:0x0037, B:22:0x003b, B:24:0x0041, B:26:0x0049, B:30:0x0050, B:32:0x0058, B:35:0x005e, B:36:0x0063, B:37:0x0066, B:39:0x006a, B:41:0x0070, B:43:0x0074, B:46:0x0082, B:48:0x0089, B:52:0x0093, B:55:0x009a, B:57:0x00a0, B:58:0x00a8, B:60:0x00ae, B:62:0x00b6, B:66:0x00bd, B:67:0x00c5, B:69:0x00cb, B:73:0x00e2, B:76:0x00e9, B:78:0x00ed, B:82:0x00f4, B:85:0x00fb, B:86:0x00ff, B:88:0x0105, B:90:0x010d, B:93:0x0119, B:94:0x011e, B:95:0x0122, B:96:0x012b, B:98:0x0131, B:100:0x0143, B:104:0x014c, B:106:0x0153, B:108:0x015a, B:110:0x0162, B:112:0x016d, B:114:0x0174, B:116:0x0183, B:118:0x018b, B:120:0x0192, B:124:0x01a0, B:127:0x01a8, B:132:0x01f3, B:134:0x01ff, B:136:0x020b, B:137:0x020e, B:141:0x021b, B:142:0x0220, B:145:0x022b, B:147:0x0231, B:151:0x023b, B:153:0x0241, B:154:0x024a, B:156:0x0250, B:158:0x0262, B:162:0x026b, B:164:0x0276, B:165:0x027f, B:167:0x0285, B:169:0x0299, B:171:0x029d, B:172:0x02b1, B:174:0x02b7, B:176:0x02c3, B:177:0x0329, B:181:0x0346, B:182:0x034b, B:186:0x0362, B:190:0x0370, B:191:0x0375, B:194:0x0382, B:200:0x0393, B:204:0x03e8, B:208:0x03f7, B:207:0x03f1, B:203:0x03e2), top: B:212:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:136:0x020b A[Catch: all -> 0x0419, TryCatch #0 {all -> 0x0419, blocks: (B:5:0x0006, B:8:0x000c, B:11:0x0014, B:12:0x001e, B:15:0x0028, B:17:0x0030, B:21:0x0037, B:22:0x003b, B:24:0x0041, B:26:0x0049, B:30:0x0050, B:32:0x0058, B:35:0x005e, B:36:0x0063, B:37:0x0066, B:39:0x006a, B:41:0x0070, B:43:0x0074, B:46:0x0082, B:48:0x0089, B:52:0x0093, B:55:0x009a, B:57:0x00a0, B:58:0x00a8, B:60:0x00ae, B:62:0x00b6, B:66:0x00bd, B:67:0x00c5, B:69:0x00cb, B:73:0x00e2, B:76:0x00e9, B:78:0x00ed, B:82:0x00f4, B:85:0x00fb, B:86:0x00ff, B:88:0x0105, B:90:0x010d, B:93:0x0119, B:94:0x011e, B:95:0x0122, B:96:0x012b, B:98:0x0131, B:100:0x0143, B:104:0x014c, B:106:0x0153, B:108:0x015a, B:110:0x0162, B:112:0x016d, B:114:0x0174, B:116:0x0183, B:118:0x018b, B:120:0x0192, B:124:0x01a0, B:127:0x01a8, B:132:0x01f3, B:134:0x01ff, B:136:0x020b, B:137:0x020e, B:141:0x021b, B:142:0x0220, B:145:0x022b, B:147:0x0231, B:151:0x023b, B:153:0x0241, B:154:0x024a, B:156:0x0250, B:158:0x0262, B:162:0x026b, B:164:0x0276, B:165:0x027f, B:167:0x0285, B:169:0x0299, B:171:0x029d, B:172:0x02b1, B:174:0x02b7, B:176:0x02c3, B:177:0x0329, B:181:0x0346, B:182:0x034b, B:186:0x0362, B:190:0x0370, B:191:0x0375, B:194:0x0382, B:200:0x0393, B:204:0x03e8, B:208:0x03f7, B:207:0x03f1, B:203:0x03e2), top: B:212:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:267:0x020e A[SYNTHETIC] */
    public static final SupportF6rokew_45c9ae migrateLoadedProject(SupportF6rokew_45c9ae cIEeezFy) {
        LinkedHashMap linkedHashMap;
        LinkedHashMap linkedHashMap2;
        Iterator it;
        HashSet hashSet;
        LinkedHashMap linkedHashMap3;
        Iterator it2;
        HashSet hashSet2;
        Iterator it3;
        LinkedHashMap linkedHashMap4;
        Iterator it4;
        Iterator it5;
        Object hyAptSK;
        int i;
        ArrayList arrayList = null;
        if (cIEeezFy == null) {
            return null;
        }
        try {
            Map map = cIEeezFy.efpUr;
            if (map != null && !map.isEmpty()) {
                HashSet hashSet3 = null;
                HashSet hashSet4 = null;
                for (Object obj : map.values()) {
                    List list = obj instanceof List ? (List) obj : null;
                    if (list != null) {
                        for (Object obj2 : list) {
                            SupportWhjgu_76cf8f hyAptSK2 = obj2 instanceof SupportWhjgu_76cf8f ? (SupportWhjgu_76cf8f) obj2 : null;
                            if (hyAptSK2 != null && SupportCgcjahsiim_3c7454.GNJJJSAf(hyAptSK2.whjgU, "motion_tile")) {
                                String str = hyAptSK2.f6rOkeW;
                                if (str != null) {
                                    if (hashSet3 == null) {
                                        hashSet3 = new HashSet();
                                    }
                                    hashSet3.add(str);
                                }
                                Map map2 = hyAptSK2.ul9uLJUM;
                                Object obj3 = map2 != null ? map2.get("crop") : null;
                                if ((obj3 instanceof Number) && gF9zmS4(((Number) obj3).floatValue())) {
                                    if (hashSet4 == null) {
                                        hashSet4 = new HashSet();
                                    }
                                    if (str != null) {
                                        hashSet4.add(str);
                                    }
                                }
                            }
                        }
                    }
                }
                if (hashSet3 != null || hashSet4 != null) {
                    Map map3 = cIEeezFy.u7AVZt5;
                    if (hashSet3 != null && map3 != null && !map3.isEmpty()) {
                        for (Object obj4 : map3.values()) {
                            Map map4 = obj4 instanceof Map ? (Map) obj4 : null;
                            if (map4 != null) {
                                for (Map.Entry entry : map4.entrySet()) {
                                    Object key = entry.getKey();
                                    Object value = entry.getValue();
                                    String strCGCJaHsiIM = CGCJaHsiIM(key, hashSet3);
                                    if (strCGCJaHsiIM != null && (hashSet4 == null || !hashSet4.contains(strCGCJaHsiIM))) {
                                        List list2 = value instanceof List ? (List) value : null;
                                        if (list2 != null && !list2.isEmpty()) {
                                            for (Object obj5 : list2) {
                                                if ((obj5 instanceof SupportF6rokew_8c6358) && gF9zmS4(((SupportF6rokew_8c6358) obj5).QVd7WzeM)) {
                                                    if (hashSet4 == null) {
                                                        hashSet4 = new HashSet();
                                                    }
                                                    hashSet4.add(strCGCJaHsiIM);
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    Iterator it6 = map.entrySet().iterator();
                    LinkedHashMap linkedHashMapGNJJJSAf = null;
                    while (it6.hasNext()) {
                        Map.Entry entry2 = (Map.Entry) it6.next();
                        Object key2 = entry2.getKey();
                        Object value2 = entry2.getValue();
                        List list3 = value2 instanceof List ? (List) value2 : arrayList;
                        if (list3 == null) {
                            if (linkedHashMapGNJJJSAf != null) {
                                linkedHashMapGNJJJSAf.put(key2, value2);
                            }
                            it4 = it6;
                        } else {
                            int size = list3.size();
                            int i2 = 0;
                            while (i2 < size) {
                                Object obj6 = list3.get(i2);
                                if ((obj6 instanceof SupportWhjgu_76cf8f) && SupportCgcjahsiim_3c7454.GNJJJSAf(((SupportWhjgu_76cf8f) obj6).whjgU, "motion_tile") && ((SupportWhjgu_76cf8f) obj6).ul9uLJUM != null) {
                                    Object obj7 = ((SupportWhjgu_76cf8f) obj6).ul9uLJUM.get("crop");
                                    it5 = it6;
                                    if (obj7 instanceof Number) {
                                        float fFloatValue = ((Number) obj7).floatValue();
                                        boolean z = (hashSet4 == null || ((SupportWhjgu_76cf8f) obj6).f6rOkeW == null || !hashSet4.contains(((SupportWhjgu_76cf8f) obj6).f6rOkeW)) ? false : true;
                                        if (gF9zmS4(fFloatValue) || z) {
                                            LinkedHashMap linkedHashMap5 = new LinkedHashMap(((SupportWhjgu_76cf8f) obj6).ul9uLJUM);
                                            linkedHashMap5.put("crop", Float.valueOf(VjuiSz15(fFloatValue)));
                                            hyAptSK = new SupportWhjgu_76cf8f(((SupportWhjgu_76cf8f) obj6).f6rOkeW, ((SupportWhjgu_76cf8f) obj6).whjgU, ((SupportWhjgu_76cf8f) obj6).ezDzCv6, linkedHashMap5, ((SupportWhjgu_76cf8f) obj6).l844Z, ((SupportWhjgu_76cf8f) obj6).UgSSdblux);
                                        }
                                    }
                                    if (hyAptSK != obj6 && arrayList == null) {
                                        arrayList = new ArrayList(list3.size());
                                        for (i = 0; i < i2; i++) {
                                            arrayList.add(list3.get(i));
                                        }
                                    }
                                    if (arrayList != null) {
                                        arrayList.add(hyAptSK);
                                    }
                                    i2++;
                                    it6 = it5;
                                } else {
                                    it5 = it6;
                                }
                                hyAptSK = obj6;
                                if (hyAptSK != obj6) {
                                    arrayList = new ArrayList(list3.size());
                                    while (i < i2) {
                                        arrayList.add(list3.get(i));
                                    }
                                }
                                if (arrayList != null) {
                                    arrayList.add(hyAptSK);
                                }
                                i2++;
                                it6 = it5;
                            }
                            it4 = it6;
                            if (arrayList != null) {
                                if (linkedHashMapGNJJJSAf == null) {
                                    linkedHashMapGNJJJSAf = GNJJJSAf(map, key2);
                                }
                                linkedHashMapGNJJJSAf.put(key2, arrayList);
                            } else if (linkedHashMapGNJJJSAf != null) {
                                linkedHashMapGNJJJSAf.put(key2, value2);
                            }
                        }
                        it6 = it4;
                        arrayList = null;
                    }
                    if (hashSet4 == null || hashSet4.isEmpty() || map3 == null || map3.isEmpty()) {
                        linkedHashMap = linkedHashMapGNJJJSAf;
                        linkedHashMap2 = null;
                    } else {
                        Iterator it7 = map3.entrySet().iterator();
                        LinkedHashMap linkedHashMapGNJJJSAf2 = null;
                        while (it7.hasNext()) {
                            Map.Entry entry3 = (Map.Entry) it7.next();
                            Object key3 = entry3.getKey();
                            Object value3 = entry3.getValue();
                            Map map5 = value3 instanceof Map ? (Map) value3 : null;
                            if (map5 == null) {
                                if (linkedHashMapGNJJJSAf2 != null) {
                                    linkedHashMapGNJJJSAf2.put(key3, value3);
                                }
                                it = it7;
                                hashSet = hashSet4;
                                linkedHashMap3 = linkedHashMapGNJJJSAf;
                            } else {
                                Iterator it8 = map5.entrySet().iterator();
                                LinkedHashMap linkedHashMapGNJJJSAf3 = null;
                                while (it8.hasNext()) {
                                    Map.Entry entry4 = (Map.Entry) it8.next();
                                    Object key4 = entry4.getKey();
                                    Object value4 = entry4.getValue();
                                    if (CGCJaHsiIM(key4, hashSet4) == null || !(value4 instanceof List)) {
                                        it2 = it7;
                                        hashSet2 = hashSet4;
                                        it3 = it8;
                                        linkedHashMap4 = linkedHashMapGNJJJSAf;
                                    } else {
                                        ArrayList arrayList2 = new ArrayList(((List) value4).size());
                                        boolean z2 = false;
                                        for (Object obj8 : (List) value4) {
                                            it7 = it7;
                                            hashSet4 = hashSet4;
                                            if (obj8 instanceof SupportF6rokew_8c6358) {
                                                arrayList2.add(new SupportF6rokew_8c6358(((SupportF6rokew_8c6358) obj8).ADIKda, ((SupportF6rokew_8c6358) obj8).AAWjF6fH, VjuiSz15(((SupportF6rokew_8c6358) obj8).QVd7WzeM), ((SupportF6rokew_8c6358) obj8).ETXmI, ((SupportF6rokew_8c6358) obj8).yzolvGg, ((SupportF6rokew_8c6358) obj8).LyrUgTu, ((SupportF6rokew_8c6358) obj8).wZgCypW, ((SupportF6rokew_8c6358) obj8).K9OlLG, ((SupportF6rokew_8c6358) obj8).VqSO4Lt, ((SupportF6rokew_8c6358) obj8).qLct9R1Ik, ((SupportF6rokew_8c6358) obj8).rj2oTU));
                                                linkedHashMapGNJJJSAf = linkedHashMapGNJJJSAf;
                                                it8 = it8;
                                                z2 = true;
                                            } else {
                                                arrayList2.add(obj8);
                                                linkedHashMapGNJJJSAf = linkedHashMapGNJJJSAf;
                                                it8 = it8;
                                            }
                                        }
                                        it2 = it7;
                                        hashSet2 = hashSet4;
                                        it3 = it8;
                                        linkedHashMap4 = linkedHashMapGNJJJSAf;
                                        if (z2) {
                                            if (linkedHashMapGNJJJSAf3 == null) {
                                                linkedHashMapGNJJJSAf3 = GNJJJSAf(map5, key4);
                                            }
                                            linkedHashMapGNJJJSAf3.put(key4, arrayList2);
                                        }
                                        it7 = it2;
                                        hashSet4 = hashSet2;
                                        linkedHashMapGNJJJSAf = linkedHashMap4;
                                        it8 = it3;
                                    }
                                    if (linkedHashMapGNJJJSAf3 != null) {
                                        linkedHashMapGNJJJSAf3.put(key4, value4);
                                    }
                                    it7 = it2;
                                    hashSet4 = hashSet2;
                                    linkedHashMapGNJJJSAf = linkedHashMap4;
                                    it8 = it3;
                                }
                                it = it7;
                                hashSet = hashSet4;
                                linkedHashMap3 = linkedHashMapGNJJJSAf;
                                if (linkedHashMapGNJJJSAf3 != null) {
                                    if (linkedHashMapGNJJJSAf2 == null) {
                                        linkedHashMapGNJJJSAf2 = GNJJJSAf(map3, key3);
                                    }
                                    linkedHashMapGNJJJSAf2.put(key3, linkedHashMapGNJJJSAf3);
                                } else if (linkedHashMapGNJJJSAf2 != null) {
                                    linkedHashMapGNJJJSAf2.put(key3, value3);
                                }
                            }
                            it7 = it;
                            hashSet4 = hashSet;
                            linkedHashMapGNJJJSAf = linkedHashMap3;
                        }
                        linkedHashMap = linkedHashMapGNJJJSAf;
                        linkedHashMap2 = linkedHashMapGNJJJSAf2;
                    }
                    if (linkedHashMap != null || linkedHashMap2 != null) {
                        LinkedHashMap linkedHashMap6 = linkedHashMap2;
                        return new SupportF6rokew_45c9ae(cIEeezFy.f6rOkeW, cIEeezFy.whjgU, cIEeezFy.ezDzCv6, cIEeezFy.ul9uLJUM, cIEeezFy.l844Z, cIEeezFy.UgSSdblux, cIEeezFy.HFMOOd6dn, cIEeezFy.pCMOplmOO, cIEeezFy.ADIKda, cIEeezFy.AAWjF6fH, cIEeezFy.QVd7WzeM, cIEeezFy.ETXmI, cIEeezFy.yzolvGg, cIEeezFy.LyrUgTu, cIEeezFy.wZgCypW, cIEeezFy.K9OlLG, cIEeezFy.VqSO4Lt, cIEeezFy.qLct9R1Ik, cIEeezFy.rj2oTU, cIEeezFy.rGxYDgGQl, cIEeezFy.O6GpiiET, cIEeezFy.v1apS, cIEeezFy.LjzdkTaiR, cIEeezFy.kYyJL6z, linkedHashMap6 != null ? linkedHashMap6 : cIEeezFy.u7AVZt5, cIEeezFy.nccOKIk2y, linkedHashMap != null ? linkedHashMap : cIEeezFy.efpUr, cIEeezFy.wG8XtF);
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return cIEeezFy;
    }
}
