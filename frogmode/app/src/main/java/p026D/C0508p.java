package p026D;

import p008B.C0248p;
import p017C.C0414n;
import p035E.AbstractC0653J;
import p035E.C0698o0;
import p035E.InterfaceC0658O;
import p188W.C5154p0;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p261e0.AbstractC6929b;

/* renamed from: D.p */
/* loaded from: classes3.dex */
public final class C0508p implements InterfaceC0658O {

    /* renamed from: a */
    public final C0488K f1795a;

    /* renamed from: b */
    public final C0507o f1796b;

    /* renamed from: c */
    public final C0698o0 f1797c;

    public C0508p(C0488K c0488k, C0507o c0507o, C0698o0 c0698o0) {
        this.f1795a = c0488k;
        this.f1796b = c0507o;
        this.f1797c = c0698o0;
    }

    @Override // p035E.InterfaceC0658O
    /* renamed from: a */
    public final int mo990a() {
        return this.f1796b.mo989m().f2457n;
    }

    @Override // p035E.InterfaceC0658O
    /* renamed from: b */
    public final int mo991b(Object obj) {
        return this.f1797c.mo1532b(obj);
    }

    @Override // p035E.InterfaceC0658O
    /* renamed from: c */
    public final Object mo992c(int i8) {
        Object m1562f = this.f1797c.m1562f(i8);
        return m1562f == null ? this.f1796b.m1528n(i8) : m1562f;
    }

    @Override // p035E.InterfaceC0658O
    /* renamed from: d */
    public final Object mo993d(int i8) {
        return this.f1796b.m1527l(i8);
    }

    @Override // p035E.InterfaceC0658O
    /* renamed from: e */
    public final void mo994e(int i8, Object obj, C5155q c5155q, int i9) {
        c5155q.m8509a0(1493551140);
        int i10 = (c5155q.m8516e(i8) ? 4 : 2) | i9 | (c5155q.m8524i(obj) ? 32 : 16) | (c5155q.m8520g(this) ? 256 : 128);
        if ((i10 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            AbstractC0653J.m1518e(obj, i8, this.f1795a.f1748o, AbstractC6929b.m12224b(726189336, new C0248p(this, i8, 1), c5155q), c5155q, ((i10 >> 3) & 14) | 3072 | ((i10 << 3) & 112));
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C0414n(this, i8, obj, i9, 1);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0508p)) {
            return false;
        }
        return AbstractC5444k.m9023c(this.f1796b, ((C0508p) obj).f1796b);
    }

    public final int hashCode() {
        return this.f1796b.hashCode();
    }
}
