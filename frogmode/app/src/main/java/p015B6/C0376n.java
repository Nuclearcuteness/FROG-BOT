package p015B6;

import p008B.AbstractC0203L;
import p044F0.InterfaceC1041r;
import p053G0.C1183h;
import p053G0.C1184i;
import p053G0.InterfaceC1180e;
import p062H0.AbstractC1382g;
import p062H0.AbstractC1383g0;
import p062H0.C1353I;
import p062H0.InterfaceC1387i0;
import p062H0.InterfaceC1394m;
import p062H0.InterfaceC1400p;
import p062H0.InterfaceC1402q;
import p062H0.InterfaceC1416x;
import p070I0.AbstractC1652w0;
import p129P.AbstractC3487a;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5136g0;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p277g0.AbstractC7354g;
import p277g0.AbstractC7366s;
import p295i0.AbstractC7737p;
import p333m0.AbstractC10102f;
import p333m0.AbstractC10108l;
import p349o.AbstractC10303E;
import p350o0.C10333c;
import p350o0.C10336f;
import p359p0.InterfaceC10501I;
import p385s0.C10849c;

/* renamed from: B6.n */
/* loaded from: classes3.dex */
public final class C0376n extends AbstractC7737p implements InterfaceC1394m, InterfaceC1402q, InterfaceC1416x, InterfaceC1400p, InterfaceC1387i0, InterfaceC1180e {

    /* renamed from: A */
    public final C0364b f1286A;

    /* renamed from: B */
    public final C5136g0 f1287B;

    /* renamed from: C */
    public C0377o f1288C;

    /* renamed from: z */
    public final C1184i f1289z;

    public C0376n(C0377o c0377o) {
        AbstractC5444k.m9028h(c0377o, "state");
        C1183h c1183h = AbstractC0369g.f1278a;
        Float valueOf = Float.valueOf(0.0f);
        C1184i c1184i = new C1184i(c1183h);
        c1184i.mo2388P(c1183h, valueOf);
        this.f1289z = c1184i;
        this.f1286A = new C0364b();
        this.f1287B = AbstractC5157r.m8564S(Float.valueOf(0.0f), C5112U.f20651r);
        this.f1288C = c0377o;
    }

    @Override // p062H0.InterfaceC1387i0
    /* renamed from: I */
    public final void mo875I() {
        AbstractC1382g.m3013n(this, new C0374l(0, this));
    }

    @Override // p062H0.InterfaceC1402q
    /* renamed from: K */
    public final void mo876K(AbstractC1383g0 abstractC1383g0) {
        long j8;
        try {
            j8 = abstractC1383g0.mo2086a(0L);
        } catch (Throwable unused) {
            j8 = 9205357640488583168L;
        }
        C0364b c0364b = this.f1286A;
        c0364b.getClass();
        c0364b.f1246a.setValue(new C10333c(j8));
        c0364b.f1247b.setValue(new C10336f(AbstractC3487a.m6335h0(abstractC1383g0.mo2084K())));
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001f, code lost:
    
        if (r2 != null) goto L13;
     */
    @Override // p062H0.InterfaceC1400p
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo877d(C1353I c1353i) {
        C0364b c0364b = this.f1286A;
        c0364b.f1250e = true;
        if (AbstractC0383u.m923a(c1353i)) {
            InterfaceC10501I interfaceC10501I = (InterfaceC10501I) AbstractC1382g.m3005f(this, AbstractC1652w0.f5725e);
            C10849c m868b = c0364b.m868b();
            if (m868b != null) {
                if (m868b.f46146r) {
                    m868b = null;
                }
            }
            m868b = interfaceC10501I.mo16869b();
            c0364b.f1249d.setValue(m868b);
            AbstractC10303E.m16446J(c1353i, m868b, new C0375m(c1353i, 0));
            AbstractC10108l.m16121X(c1353i, m868b);
        } else {
            c1353i.m2900a();
        }
        c0364b.f1250e = false;
    }

    @Override // p062H0.InterfaceC1400p
    /* renamed from: e0 */
    public final /* synthetic */ void mo878e0() {
    }

    @Override // p053G0.InterfaceC1180e
    /* renamed from: j */
    public final AbstractC5779a mo879j() {
        return this.f1289z;
    }

    @Override // p053G0.InterfaceC1182g
    /* renamed from: m */
    public final /* synthetic */ Object mo880m(C1183h c1183h) {
        return AbstractC0203L.m500a(this, c1183h);
    }

    @Override // p295i0.AbstractC7737p
    /* renamed from: n0 */
    public final boolean mo881n0() {
        return false;
    }

    @Override // p295i0.AbstractC7737p
    /* renamed from: q0 */
    public final void mo20q0() {
        C0377o c0377o = this.f1288C;
        c0377o.getClass();
        C0364b c0364b = this.f1286A;
        AbstractC5444k.m9028h(c0364b, "area");
        c0377o.f1290a.add(c0364b);
        mo875I();
    }

    @Override // p062H0.InterfaceC1416x
    /* renamed from: r */
    public final void mo882r(InterfaceC1041r interfaceC1041r) {
        long j8;
        C0364b c0364b = this.f1286A;
        AbstractC5444k.m9028h(interfaceC1041r, "coordinates");
        AbstractC7354g m12742c = AbstractC7366s.m12742c();
        InterfaceC5042c mo12681f = m12742c != null ? m12742c.mo12681f() : null;
        AbstractC7354g m12743d = AbstractC7366s.m12743d(m12742c);
        try {
            if (AbstractC10102f.m16065m0(c0364b.m869c())) {
                try {
                    j8 = interfaceC1041r.mo2086a(0L);
                } catch (Throwable unused) {
                    j8 = 9205357640488583168L;
                }
                c0364b.getClass();
                c0364b.f1246a.setValue(new C10333c(j8));
                c0364b.f1247b.setValue(new C10336f(AbstractC3487a.m6335h0(interfaceC1041r.mo2084K())));
            }
        } finally {
            AbstractC7366s.m12746g(m12742c, m12743d, mo12681f);
        }
    }

    @Override // p295i0.AbstractC7737p
    /* renamed from: r0 */
    public final void mo21r0() {
        C0364b c0364b = this.f1286A;
        m892y0(c0364b);
        C0377o c0377o = this.f1288C;
        c0377o.getClass();
        c0377o.f1290a.remove(c0364b);
    }

    @Override // p062H0.InterfaceC1416x
    /* renamed from: s */
    public final /* synthetic */ void mo883s(long j8) {
    }

    @Override // p295i0.AbstractC7737p
    /* renamed from: s0 */
    public final void mo891s0() {
        m892y0(this.f1286A);
    }

    /* renamed from: y0 */
    public final void m892y0(C0364b c0364b) {
        c0364b.getClass();
        c0364b.f1246a.setValue(new C10333c(9205357640488583168L));
        c0364b.f1247b.setValue(new C10336f(9205357640488583168L));
        c0364b.f1250e = false;
        C10849c m868b = c0364b.m868b();
        if (m868b != null) {
            ((InterfaceC10501I) AbstractC1382g.m3005f(this, AbstractC1652w0.f5725e)).mo16868a(m868b);
        }
        c0364b.f1249d.setValue(null);
    }
}
