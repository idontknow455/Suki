package com.tsuki.mai.playback;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import support.SupportF6rokew_fff4ac;
import support.SupportAddall_1be32d;
import support.ViewImpl_80df23;
import support.SupportWhjgu_4e0584;
import support.Support_2bf7b6;

/* JADX INFO: loaded from: classes3.dex */
public final class PreviewSyncController {
    public static final boolean VjuiSz15() {
        try {
            return SupportF6rokew_fff4ac.f6rOkeW != null;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static final List filterSelectedNullLayers(List list, Set set) {
        SupportAddall_1be32d ezv7is3tl = SupportAddall_1be32d.VjuiSz15;
        if (list != null && !list.isEmpty() && set != null && !set.isEmpty()) {
            int size = list.size();
            ArrayList arrayList = null;
            for (int i = 0; i < size; i++) {
                Object obj = list.get(i);
                SupportWhjgu_4e0584 wrzndvw = obj instanceof SupportWhjgu_4e0584 ? (SupportWhjgu_4e0584) obj : null;
                if (wrzndvw != null) {
                    String str = wrzndvw.f6rOkeW;
                    if ((wrzndvw.ul9uLJUM instanceof Support_2bf7b6) && set.contains(str)) {
                        if (arrayList == null) {
                            arrayList = new ArrayList(2);
                        }
                        arrayList.add(wrzndvw);
                    }
                }
            }
            if (arrayList != null) {
                return arrayList;
            }
        }
        return ezv7is3tl;
    }

    public static final void releaseRendererIfCurrent(ViewImpl_80df23 qcmlacwn) {
        if (qcmlacwn != null) {
            try {
                if (SupportF6rokew_fff4ac.f6rOkeW != qcmlacwn) {
                    return;
                }
            } catch (Throwable unused) {
                return;
            }
        }
        SupportF6rokew_fff4ac.f6rOkeW(null);
    }
}
