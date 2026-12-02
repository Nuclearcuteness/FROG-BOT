package p362p3;

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;
import p029D2.C0585z;
import p038E3.C0790s;
import p072I2.C1726K;
import p072I2.InterfaceC1724I;
import p072I2.InterfaceC1745q;
import p129P.AbstractC3489c;
import p172U1.AbstractC4668T;
import p172U1.C4689h;
import p172U1.C4709r;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5623f;
import p199X1.C5642y;
import p208Y1.AbstractC5735p;
import p208Y1.C5733n;
import p208Y1.C5734o;
import p271f3.AbstractC7166j;

/* renamed from: p3.p */
/* loaded from: classes3.dex */
public final class C10602p implements InterfaceC10594h {

    /* renamed from: a */
    public final C10582C f45140a;

    /* renamed from: b */
    public final boolean f45141b;

    /* renamed from: c */
    public final boolean f45142c;

    /* renamed from: g */
    public long f45146g;

    /* renamed from: i */
    public String f45148i;

    /* renamed from: j */
    public InterfaceC1724I f45149j;

    /* renamed from: k */
    public C10601o f45150k;

    /* renamed from: l */
    public boolean f45151l;

    /* renamed from: n */
    public boolean f45153n;

    /* renamed from: h */
    public final boolean[] f45147h = new boolean[3];

    /* renamed from: d */
    public final C0790s f45143d = new C0790s(7);

    /* renamed from: e */
    public final C0790s f45144e = new C0790s(8);

    /* renamed from: f */
    public final C0790s f45145f = new C0790s(6);

    /* renamed from: m */
    public long f45152m = -9223372036854775807L;

    /* renamed from: o */
    public final C5642y f45154o = new C5642y();

    public C10602p(C10582C c10582c, boolean z8, boolean z9) {
        this.f45140a = c10582c;
        this.f45141b = z8;
        this.f45142c = z9;
    }

