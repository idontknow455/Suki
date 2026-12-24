package support;

import java.io.File;
import java.util.Comparator;

/* JADX INFO: loaded from: classes3.dex */
public final class SupportCompare_adbac4 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Long lValueOf = Long.valueOf(((File) obj).lastModified());
        Long lValueOf2 = Long.valueOf(((File) obj2).lastModified());
        if (lValueOf == lValueOf2) {
            return 0;
        }
        return lValueOf.compareTo(lValueOf2);
    }
}
