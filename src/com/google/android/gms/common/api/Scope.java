package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import p000.C0362di;
import p000.Nah0nt;
import support.SupportAawjf6fh_8b5e3d;
import p000.vxl0oNhg;

/* JADX INFO: loaded from: classes.dex */
public final class Scope extends vxl0oNhg implements ReflectedParcelable {
    public static final Parcelable.Creator<Scope> CREATOR = new C0362di(12);
    public final String AAWjF6fH;
    public final int ADIKda;

    public Scope(int i, String str) {
        Nah0nt.VqSO4Lt(str, "scopeUri must not be null or empty");
        this.ADIKda = i;
        this.AAWjF6fH = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Scope)) {
            return false;
        }
        return this.AAWjF6fH.equals(((Scope) obj).AAWjF6fH);
    }

    public final int hashCode() {
        return this.AAWjF6fH.hashCode();
    }

    public final String toString() {
        return this.AAWjF6fH;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iRDKpR1 = SupportAawjf6fh_8b5e3d.rDKpR1(parcel, 20293);
        SupportAawjf6fh_8b5e3d.wDcZsq(parcel, 1, 4);
        parcel.writeInt(this.ADIKda);
        SupportAawjf6fh_8b5e3d.O6GpiiET(parcel, 2, this.AAWjF6fH);
        SupportAawjf6fh_8b5e3d.Nz1TwXGk(parcel, iRDKpR1);
    }
}
