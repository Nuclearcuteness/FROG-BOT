package p070I0;

import android.graphics.Canvas;
import android.os.Build;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import p001A0.C0020b;
import p004A3.C0109A;
import p004A3.C0143q;
import p062H0.InterfaceC1393l0;
import p129P.AbstractC3487a;
import p181V1.AbstractC4881d;
import p195W6.AbstractC5444k;
import p244c1.C6454i;
import p244c1.C6457l;
import p244c1.EnumC6458m;
import p244c1.InterfaceC6447b;
import p247c4.C6491A;
import p333m0.AbstractC10102f;
import p333m0.AbstractC10108l;
import p349o.AbstractC10303E;
import p350o0.AbstractC10331a;
import p350o0.C10332b;
import p350o0.C10333c;
import p350o0.C10334d;
import p350o0.C10335e;
import p359p0.AbstractC10510S;
import p359p0.AbstractC10513V;
import p359p0.AbstractC10526e;
import p359p0.C10506N;
import p359p0.C10507O;
import p359p0.C10508P;
import p359p0.C10509Q;
import p359p0.C10516Y;
import p359p0.C10529f0;
import p359p0.C10533i;
import p359p0.C10535k;
import p359p0.C10542r;
import p359p0.C10548x;
import p359p0.InterfaceC10501I;
import p359p0.InterfaceC10545u;
import p377r0.C10740b;
import p385s0.C10849c;
import p385s0.InterfaceC10852f;

/* renamed from: I0.G0 */
/* loaded from: classes.dex */
public final class C1543G0 implements InterfaceC1393l0 {

    /* renamed from: B */
    public AbstractC10510S f5404B;

    /* renamed from: C */
    public C10535k f5405C;

    /* renamed from: D */
    public C10533i f5406D;

    /* renamed from: E */
    public boolean f5407E;

    /* renamed from: m */
    public C10849c f5409m;

    /* renamed from: n */
    public final InterfaceC10501I f5410n;

    /* renamed from: o */
    public final C1660z f5411o;

    /* renamed from: p */
    public C0143q f5412p;

    /* renamed from: q */
    public C0020b f5413q;

    /* renamed from: s */
    public boolean f5415s;

    /* renamed from: u */
    public float[] f5417u;

    /* renamed from: v */
    public boolean f5418v;

    /* renamed from: z */
    public int f5422z;

    /* renamed from: r */
    public long f5414r = AbstractC3487a.m6332g(Integer.MAX_VALUE, Integer.MAX_VALUE);

    /* renamed from: t */
    public final float[] f5416t = C10506N.m16871a();

    /* renamed from: w */
    public InterfaceC6447b f5419w = AbstractC3487a.m6328e();

    /* renamed from: x */
    public EnumC6458m f5420x = EnumC6458m.f25999m;

    /* renamed from: y */
    public final C10740b f5421y = new C10740b();

    /* renamed from: A */
    public long f5403A = C10529f0.f44683b;

    /* renamed from: F */
    public final C0109A f5408F = new C0109A(13, this);

    public C1543G0(C10849c c10849c, InterfaceC10501I interfaceC10501I, C1660z c1660z, C0143q c0143q, C0020b c0020b) {
        this.f5409m = c10849c;
        this.f5410n = interfaceC10501I;
        this.f5411o = c1660z;
        this.f5412p = c0143q;
        this.f5413q = c0020b;
    }

    @Override // p062H0.InterfaceC1393l0
    /* renamed from: a */
    public final void mo3073a(C0143q c0143q, C0020b c0020b) {
        InterfaceC10501I interfaceC10501I = this.f5410n;
        if (interfaceC10501I == null) {
            throw new IllegalArgumentException("currently reuse is only supported when we manage the layer lifecycle");
        }
        if (!this.f5409m.f46146r) {
            throw new IllegalArgumentException("layer should have been released before reuse");
        }
        this.f5409m = interfaceC10501I.mo16869b();
        this.f5415s = false;
        this.f5412p = c0143q;
        this.f5413q = c0020b;
        this.f5403A = C10529f0.f44683b;
        this.f5407E = false;
        this.f5414r = AbstractC3487a.m6332g(Integer.MAX_VALUE, Integer.MAX_VALUE);
        this.f5404B = null;
        this.f5422z = 0;
    }