    @Override // p362p3.InterfaceC10594h
    /* renamed from: a */
    public final void mo17108a() {
        this.f45146g = 0L;
        this.f45153n = false;
        this.f45152m = -9223372036854775807L;
        AbstractC5735p.m9533a(this.f45147h);
        this.f45143d.m1801g();
        this.f45144e.m1801g();
        this.f45145f.m1801g();
        this.f45140a.f44950d.m1436c(0);
        C10601o c10601o = this.f45150k;
        if (c10601o != null) {
            c10601o.f45131k = false;
            c10601o.f45135o = false;
            C10600n c10600n = c10601o.f45134n;
            c10600n.f45106b = false;
            c10600n.f45105a = false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x01bc, code lost:
    
        if (r3.f45118n != r4.f45118n) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x01cc, code lost:
    
        if (r3.f45120p != r4.f45120p) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x01da, code lost:
    
        if (r3.f45116l != r4.f45116l) goto L66;
     */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0228  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m17121b(int i8, int i9, long j8, long j9) {
        boolean z8;
        int i10;
        boolean z9;
        int i11;
        int i12;
        int i13;
        boolean z10 = this.f45151l;
        boolean z11 = true;
        C0585z c0585z = this.f45140a.f44950d;
        if (!z10 || this.f45150k.f45123c) {
            C0790s c0790s = this.f45143d;
            c0790s.m1799e(i9);
            C0790s c0790s2 = this.f45144e;
            c0790s2.m1799e(i9);
            if (this.f45151l) {
                if (c0790s.f2831d) {
                    C5734o m9542j = AbstractC5735p.m9542j((byte[]) c0790s.f2833f, 3, c0790s.f2832e);
                    c0585z.m1445l(m9542j.f22739s);
                    this.f45150k.f45124d.append(m9542j.f22724d, m9542j);
                    c0790s.m1801g();
                } else if (c0790s2.f2831d) {
                    C1726K c1726k = new C1726K((byte[]) c0790s2.f2833f, 4, c0790s2.f2832e);
                    int m3780m = c1726k.m3780m();
                    int m3780m2 = c1726k.m3780m();
                    c1726k.m3786s();
                    this.f45150k.f45125e.append(m3780m, new C5733n(m3780m, m3780m2, c1726k.m3775h()));
                    c0790s2.m1801g();
                }
            } else if (c0790s.f2831d && c0790s2.f2831d) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Arrays.copyOf((byte[]) c0790s.f2833f, c0790s.f2832e));
                arrayList.add(Arrays.copyOf((byte[]) c0790s2.f2833f, c0790s2.f2832e));
                C5734o m9542j2 = AbstractC5735p.m9542j((byte[]) c0790s.f2833f, 3, c0790s.f2832e);
                C1726K c1726k2 = new C1726K((byte[]) c0790s2.f2833f, 4, c0790s2.f2832e);
                int m3780m3 = c1726k2.m3780m();
                int m3780m4 = c1726k2.m3780m();
                c1726k2.m3786s();
                C5733n c5733n = new C5733n(m3780m3, m3780m4, c1726k2.m3775h());
                String m9366a = AbstractC5623f.m9366a(m9542j2.f22721a, m9542j2.f22722b, m9542j2.f22723c);
                InterfaceC1724I interfaceC1724I = this.f45149j;
                C4709r c4709r = new C4709r();
                c4709r.f18468a = this.f45148i;
                c4709r.f18479l = AbstractC4668T.m7742q("video/mp2t");
                c4709r.f18480m = AbstractC4668T.m7742q("video/avc");
                c4709r.f18477j = m9366a;
                c4709r.f18487t = m9542j2.f22725e;
                c4709r.f18488u = m9542j2.f22726f;
                c4709r.f18456C = new C4689h(m9542j2.f22736p, m9542j2.f22737q, m9542j2.f22738r, m9542j2.f22728h + 8, m9542j2.f22729i + 8, null);
                c4709r.f18493z = m9542j2.f22727g;
                c4709r.f18483p = arrayList;
                int i14 = m9542j2.f22739s;
                c4709r.f18482o = i14;
                AbstractC7166j.m12523q(c4709r, interfaceC1724I);
                this.f45151l = true;
                c0585z.m1445l(i14);
                this.f45150k.f45124d.append(m9542j2.f22724d, m9542j2);
                this.f45150k.f45125e.append(m3780m3, c5733n);
                c0790s.m1801g();
                c0790s2.m1801g();
            }
        }
        C0790s c0790s3 = this.f45145f;
        if (c0790s3.m1799e(i9)) {
            int m9545m = AbstractC5735p.m9545m(c0790s3.f2832e, (byte[]) c0790s3.f2833f);
            byte[] bArr = (byte[]) c0790s3.f2833f;
            C5642y c5642y = this.f45154o;
            c5642y.m9406L(m9545m, bArr);
            c5642y.m9408N(4);
            c0585z.m1434a(j9, c5642y);
        }
        C10601o c10601o = this.f45150k;
        boolean z12 = this.f45151l;
        if (c10601o.f45129i != 9) {
            if (c10601o.f45123c) {
                C10600n c10600n = c10601o.f45134n;
                C10600n c10600n2 = c10601o.f45133m;
                if (c10600n.f45105a) {
                    if (c10600n2.f45105a) {
                        C5734o c5734o = c10600n.f45107c;
                        AbstractC3489c.m6427G(c5734o);
                        C5734o c5734o2 = c10600n2.f45107c;
                        AbstractC3489c.m6427G(c5734o2);
                        if (c10600n.f45110f == c10600n2.f45110f && c10600n.f45111g == c10600n2.f45111g && c10600n.f45112h == c10600n2.f45112h && ((!c10600n.f45113i || !c10600n2.f45113i || c10600n.f45114j == c10600n2.f45114j) && ((i12 = c10600n.f45108d) == (i13 = c10600n2.f45108d) || (i12 != 0 && i13 != 0)))) {
                            int i15 = c5734o2.f22733m;
                            int i16 = c5734o.f22733m;
                            if (i16 == 0) {
                                if (i15 == 0) {
                                    if (c10600n.f45117m == c10600n2.f45117m) {
                                    }
                                }
                            }
                            if (i16 == 1) {
                                if (i15 == 1) {
                                    if (c10600n.f45119o == c10600n2.f45119o) {
                                    }
                                }
                            }
                            boolean z13 = c10600n.f45115k;
                            if (z13 == c10600n2.f45115k) {
                                if (z13) {
                                }
                            }
                        }
                    }
                }
            }
            if (c10601o.f45122b) {
                z8 = c10601o.f45139s;
            } else {
                C10600n c10600n3 = c10601o.f45134n;
                z8 = c10600n3.f45106b && ((i11 = c10600n3.f45109e) == 7 || i11 == 2);
            }
            boolean z14 = c10601o.f45138r;
            i10 = c10601o.f45129i;
            if (i10 != 5 && (!z8 || i10 != 1)) {
                z11 = false;
            }
            z9 = z14 | z11;
            c10601o.f45138r = z9;
            c10601o.f45129i = 24;
            if (z9) {
                return;
            }
            this.f45153n = false;
            return;
        }
        if (z12 && c10601o.f45135o) {
            long j10 = c10601o.f45130j;
            int i17 = i8 + ((int) (j8 - j10));
            long j11 = c10601o.f45137q;
            if (j11 != -9223372036854775807L) {
                long j12 = c10601o.f45136p;
                if (j10 != j12) {
                    c10601o.f45121a.mo294b(j11, c10601o.f45138r ? 1 : 0, (int) (j10 - j12), i17, null);
                }
            }
        }
        c10601o.f45136p = c10601o.f45130j;
        c10601o.f45137q = c10601o.f45132l;
        c10601o.f45138r = false;
        c10601o.f45135o = true;
        if (c10601o.f45122b) {
        }
        boolean z142 = c10601o.f45138r;
        i10 = c10601o.f45129i;
        if (i10 != 5) {
            z11 = false;
        }
        z9 = z142 | z11;
        c10601o.f45138r = z9;
        c10601o.f45129i = 24;
        if (z9) {
        }
    }

