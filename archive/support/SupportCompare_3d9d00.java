package support;

import com.tsuki.mai.style.LayerStyleManager;
import java.util.Comparator;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class SupportCompare_3d9d00 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        ConcurrentHashMap concurrentHashMap = LayerStyleManager.VjuiSz15;
        long j = ((Support_e0b7b9) obj).VjuiSz15;
        long j2 = ((Support_e0b7b9) obj2).VjuiSz15;
        if (j < j2) {
            return -1;
        }
        return j == j2 ? 0 : 1;
    }
}
