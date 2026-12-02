package p415w;

import p017C.C0417q;
import p041E6.C0907f;
import p062H0.AbstractC1382g;
import p062H0.C1353I;
import p062H0.InterfaceC1387i0;
import p062H0.InterfaceC1400p;
import p195W6.AbstractC5444k;
import p195W6.C5457x;
import p244c1.EnumC6458m;
import p295i0.AbstractC7737p;
import p316k1.AbstractC8970b;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p350o0.AbstractC10331a;
import p350o0.C10334d;
import p350o0.C10335e;
import p350o0.C10336f;
import p359p0.AbstractC10510S;
import p359p0.AbstractC10513V;
import p359p0.AbstractC10543s;
import p359p0.C10507O;
import p359p0.C10508P;
import p359p0.C10509Q;
import p359p0.C10535k;
import p359p0.C10548x;
import p359p0.InterfaceC10521b0;
import p377r0.C10740b;
import p377r0.C10745g;

/* renamed from: w.q */
/* loaded from: classes.dex */
public final class C11688q extends AbstractC7737p implements InterfaceC1400p, InterfaceC1387i0 {

    /* renamed from: A */
    public AbstractC10543s f49491A;

    /* renamed from: B */
    public float f49492B;

    /* renamed from: C */
    public InterfaceC10521b0 f49493C;

    /* renamed from: D */
    public long f49494D;

    /* renamed from: E */
    public EnumC6458m f49495E;

    /* renamed from: F */
    public AbstractC10510S f49496F;

    /* renamed from: G */
    public InterfaceC10521b0 f49497G;

    /* renamed from: z */
    public long f49498z;

    @Override // p062H0.InterfaceC1387i0
    /* renamed from: I */
    public final void mo875I() {
        this.f49494D = 9205357640488583168L;
        this.f49495E = null;
        this.f49496F = null;
        this.f49497G = null;
        AbstractC1382g.m3009j(this);
    }

    @Override // p062H0.InterfaceC1400p
    /* renamed from: d */
    public final void mo877d(C1353I c1353i) {
        C10535k c10535k;
        if (this.f49493C == AbstractC10513V.f44630a) {
            if (!C10548x.m17062d(this.f49498z, C10548x.f44721i)) {
                AbstractC10303E.m16458l(c1353i, this.f49498z, 0L, 0L, 0.0f, null, 0, 126);
            }
            AbstractC10543s abstractC10543s = this.f49491A;
            if (abstractC10543s != null) {
                AbstractC10303E.m16457k(c1353i, abstractC10543s, 0L, 0L, this.f49492B, null, null, 118);
            }
        } else {
            C5457x c5457x = new C5457x();
            C10740b c10740b = c1353i.f4678m;
            if (C10336f.m16551a(c10740b.f45701n.m11270B(), this.f49494D) && c1353i.getLayoutDirection() == this.f49495E && AbstractC5444k.m9023c(this.f49497G, this.f49493C)) {
                AbstractC10510S abstractC10510S = this.f49496F;
                AbstractC5444k.m9025e(abstractC10510S);
                c5457x.f22113m = abstractC10510S;
            } else {
                AbstractC1382g.m3013n(this, new C0417q(c5457x, this, c1353i, 7));
            }
            this.f49496F = (AbstractC10510S) c5457x.f22113m;
            this.f49494D = c10740b.f45701n.m11270B();
            this.f49495E = c1353i.getLayoutDirection();
            this.f49497G = this.f49493C;
            Object obj = c5457x.f22113m;
            AbstractC5444k.m9025e(obj);
            AbstractC10510S abstractC10510S2 = (AbstractC10510S) obj;
            if (!C10548x.m17062d(this.f49498z, C10548x.f44721i)) {
                AbstractC10513V.m16907q(c1353i, abstractC10510S2, this.f49498z);
            }
            AbstractC10543s abstractC10543s2 = this.f49491A;
            if (abstractC10543s2 != null) {
                float f8 = this.f49492B;
                C10745g c10745g = C10745g.f45705a;
                if (abstractC10510S2 instanceof C10508P) {
                    C10334d c10334d = ((C10508P) abstractC10510S2).f44623a;
                    c1353i.mo2893G(abstractC10543s2, AbstractC10102f.m16042I(c10334d.f44135a, c10334d.f44136b), AbstractC10102f.m16043J(c10334d.m16543d(), c10334d.m16542c()), f8, c10745g, null, 3);
                } else {
                    if (abstractC10510S2 instanceof C10509Q) {
                        C10509Q c10509q = (C10509Q) abstractC10510S2;
                        c10535k = c10509q.f44625b;
                        if (c10535k == null) {
                            C10335e c10335e = c10509q.f44624a;
                            float m16523b = AbstractC10331a.m16523b(c10335e.f44146h);
                            c1353i.m2904e(abstractC10543s2, AbstractC10102f.m16042I(c10335e.f44139a, c10335e.f44140b), AbstractC10102f.m16043J(c10335e.m16550b(), c10335e.m16549a()), AbstractC8970b.m15017b(m16523b, m16523b), f8, c10745g);
                        }
                    } else {
                        if (!(abstractC10510S2 instanceof C10507O)) {
                            throw new C0907f();
                        }
                        c10535k = ((C10507O) abstractC10510S2).f44622a;
                    }
                    c1353i.mo2901b0(c10535k, abstractC10543s2, f8, c10745g, 3);
                }
            }
        }
        c1353i.m2900a();
    }

    @Override // p062H0.InterfaceC1400p
    /* renamed from: e0 */
    public final /* synthetic */ void mo878e0() {
    }
}