    @Override // p362p3.InterfaceC10594h
    /* renamed from: c */
    public final void mo17109c(C5642y c5642y) {
        int i8;
        AbstractC3489c.m6427G(this.f45149j);
        String str = AbstractC5617G.f22445a;
        int i9 = c5642y.f22536b;
        int i10 = c5642y.f22537c;
        byte[] bArr = c5642y.f22535a;
        this.f45146g += c5642y.m9410a();
        this.f45149j.mo296d(c5642y.m9410a(), c5642y);
        while (true) {
            int m9534b = AbstractC5735p.m9534b(bArr, i9, i10, this.f45147h);
            if (m9534b == i10) {
                m17122g(bArr, i9, i10);
                return;
            }
            int i11 = bArr[m9534b + 3] & 31;
            if (m9534b <= 0 || bArr[m9534b - 1] != 0) {
                i8 = 3;
            } else {
                m9534b--;
                i8 = 4;
            }
            int i12 = m9534b - i9;
            if (i12 > 0) {
                m17122g(bArr, i9, m9534b);
            }
            int i13 = i10 - m9534b;
            long j8 = this.f45146g - i13;
            m17121b(i13, i12 < 0 ? -i12 : 0, j8, this.f45152m);
            m17123h(i11, j8, this.f45152m);
            i9 = m9534b + i8;
        }
    }

    @Override // p362p3.InterfaceC10594h
    /* renamed from: d */
    public final void mo17110d(boolean z8) {
        AbstractC3489c.m6427G(this.f45149j);
        String str = AbstractC5617G.f22445a;
        if (z8) {
            this.f45140a.f44950d.m1436c(0);
            m17121b(0, 0, this.f45146g, this.f45152m);
            m17123h(9, this.f45146g, this.f45152m);
            m17121b(0, 0, this.f45146g, this.f45152m);
        }
    }

    @Override // p362p3.InterfaceC10594h
    /* renamed from: e */
    public final void mo17111e(int i8, long j8) {
        this.f45152m = j8;
        this.f45153n = ((i8 & 2) != 0) | this.f45153n;
    }

