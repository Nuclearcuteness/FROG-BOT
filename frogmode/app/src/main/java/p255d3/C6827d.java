package p255d3;

import java.util.Arrays;
import java.util.List;
import p003A2.C0076j0;
import p072I2.AbstractC1730b;
import p072I2.C1740l;
import p072I2.C1747s;
import p072I2.InterfaceC1718C;
import p072I2.InterfaceC1724I;
import p072I2.InterfaceC1743o;
import p072I2.InterfaceC1744p;
import p072I2.InterfaceC1745q;
import p129P.AbstractC3489c;
import p172U1.C4670V;
import p172U1.C4711s;
import p194W5.C5429g;
import p199X1.AbstractC5617G;
import p199X1.C5642y;
import p301i6.AbstractC8318Q;
import p301i6.C8316O;
import p301i6.C8354n0;
import p403u3.C11272S;

/* renamed from: d3.d */
/* loaded from: classes3.dex */
public final class C6827d implements InterfaceC1743o {

    /* renamed from: a */
    public InterfaceC1745q f27327a;

    /* renamed from: b */
    public AbstractC6832i f27328b;

    /* renamed from: c */
    public boolean f27329c;

    @Override // p072I2.InterfaceC1743o
    /* renamed from: b */
    public final void mo328b(long j8, long j9) {
        AbstractC6832i abstractC6832i = this.f27328b;
        if (abstractC6832i != null) {
            C6828e c6828e = abstractC6832i.f27345a;
            C6829f c6829f = c6828e.f27330a;
            c6829f.f27335a = 0;
            c6829f.f27336b = 0L;
            c6829f.f27337c = 0;
            c6829f.f27338d = 0;
            c6829f.f27339e = 0;
            c6828e.f27331b.m9405K(0);
            c6828e.f27332c = -1;
            c6828e.f27334e = false;
            if (j8 == 0) {
                abstractC6832i.mo12146d(!abstractC6832i.f27356l);
                return;
            }
            if (abstractC6832i.f27352h != 0) {
                long j10 = (abstractC6832i.f27353i * j9) / 1000000;
                abstractC6832i.f27349e = j10;
                InterfaceC6830g interfaceC6830g = abstractC6832i.f27348d;
                String str = AbstractC5617G.f22445a;
                interfaceC6830g.mo265Z(j10);
                abstractC6832i.f27352h = 2;
            }
        }
    }

