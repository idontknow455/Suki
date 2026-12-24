package support;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class SupportUycxz1sk_ed61d9 extends SupportCgcjahsiim_c76828 {
    public static List UycxZ1sk(int[] iArr) {
        int length = iArr.length;
        if (length == 0) {
            return SupportAddall_1be32d.VjuiSz15;
        }
        if (length == 1) {
            return SupportCgcjahsiim_c76828.be1UVu8(Integer.valueOf(iArr[0]));
        }
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i : iArr) {
            arrayList.add(Integer.valueOf(i));
        }
        return arrayList;
    }
}
