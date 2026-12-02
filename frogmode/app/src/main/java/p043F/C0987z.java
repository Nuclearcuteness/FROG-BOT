package p043F;

import p017C.C0413m;
import p017C.C0414n;
import p035E.AbstractC0653J;
import p035E.C0698o0;
import p035E.InterfaceC0658O;
import p188W.C5154p0;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p261e0.AbstractC6929b;

/* renamed from: F.z */
/* loaded from: classes.dex */
public final class C0987z implements InterfaceC0658O {

    /* renamed from: a */
    public final C0966e f3596a;

    /* renamed from: b */
    public final C0986y f3597b;

    /* renamed from: c */
    public final C0698o0 f3598c;

    public C0987z(C0966e c0966e, C0986y c0986y, C0698o0 c0698o0) {
        this.f3596a = c0966e;
        this.f3597b = c0986y;
        this.f3598c = c0698o0;
    }

    @Override // p035E.InterfaceC0658O
    /* renamed from: a */
    public final int mo990a() {
        return this.f3597b.mo989m().f2457n;
    }

    @Override // p035E.InterfaceC0658O
    /* renamed from: b */
    public final int mo991b(Object obj) {
        return this.f3598c.mo1532b(obj);
    }

    @Override // p035E.InterfaceC0658O
    /* renamed from: c */
    public final Object mo992c(int i8) {
        Object m1562f = this.f3598c.m1562f(i8);
        return m1562f == null ? this.f3597b.m1528n(i8) : m1562f;
    }

    @Override // p035E.InterfaceC0658O
    /* renamed from: d */
    public final /* synthetic */ Object mo993d(int i8) {
        return null;
    }

    @Override // p035E.InterfaceC0658O
    /* renamed from: e */
    public final void mo994e(int i8, Object obj, C5155q c5155q, int i9) {
        c5155q.m8509a0(-1201380429);
        int i10 = (c5155q.m8516e(i8) ? 4 : 2) | i9 | (c5155q.m8524i(obj) ? 32 : 16) | (c5155q.m8520g(this) ? 256 : 128);
        if ((i10 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            AbstractC0653J.m1518e(obj, i8, this.f3596a.f3435A, AbstractC6929b.m12224b(1142237095, new C0413m(this, i8, 1), c5155q), c5155q, ((i10 >> 3) & 14) | 3072 | ((i10 << 3) & 112));
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C0414n(this, i8, obj, i9, 2);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0987z)) {
            return false;
        }
        return AbstractC5444k.m9023c(this.f3597b, ((C0987z) obj).f3597b);
    }

    public final int hashCode() {
        return this.f3597b.hashCode();
    }
}