    @Override // p062H0.InterfaceC1393l0
    /* renamed from: b */
    public final long mo3074b(long j8, boolean z8) {
        if (!z8) {
            return C10506N.m16872b(j8, m3278n());
        }
        float[] m3277m = m3277m();
        if (m3277m != null) {
            return C10506N.m16872b(j8, m3277m);
        }
        return 9187343241974906880L;
    }

    @Override // p062H0.InterfaceC1393l0
    /* renamed from: c */
    public final void mo3075c(long j8) {
        if (C6457l.m11147a(j8, this.f5414r)) {
            return;
        }
        this.f5414r = j8;
        if (this.f5418v || this.f5415s) {
            return;
        }
        C1660z c1660z = this.f5411o;
        c1660z.invalidate();
        if (true != this.f5418v) {
            this.f5418v = true;
            c1660z.m3595y(this, true);
        }
    }

    @Override // p062H0.InterfaceC1393l0
    /* renamed from: d */
    public final void mo3076d(C10516Y c10516y) {
        C0020b c0020b;
        int i8;
        C0020b c0020b2;
        int i9 = c10516y.f44644m | this.f5422z;
        this.f5420x = c10516y.f44641F;
        this.f5419w = c10516y.f44640E;
        int i10 = i9 & 4096;
        if (i10 != 0) {
            this.f5403A = c10516y.f44657z;
        }
        if ((i9 & 1) != 0) {
            C10849c c10849c = this.f5409m;
            float f8 = c10516y.f44645n;
            InterfaceC10852f interfaceC10852f = c10849c.f46129a;
            if (interfaceC10852f.mo17499d() != f8) {
                interfaceC10852f.mo17502g(f8);
            }
        }
        if ((i9 & 2) != 0) {
            C10849c c10849c2 = this.f5409m;
            float f9 = c10516y.f44646o;
            InterfaceC10852f interfaceC10852f2 = c10849c2.f46129a;
            if (interfaceC10852f2.mo17490G() != f9) {
                interfaceC10852f2.mo17505j(f9);
            }
        }
        if ((i9 & 4) != 0) {
            this.f5409m.m17478h(c10516y.f44647p);
        }
        if ((i9 & 8) != 0) {
            C10849c c10849c3 = this.f5409m;
            float f10 = c10516y.f44648q;
            InterfaceC10852f interfaceC10852f3 = c10849c3.f46129a;
            if (interfaceC10852f3.mo17518w() != f10) {
                interfaceC10852f3.mo17504i(f10);
            }
        }
        if ((i9 & 16) != 0) {
            C10849c c10849c4 = this.f5409m;
            float f11 = c10516y.f44649r;
            InterfaceC10852f interfaceC10852f4 = c10849c4.f46129a;
            if (interfaceC10852f4.mo17510o() != f11) {
                interfaceC10852f4.mo17501f(f11);
            }
        }
        boolean z8 = true;
        if ((i9 & 32) != 0) {
            C10849c c10849c5 = this.f5409m;
            float f12 = c10516y.f44650s;
            InterfaceC10852f interfaceC10852f5 = c10849c5.f46129a;
            if (interfaceC10852f5.mo17489F() != f12) {
                interfaceC10852f5.mo17506k(f12);
                c10849c5.f46135g = true;
                c10849c5.m17471a();
            }
            if (c10516y.f44650s > 0.0f && !this.f5407E && (c0020b2 = this.f5413q) != null) {
                c0020b2.mo15a();
            }
        }
        if ((i9 & 64) != 0) {
            C10849c c10849c6 = this.f5409m;
            long j8 = c10516y.f44651t;
            InterfaceC10852f interfaceC10852f6 = c10849c6.f46129a;
            if (!C10548x.m17062d(j8, interfaceC10852f6.mo17495L())) {
                interfaceC10852f6.mo17513r(j8);
            }
        }
        if ((i9 & 128) != 0) {
            C10849c c10849c7 = this.f5409m;
            long j9 = c10516y.f44652u;
            InterfaceC10852f interfaceC10852f7 = c10849c7.f46129a;
            if (!C10548x.m17062d(j9, interfaceC10852f7.mo17512q())) {
                interfaceC10852f7.mo17486C(j9);
            }
        }
        if ((i9 & 1024) != 0) {
            C10849c c10849c8 = this.f5409m;
            float f13 = c10516y.f44655x;
            InterfaceC10852f interfaceC10852f8 = c10849c8.f46129a;
            if (interfaceC10852f8.mo17492I() != f13) {
                interfaceC10852f8.mo17500e(f13);
            }
        }
        if ((i9 & 256) != 0) {
            C10849c c10849c9 = this.f5409m;
            float f14 = c10516y.f44653v;
            InterfaceC10852f interfaceC10852f9 = c10849c9.f46129a;
            if (interfaceC10852f9.mo17521z() != f14) {
                interfaceC10852f9.mo17509n(f14);
            }
        }
        if ((i9 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) != 0) {
            C10849c c10849c10 = this.f5409m;
            float f15 = c10516y.f44654w;
            InterfaceC10852f interfaceC10852f10 = c10849c10.f46129a;
            if (interfaceC10852f10.mo17488E() != f15) {
                interfaceC10852f10.mo17497b(f15);
            }
        }
        if ((i9 & 2048) != 0) {
            C10849c c10849c11 = this.f5409m;
            float f16 = c10516y.f44656y;
            InterfaceC10852f interfaceC10852f11 = c10849c11.f46129a;
            if (interfaceC10852f11.mo17516u() != f16) {
                interfaceC10852f11.mo17507l(f16);
            }
        }
        if (i10 != 0) {
            if (C10529f0.m17025a(this.f5403A, C10529f0.f44683b)) {
                C10849c c10849c12 = this.f5409m;
                if (!C10333c.m16530c(c10849c12.f46149u, 9205357640488583168L)) {
                    c10849c12.f46149u = 9205357640488583168L;
                    c10849c12.f46129a.mo17494K(9205357640488583168L);
                }
            } else {
                C10849c c10849c13 = this.f5409m;
                long m16042I = AbstractC10102f.m16042I(C10529f0.m17026b(this.f5403A) * ((int) (this.f5414r >> 32)), C10529f0.m17027c(this.f5403A) * ((int) (this.f5414r & 4294967295L)));
                if (!C10333c.m16530c(c10849c13.f46149u, m16042I)) {
                    c10849c13.f46149u = m16042I;
                    c10849c13.f46129a.mo17494K(m16042I);
                }
            }
        }
        if ((i9 & 16384) != 0) {
            C10849c c10849c14 = this.f5409m;
            boolean z9 = c10516y.f44637B;
            if (c10849c14.f46150v != z9) {
                c10849c14.f46150v = z9;
                c10849c14.f46135g = true;
                c10849c14.m17471a();
            }
        }
        if ((131072 & i9) != 0) {
            C10849c c10849c15 = this.f5409m;
            C10542r c10542r = c10516y.f44642G;
            InterfaceC10852f interfaceC10852f12 = c10849c15.f46129a;
            if (!AbstractC5444k.m9023c(interfaceC10852f12.mo17511p(), c10542r)) {
                interfaceC10852f12.mo17491H(c10542r);
            }
        }
        if ((32768 & i9) != 0) {
            C10849c c10849c16 = this.f5409m;
            int i11 = c10516y.f44638C;
            if (i11 == 0) {
                i8 = 0;
            } else if (i11 == 1) {
                i8 = 1;
            } else {
                i8 = 2;
                if (i11 != 2) {
                    throw new IllegalStateException("Not supported composition strategy");
                }
            }
            InterfaceC10852f interfaceC10852f13 = c10849c16.f46129a;
            if (interfaceC10852f13.mo17520y() != i8) {
                interfaceC10852f13.mo17484A(i8);
            }
        }
        if (AbstractC5444k.m9023c(this.f5404B, c10516y.f44643H)) {
            z8 = false;
        } else {
            AbstractC10510S abstractC10510S = c10516y.f44643H;
            this.f5404B = abstractC10510S;
            if (abstractC10510S != null) {
                C10849c c10849c17 = this.f5409m;
                if (abstractC10510S instanceof C10508P) {
                    C10334d c10334d = ((C10508P) abstractC10510S).f44623a;
                    c10849c17.m17479i(AbstractC10102f.m16042I(c10334d.f44135a, c10334d.f44136b), AbstractC10102f.m16043J(c10334d.m16543d(), c10334d.m16542c()), 0.0f);
                } else if (abstractC10510S instanceof C10507O) {
                    c10849c17.f46139k = null;
                    c10849c17.f46137i = 9205357640488583168L;
                    c10849c17.f46136h = 0L;
                    c10849c17.f46138j = 0.0f;
                    c10849c17.f46135g = true;
                    c10849c17.f46142n = false;
                    c10849c17.f46140l = ((C10507O) abstractC10510S).f44622a;
                    c10849c17.m17471a();
                } else if (abstractC10510S instanceof C10509Q) {
                    C10509Q c10509q = (C10509Q) abstractC10510S;
                    C10535k c10535k = c10509q.f44625b;
                    if (c10535k != null) {
                        c10849c17.f46139k = null;
                        c10849c17.f46137i = 9205357640488583168L;
                        c10849c17.f46136h = 0L;
                        c10849c17.f46138j = 0.0f;
                        c10849c17.f46135g = true;
                        c10849c17.f46142n = false;
                        c10849c17.f46140l = c10535k;
                        c10849c17.m17471a();
                    } else {
                        C10335e c10335e = c10509q.f44624a;
                        c10849c17.m17479i(AbstractC10102f.m16042I(c10335e.f44139a, c10335e.f44140b), AbstractC10102f.m16043J(c10335e.m16550b(), c10335e.m16549a()), AbstractC10331a.m16523b(c10335e.f44146h));
                    }
                }
                if ((abstractC10510S instanceof C10507O) && Build.VERSION.SDK_INT < 33 && (c0020b = this.f5413q) != null) {
                    c0020b.mo15a();
                }
            }
        }
        this.f5422z = c10516y.f44644m;
        if (i9 != 0 || z8) {
            int i12 = Build.VERSION.SDK_INT;
            C1660z c1660z = this.f5411o;
            if (i12 >= 26) {
                C1550I1.f5450a.m3290a(c1660z);
            } else {
                c1660z.invalidate();
            }
        }
    }

