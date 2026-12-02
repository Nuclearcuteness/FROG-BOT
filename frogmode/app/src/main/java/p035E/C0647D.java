package p035E;

import p017C.C0399L;
import p129P.AbstractC3489c;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5136g0;
import p244c1.C6454i;
import p293h7.AbstractC7635F;
import p340m7.C10207e;
import p359p0.InterfaceC10501I;
import p385s0.C10849c;
import p407v.AbstractC11330D0;
import p407v.C11363c;
import p407v.C11368e0;

/* renamed from: E.D */
/* loaded from: classes.dex */
public final class C0647D {

    /* renamed from: q */
    public static final long f2290q = AbstractC3489c.m6465j(Integer.MAX_VALUE, Integer.MAX_VALUE);

    /* renamed from: r */
    public static final /* synthetic */ int f2291r = 0;

    /* renamed from: a */
    public final C10207e f2292a;

    /* renamed from: b */
    public final InterfaceC10501I f2293b;

    /* renamed from: c */
    public final C0399L f2294c;

    /* renamed from: d */
    public C11368e0 f2295d;

    /* renamed from: e */
    public boolean f2296e;

    /* renamed from: f */
    public final C5136g0 f2297f;

    /* renamed from: g */
    public final C5136g0 f2298g;

    /* renamed from: h */
    public final C5136g0 f2299h;

    /* renamed from: i */
    public final C5136g0 f2300i;

    /* renamed from: j */
    public long f2301j;

    /* renamed from: k */
    public long f2302k;

    /* renamed from: l */
    public C10849c f2303l;

    /* renamed from: m */
    public final C11363c f2304m;

    /* renamed from: n */
    public final C11363c f2305n;

    /* renamed from: o */
    public final C5136g0 f2306o;

    /* renamed from: p */
    public long f2307p;

    public C0647D(C10207e c10207e, InterfaceC10501I interfaceC10501I, C0399L c0399l) {
        this.f2292a = c10207e;
        this.f2293b = interfaceC10501I;
        this.f2294c = c0399l;
        Boolean bool = Boolean.FALSE;
        C5112U c5112u = C5112U.f20651r;
        this.f2297f = AbstractC5157r.m8564S(bool, c5112u);
        this.f2298g = AbstractC5157r.m8564S(bool, c5112u);
        this.f2299h = AbstractC5157r.m8564S(bool, c5112u);
        this.f2300i = AbstractC5157r.m8564S(bool, c5112u);
        long j8 = f2290q;
        this.f2301j = j8;
        this.f2302k = 0L;
        this.f2303l = interfaceC10501I != null ? interfaceC10501I.mo16869b() : null;
        this.f2304m = new C11363c(new C6454i(0L), AbstractC11330D0.f48076g, null, 12);
        this.f2305n = new C11363c(Float.valueOf(1.0f), AbstractC11330D0.f48070a, null, 12);
        this.f2306o = AbstractC5157r.m8564S(new C6454i(0L), c5112u);
        this.f2307p = j8;
    }

    /* renamed from: a */
    public final void m1510a() {
        C10849c c10849c = this.f2303l;
        ((Boolean) this.f2298g.getValue()).booleanValue();
        if (m1511b()) {
            if (c10849c != null) {
                c10849c.m17478h(1.0f);
            }
            AbstractC7635F.m13243x(this.f2292a, null, null, new C0712w(this, null), 3);
        }
    }

    /* renamed from: b */
    public final boolean m1511b() {
        return ((Boolean) this.f2299h.getValue()).booleanValue();
    }

    /* renamed from: c */
    public final void m1512c() {
        InterfaceC10501I interfaceC10501I;
        boolean booleanValue = ((Boolean) this.f2297f.getValue()).booleanValue();
        C10207e c10207e = this.f2292a;
        if (booleanValue) {
            m1513d(false);
            AbstractC7635F.m13243x(c10207e, null, null, new C0644A(this, null), 3);
        }
        if (((Boolean) this.f2298g.getValue()).booleanValue()) {
            this.f2298g.setValue(false);
            AbstractC7635F.m13243x(c10207e, null, null, new C0645B(this, null), 3);
        }
        if (m1511b()) {
            this.f2299h.setValue(false);
            AbstractC7635F.m13243x(c10207e, null, null, new C0646C(this, null), 3);
        }
        this.f2296e = false;
        m1514e(0L);
        this.f2301j = f2290q;
        C10849c c10849c = this.f2303l;
        if (c10849c != null && (interfaceC10501I = this.f2293b) != null) {
            interfaceC10501I.mo16868a(c10849c);
        }
        this.f2303l = null;
        this.f2295d = null;
    }

    /* renamed from: d */
    public final void m1513d(boolean z8) {
        this.f2297f.setValue(Boolean.valueOf(z8));
    }

    /* renamed from: e */
    public final void m1514e(long j8) {
        this.f2306o.setValue(new C6454i(j8));
    }
}
