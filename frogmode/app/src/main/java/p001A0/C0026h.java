package p001A0;

import p062H0.AbstractC1382g;
import p062H0.InterfaceC1415w0;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p244c1.C6462q;
import p293h7.InterfaceC7631D;
import p295i0.AbstractC7737p;
import p350o0.C10333c;

/* renamed from: A0.h */
/* loaded from: classes.dex */
public final class C0026h extends AbstractC7737p implements InterfaceC1415w0, InterfaceC0019a {

    /* renamed from: A */
    public C0023e f45A;

    /* renamed from: B */
    public final String f46B;

    /* renamed from: z */
    public InterfaceC0019a f47z;

    public C0026h(InterfaceC0019a interfaceC0019a, C0023e c0023e) {
        this.f47z = interfaceC0019a;
        this.f45A = c0023e == null ? new C0023e() : c0023e;
        this.f46B = "androidx.compose.ui.input.nestedscroll.NestedScrollNode";
    }

    @Override // p001A0.InterfaceC0019a
    /* renamed from: L */
    public final long mo10L(int i8, long j8, long j9) {
        long mo10L = this.f47z.mo10L(i8, j8, j9);
        boolean z8 = this.f31637y;
        C0026h c0026h = null;
        if (z8 && z8) {
            c0026h = (C0026h) AbstractC1382g.m3007h(this);
        }
        C0026h c0026h2 = c0026h;
        return C10333c.m16537j(mo10L, c0026h2 != null ? c0026h2.mo10L(i8, C10333c.m16537j(j8, mo10L), C10333c.m16536i(j9, mo10L)) : 0L);
    }

