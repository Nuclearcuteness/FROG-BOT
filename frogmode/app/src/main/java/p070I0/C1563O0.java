package p070I0;

import android.graphics.Outline;
import android.os.Build;
import p181V1.AbstractC4881d;
import p195W6.AbstractC5444k;
import p316k1.AbstractC8970b;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p350o0.AbstractC10331a;
import p350o0.C10333c;
import p350o0.C10334d;
import p350o0.C10335e;
import p350o0.C10336f;
import p359p0.AbstractC10510S;
import p359p0.AbstractC10513V;
import p359p0.C10507O;
import p359p0.C10508P;
import p359p0.C10509Q;
import p359p0.C10535k;
import p359p0.InterfaceC10511T;
import p359p0.InterfaceC10545u;

/* renamed from: I0.O0 */
/* loaded from: classes3.dex */
public final class C1563O0 {

    /* renamed from: a */
    public boolean f5505a = true;

    /* renamed from: b */
    public final Outline f5506b;

    /* renamed from: c */
    public AbstractC10510S f5507c;

    /* renamed from: d */
    public C10535k f5508d;

    /* renamed from: e */
    public InterfaceC10511T f5509e;

    /* renamed from: f */
    public boolean f5510f;

    /* renamed from: g */
    public boolean f5511g;

    /* renamed from: h */
    public InterfaceC10511T f5512h;

    /* renamed from: i */
    public C10335e f5513i;

    /* renamed from: j */
    public float f5514j;

    /* renamed from: k */
    public long f5515k;

    /* renamed from: l */
    public long f5516l;

    /* renamed from: m */
    public boolean f5517m;

