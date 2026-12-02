package p329l5;

import android.graphics.RectF;
import com.google.android.gms.internal.cast.AbstractC6569A;
import java.util.List;
import p009B0.C0307x;
import p041E6.C0900B;
import p050F6.AbstractC1148q;
import p072I2.C1747s;
import p100L4.C2792A;
import p129P.AbstractC3487a;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5444k;
import p247c4.C6491A;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p350o0.C10333c;
import p350o0.C10336f;
import p359p0.AbstractC10513V;
import p359p0.C10505M;
import p359p0.C10535k;
import p359p0.C10548x;
import p368q0.C10660d;
import p368q0.C10673q;
import p377r0.C10740b;
import p377r0.C10746h;
import p377r0.InterfaceC10742d;

/* renamed from: l5.V6 */
/* loaded from: classes3.dex */
public final class C9783V6 {

    /* renamed from: a */
    public final C9997t0 f41476a;

    /* renamed from: b */
    public final C1747s f41477b;

    /* renamed from: c */
    public final float f41478c;

    /* renamed from: d */
    public final float f41479d;

    /* renamed from: e */
    public final float f41480e;

    /* renamed from: f */
    public final boolean f41481f;

    /* renamed from: g */
    public final float f41482g;

    /* renamed from: h */
    public final boolean f41483h;

    /* renamed from: i */
    public final long f41484i;

    /* renamed from: j */
    public final long f41485j;

    /* renamed from: k */
    public final long f41486k;

    /* renamed from: l */
    public final long f41487l;

    /* renamed from: m */
    public final long f41488m;

    /* renamed from: n */
    public final long f41489n;

    /* renamed from: o */
    public final long f41490o;

    public C9783V6(C10740b c10740b, C9997t0 c9997t0) {
        this.f41476a = c9997t0;
        C1747s c1747s = new C1747s();
        c1747s.f6238a = (c9997t0.f42831a * 2862933555777941757L) + 3037000493L;
        this.f41477b = c1747s;
        C6491A c6491a = c10740b.f45701n;
        float m16555e = C10336f.m16555e(c6491a.m11270B());
        this.f41478c = m16555e;
        float m16552b = C10336f.m16552b(c6491a.m11270B());
        this.f41479d = m16552b;
        this.f41480e = Math.max(m16555e, m16552b);
        boolean z8 = c9997t0.f42834d == 0.0f;
        this.f41481f = z8;
        this.f41482g = c1747s.m3829c(-16.0f, 16.0f) + c9997t0.f42833c;
        boolean z9 = c1747s.m3827a() < 0.5f;
        this.f41483h = z9;
        this.f41484i = m15965a(this, 14.0f, 0.92f, z9 ? 0.05f : 0.11f);
        this.f41485j = m15965a(this, 0.0f, 0.86f, z9 ? 0.2f : 0.4f);
        this.f41486k = m15965a(this, -18.0f, z9 ? 0.72f : 0.5f, z9 ? 0.46f : 0.82f);
        this.f41487l = m15965a(this, 10.0f, 0.9f, 0.03f);
        long j8 = c9997t0.f42835e;
        this.f41488m = z8 ? AbstractC10513V.m16895e(4293980400L) : AbstractC10513V.m16913w(m15965a(this, -12.0f, 0.22f, 1.0f), j8, 0.3f);
        this.f41489n = j8;
        this.f41490o = c9997t0.f42836f;
    }

    /* renamed from: a */
    public static long m15965a(C9783V6 c9783v6, float f8, float f9, float f10) {
        c9783v6.getClass();
        int i8 = C10548x.f44722j;
        float f11 = (((c9783v6.f41482g + f8) % 360.0f) + 360.0f) % 360.0f;
        float m6300D = AbstractC3487a.m6300D(f9 * c9783v6.f41476a.f42834d, 0.0f, 1.0f);
        float m6300D2 = AbstractC3487a.m6300D(f10, 0.0f, 1.0f);
        C10673q c10673q = C10660d.f45419c;
        if (0.0f <= f11 && f11 <= 360.0f && 0.0f <= m6300D && m6300D <= 1.0f && 0.0f <= m6300D2 && m6300D2 <= 1.0f) {
            return AbstractC10513V.m16892b(AbstractC10513V.m16912v(f11, m6300D, m6300D2, 5), AbstractC10513V.m16912v(f11, m6300D, m6300D2, 3), AbstractC10513V.m16912v(f11, m6300D, m6300D2, 1), 1.0f, c10673q);
        }
        AbstractC6569A.m11646Y("HSV (" + f11 + ", " + m6300D + ", " + m6300D2 + ") must be in range (0..360, 0..1, 0..1)");
        throw null;
    }

