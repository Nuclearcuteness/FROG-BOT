package p362p3;

import android.util.SparseArray;
import java.util.List;
import p072I2.C1726K;
import p072I2.C1740l;
import p072I2.C1747s;
import p072I2.C1748t;
import p072I2.InterfaceC1743o;
import p072I2.InterfaceC1744p;
import p072I2.InterfaceC1745q;
import p101L5.C2967i;
import p115N2.C3167a;
import p129P.AbstractC3489c;
import p199X1.C5615E;
import p199X1.C5642y;
import p301i6.AbstractC8318Q;
import p301i6.C8316O;
import p301i6.C8354n0;
import p317k2.C8991t;

/* renamed from: p3.z */
/* loaded from: classes3.dex */
public final class C10612z implements InterfaceC1743o {

    /* renamed from: e */
    public boolean f45274e;

    /* renamed from: f */
    public boolean f45275f;

    /* renamed from: g */
    public boolean f45276g;

    /* renamed from: h */
    public long f45277h;

    /* renamed from: i */
    public C3167a f45278i;

    /* renamed from: j */
    public InterfaceC1745q f45279j;

    /* renamed from: k */
    public boolean f45280k;

    /* renamed from: a */
    public final C5615E f45270a = new C5615E(0);

    /* renamed from: c */
    public final C5642y f45272c = new C5642y(4096);

    /* renamed from: b */
    public final SparseArray f45271b = new SparseArray();

    /* renamed from: d */
    public final C10610x f45273d = new C10610x(0);