    public C1563O0() {
        Outline outline = new Outline();
        outline.setAlpha(1.0f);
        this.f5506b = outline;
        this.f5515k = 0L;
        this.f5516l = 0L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0063, code lost:
    
        if (p350o0.AbstractC10331a.m16523b(r4.f44143e) == r2) goto L31;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m3396a(InterfaceC10545u interfaceC10545u) {
        m3403h();
        InterfaceC10511T interfaceC10511T = this.f5509e;
        if (interfaceC10511T != null) {
            interfaceC10545u.mo17001c(interfaceC10511T);
            return;
        }
        float f8 = this.f5514j;
        if (f8 <= 0.0f) {
            interfaceC10545u.mo17007i(C10333c.m16533f(this.f5515k), C10333c.m16534g(this.f5515k), C10333c.m16533f(this.f5515k) + C10336f.m16555e(this.f5516l), C10333c.m16534g(this.f5515k) + C10336f.m16552b(this.f5516l), 1);
            return;
        }
        InterfaceC10511T interfaceC10511T2 = this.f5512h;
        C10335e c10335e = this.f5513i;
        if (interfaceC10511T2 != null) {
            long j8 = this.f5515k;
            long j9 = this.f5516l;
            if (c10335e != null && AbstractC8970b.m15008I(c10335e)) {
                if (c10335e.f44139a == C10333c.m16533f(j8)) {
                    if (c10335e.f44140b == C10333c.m16534g(j8)) {
                        if (c10335e.f44141c == C10336f.m16555e(j9) + C10333c.m16533f(j8)) {
                            if (c10335e.f44142d == C10336f.m16552b(j9) + C10333c.m16534g(j8)) {
                            }
                        }
                    }
                }
            }
        }
        float m16533f = C10333c.m16533f(this.f5515k);
        float m16534g = C10333c.m16534g(this.f5515k);
        float m16555e = C10336f.m16555e(this.f5516l) + C10333c.m16533f(this.f5515k);
        float m16552b = C10336f.m16552b(this.f5516l) + C10333c.m16534g(this.f5515k);
        float f9 = this.f5514j;
        long m15017b = AbstractC8970b.m15017b(f9, f9);
        long m15017b2 = AbstractC8970b.m15017b(AbstractC10331a.m16523b(m15017b), AbstractC10331a.m16524c(m15017b));
        C10335e c10335e2 = new C10335e(m16533f, m16534g, m16555e, m16552b, m15017b2, m15017b2, m15017b2, m15017b2);
        if (interfaceC10511T2 == null) {
            interfaceC10511T2 = AbstractC10513V.m16899i();
        } else {
            ((C10535k) interfaceC10511T2).m17048f();
        }
        AbstractC10303E.m16450d(interfaceC10511T2, c10335e2);
        this.f5513i = c10335e2;
        this.f5512h = interfaceC10511T2;
        interfaceC10545u.mo17001c(interfaceC10511T2);
    }

    /* renamed from: b */
    public final Outline m3397b() {
        m3403h();
        if (this.f5517m && this.f5505a) {
            return this.f5506b;
        }
        return null;
    }

    /* renamed from: c */
    public final boolean m3398c() {
        return this.f5510f;
    }

    /* renamed from: d */
    public final InterfaceC10511T m3399d() {
        m3403h();
        return this.f5509e;
    }

    /* renamed from: e */
    public final boolean m3400e() {
        return !this.f5511g;
    }

    /* renamed from: f */
    public final boolean m3401f(long j8) {
        AbstractC10510S abstractC10510S;
        if (this.f5517m && (abstractC10510S = this.f5507c) != null) {
            return AbstractC4881d.m8076J(abstractC10510S, C10333c.m16533f(j8), C10333c.m16534g(j8));
        }
        return true;
    }

    /* renamed from: g */
    public final boolean m3402g(AbstractC10510S abstractC10510S, float f8, boolean z8, float f9, long j8) {
        this.f5506b.setAlpha(f8);
        boolean m9023c = AbstractC5444k.m9023c(this.f5507c, abstractC10510S);
        boolean z9 = !m9023c;
        if (!m9023c) {
            this.f5507c = abstractC10510S;
            this.f5510f = true;
        }
        this.f5516l = j8;
        boolean z10 = abstractC10510S != null && (z8 || f9 > 0.0f);
        if (this.f5517m != z10) {
            this.f5517m = z10;
            this.f5510f = true;
        }
        return z9;
    }

    /* renamed from: h */
    public final void m3403h() {
        if (this.f5510f) {
            this.f5515k = 0L;
            this.f5514j = 0.0f;
            this.f5509e = null;
            this.f5510f = false;
            this.f5511g = false;
            AbstractC10510S abstractC10510S = this.f5507c;
            Outline outline = this.f5506b;
            if (abstractC10510S == null || !this.f5517m || C10336f.m16555e(this.f5516l) <= 0.0f || C10336f.m16552b(this.f5516l) <= 0.0f) {
                outline.setEmpty();
                return;
            }
            this.f5505a = true;
            if (abstractC10510S instanceof C10508P) {
                C10334d c10334d = ((C10508P) abstractC10510S).f44623a;
                float f8 = c10334d.f44135a;
                float f9 = c10334d.f44136b;
                this.f5515k = AbstractC10102f.m16042I(f8, f9);
                this.f5516l = AbstractC10102f.m16043J(c10334d.m16543d(), c10334d.m16542c());
                outline.setRect(Math.round(f8), Math.round(f9), Math.round(c10334d.f44137c), Math.round(c10334d.f44138d));
                return;
            }
            if (!(abstractC10510S instanceof C10509Q)) {
                if (abstractC10510S instanceof C10507O) {
                    m3404i(((C10507O) abstractC10510S).f44622a);
                    return;
                }
                return;
            }
            C10335e c10335e = ((C10509Q) abstractC10510S).f44624a;
            float m16523b = AbstractC10331a.m16523b(c10335e.f44143e);
            float f10 = c10335e.f44139a;
            float f11 = c10335e.f44140b;
            this.f5515k = AbstractC10102f.m16042I(f10, f11);
            this.f5516l = AbstractC10102f.m16043J(c10335e.m16550b(), c10335e.m16549a());
            if (AbstractC8970b.m15008I(c10335e)) {
                this.f5506b.setRoundRect(Math.round(f10), Math.round(f11), Math.round(c10335e.f44141c), Math.round(c10335e.f44142d), m16523b);
                this.f5514j = m16523b;
                return;
            }
            C10535k c10535k = this.f5508d;
            if (c10535k == null) {
                c10535k = AbstractC10513V.m16899i();
                this.f5508d = c10535k;
            }
            c10535k.m17048f();
            AbstractC10303E.m16450d(c10535k, c10335e);
            m3404i(c10535k);
        }
    }

    /* renamed from: i */
    public final void m3404i(InterfaceC10511T interfaceC10511T) {
        int i8 = Build.VERSION.SDK_INT;
        Outline outline = this.f5506b;
        if (i8 <= 28 && !((C10535k) interfaceC10511T).f44698a.isConvex()) {
            this.f5505a = false;
            outline.setEmpty();
            this.f5511g = true;
        } else {
            if (!(interfaceC10511T instanceof C10535k)) {
                throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
            }
            outline.setConvexPath(((C10535k) interfaceC10511T).f44698a);
            this.f5511g = !outline.canClip();
        }
        this.f5509e = interfaceC10511T;
    }
}
