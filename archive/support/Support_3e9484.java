package support;

import org.mozilla.javascript.Token;

/* JADX INFO: loaded from: classes.dex */
public abstract class Support_3e9484 {
    public static final Support_26b5b3 f6rOkeW = new Support_26b5b3(NetworkCallback_011370.f6rOkeW, Support_dab2b6.rGxYDgGQl);

    public static final Support_26b5b3 f6rOkeW(pTHZBN5D pthzbn5d, Rn7KVJ rn7KVJ, Support_117c78 a9wpCYS, int i) {
        if (pthzbn5d.equals(NetworkCallback_011370.f6rOkeW) && NetworkCallback_011370.efpUr(rn7KVJ, Support_dab2b6.rGxYDgGQl)) {
            a9wpCYS.rinpGNjq6(-1073795767);
            a9wpCYS.VqSO4Lt(false);
            return f6rOkeW;
        }
        a9wpCYS.rinpGNjq6(-1073744896);
        boolean z = true;
        boolean z2 = (((i & 14) ^ 6) > 4 && a9wpCYS.HFMOOd6dn(pthzbn5d)) || (i & 6) == 4;
        if ((((i & Token.DOT) ^ 48) <= 32 || !a9wpCYS.HFMOOd6dn(rn7KVJ)) && (i & 48) != 32) {
            z = false;
        }
        boolean z3 = z2 | z;
        Object objNypfFTf = a9wpCYS.NypfFTf();
        if (z3 || objNypfFTf == Support_67dc41.f6rOkeW) {
            objNypfFTf = new Support_26b5b3(pthzbn5d, rn7KVJ);
            a9wpCYS.IlzY9q(objNypfFTf);
        }
        Support_26b5b3 wf0ukyy = (Support_26b5b3) objNypfFTf;
        a9wpCYS.VqSO4Lt(false);
        return wf0ukyy;
    }
}
