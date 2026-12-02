package p415w;

import p000A.C0013n;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5083F;
import p188W.C5130d0;
import p247c4.C6505n;
import p268f0.AbstractC7073o;
import p408v0.C11424c;
import p432y.C12034q;
import p432y.InterfaceC11945D0;

/* renamed from: w.D0 */
/* loaded from: classes.dex */
public final class C11633D0 implements InterfaceC11945D0 {

    /* renamed from: i */
    public static final C6505n f49300i;

    /* renamed from: a */
    public final C5130d0 f49301a;

    /* renamed from: e */
    public float f49305e;

    /* renamed from: b */
    public final C5130d0 f49302b = AbstractC5157r.m8562Q(0);

    /* renamed from: c */
    public final C0013n f49303c = new C0013n();

    /* renamed from: d */
    public final C5130d0 f49304d = AbstractC5157r.m8562Q(Integer.MAX_VALUE);

    /* renamed from: f */
    public final C12034q f49306f = new C12034q(new C11424c(2, this));

    /* renamed from: g */
    public final C5083F f49307g = AbstractC5157r.m8552G(new C11631C0(this, 1));

    /* renamed from: h */
    public final C5083F f49308h = AbstractC5157r.m8552G(new C11631C0(this, 0));

    static {
        C11629B0 c11629b0 = C11629B0.f49293n;
        C11643M c11643m = C11643M.f49341q;
        C6505n c6505n = AbstractC7073o.f28434a;
        f49300i = new C6505n(c11629b0, c11643m);
    }

    public C11633D0(int i8) {
        this.f49301a = AbstractC5157r.m8562Q(i8);
    }

    @Override // p432y.InterfaceC11945D0
    /* renamed from: a */
    public final boolean mo959a() {
        return ((Boolean) this.f49308h.getValue()).booleanValue();
    }

    @Override // p432y.InterfaceC11945D0
    /* renamed from: b */
    public final boolean mo960b() {
        return this.f49306f.mo960b();
    }

    @Override // p432y.InterfaceC11945D0
    /* renamed from: c */
    public final Object mo961c(EnumC11677k0 enumC11677k0, InterfaceC5044e interfaceC5044e, InterfaceC2717d interfaceC2717d) {
        Object mo961c = this.f49306f.mo961c(enumC11677k0, interfaceC5044e, interfaceC2717d);
        return mo961c == EnumC2975a.f10724m ? mo961c : C0900B.f3255a;
    }

    @Override // p432y.InterfaceC11945D0
    /* renamed from: d */
    public final boolean mo962d() {
        return ((Boolean) this.f49307g.getValue()).booleanValue();
    }

    @Override // p432y.InterfaceC11945D0
    /* renamed from: e */
    public final float mo963e(float f8) {
        return this.f49306f.mo963e(f8);
    }
}
