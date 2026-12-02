package p362p3;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p003A2.C0047P;
import p026D.C0482E;
import p029D2.C0575p;
import p072I2.C1740l;
import p072I2.C1747s;
import p072I2.C1748t;
import p072I2.InterfaceC1743o;
import p072I2.InterfaceC1744p;
import p072I2.InterfaceC1745q;
import p101L5.C2967i;
import p115N2.C3167a;
import p129P.AbstractC3489c;
import p172U1.C4670V;
import p199X1.C5615E;
import p199X1.C5642y;
import p244c1.AbstractC6463r;
import p271f3.InterfaceC7167k;
import p288h2.C7541b;
import p301i6.AbstractC8318Q;
import p301i6.C8316O;
import p301i6.C8354n0;

/* renamed from: p3.D */
/* loaded from: classes3.dex */
public final class C10583D implements InterfaceC1743o {

    /* renamed from: a */
    public final int f44951a;

    /* renamed from: b */
    public final int f44952b;

    /* renamed from: c */
    public final List f44953c;

    /* renamed from: d */
    public final C5642y f44954d;

    /* renamed from: e */
    public final SparseIntArray f44955e;

    /* renamed from: f */
    public final C0482E f44956f;

    /* renamed from: g */
    public final InterfaceC7167k f44957g;

    /* renamed from: h */
    public final SparseArray f44958h;

    /* renamed from: i */
    public final SparseBooleanArray f44959i;

    /* renamed from: j */
    public final SparseBooleanArray f44960j;

    /* renamed from: k */
    public final C10610x f44961k;

    /* renamed from: l */
    public C3167a f44962l;

    /* renamed from: m */
    public InterfaceC1745q f44963m;

    /* renamed from: n */
    public int f44964n;

    /* renamed from: o */
    public boolean f44965o;

    /* renamed from: p */
    public boolean f44966p;

    /* renamed from: q */
    public boolean f44967q;

    /* renamed from: r */
    public InterfaceC10586G f44968r;

    /* renamed from: s */
    public int f44969s;

    /* renamed from: t */
    public int f44970t;

