package p037E2;

import p072I2.C1740l;
import p129P.AbstractC3489c;
import p199X1.C5642y;

/* renamed from: E2.i */
/* loaded from: classes3.dex */
public final class C0727i {

    /* renamed from: a */
    public final int f2552a;

    /* renamed from: b */
    public final long f2553b;

    public /* synthetic */ C0727i(int i8, long j8, boolean z8) {
        this.f2552a = i8;
        this.f2553b = j8;
    }

    /* renamed from: b */
    public static C0727i m1590b(C1740l c1740l, C5642y c5642y) {
        c1740l.mo1735F(c5642y.f22535a, 0, 8, false);
        c5642y.m9408N(0);
        return new C0727i(c5642y.m9420n(), c5642y.m9425s(), false);
    }

    /* renamed from: a */
    public boolean m1591a() {
        int i8 = this.f2552a;
        return i8 == 0 || i8 == 1;
    }

    public C0727i(int i8, long j8) {
        AbstractC3489c.m6489z(j8 >= 0);
        this.f2552a = i8;
        this.f2553b = j8;
    }
}