    @Override // p362p3.InterfaceC10594h
    /* renamed from: f */
    public final void mo17112f(InterfaceC1745q interfaceC1745q, C10585F c10585f) {
        c10585f.m17104a();
        c10585f.m17105b();
        this.f45148i = c10585f.f44977e;
        c10585f.m17105b();
        InterfaceC1724I mo233B = interfaceC1745q.mo233B(c10585f.f44976d, 2);
        this.f45149j = mo233B;
        this.f45150k = new C10601o(mo233B, this.f45141b, this.f45142c);
        this.f45140a.m17103b(interfaceC1745q, c10585f);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0100  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m17122g(byte[] bArr, int i8, int i9) {
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        int i10;
        int i11;
        int i12;
        int i13;
        int m3781n;
        int i14;
        if (!this.f45151l || this.f45150k.f45123c) {
            this.f45143d.m1795a(bArr, i8, i9);
            this.f45144e.m1795a(bArr, i8, i9);
        }
        this.f45145f.m1795a(bArr, i8, i9);
        C10601o c10601o = this.f45150k;
        if (c10601o.f45131k) {
            int i15 = i9 - i8;
            byte[] bArr2 = c10601o.f45127g;
            int length = bArr2.length;
            int i16 = c10601o.f45128h + i15;
            if (length < i16) {
                c10601o.f45127g = Arrays.copyOf(bArr2, i16 * 2);
            }
            System.arraycopy(bArr, i8, c10601o.f45127g, c10601o.f45128h, i15);
            int i17 = c10601o.f45128h + i15;
            c10601o.f45128h = i17;
            byte[] bArr3 = c10601o.f45127g;
            C1726K c1726k = c10601o.f45126f;
            c1726k.f6136b = bArr3;
            c1726k.f6138d = 0;
            c1726k.f6137c = i17;
            c1726k.f6139e = 0;
            c1726k.m3768a();
            if (c1726k.m3771d(8)) {
                c1726k.m3786s();
                int m3776i = c1726k.m3776i(2);
                c1726k.m3787t(5);
                if (c1726k.m3772e()) {
                    c1726k.m3780m();
                    if (c1726k.m3772e()) {
                        int m3780m = c1726k.m3780m();
                        if (!c10601o.f45123c) {
                            c10601o.f45131k = false;
                            C10600n c10600n = c10601o.f45134n;
                            c10600n.f45109e = m3780m;
                            c10600n.f45106b = true;
                            return;
                        }
                        if (c1726k.m3772e()) {
                            int m3780m2 = c1726k.m3780m();
                            SparseArray sparseArray = c10601o.f45125e;
                            if (sparseArray.indexOfKey(m3780m2) < 0) {
                                c10601o.f45131k = false;
                                return;
                            }
                            C5733n c5733n = (C5733n) sparseArray.get(m3780m2);
                            C5734o c5734o = (C5734o) c10601o.f45124d.get(c5733n.f22719a);
                            if (c5734o.f22730j) {
                                if (!c1726k.m3771d(2)) {
                                    return;
                                } else {
                                    c1726k.m3787t(2);
                                }
                            }
                            int i18 = c5734o.f22732l;
                            if (c1726k.m3771d(i18)) {
                                int m3776i2 = c1726k.m3776i(i18);
                                if (c5734o.f22731k) {
                                    z8 = false;
                                } else {
                                    if (!c1726k.m3771d(1)) {
                                        return;
                                    }
                                    z8 = c1726k.m3775h();
                                    if (z8) {
                                        if (c1726k.m3771d(1)) {
                                            z9 = c1726k.m3775h();
                                            z10 = true;
                                            z11 = c10601o.f45129i != 5;
                                            if (z11) {
                                                i10 = 0;
                                            } else if (!c1726k.m3772e()) {
                                                return;
                                            } else {
                                                i10 = c1726k.m3780m();
                                            }
                                            boolean z12 = c5733n.f22720b;
                                            i11 = c5734o.f22733m;
                                            if (i11 != 0) {
                                                int i19 = c5734o.f22734n;
                                                if (!c1726k.m3771d(i19)) {
                                                    return;
                                                }
                                                i12 = c1726k.m3776i(i19);
                                                if (z12 && !z8) {
                                                    if (c1726k.m3772e()) {
                                                        i14 = c1726k.m3781n();
                                                        i13 = 0;
                                                        m3781n = 0;
                                                        C10600n c10600n2 = c10601o.f45134n;
                                                        c10600n2.f45107c = c5734o;
                                                        c10600n2.f45108d = m3776i;
                                                        c10600n2.f45109e = m3780m;
                                                        c10600n2.f45110f = m3776i2;
                                                        c10600n2.f45111g = m3780m2;
                                                        c10600n2.f45112h = z8;
                                                        c10600n2.f45113i = z10;
                                                        c10600n2.f45114j = z9;
                                                        c10600n2.f45115k = z11;
                                                        c10600n2.f45116l = i10;
                                                        c10600n2.f45117m = i12;
                                                        c10600n2.f45118n = i14;
                                                        c10600n2.f45119o = i13;
                                                        c10600n2.f45120p = m3781n;
                                                        c10600n2.f45105a = true;
                                                        c10600n2.f45106b = true;
                                                        c10601o.f45131k = false;
                                                    }
                                                    return;
                                                }
                                                i13 = 0;
                                            } else if (i11 != 1 || c5734o.f22735o) {
                                                i12 = 0;
                                                i13 = 0;
                                            } else {
                                                if (!c1726k.m3772e()) {
                                                    return;
                                                }
                                                int m3781n2 = c1726k.m3781n();
                                                if (z12 && !z8) {
                                                    if (c1726k.m3772e()) {
                                                        m3781n = c1726k.m3781n();
                                                        i14 = 0;
                                                        i13 = m3781n2;
                                                        i12 = 0;
                                                        C10600n c10600n22 = c10601o.f45134n;
                                                        c10600n22.f45107c = c5734o;
                                                        c10600n22.f45108d = m3776i;
                                                        c10600n22.f45109e = m3780m;
                                                        c10600n22.f45110f = m3776i2;
                                                        c10600n22.f45111g = m3780m2;
                                                        c10600n22.f45112h = z8;
                                                        c10600n22.f45113i = z10;
                                                        c10600n22.f45114j = z9;
                                                        c10600n22.f45115k = z11;
                                                        c10600n22.f45116l = i10;
                                                        c10600n22.f45117m = i12;
                                                        c10600n22.f45118n = i14;
                                                        c10600n22.f45119o = i13;
                                                        c10600n22.f45120p = m3781n;
                                                        c10600n22.f45105a = true;
                                                        c10600n22.f45106b = true;
                                                        c10601o.f45131k = false;
                                                    }
                                                    return;
                                                }
                                                i13 = m3781n2;
                                                i12 = 0;
                                            }
                                            m3781n = 0;
                                            i14 = 0;
                                            C10600n c10600n222 = c10601o.f45134n;
                                            c10600n222.f45107c = c5734o;
                                            c10600n222.f45108d = m3776i;
                                            c10600n222.f45109e = m3780m;
                                            c10600n222.f45110f = m3776i2;
                                            c10600n222.f45111g = m3780m2;
                                            c10600n222.f45112h = z8;
                                            c10600n222.f45113i = z10;
                                            c10600n222.f45114j = z9;
                                            c10600n222.f45115k = z11;
                                            c10600n222.f45116l = i10;
                                            c10600n222.f45117m = i12;
                                            c10600n222.f45118n = i14;
                                            c10600n222.f45119o = i13;
                                            c10600n222.f45120p = m3781n;
                                            c10600n222.f45105a = true;
                                            c10600n222.f45106b = true;
                                            c10601o.f45131k = false;
                                        }
                                        return;
                                    }
                                }
                                z9 = false;
                                z10 = false;
                                if (c10601o.f45129i != 5) {
                                }
                                if (z11) {
                                }
                                boolean z122 = c5733n.f22720b;
                                i11 = c5734o.f22733m;
                                if (i11 != 0) {
                                }
                                m3781n = 0;
                                i14 = 0;
                                C10600n c10600n2222 = c10601o.f45134n;
                                c10600n2222.f45107c = c5734o;
                                c10600n2222.f45108d = m3776i;
                                c10600n2222.f45109e = m3780m;
                                c10600n2222.f45110f = m3776i2;
                                c10600n2222.f45111g = m3780m2;
                                c10600n2222.f45112h = z8;
                                c10600n2222.f45113i = z10;
                                c10600n2222.f45114j = z9;
                                c10600n2222.f45115k = z11;
                                c10600n2222.f45116l = i10;
                                c10600n2222.f45117m = i12;
                                c10600n2222.f45118n = i14;
                                c10600n2222.f45119o = i13;
                                c10600n2222.f45120p = m3781n;
                                c10600n2222.f45105a = true;
                                c10600n2222.f45106b = true;
                                c10601o.f45131k = false;
                            }
                        }
                    }
                }
            }
        }
    }

    /* renamed from: h */
    public final void m17123h(int i8, long j8, long j9) {
        if (!this.f45151l || this.f45150k.f45123c) {
            this.f45143d.m1802h(i8);
            this.f45144e.m1802h(i8);
        }
        this.f45145f.m1802h(i8);
        C10601o c10601o = this.f45150k;
        boolean z8 = this.f45153n;
        c10601o.f45129i = i8;
        c10601o.f45132l = j9;
        c10601o.f45130j = j8;
        c10601o.f45139s = z8;
        if (!c10601o.f45122b || i8 != 1) {
            if (!c10601o.f45123c) {
                return;
            }
            if (i8 != 5 && i8 != 1 && i8 != 2) {
                return;
            }
        }
        C10600n c10600n = c10601o.f45133m;
        c10601o.f45133m = c10601o.f45134n;
        c10601o.f45134n = c10600n;
        c10600n.f45106b = false;
        c10600n.f45105a = false;
        c10601o.f45128h = 0;
        c10601o.f45131k = true;
    }
}
