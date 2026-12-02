package p145R;

import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p188W.C5128c0;
import p195W6.AbstractC5445l;
import p195W6.C5454u;
import p293h7.AbstractC7635F;
import p340m7.C10207e;

/* renamed from: R.h */
/* loaded from: classes.dex */
public final class C3720h extends AbstractC5445l implements InterfaceC5040a {

    /* renamed from: n */
    public final /* synthetic */ C3719g f13498n;

    /* renamed from: o */
    public final /* synthetic */ boolean f13499o;

    /* renamed from: p */
    public final /* synthetic */ C5454u f13500p;

    /* renamed from: q */
    public final /* synthetic */ C5454u f13501q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3720h(C3719g c3719g, boolean z8, C5454u c5454u, C5454u c5454u2) {
        super(0);
        this.f13498n = c3719g;
        this.f13499o = z8;
        this.f13500p = c5454u;
        this.f13501q = c5454u2;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        C3719g c3719g = this.f13498n;
        boolean m6880b = c3719g.m6880b();
        C10207e c10207e = c3719g.f13489a;
        C5128c0 c5128c0 = c3719g.f13496h;
        boolean z8 = this.f13499o;
        if (m6880b != z8) {
            c3719g.f13492d.setValue(Boolean.valueOf(z8));
            c3719g.f13494f.m8387g(0.0f);
            AbstractC7635F.m13243x(c10207e, null, null, new C3718f(c3719g, z8 ? c5128c0.m8386f() : 0.0f, null), 3);
        }
        c3719g.f13495g.m8387g(this.f13500p.f22110m);
        float f8 = this.f13501q.f22110m;
        if (c5128c0.m8386f() != f8) {
            c5128c0.m8387g(f8);
            if (c3719g.m6880b()) {
                AbstractC7635F.m13243x(c10207e, null, null, new C3718f(c3719g, f8, null), 3);
            }
        }
        return C0900B.f3255a;
    }
}
