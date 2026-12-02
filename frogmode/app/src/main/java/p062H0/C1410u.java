package p062H0;

import p044F0.AbstractC1007U;
import p044F0.C1037n;
import p070I0.C1660z;
import p121O0.C3223k;
import p186V6.InterfaceC5042c;
import p206Y.C5707d;
import p222a.AbstractC5852a;
import p295i0.AbstractC7737p;
import p333m0.AbstractC10102f;
import p359p0.AbstractC10513V;
import p359p0.C10533i;
import p359p0.C10548x;
import p359p0.InterfaceC10545u;
import p385s0.C10849c;

/* renamed from: H0.u */
/* loaded from: classes.dex */
public final class C1410u extends AbstractC1383g0 {

    /* renamed from: Y */
    public static final C10533i f4920Y;

    /* renamed from: W */
    public final C1411u0 f4921W;

    /* renamed from: X */
    public C1408t f4922X;

    static {
        C10533i m16898h = AbstractC10513V.m16898h();
        m16898h.m17035e(C10548x.f44718f);
        m16898h.m17041k(1.0f);
        m16898h.m17042l(1);
        f4920Y = m16898h;
    }

    public C1410u(C1351G c1351g) {
        super(c1351g);
        C1411u0 c1411u0 = new C1411u0();
        c1411u0.f31628p = 0;
        this.f4921W = c1411u0;
        c1411u0.f31632t = this;
        this.f4922X = c1351g.f4667p != null ? new C1408t(this) : null;
    }

    @Override // p062H0.AbstractC1383g0
    /* renamed from: F0 */
    public final void mo2823F0() {
        if (this.f4922X == null) {
            this.f4922X = new C1408t(this);
        }
    }

    @Override // p062H0.AbstractC1383g0
    /* renamed from: I0 */
    public final AbstractC1365V mo2824I0() {
        return this.f4922X;
    }

    @Override // p062H0.AbstractC1383g0
    /* renamed from: K0 */
    public final AbstractC7737p mo2825K0() {
        return this.f4921W;
    }