    @Override // p062H0.InterfaceC1393l0
    /* renamed from: e */
    public final void mo3077e(float[] fArr) {
        C10506N.m16877g(fArr, m3278n());
    }

    @Override // p062H0.InterfaceC1393l0
    /* renamed from: f */
    public final void mo3078f(InterfaceC10545u interfaceC10545u, C10849c c10849c) {
        float f8;
        Canvas m17021b = AbstractC10526e.m17021b(interfaceC10545u);
        if (m17021b.isHardwareAccelerated()) {
            mo3082j();
            this.f5407E = this.f5409m.f46129a.mo17489F() > 0.0f;
            C10740b c10740b = this.f5421y;
            C6491A c6491a = c10740b.f45701n;
            c6491a.m11284U(interfaceC10545u);
            c6491a.f26215o = c10849c;
            AbstractC10108l.m16121X(c10740b, this.f5409m);
            return;
        }
        C10849c c10849c2 = this.f5409m;
        long j8 = c10849c2.f46147s;
        float f9 = (int) (j8 >> 32);
        float f10 = (int) (j8 & 4294967295L);
        long j9 = this.f5414r;
        float f11 = f9 + ((int) (j9 >> 32));
        float f12 = ((int) (4294967295L & j9)) + f10;
        if (c10849c2.f46129a.mo17496a() < 1.0f) {
            C10533i c10533i = this.f5406D;
            if (c10533i == null) {
                c10533i = AbstractC10513V.m16898h();
                this.f5406D = c10533i;
            }
            c10533i.m17033c(this.f5409m.f46129a.mo17496a());
            f8 = f9;
            m17021b.saveLayer(f8, f10, f11, f12, c10533i.f44692a);
        } else {
            f8 = f9;
            interfaceC10545u.mo17011m();
        }
        interfaceC10545u.mo17008j(f8, f10);
        interfaceC10545u.mo17014p(m3278n());
        C10849c c10849c3 = this.f5409m;
        boolean z8 = c10849c3.f46150v;
        if (z8 && z8) {
            AbstractC10510S m17474d = c10849c3.m17474d();
            if (m17474d instanceof C10508P) {
                interfaceC10545u.mo16999a(((C10508P) m17474d).f44623a);
            } else if (m17474d instanceof C10509Q) {
                C10535k c10535k = this.f5405C;
                if (c10535k == null) {
                    c10535k = AbstractC10513V.m16899i();
                    this.f5405C = c10535k;
                }
                c10535k.m17048f();
                AbstractC10303E.m16450d(c10535k, ((C10509Q) m17474d).f44624a);
                interfaceC10545u.mo17001c(c10535k);
            } else if (m17474d instanceof C10507O) {
                interfaceC10545u.mo17001c(((C10507O) m17474d).f44622a);
            }
        }
        C0143q c0143q = this.f5412p;
        if (c0143q != null) {
            c0143q.mo3i(interfaceC10545u, null);
        }
        interfaceC10545u.mo17009k();
    }

