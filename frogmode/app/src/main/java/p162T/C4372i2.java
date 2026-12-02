package p162T;

import p000A.InterfaceC0012m;
import p062H0.InterfaceC1396n;
import p188W.C5155q;
import p244c1.C6450e;
import p271f3.AbstractC7166j;
import p359p0.C10548x;
import p395t2.AbstractC10980c;
import p415w.C11687p0;
import p415w.InterfaceC11659b0;
import p415w.InterfaceC11667f0;

/* renamed from: T.i2 */
/* loaded from: classes.dex */
public final class C4372i2 implements InterfaceC11667f0 {

    /* renamed from: a */
    public final boolean f16797a;

    /* renamed from: b */
    public final float f16798b;

    /* renamed from: c */
    public final long f16799c;

    public C4372i2(boolean z8, float f8, long j8) {
        this.f16797a = z8;
        this.f16798b = f8;
        this.f16799c = j8;
    }

    @Override // p415w.InterfaceC11657a0
    /* renamed from: a */
    public final /* synthetic */ InterfaceC11659b0 mo7196a(InterfaceC0012m interfaceC0012m, C5155q c5155q) {
        AbstractC10980c.m17923d(c5155q);
        return C11687p0.f49489m;
    }

    @Override // p415w.InterfaceC11667f0
    /* renamed from: b */
    public final InterfaceC1396n mo7489b(InterfaceC0012m interfaceC0012m) {
        C4430u0 c4430u0 = new C4430u0(this);
        return new C4440w0(interfaceC0012m, this.f16797a, this.f16798b, c4430u0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4372i2)) {
            return false;
        }
        C4372i2 c4372i2 = (C4372i2) obj;
        if (this.f16797a == c4372i2.f16797a && C6450e.m11067b(this.f16798b, c4372i2.f16798b)) {
            return C10548x.m17062d(this.f16799c, c4372i2.f16799c);
        }
        return false;
    }

    public final int hashCode() {
        int m17928j = AbstractC10980c.m17928j(this.f16798b, AbstractC10980c.m17930l(this.f16797a) * 31, 961);
        int i8 = C10548x.f44722j;
        return AbstractC7166j.m12518l(this.f16799c) + m17928j;
    }
}