    @Override // p044F0.InterfaceC0996I
    /* renamed from: O */
    public final int mo2097O(int i8) {
        return this.f4874x.m2878r().m5040E(i8);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    @Override // p062H0.AbstractC1383g0
    /* renamed from: P0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo3034P0(C1378e c1378e, long j8, C1406s c1406s, boolean z8, boolean z9) {
        boolean z10;
        boolean z11;
        InterfaceC1393l0 interfaceC1393l0;
        long j9 = j8;
        C1406s c1406s2 = c1406s;
        boolean z12 = false;
        C1351G c1351g = this.f4874x;
        switch (c1378e.f4821m) {
            case 1:
                z10 = true;
                break;
            default:
                C3223k m2875o = c1351g.m2875o();
                z10 = !(m2875o != null && m2875o.f11624o);
                break;
        }
        if (z10) {
            if (AbstractC10102f.m16062j0(j9) && ((interfaceC1393l0 = this.f4872P) == null || !this.f4858B || interfaceC1393l0.mo3083k(j9))) {
                z11 = z9;
                z12 = true;
            } else if (z8) {
                float m3023B0 = m3023B0(j9, m3029J0());
                if (!Float.isInfinite(m3023B0) && !Float.isNaN(m3023B0)) {
                    z12 = true;
                    z11 = false;
                }
            }
            if (z12) {
                return;
            }
            int i8 = c1406s2.f4917o;
            C5707d m2881u = c1351g.m2881u();
            int i9 = m2881u.f22632o;
            if (i9 > 0) {
                Object[] objArr = m2881u.f22630m;
                int i10 = i9 - 1;
                while (true) {
                    C1351G c1351g2 = (C1351G) objArr[i10];
                    if (c1351g2.m2846F()) {
                        switch (c1378e.f4821m) {
                            case 1:
                                c1351g2.m2883w(j9, c1406s2, z8, z11);
                                break;
                            default:
                                C1373b0 c1373b0 = c1351g2.f4651J;
                                ((AbstractC1383g0) c1373b0.f4809d).m3033O0(AbstractC1383g0.f4856V, ((AbstractC1383g0) c1373b0.f4809d).m3028H0(j9), c1406s2, true, z11);
                                c1406s2 = c1406s;
                                break;
                        }
                        long m3096a = c1406s2.m3096a();
                        if (AbstractC5852a.m9638A(m3096a) < 0.0f && AbstractC5852a.m9645H(m3096a)) {
                            if (c1406s2.f4919q) {
                                c1406s2.f4917o = c1406s2.f4918p - 1;
                            }
                        }
                    }
                    i10--;
                    if (i10 >= 0) {
                        j9 = j8;
                    }
                }
            }
            c1406s2.f4917o = i8;
            return;
        }
        z11 = z9;
        if (z12) {
        }
    }

    @Override // p044F0.InterfaceC0996I
    /* renamed from: U */
    public final int mo2098U(int i8) {
        return this.f4874x.m2878r().m5038C(i8);
    }

    @Override // p044F0.InterfaceC0996I
    /* renamed from: W */
    public final int mo2099W(int i8) {
        return this.f4874x.m2878r().m5039D(i8);
    }

    @Override // p062H0.AbstractC1383g0
    /* renamed from: W0 */
    public final void mo2826W0(InterfaceC10545u interfaceC10545u, C10849c c10849c) {
        C1351G c1351g = this.f4874x;
        InterfaceC1395m0 m2908a = AbstractC1354J.m2908a(c1351g);
        C5707d m2881u = c1351g.m2881u();
        int i8 = m2881u.f22632o;
        if (i8 > 0) {
            Object[] objArr = m2881u.f22630m;
            int i9 = 0;
            do {
                C1351G c1351g2 = (C1351G) objArr[i9];
                if (c1351g2.m2846F()) {
                    c1351g2.m2870j(interfaceC10545u, c10849c);
                }
                i9++;
            } while (i9 < i8);
        }
        if (((C1660z) m2908a).getShowLayoutBounds()) {
            m3025D0(interfaceC10545u, f4920Y);
        }
    }

    @Override // p044F0.InterfaceC0996I
    /* renamed from: d */
    public final AbstractC1007U mo2100d(long j8) {
        m2122m0(j8);
        C1351G c1351g = this.f4874x;
        C5707d m2882v = c1351g.m2882v();
        int i8 = m2882v.f22632o;
        if (i8 > 0) {
            Object[] objArr = m2882v.f22630m;
            int i9 = 0;
            do {
                ((C1351G) objArr[i9]).f4652K.f4757r.f4733w = 3;
                i9++;
            } while (i9 < i8);
        }
        m3043Z0(c1351g.f4644C.mo469i(this, c1351g.m2873m(), j8));
        m3039U0();
        return this;
    }

    @Override // p044F0.InterfaceC0996I
    /* renamed from: e */
    public final int mo2101e(int i8) {
        return this.f4874x.m2878r().m5037B(i8);
    }

    @Override // p044F0.AbstractC1007U
    /* renamed from: e0 */
    public final void mo2119e0(long j8, float f8, InterfaceC5042c interfaceC5042c) {
        m3041X0(j8, f8, interfaceC5042c, null);
        if (this.f4768s) {
            return;
        }
        m3040V0();
        this.f4874x.f4652K.f4757r.m2929s0();
    }

    @Override // p062H0.AbstractC1383g0, p044F0.AbstractC1007U
    /* renamed from: g0 */
    public final void mo2120g0(long j8, float f8, C10849c c10849c) {
        m3041X0(j8, f8, null, c10849c);
        if (this.f4768s) {
            return;
        }
        m3040V0();
        this.f4874x.f4652K.f4757r.m2929s0();
    }

    @Override // p062H0.AbstractC1364U
    /* renamed from: n0 */
    public final int mo2829n0(C1037n c1037n) {
        C1408t c1408t = this.f4922X;
        if (c1408t != null) {
            return c1408t.mo2829n0(c1037n);
        }
        C1358N c1358n = this.f4874x.f4652K.f4757r;
        boolean z8 = c1358n.f4734x;
        C1352H c1352h = c1358n.f4714G;
        if (!z8) {
            C1360P c1360p = c1358n.f4727T;
            if (c1360p.f4742c == 1) {
                c1352h.f4796f = true;
                if (c1352h.f4792b) {
                    c1360p.f4744e = true;
                    c1360p.f4745f = true;
                }
            } else {
                c1352h.f4797g = true;
            }
        }
        c1358n.mo2911k().f4769t = true;
        c1358n.mo2918q();
        c1358n.mo2911k().f4769t = false;
        Integer num = (Integer) c1352h.f4799i.get(c1037n);
        if (num != null) {
            return num.intValue();
        }
        return Integer.MIN_VALUE;
    }
}