    /* renamed from: c */
    public final boolean m12147c(C1740l c1740l) {
        boolean z8;
        C6829f c6829f = new C6829f();
        if (c6829f.m12150a(c1740l, true) && (c6829f.f27335a & 2) == 2) {
            int min = Math.min(c6829f.f27339e, 8);
            C5642y c5642y = new C5642y(min);
            c1740l.mo1735F(c5642y.f22535a, 0, min, false);
            c5642y.m9408N(0);
            if (c5642y.m9410a() >= 5 && c5642y.m9396B() == 127 && c5642y.m9398D() == 1179402563) {
                this.f27328b = new C6826c();
                return true;
            }
            c5642y.m9408N(0);
            try {
                z8 = AbstractC1730b.m3790A(1, c5642y, true);
            } catch (C4670V unused) {
                z8 = false;
            }
            if (z8) {
                this.f27328b = new C6833j();
            } else {
                c5642y.m9408N(0);
                if (C6831h.m12152e(c5642y, C6831h.f27342o)) {
                    this.f27328b = new C6831h();
                }
            }
            return true;
        }
        return false;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: d */
    public final InterfaceC1743o mo329d() {
        return this;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: f */
    public final List mo330f() {
        C8316O c8316o = AbstractC8318Q.f35904n;
        return C8354n0.f35980q;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: h */
    public final boolean mo331h(InterfaceC1744p interfaceC1744p) {
        try {
            return m12147c((C1740l) interfaceC1744p);
        } catch (C4670V unused) {
            return false;
        }
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: i */
    public final void mo332i(InterfaceC1745q interfaceC1745q) {
        this.f27327a = interfaceC1745q;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x017c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x017d  */
    @Override // p072I2.InterfaceC1743o
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int mo333m(InterfaceC1744p interfaceC1744p, C1747s c1747s) {
        C5642y c5642y;
        int i8;
        byte[] bArr;
        AbstractC3489c.m6427G(this.f27327a);
        if (this.f27328b == null) {
            C1740l c1740l = (C1740l) interfaceC1744p;
            if (!m12147c(c1740l)) {
                throw C4670V.m7743a(null, "Failed to determine bitstream type");
            }
            c1740l.f6226r = 0;
        }
        if (!this.f27329c) {
            InterfaceC1724I mo233B = this.f27327a.mo233B(0, 1);
            this.f27327a.mo243i();
            AbstractC6832i abstractC6832i = this.f27328b;
            abstractC6832i.f27347c = this.f27327a;
            abstractC6832i.f27346b = mo233B;
            abstractC6832i.mo12146d(true);
            this.f27329c = true;
        }
        AbstractC6832i abstractC6832i2 = this.f27328b;
        AbstractC3489c.m6427G(abstractC6832i2.f27346b);
        String str = AbstractC5617G.f22445a;
        int i9 = abstractC6832i2.f27352h;
        C6828e c6828e = abstractC6832i2.f27345a;
        if (i9 != 0) {
            if (i9 == 1) {
                ((C1740l) interfaceC1744p).m3824f((int) abstractC6832i2.f27350f, false);
                abstractC6832i2.f27352h = 2;
                return 0;
            }
            if (i9 != 2) {
                if (i9 == 3) {
                    return -1;
                }
                throw new IllegalStateException();
            }
            C1740l c1740l2 = (C1740l) interfaceC1744p;
            long mo266q = abstractC6832i2.f27348d.mo266q(c1740l2);
            if (mo266q >= 0) {
                c1747s.f6238a = mo266q;
                return 1;
            }
            if (mo266q < -1) {
                abstractC6832i2.mo12153a(-(mo266q + 2));
            }
            if (!abstractC6832i2.f27356l) {
                InterfaceC1718C mo267s = abstractC6832i2.f27348d.mo267s();
                AbstractC3489c.m6427G(mo267s);
                abstractC6832i2.f27347c.mo239K(mo267s);
                InterfaceC1724I interfaceC1724I = abstractC6832i2.f27346b;
                mo267s.mo163l();
                interfaceC1724I.getClass();
                abstractC6832i2.f27356l = true;
            }
            if (abstractC6832i2.f27355k <= 0 && !c6828e.m12149b(c1740l2)) {
                abstractC6832i2.f27352h = 3;
                return -1;
            }
            abstractC6832i2.f27355k = 0L;
            C5642y c5642y2 = c6828e.f27331b;
            long mo12144b = abstractC6832i2.mo12144b(c5642y2);
            if (mo12144b >= 0) {
                long j8 = abstractC6832i2.f27351g;
                if (j8 + mo12144b >= abstractC6832i2.f27349e) {
                    abstractC6832i2.f27346b.mo296d(c5642y2.f22537c, c5642y2);
                    abstractC6832i2.f27346b.mo294b((j8 * 1000000) / abstractC6832i2.f27353i, 1, c5642y2.f22537c, 0, null);
                    abstractC6832i2.f27349e = -1L;
                }
            }
            abstractC6832i2.f27351g += mo12144b;
            return 0;
        }
        while (true) {
            C1740l c1740l3 = (C1740l) interfaceC1744p;
            if (!c6828e.m12149b(c1740l3)) {
                abstractC6832i2.f27352h = 3;
                return -1;
            }
            long j9 = c1740l3.f6224p;
            long j10 = abstractC6832i2.f27350f;
            abstractC6832i2.f27355k = j9 - j10;
            C11272S c11272s = abstractC6832i2.f27354j;
            C5642y c5642y3 = c6828e.f27331b;
            if (abstractC6832i2.mo12145c(c5642y3, j10, c11272s)) {
                abstractC6832i2.f27350f = ((C1740l) interfaceC1744p).f6224p;
            } else {
                C4711s c4711s = (C4711s) abstractC6832i2.f27354j.f47926n;
                abstractC6832i2.f27353i = c4711s.f18541G;
                if (!abstractC6832i2.f27357m) {
                    abstractC6832i2.f27346b.mo298f(c4711s);
                    abstractC6832i2.f27357m = true;
                }
                C0076j0 c0076j0 = (C0076j0) abstractC6832i2.f27354j.f47927o;
                if (c0076j0 != null) {
                    abstractC6832i2.f27348d = c0076j0;
                } else {
                    long j11 = ((C1740l) interfaceC1744p).f6223o;
                    if (j11 != -1) {
                        C6829f c6829f = c6828e.f27330a;
                        c5642y = c5642y3;
                        i8 = 2;
                        abstractC6832i2.f27348d = new C6825b(abstractC6832i2, abstractC6832i2.f27350f, j11, c6829f.f27338d + c6829f.f27339e, c6829f.f27336b, (c6829f.f27335a & 4) != 0);
                        abstractC6832i2.f27352h = i8;
                        bArr = c5642y.f22535a;
                        if (bArr.length != 65025) {
                            return 0;
                        }
                        c5642y.m9406L(c5642y.f22537c, Arrays.copyOf(bArr, Math.max(65025, c5642y.f22537c)));
                        return 0;
                    }
                    abstractC6832i2.f27348d = new C5429g(7);
                }
                c5642y = c5642y3;
                i8 = 2;
                abstractC6832i2.f27352h = i8;
                bArr = c5642y.f22535a;
                if (bArr.length != 65025) {
                }
            }
        }
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: a */
    public final void mo327a() {
    }
}