    @Override // p001A0.InterfaceC0019a
    /* renamed from: d0 */
    public final long mo11d0(int i8, long j8) {
        boolean z8 = this.f31637y;
        C0026h c0026h = null;
        if (z8 && z8) {
            c0026h = (C0026h) AbstractC1382g.m3007h(this);
        }
        long mo11d0 = c0026h != null ? c0026h.mo11d0(i8, j8) : 0L;
        return C10333c.m16537j(mo11d0, this.f47z.mo11d0(i8, C10333c.m16536i(j8, mo11d0)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x007e, code lost:
    
        if (r12 == r1) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @Override // p001A0.InterfaceC0019a
    /* renamed from: h0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo12h0(long j8, InterfaceC2717d interfaceC2717d) {
        C0025g c0025g;
        int i8;
        long j9;
        C0026h c0026h;
        long j10;
        if (interfaceC2717d instanceof C0025g) {
            c0025g = (C0025g) interfaceC2717d;
            int i9 = c0025g.f44t;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c0025g.f44t = i9 - Integer.MIN_VALUE;
                Object obj = c0025g.f42r;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c0025g.f44t;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    boolean z8 = this.f31637y;
                    C0026h c0026h2 = (z8 && z8) ? (C0026h) AbstractC1382g.m3007h(this) : null;
                    if (c0026h2 != null) {
                        c0025g.f40p = this;
                        c0025g.f41q = j8;
                        c0025g.f44t = 1;
                        obj = c0026h2.mo12h0(j8, c0025g);
                        if (obj != enumC2975a) {
                            c0026h = this;
                        }
                        return enumC2975a;
                    }
                    j9 = 0;
                    c0026h = this;
                    long j11 = j9;
                    long j12 = j8;
                    j10 = j11;
                    InterfaceC0019a interfaceC0019a = c0026h.f47z;
                    long m11162f = C6462q.m11162f(j12, j10);
                    c0025g.f40p = null;
                    c0025g.f41q = j10;
                    c0025g.f44t = 2;
                    obj = interfaceC0019a.mo12h0(m11162f, c0025g);
                } else {
                    if (i8 != 1) {
                        if (i8 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        j10 = c0025g.f41q;
                        AbstractC4759u.m7881Y(obj);
                        return C6462q.m11157a(C6462q.m11163g(j10, ((C6462q) obj).m11166j()));
                    }
                    j8 = c0025g.f41q;
                    c0026h = c0025g.f40p;
                    AbstractC4759u.m7881Y(obj);
                }
                j9 = ((C6462q) obj).m11166j();
                long j112 = j9;
                long j122 = j8;
                j10 = j112;
                InterfaceC0019a interfaceC0019a2 = c0026h.f47z;
                long m11162f2 = C6462q.m11162f(j122, j10);
                c0025g.f40p = null;
                c0025g.f41q = j10;
                c0025g.f44t = 2;
                obj = interfaceC0019a2.mo12h0(m11162f2, c0025g);
            }
        }
        c0025g = new C0025g(this, (AbstractC3097c) interfaceC2717d);
        Object obj2 = c0025g.f42r;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c0025g.f44t;
        if (i8 != 0) {
        }
        j9 = ((C6462q) obj2).m11166j();
        long j1122 = j9;
        long j1222 = j8;
        j10 = j1122;
        InterfaceC0019a interfaceC0019a22 = c0026h.f47z;
        long m11162f22 = C6462q.m11162f(j1222, j10);
        c0025g.f40p = null;
        c0025g.f41q = j10;
        c0025g.f44t = 2;
        obj2 = interfaceC0019a22.mo12h0(m11162f22, c0025g);
    }

    @Override // p062H0.InterfaceC1415w0
    /* renamed from: q */
    public final Object mo19q() {
        return this.f46B;
    }

    @Override // p295i0.AbstractC7737p
    /* renamed from: q0 */
    public final void mo20q0() {
        C0023e c0023e = this.f45A;
        c0023e.f31a = this;
        c0023e.f32b = new C0020b(1, this);
        c0023e.f33c = m13357m0();
    }

    @Override // p295i0.AbstractC7737p
    /* renamed from: r0 */
    public final void mo21r0() {
        C0023e c0023e = this.f45A;
        if (c0023e.f31a == this) {
            c0023e.f31a = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    @Override // p001A0.InterfaceC0019a
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo13x(long j8, long j9, InterfaceC2717d interfaceC2717d) {
        C0024f c0024f;
        int i8;
        C0026h c0026h;
        long j10;
        long j11;
        long m11166j;
        C0026h c0026h2;
        long j12;
        long j13;
        if (interfaceC2717d instanceof C0024f) {
            c0024f = (C0024f) interfaceC2717d;
            int i9 = c0024f.f39u;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c0024f.f39u = i9 - Integer.MIN_VALUE;
                C0024f c0024f2 = c0024f;
                Object obj = c0024f2.f37s;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c0024f2.f39u;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    InterfaceC0019a interfaceC0019a = this.f47z;
                    c0024f2.f34p = this;
                    c0024f2.f35q = j8;
                    c0024f2.f36r = j9;
                    c0024f2.f39u = 1;
                    obj = interfaceC0019a.mo13x(j8, j9, c0024f2);
                    if (obj != enumC2975a) {
                        c0026h = this;
                        j10 = j8;
                        j11 = j9;
                    }
                    return enumC2975a;
                }
                if (i8 != 1) {
                    if (i8 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    j13 = c0024f2.f35q;
                    AbstractC4759u.m7881Y(obj);
                    j12 = ((C6462q) obj).m11166j();
                    m11166j = j13;
                    return C6462q.m11157a(C6462q.m11163g(m11166j, j12));
                }
                j11 = c0024f2.f36r;
                j10 = c0024f2.f35q;
                c0026h = c0024f2.f34p;
                AbstractC4759u.m7881Y(obj);
                m11166j = ((C6462q) obj).m11166j();
                boolean z8 = c0026h.f31637y;
                c0026h2 = (z8 || !z8) ? null : (C0026h) AbstractC1382g.m3007h(c0026h);
                if (c0026h2 != null) {
                    j12 = 0;
                    return C6462q.m11157a(C6462q.m11163g(m11166j, j12));
                }
                long m11163g = C6462q.m11163g(j10, m11166j);
                long m11162f = C6462q.m11162f(j11, m11166j);
                c0024f2.f34p = null;
                c0024f2.f35q = m11166j;
                c0024f2.f39u = 2;
                obj = c0026h2.mo13x(m11163g, m11162f, c0024f2);
                if (obj != enumC2975a) {
                    j13 = m11166j;
                    j12 = ((C6462q) obj).m11166j();
                    m11166j = j13;
                    return C6462q.m11157a(C6462q.m11163g(m11166j, j12));
                }
                return enumC2975a;
            }
        }
        c0024f = new C0024f(this, (AbstractC3097c) interfaceC2717d);
        C0024f c0024f22 = c0024f;
        Object obj2 = c0024f22.f37s;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c0024f22.f39u;
        if (i8 != 0) {
        }
        m11166j = ((C6462q) obj2).m11166j();
        boolean z82 = c0026h.f31637y;
        if (z82) {
        }
        if (c0026h2 != null) {
        }
    }

    /* renamed from: y0 */
    public final InterfaceC7631D m22y0() {
        C0026h c0026h = this.f31637y ? (C0026h) AbstractC1382g.m3007h(this) : null;
        if (c0026h != null) {
            return c0026h.m22y0();
        }
        InterfaceC7631D interfaceC7631D = this.f45A.f33c;
        if (interfaceC7631D != null) {
            return interfaceC7631D;
        }
        throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
    }
}