    /* renamed from: f */
    public static final void m15966f(final C10740b c10740b, float f8, final long j8, final C9783V6 c9783v6, final float f9, boolean z8) {
        C6491A c6491a = c10740b.f45701n;
        long m11270B = c6491a.m11270B();
        c6491a.m11306w().mo17011m();
        try {
            C0307x c0307x = (C0307x) c6491a.f26214n;
            c0307x.m721M(f8, j8);
            c0307x.m722N(1.0f, 0.26f, j8);
            InterfaceC5040a interfaceC5040a = new InterfaceC5040a() { // from class: l5.U6
                @Override // p186V6.InterfaceC5040a
                /* renamed from: a */
                public final Object mo15a() {
                    C9783V6 c9783v62 = c9783v6;
                    long m17061c = C10548x.m17061c(0.35f, c9783v62.f41488m);
                    float f10 = f9;
                    C10746h c10746h = new C10746h(f10 * 0.22f, 0.0f, 0, 0, 30);
                    C10740b c10740b2 = C10740b.this;
                    long j9 = j8;
                    AbstractC10303E.m16451e(c10740b2, m17061c, f10 * 1.5f, j9, c10746h, 104);
                    AbstractC10303E.m16451e(c10740b2, C10548x.m17061c(0.85f, c9783v62.f41489n), f10 * 1.78f, j9, new C10746h(f10 * 0.05f, 0.0f, 0, 0, 30), 104);
                    return C0900B.f3255a;
                }
            };
            if (z8) {
                float f10 = (-c9783v6.f41480e) * 2.0f;
                float m16534g = C10333c.m16534g(j8);
                float f11 = c9783v6.f41480e;
                float f12 = 3.0f * f11;
                float f13 = f11 * 4.0f;
                long m11270B2 = c6491a.m11270B();
                c6491a.m11306w().mo17011m();
                try {
                    ((C0307x) c6491a.f26214n).m739r(f10, m16534g, f12, f13, 1);
                    interfaceC5040a.mo15a();
                    c6491a.m11306w().mo17009k();
                    c6491a.m11287X(m11270B2);
                } catch (Throwable th) {
                    c6491a.m11306w().mo17009k();
                    c6491a.m11287X(m11270B2);
                    throw th;
                }
            } else {
                interfaceC5040a.mo15a();
            }
            AbstractC10303E.m16438B(c6491a, m11270B);
        } catch (Throwable th2) {
            AbstractC10303E.m16438B(c6491a, m11270B);
            throw th2;
        }
    }

    /* renamed from: h */
    public static final C10535k m15967h(int i8, float f8, long j8, float f9, float f10) {
        C10535k m16899i = AbstractC10513V.m16899i();
        for (int i9 = 0; i9 < i8; i9++) {
            double radians = Math.toRadians(((i9 * 360.0d) / i8) + f8 + f10);
            double d8 = f9;
            float m16533f = C10333c.m16533f(j8) + ((float) (Math.cos(radians) * d8));
            float m16534g = C10333c.m16534g(j8) + ((float) (Math.sin(radians) * d8));
            if (i9 == 0) {
                m16899i.m17046d(m16533f, m16534g);
            } else {
                m16899i.m17045c(m16533f, m16534g);
            }
        }
        m16899i.m17043a();
        return m16899i;
    }

