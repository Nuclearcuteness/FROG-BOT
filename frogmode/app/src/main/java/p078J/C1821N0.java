package p078J;

import p129P.AbstractC3487a;
import p129P.AbstractC3488b;
import p137Q0.C3616L;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5128c0;
import p188W.C5136g0;
import p247c4.C6505n;
import p350o0.C10334d;
import p432y.EnumC11999d0;

/* renamed from: J.N0 */
/* loaded from: classes3.dex */
public final class C1821N0 {

    /* renamed from: f */
    public static final C6505n f6523f = AbstractC3488b.m6377R(C1819M0.f6519n, C1859h.f6639x);

    /* renamed from: a */
    public final C5128c0 f6524a;

    /* renamed from: b */
    public final C5128c0 f6525b = AbstractC5157r.m8561P(0.0f);

    /* renamed from: c */
    public C10334d f6526c = C10334d.f44134e;

    /* renamed from: d */
    public long f6527d = C3616L.f13119b;

    /* renamed from: e */
    public final C5136g0 f6528e;

    public C1821N0(EnumC11999d0 enumC11999d0, float f8) {
        this.f6524a = AbstractC5157r.m8561P(f8);
        this.f6528e = AbstractC5157r.m8564S(enumC11999d0, C5112U.f20651r);
    }

    /* renamed from: a */
    public final void m3872a(EnumC11999d0 enumC11999d0, C10334d c10334d, int i8, int i9) {
        float f8 = i9 - i8;
        this.f6525b.m8387g(f8);
        C10334d c10334d2 = this.f6526c;
        float f9 = c10334d2.f44135a;
        C5128c0 c5128c0 = this.f6524a;
        float f10 = c10334d.f44135a;
        float f11 = c10334d.f44136b;
        if (f10 != f9 || f11 != c10334d2.f44136b) {
            boolean z8 = enumC11999d0 == EnumC11999d0.f50656m;
            if (z8) {
                f10 = f11;
            }
            float f12 = z8 ? c10334d.f44138d : c10334d.f44137c;
            float m8386f = c5128c0.m8386f();
            float f13 = i8;
            float f14 = m8386f + f13;
            c5128c0.m8387g(c5128c0.m8386f() + ((f12 <= f14 && (f10 >= m8386f || f12 - f10 <= f13)) ? (f10 >= m8386f || f12 - f10 > f13) ? 0.0f : f10 - m8386f : f12 - f14));
            this.f6526c = c10334d;
        }
        c5128c0.m8387g(AbstractC3487a.m6300D(c5128c0.m8386f(), 0.0f, f8));
    }
}
