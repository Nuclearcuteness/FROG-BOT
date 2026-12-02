package p415w;

import p000A.C0005f;
import p000A.C0006g;
import p000A.C0013n;
import p035E.C0667Y;
import p043F.C0972k;
import p062H0.AbstractC1382g;
import p062H0.AbstractC1383g0;
import p062H0.AbstractC1398o;
import p062H0.InterfaceC1402q;
import p062H0.InterfaceC1409t0;
import p121O0.AbstractC3222j;
import p121O0.AbstractC3234v;
import p121O0.C3213a;
import p121O0.C3223k;
import p121O0.C3231s;
import p121O0.C3235w;
import p195W6.AbstractC5444k;
import p195W6.C5457x;
import p249c7.InterfaceC6566e;
import p290h4.C7572c;
import p293h7.AbstractC7635F;
import p342n0.C10263v;
import p342n0.EnumC10262u;
import p342n0.InterfaceC10244c;
import p342n0.InterfaceC10258q;

/* renamed from: w.O */
/* loaded from: classes.dex */
public final class C11645O extends AbstractC1398o implements InterfaceC10244c, InterfaceC1409t0, InterfaceC1402q, InterfaceC10258q {

    /* renamed from: B */
    public EnumC10262u f49345B;

    /* renamed from: C */
    public final C11642L f49346C;

    /* renamed from: D */
    public final C11646P f49347D;

    /* renamed from: E */
    public final C11647Q f49348E;

    public C11645O(C0013n c0013n) {
        C11642L c11642l = new C11642L();
        c11642l.f49338z = c0013n;
        m3093y0(c11642l);
        this.f49346C = c11642l;
        C11646P c11646p = new C11646P();
        m3093y0(c11646p);
        this.f49347D = c11646p;
        C11647Q c11647q = new C11647Q();
        m3093y0(c11647q);
        this.f49348E = c11647q;
        m3093y0(new C10263v());
    }

    @Override // p342n0.InterfaceC10244c
    /* renamed from: A */
    public final void mo2992A(EnumC10262u enumC10262u) {
        C11648S m18882y0;
        if (AbstractC5444k.m9023c(this.f49345B, enumC10262u)) {
            return;
        }
        boolean m16368b = enumC10262u.m16368b();
        C0667Y c0667y = null;
        if (m16368b) {
            AbstractC7635F.m13243x(m13357m0(), null, null, new C11644N(this, null), 3);
        }
        if (this.f31637y) {
            AbstractC1382g.m3011l(this);
        }
        C11642L c11642l = this.f49346C;
        C0013n c0013n = c11642l.f49338z;
        if (c0013n != null) {
            if (m16368b) {
                C0005f c0005f = c11642l.f49337A;
                if (c0005f != null) {
                    c11642l.m18880y0(c0013n, new C0006g(c0005f));
                    c11642l.f49337A = null;
                }
                C0005f c0005f2 = new C0005f();
                c11642l.m18880y0(c0013n, c0005f2);
                c11642l.f49337A = c0005f2;
            } else {
                C0005f c0005f3 = c11642l.f49337A;
                if (c0005f3 != null) {
                    c11642l.m18880y0(c0013n, new C0006g(c0005f3));
                    c11642l.f49337A = null;
                }
            }
        }
        C11647Q c11647q = this.f49348E;
        if (m16368b != c11647q.f49353z) {
            if (m16368b) {
                AbstractC1383g0 abstractC1383g0 = c11647q.f49352A;
                if (abstractC1383g0 != null && abstractC1383g0.mo2825K0().f31637y && (m18882y0 = c11647q.m18882y0()) != null) {
                    m18882y0.m18883y0(c11647q.f49352A);
                }
            } else {
                C11648S m18882y02 = c11647q.m18882y0();
                if (m18882y02 != null) {
                    m18882y02.m18883y0(null);
                }
            }
            c11647q.f49353z = m16368b;
        }
        C11646P c11646p = this.f49347D;
        if (m16368b) {
            c11646p.getClass();
            C5457x c5457x = new C5457x();
            AbstractC1382g.m3013n(c11646p, new C0972k(c5457x, 9, c11646p));
            C0667Y c0667y2 = (C0667Y) c5457x.f22113m;
            if (c0667y2 != null) {
                c0667y2.m1537a();
                c0667y = c0667y2;
            }
            c11646p.f49350z = c0667y;
        } else {
            C0667Y c0667y3 = c11646p.f49350z;
            if (c0667y3 != null) {
                c0667y3.m1538b();
            }
            c11646p.f49350z = null;
        }
        c11646p.f49349A = m16368b;
        this.f49345B = enumC10262u;
    }

    /* renamed from: B0 */
    public final void m18881B0(C0013n c0013n) {
        C0005f c0005f;
        C11642L c11642l = this.f49346C;
        if (AbstractC5444k.m9023c(c11642l.f49338z, c0013n)) {
            return;
        }
        C0013n c0013n2 = c11642l.f49338z;
        if (c0013n2 != null && (c0005f = c11642l.f49337A) != null) {
            c0013n2.m8c(new C0006g(c0005f));
        }
        c11642l.f49337A = null;
        c11642l.f49338z = c0013n;
    }

    @Override // p062H0.InterfaceC1402q
    /* renamed from: K */
    public final void mo876K(AbstractC1383g0 abstractC1383g0) {
        this.f49348E.mo876K(abstractC1383g0);
    }

    @Override // p062H0.InterfaceC1409t0
    /* renamed from: Y */
    public final /* synthetic */ boolean mo1546Y() {
        return false;
    }

    @Override // p062H0.InterfaceC1409t0
    /* renamed from: a0 */
    public final /* synthetic */ boolean mo1547a0() {
        return false;
    }

    @Override // p062H0.InterfaceC1409t0
    /* renamed from: i */
    public final void mo1548i(C3223k c3223k) {
        EnumC10262u enumC10262u = this.f49345B;
        boolean z8 = false;
        if (enumC10262u != null && enumC10262u.m16368b()) {
            z8 = true;
        }
        InterfaceC6566e[] interfaceC6566eArr = AbstractC3234v.f11684a;
        C3235w c3235w = C3231s.f11666k;
        InterfaceC6566e interfaceC6566e = AbstractC3234v.f11684a[4];
        c3235w.m5642a(c3223k, Boolean.valueOf(z8));
        c3223k.m5610h(AbstractC3222j.f11616u, new C3213a(null, new C7572c(5, this)));
    }

    @Override // p295i0.AbstractC7737p
    /* renamed from: n0 */
    public final boolean mo881n0() {
        return false;
    }
}