    /* renamed from: k */
    public static final void m15968k(C10740b c10740b, C9783V6 c9783v6, float f8, float f9, float f10, float f11) {
        C10535k m16899i = AbstractC10513V.m16899i();
        m16899i.m17046d(f8, f9);
        while (f9 < f10) {
            C1747s c1747s = c9783v6.f41477b;
            f9 += c1747s.m3829c(0.04f, 0.09f) * c9783v6.f41479d;
            f8 += c1747s.m3829c(-0.09f, 0.09f) * c9783v6.f41478c;
            m16899i.m17045c(f8, f9 > f10 ? f10 : f9);
        }
        AbstractC10303E.m16456j(c10740b, m16899i, C10548x.m17061c(0.35f, c9783v6.f41489n), new C10746h(f11 * 4.0f, 0.0f, 0, 1, 22), 52);
        AbstractC10303E.m16456j(c10740b, m16899i, c9783v6.f41488m, new C10746h(f11, 0.0f, 0, 1, 22), 52);
    }

    /* renamed from: b */
    public final void m15969b(C10740b c10740b, long j8, float f8, long j9, long j10, int i8) {
        C10740b c10740b2 = c10740b;
        float f9 = 2.4f * f8;
        c10740b2.mo2894J(C2792A.m5117w(AbstractC1148q.m2345h0(new C10548x(C10548x.m17061c(0.38f, j9)), new C10548x(C10548x.f44720h)), j8, f9, 8), f9, j8);
        c10740b2.mo2894J(C2792A.m5118y(AbstractC1148q.m2345h0(new C10548x(j9), new C10548x(j10)), C10333c.m16534g(j8) - f8, C10333c.m16534g(j8) + f8, 8), f8, j8);
        int i9 = 0;
        while (i9 < i8) {
            float f10 = (i9 + 1.0f) / (i8 + 1.0f);
            float m16534g = (((-0.05f) + f10) * f8) + C10333c.m16534g(j8);
            AbstractC10303E.m16458l(c10740b2, AbstractC10513V.m16913w(this.f41485j, this.f41486k, AbstractC3487a.m6300D(m16534g / this.f41479d, 0.0f, 1.0f)), AbstractC10102f.m16042I(C10333c.m16533f(j8) - f8, m16534g), AbstractC10102f.m16043J(2.0f * f8, ((f10 * 0.09f) + 0.03f) * f8), 0.0f, null, 0, 120);
            i9++;
            c10740b2 = c10740b;
        }
    }

    /* renamed from: c */
    public final void m15970c(C10740b c10740b) {
        long j8;
        float f8;
        long j9 = C10548x.f44720h;
        C10548x c10548x = new C10548x(j9);
        long j10 = C10548x.f44714b;
        List m2345h0 = AbstractC1148q.m2345h0(c10548x, new C10548x(C10548x.m17061c(0.5f, j10)));
        float f9 = 2;
        float f10 = this.f41478c;
        float f11 = this.f41479d;
        AbstractC10303E.m16457k(c10740b, C2792A.m5117w(m2345h0, AbstractC10102f.m16042I(f10 / f9, f11 / f9), this.f41480e * 0.78f, 8), 0L, 0L, 0.0f, null, null, 126);
        if (this.f41476a.f42837g) {
            AbstractC10303E.m16457k(c10740b, C2792A.m5118y(AbstractC1148q.m2345h0(new C10548x(j9), new C10548x(C10548x.m17061c(0.62f, j10))), f11 * 0.5f, f11, 8), 0L, 0L, 0.0f, null, null, 126);
        }
        int i8 = (int) ((f10 * f11) / 260.0f);
        if (i8 > 3200) {
            i8 = 3200;
        }
        for (int i9 = 0; i9 < i8; i9++) {
            C1747s c1747s = this.f41477b;
            if (c1747s.m3827a() < 0.5f) {
                j8 = C10548x.f44717e;
                f8 = 0.055f;
            } else {
                j8 = C10548x.f44714b;
                f8 = 0.09f;
            }
            AbstractC10303E.m16458l(c10740b, C10548x.m17061c(f8, j8), AbstractC10102f.m16042I(c1747s.m3827a() * f10, c1747s.m3827a() * f11), AbstractC10102f.m16043J(1.6f, 1.6f), 0.0f, null, 0, 120);
        }
    }

