package p399u;

import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5136g0;
import p244c1.C6457l;
import p295i0.C7730i;
import p384s.AbstractC10815F;
import p384s.C10846z;
import p407v.C11400u0;
import p407v.InterfaceC11390p0;

/* renamed from: u.n */
/* loaded from: classes.dex */
public final class C11191n implements InterfaceC11390p0 {

    /* renamed from: a */
    public final C11400u0 f47587a;

    /* renamed from: b */
    public C7730i f47588b;

    /* renamed from: c */
    public final C5136g0 f47589c = AbstractC5157r.m8564S(new C6457l(0), C5112U.f20651r);

    /* renamed from: d */
    public final C10846z f47590d;

    public C11191n(C11400u0 c11400u0, C7730i c7730i) {
        this.f47587a = c11400u0;
        this.f47588b = c7730i;
        long[] jArr = AbstractC10815F.f46021a;
        this.f47590d = new C10846z();
    }

    @Override // p407v.InterfaceC11390p0
    /* renamed from: a */
    public final Object mo18412a() {
        return this.f47587a.m18630f().mo18412a();
    }

    @Override // p407v.InterfaceC11390p0
    /* renamed from: b */
    public final boolean mo18413b(Object obj, Object obj2) {
        return obj.equals(mo18412a()) && obj2.equals(mo18414c());
    }

    @Override // p407v.InterfaceC11390p0
    /* renamed from: c */
    public final Object mo18414c() {
        return this.f47587a.m18630f().mo18414c();
    }
}