    public C10583D(int i8, int i9, InterfaceC7167k interfaceC7167k, C5615E c5615e, C0482E c0482e) {
        this.f44956f = c0482e;
        this.f44951a = i8;
        this.f44952b = i9;
        this.f44957g = interfaceC7167k;
        if (i8 == 1 || i8 == 2) {
            this.f44953c = Collections.singletonList(c5615e);
        } else {
            ArrayList arrayList = new ArrayList();
            this.f44953c = arrayList;
            arrayList.add(c5615e);
        }
        this.f44954d = new C5642y(0, new byte[9400]);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.f44959i = sparseBooleanArray;
        this.f44960j = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.f44958h = sparseArray;
        this.f44955e = new SparseIntArray();
        this.f44961k = new C10610x(1);
        this.f44963m = InterfaceC1745q.f6236e;
        this.f44970t = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i10 = 0; i10 < size; i10++) {
            sparseArray.put(sparseArray2.keyAt(i10), (InterfaceC10586G) sparseArray2.valueAt(i10));
        }
        sparseArray.put(0, new C10581B(new C7541b(this)));
        this.f44968r = null;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: b */
    public final void mo328b(long j8, long j9) {
        C3167a c3167a;
        AbstractC3489c.m6426F(this.f44951a != 2);
        List list = this.f44953c;
        int size = list.size();
        for (int i8 = 0; i8 < size; i8++) {
            C5615E c5615e = (C5615E) list.get(i8);
            boolean z8 = c5615e.m9252e() == -9223372036854775807L;
            if (!z8) {
                long m9251d = c5615e.m9251d();
                z8 = (m9251d == -9223372036854775807L || m9251d == 0 || m9251d == j9) ? false : true;
            }
            if (z8) {
                c5615e.m9254g(j9);
            }
        }
        if (j9 != 0 && (c3167a = this.f44962l) != null) {
            c3167a.m5546d(j9);
        }
        this.f44954d.m9405K(0);
        this.f44955e.clear();
        int i9 = 0;
        while (true) {
            SparseArray sparseArray = this.f44958h;
            if (i9 >= sparseArray.size()) {
                this.f44969s = 0;
                return;
            } else {
                ((InterfaceC10586G) sparseArray.valueAt(i9)).mo17099a();
                i9++;
            }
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

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
    
        r2 = r2 + 1;
     */
    @Override // p072I2.InterfaceC1743o
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean mo331h(InterfaceC1744p interfaceC1744p) {
        byte[] bArr = this.f44954d.f22535a;
        C1740l c1740l = (C1740l) interfaceC1744p;
        c1740l.mo1735F(bArr, 0, 940, false);
        int i8 = 0;
        while (i8 < 188) {
            for (int i9 = 0; i9 < 5; i9++) {
                if (bArr[(i9 * 188) + i8] != 71) {
                    break;
                }
            }
            c1740l.m3824f(i8, false);
            return true;
        }
        return false;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: i */
    public final void mo332i(InterfaceC1745q interfaceC1745q) {
        if ((this.f44952b & 1) == 0) {
            interfaceC1745q = new C0575p(interfaceC1745q, this.f44957g);
        }
        this.f44963m = interfaceC1745q;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: m */
    public final int mo333m(InterfaceC1744p interfaceC1744p, C1747s c1747s) {
        int i8;
        int i9;
        int i10;
        int i11;
        long j8;
        long j9;
        long j10 = ((C1740l) interfaceC1744p).f6223o;
        int i12 = this.f44951a;
        boolean z8 = i12 == 2;
        if (this.f44965o) {
            C10610x c10610x = this.f44961k;
            if (j10 != -1 && !z8 && !c10610x.f45257d) {
                int i13 = this.f44970t;
                if (i13 <= 0) {
                    c10610x.m17132a((C1740l) interfaceC1744p);
                    return 0;
                }
                boolean z9 = c10610x.f45259f;
                C5642y c5642y = c10610x.f45256c;
                if (z9) {
                    if (c10610x.f45261h == -9223372036854775807L) {
                        c10610x.m17132a((C1740l) interfaceC1744p);
                        return 0;
                    }
                    if (c10610x.f45258e) {
                        long j11 = c10610x.f45260g;
                        if (j11 == -9223372036854775807L) {
                            c10610x.m17132a((C1740l) interfaceC1744p);
                            return 0;
                        }
                        C5615E c5615e = c10610x.f45255b;
                        c10610x.f45262i = c5615e.m9250c(c10610x.f45261h) - c5615e.m9249b(j11);
                        c10610x.m17132a((C1740l) interfaceC1744p);
                        return 0;
                    }
                    C1740l c1740l = (C1740l) interfaceC1744p;
                    int min = (int) Math.min(112800, c1740l.f6223o);
                    long j12 = 0;
                    if (c1740l.f6224p != j12) {
                        c1747s.f6238a = j12;
                        return 1;
                    }
                    c5642y.m9405K(min);
                    c1740l.f6226r = 0;
                    c1740l.mo1735F(c5642y.f22535a, 0, min, false);
                    int i14 = c5642y.f22536b;
                    int i15 = c5642y.f22537c;
                    while (true) {
                        if (i14 >= i15) {
                            j8 = -9223372036854775807L;
                            break;
                        }
                        if (c5642y.f22535a[i14] == 71) {
                            j8 = AbstractC6463r.m11169C(c5642y, i14, i13);
                            if (j8 != -9223372036854775807L) {
                                break;
                            }
                        }
                        i14++;
                    }
                    c10610x.f45260g = j8;
                    c10610x.f45258e = true;
                    return 0;
                }
                C1740l c1740l2 = (C1740l) interfaceC1744p;
                long j13 = c1740l2.f6223o;
                int min2 = (int) Math.min(112800, j13);
                long j14 = j13 - min2;
                if (c1740l2.f6224p != j14) {
                    c1747s.f6238a = j14;
                    return 1;
                }
                c5642y.m9405K(min2);
                c1740l2.f6226r = 0;
                c1740l2.mo1735F(c5642y.f22535a, 0, min2, false);
                int i16 = c5642y.f22536b;
                int i17 = c5642y.f22537c;
                int i18 = i17 - 188;
                while (true) {
                    if (i18 < i16) {
                        j9 = -9223372036854775807L;
                        break;
                    }
                    byte[] bArr = c5642y.f22535a;
                    int i19 = -4;
                    int i20 = 0;
                    while (true) {
                        if (i19 > 4) {
                            break;
                        }
                        int i21 = (i19 * 188) + i18;
                        if (i21 < i16 || i21 >= i17 || bArr[i21] != 71) {
                            i20 = 0;
                        } else {
                            i20++;
                            if (i20 == 5) {
                                long m11169C = AbstractC6463r.m11169C(c5642y, i18, i13);
                                if (m11169C != -9223372036854775807L) {
                                    j9 = m11169C;
                                    break;
                                }
                            }
                        }
                        i19++;
                    }
                    i18--;
                }
                c10610x.f45261h = j9;
                c10610x.f45259f = true;
                return 0;
            }
            if (this.f44966p) {
                i8 = i12;
            } else {
                this.f44966p = true;
                long j15 = c10610x.f45262i;
                if (j15 != -9223372036854775807L) {
                    i8 = i12;
                    C3167a c3167a = new C3167a(new C2967i(14), new C0047P(this.f44970t, c10610x.f45255b), j15, j15 + 1, 0L, j10, 188L, 940);
                    this.f44962l = c3167a;
                    this.f44963m.mo239K(c3167a.f11340a);
                } else {
                    i8 = i12;
                    this.f44963m.mo239K(new C1748t(j15));
                }
            }
            if (this.f44967q) {
                this.f44967q = false;
                mo328b(0L, 0L);
                if (((C1740l) interfaceC1744p).f6224p != 0) {
                    c1747s.f6238a = 0L;
                    return 1;
                }
            }
            i9 = 1;
            C3167a c3167a2 = this.f44962l;
            if (c3167a2 != null && c3167a2.f11342c != null) {
                return c3167a2.m5545b((C1740l) interfaceC1744p, c1747s);
            }
        } else {
            i8 = i12;
            i9 = 1;
        }
        C5642y c5642y2 = this.f44954d;
        byte[] bArr2 = c5642y2.f22535a;
        if (9400 - c5642y2.f22536b < 188) {
            int m9410a = c5642y2.m9410a();
            if (m9410a > 0) {
                System.arraycopy(bArr2, c5642y2.f22536b, bArr2, 0, m9410a);
            }
            c5642y2.m9406L(m9410a, bArr2);
        }
        while (true) {
            int m9410a2 = c5642y2.m9410a();
            SparseArray sparseArray = this.f44958h;
            if (m9410a2 >= 188) {
                int i22 = c5642y2.f22536b;
                int i23 = c5642y2.f22537c;
                byte[] bArr3 = c5642y2.f22535a;
                int i24 = i22;
                while (i24 < i23 && bArr3[i24] != 71) {
                    i24++;
                }
                c5642y2.m9408N(i24);
                int i25 = i24 + 188;
                if (i25 > i23) {
                    int i26 = (i24 - i22) + this.f44969s;
                    this.f44969s = i26;
                    i10 = i8;
                    i11 = 2;
                    if (i10 == 2 && i26 > 376) {
                        throw C4670V.m7743a(null, "Cannot find sync byte. Most likely not a Transport Stream.");
                    }
                } else {
                    i10 = i8;
                    i11 = 2;
                    this.f44969s = 0;
                }
                int i27 = c5642y2.f22537c;
                if (i25 > i27) {
                    return 0;
                }
                int m9420n = c5642y2.m9420n();
                if ((8388608 & m9420n) != 0) {
                    c5642y2.m9408N(i25);
                    return 0;
                }
                int i28 = (4194304 & m9420n) != 0 ? 1 : 0;
                int i29 = (2096896 & m9420n) >> 8;
                boolean z10 = (m9420n & 32) != 0;
                InterfaceC10586G interfaceC10586G = (m9420n & 16) != 0 ? (InterfaceC10586G) sparseArray.get(i29) : null;
                if (interfaceC10586G == null) {
                    c5642y2.m9408N(i25);
                    return 0;
                }
                if (i10 != i11) {
                    int i30 = m9420n & 15;
                    SparseIntArray sparseIntArray = this.f44955e;
                    int i31 = sparseIntArray.get(i29, i30 - 1);
                    sparseIntArray.put(i29, i30);
                    if (i31 == i30) {
                        c5642y2.m9408N(i25);
                        return 0;
                    }
                    if (i30 != ((i31 + 1) & 15)) {
                        interfaceC10586G.mo17099a();
                    }
                }
                if (z10) {
                    int m9396B = c5642y2.m9396B();
                    i28 |= (c5642y2.m9396B() & 64) != 0 ? 2 : 0;
                    c5642y2.m9409O(m9396B - 1);
                }
                boolean z11 = this.f44965o;
                if (i10 == i11 || z11 || !this.f44960j.get(i29, false)) {
                    c5642y2.m9407M(i25);
                    interfaceC10586G.mo17101c(i28, c5642y2);
                    c5642y2.m9407M(i27);
                }
                if (i10 != i11 && !z11 && this.f44965o && j10 != -1) {
                    this.f44967q = true;
                }
                c5642y2.m9408N(i25);
                return 0;
            }
            int i32 = c5642y2.f22537c;
            int mo343N = ((C1740l) interfaceC1744p).mo343N(bArr2, i32, 9400 - i32);
            if (mo343N == -1) {
                for (int i33 = 0; i33 < sparseArray.size(); i33++) {
                    InterfaceC10586G interfaceC10586G2 = (InterfaceC10586G) sparseArray.valueAt(i33);
                    if (interfaceC10586G2 instanceof C10609w) {
                        C10609w c10609w = (C10609w) interfaceC10586G2;
                        boolean z12 = !z8 || c10609w.m17129e();
                        if (c10609w.f45244c == 3 && c10609w.f45251j == -1 && ((!z8 || !(c10609w.f45242a instanceof C10596j)) && z12)) {
                            c10609w.mo17101c(i9, new C5642y());
                        }
                    }
                }
                return -1;
            }
            c5642y2.m9407M(i32 + mo343N);
        }
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: a */
    public final void mo327a() {
    }
}