    /* renamed from: d */
    public final void m15971d(C10740b c10740b) {
        C10740b c10740b2;
        float f8;
        float f9;
        long m16913w;
        boolean z8 = this.f41483h;
        float f10 = this.f41479d;
        if (z8) {
            c10740b2 = c10740b;
            m15975j(c10740b2, 40, 0.45f * f10);
        } else {
            c10740b2 = c10740b;
        }
        C1747s c1747s = this.f41477b;
        float m3829c = c1747s.m3829c(0.5f, 0.62f) * f10;
        float m3829c2 = c1747s.m3829c(0.3f, 0.7f);
        float f11 = this.f41478c;
        float f12 = m3829c2 * f11;
        float m3829c3 = c1747s.m3829c(0.12f, 0.18f);
        float f13 = this.f41480e;
        float f14 = m3829c3 * f13;
        long m16042I = AbstractC10102f.m16042I(f12, m3829c - (c1747s.m3829c(0.1f, 0.7f) * f14));
        if (this.f41481f) {
            f8 = m3829c;
            m16913w = m15965a(this, 0.0f, 0.0f, 0.6f);
            f9 = f12;
        } else {
            f8 = m3829c;
            f9 = f12;
            m16913w = AbstractC10513V.m16913w(this.f41490o, this.f41489n, 0.3f);
        }
        float f15 = f8;
        float f16 = f9;
        m15969b(c10740b2, m16042I, f14, this.f41488m, m16913w, c1747s.m3827a() < 0.4f ? 3 : 0);
        long j8 = this.f41485j;
        long j9 = this.f41487l;
        float f17 = f10 - f15;
        AbstractC10303E.m16457k(c10740b, C2792A.m5118y(AbstractC1148q.m2345h0(new C10548x(AbstractC10513V.m16913w(j8, j9, 0.35f)), new C10548x(j9)), f15, f10, 8), AbstractC10102f.m16042I(0.0f, f15), AbstractC10102f.m16043J(f11, f17), 0.0f, null, null, 120);
        for (int i8 = 0; i8 < 11; i8++) {
            float f18 = i8 / 10.0f;
            float f19 = (((f18 * f18 * 0.9f) + 0.03f) * f17) + f15;
            float m3829c4 = c1747s.m3829c(0.7f, 1.1f) * (1.05f - (0.55f * f18)) * f14;
            c10740b.mo2897Q(C10548x.m17061c(0.75f - (f18 * 0.5f), this.f41488m), AbstractC10102f.m16042I(f16 - m3829c4, f19), AbstractC10102f.m16042I(f16 + m3829c4, f19), AbstractC10303E.m16461o(f18, 0.012f, 0.005f, f13), (r19 & 16) != 0 ? 0 : 1);
        }
        float m3829c5 = (f16 < f11 * 0.5f ? c1747s.m3829c(0.62f, 0.9f) : c1747s.m3829c(0.1f, 0.38f)) * f11;
        float m3829c6 = c1747s.m3829c(0.16f, 0.3f) * f11;
        C10535k m16899i = AbstractC10513V.m16899i();
        float f20 = m3829c6 / 2;
        m16899i.m17046d(m3829c5 - f20, f15);
        m16899i.m17045c(m3829c5 - (0.2f * m3829c6), f15 - (f10 * 0.05f));
        m16899i.m17045c((0.05f * m3829c6) + m3829c5, f15 - (0.025f * f10));
        m16899i.m17045c((m3829c6 * 0.25f) + m3829c5, f15 - (f10 * 0.07f));
        m16899i.m17045c(m3829c5 + f20, f15);
        m16899i.m17043a();
        AbstractC10303E.m16456j(c10740b, m16899i, this.f41487l, null, 60);
    }

