package p017C;

import p035E.AbstractC0653J;
import p035E.C0698o0;
import p035E.InterfaceC0658O;
import p188W.C5154p0;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p261e0.AbstractC6929b;

/* renamed from: C.o */
/* loaded from: classes.dex */
public final class C0415o implements InterfaceC0658O {

    /* renamed from: a */
    public final C0396I f1420a;

    /* renamed from: b */
    public final C0412l f1421b;

    /* renamed from: c */
    public final C0404d f1422c;

    /* renamed from: d */
    public final C0698o0 f1423d;

    public C0415o(C0396I c0396i, C0412l c0412l, C0404d c0404d, C0698o0 c0698o0) {
        this.f1420a = c0396i;
        this.f1421b = c0412l;
        this.f1422c = c0404d;
        this.f1423d = c0698o0;
    }

    @Override // p035E.InterfaceC0658O
    /* renamed from: a */
    public final int mo990a() {
        return this.f1421b.mo989m().f2457n;
    }

    @Override // p035E.InterfaceC0658O
    /* renamed from: b */
    public final int mo991b(Object obj) {
        return this.f1423d.mo1532b(obj);
    }

    @Override // p035E.InterfaceC0658O
    /* renamed from: c */
    public final Object mo992c(int i8) {
        Object m1562f = this.f1423d.m1562f(i8);
        return m1562f == null ? this.f1421b.m1528n(i8) : m1562f;
    }

    @Override // p035E.InterfaceC0658O
    /* renamed from: d */
    public final Object mo993d(int i8) {
        return this.f1421b.m1527l(i8);
    }

    @Override // p035E.InterfaceC0658O
    /* renamed from: e */
    public final void mo994e(int i8, Object obj, C5155q c5155q, int i9) {
        c5155q.m8509a0(-462424778);
        int i10 = (c5155q.m8516e(i8) ? 4 : 2) | i9 | (c5155q.m8524i(obj) ? 32 : 16) | (c5155q.m8520g(this) ? 256 : 128);
        if ((i10 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            AbstractC0653J.m1518e(obj, i8, this.f1420a.f1358r, AbstractC6929b.m12224b(-824725566, new C0413m(this, i8, 0), c5155q), c5155q, ((i10 >> 3) & 14) | 3072 | ((i10 << 3) & 112));
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C0414n(this, i8, obj, i9, 0);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0415o)) {
            return false;
        }
        return AbstractC5444k.m9023c(this.f1421b, ((C0415o) obj).f1421b);
    }

    public final int hashCode() {
        return this.f1421b.hashCode();
    }
}