    @Override // p062H0.InterfaceC1393l0
    /* renamed from: g */
    public final void mo3079g(float[] fArr) {
        float[] m3277m = m3277m();
        if (m3277m != null) {
            C10506N.m16877g(fArr, m3277m);
        }
    }

    @Override // p062H0.InterfaceC1393l0
    /* renamed from: h */
    public final void mo3080h() {
        this.f5412p = null;
        this.f5413q = null;
        this.f5415s = true;
        boolean z8 = this.f5418v;
        C1660z c1660z = this.f5411o;
        if (z8) {
            this.f5418v = false;
            c1660z.m3595y(this, false);
        }
        InterfaceC10501I interfaceC10501I = this.f5410n;
        if (interfaceC10501I != null) {
            interfaceC10501I.mo16868a(this.f5409m);
            c1660z.m3580G(this);
        }
    }

    @Override // p062H0.InterfaceC1393l0
    /* renamed from: i */
    public final void mo3081i(long j8) {
        C10849c c10849c = this.f5409m;
        if (!C6454i.m11108b(c10849c.f46147s, j8)) {
            c10849c.f46147s = j8;
            int i8 = (int) (j8 >> 32);
            c10849c.f46129a.mo17517v(i8, c10849c.f46148t, (int) (j8 & 4294967295L));
        }
        int i9 = Build.VERSION.SDK_INT;
        C1660z c1660z = this.f5411o;
        if (i9 >= 26) {
            C1550I1.f5450a.m3290a(c1660z);
        } else {
            c1660z.invalidate();
        }
    }

