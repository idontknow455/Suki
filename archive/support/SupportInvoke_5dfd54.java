package support;

/* JADX INFO: loaded from: classes3.dex */
public final class SupportInvoke_5dfd54 implements Support_340a26 {
    @Override // support.Support_340a26
    public final Object invoke(Object obj, Object obj2) {
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        return Integer.valueOf((num != null ? num.intValue() : 0) / 2);
    }
}
