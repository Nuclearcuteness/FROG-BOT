package p441z;

import p043F.C0947C;
import p043F.C0949E;
import p043F.C0966e;
import p043F.C0973l;
import p043F.C0977p;
import p058G5.AbstractC1302e;
import p129P.AbstractC3487a;
import p333m0.AbstractC10102f;

/* renamed from: z.c */
/* loaded from: classes.dex */
public final class C12280c implements InterfaceC12291n {

    /* renamed from: a */
    public final /* synthetic */ C0966e f51876a;

    /* renamed from: b */
    public final /* synthetic */ C0977p f51877b;

    public C12280c(C0966e c0966e, C0977p c0977p, C0949E c0949e) {
        this.f51876a = c0966e;
        this.f51877b = c0977p;
    }

    @Override // p441z.InterfaceC12291n
    /* renamed from: a */
    public final float mo19496a(float f8, float f9) {
        C0966e c0966e = this.f51876a;
        int m2053m = ((C0947C) c0966e.f3456o.getValue()).f3400c + c0966e.m2053m();
        if (m2053m == 0) {
            return 0.0f;
        }
        int i8 = f8 < 0.0f ? c0966e.f3445d + 1 : c0966e.f3445d;
        int m6301E = AbstractC3487a.m6301E(((int) (f9 / m2053m)) + i8, 0, c0966e.mo2052l());
        c0966e.m2053m();
        int i9 = ((C0947C) c0966e.f3456o.getValue()).f3400c;
        long j8 = i8;
        long j9 = 1;
        long j10 = j8 - j9;
        if (j10 < 0) {
            j10 = 0;
        }
        int i10 = (int) j10;
        long j11 = j8 + j9;
        if (j11 > 2147483647L) {
            j11 = 2147483647L;
        }
        int abs = Math.abs((AbstractC3487a.m6301E(AbstractC3487a.m6301E(m6301E, i10, (int) j11), 0, c0966e.mo2052l()) - i8) * m2053m) - m2053m;
        int i11 = abs >= 0 ? abs : 0;
        if (i11 == 0) {
            return i11;
        }
        return Math.signum(f8) * i11;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.List] */
    @Override // p441z.InterfaceC12291n
    /* renamed from: b */
    public final float mo19497b(float f8) {
        C0966e c0966e = this.f51876a;
        C12292o c12292o = c0966e.m2051k().f3412o;
        ?? r22 = c0966e.m2051k().f3398a;
        int size = r22.size();
        float f9 = Float.NEGATIVE_INFINITY;
        float f10 = Float.POSITIVE_INFINITY;
        for (int i8 = 0; i8 < size; i8++) {
            C0973l c0973l = (C0973l) r22.get(i8);
            AbstractC1302e.m2695C(c0966e.m2051k());
            int i9 = c0966e.m2051k().f3403f;
            int i10 = c0966e.m2051k().f3401d;
            int i11 = c0966e.m2051k().f3399b;
            int i12 = c0973l.f3539m;
            c0966e.mo2052l();
            c12292o.getClass();
            float f11 = i12 - 0;
            if (f11 <= 0.0f && f11 > f9) {
                f9 = f11;
            }
            if (f11 >= 0.0f && f11 < f10) {
                f10 = f11;
            }
        }
        if (f9 == Float.NEGATIVE_INFINITY) {
            f9 = f10;
        }
        if (f10 == Float.POSITIVE_INFINITY) {
            f10 = f9;
        }
        boolean z8 = AbstractC10102f.m16050W(c0966e) == 0.0f;
        if (!c0966e.mo962d()) {
            if (!z8 && AbstractC10102f.m16063k0(c0966e)) {
                f9 = 0.0f;
            }
            f10 = 0.0f;
        }
        if (!c0966e.mo959a()) {
            if (z8 || AbstractC10102f.m16063k0(c0966e)) {
                f9 = 0.0f;
            } else {
                f9 = 0.0f;
                f10 = 0.0f;
            }
        }
        Float valueOf = Float.valueOf(f9);
        Float valueOf2 = Float.valueOf(f10);
        float floatValue = valueOf.floatValue();
        float floatValue2 = valueOf2.floatValue();
        float floatValue3 = ((Number) this.f51877b.mo360e(Float.valueOf(f8), Float.valueOf(floatValue), Float.valueOf(floatValue2))).floatValue();
        if (floatValue3 == floatValue || floatValue3 == floatValue2 || floatValue3 == 0.0f) {
            if (floatValue3 == Float.POSITIVE_INFINITY || floatValue3 == Float.NEGATIVE_INFINITY) {
                return 0.0f;
            }
            return floatValue3;
        }
        throw new IllegalStateException(("Final Snapping Offset Should Be one of " + floatValue + ", " + floatValue2 + " or 0.0").toString());
    }
}