    /* renamed from: e */
    public final void m15972e(C10740b c10740b) {
        C1747s c1747s;
        float f8;
        float f9;
        float f10;
        C6491A c6491a;
        long j8;
        float f11;
        float m3827a;
        long j9;
        long m17061c;
        long j10;
        long j11;
        float f12;
        int i8 = 0;
        AbstractC10303E.m16457k(c10740b, C2792A.m5118y(AbstractC1148q.m2345h0(new C10548x(this.f41484i), new C10548x(m15965a(this, 8.0f, 0.9f, 0.14f))), 0.0f, 0.0f, 14), 0L, 0L, 0.0f, null, null, 126);
        int i9 = 0;
        while (true) {
            c1747s = this.f41477b;
            f8 = this.f41478c;
            f9 = this.f41479d;
            f10 = this.f41480e;
            if (i9 >= 2) {
                break;
            }
            long m16042I = AbstractC10102f.m16042I(c1747s.m3827a() * f8, c1747s.m3827a() * f9);
            float f13 = f10 * 0.5f;
            c10740b.mo2894J(C2792A.m5117w(AbstractC1148q.m2345h0(new C10548x(C10548x.m17061c(0.2f, i9 == 0 ? this.f41489n : this.f41490o)), new C10548x(C10548x.f44720h)), m16042I, f13, 8), f13, m16042I);
            i9++;
        }
        m15975j(c10740b, 90, f9);
        long m16042I2 = AbstractC10102f.m16042I(c1747s.m3829c(0.36f, 0.64f) * f8, c1747s.m3829c(0.4f, 0.56f) * f9);
        float m3829c = c1747s.m3829c(0.19f, 0.27f) * f10;
        float m3829c2 = c1747s.m3829c(-28.0f, 28.0f);
        C10740b c10740b2 = c10740b;
        long j12 = m16042I2;
        m15966f(c10740b2, m3829c2, j12, this, m3829c, false);
        float f14 = m3829c;
        long j13 = this.f41488m;
        C10548x c10548x = new C10548x(j13);
        long j14 = j13;
        C10548x c10548x2 = new C10548x(m15965a(this, 0.0f, 0.8f, 0.5f));
        long j15 = this.f41487l;
        c10740b2.mo2894J(new C10505M(AbstractC1148q.m2345h0(c10548x, c10548x2, new C10548x(j15)), null, AbstractC10102f.m16042I(C10333c.m16533f(j12) - f14, C10333c.m16534g(j12) - f14), AbstractC10102f.m16042I((0.8f * f14) + C10333c.m16533f(j12), C10333c.m16534g(j12) + f14)), f14, j12);
        C10535k m16899i = AbstractC10513V.m16899i();
        float m16533f = C10333c.m16533f(j12) - f14;
        float m16534g = C10333c.m16534g(j12) - f14;
        float m16533f2 = C10333c.m16533f(j12) + f14;
        float m16534g2 = C10333c.m16534g(j12) + f14;
        if (m16899i.f44699b == null) {
            m16899i.f44699b = new RectF();
        }
        RectF rectF = m16899i.f44699b;
        AbstractC5444k.m9025e(rectF);
        rectF.set(m16533f, m16534g, m16533f2, m16534g2);
        RectF rectF2 = m16899i.f44699b;
        AbstractC5444k.m9025e(rectF2);
        m16899i.f44698a.addOval(rectF2, AbstractC10513V.m16903m(1));
        C6491A c6491a2 = c10740b2.f45701n;
        long m11270B = c6491a2.m11270B();
        c6491a2.m11306w().mo17011m();
        try {
            ((C6491A) ((C0307x) c6491a2.f26214n).f990n).m11306w().mo17001c(m16899i);
            while (i8 < 5) {
                try {
                    f11 = 2.0f * f14;
                    m3827a = (c1747s.m3827a() * f11) + (C10333c.m16534g(j12) - f14);
                    j9 = j15;
                    m17061c = C10548x.m17061c(0.1f, i8 % 2 == 0 ? j9 : j14);
                    j10 = j12;
                    j8 = m11270B;
                    c6491a = c6491a2;
                    j11 = j14;
                    f12 = f14;
                } catch (Throwable th) {
                    th = th;
                    c6491a = c6491a2;
                    j8 = m11270B;
                }
                try {
                    AbstractC10303E.m16458l(c10740b2, m17061c, AbstractC10102f.m16042I(C10333c.m16533f(j12) - f14, m3827a), AbstractC10102f.m16043J(f11, c1747s.m3829c(0.06f, 0.2f) * f14), 0.0f, null, 0, 120);
                    i8++;
                    c10740b2 = c10740b;
                    m11270B = j8;
                    c6491a2 = c6491a;
                    f14 = f12;
                    j15 = j9;
                    j14 = j11;
                    j12 = j10;
                } catch (Throwable th2) {
                    th = th2;
                    AbstractC10303E.m16438B(c6491a, j8);
                    throw th;
                }
            }
            long j16 = j12;
            float f15 = f14;
            AbstractC10303E.m16438B(c6491a2, m11270B);
            m15966f(c10740b, m3829c2, j16, this, f15, true);
            AbstractC10303E.m16451e(c10740b, this.f41488m, f10 * 0.026f, AbstractC10102f.m16042I((c1747s.m3829c(1.2f, 1.7f) * f15 * (c1747s.m3827a() < 0.5f ? 1 : -1)) + C10333c.m16533f(j16), C10333c.m16534g(j16) - (c1747s.m3829c(0.6f, 1.2f) * f15)), null, 120);
        } catch (Throwable th3) {
            th = th3;
            c6491a = c6491a2;
            j8 = m11270B;
        }
    }