    @Override // p062H0.InterfaceC1393l0
    public final void invalidate() {
        if (this.f5418v || this.f5415s) {
            return;
        }
        C1660z c1660z = this.f5411o;
        c1660z.invalidate();
        if (true != this.f5418v) {
            this.f5418v = true;
            c1660z.m3595y(this, true);
        }
    }

    @Override // p062H0.InterfaceC1393l0
    /* renamed from: j */
    public final void mo3082j() {
        if (this.f5418v) {
            if (!C10529f0.m17025a(this.f5403A, C10529f0.f44683b) && !C6457l.m11147a(this.f5409m.f46148t, this.f5414r)) {
                C10849c c10849c = this.f5409m;
                long m16042I = AbstractC10102f.m16042I(C10529f0.m17026b(this.f5403A) * ((int) (this.f5414r >> 32)), C10529f0.m17027c(this.f5403A) * ((int) (this.f5414r & 4294967295L)));
                if (!C10333c.m16530c(c10849c.f46149u, m16042I)) {
                    c10849c.f46149u = m16042I;
                    c10849c.f46129a.mo17494K(m16042I);
                }
            }
            this.f5409m.m17476f(this.f5419w, this.f5420x, this.f5414r, this.f5408F);
            if (this.f5418v) {
                this.f5418v = false;
                this.f5411o.m3595y(this, false);
            }
        }
    }

    @Override // p062H0.InterfaceC1393l0
    /* renamed from: k */
    public final boolean mo3083k(long j8) {
        boolean m8076J;
        float m16533f = C10333c.m16533f(j8);
        float m16534g = C10333c.m16534g(j8);
        C10849c c10849c = this.f5409m;
        if (!c10849c.f46150v) {
            return true;
        }
        m8076J = AbstractC4881d.m8076J(c10849c.m17474d(), m16533f, m16534g);
        return m8076J;
    }

    @Override // p062H0.InterfaceC1393l0
    /* renamed from: l */
    public final void mo3084l(C10332b c10332b, boolean z8) {
        if (!z8) {
            C10506N.m16873c(m3278n(), c10332b);
            return;
        }
        float[] m3277m = m3277m();
        if (m3277m != null) {
            C10506N.m16873c(m3277m, c10332b);
            return;
        }
        c10332b.f44129a = 0.0f;
        c10332b.f44130b = 0.0f;
        c10332b.f44131c = 0.0f;
        c10332b.f44132d = 0.0f;
    }

