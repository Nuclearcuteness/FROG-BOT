package p003A2;

import java.util.ArrayList;
import p037E2.C0723e;
import p129P.AbstractC3489c;
import p172U1.AbstractC4706p0;
import p172U1.C4662M;
import p172U1.C4704o0;

/* renamed from: A2.i */
/* loaded from: classes3.dex */
public final class C0073i extends AbstractC0035D0 {

    /* renamed from: A */
    public final boolean f238A;

    /* renamed from: B */
    public final boolean f239B;

    /* renamed from: C */
    public final boolean f240C;

    /* renamed from: D */
    public final ArrayList f241D;

    /* renamed from: E */
    public final C4704o0 f242E;

    /* renamed from: F */
    public C0069g f243F;

    /* renamed from: G */
    public C0071h f244G;

    /* renamed from: H */
    public long f245H;

    /* renamed from: I */
    public long f246I;

    /* renamed from: x */
    public final long f247x;

    /* renamed from: y */
    public final long f248y;

    /* renamed from: z */
    public final boolean f249z;

    public C0073i(C0067f c0067f) {
        super(c0067f.f218a);
        this.f247x = c0067f.f219b;
        this.f248y = c0067f.f220c;
        this.f249z = c0067f.f221d;
        this.f238A = c0067f.f222e;
        this.f239B = c0067f.f223f;
        this.f240C = c0067f.f224g;
        this.f241D = new ArrayList();
        this.f242E = new C4704o0();
    }

    @Override // p003A2.AbstractC0035D0
    /* renamed from: E */
    public final void mo46E(AbstractC4706p0 abstractC4706p0) {
        if (this.f244G != null) {
            return;
        }
        m262H(abstractC4706p0);
    }

    /* renamed from: H */
    public final void m262H(AbstractC4706p0 abstractC4706p0) {
        long j8;
        long j9;
        long j10;
        C4704o0 c4704o0 = this.f242E;
        abstractC4706p0.m7796n(0, c4704o0);
        long j11 = c4704o0.f18441p;
        C0069g c0069g = this.f243F;
        ArrayList arrayList = this.f241D;
        long j12 = this.f248y;
        if (c0069g == null || arrayList.isEmpty() || this.f238A) {
            boolean z8 = this.f239B;
            j8 = this.f247x;
            if (z8) {
                long j13 = c4704o0.f18437l;
                j8 += j13;
                j9 = j13 + j12;
            } else {
                j9 = j12;
            }
            this.f245H = j11 + j8;
            this.f246I = j12 == Long.MIN_VALUE ? Long.MIN_VALUE : j11 + j9;
            int size = arrayList.size();
            for (int i8 = 0; i8 < size; i8++) {
                C0065e c0065e = (C0065e) arrayList.get(i8);
                long j14 = this.f245H;
                long j15 = this.f246I;
                c0065e.f171q = j14;
                c0065e.f172r = j15;
            }
            j10 = j9;
        } else {
            j8 = this.f245H - j11;
            j10 = j12 != Long.MIN_VALUE ? this.f246I - j11 : Long.MIN_VALUE;
        }
        try {
            C0069g c0069g2 = new C0069g(abstractC4706p0, j8, j10, this.f240C);
            this.f243F = c0069g2;
            m170p(c0069g2);
        } catch (C0071h e3) {
            this.f244G = e3;
            for (int i9 = 0; i9 < arrayList.size(); i9++) {
                ((C0065e) arrayList.get(i9)).f173s = this.f244G;
            }
        }
    }

    @Override // p003A2.AbstractC0057a
    /* renamed from: a */
    public final boolean mo50a(C4662M c4662m) {
        AbstractC0057a abstractC0057a = this.f76w;
        return abstractC0057a.mo63i().f18124e.equals(c4662m.f18124e) && abstractC0057a.mo50a(c4662m);
    }

    @Override // p003A2.AbstractC0057a
    /* renamed from: c */
    public final InterfaceC0037F mo51c(C0039H c0039h, C0723e c0723e, long j8) {
        C0065e c0065e = new C0065e(this.f76w.mo51c(c0039h, c0723e, j8), this.f249z, this.f245H, this.f246I);
        this.f241D.add(c0065e);
        return c0065e;
    }

    @Override // p003A2.AbstractC0081m, p003A2.AbstractC0057a
    /* renamed from: l */
    public final void mo162l() {
        C0071h c0071h = this.f244G;
        if (c0071h != null) {
            throw c0071h;
        }
        super.mo162l();
    }

    @Override // p003A2.AbstractC0057a
    /* renamed from: r */
    public final void mo52r(InterfaceC0037F interfaceC0037F) {
        ArrayList arrayList = this.f241D;
        AbstractC3489c.m6426F(arrayList.remove(interfaceC0037F));
        this.f76w.mo52r(((C0065e) interfaceC0037F).f167m);
        if (!arrayList.isEmpty() || this.f238A) {
            return;
        }
        C0069g c0069g = this.f243F;
        c0069g.getClass();
        m262H(c0069g.f377e);
    }

    @Override // p003A2.AbstractC0081m, p003A2.AbstractC0057a
    /* renamed from: t */
    public final void mo53t() {
        super.mo53t();
        this.f244G = null;
        this.f243F = null;
    }
}