    /* renamed from: g */
    public final void m15973g(C10740b c10740b, float f8, float f9, long j8, int i8) {
        float f10;
        float f11;
        C10535k m16899i = AbstractC10513V.m16899i();
        float f12 = this.f41479d;
        m16899i.m17046d(0.0f, f12);
        C1747s c1747s = this.f41477b;
        m16899i.m17045c(0.0f, f8 - (c1747s.m3827a() * f9));
        float f13 = this.f41478c;
        int i9 = 1;
        if (1 <= i8) {
            while (true) {
                float f14 = (i9 * f13) / i8;
                if (i9 % 2 == 0) {
                    f10 = 0.05f;
                    f11 = 0.5f;
                } else {
                    f10 = 0.45f;
                    f11 = 1.0f;
                }
                m16899i.m17045c(f14, f8 - (c1747s.m3829c(f10, f11) * f9));
                if (i9 == i8) {
                    break;
                } else {
                    i9++;
                }
            }
        }
        m16899i.m17045c(f13, f12);
        m16899i.m17043a();
        AbstractC10303E.m16456j(c10740b, m16899i, j8, null, 60);
    }

    /* renamed from: i */
    public final void m15974i(C10740b c10740b) {
        float f8;
        float f9 = this.f41479d;
        m15975j(c10740b, 30, f9 * 0.45f);
        C1747s c1747s = this.f41477b;
        float m3829c = c1747s.m3829c(0.25f, 0.75f);
        float f10 = this.f41478c;
        long m16042I = AbstractC10102f.m16042I(m3829c * f10, c1747s.m3829c(0.2f, 0.34f) * f9);
        float m3829c2 = c1747s.m3829c(0.08f, 0.13f);
        float f11 = this.f41480e;
        m15969b(c10740b, m16042I, m3829c2 * f11, this.f41488m, m15965a(this, 0.0f, 0.2f, 0.75f), 0);
        float f12 = 0.94f * f9;
        long j8 = this.f41485j;
        long j9 = this.f41487l;
        float f13 = 0.5f;
        long m16913w = AbstractC10513V.m16913w(j8, j9, 0.5f);
        float f14 = -f10;
        float f15 = f14 * 0.03f;
        while (f15 < f10) {
            float m3829c3 = c1747s.m3829c(0.07f, 0.15f) * f10;
            float m3829c4 = c1747s.m3829c(0.26f, f13) * f9;
            long j10 = m16913w;
            AbstractC10303E.m16458l(c10740b, j10, AbstractC10102f.m16042I(f15, f12 - m3829c4), AbstractC10102f.m16043J(m3829c3 + 1.0f, m3829c4), 0.0f, null, 0, 120);
            f15 += m3829c3;
            f13 = 0.5f;
            c1747s = c1747s;
            f10 = f10;
            m16913w = j10;
        }
        C1747s c1747s2 = c1747s;
        float f16 = f10;
        float f17 = 0.2f;
        float f18 = 0.08f;
        float f19 = f14 * 0.02f;
        float f20 = 0.0085f * f11;
        while (true) {
            long j11 = this.f41489n;
            if (f19 >= f16) {
                AbstractC10303E.m16457k(c10740b, C2792A.m5118y(AbstractC1148q.m2345h0(new C10548x(j9), new C10548x(AbstractC10513V.m16913w(j9, j11, 0.22f))), f12, f9, 8), AbstractC10102f.m16042I(0.0f, f12), AbstractC10102f.m16043J(f16, f9 - f12), 0.0f, null, null, 120);
                return;
            }
            float m3829c5 = c1747s2.m3829c(0.09f, f17) * f16;
            float m3829c6 = c1747s2.m3829c(0.12f, 0.36f) * f9;
            float f21 = f12 - m3829c6;
            float f22 = f19;
            long j12 = j11;
            AbstractC10303E.m16458l(c10740b, this.f41487l, AbstractC10102f.m16042I(f19, f21), AbstractC10102f.m16043J(m3829c5 + 1.0f, m3829c6), 0.0f, null, 0, 120);
            if (c1747s2.m3827a() < 0.4f) {
                float f23 = (m3829c5 * 0.5f) + f22;
                c10740b.mo2897Q(this.f41487l, AbstractC10102f.m16042I(f23, f21), AbstractC10102f.m16042I(f23, f21 - (c1747s2.m3829c(0.03f, f18) * f9)), f11 * 0.004f, (r19 & 16) != 0 ? 0 : 0);
            }
            if (c1747s2.m3827a() >= 0.6f) {
                j12 = this.f41490o;
            }
            float f24 = f20 * 2.0f;
            for (float f25 = f21 + f24; f25 < f12 - f24; f25 += 2.9f * f20) {
                float f26 = (1.6f * f20) + f22;
                while (f26 < (f22 + m3829c5) - f24) {
                    if (c1747s2.m3827a() < 0.36f) {
                        f8 = f26;
                        AbstractC10303E.m16458l(c10740b, C10548x.m17061c((c1747s2.m3827a() * 0.45f) + 0.55f, j12), AbstractC10102f.m16042I(f26, f25), AbstractC10102f.m16043J(f20, f20 * 1.4f), 0.0f, null, 0, 120);
                    } else {
                        f8 = f26;
                    }
                    f26 = (2.3f * f20) + f8;
                }
            }
            f19 = (c1747s2.m3829c(0.0f, 0.015f) * f16) + m3829c5 + f22;
            f17 = 0.2f;
            f18 = 0.08f;
        }
    }