    /* renamed from: m */
    public final float[] m3277m() {
        float[] m3278n = m3278n();
        float[] fArr = this.f5417u;
        if (fArr == null) {
            fArr = C10506N.m16871a();
            this.f5417u = fArr;
        }
        if (AbstractC1577W.m3491v(m3278n, fArr)) {
            return fArr;
        }
        return null;
    }

    /* renamed from: n */
    public final float[] m3278n() {
        C10849c c10849c = this.f5409m;
        long m16054b0 = AbstractC10102f.m16065m0(c10849c.f46149u) ? AbstractC10102f.m16054b0(AbstractC3487a.m6335h0(this.f5414r)) : c10849c.f46149u;
        float[] fArr = this.f5416t;
        C10506N.m16874d(fArr);
        float[] m16871a = C10506N.m16871a();
        C10506N.m16878h(m16871a, -C10333c.m16533f(m16054b0), -C10333c.m16534g(m16054b0));
        C10506N.m16877g(fArr, m16871a);
        float[] m16871a2 = C10506N.m16871a();
        InterfaceC10852f interfaceC10852f = c10849c.f46129a;
        C10506N.m16878h(m16871a2, interfaceC10852f.mo17518w(), interfaceC10852f.mo17510o());
        double mo17521z = (interfaceC10852f.mo17521z() * 3.141592653589793d) / 180.0d;
        float cos = (float) Math.cos(mo17521z);
        float sin = (float) Math.sin(mo17521z);
        float f8 = m16871a2[1];
        float f9 = m16871a2[2];
        float f10 = m16871a2[5];
        float f11 = m16871a2[6];
        float f12 = m16871a2[9];
        float f13 = m16871a2[10];
        float f14 = m16871a2[13];
        float f15 = m16871a2[14];
        m16871a2[1] = (f8 * cos) - (f9 * sin);
        m16871a2[2] = (f9 * cos) + (f8 * sin);
        m16871a2[5] = (f10 * cos) - (f11 * sin);
        m16871a2[6] = (f11 * cos) + (f10 * sin);
        m16871a2[9] = (f12 * cos) - (f13 * sin);
        m16871a2[10] = (f13 * cos) + (f12 * sin);
        m16871a2[13] = (f14 * cos) - (f15 * sin);
        m16871a2[14] = (f15 * cos) + (f14 * sin);
        double mo17488E = (interfaceC10852f.mo17488E() * 3.141592653589793d) / 180.0d;
        float cos2 = (float) Math.cos(mo17488E);
        float sin2 = (float) Math.sin(mo17488E);
        float f16 = m16871a2[0];
        float f17 = m16871a2[2];
        float f18 = m16871a2[4];
        float f19 = m16871a2[6];
        float f20 = m16871a2[8];
        float f21 = m16871a2[10];
        float f22 = m16871a2[12];
        float f23 = m16871a2[14];
        m16871a2[0] = (f17 * sin2) + (f16 * cos2);
        m16871a2[2] = (f17 * cos2) + ((-f16) * sin2);
        m16871a2[4] = (f19 * sin2) + (f18 * cos2);
        m16871a2[6] = (f19 * cos2) + ((-f18) * sin2);
        m16871a2[8] = (f21 * sin2) + (f20 * cos2);
        m16871a2[10] = (f21 * cos2) + ((-f20) * sin2);
        m16871a2[12] = (f23 * sin2) + (f22 * cos2);
        m16871a2[14] = (f23 * cos2) + ((-f22) * sin2);
        C10506N.m16875e(interfaceC10852f.mo17492I(), m16871a2);
        C10506N.m16876f(m16871a2, interfaceC10852f.mo17499d(), interfaceC10852f.mo17490G());
        C10506N.m16877g(fArr, m16871a2);
        float[] m16871a3 = C10506N.m16871a();
        C10506N.m16878h(m16871a3, C10333c.m16533f(m16054b0), C10333c.m16534g(m16054b0));
        C10506N.m16877g(fArr, m16871a3);
        return fArr;
    }
}
