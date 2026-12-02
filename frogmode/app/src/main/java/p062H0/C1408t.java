package p062H0;

import p044F0.AbstractC1007U;
import p044F0.C1037n;
import p044F0.InterfaceC0997J;
import p095L.C2770w;
import p195W6.AbstractC5444k;
import p206Y.C5707d;

/* renamed from: H0.t */
/* loaded from: classes3.dex */
public final class C1408t extends AbstractC1365V {
    public C1408t(C1410u c1410u) {
        super(c1410u);
    }

    @Override // p044F0.InterfaceC0996I
    /* renamed from: O */
    public final int mo2097O(int i8) {
        C2770w m2878r = this.f4776x.f4874x.m2878r();
        InterfaceC0997J m5059s = m2878r.m5059s();
        C1351G c1351g = (C1351G) m2878r.f9798n;
        return m5059s.mo464d((AbstractC1383g0) c1351g.f4651J.f4809d, c1351g.m2872l(), i8);
    }

    @Override // p044F0.InterfaceC0996I
    /* renamed from: U */
    public final int mo2098U(int i8) {
        C2770w m2878r = this.f4776x.f4874x.m2878r();
        InterfaceC0997J m5059s = m2878r.m5059s();
        C1351G c1351g = (C1351G) m2878r.f9798n;
        return m5059s.mo466f((AbstractC1383g0) c1351g.f4651J.f4809d, c1351g.m2872l(), i8);
    }

    @Override // p044F0.InterfaceC0996I
    /* renamed from: W */
    public final int mo2099W(int i8) {
        C2770w m2878r = this.f4776x.f4874x.m2878r();
        InterfaceC0997J m5059s = m2878r.m5059s();
        C1351G c1351g = (C1351G) m2878r.f9798n;
        return m5059s.mo468h((AbstractC1383g0) c1351g.f4651J.f4809d, c1351g.m2872l(), i8);
    }

    @Override // p044F0.InterfaceC0996I
    /* renamed from: d */
    public final AbstractC1007U mo2100d(long j8) {
        m2122m0(j8);
        AbstractC1383g0 abstractC1383g0 = this.f4776x;
        C5707d m2882v = abstractC1383g0.f4874x.m2882v();
        int i8 = m2882v.f22632o;
        if (i8 > 0) {
            Object[] objArr = m2882v.f22630m;
            int i9 = 0;
            do {
                C1357M c1357m = ((C1351G) objArr[i9]).f4652K.f4758s;
                AbstractC5444k.m9025e(c1357m);
                c1357m.f4702u = 3;
                i9++;
            } while (i9 < i8);
        }
        C1351G c1351g = abstractC1383g0.f4874x;
        AbstractC1365V.m2951y0(this, c1351g.f4644C.mo469i(this, c1351g.m2872l(), j8));
        return this;
    }

    @Override // p044F0.InterfaceC0996I
    /* renamed from: e */
    public final int mo2101e(int i8) {
        C2770w m2878r = this.f4776x.f4874x.m2878r();
        InterfaceC0997J m5059s = m2878r.m5059s();
        C1351G c1351g = (C1351G) m2878r.f9798n;
        return m5059s.mo461a((AbstractC1383g0) c1351g.f4651J.f4809d, c1351g.m2872l(), i8);
    }

    @Override // p062H0.AbstractC1364U
    /* renamed from: n0 */
    public final int mo2829n0(C1037n c1037n) {
        C1357M c1357m = this.f4776x.f4874x.f4652K.f4758s;
        AbstractC5444k.m9025e(c1357m);
        boolean z8 = c1357m.f4703v;
        C1361Q c1361q = c1357m.f4691D;
        if (!z8) {
            C1360P c1360p = c1357m.f4698K;
            if (c1360p.f4742c == 2) {
                c1361q.f4796f = true;
                if (c1361q.f4792b) {
                    c1360p.f4747h = true;
                    c1360p.f4748i = true;
                }
            } else {
                c1361q.f4797g = true;
            }
        }
        C1408t c1408t = c1357m.mo2911k().f4922X;
        if (c1408t != null) {
            c1408t.f4769t = true;
        }
        c1357m.mo2918q();
        C1408t c1408t2 = c1357m.mo2911k().f4922X;
        if (c1408t2 != null) {
            c1408t2.f4769t = false;
        }
        Integer num = (Integer) c1361q.f4799i.get(c1037n);
        int intValue = num != null ? num.intValue() : Integer.MIN_VALUE;
        this.f4775C.put(c1037n, Integer.valueOf(intValue));
        return intValue;
    }

    @Override // p062H0.AbstractC1365V
    /* renamed from: z0 */
    public final void mo2954z0() {
        C1357M c1357m = this.f4776x.f4874x.f4652K.f4758s;
        AbstractC5444k.m9025e(c1357m);
        c1357m.m2921r0();
    }
}