    /* renamed from: j */
    public final void m15975j(InterfaceC10742d interfaceC10742d, int i8, float f8) {
        C1747s c1747s;
        long j8;
        float f9;
        float f10;
        int i9 = 0;
        while (true) {
            c1747s = this.f41477b;
            j8 = this.f41488m;
            f9 = this.f41478c;
            f10 = this.f41480e;
            if (i9 >= i8) {
                break;
            }
            AbstractC10303E.m16451e(interfaceC10742d, C10548x.m17061c((c1747s.m3827a() * 0.7f) + 0.2f, j8), ((c1747s.m3827a() * 0.003f) + 0.0016f) * f10, AbstractC10102f.m16042I(c1747s.m3827a() * f9, c1747s.m3827a() * f8), null, 120);
            i9++;
        }
        for (int i10 = 0; i10 < 2; i10++) {
            long m16042I = AbstractC10102f.m16042I(c1747s.m3827a() * f9, c1747s.m3827a() * f8 * 0.8f);
            float f11 = 0.022f * f10;
            float f12 = f10 * 0.003f;
            interfaceC10742d.mo2897Q(C10548x.m17061c(0.8f, j8), AbstractC10102f.m16042I(C10333c.m16533f(m16042I) - f11, C10333c.m16534g(m16042I)), AbstractC10102f.m16042I(C10333c.m16533f(m16042I) + f11, C10333c.m16534g(m16042I)), f12, (r19 & 16) != 0 ? 0 : 0);
            interfaceC10742d.mo2897Q(C10548x.m17061c(0.8f, j8), AbstractC10102f.m16042I(C10333c.m16533f(m16042I), C10333c.m16534g(m16042I) - f11), AbstractC10102f.m16042I(C10333c.m16533f(m16042I), C10333c.m16534g(m16042I) + f11), f12, (r19 & 16) != 0 ? 0 : 0);
        }
    }
}
