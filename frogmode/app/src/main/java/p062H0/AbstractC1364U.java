package p062H0;

import java.util.Map;
import p004A3.C0137k;
import p008B.AbstractC0203L;
import p044F0.AbstractC1007U;
import p044F0.C0994G;
import p044F0.C1037n;
import p044F0.InterfaceC0998K;
import p044F0.InterfaceC0999L;
import p044F0.InterfaceC1041r;
import p070I0.C1660z;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p384s.C10842v;

/* renamed from: H0.U */
/* loaded from: classes.dex */
public abstract class AbstractC1364U extends AbstractC1007U implements InterfaceC1369Z, InterfaceC0999L {

    /* renamed from: r */
    public boolean f4767r;

    /* renamed from: s */
    public boolean f4768s;

    /* renamed from: t */
    public boolean f4769t;

    /* renamed from: u */
    public final C0994G f4770u = new C0994G(0, this);

    /* renamed from: v */
    public C10842v f4771v;

    /* renamed from: w */
    public C10842v f4772w;

    /* renamed from: w0 */
    public static void m2941w0(AbstractC1383g0 abstractC1383g0) {
        C1352H c1352h;
        AbstractC1383g0 abstractC1383g02 = abstractC1383g0.f4875y;
        C1351G c1351g = abstractC1383g02 != null ? abstractC1383g02.f4874x : null;
        C1351G c1351g2 = abstractC1383g0.f4874x;
        if (!AbstractC5444k.m9023c(c1351g, c1351g2)) {
            c1351g2.f4652K.f4757r.f4714G.m2976g();
            return;
        }
        InterfaceC1372b mo2915o = c1351g2.f4652K.f4757r.mo2915o();
        if (mo2915o == null || (c1352h = ((C1358N) mo2915o).f4714G) == null) {
            return;
        }
        c1352h.m2976g();
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: F */
    public final int mo609F(long j8) {
        return Math.round(mo613V(j8));
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: H */
    public final /* synthetic */ float mo610H(long j8) {
        return AbstractC5147m.m8435f(j8, this);
    }

    @Override // p062H0.InterfaceC1369Z
    /* renamed from: I */
    public final void mo2909I(boolean z8) {
        this.f4767r = z8;
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: N */
    public final /* synthetic */ int mo611N(float f8) {
        return AbstractC5147m.m8433d(f8, this);
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: T */
    public final /* synthetic */ long mo612T(long j8) {
        return AbstractC5147m.m8438i(j8, this);
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: V */
    public final /* synthetic */ float mo613V(long j8) {
        return AbstractC5147m.m8437h(j8, this);
    }

    @Override // p044F0.AbstractC1007U
    /* renamed from: Y */
    public final int mo2115Y(C1037n c1037n) {
        int mo2829n0;
        if (mo2945r0() && (mo2829n0 = mo2829n0(c1037n)) != Integer.MIN_VALUE) {
            return mo2829n0 + ((int) (this.f3642q & 4294967295L));
        }
        return Integer.MIN_VALUE;
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: c0 */
    public final long mo616c0(float f8) {
        return AbstractC5147m.m8439j(mo624k0(f8), this);
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: i0 */
    public final float mo622i0(int i8) {
        return i8 / mo615b();
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: k0 */
    public final float mo624k0(float f8) {
        return f8 / mo615b();
    }

    @Override // p044F0.InterfaceC0999L
    /* renamed from: l0 */
    public final InterfaceC0998K mo1534l0(int i8, int i9, Map map, InterfaceC5042c interfaceC5042c) {
        if ((i8 & (-16777216)) == 0 && ((-16777216) & i9) == 0) {
            return new C1362S(i8, i9, map, interfaceC5042c, this);
        }
        AbstractC5779a.m9577U("Size(" + i8 + " x " + i9 + ") is out of range. Each dimension must be between 0 and 16777215.");
        throw null;
    }

    /* renamed from: n0 */
    public abstract int mo2829n0(C1037n c1037n);

    /* renamed from: o0 */
    public final void m2942o0(C1403q0 c1403q0) {
        AbstractC1364U mo2948u0;
        C1399o0 snapshotObserver;
        if (this.f4769t || c1403q0.f4910m.mo973n() == null) {
            return;
        }
        C10842v c10842v = this.f4772w;
        if (c10842v == null) {
            c10842v = new C10842v();
            this.f4772w = c10842v;
        }
        C10842v c10842v2 = this.f4771v;
        if (c10842v2 == null) {
            c10842v2 = new C10842v();
            this.f4771v = c10842v2;
        }
        c10842v.m17446f(c10842v2);
        c10842v2.m17441a();
        C1660z c1660z = mo2946s0().f4673v;
        if (c1660z != null && (snapshotObserver = c1660z.getSnapshotObserver()) != null) {
            snapshotObserver.m3095a(c1403q0, C1380f.f4830p, new C0137k(c1403q0, 2, this));
        }
        Object[] objArr = c10842v2.f46099b;
        long[] jArr = c10842v2.f46098a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i8 = 0;
            while (true) {
                long j8 = jArr[i8];
                if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i9 = 8 - ((~(i8 - length)) >>> 31);
                    for (int i10 = 0; i10 < i9; i10++) {
                        if ((255 & j8) < 128) {
                            AbstractC0203L.m524y(objArr[(i8 << 3) + i10]);
                            if (!c10842v.m17442b() && (mo2948u0 = mo2948u0()) != null) {
                                do {
                                    C10842v c10842v3 = mo2948u0.f4771v;
                                    if (c10842v3 == null || !c10842v3.m17442b()) {
                                        mo2948u0 = mo2948u0.mo2948u0();
                                    }
                                } while (mo2948u0 != null);
                            }
                        }
                        j8 >>= 8;
                    }
                    if (i9 != 8) {
                        break;
                    }
                }
                if (i8 == length) {
                    break;
                } else {
                    i8++;
                }
            }
        }
        c10842v.m17441a();
    }

    /* renamed from: p0 */
    public abstract AbstractC1364U mo2943p0();

    /* renamed from: q0 */
    public abstract InterfaceC1041r mo2944q0();

    /* renamed from: r0 */
    public abstract boolean mo2945r0();

    /* renamed from: s0 */
    public abstract C1351G mo2946s0();

    @Override // p044F0.InterfaceC1038o
    /* renamed from: t */
    public boolean mo1535t() {
        return false;
    }

    /* renamed from: t0 */
    public abstract InterfaceC0998K mo2947t0();

    /* renamed from: u0 */
    public abstract AbstractC1364U mo2948u0();

    @Override // p244c1.InterfaceC6447b
    /* renamed from: v */
    public final /* synthetic */ long mo626v(long j8) {
        return AbstractC5147m.m8436g(j8, this);
    }

    /* renamed from: v0 */
    public abstract long mo2949v0();

    /* renamed from: x0 */
    public abstract void mo2950x0();

    @Override // p244c1.InterfaceC6447b
    /* renamed from: y */
    public final float mo627y(float f8) {
        return mo615b() * f8;
    }
}