    @Override // p072I2.InterfaceC1743o
    /* renamed from: b */
    public final void mo328b(long j8, long j9) {
        C5615E c5615e = this.f45270a;
        boolean z8 = c5615e.m9252e() == -9223372036854775807L;
        if (!z8) {
            long m9251d = c5615e.m9251d();
            z8 = (m9251d == -9223372036854775807L || m9251d == 0 || m9251d == j9) ? false : true;
        }
        if (z8) {
            c5615e.m9254g(j9);
        }
        C3167a c3167a = this.f45278i;
        if (c3167a != null) {
            c3167a.m5546d(j9);
        }
        int i8 = 0;
        while (true) {
            SparseArray sparseArray = this.f45271b;
            if (i8 >= sparseArray.size()) {
                return;
            }
            C10611y c10611y = (C10611y) sparseArray.valueAt(i8);
            c10611y.f45268f = false;
            c10611y.f45263a.mo17108a();
            i8++;
        }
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
        byte[] bArr = new byte[14];
        C1740l c1740l = (C1740l) interfaceC1744p;
        c1740l.mo1735F(bArr, 0, 14, false);
        if (442 == (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) && (bArr[4] & 196) == 68 && (bArr[6] & 4) == 4 && (bArr[8] & 4) == 4 && (bArr[9] & 1) == 1 && (bArr[12] & 3) == 3) {
            c1740l.m3819a(bArr[13] & 7, false);
            c1740l.mo1735F(bArr, 0, 3, false);
            if (1 == (((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8) | (bArr[2] & 255))) {
                return true;
            }
        }
        return false;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: i */
    public final void mo332i(InterfaceC1745q interfaceC1745q) {
        this.f45279j = interfaceC1745q;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [boolean, int] */
    @Override // p072I2.InterfaceC1743o
    /* renamed from: m */
    public final int mo333m(InterfaceC1744p interfaceC1744p, C1747s c1747s) {
        ?? r22;
        C5642y c5642y;
        InterfaceC10594h interfaceC10594h;
        AbstractC3489c.m6427G(this.f45279j);
        long j8 = ((C1740l) interfaceC1744p).f6223o;
        long j9 = -9223372036854775807L;
        C10610x c10610x = this.f45273d;
        if (j8 != -1 && !c10610x.f45257d) {
            boolean z8 = c10610x.f45259f;
            C5642y c5642y2 = c10610x.f45256c;
            if (!z8) {
                C1740l c1740l = (C1740l) interfaceC1744p;
                long j10 = c1740l.f6223o;
                int min = (int) Math.min(20000L, j10);
                long j11 = j10 - min;
                if (c1740l.f6224p != j11) {
                    c1747s.f6238a = j11;
                    return 1;
                }
                c5642y2.m9405K(min);
                c1740l.f6226r = 0;
                c1740l.mo1735F(c5642y2.f22535a, 0, min, false);
                int i8 = c5642y2.f22536b;
                int i9 = c5642y2.f22537c - 4;
                while (true) {
                    if (i9 < i8) {
                        break;
                    }
                    if (C10610x.m17130b(i9, c5642y2.f22535a) == 442) {
                        c5642y2.m9408N(i9 + 4);
                        long m17131c = C10610x.m17131c(c5642y2);
                        if (m17131c != -9223372036854775807L) {
                            j9 = m17131c;
                            break;
                        }
                    }
                    i9--;
                }
                c10610x.f45261h = j9;
                c10610x.f45259f = true;
                return 0;
            }
            if (c10610x.f45261h == -9223372036854775807L) {
                c10610x.m17132a((C1740l) interfaceC1744p);
                return 0;
            }
            if (c10610x.f45258e) {
                long j12 = c10610x.f45260g;
                if (j12 == -9223372036854775807L) {
                    c10610x.m17132a((C1740l) interfaceC1744p);
                    return 0;
                }
                C5615E c5615e = c10610x.f45255b;
                c10610x.f45262i = c5615e.m9250c(c10610x.f45261h) - c5615e.m9249b(j12);
                c10610x.m17132a((C1740l) interfaceC1744p);
                return 0;
            }
            C1740l c1740l2 = (C1740l) interfaceC1744p;
            int min2 = (int) Math.min(20000L, c1740l2.f6223o);
            long j13 = 0;
            if (c1740l2.f6224p != j13) {
                c1747s.f6238a = j13;
                return 1;
            }
            c5642y2.m9405K(min2);
            c1740l2.f6226r = 0;
            c1740l2.mo1735F(c5642y2.f22535a, 0, min2, false);
            int i10 = c5642y2.f22536b;
            int i11 = c5642y2.f22537c;
            while (true) {
                if (i10 >= i11 - 3) {
                    break;
                }
                if (C10610x.m17130b(i10, c5642y2.f22535a) == 442) {
                    c5642y2.m9408N(i10 + 4);
                    long m17131c2 = C10610x.m17131c(c5642y2);
                    if (m17131c2 != -9223372036854775807L) {
                        j9 = m17131c2;
                        break;
                    }
                }
                i10++;
            }
            c10610x.f45260g = j9;
            c10610x.f45258e = true;
            return 0;
        }
        if (this.f45280k) {
            r22 = 0;
        } else {
            this.f45280k = true;
            long j14 = c10610x.f45262i;
            if (j14 != -9223372036854775807L) {
                r22 = 0;
                C3167a c3167a = new C3167a(new C2967i(14), new C8991t(c10610x.f45255b), j14, 1 + j14, 0L, j8, 188L, 1000);
                this.f45278i = c3167a;
                this.f45279j.mo239K(c3167a.f11340a);
            } else {
                r22 = 0;
                this.f45279j.mo239K(new C1748t(j14));
            }
        }
        C3167a c3167a2 = this.f45278i;
        if (c3167a2 != null && c3167a2.f11342c != null) {
            return c3167a2.m5545b((C1740l) interfaceC1744p, c1747s);
        }
        C1740l c1740l3 = (C1740l) interfaceC1744p;
        c1740l3.f6226r = r22;
        long mo1737H = j8 != -1 ? j8 - c1740l3.mo1737H() : -1L;
        if (mo1737H != -1 && mo1737H < 4) {
            return -1;
        }
        C5642y c5642y3 = this.f45272c;
        if (!c1740l3.mo1735F(c5642y3.f22535a, r22, 4, true)) {
            return -1;
        }
        c5642y3.m9408N(r22);
        int m9420n = c5642y3.m9420n();
        if (m9420n == 441) {
            return -1;
        }
        if (m9420n == 442) {
            c1740l3.mo1735F(c5642y3.f22535a, r22, 10, r22);
            c5642y3.m9408N(9);
            c1740l3.m3824f((c5642y3.m9396B() & 7) + 14, r22);
            return r22;
        }
        if (m9420n == 443) {
            c1740l3.mo1735F(c5642y3.f22535a, r22, 2, r22);
            c5642y3.m9408N(r22);
            c1740l3.m3824f(c5642y3.m9402H() + 6, r22);
            return r22;
        }
        if (((m9420n & (-256)) >> 8) != 1) {
            c1740l3.m3824f(1, r22);
            return r22;
        }
        int i12 = m9420n & 255;
        SparseArray sparseArray = this.f45271b;
        C10611y c10611y = (C10611y) sparseArray.get(i12);
        if (!this.f45274e) {
            if (c10611y == null) {
                if (i12 == 189) {
                    interfaceC10594h = new C10588b("video/mp2p");
                    this.f45275f = true;
                    this.f45277h = c1740l3.f6224p;
                } else if ((m9420n & 224) == 192) {
                    interfaceC10594h = new C10606t(null, r22, "video/mp2p");
                    this.f45275f = true;
                    this.f45277h = c1740l3.f6224p;
                } else if ((m9420n & 240) == 224) {
                    interfaceC10594h = new C10596j(null, "video/mp2p");
                    this.f45276g = true;
                    this.f45277h = c1740l3.f6224p;
                } else {
                    interfaceC10594h = null;
                }
                if (interfaceC10594h != null) {
                    interfaceC10594h.mo17112f(this.f45279j, new C10585F(i12, 256));
                    c10611y = new C10611y(interfaceC10594h, this.f45270a);
                    sparseArray.put(i12, c10611y);
                }
            }
            if (c1740l3.f6224p > ((this.f45275f && this.f45276g) ? this.f45277h + 8192 : 1048576L)) {
                this.f45274e = true;
                this.f45279j.mo243i();
            }
        }
        c1740l3.mo1735F(c5642y3.f22535a, r22, 2, r22);
        c5642y3.m9408N(r22);
        int m9402H = c5642y3.m9402H() + 6;
        if (c10611y == null) {
            c1740l3.m3824f(m9402H, r22);
            return r22;
        }
        c5642y3.m9405K(m9402H);
        c1740l3.mo1759m(c5642y3.f22535a, r22, m9402H, r22);
        c5642y3.m9408N(6);
        C1726K c1726k = c10611y.f45265c;
        c5642y3.m9418l(c1726k.f6136b, r22, 3);
        c1726k.m3784q(r22);
        c1726k.m3787t(8);
        c10611y.f45266d = c1726k.m3775h();
        c10611y.f45267e = c1726k.m3775h();
        c1726k.m3787t(6);
        c5642y3.m9418l(c1726k.f6136b, r22, c1726k.m3776i(8));
        c1726k.m3784q(r22);
        c10611y.f45269g = 0L;
        if (c10611y.f45266d) {
            c1726k.m3787t(4);
            c1726k.m3787t(1);
            c1726k.m3787t(1);
            long m3776i = (c1726k.m3776i(3) << 30) | (c1726k.m3776i(15) << 15) | c1726k.m3776i(15);
            c1726k.m3787t(1);
            boolean z9 = c10611y.f45268f;
            C5615E c5615e2 = c10611y.f45264b;
            if (z9 || !c10611y.f45267e) {
                c5642y = c5642y3;
            } else {
                c1726k.m3787t(4);
                c1726k.m3787t(1);
                c5642y = c5642y3;
                c1726k.m3787t(1);
                c1726k.m3787t(1);
                c5615e2.m9249b((c1726k.m3776i(15) << 15) | (c1726k.m3776i(3) << 30) | c1726k.m3776i(15));
                c10611y.f45268f = true;
            }
            c10611y.f45269g = c5615e2.m9249b(m3776i);
        } else {
            c5642y = c5642y3;
        }
        long j15 = c10611y.f45269g;
        InterfaceC10594h interfaceC10594h2 = c10611y.f45263a;
        interfaceC10594h2.mo17111e(4, j15);
        interfaceC10594h2.mo17109c(c5642y);
        interfaceC10594h2.mo17110d(false);
        c5642y.m9407M(c5642y.f22535a.length);
        return 0;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: a */
    public final void mo327a() {
    }
}
