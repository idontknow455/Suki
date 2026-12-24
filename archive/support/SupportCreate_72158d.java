package support;

/* JADX INFO: loaded from: classes.dex */
public final class SupportCreate_72158d extends ml5g8EE implements Support_340a26 {
    public int AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SupportCreate_72158d(int i, Support_205ba0 skjdi, int i2) {
        super(i, skjdi);
        this.ADIKda = i2;
    }

    @Override // p000.NiMjmtpSR
    public final Support_205ba0 create(Object obj, Support_205ba0 skjdi) {
        switch (this.ADIKda) {
            case 0:
                return new SupportCreate_72158d(2, skjdi, 0);
            case 1:
                return new SupportCreate_72158d(2, skjdi, 1);
            case 2:
                return new SupportCreate_72158d(2, skjdi, 2);
            case 3:
                return new SupportCreate_72158d(2, skjdi, 3);
            case 4:
                SupportCreate_72158d dswbgle = new SupportCreate_72158d(2, skjdi, 4);
                dswbgle.AAWjF6fH = ((Number) obj).intValue();
                return dswbgle;
            case 5:
                SupportCreate_72158d dswbgle2 = new SupportCreate_72158d(2, skjdi, 5);
                dswbgle2.AAWjF6fH = ((Number) obj).intValue();
                return dswbgle2;
            default:
                return new SupportCreate_72158d(2, skjdi, 6);
        }
    }

    @Override // support.Support_340a26
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        SupportTostring_a86e5b rHta768t = SupportTostring_a86e5b.f6rOkeW;
        switch (i) {
            case 0:
                return ((SupportCreate_72158d) create((umLoksz) obj, (Support_205ba0) obj2)).invokeSuspend(rHta768t);
            case 1:
                return ((SupportCreate_72158d) create((umLoksz) obj, (Support_205ba0) obj2)).invokeSuspend(rHta768t);
            case 2:
                return ((SupportCreate_72158d) create((umLoksz) obj, (Support_205ba0) obj2)).invokeSuspend(rHta768t);
            case 3:
                return ((SupportCreate_72158d) create((umLoksz) obj, (Support_205ba0) obj2)).invokeSuspend(rHta768t);
            case 4:
                return ((SupportCreate_72158d) create(Integer.valueOf(((Number) obj).intValue()), (Support_205ba0) obj2)).invokeSuspend(rHta768t);
            case 5:
                return ((SupportCreate_72158d) create(Integer.valueOf(((Number) obj).intValue()), (Support_205ba0) obj2)).invokeSuspend(rHta768t);
            default:
                return ((SupportCreate_72158d) create((umLoksz) obj, (Support_205ba0) obj2)).invokeSuspend(rHta768t);
        }
    }

    @Override // p000.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        int i = this.ADIKda;
        SupportTostring_a86e5b rHta768t = SupportTostring_a86e5b.f6rOkeW;
        cHVQD chvqd = cHVQD.ADIKda;
        switch (i) {
            case 0:
                int i2 = this.AAWjF6fH;
                if (i2 == 0) {
                    SupportAawjf6fh_730b25.rGxYDgGQl(obj);
                    SupportUgssdblux_0a7f2d zrEd35 = SupportUgssdblux_0a7f2d.f6rOkeW;
                    this.AAWjF6fH = 1;
                    if (zrEd35.l844Z(this) != chvqd) {
                    }
                    return chvqd;
                }
                if (i2 != 1) {
                    if (i2 == 2) {
                        SupportAawjf6fh_730b25.rGxYDgGQl(obj);
                        return rHta768t;
                    }
                    xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                SupportAawjf6fh_730b25.rGxYDgGQl(obj);
                SupportUgssdblux_0a7f2d zrEd36 = SupportUgssdblux_0a7f2d.f6rOkeW;
                this.AAWjF6fH = 2;
                if (SupportUgssdblux_0a7f2d.f6rOkeW(this) != chvqd) {
                    return rHta768t;
                }
                return chvqd;
            case 1:
                int i3 = this.AAWjF6fH;
                if (i3 == 0) {
                    SupportAawjf6fh_730b25.rGxYDgGQl(obj);
                    SupportUgssdblux_0a7f2d zrEd37 = SupportUgssdblux_0a7f2d.f6rOkeW;
                    this.AAWjF6fH = 1;
                    obj = zrEd37.l844Z(this);
                    if (obj == chvqd) {
                        return chvqd;
                    }
                } else {
                    if (i3 != 1) {
                        xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    SupportAawjf6fh_730b25.rGxYDgGQl(obj);
                }
                if (!NetworkCallback_011370.efpUr(obj, Boolean.TRUE)) {
                    return rHta768t;
                }
                SupportUgssdblux_0a7f2d.yzolvGg.VqSO4Lt(NwOykyBI.f6rOkeW);
                return rHta768t;
            case 2:
                int i4 = this.AAWjF6fH;
                if (i4 == 0) {
                    SupportAawjf6fh_730b25.rGxYDgGQl(obj);
                    SupportUgssdblux_0a7f2d zrEd38 = SupportUgssdblux_0a7f2d.f6rOkeW;
                    this.AAWjF6fH = 1;
                    return zrEd38.l844Z(this) == chvqd ? chvqd : rHta768t;
                }
                if (i4 == 1) {
                    SupportAawjf6fh_730b25.rGxYDgGQl(obj);
                    return rHta768t;
                }
                xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
                int i5 = this.AAWjF6fH;
                if (i5 == 0) {
                    SupportAawjf6fh_730b25.rGxYDgGQl(obj);
                    SupportUgssdblux_0a7f2d zrEd39 = SupportUgssdblux_0a7f2d.f6rOkeW;
                    this.AAWjF6fH = 1;
                    return SupportUgssdblux_0a7f2d.f6rOkeW(this) == chvqd ? chvqd : rHta768t;
                }
                if (i5 == 1) {
                    SupportAawjf6fh_730b25.rGxYDgGQl(obj);
                    return rHta768t;
                }
                xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                SupportAawjf6fh_730b25.rGxYDgGQl(obj);
                return Boolean.valueOf(this.AAWjF6fH > 0);
            case 5:
                int i6 = this.AAWjF6fH;
                SupportAawjf6fh_730b25.rGxYDgGQl(obj);
                return Boolean.valueOf(i6 > 0);
            default:
                int i7 = this.AAWjF6fH;
                if (i7 != 0) {
                    if (i7 == 1) {
                        SupportAawjf6fh_730b25.rGxYDgGQl(obj);
                        return obj;
                    }
                    xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                SupportAawjf6fh_730b25.rGxYDgGQl(obj);
                SupportUgssdblux_0a7f2d zrEd310 = SupportUgssdblux_0a7f2d.f6rOkeW;
                this.AAWjF6fH = 1;
                Object objL844Z = zrEd310.l844Z(this);
                return objL844Z == chvqd ? chvqd : objL844Z;
        }
    }
}
