package p188W;

import android.os.Trace;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import p009B0.C0307x;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1153v;
import p062H0.C1412v;
import p129P.AbstractC3487a;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5433A;
import p195W6.AbstractC5444k;
import p197X.AbstractC5578C;
import p197X.C5577B;
import p197X.C5580E;
import p197X.C5581a;
import p197X.C5582b;
import p197X.C5583c;
import p197X.C5585e;
import p197X.C5588h;
import p197X.C5589i;
import p197X.C5590j;
import p197X.C5591k;
import p197X.C5592l;
import p197X.C5593m;
import p197X.C5594n;
import p197X.C5595o;
import p197X.C5596p;
import p197X.C5598r;
import p197X.C5599s;
import p197X.C5601u;
import p197X.C5603w;
import p197X.C5604x;
import p197X.C5605y;
import p197X.C5606z;
import p204X6.InterfaceC5668a;
import p204X6.InterfaceC5670c;
import p206Y.C5707d;
import p247c4.C6491A;
import p261e0.C6928a;
import p261e0.C6931d;
import p261e0.C6932e;
import p277g0.AbstractC7361n;
import p286h0.AbstractC7526b;
import p384s.AbstractC10816G;
import p384s.C10811B;
import p384s.C10812C;
import p384s.C10836p;
import p384s.C10838r;
import p384s.C10843w;
import p384s.C10844x;
import p384s.C10846z;

/* renamed from: W.q */
/* loaded from: classes.dex */
public final class C5155q {

    /* renamed from: A */
    public int f20725A;

    /* renamed from: B */
    public boolean f20726B;

    /* renamed from: C */
    public final C5153p f20727C;

    /* renamed from: D */
    public final C5144k0 f20728D;

    /* renamed from: E */
    public boolean f20729E;

    /* renamed from: F */
    public C5078C0 f20730F;

    /* renamed from: G */
    public C5080D0 f20731G;

    /* renamed from: H */
    public C5084F0 f20732H;

    /* renamed from: I */
    public boolean f20733I;

    /* renamed from: J */
    public InterfaceC5142j0 f20734J;

    /* renamed from: K */
    public C5581a f20735K;

    /* renamed from: L */
    public final C5582b f20736L;

    /* renamed from: M */
    public C5127c f20737M;

    /* renamed from: N */
    public C5583c f20738N;

    /* renamed from: O */
    public boolean f20739O;

    /* renamed from: P */
    public int f20740P;

    /* renamed from: a */
    public final C6491A f20741a;

    /* renamed from: b */
    public final AbstractC5161t f20742b;

    /* renamed from: c */
    public final C5080D0 f20743c;

    /* renamed from: d */
    public final C10811B f20744d;

    /* renamed from: e */
    public final C5581a f20745e;

    /* renamed from: f */
    public final C5581a f20746f;

    /* renamed from: g */
    public final C5165v f20747g;

    /* renamed from: i */
    public C5140i0 f20749i;

    /* renamed from: j */
    public int f20750j;

    /* renamed from: k */
    public int f20751k;

    /* renamed from: l */
    public int f20752l;

    /* renamed from: n */
    public int[] f20754n;

    /* renamed from: o */
    public C10836p f20755o;

    /* renamed from: p */
    public boolean f20756p;

    /* renamed from: q */
    public boolean f20757q;

    /* renamed from: u */
    public C0307x f20761u;

    /* renamed from: v */
    public boolean f20762v;

    /* renamed from: x */
    public boolean f20764x;

    /* renamed from: z */
    public int f20766z;

    /* renamed from: h */
    public final C5144k0 f20748h = new C5144k0(1);

    /* renamed from: m */
    public final C1412v f20753m = new C1412v();

    /* renamed from: r */
    public final ArrayList f20758r = new ArrayList();

    /* renamed from: s */
    public final C1412v f20759s = new C1412v();

    /* renamed from: t */
    public InterfaceC5142j0 f20760t = C6932e.f27770p;

    /* renamed from: w */
    public final C1412v f20763w = new C1412v();

    /* renamed from: y */
    public int f20765y = -1;

    public C5155q(C6491A c6491a, AbstractC5161t abstractC5161t, C5080D0 c5080d0, C10811B c10811b, C5581a c5581a, C5581a c5581a2, C5165v c5165v) {
        this.f20741a = c6491a;
        this.f20742b = abstractC5161t;
        this.f20743c = c5080d0;
        this.f20744d = c10811b;
        this.f20745e = c5581a;
        this.f20746f = c5581a2;
        this.f20747g = c5165v;
        this.f20726B = abstractC5161t.mo8462e() || abstractC5161t.mo8460c();
        this.f20727C = new C5153p(0, this);
        this.f20728D = new C5144k0(1);
        C5078C0 m8328j = c5080d0.m8328j();
        m8328j.m8314c();
        this.f20730F = m8328j;
        C5080D0 c5080d02 = new C5080D0();
        if (abstractC5161t.mo8462e()) {
            c5080d02.m8327h();
        }
        if (abstractC5161t.mo8460c()) {
            c5080d02.f20544v = new C10838r();
        }
        this.f20731G = c5080d02;
        C5084F0 m8329k = c5080d02.m8329k();
        m8329k.m8355e(true);
        this.f20732H = m8329k;
        this.f20736L = new C5582b(this, c5581a);
        C5078C0 m8328j2 = this.f20731G.m8328j();
        try {
            C5127c m8312a = m8328j2.m8312a(0);
            m8328j2.m8314c();
            this.f20737M = m8312a;
            this.f20738N = new C5583c();
        } catch (Throwable th) {
            m8328j2.m8314c();
            throw th;
        }
    }

    /* renamed from: P */
    public static final int m8482P(int i8, int i9, C5155q c5155q, boolean z8) {
        C5078C0 c5078c0 = c5155q.f20730F;
        int[] iArr = c5078c0.f20520b;
        int i10 = i8 * 5;
        if ((iArr[i10 + 1] & 134217728) != 0) {
            int i11 = iArr[i10];
            Object m8321j = c5078c0.m8321j(iArr, i8);
            if (i11 == 206 && AbstractC5444k.m9023c(m8321j, AbstractC5157r.f20778e)) {
                Object m8318g = c5078c0.m8318g(i8, 0);
                C5149n c5149n = m8318g instanceof C5149n ? (C5149n) m8318g : null;
                if (c5149n != null) {
                    for (C5155q c5155q2 : c5149n.f20698m.f20709e) {
                        C5582b c5582b = c5155q2.f20736L;
                        C5080D0 c5080d0 = c5155q2.f20743c;
                        if (c5080d0.f20536n > 0 && AbstractC5157r.m8592l(c5080d0.f20535m, 0)) {
                            C5581a c5581a = new C5581a();
                            c5155q2.f20735K = c5581a;
                            C5078C0 m8328j = c5080d0.m8328j();
                            try {
                                c5155q2.f20730F = m8328j;
                                C5581a c5581a2 = c5582b.f22387b;
                                try {
                                    c5582b.f22387b = c5581a;
                                    m8482P(0, 0, c5155q2, false);
                                    c5582b.m9233c();
                                    c5582b.m9232b();
                                    if (c5582b.f22388c) {
                                        C5581a c5581a3 = c5582b.f22387b;
                                        c5581a3.getClass();
                                        c5581a3.f22385e.m9229p0(C5603w.f22423c);
                                        if (c5582b.f22388c) {
                                            c5582b.m9234d(false);
                                            c5582b.m9234d(false);
                                            C5581a c5581a4 = c5582b.f22387b;
                                            c5581a4.getClass();
                                            c5581a4.f22385e.m9229p0(C5589i.f22405c);
                                            c5582b.f22388c = false;
                                        }
                                    }
                                } finally {
                                }
                            } finally {
                                m8328j.m8314c();
                            }
                        }
                        c5155q.f20742b.mo8469l(c5155q2.f20747g);
                    }
                }
                return AbstractC5157r.m8599s(iArr, i8);
            }
            if (!AbstractC5157r.m8597q(iArr, i8)) {
                return AbstractC5157r.m8599s(iArr, i8);
            }
        } else if (AbstractC5157r.m8592l(iArr, i8)) {
            int i12 = iArr[i10 + 3] + i8;
            int i13 = 0;
            for (int i14 = i8 + 1; i14 < i12; i14 += iArr[(i14 * 5) + 3]) {
                boolean m8597q = AbstractC5157r.m8597q(iArr, i14);
                C5582b c5582b2 = c5155q.f20736L;
                if (m8597q) {
                    c5582b2.m9233c();
                    Object m8320i = c5078c0.m8320i(i14);
                    c5582b2.m9233c();
                    c5582b2.f22393h.f20693a.add(m8320i);
                }
                i13 += m8482P(i14, m8597q ? 0 : i9 + i13, c5155q, m8597q || z8);
                if (m8597q) {
                    c5582b2.m9233c();
                    c5582b2.m9231a();
                }
            }
            if (!AbstractC5157r.m8597q(iArr, i8)) {
                return i13;
            }
        } else if (!AbstractC5157r.m8597q(iArr, i8)) {
            return AbstractC5157r.m8599s(iArr, i8);
        }
        return 1;
    }

    /* renamed from: A */
    public final InterfaceC5142j0 m8483A() {
        return m8533n();
    }

    /* renamed from: B */
    public final C5154p0 m8484B() {
        if (this.f20766z != 0) {
            return null;
        }
        C5144k0 c5144k0 = this.f20728D;
        if (c5144k0.f20693a.isEmpty()) {
            return null;
        }
        return (C5154p0) AbstractC5147m.m8441l(1, c5144k0.f20693a);
    }

    /* renamed from: C */
    public final boolean m8485C() {
        if (!m8487E() || this.f20762v) {
            return true;
        }
        C5154p0 m8484B = m8484B();
        return (m8484B == null || (m8484B.f20718a & 4) == 0) ? false : true;
    }

    /* renamed from: D */
    public final boolean m8486D() {
        return this.f20739O;
    }

    /* renamed from: E */
    public final boolean m8487E() {
        C5154p0 m8484B;
        return (this.f20739O || this.f20764x || this.f20762v || (m8484B = m8484B()) == null || (m8484B.f20718a & 8) != 0) ? false : true;
    }

    /* renamed from: F */
    public final void m8488F(ArrayList arrayList) {
        C5581a c5581a = this.f20746f;
        C5582b c5582b = this.f20736L;
        C5581a c5581a2 = c5582b.f22387b;
        try {
            c5582b.f22387b = c5581a;
            c5581a.f22385e.m9229p0(C5601u.f22421c);
            if (arrayList.size() > 0) {
                C0911j c0911j = (C0911j) arrayList.get(0);
                AbstractC5118X abstractC5118X = (AbstractC5118X) c0911j.f3268m;
                abstractC5118X.getClass();
                throw null;
            }
            C5581a c5581a3 = c5582b.f22387b;
            c5581a3.getClass();
            c5581a3.f22385e.m9229p0(C5590j.f22406c);
            c5582b.f22391f = 0;
        } finally {
            c5582b.f22387b = c5581a2;
        }
    }

    /* renamed from: G */
    public final Object m8489G(Object obj, Object obj2) {
        C5078C0 c5078c0 = this.f20730F;
        int i8 = c5078c0.f20525g;
        Object m8556K = AbstractC5157r.m8556K(i8 < c5078c0.f20526h ? c5078c0.m8321j(c5078c0.f20520b, i8) : null, obj, obj2);
        return m8556K == null ? new C5101O(obj, obj2) : m8556K;
    }

    /* renamed from: H */
    public final Object m8490H() {
        boolean z8 = this.f20739O;
        C5112U c5112u = C5145l.f20694a;
        if (!z8) {
            Object m8319h = this.f20730F.m8319h();
            if (!this.f20764x || (m8319h instanceof C5149n)) {
                return m8319h;
            }
        } else if (this.f20757q) {
            AbstractC5157r.m8546A("A call to createNode(), emitNode() or useNode() expected");
            throw null;
        }
        return c5112u;
    }

    /* renamed from: I */
    public final int m8491I(int i8) {
        int m8600t = AbstractC5157r.m8600t(this.f20730F.f20520b, i8) + 1;
        int i9 = 0;
        while (m8600t < i8) {
            if (!AbstractC5157r.m8596p(this.f20730F.f20520b, m8600t)) {
                i9++;
            }
            m8600t += AbstractC5157r.m8594n(this.f20730F.f20520b, m8600t);
        }
        return i9;
    }

    /* renamed from: J */
    public final boolean m8492J(C0307x c0307x) {
        C5580E c5580e = this.f20745e.f22385e;
        if (!c5580e.m9226m0()) {
            AbstractC5157r.m8546A("Expected applyChanges() to have been called");
            throw null;
        }
        if (((C10846z) c0307x.f990n).f46122e <= 0 && this.f20758r.isEmpty()) {
            return false;
        }
        m8534o(c0307x, null);
        return c5580e.m9227n0();
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0037, code lost:
    
        if (r3.f20604b < r5) goto L11;
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01e8  */
    /* renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m8493K() {
        C5099N c5099n;
        int i8;
        int i9;
        int i10;
        int i11;
        ArrayList arrayList;
        boolean z8;
        long j8;
        C5099N c5099n2;
        boolean z9;
        C10843w c10843w;
        ArrayList arrayList2;
        int m8554I;
        C5099N c5099n3;
        C0900B c0900b;
        boolean z10 = this.f20729E;
        this.f20729E = true;
        C5078C0 c5078c0 = this.f20730F;
        int i12 = c5078c0.f20527i;
        int i13 = (i12 * 5) + 3;
        int i14 = c5078c0.f20520b[i13] + i12;
        int i15 = this.f20750j;
        int i16 = this.f20740P;
        int i17 = this.f20751k;
        int i18 = this.f20752l;
        ArrayList arrayList3 = this.f20758r;
        int m8554I2 = AbstractC5157r.m8554I(c5078c0.f20525g, arrayList3);
        if (m8554I2 < 0) {
            m8554I2 = -(m8554I2 + 1);
        }
        if (m8554I2 < arrayList3.size()) {
            c5099n = (C5099N) arrayList3.get(m8554I2);
        }
        c5099n = null;
        int i19 = i12;
        boolean z11 = false;
        while (c5099n != null) {
            int i20 = c5099n.f20604b;
            int m8554I3 = AbstractC5157r.m8554I(i20, arrayList3);
            if (m8554I3 >= 0) {
            }
            Object obj = c5099n.f20605c;
            C5154p0 c5154p0 = c5099n.f20603a;
            if (obj == null) {
                c5154p0.getClass();
                i8 = i13;
            } else {
                char c6 = '\b';
                C10846z c10846z = c5154p0.f20724g;
                if (c10846z == null) {
                    i8 = i13;
                } else {
                    i8 = i13;
                    if (obj instanceof C5083F) {
                        z8 = C5154p0.m8476a((C5083F) obj, c10846z);
                        i9 = i15;
                        i10 = i17;
                        i11 = i18;
                        arrayList = arrayList3;
                    } else if (obj instanceof C10812C) {
                        C10812C c10812c = (C10812C) obj;
                        if (c10812c.m17358h()) {
                            Object[] objArr = c10812c.f46015b;
                            long[] jArr = c10812c.f46014a;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                i9 = i15;
                                i10 = i17;
                                i11 = i18;
                                int i21 = 0;
                                while (true) {
                                    long j9 = jArr[i21];
                                    arrayList = arrayList3;
                                    long[] jArr2 = jArr;
                                    if ((((~j9) << 7) & j9 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i22 = 8 - ((~(i21 - length)) >>> 31);
                                        for (int i23 = 0; i23 < i22; i23++) {
                                            if ((j9 & 255) < 128) {
                                                j8 = j9;
                                                Object obj2 = objArr[(i21 << 3) + i23];
                                                if (!(obj2 instanceof C5083F) || C5154p0.m8476a((C5083F) obj2, c10846z)) {
                                                    break;
                                                }
                                            } else {
                                                j8 = j9;
                                            }
                                            j9 = j8 >> c6;
                                        }
                                        if (i22 != 8) {
                                            break;
                                        }
                                    }
                                    if (i21 == length) {
                                        break;
                                    }
                                    i21++;
                                    arrayList3 = arrayList;
                                    jArr = jArr2;
                                    c6 = '\b';
                                }
                                z8 = true;
                            }
                        }
                        i9 = i15;
                        i10 = i17;
                        i11 = i18;
                        arrayList = arrayList3;
                        z8 = false;
                    }
                    if (z8) {
                        c5099n2 = null;
                        C5144k0 c5144k0 = this.f20728D;
                        c5144k0.f20693a.add(c5154p0);
                        C5165v c5165v = c5154p0.f20719b;
                        if (c5165v == null || (c10843w = c5154p0.f20723f) == null) {
                            z9 = z11;
                        } else {
                            c5154p0.m8480e(true);
                            try {
                                Object[] objArr2 = c10843w.f46105b;
                                int[] iArr = c10843w.f46106c;
                                long[] jArr3 = c10843w.f46104a;
                                int length2 = jArr3.length - 2;
                                if (length2 >= 0) {
                                    Object[] objArr3 = objArr2;
                                    int i24 = 0;
                                    while (true) {
                                        long j10 = jArr3[i24];
                                        Object[] objArr4 = objArr3;
                                        z9 = z11;
                                        if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i25 = 8 - ((~(i24 - length2)) >>> 31);
                                            long j11 = j10;
                                            for (int i26 = 0; i26 < i25; i26++) {
                                                if ((j11 & 255) < 128) {
                                                    int i27 = (i24 << 3) + i26;
                                                    Object obj3 = objArr4[i27];
                                                    int i28 = iArr[i27];
                                                    c5165v.m8629w(obj3);
                                                }
                                                j11 >>= 8;
                                            }
                                            if (i25 != 8) {
                                                break;
                                            }
                                        }
                                        if (i24 == length2) {
                                            break;
                                        }
                                        i24++;
                                        z11 = z9;
                                        objArr3 = objArr4;
                                    }
                                } else {
                                    z9 = z11;
                                }
                                c5154p0.m8480e(false);
                            } catch (Throwable th) {
                                c5154p0.m8480e(false);
                                throw th;
                            }
                        }
                        c5144k0.f20693a.remove(r2.size() - 1);
                        z11 = z9;
                    } else {
                        this.f20730F.m8322k(i20);
                        int i29 = this.f20730F.f20525g;
                        m8496N(i19, i29, i12);
                        int i30 = (i29 * 5) + 2;
                        int i31 = this.f20730F.f20520b[i30];
                        while (i31 != i12 && !AbstractC5157r.m8597q(this.f20730F.f20520b, i31)) {
                            i31 = this.f20730F.f20520b[(i31 * 5) + 2];
                        }
                        int i32 = AbstractC5157r.m8597q(this.f20730F.f20520b, i31) ? 0 : i9;
                        if (i31 != i29) {
                            int m8529k0 = (m8529k0(i31) - AbstractC5157r.m8599s(this.f20730F.f20520b, i29)) + i32;
                            while (i32 < m8529k0 && i31 != i20) {
                                i31++;
                                while (i31 < i20) {
                                    int[] iArr2 = this.f20730F.f20520b;
                                    int i33 = iArr2[(i31 * 5) + 3] + i31;
                                    if (i20 >= i33) {
                                        i32 += AbstractC5157r.m8597q(iArr2, i31) ? 1 : m8529k0(i31);
                                        i31 = i33;
                                    }
                                }
                                break;
                            }
                        }
                        this.f20750j = i32;
                        this.f20752l = m8491I(i29);
                        int i34 = this.f20730F.f20520b[i30];
                        this.f20740P = m8528k(i34, m8491I(i34), i12, i16);
                        this.f20734J = null;
                        InterfaceC5044e interfaceC5044e = c5154p0.f20721d;
                        if (interfaceC5044e != null) {
                            interfaceC5044e.mo3i(this, 1);
                            c0900b = C0900B.f3255a;
                        } else {
                            c0900b = null;
                        }
                        if (c0900b == null) {
                            throw new IllegalStateException("Invalid restart scope");
                        }
                        this.f20734J = null;
                        C5078C0 c5078c02 = this.f20730F;
                        int i35 = c5078c02.f20520b[i8] + i12;
                        int i36 = c5078c02.f20525g;
                        if (!(i36 >= i12 && i36 <= i35)) {
                            AbstractC5157r.m8546A("Index " + i12 + " is not a parent of " + i36);
                            throw null;
                        }
                        c5078c02.f20527i = i12;
                        c5078c02.f20526h = i35;
                        c5078c02.f20530l = 0;
                        c5078c02.f20531m = 0;
                        i19 = i29;
                        z11 = true;
                        c5099n2 = null;
                    }
                    arrayList2 = arrayList;
                    m8554I = AbstractC5157r.m8554I(this.f20730F.f20525g, arrayList2);
                    if (m8554I < 0) {
                        m8554I = -(m8554I + 1);
                    }
                    if (m8554I < arrayList2.size()) {
                        c5099n3 = (C5099N) arrayList2.get(m8554I);
                        if (c5099n3.f20604b < i14) {
                            arrayList3 = arrayList2;
                            i13 = i8;
                            i15 = i9;
                            i17 = i10;
                            i18 = i11;
                            c5099n = c5099n3;
                        }
                    }
                    c5099n3 = c5099n2;
                    arrayList3 = arrayList2;
                    i13 = i8;
                    i15 = i9;
                    i17 = i10;
                    i18 = i11;
                    c5099n = c5099n3;
                }
            }
            i9 = i15;
            i10 = i17;
            i11 = i18;
            arrayList = arrayList3;
            z8 = true;
            if (z8) {
            }
            arrayList2 = arrayList;
            m8554I = AbstractC5157r.m8554I(this.f20730F.f20525g, arrayList2);
            if (m8554I < 0) {
            }
            if (m8554I < arrayList2.size()) {
            }
            c5099n3 = c5099n2;
            arrayList3 = arrayList2;
            i13 = i8;
            i15 = i9;
            i17 = i10;
            i18 = i11;
            c5099n = c5099n3;
        }
        int i37 = i15;
        int i38 = i17;
        int i39 = i18;
        if (z11) {
            m8496N(i19, i12, i12);
            this.f20730F.m8324m();
            int m8529k02 = m8529k0(i12);
            this.f20750j = i37 + m8529k02;
            this.f20751k = i38 + m8529k02;
            this.f20752l = i39;
        } else {
            m8499R();
        }
        this.f20740P = i16;
        this.f20729E = z10;
    }

    /* renamed from: L */
    public final void m8494L() {
        m8482P(this.f20730F.f20525g, 0, this, false);
        C5582b c5582b = this.f20736L;
        c5582b.m9233c();
        c5582b.m9234d(false);
        C5155q c5155q = c5582b.f22386a;
        C5078C0 c5078c0 = c5155q.f20730F;
        if (c5078c0.f20521c > 0) {
            int i8 = c5078c0.f20527i;
            C1412v c1412v = c5582b.f22389d;
            int i9 = c1412v.f4925b;
            if ((i9 > 0 ? c1412v.f4924a[i9 - 1] : -2) != i8) {
                if (!c5582b.f22388c && c5582b.f22390e) {
                    c5582b.m9234d(false);
                    C5581a c5581a = c5582b.f22387b;
                    c5581a.getClass();
                    c5581a.f22385e.m9229p0(C5592l.f22408c);
                    c5582b.f22388c = true;
                }
                if (i8 > 0) {
                    C5127c m8312a = c5078c0.m8312a(i8);
                    c1412v.m3100b(i8);
                    c5582b.m9234d(false);
                    C5581a c5581a2 = c5582b.f22387b;
                    c5581a2.getClass();
                    C5591k c5591k = C5591k.f22407c;
                    C5580E c5580e = c5581a2.f22385e;
                    c5580e.m9230q0(c5591k);
                    AbstractC3487a.m6329e0(c5580e, 0, m8312a);
                    int i10 = c5580e.f22383k;
                    int i11 = c5591k.f22371a;
                    int m9223j0 = C5580E.m9223j0(c5580e, i11);
                    int i12 = c5591k.f22372b;
                    if (i10 != m9223j0 || c5580e.f22384l != C5580E.m9223j0(c5580e, i12)) {
                        StringBuilder sb = new StringBuilder();
                        int i13 = 0;
                        for (int i14 = 0; i14 < i11; i14++) {
                            if (((1 << i14) & c5580e.f22383k) != 0) {
                                if (i13 > 0) {
                                    sb.append(", ");
                                }
                                sb.append(c5591k.mo9193b(i14));
                                i13++;
                            }
                        }
                        String sb2 = sb.toString();
                        StringBuilder m8451v = AbstractC5147m.m8451v(sb2, "StringBuilder().apply(builderAction).toString()");
                        int i15 = 0;
                        for (int i16 = 0; i16 < i12; i16++) {
                            if (((1 << i16) & c5580e.f22384l) != 0) {
                                if (i13 > 0) {
                                    m8451v.append(", ");
                                }
                                m8451v.append(c5591k.mo9194c(i16));
                                i15++;
                            }
                        }
                        String sb3 = m8451v.toString();
                        AbstractC5444k.m9027g(sb3, "StringBuilder().apply(builderAction).toString()");
                        StringBuilder sb4 = new StringBuilder("Error while pushing ");
                        sb4.append(c5591k);
                        sb4.append(". Not all arguments were provided. Missing ");
                        AbstractC5147m.m8425D(sb4, i13, " int arguments (", sb2, ") and ");
                        AbstractC5147m.m8429H(sb4, i15, " object arguments (", sb3, ").");
                        throw null;
                    }
                    c5582b.f22388c = true;
                }
            }
        }
        C5581a c5581a3 = c5582b.f22387b;
        c5581a3.getClass();
        c5581a3.f22385e.m9229p0(C5599s.f22419c);
        int i17 = c5582b.f22391f;
        C5078C0 c5078c02 = c5155q.f20730F;
        c5582b.f22391f = c5078c02.f20520b[(c5078c02.f20525g * 5) + 3] + i17;
    }

    /* renamed from: M */
    public final void m8495M(InterfaceC5142j0 interfaceC5142j0) {
        C0307x c0307x = this.f20761u;
        if (c0307x == null) {
            c0307x = new C0307x(10);
            this.f20761u = c0307x;
        }
        ((SparseArray) c0307x.f990n).put(this.f20730F.f20525g, interfaceC5142j0);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0081 A[SYNTHETIC] */
    /* renamed from: N */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m8496N(int i8, int i9, int i10) {
        int[] iArr;
        C5078C0 c5078c0 = this.f20730F;
        if (i8 != i9) {
            if (i8 != i10 && i9 != i10) {
                int[] iArr2 = c5078c0.f20520b;
                int i11 = iArr2[(i8 * 5) + 2];
                if (i11 == i9) {
                    i10 = i9;
                } else {
                    int i12 = iArr2[(i9 * 5) + 2];
                    if (i12 != i8) {
                        if (i11 == i12) {
                            i10 = i11;
                        } else {
                            int i13 = i8;
                            int i14 = 0;
                            while (true) {
                                iArr = c5078c0.f20520b;
                                if (i13 <= 0 || i13 == i10) {
                                    break;
                                }
                                i13 = AbstractC5157r.m8600t(iArr, i13);
                                i14++;
                            }
                            int i15 = i9;
                            int i16 = 0;
                            while (i15 > 0 && i15 != i10) {
                                i15 = AbstractC5157r.m8600t(iArr, i15);
                                i16++;
                            }
                            int i17 = i14 - i16;
                            int i18 = i8;
                            for (int i19 = 0; i19 < i17; i19++) {
                                i18 = iArr2[(i18 * 5) + 2];
                            }
                            int i20 = i16 - i14;
                            int i21 = i9;
                            for (int i22 = 0; i22 < i20; i22++) {
                                i21 = iArr2[(i21 * 5) + 2];
                            }
                            i10 = i18;
                            for (int i23 = i21; i10 != i23; i23 = iArr2[(i23 * 5) + 2]) {
                                i10 = iArr2[(i10 * 5) + 2];
                            }
                        }
                    }
                }
            }
            while (i8 > 0 && i8 != i10) {
                if (!AbstractC5157r.m8597q(c5078c0.f20520b, i8)) {
                    this.f20736L.m9231a();
                }
                i8 = c5078c0.f20520b[(i8 * 5) + 2];
            }
            m8535p(i9, i10);
        }
        i10 = i8;
        while (i8 > 0) {
            if (!AbstractC5157r.m8597q(c5078c0.f20520b, i8)) {
            }
            i8 = c5078c0.f20520b[(i8 * 5) + 2];
        }
        m8535p(i9, i10);
    }

    /* renamed from: O */
    public final Object m8497O() {
        boolean z8 = this.f20739O;
        C5112U c5112u = C5145l.f20694a;
        if (!z8) {
            Object m8319h = this.f20730F.m8319h();
            if (!this.f20764x || (m8319h instanceof C5149n)) {
                return m8319h instanceof C5172y0 ? ((C5172y0) m8319h).f20859a : m8319h;
            }
        } else if (this.f20757q) {
            AbstractC5157r.m8546A("A call to createNode(), emitNode() or useNode() expected");
            throw null;
        }
        return c5112u;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00bb  */
    /* renamed from: Q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m8498Q() {
        int rotateLeft;
        if (this.f20758r.isEmpty()) {
            this.f20751k = this.f20730F.m8323l() + this.f20751k;
            return;
        }
        C5078C0 c5078c0 = this.f20730F;
        int m8317f = c5078c0.m8317f();
        int i8 = c5078c0.f20525g;
        int i9 = c5078c0.f20526h;
        int[] iArr = c5078c0.f20520b;
        Object m8321j = i8 < i9 ? c5078c0.m8321j(iArr, i8) : null;
        Object m8316e = c5078c0.m8316e();
        int i10 = this.f20752l;
        C5112U c5112u = C5145l.f20694a;
        if (m8321j != null) {
            rotateLeft = Integer.rotateLeft((m8321j instanceof Enum ? ((Enum) m8321j).ordinal() : m8321j.hashCode()) ^ Integer.rotateLeft(this.f20740P, 3), 3);
        } else {
            if (m8316e != null && m8317f == 207 && !m8316e.equals(c5112u)) {
                this.f20740P = Integer.rotateLeft(m8316e.hashCode() ^ Integer.rotateLeft(this.f20740P, 3), 3) ^ i10;
                m8505X(null, AbstractC5157r.m8597q(iArr, c5078c0.f20525g));
                m8493K();
                c5078c0.m8315d();
                if (m8321j == null) {
                    if (m8321j instanceof Enum) {
                        this.f20740P = Integer.rotateRight(((Enum) m8321j).ordinal() ^ Integer.rotateRight(this.f20740P, 3), 3);
                        return;
                    } else {
                        this.f20740P = Integer.rotateRight(m8321j.hashCode() ^ Integer.rotateRight(this.f20740P, 3), 3);
                        return;
                    }
                }
                if (m8316e == null || m8317f != 207 || m8316e.equals(c5112u)) {
                    this.f20740P = Integer.rotateRight(Integer.rotateRight(this.f20740P ^ i10, 3) ^ m8317f, 3);
                    return;
                } else {
                    this.f20740P = Integer.rotateRight(m8316e.hashCode() ^ Integer.rotateRight(this.f20740P ^ i10, 3), 3);
                    return;
                }
            }
            rotateLeft = Integer.rotateLeft(Integer.rotateLeft(this.f20740P, 3) ^ m8317f, 3) ^ i10;
        }
        this.f20740P = rotateLeft;
        m8505X(null, AbstractC5157r.m8597q(iArr, c5078c0.f20525g));
        m8493K();
        c5078c0.m8315d();
        if (m8321j == null) {
        }
    }

    /* renamed from: R */
    public final void m8499R() {
        C5078C0 c5078c0 = this.f20730F;
        int i8 = c5078c0.f20527i;
        this.f20751k = i8 >= 0 ? AbstractC5157r.m8599s(c5078c0.f20520b, i8) : 0;
        this.f20730F.m8324m();
    }

    /* renamed from: S */
    public final void m8500S() {
        if (this.f20751k != 0) {
            AbstractC5157r.m8546A("No nodes can be emitted before calling skipAndEndGroup");
            throw null;
        }
        C5154p0 m8484B = m8484B();
        if (m8484B != null) {
            m8484B.f20718a |= 16;
        }
        if (this.f20758r.isEmpty()) {
            m8499R();
        } else {
            m8493K();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x04cf  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0151  */
    /* JADX WARN: Type inference failed for: r4v4, types: [W.j0] */
    /* renamed from: T */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m8501T(Object obj, int i8, Object obj2, int i9) {
        int rotateLeft;
        Throwable th;
        int i10;
        C5140i0 c5140i0;
        boolean z8;
        C5140i0 c5140i02;
        Object obj3;
        Object[] objArr;
        long[] jArr;
        Object[] objArr2;
        long[] jArr2;
        boolean z9;
        C5596p c5596p;
        int i11;
        int i12;
        int m9223j0;
        int i13;
        int i14;
        int i15;
        Object[] objArr3;
        Object[] objArr4;
        char c6;
        C5155q c5155q = this;
        Object obj4 = obj;
        Throwable th2 = null;
        if (c5155q.f20757q) {
            AbstractC5157r.m8546A("A call to createNode(), emitNode() or useNode() expected");
            throw null;
        }
        int i16 = c5155q.f20752l;
        C5112U c5112u = C5145l.f20694a;
        if (obj4 != null) {
            rotateLeft = Integer.rotateLeft((obj4 instanceof Enum ? ((Enum) obj4).ordinal() : obj4.hashCode()) ^ Integer.rotateLeft(c5155q.f20740P, 3), 3);
        } else {
            if (obj2 != null && i8 == 207 && !obj2.equals(c5112u)) {
                c5155q.f20740P = i16 ^ Integer.rotateLeft(obj2.hashCode() ^ Integer.rotateLeft(c5155q.f20740P, 3), 3);
                if (obj4 == null) {
                    c5155q.f20752l++;
                }
                boolean z10 = i9 == 0;
                if (!c5155q.f20739O) {
                    c5155q.f20730F.f20529k++;
                    C5084F0 c5084f0 = c5155q.f20732H;
                    int i17 = c5084f0.f20576t;
                    if (z10) {
                        c5084f0.m8346H(c5112u, true, c5112u, i8);
                    } else if (obj2 != null) {
                        if (obj4 == null) {
                            obj4 = c5112u;
                        }
                        c5084f0.m8346H(obj4, false, obj2, i8);
                    } else {
                        if (obj4 == null) {
                            obj4 = c5112u;
                        }
                        c5084f0.m8346H(obj4, false, c5112u, i8);
                    }
                    C5140i0 c5140i03 = c5155q.f20749i;
                    if (c5140i03 != null) {
                        int i18 = (-2) - i17;
                        C5103P c5103p = new C5103P(-1, i8, i18, -1);
                        c5140i03.f20690e.m17427i(i18, new C5093K(-1, c5155q.f20750j - c5140i03.f20687b, 0));
                        c5140i03.f20689d.add(c5103p);
                    }
                    c5155q.m8543x(z10, null);
                    return;
                }
                boolean z11 = i9 == 1 && c5155q.f20764x;
                if (c5155q.f20749i == null) {
                    int m8317f = c5155q.f20730F.m8317f();
                    if (!z11 && m8317f == i8) {
                        C5078C0 c5078c0 = c5155q.f20730F;
                        int i19 = c5078c0.f20525g;
                        if (AbstractC5444k.m9023c(obj4, i19 < c5078c0.f20526h ? c5078c0.m8321j(c5078c0.f20520b, i19) : null)) {
                            c5155q.m8505X(obj2, z10);
                        }
                    }
                    C5078C0 c5078c02 = c5155q.f20730F;
                    c5078c02.getClass();
                    ArrayList arrayList = new ArrayList();
                    if (c5078c02.f20529k <= 0) {
                        int i20 = c5078c02.f20525g;
                        while (i20 < c5078c02.f20526h) {
                            int i21 = i20 * 5;
                            int[] iArr = c5078c02.f20520b;
                            Throwable th3 = th2;
                            arrayList.add(new C5103P(c5078c02.m8321j(iArr, i20), iArr[i21], i20, AbstractC5157r.m8597q(iArr, i20) ? 1 : AbstractC5157r.m8599s(iArr, i20)));
                            i20 += iArr[i21 + 3];
                            th2 = th3;
                        }
                    }
                    th = th2;
                    i10 = -1;
                    c5155q.f20749i = new C5140i0(c5155q.f20750j, arrayList);
                    c5140i0 = c5155q.f20749i;
                    if (c5140i0 == null) {
                        Object c5101o = obj4 != null ? new C5101O(Integer.valueOf(i8), obj4) : Integer.valueOf(i8);
                        C10846z c10846z = ((C5120Y) c5140i0.f20691f.getValue()).f20654a;
                        Object m17466e = c10846z.m17466e(c5101o);
                        if (m17466e != null) {
                            if (!(m17466e instanceof List) || ((m17466e instanceof InterfaceC5668a) && !(m17466e instanceof InterfaceC5670c))) {
                                c10846z.m17468g(c5101o);
                                obj3 = m17466e;
                            } else {
                                List m9008b = AbstractC5433A.m9008b(m17466e);
                                obj3 = m9008b.remove(0);
                                if (m9008b.isEmpty()) {
                                    c10846z.m17468g(c5101o);
                                }
                            }
                            AbstractC5444k.m9026f(obj3, "null cannot be cast to non-null type V of androidx.compose.runtime.MutableScatterMultiMap.pop_impl$lambda$1");
                        } else {
                            obj3 = th;
                        }
                        C5103P c5103p2 = (C5103P) obj3;
                        ArrayList arrayList2 = c5140i0.f20689d;
                        C10838r c10838r = c5140i0.f20690e;
                        int i22 = c5140i0.f20687b;
                        if (z11 || c5103p2 == null) {
                            z8 = z10;
                            c5155q.f20730F.f20529k++;
                            c5155q.f20739O = true;
                            c5155q.f20734J = th;
                            if (c5155q.f20732H.f20579w) {
                                C5084F0 m8329k = c5155q.f20731G.m8329k();
                                c5155q.f20732H = m8329k;
                                m8329k.m8342D();
                                c5155q.f20733I = false;
                                c5155q.f20734J = null;
                            }
                            c5155q.f20732H.m8354d();
                            C5084F0 c5084f02 = c5155q.f20732H;
                            int i23 = c5084f02.f20576t;
                            if (z8) {
                                c5084f02.m8346H(c5112u, true, c5112u, i8);
                            } else if (obj2 != null) {
                                if (obj4 == null) {
                                    obj4 = c5112u;
                                }
                                c5084f02.m8346H(obj4, false, obj2, i8);
                            } else {
                                if (obj4 == null) {
                                    obj4 = c5112u;
                                }
                                c5084f02.m8346H(obj4, false, c5112u, i8);
                            }
                            c5155q.f20737M = c5155q.f20732H.m8352b(i23);
                            int i24 = (-2) - i23;
                            C5103P c5103p3 = new C5103P(Integer.valueOf(i10), i8, i24, -1);
                            c10838r.m17427i(i24, new C5093K(-1, c5155q.f20750j - i22, 0));
                            arrayList2.add(c5103p3);
                            c5140i02 = new C5140i0(z8 ? 0 : c5155q.f20750j, new ArrayList());
                            c5155q.m8543x(z8, c5140i02);
                            return;
                        }
                        arrayList2.add(c5103p2);
                        int i25 = c5103p2.f20618c;
                        C5093K c5093k = (C5093K) c10838r.m17424f(i25);
                        c5155q.f20750j = (c5093k != null ? c5093k.f20589b : -1) + i22;
                        C5093K c5093k2 = (C5093K) c10838r.m17424f(i25);
                        int i26 = c5093k2 != null ? c5093k2.f20588a : -1;
                        int i27 = c5140i0.f20688c;
                        int i28 = i26 - i27;
                        if (i26 > i27) {
                            Object[] objArr5 = c10838r.f46078c;
                            long[] jArr3 = c10838r.f46076a;
                            int length = jArr3.length - 2;
                            if (length >= 0) {
                                int i29 = 0;
                                while (true) {
                                    long j8 = jArr3[i29];
                                    if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i30 = 8 - ((~(i29 - length)) >>> 31);
                                        int i31 = 0;
                                        while (i31 < i30) {
                                            if ((j8 & 255) < 128) {
                                                c6 = '\b';
                                                C5093K c5093k3 = (C5093K) objArr5[(i29 << 3) + i31];
                                                objArr4 = objArr5;
                                                int i32 = c5093k3.f20588a;
                                                if (i32 == i26) {
                                                    c5093k3.f20588a = i27;
                                                } else if (i27 <= i32 && i32 < i26) {
                                                    c5093k3.f20588a = i32 + 1;
                                                }
                                            } else {
                                                objArr4 = objArr5;
                                                c6 = '\b';
                                            }
                                            j8 >>= c6;
                                            i31++;
                                            objArr5 = objArr4;
                                        }
                                        objArr3 = objArr5;
                                        if (i30 != 8) {
                                            break;
                                        }
                                    } else {
                                        objArr3 = objArr5;
                                    }
                                    if (i29 == length) {
                                        break;
                                    }
                                    i29++;
                                    objArr5 = objArr3;
                                }
                            }
                        } else if (i27 > i26) {
                            Object[] objArr6 = c10838r.f46078c;
                            long[] jArr4 = c10838r.f46076a;
                            int length2 = jArr4.length - 2;
                            if (length2 >= 0) {
                                int i33 = 0;
                                while (true) {
                                    long j9 = jArr4[i33];
                                    if ((((~j9) << 7) & j9 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i34 = 8 - ((~(i33 - length2)) >>> 31);
                                        int i35 = 0;
                                        while (i35 < i34) {
                                            if ((j9 & 255) < 128) {
                                                C5093K c5093k4 = (C5093K) objArr6[(i33 << 3) + i35];
                                                objArr2 = objArr6;
                                                int i36 = c5093k4.f20588a;
                                                if (i36 == i26) {
                                                    c5093k4.f20588a = i27;
                                                } else {
                                                    jArr2 = jArr4;
                                                    if (i26 + 1 <= i36 && i36 < i27) {
                                                        c5093k4.f20588a = i36 - 1;
                                                    }
                                                    j9 >>= 8;
                                                    i35++;
                                                    objArr6 = objArr2;
                                                    jArr4 = jArr2;
                                                }
                                            } else {
                                                objArr2 = objArr6;
                                            }
                                            jArr2 = jArr4;
                                            j9 >>= 8;
                                            i35++;
                                            objArr6 = objArr2;
                                            jArr4 = jArr2;
                                        }
                                        objArr = objArr6;
                                        jArr = jArr4;
                                        if (i34 != 8) {
                                            break;
                                        }
                                    } else {
                                        objArr = objArr6;
                                        jArr = jArr4;
                                    }
                                    if (i33 == length2) {
                                        break;
                                    }
                                    i33++;
                                    objArr6 = objArr;
                                    jArr4 = jArr;
                                }
                            }
                        }
                        C5582b c5582b = c5155q.f20736L;
                        int i37 = c5582b.f22391f;
                        C5155q c5155q2 = c5582b.f22386a;
                        c5582b.f22391f = (i25 - c5155q2.f20730F.f20525g) + i37;
                        c5155q.f20730F.m8322k(i25);
                        if (i28 > 0) {
                            c5582b.m9234d(false);
                            C5078C0 c5078c03 = c5155q2.f20730F;
                            if (c5078c03.f20521c > 0) {
                                int i38 = c5078c03.f20527i;
                                C1412v c1412v = c5582b.f22389d;
                                int i39 = c1412v.f4925b;
                                if ((i39 > 0 ? c1412v.f4924a[i39 - 1] : -2) != i38) {
                                    if (!c5582b.f22388c && c5582b.f22390e) {
                                        c5582b.m9234d(false);
                                        C5581a c5581a = c5582b.f22387b;
                                        c5581a.getClass();
                                        c5581a.f22385e.m9229p0(C5592l.f22408c);
                                        c5582b.f22388c = true;
                                    }
                                    if (i38 > 0) {
                                        C5127c m8312a = c5078c03.m8312a(i38);
                                        c1412v.m3100b(i38);
                                        c5582b.m9234d(false);
                                        C5581a c5581a2 = c5582b.f22387b;
                                        c5581a2.getClass();
                                        C5591k c5591k = C5591k.f22407c;
                                        C5580E c5580e = c5581a2.f22385e;
                                        c5580e.m9230q0(c5591k);
                                        AbstractC3487a.m6329e0(c5580e, 0, m8312a);
                                        int i40 = c5580e.f22383k;
                                        int i41 = c5591k.f22371a;
                                        int m9223j02 = C5580E.m9223j0(c5580e, i41);
                                        z9 = z10;
                                        int i42 = c5591k.f22372b;
                                        if (i40 != m9223j02 || c5580e.f22384l != C5580E.m9223j0(c5580e, i42)) {
                                            int i43 = 1;
                                            StringBuilder sb = new StringBuilder();
                                            int i44 = 0;
                                            int i45 = 0;
                                            while (i44 < i41) {
                                                if (((i43 << i44) & c5580e.f22383k) != 0) {
                                                    if (i45 > 0) {
                                                        sb.append(", ");
                                                    }
                                                    sb.append(c5591k.mo9193b(i44));
                                                    i45++;
                                                }
                                                i44++;
                                                i43 = 1;
                                            }
                                            String sb2 = sb.toString();
                                            StringBuilder m8451v = AbstractC5147m.m8451v(sb2, "StringBuilder().apply(builderAction).toString()");
                                            int i46 = 0;
                                            int i47 = 0;
                                            while (i46 < i42) {
                                                int i48 = i42;
                                                if (((1 << i46) & c5580e.f22384l) != 0) {
                                                    if (i45 > 0) {
                                                        m8451v.append(", ");
                                                    }
                                                    m8451v.append(c5591k.mo9194c(i46));
                                                    i47++;
                                                }
                                                i46++;
                                                i42 = i48;
                                            }
                                            String sb3 = m8451v.toString();
                                            AbstractC5444k.m9027g(sb3, "StringBuilder().apply(builderAction).toString()");
                                            StringBuilder sb4 = new StringBuilder("Error while pushing ");
                                            sb4.append(c5591k);
                                            sb4.append(". Not all arguments were provided. Missing ");
                                            AbstractC5147m.m8425D(sb4, i45, " int arguments (", sb2, ") and ");
                                            AbstractC5147m.m8429H(sb4, i47, " object arguments (", sb3, ").");
                                            throw th;
                                        }
                                        c5582b.f22388c = true;
                                        C5581a c5581a3 = c5582b.f22387b;
                                        c5581a3.getClass();
                                        c5596p = C5596p.f22416c;
                                        C5580E c5580e2 = c5581a3.f22385e;
                                        c5580e2.m9230q0(c5596p);
                                        AbstractC3487a.m6327d0(c5580e2, 0, i28);
                                        i11 = c5580e2.f22383k;
                                        i12 = c5596p.f22371a;
                                        m9223j0 = C5580E.m9223j0(c5580e2, i12);
                                        i13 = c5596p.f22372b;
                                        if (i11 == m9223j0 || c5580e2.f22384l != C5580E.m9223j0(c5580e2, i13)) {
                                            StringBuilder sb5 = new StringBuilder();
                                            i14 = 0;
                                            int i49 = 0;
                                            while (i14 < i12) {
                                                int i50 = i12;
                                                if ((c5580e2.f22383k & (1 << i14)) != 0) {
                                                    if (i49 > 0) {
                                                        sb5.append(", ");
                                                    }
                                                    sb5.append(c5596p.mo9193b(i14));
                                                    i49++;
                                                }
                                                i14++;
                                                i12 = i50;
                                            }
                                            String sb6 = sb5.toString();
                                            StringBuilder m8451v2 = AbstractC5147m.m8451v(sb6, "StringBuilder().apply(builderAction).toString()");
                                            i15 = 0;
                                            int i51 = 0;
                                            while (i15 < i13) {
                                                int i52 = i13;
                                                if (((1 << i15) & c5580e2.f22384l) != 0) {
                                                    if (i49 > 0) {
                                                        m8451v2.append(", ");
                                                    }
                                                    m8451v2.append(c5596p.mo9194c(i15));
                                                    i51++;
                                                }
                                                i15++;
                                                i13 = i52;
                                            }
                                            String sb7 = m8451v2.toString();
                                            AbstractC5444k.m9027g(sb7, "StringBuilder().apply(builderAction).toString()");
                                            StringBuilder sb8 = new StringBuilder("Error while pushing ");
                                            sb8.append(c5596p);
                                            sb8.append(". Not all arguments were provided. Missing ");
                                            AbstractC5147m.m8425D(sb8, i49, " int arguments (", sb6, ") and ");
                                            AbstractC5147m.m8429H(sb8, i51, " object arguments (", sb7, ").");
                                            throw th;
                                        }
                                        z8 = z9;
                                    }
                                }
                            }
                            z9 = z10;
                            C5581a c5581a32 = c5582b.f22387b;
                            c5581a32.getClass();
                            c5596p = C5596p.f22416c;
                            C5580E c5580e22 = c5581a32.f22385e;
                            c5580e22.m9230q0(c5596p);
                            AbstractC3487a.m6327d0(c5580e22, 0, i28);
                            i11 = c5580e22.f22383k;
                            i12 = c5596p.f22371a;
                            m9223j0 = C5580E.m9223j0(c5580e22, i12);
                            i13 = c5596p.f22372b;
                            if (i11 == m9223j0) {
                            }
                            StringBuilder sb52 = new StringBuilder();
                            i14 = 0;
                            int i492 = 0;
                            while (i14 < i12) {
                            }
                            String sb62 = sb52.toString();
                            StringBuilder m8451v22 = AbstractC5147m.m8451v(sb62, "StringBuilder().apply(builderAction).toString()");
                            i15 = 0;
                            int i512 = 0;
                            while (i15 < i13) {
                            }
                            String sb72 = m8451v22.toString();
                            AbstractC5444k.m9027g(sb72, "StringBuilder().apply(builderAction).toString()");
                            StringBuilder sb82 = new StringBuilder("Error while pushing ");
                            sb82.append(c5596p);
                            sb82.append(". Not all arguments were provided. Missing ");
                            AbstractC5147m.m8425D(sb82, i492, " int arguments (", sb62, ") and ");
                            AbstractC5147m.m8429H(sb82, i512, " object arguments (", sb72, ").");
                            throw th;
                        }
                        z8 = z10;
                        c5155q = this;
                        c5155q.m8505X(obj2, z8);
                    } else {
                        z8 = z10;
                    }
                    c5140i02 = null;
                    c5155q.m8543x(z8, c5140i02);
                    return;
                }
                th = null;
                i10 = -1;
                c5140i0 = c5155q.f20749i;
                if (c5140i0 == null) {
                }
                c5140i02 = null;
                c5155q.m8543x(z8, c5140i02);
                return;
            }
            rotateLeft = i16 ^ Integer.rotateLeft(Integer.rotateLeft(c5155q.f20740P, 3) ^ i8, 3);
        }
        c5155q.f20740P = rotateLeft;
        if (obj4 == null) {
        }
        if (i9 == 0) {
        }
        if (!c5155q.f20739O) {
        }
    }

    /* renamed from: U */
    public final void m8502U() {
        m8501T(null, -127, null, 0);
    }

    /* renamed from: V */
    public final void m8503V(int i8, C5124a0 c5124a0) {
        m8501T(c5124a0, i8, null, 0);
    }

    /* renamed from: W */
    public final void m8504W(int i8, Object obj) {
        m8501T(obj, i8, null, 0);
    }

    /* renamed from: X */
    public final void m8505X(Object obj, boolean z8) {
        if (z8) {
            C5078C0 c5078c0 = this.f20730F;
            if (c5078c0.f20529k <= 0) {
                if (AbstractC5157r.m8597q(c5078c0.f20520b, c5078c0.f20525g)) {
                    c5078c0.m8325n();
                    return;
                } else {
                    AbstractC5157r.m8583f0("Expected a node group");
                    throw null;
                }
            }
            return;
        }
        if (obj != null && this.f20730F.m8316e() != obj) {
            C5582b c5582b = this.f20736L;
            c5582b.getClass();
            c5582b.m9234d(false);
            C5581a c5581a = c5582b.f22387b;
            c5581a.getClass();
            C5605y c5605y = C5605y.f22425c;
            C5580E c5580e = c5581a.f22385e;
            c5580e.m9230q0(c5605y);
            AbstractC3487a.m6329e0(c5580e, 0, obj);
            int i8 = c5580e.f22383k;
            int i9 = c5605y.f22371a;
            int m9223j0 = C5580E.m9223j0(c5580e, i9);
            int i10 = c5605y.f22372b;
            if (i8 != m9223j0 || c5580e.f22384l != C5580E.m9223j0(c5580e, i10)) {
                StringBuilder sb = new StringBuilder();
                int i11 = 0;
                for (int i12 = 0; i12 < i9; i12++) {
                    if (((1 << i12) & c5580e.f22383k) != 0) {
                        if (i11 > 0) {
                            sb.append(", ");
                        }
                        sb.append(c5605y.mo9193b(i12));
                        i11++;
                    }
                }
                String sb2 = sb.toString();
                StringBuilder m8451v = AbstractC5147m.m8451v(sb2, "StringBuilder().apply(builderAction).toString()");
                int i13 = 0;
                for (int i14 = 0; i14 < i10; i14++) {
                    if (((1 << i14) & c5580e.f22384l) != 0) {
                        if (i11 > 0) {
                            m8451v.append(", ");
                        }
                        m8451v.append(c5605y.mo9194c(i14));
                        i13++;
                    }
                }
                String sb3 = m8451v.toString();
                AbstractC5444k.m9027g(sb3, "StringBuilder().apply(builderAction).toString()");
                StringBuilder sb4 = new StringBuilder("Error while pushing ");
                sb4.append(c5605y);
                sb4.append(". Not all arguments were provided. Missing ");
                AbstractC5147m.m8425D(sb4, i11, " int arguments (", sb2, ") and ");
                AbstractC5147m.m8429H(sb4, i13, " object arguments (", sb3, ").");
                throw null;
            }
        }
        this.f20730F.m8325n();
    }

    /* renamed from: Y */
    public final void m8506Y(int i8) {
        int i9;
        int i10;
        if (this.f20749i != null) {
            m8501T(null, i8, null, 0);
            return;
        }
        if (this.f20757q) {
            AbstractC5157r.m8546A("A call to createNode(), emitNode() or useNode() expected");
            throw null;
        }
        this.f20740P = this.f20752l ^ Integer.rotateLeft(Integer.rotateLeft(this.f20740P, 3) ^ i8, 3);
        this.f20752l++;
        C5078C0 c5078c0 = this.f20730F;
        boolean z8 = this.f20739O;
        C5112U c5112u = C5145l.f20694a;
        if (z8) {
            c5078c0.f20529k++;
            this.f20732H.m8346H(c5112u, false, c5112u, i8);
            m8543x(false, null);
            return;
        }
        if (c5078c0.m8317f() == i8 && ((i10 = c5078c0.f20525g) >= c5078c0.f20526h || !AbstractC5157r.m8596p(c5078c0.f20520b, i10))) {
            c5078c0.m8325n();
            m8543x(false, null);
            return;
        }
        if (c5078c0.f20529k <= 0 && (i9 = c5078c0.f20525g) != c5078c0.f20526h) {
            int i11 = this.f20750j;
            m8494L();
            this.f20736L.m9235e(i11, c5078c0.m8323l());
            AbstractC5157r.m8601u(this.f20758r, i9, c5078c0.f20525g);
        }
        c5078c0.f20529k++;
        this.f20739O = true;
        this.f20734J = null;
        if (this.f20732H.f20579w) {
            C5084F0 m8329k = this.f20731G.m8329k();
            this.f20732H = m8329k;
            m8329k.m8342D();
            this.f20733I = false;
            this.f20734J = null;
        }
        C5084F0 c5084f0 = this.f20732H;
        c5084f0.m8354d();
        int i12 = c5084f0.f20576t;
        c5084f0.m8346H(c5112u, false, c5112u, i8);
        this.f20737M = c5084f0.m8352b(i12);
        m8543x(false, null);
    }

    /* renamed from: Z */
    public final void m8507Z(int i8) {
        m8501T(null, i8, null, 0);
    }

    /* renamed from: a */
    public final void m8508a() {
        m8526j();
        this.f20748h.f20693a.clear();
        this.f20753m.f4925b = 0;
        this.f20759s.f4925b = 0;
        this.f20763w.f4925b = 0;
        this.f20761u = null;
        C5583c c5583c = this.f20738N;
        c5583c.f22399f.m9224k0();
        c5583c.f22398e.m9224k0();
        this.f20740P = 0;
        this.f20766z = 0;
        this.f20757q = false;
        this.f20739O = false;
        this.f20764x = false;
        this.f20729E = false;
        this.f20765y = -1;
        C5078C0 c5078c0 = this.f20730F;
        if (!c5078c0.f20524f) {
            c5078c0.m8314c();
        }
        if (this.f20732H.f20579w) {
            return;
        }
        m8544y();
    }

    /* renamed from: a0 */
    public final C5155q m8509a0(int i8) {
        C5154p0 c5154p0;
        m8506Y(i8);
        boolean z8 = this.f20739O;
        C5165v c5165v = this.f20747g;
        C5144k0 c5144k0 = this.f20728D;
        if (z8) {
            C5154p0 c5154p02 = new C5154p0(c5165v);
            c5144k0.f20693a.add(c5154p02);
            m8527j0(c5154p02);
            c5154p02.f20722e = this.f20725A;
            c5154p02.f20718a &= -17;
            return this;
        }
        ArrayList arrayList = this.f20758r;
        int m8554I = AbstractC5157r.m8554I(this.f20730F.f20527i, arrayList);
        C5099N c5099n = m8554I >= 0 ? (C5099N) arrayList.remove(m8554I) : null;
        Object m8319h = this.f20730F.m8319h();
        if (AbstractC5444k.m9023c(m8319h, C5145l.f20694a)) {
            c5154p0 = new C5154p0(c5165v);
            m8527j0(c5154p0);
        } else {
            AbstractC5444k.m9026f(m8319h, "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl");
            c5154p0 = (C5154p0) m8319h;
        }
        if (c5099n == null) {
            int i9 = c5154p0.f20718a;
            boolean z9 = (i9 & 64) != 0;
            if (z9) {
                c5154p0.f20718a = i9 & (-65);
            }
            if (!z9) {
                c5154p0.f20718a &= -9;
                c5144k0.f20693a.add(c5154p0);
                c5154p0.f20722e = this.f20725A;
                c5154p0.f20718a &= -17;
                return this;
            }
        }
        c5154p0.f20718a |= 8;
        c5144k0.f20693a.add(c5154p0);
        c5154p0.f20722e = this.f20725A;
        c5154p0.f20718a &= -17;
        return this;
    }

    /* renamed from: b */
    public final void m8510b(Object obj, InterfaceC5044e interfaceC5044e) {
        int i8 = 0;
        if (this.f20739O) {
            C5583c c5583c = this.f20738N;
            c5583c.getClass();
            C5606z c5606z = C5606z.f22426c;
            C5580E c5580e = c5583c.f22398e;
            c5580e.m9230q0(c5606z);
            AbstractC3487a.m6329e0(c5580e, 0, obj);
            AbstractC5444k.m9026f(interfaceC5044e, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
            AbstractC5433A.m9010d(2, interfaceC5044e);
            AbstractC3487a.m6329e0(c5580e, 1, interfaceC5044e);
            int i9 = c5580e.f22383k;
            int i10 = c5606z.f22371a;
            int m9223j0 = C5580E.m9223j0(c5580e, i10);
            int i11 = c5606z.f22372b;
            if (i9 == m9223j0 && c5580e.f22384l == C5580E.m9223j0(c5580e, i11)) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            int i12 = 0;
            while (i12 < i10) {
                int i13 = i10;
                if (((1 << i12) & c5580e.f22383k) != 0) {
                    if (i8 > 0) {
                        sb.append(", ");
                    }
                    sb.append(c5606z.mo9193b(i12));
                    i8++;
                }
                i12++;
                i10 = i13;
            }
            String sb2 = sb.toString();
            StringBuilder m8451v = AbstractC5147m.m8451v(sb2, "StringBuilder().apply(builderAction).toString()");
            int i14 = 0;
            int i15 = 0;
            while (i15 < i11) {
                int i16 = i11;
                if (((1 << i15) & c5580e.f22384l) != 0) {
                    if (i8 > 0) {
                        m8451v.append(", ");
                    }
                    m8451v.append(c5606z.mo9194c(i15));
                    i14++;
                }
                i15++;
                i11 = i16;
            }
            String sb3 = m8451v.toString();
            AbstractC5444k.m9027g(sb3, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb4 = new StringBuilder("Error while pushing ");
            sb4.append(c5606z);
            sb4.append(". Not all arguments were provided. Missing ");
            AbstractC5147m.m8425D(sb4, i8, " int arguments (", sb2, ") and ");
            AbstractC5147m.m8429H(sb4, i14, " object arguments (", sb3, ").");
            throw null;
        }
        C5582b c5582b = this.f20736L;
        c5582b.m9232b();
        C5581a c5581a = c5582b.f22387b;
        c5581a.getClass();
        C5606z c5606z2 = C5606z.f22426c;
        C5580E c5580e2 = c5581a.f22385e;
        c5580e2.m9230q0(c5606z2);
        int i17 = 0;
        AbstractC3487a.m6329e0(c5580e2, 0, obj);
        AbstractC5444k.m9026f(interfaceC5044e, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
        AbstractC5433A.m9010d(2, interfaceC5044e);
        AbstractC3487a.m6329e0(c5580e2, 1, interfaceC5044e);
        int i18 = c5580e2.f22383k;
        int i19 = c5606z2.f22371a;
        int m9223j02 = C5580E.m9223j0(c5580e2, i19);
        int i20 = c5606z2.f22372b;
        if (i18 == m9223j02 && c5580e2.f22384l == C5580E.m9223j0(c5580e2, i20)) {
            return;
        }
        StringBuilder sb5 = new StringBuilder();
        for (int i21 = 0; i21 < i19; i21++) {
            if (((1 << i21) & c5580e2.f22383k) != 0) {
                if (i17 > 0) {
                    sb5.append(", ");
                }
                sb5.append(c5606z2.mo9193b(i21));
                i17++;
            }
        }
        String sb6 = sb5.toString();
        StringBuilder m8451v2 = AbstractC5147m.m8451v(sb6, "StringBuilder().apply(builderAction).toString()");
        int i22 = 0;
        int i23 = 0;
        while (i22 < i20) {
            int i24 = i20;
            if (((1 << i22) & c5580e2.f22384l) != 0) {
                if (i17 > 0) {
                    m8451v2.append(", ");
                }
                m8451v2.append(c5606z2.mo9194c(i22));
                i23++;
            }
            i22++;
            i20 = i24;
        }
        String sb7 = m8451v2.toString();
        AbstractC5444k.m9027g(sb7, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb8 = new StringBuilder("Error while pushing ");
        sb8.append(c5606z2);
        sb8.append(". Not all arguments were provided. Missing ");
        AbstractC5147m.m8425D(sb8, i17, " int arguments (", sb6, ") and ");
        AbstractC5147m.m8429H(sb8, i23, " object arguments (", sb7, ").");
        throw null;
    }

    /* renamed from: b0 */
    public final void m8511b0(Object obj) {
        if (!this.f20739O && this.f20730F.m8317f() == 207 && !AbstractC5444k.m9023c(this.f20730F.m8316e(), obj) && this.f20765y < 0) {
            this.f20765y = this.f20730F.f20525g;
            this.f20764x = true;
        }
        m8501T(null, 207, obj, 0);
    }

    /* renamed from: c */
    public final boolean m8512c(double d8) {
        Object m8490H = m8490H();
        if ((m8490H instanceof Double) && d8 == ((Number) m8490H).doubleValue()) {
            return false;
        }
        m8527j0(Double.valueOf(d8));
        return true;
    }

    /* renamed from: c0 */
    public final void m8513c0() {
        m8501T(null, 125, null, 2);
        this.f20757q = true;
    }

    /* renamed from: d */
    public final boolean m8514d(float f8) {
        Object m8490H = m8490H();
        if ((m8490H instanceof Float) && f8 == ((Number) m8490H).floatValue()) {
            return false;
        }
        m8527j0(Float.valueOf(f8));
        return true;
    }

    /* renamed from: d0 */
    public final void m8515d0() {
        this.f20752l = 0;
        C5080D0 c5080d0 = this.f20743c;
        this.f20730F = c5080d0.m8328j();
        m8501T(null, 100, null, 0);
        AbstractC5161t abstractC5161t = this.f20742b;
        abstractC5161t.mo8470m();
        this.f20760t = abstractC5161t.mo8463f();
        this.f20763w.m3100b(this.f20762v ? 1 : 0);
        this.f20762v = m8520g(this.f20760t);
        this.f20734J = null;
        if (!this.f20756p) {
            this.f20756p = abstractC5161t.mo8461d();
        }
        if (!this.f20726B) {
            this.f20726B = abstractC5161t.mo8462e();
        }
        Set set = (Set) AbstractC5157r.m8569X(this.f20760t, AbstractC7526b.f30996a);
        if (set != null) {
            set.add(c5080d0);
            abstractC5161t.mo8467j(set);
        }
        m8501T(null, abstractC5161t.mo8464g(), null, 0);
    }

    /* renamed from: e */
    public final boolean m8516e(int i8) {
        Object m8490H = m8490H();
        if ((m8490H instanceof Integer) && i8 == ((Number) m8490H).intValue()) {
            return false;
        }
        m8527j0(Integer.valueOf(i8));
        return true;
    }

    /* renamed from: e0 */
    public final boolean m8517e0(C5154p0 c5154p0, Object obj) {
        C5127c c5127c = c5154p0.f20720c;
        if (c5127c == null) {
            return false;
        }
        int m8326a = this.f20730F.f20519a.m8326a(c5127c);
        if (!this.f20729E || m8326a < this.f20730F.f20525g) {
            return false;
        }
        ArrayList arrayList = this.f20758r;
        int m8554I = AbstractC5157r.m8554I(m8326a, arrayList);
        if (m8554I < 0) {
            int i8 = -(m8554I + 1);
            if (!(obj instanceof C5083F)) {
                obj = null;
            }
            arrayList.add(i8, new C5099N(c5154p0, m8326a, obj));
            return true;
        }
        C5099N c5099n = (C5099N) arrayList.get(m8554I);
        if (!(obj instanceof C5083F)) {
            c5099n.f20605c = null;
            return true;
        }
        Object obj2 = c5099n.f20605c;
        if (obj2 == null) {
            c5099n.f20605c = obj;
            return true;
        }
        if (obj2 instanceof C10812C) {
            ((C10812C) obj2).m17351a(obj);
            return true;
        }
        int i9 = AbstractC10816G.f46022a;
        C10812C c10812c = new C10812C(2);
        c10812c.f46015b[c10812c.m17354d(obj2)] = obj2;
        c10812c.f46015b[c10812c.m17354d(obj)] = obj;
        c5099n.f20605c = c10812c;
        return true;
    }

    /* renamed from: f */
    public final boolean m8518f(long j8) {
        Object m8490H = m8490H();
        if ((m8490H instanceof Long) && j8 == ((Number) m8490H).longValue()) {
            return false;
        }
        m8527j0(Long.valueOf(j8));
        return true;
    }

    /* renamed from: f0 */
    public final void m8519f0(int i8, int i9) {
        if (m8529k0(i8) != i9) {
            if (i8 < 0) {
                C10836p c10836p = this.f20755o;
                if (c10836p == null) {
                    c10836p = new C10836p();
                    this.f20755o = c10836p;
                }
                c10836p.m17412g(i8, i9);
                return;
            }
            int[] iArr = this.f20754n;
            if (iArr == null) {
                int i10 = this.f20730F.f20521c;
                int[] iArr2 = new int[i10];
                Arrays.fill(iArr2, 0, i10, -1);
                this.f20754n = iArr2;
                iArr = iArr2;
            }
            iArr[i8] = i9;
        }
    }

    /* renamed from: g */
    public final boolean m8520g(Object obj) {
        if (AbstractC5444k.m9023c(m8490H(), obj)) {
            return false;
        }
        m8527j0(obj);
        return true;
    }

    /* renamed from: g0 */
    public final void m8521g0(int i8, int i9) {
        int m8529k0 = m8529k0(i8);
        if (m8529k0 != i9) {
            int i10 = i9 - m8529k0;
            C5144k0 c5144k0 = this.f20748h;
            int size = c5144k0.f20693a.size() - 1;
            while (i8 != -1) {
                int m8529k02 = m8529k0(i8) + i10;
                m8519f0(i8, m8529k02);
                int i11 = size;
                while (true) {
                    if (-1 < i11) {
                        C5140i0 c5140i0 = (C5140i0) c5144k0.f20693a.get(i11);
                        if (c5140i0 != null && c5140i0.m8396a(i8, m8529k02)) {
                            size = i11 - 1;
                            break;
                        }
                        i11--;
                    } else {
                        break;
                    }
                }
                if (i8 < 0) {
                    i8 = this.f20730F.f20527i;
                } else if (AbstractC5157r.m8597q(this.f20730F.f20520b, i8)) {
                    return;
                } else {
                    i8 = AbstractC5157r.m8600t(this.f20730F.f20520b, i8);
                }
            }
        }
    }

    /* renamed from: h */
    public final boolean m8522h(boolean z8) {
        Object m8490H = m8490H();
        if ((m8490H instanceof Boolean) && z8 == ((Boolean) m8490H).booleanValue()) {
            return false;
        }
        m8527j0(Boolean.valueOf(z8));
        return true;
    }

    /* renamed from: h0 */
    public final C6932e m8523h0(InterfaceC5142j0 interfaceC5142j0, C6932e c6932e) {
        C6932e c6932e2 = (C6932e) interfaceC5142j0;
        c6932e2.getClass();
        C6931d c6931d = new C6931d(c6932e2);
        c6931d.f27769s = c6932e2;
        c6931d.putAll(c6932e);
        C6932e mo9607b = c6931d.mo9607b();
        m8503V(204, AbstractC5157r.f20777d);
        m8490H();
        m8527j0(mo9607b);
        m8490H();
        m8527j0(c6932e);
        m8536q(false);
        return mo9607b;
    }

    /* renamed from: i */
    public final boolean m8524i(Object obj) {
        if (m8490H() == obj) {
            return false;
        }
        m8527j0(obj);
        return true;
    }

    /* renamed from: i0 */
    public final void m8525i0(Object obj) {
        int i8;
        C5078C0 c5078c0;
        int i9;
        C5084F0 c5084f0;
        if (obj instanceof InterfaceC5170x0) {
            C5127c c5127c = null;
            if (this.f20739O) {
                C5581a c5581a = this.f20736L.f22387b;
                c5581a.getClass();
                C5598r c5598r = C5598r.f22418c;
                C5580E c5580e = c5581a.f22385e;
                c5580e.m9230q0(c5598r);
                AbstractC3487a.m6329e0(c5580e, 0, (InterfaceC5170x0) obj);
                int i10 = c5580e.f22383k;
                int i11 = c5598r.f22371a;
                int m9223j0 = C5580E.m9223j0(c5580e, i11);
                int i12 = c5598r.f22372b;
                if (i10 != m9223j0 || c5580e.f22384l != C5580E.m9223j0(c5580e, i12)) {
                    StringBuilder sb = new StringBuilder();
                    int i13 = 0;
                    for (int i14 = 0; i14 < i11; i14++) {
                        if (((1 << i14) & c5580e.f22383k) != 0) {
                            if (i13 > 0) {
                                sb.append(", ");
                            }
                            sb.append(c5598r.mo9193b(i14));
                            i13++;
                        }
                    }
                    String sb2 = sb.toString();
                    StringBuilder m8451v = AbstractC5147m.m8451v(sb2, "StringBuilder().apply(builderAction).toString()");
                    int i15 = 0;
                    for (int i16 = 0; i16 < i12; i16++) {
                        if (((1 << i16) & c5580e.f22384l) != 0) {
                            if (i13 > 0) {
                                m8451v.append(", ");
                            }
                            m8451v.append(c5598r.mo9194c(i16));
                            i15++;
                        }
                    }
                    String sb3 = m8451v.toString();
                    AbstractC5444k.m9027g(sb3, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb4 = new StringBuilder("Error while pushing ");
                    sb4.append(c5598r);
                    sb4.append(". Not all arguments were provided. Missing ");
                    AbstractC5147m.m8425D(sb4, i13, " int arguments (", sb2, ") and ");
                    AbstractC5147m.m8429H(sb4, i15, " object arguments (", sb3, ").");
                    throw null;
                }
            }
            this.f20744d.add(obj);
            InterfaceC5170x0 interfaceC5170x0 = (InterfaceC5170x0) obj;
            if (this.f20739O) {
                C5084F0 c5084f02 = this.f20732H;
                int i17 = c5084f02.f20576t;
                if (i17 > c5084f02.f20578v + 1) {
                    int i18 = i17 - 1;
                    int m8373x = c5084f02.m8373x(c5084f02.f20558b, i18);
                    while (true) {
                        i9 = i18;
                        i18 = m8373x;
                        c5084f0 = this.f20732H;
                        if (i18 == c5084f0.f20578v || i18 < 0) {
                            break;
                        } else {
                            m8373x = c5084f0.m8373x(c5084f0.f20558b, i18);
                        }
                    }
                    c5127c = c5084f0.m8352b(i9);
                }
            } else {
                C5078C0 c5078c02 = this.f20730F;
                int i19 = c5078c02.f20525g;
                if (i19 > c5078c02.f20527i + 1) {
                    int i20 = i19 - 1;
                    int i21 = c5078c02.f20520b[(i20 * 5) + 2];
                    while (true) {
                        i8 = i20;
                        i20 = i21;
                        c5078c0 = this.f20730F;
                        if (i20 == c5078c0.f20527i || i20 < 0) {
                            break;
                        } else {
                            i21 = c5078c0.f20520b[(i20 * 5) + 2];
                        }
                    }
                    c5127c = c5078c0.m8312a(i8);
                }
            }
            C5172y0 c5172y0 = new C5172y0();
            c5172y0.f20859a = interfaceC5170x0;
            c5172y0.f20860b = c5127c;
            obj = c5172y0;
        }
        m8527j0(obj);
    }

    /* renamed from: j */
    public final void m8526j() {
        this.f20749i = null;
        this.f20750j = 0;
        this.f20751k = 0;
        this.f20740P = 0;
        this.f20757q = false;
        C5582b c5582b = this.f20736L;
        c5582b.f22388c = false;
        c5582b.f22389d.f4925b = 0;
        c5582b.f22391f = 0;
        this.f20728D.f20693a.clear();
        this.f20754n = null;
        this.f20755o = null;
    }

    /* renamed from: j0 */
    public final void m8527j0(Object obj) {
        int i8;
        int i9;
        int i10;
        if (this.f20739O) {
            C5084F0 c5084f0 = this.f20732H;
            if (c5084f0.f20570n <= 0 || c5084f0.f20565i == c5084f0.f20567k) {
                c5084f0.m8374y(obj);
                return;
            }
            C10838r c10838r = c5084f0.f20575s;
            if (c10838r == null) {
                c10838r = new C10838r();
            }
            c5084f0.f20575s = c10838r;
            int i11 = c5084f0.f20578v;
            Object m17424f = c10838r.m17424f(i11);
            if (m17424f == null) {
                m17424f = new C10844x();
                c10838r.m17427i(i11, m17424f);
            }
            ((C10844x) m17424f).m17454a(obj);
            return;
        }
        C5078C0 c5078c0 = this.f20730F;
        boolean z8 = c5078c0.f20532n;
        C5582b c5582b = this.f20736L;
        if (!z8) {
            C5127c m8312a = c5078c0.m8312a(c5078c0.f20527i);
            C5581a c5581a = c5582b.f22387b;
            c5581a.getClass();
            C5585e c5585e = C5585e.f22401c;
            C5580E c5580e = c5581a.f22385e;
            c5580e.m9230q0(c5585e);
            AbstractC3487a.m6329e0(c5580e, 0, m8312a);
            AbstractC3487a.m6329e0(c5580e, 1, obj);
            int i12 = c5580e.f22383k;
            int i13 = c5585e.f22371a;
            int m9223j0 = C5580E.m9223j0(c5580e, i13);
            int i14 = c5585e.f22372b;
            if (i12 == m9223j0 && c5580e.f22384l == C5580E.m9223j0(c5580e, i14)) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            int i15 = 0;
            for (int i16 = 0; i16 < i13; i16++) {
                if (((1 << i16) & c5580e.f22383k) != 0) {
                    if (i15 > 0) {
                        sb.append(", ");
                    }
                    sb.append(c5585e.mo9193b(i16));
                    i15++;
                }
            }
            String sb2 = sb.toString();
            StringBuilder m8451v = AbstractC5147m.m8451v(sb2, "StringBuilder().apply(builderAction).toString()");
            int i17 = 0;
            int i18 = 0;
            while (i17 < i14) {
                int i19 = i14;
                if (((1 << i17) & c5580e.f22384l) != 0) {
                    if (i15 > 0) {
                        m8451v.append(", ");
                    }
                    m8451v.append(c5585e.mo9194c(i17));
                    i18++;
                }
                i17++;
                i14 = i19;
            }
            String sb3 = m8451v.toString();
            AbstractC5444k.m9027g(sb3, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb4 = new StringBuilder("Error while pushing ");
            sb4.append(c5585e);
            sb4.append(". Not all arguments were provided. Missing ");
            AbstractC5147m.m8425D(sb4, i15, " int arguments (", sb2, ") and ");
            AbstractC5147m.m8429H(sb4, i18, " object arguments (", sb3, ").");
            throw null;
        }
        int m8602v = (c5078c0.f20530l - AbstractC5157r.m8602v(c5078c0.f20520b, c5078c0.f20527i)) - 1;
        if (c5582b.f22386a.f20730F.f20527i - c5582b.f22391f >= 0) {
            c5582b.m9234d(true);
            C5581a c5581a2 = c5582b.f22387b;
            C5593m c5593m = C5593m.f22412g;
            C5580E c5580e2 = c5581a2.f22385e;
            c5580e2.m9230q0(c5593m);
            AbstractC3487a.m6329e0(c5580e2, 0, obj);
            AbstractC3487a.m6327d0(c5580e2, 0, m8602v);
            if (c5580e2.f22383k == C5580E.m9223j0(c5580e2, 1) && c5580e2.f22384l == C5580E.m9223j0(c5580e2, 1)) {
                return;
            }
            StringBuilder sb5 = new StringBuilder();
            if ((c5580e2.f22383k & 1) != 0) {
                sb5.append(c5593m.mo9193b(0));
                i8 = 1;
            } else {
                i8 = 0;
            }
            String sb6 = sb5.toString();
            StringBuilder m8451v2 = AbstractC5147m.m8451v(sb6, "StringBuilder().apply(builderAction).toString()");
            if ((c5580e2.f22384l & 1) != 0) {
                if (i8 > 0) {
                    m8451v2.append(", ");
                }
                m8451v2.append(c5593m.mo9194c(0));
                i9 = 1;
            } else {
                i9 = 0;
            }
            String sb7 = m8451v2.toString();
            AbstractC5444k.m9027g(sb7, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb8 = new StringBuilder("Error while pushing ");
            sb8.append(c5593m);
            sb8.append(". Not all arguments were provided. Missing ");
            AbstractC5147m.m8425D(sb8, i8, " int arguments (", sb6, ") and ");
            AbstractC5147m.m8429H(sb8, i9, " object arguments (", sb7, ").");
            throw null;
        }
        C5078C0 c5078c02 = this.f20730F;
        C5127c m8312a2 = c5078c02.m8312a(c5078c02.f20527i);
        C5581a c5581a3 = c5582b.f22387b;
        C5593m c5593m2 = C5593m.f22411f;
        C5580E c5580e3 = c5581a3.f22385e;
        c5580e3.m9230q0(c5593m2);
        AbstractC3487a.m6329e0(c5580e3, 0, obj);
        AbstractC3487a.m6329e0(c5580e3, 1, m8312a2);
        AbstractC3487a.m6327d0(c5580e3, 0, m8602v);
        if (c5580e3.f22383k == C5580E.m9223j0(c5580e3, 1) && c5580e3.f22384l == C5580E.m9223j0(c5580e3, 2)) {
            return;
        }
        StringBuilder sb9 = new StringBuilder();
        if ((c5580e3.f22383k & 1) != 0) {
            sb9.append(c5593m2.mo9193b(0));
            i10 = 1;
        } else {
            i10 = 0;
        }
        String sb10 = sb9.toString();
        StringBuilder m8451v3 = AbstractC5147m.m8451v(sb10, "StringBuilder().apply(builderAction).toString()");
        int i20 = 0;
        int i21 = 0;
        for (int i22 = 2; i21 < i22; i22 = 2) {
            if (((1 << i21) & c5580e3.f22384l) != 0) {
                if (i10 > 0) {
                    m8451v3.append(", ");
                }
                m8451v3.append(c5593m2.mo9194c(i21));
                i20++;
            }
            i21++;
        }
        String sb11 = m8451v3.toString();
        AbstractC5444k.m9027g(sb11, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb12 = new StringBuilder("Error while pushing ");
        sb12.append(c5593m2);
        sb12.append(". Not all arguments were provided. Missing ");
        AbstractC5147m.m8425D(sb12, i10, " int arguments (", sb10, ") and ");
        AbstractC5147m.m8429H(sb12, i20, " object arguments (", sb11, ").");
        throw null;
    }

    /* renamed from: k */
    public final int m8528k(int i8, int i9, int i10, int i11) {
        int hashCode;
        Object m8313b;
        if (i8 == i10) {
            return i11;
        }
        C5078C0 c5078c0 = this.f20730F;
        boolean m8596p = AbstractC5157r.m8596p(c5078c0.f20520b, i8);
        int[] iArr = c5078c0.f20520b;
        if (m8596p) {
            Object m8321j = c5078c0.m8321j(iArr, i8);
            hashCode = m8321j != null ? m8321j instanceof Enum ? ((Enum) m8321j).ordinal() : m8321j.hashCode() : 0;
        } else {
            int i12 = iArr[i8 * 5];
            hashCode = (i12 != 207 || (m8313b = c5078c0.m8313b(iArr, i8)) == null || m8313b.equals(C5145l.f20694a)) ? i12 : m8313b.hashCode();
        }
        if (hashCode == 126665345) {
            return hashCode;
        }
        int i13 = this.f20730F.f20520b[(i8 * 5) + 2];
        if (i13 != i10) {
            i11 = m8528k(i13, m8491I(i13), i10, i11);
        }
        if (AbstractC5157r.m8596p(this.f20730F.f20520b, i8)) {
            i9 = 0;
        }
        return Integer.rotateLeft(Integer.rotateLeft(i11, 3) ^ hashCode, 3) ^ i9;
    }

    /* renamed from: k0 */
    public final int m8529k0(int i8) {
        int i9;
        if (i8 >= 0) {
            int[] iArr = this.f20754n;
            return (iArr == null || (i9 = iArr[i8]) < 0) ? AbstractC5157r.m8599s(this.f20730F.f20520b, i8) : i9;
        }
        C10836p c10836p = this.f20755o;
        if (c10836p == null || c10836p.m17408c(i8) < 0) {
            return 0;
        }
        return c10836p.m17409d(i8);
    }

    /* renamed from: l */
    public final Object m8530l(AbstractC5148m0 abstractC5148m0) {
        return AbstractC5157r.m8569X(m8533n(), abstractC5148m0);
    }

    /* renamed from: l0 */
    public final void m8531l0() {
        if (!this.f20757q) {
            AbstractC5157r.m8546A("A call to createNode(), emitNode() or useNode() expected was not expected");
            throw null;
        }
        this.f20757q = false;
        if (this.f20739O) {
            AbstractC5157r.m8546A("useNode() called while inserting");
            throw null;
        }
        C5078C0 c5078c0 = this.f20730F;
        Object m8320i = c5078c0.m8320i(c5078c0.f20527i);
        C5582b c5582b = this.f20736L;
        c5582b.m9233c();
        c5582b.f22393h.f20693a.add(m8320i);
        if (this.f20764x && (m8320i instanceof InterfaceC5141j)) {
            c5582b.m9232b();
            C5581a c5581a = c5582b.f22387b;
            c5581a.getClass();
            if (((InterfaceC5141j) m8320i) != null) {
                c5581a.f22385e.m9229p0(C5577B.f22370c);
            }
        }
    }

    /* renamed from: m */
    public final void m8532m(InterfaceC5040a interfaceC5040a) {
        int i8;
        int i9;
        if (!this.f20757q) {
            AbstractC5157r.m8546A("A call to createNode(), emitNode() or useNode() expected was not expected");
            throw null;
        }
        int i10 = 0;
        this.f20757q = false;
        if (!this.f20739O) {
            AbstractC5157r.m8546A("createNode() can only be called when inserting");
            throw null;
        }
        C1412v c1412v = this.f20753m;
        int i11 = c1412v.f4924a[c1412v.f4925b - 1];
        C5084F0 c5084f0 = this.f20732H;
        C5127c m8352b = c5084f0.m8352b(c5084f0.f20578v);
        this.f20751k++;
        C5583c c5583c = this.f20738N;
        C5593m c5593m = C5593m.f22409d;
        C5580E c5580e = c5583c.f22398e;
        c5580e.m9230q0(c5593m);
        AbstractC3487a.m6329e0(c5580e, 0, interfaceC5040a);
        AbstractC3487a.m6327d0(c5580e, 0, i11);
        AbstractC3487a.m6329e0(c5580e, 1, m8352b);
        if (!(c5580e.f22383k == C5580E.m9223j0(c5580e, 1) && c5580e.f22384l == C5580E.m9223j0(c5580e, 2))) {
            StringBuilder sb = new StringBuilder();
            if ((1 & c5580e.f22383k) != 0) {
                sb.append(c5593m.mo9193b(0));
                i9 = 1;
            } else {
                i9 = 0;
            }
            String sb2 = sb.toString();
            StringBuilder m8451v = AbstractC5147m.m8451v(sb2, "StringBuilder().apply(builderAction).toString()");
            int i12 = 0;
            while (i10 < 2) {
                if (((1 << i10) & c5580e.f22384l) != 0) {
                    if (i9 > 0) {
                        m8451v.append(", ");
                    }
                    m8451v.append(c5593m.mo9194c(i10));
                    i12++;
                }
                i10++;
            }
            String sb3 = m8451v.toString();
            AbstractC5444k.m9027g(sb3, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb4 = new StringBuilder("Error while pushing ");
            sb4.append(c5593m);
            sb4.append(". Not all arguments were provided. Missing ");
            AbstractC5147m.m8425D(sb4, i9, " int arguments (", sb2, ") and ");
            AbstractC5147m.m8429H(sb4, i12, " object arguments (", sb3, ").");
            throw null;
        }
        C5593m c5593m2 = C5593m.f22410e;
        C5580E c5580e2 = c5583c.f22399f;
        c5580e2.m9230q0(c5593m2);
        AbstractC3487a.m6327d0(c5580e2, 0, i11);
        AbstractC3487a.m6329e0(c5580e2, 0, m8352b);
        if (c5580e2.f22383k == C5580E.m9223j0(c5580e2, 1) && c5580e2.f22384l == C5580E.m9223j0(c5580e2, 1)) {
            return;
        }
        StringBuilder sb5 = new StringBuilder();
        if ((c5580e2.f22383k & 1) != 0) {
            sb5.append(c5593m2.mo9193b(0));
            i8 = 1;
        } else {
            i8 = 0;
        }
        String sb6 = sb5.toString();
        StringBuilder m8451v2 = AbstractC5147m.m8451v(sb6, "StringBuilder().apply(builderAction).toString()");
        if ((c5580e2.f22384l & 1) != 0) {
            if (i8 > 0) {
                m8451v2.append(", ");
            }
            m8451v2.append(c5593m2.mo9194c(0));
            i10 = 1;
        }
        String sb7 = m8451v2.toString();
        AbstractC5444k.m9027g(sb7, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb8 = new StringBuilder("Error while pushing ");
        sb8.append(c5593m2);
        sb8.append(". Not all arguments were provided. Missing ");
        AbstractC5147m.m8425D(sb8, i8, " int arguments (", sb6, ") and ");
        AbstractC5147m.m8429H(sb8, i10, " object arguments (", sb7, ").");
        throw null;
    }

    /* renamed from: n */
    public final InterfaceC5142j0 m8533n() {
        InterfaceC5142j0 interfaceC5142j0;
        Object obj;
        Object obj2;
        int i8;
        InterfaceC5142j0 interfaceC5142j02 = this.f20734J;
        if (interfaceC5142j02 != null) {
            return interfaceC5142j02;
        }
        int i9 = this.f20730F.f20527i;
        boolean z8 = this.f20739O;
        C5124a0 c5124a0 = AbstractC5157r.f20776c;
        if (z8 && this.f20733I) {
            int i10 = this.f20732H.f20578v;
            while (i10 > 0) {
                C5084F0 c5084f0 = this.f20732H;
                if (c5084f0.f20558b[c5084f0.m8365p(i10) * 5] == 202) {
                    C5084F0 c5084f02 = this.f20732H;
                    int m8365p = c5084f02.m8365p(i10);
                    int i11 = 2;
                    if (AbstractC5157r.m8596p(c5084f02.f20558b, m8365p)) {
                        Object[] objArr = c5084f02.f20559c;
                        int[] iArr = c5084f02.f20558b;
                        int i12 = m8365p * 5;
                        int i13 = iArr[i12 + 4];
                        switch (iArr[i12 + 1] >> 30) {
                            case 0:
                                i8 = 0;
                                break;
                            case 1:
                            case 2:
                            case 4:
                                i8 = 1;
                                break;
                            case 3:
                            case 5:
                            case 6:
                                i8 = 2;
                                break;
                            default:
                                i8 = 3;
                                break;
                        }
                        obj = objArr[i8 + i13];
                    } else {
                        obj = null;
                    }
                    if (AbstractC5444k.m9023c(obj, c5124a0)) {
                        C5084F0 c5084f03 = this.f20732H;
                        int m8365p2 = c5084f03.m8365p(i10);
                        if (AbstractC5157r.m8595o(c5084f03.f20558b, m8365p2)) {
                            Object[] objArr2 = c5084f03.f20559c;
                            int[] iArr2 = c5084f03.f20558b;
                            int m8356f = c5084f03.m8356f(iArr2, m8365p2);
                            switch (iArr2[(m8365p2 * 5) + 1] >> 29) {
                                case 0:
                                    i11 = 0;
                                    break;
                                case 1:
                                case 2:
                                case 4:
                                    i11 = 1;
                                    break;
                                case 3:
                                case 5:
                                case 6:
                                    break;
                                default:
                                    i11 = 3;
                                    break;
                            }
                            obj2 = objArr2[i11 + m8356f];
                        } else {
                            obj2 = C5145l.f20694a;
                        }
                        AbstractC5444k.m9026f(obj2, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
                        InterfaceC5142j0 interfaceC5142j03 = (InterfaceC5142j0) obj2;
                        this.f20734J = interfaceC5142j03;
                        return interfaceC5142j03;
                    }
                }
                C5084F0 c5084f04 = this.f20732H;
                i10 = c5084f04.m8373x(c5084f04.f20558b, i10);
            }
        }
        if (this.f20730F.f20521c > 0) {
            while (i9 > 0) {
                C5078C0 c5078c0 = this.f20730F;
                int i14 = i9 * 5;
                int[] iArr3 = c5078c0.f20520b;
                if (iArr3[i14] == 202 && AbstractC5444k.m9023c(c5078c0.m8321j(iArr3, i9), c5124a0)) {
                    C0307x c0307x = this.f20761u;
                    if (c0307x == null || (interfaceC5142j0 = (InterfaceC5142j0) ((SparseArray) c0307x.f990n).get(i9)) == null) {
                        C5078C0 c5078c02 = this.f20730F;
                        Object m8313b = c5078c02.m8313b(c5078c02.f20520b, i9);
                        AbstractC5444k.m9026f(m8313b, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
                        interfaceC5142j0 = (InterfaceC5142j0) m8313b;
                    }
                    this.f20734J = interfaceC5142j0;
                    return interfaceC5142j0;
                }
                i9 = this.f20730F.f20520b[i14 + 2];
            }
        }
        InterfaceC5142j0 interfaceC5142j04 = this.f20760t;
        this.f20734J = interfaceC5142j04;
        return interfaceC5142j04;
    }

    /* renamed from: o */
    public final void m8534o(C0307x c0307x, C6928a c6928a) {
        Object obj;
        Object obj2;
        char c6;
        Object obj3 = null;
        if (this.f20729E) {
            AbstractC5157r.m8546A("Reentrant composition is not supported");
            throw null;
        }
        Trace.beginSection("Compose:recompose");
        try {
            this.f20725A = AbstractC7361n.m12721k().mo12679d();
            this.f20761u = null;
            C10846z c10846z = (C10846z) c0307x.f990n;
            Object[] objArr = c10846z.f46119b;
            Object[] objArr2 = c10846z.f46120c;
            long[] jArr = c10846z.f46118a;
            int length = jArr.length - 2;
            ArrayList arrayList = this.f20758r;
            if (length >= 0) {
                int i8 = 0;
                while (true) {
                    long j8 = jArr[i8];
                    if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i9 = 8 - ((~(i8 - length)) >>> 31);
                        int i10 = 0;
                        while (i10 < i9) {
                            if ((j8 & 255) < 128) {
                                int i11 = (i8 << 3) + i10;
                                obj2 = obj3;
                                Object obj4 = objArr[i11];
                                Object obj5 = objArr2[i11];
                                AbstractC5444k.m9026f(obj4, "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl");
                                C5127c c5127c = ((C5154p0) obj4).f20720c;
                                if (c5127c != null) {
                                    int i12 = c5127c.f20662a;
                                    C5154p0 c5154p0 = (C5154p0) obj4;
                                    c6 = '\b';
                                    if (obj5 == C5112U.f20650q) {
                                        obj5 = obj2;
                                    }
                                    arrayList.add(new C5099N(c5154p0, i12, obj5));
                                    j8 >>= c6;
                                    i10++;
                                    obj3 = obj2;
                                }
                            } else {
                                obj2 = obj3;
                            }
                            c6 = '\b';
                            j8 >>= c6;
                            i10++;
                            obj3 = obj2;
                        }
                        obj = obj3;
                        if (i9 != 8) {
                            break;
                        }
                    } else {
                        obj = obj3;
                    }
                    if (i8 == length) {
                        break;
                    }
                    i8++;
                    obj3 = obj;
                }
            }
            AbstractC1153v.m2357t0(AbstractC5157r.f20779f, arrayList);
            this.f20750j = 0;
            this.f20729E = true;
            try {
                m8515d0();
                Object m8490H = m8490H();
                if (m8490H != c6928a && c6928a != null) {
                    m8527j0(c6928a);
                }
                C5153p c5153p = this.f20727C;
                C5707d m8551F = AbstractC5157r.m8551F();
                try {
                    m8551F.m9502b(c5153p);
                    C5124a0 c5124a0 = AbstractC5157r.f20774a;
                    if (c6928a != null) {
                        m8503V(200, c5124a0);
                        AbstractC5157r.m8559N(this, c6928a);
                        m8536q(false);
                    } else if (!this.f20762v || m8490H == null || m8490H.equals(C5145l.f20694a)) {
                        m8498Q();
                    } else {
                        m8503V(200, c5124a0);
                        AbstractC5433A.m9010d(2, m8490H);
                        AbstractC5157r.m8559N(this, (InterfaceC5044e) m8490H);
                        m8536q(false);
                    }
                    m8551F.m9514n(m8551F.f22632o - 1);
                    m8542w();
                    this.f20729E = false;
                    arrayList.clear();
                    AbstractC5157r.m8575b0(this.f20732H.f20579w);
                    m8544y();
                    Trace.endSection();
                } finally {
                    m8551F.m9514n(m8551F.f22632o - 1);
                }
            } catch (Throwable th) {
                this.f20729E = false;
                arrayList.clear();
                m8508a();
                AbstractC5157r.m8575b0(this.f20732H.f20579w);
                m8544y();
                throw th;
            }
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    /* renamed from: p */
    public final void m8535p(int i8, int i9) {
        if (i8 <= 0 || i8 == i9) {
            return;
        }
        m8535p(this.f20730F.f20520b[(i8 * 5) + 2], i9);
        if (AbstractC5157r.m8597q(this.f20730F.f20520b, i8)) {
            Object m8320i = this.f20730F.m8320i(i8);
            C5582b c5582b = this.f20736L;
            c5582b.m9233c();
            c5582b.f22393h.f20693a.add(m8320i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:165:0x03fc  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x05ea  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0614  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x07a0  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x07cb  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x0809  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x092e  */
    /* JADX WARN: Removed duplicated region for block: B:438:0x0958  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m8536q(boolean z8) {
        int ordinal;
        C1412v c1412v;
        C5582b c5582b;
        Throwable th;
        int i8;
        C5078C0 c5078c0;
        boolean z9;
        boolean z10;
        int i9;
        C5155q c5155q;
        C5604x c5604x;
        int i10;
        int i11;
        int m9223j0;
        int i12;
        int i13;
        int i14;
        C5140i0 c5140i0;
        int i15;
        int i16;
        C5080D0 c5080d0;
        C5583c c5583c;
        C5595o c5595o;
        int i17;
        int i18;
        int m9223j02;
        int i19;
        int i20;
        int i21;
        C5155q c5155q2;
        C5080D0 c5080d02;
        C5594n c5594n;
        int i22;
        int i23;
        int m9223j03;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        C5140i0 c5140i02;
        LinkedHashSet linkedHashSet;
        int i29;
        C5582b c5582b2;
        ArrayList arrayList;
        ArrayList arrayList2;
        HashSet hashSet;
        int i30;
        Object[] objArr;
        long[] jArr;
        int i31;
        Object[] objArr2;
        long[] jArr2;
        int i32;
        int i33;
        Object[] objArr3;
        int i34;
        Object[] objArr4;
        int i35;
        Object obj;
        Object obj2;
        int ordinal2;
        int i36;
        int i37;
        C1412v c1412v2 = this.f20753m;
        int i38 = c1412v2.f4924a[c1412v2.f4925b - 2] - 1;
        boolean z11 = this.f20739O;
        C5112U c5112u = C5145l.f20694a;
        if (z11) {
            C5084F0 c5084f0 = this.f20732H;
            int i39 = c5084f0.f20578v;
            int i40 = c5084f0.f20558b[c5084f0.m8365p(i39) * 5];
            C5084F0 c5084f02 = this.f20732H;
            int m8365p = c5084f02.m8365p(i39);
            if (AbstractC5157r.m8596p(c5084f02.f20558b, m8365p)) {
                Object[] objArr5 = c5084f02.f20559c;
                int[] iArr = c5084f02.f20558b;
                int i41 = m8365p * 5;
                int i42 = iArr[i41 + 4];
                switch (iArr[i41 + 1] >> 30) {
                    case 0:
                        i37 = 0;
                        break;
                    case 1:
                    case 2:
                    case 4:
                        i37 = 1;
                        break;
                    case 3:
                    case 5:
                    case 6:
                        i37 = 2;
                        break;
                    default:
                        i37 = 3;
                        break;
                }
                obj = objArr5[i37 + i42];
            } else {
                obj = null;
            }
            C5084F0 c5084f03 = this.f20732H;
            int m8365p2 = c5084f03.m8365p(i39);
            if (AbstractC5157r.m8595o(c5084f03.f20558b, m8365p2)) {
                Object[] objArr6 = c5084f03.f20559c;
                int[] iArr2 = c5084f03.f20558b;
                int m8356f = c5084f03.m8356f(iArr2, m8365p2);
                switch (iArr2[(m8365p2 * 5) + 1] >> 29) {
                    case 0:
                        i36 = 0;
                        break;
                    case 1:
                    case 2:
                    case 4:
                        i36 = 1;
                        break;
                    case 3:
                    case 5:
                    case 6:
                        i36 = 2;
                        break;
                    default:
                        i36 = 3;
                        break;
                }
                obj2 = objArr6[i36 + m8356f];
            } else {
                obj2 = c5112u;
            }
            if (obj != null) {
                ordinal2 = (obj instanceof Enum ? ((Enum) obj).ordinal() : obj.hashCode()) ^ Integer.rotateRight(this.f20740P, 3);
            } else if (obj2 == null || i40 != 207 || obj2.equals(c5112u)) {
                ordinal2 = Integer.rotateRight(i38 ^ this.f20740P, 3) ^ i40;
            } else {
                this.f20740P = Integer.rotateRight(Integer.rotateRight(i38 ^ this.f20740P, 3) ^ obj2.hashCode(), 3);
            }
            this.f20740P = Integer.rotateRight(ordinal2, 3);
        } else {
            C5078C0 c5078c02 = this.f20730F;
            int i43 = c5078c02.f20527i;
            int[] iArr3 = c5078c02.f20520b;
            int i44 = iArr3[i43 * 5];
            Object m8321j = c5078c02.m8321j(iArr3, i43);
            C5078C0 c5078c03 = this.f20730F;
            Object m8313b = c5078c03.m8313b(c5078c03.f20520b, i43);
            if (m8321j != null) {
                ordinal = (m8321j instanceof Enum ? ((Enum) m8321j).ordinal() : m8321j.hashCode()) ^ Integer.rotateRight(this.f20740P, 3);
            } else if (m8313b == null || i44 != 207 || m8313b.equals(c5112u)) {
                ordinal = Integer.rotateRight(i38 ^ this.f20740P, 3) ^ i44;
            } else {
                this.f20740P = Integer.rotateRight(Integer.rotateRight(i38 ^ this.f20740P, 3) ^ m8313b.hashCode(), 3);
            }
            this.f20740P = Integer.rotateRight(ordinal, 3);
        }
        int i45 = this.f20751k;
        C5140i0 c5140i03 = this.f20749i;
        ArrayList arrayList3 = this.f20758r;
        C5582b c5582b3 = this.f20736L;
        if (c5140i03 != null) {
            ArrayList arrayList4 = c5140i03.f20686a;
            if (arrayList4.size() > 0) {
                ArrayList arrayList5 = c5140i03.f20689d;
                HashSet hashSet2 = new HashSet(arrayList5.size());
                int size = arrayList5.size();
                for (int i46 = 0; i46 < size; i46++) {
                    hashSet2.add(arrayList5.get(i46));
                }
                th = null;
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                int size2 = arrayList5.size();
                int size3 = arrayList4.size();
                int i47 = 0;
                int i48 = 0;
                int i49 = 0;
                while (i49 < size3) {
                    C5103P c5103p = (C5103P) arrayList4.get(i49);
                    boolean contains = hashSet2.contains(c5103p);
                    C1412v c1412v3 = c1412v2;
                    C10838r c10838r = c5140i03.f20690e;
                    int i50 = i49;
                    int i51 = c5140i03.f20687b;
                    if (!contains) {
                        C5093K c5093k = (C5093K) c10838r.m17424f(c5103p.f20618c);
                        c5582b3.m9235e((c5093k != null ? c5093k.f20589b : -1) + i51, c5103p.f20619d);
                        int i52 = c5103p.f20618c;
                        c5140i03.m8396a(i52, 0);
                        c5582b3.f22391f = (i52 - c5582b3.f22386a.f20730F.f20525g) + c5582b3.f22391f;
                        this.f20730F.m8322k(i52);
                        m8494L();
                        this.f20730F.m8323l();
                        AbstractC5157r.m8601u(arrayList3, i52, this.f20730F.f20520b[(i52 * 5) + 3] + i52);
                    } else if (!linkedHashSet2.contains(c5103p)) {
                        if (i48 < size2) {
                            C5103P c5103p2 = (C5103P) arrayList5.get(i48);
                            if (c5103p2 != c5103p) {
                                C5093K c5093k2 = (C5093K) c10838r.m17424f(c5103p2.f20618c);
                                int i53 = c5093k2 != null ? c5093k2.f20589b : -1;
                                linkedHashSet2.add(c5103p2);
                                i28 = i48;
                                if (i53 != i47) {
                                    C5093K c5093k3 = (C5093K) c10838r.m17424f(c5103p2.f20618c);
                                    int i54 = c5093k3 != null ? c5093k3.f20590c : c5103p2.f20619d;
                                    c5140i02 = c5140i03;
                                    int i55 = i53 + i51;
                                    linkedHashSet = linkedHashSet2;
                                    int i56 = i47 + i51;
                                    if (i54 > 0) {
                                        i29 = size2;
                                        int i57 = c5582b3.f22397l;
                                        if (i57 > 0) {
                                            arrayList = arrayList4;
                                            if (c5582b3.f22395j == i55 - i57 && c5582b3.f22396k == i56 - i57) {
                                                c5582b3.f22397l = i57 + i54;
                                            }
                                        } else {
                                            arrayList = arrayList4;
                                        }
                                        c5582b3.m9233c();
                                        c5582b3.f22395j = i55;
                                        c5582b3.f22396k = i56;
                                        c5582b3.f22397l = i54;
                                    } else {
                                        i29 = size2;
                                        arrayList = arrayList4;
                                        c5582b3.getClass();
                                    }
                                    if (i53 > i47) {
                                        Object[] objArr7 = c10838r.f46078c;
                                        long[] jArr3 = c10838r.f46076a;
                                        int length = jArr3.length - 2;
                                        if (length >= 0) {
                                            arrayList2 = arrayList5;
                                            hashSet = hashSet2;
                                            int i58 = 0;
                                            while (true) {
                                                long j8 = jArr3[i58];
                                                c5582b2 = c5582b3;
                                                long[] jArr4 = jArr3;
                                                if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                    int i59 = 8 - ((~(i58 - length)) >>> 31);
                                                    int i60 = 0;
                                                    while (i60 < i59) {
                                                        if ((j8 & 255) < 128) {
                                                            i34 = i54;
                                                            C5093K c5093k4 = (C5093K) objArr7[(i58 << 3) + i60];
                                                            objArr4 = objArr7;
                                                            int i61 = c5093k4.f20589b;
                                                            i35 = i60;
                                                            if (i53 <= i61 && i61 < i53 + i34) {
                                                                c5093k4.f20589b = (i61 - i53) + i47;
                                                            } else if (i47 <= i61 && i61 < i53) {
                                                                c5093k4.f20589b = i61 + i34;
                                                            }
                                                        } else {
                                                            i34 = i54;
                                                            objArr4 = objArr7;
                                                            i35 = i60;
                                                        }
                                                        j8 >>= 8;
                                                        i60 = i35 + 1;
                                                        objArr7 = objArr4;
                                                        i54 = i34;
                                                    }
                                                    i33 = i54;
                                                    objArr3 = objArr7;
                                                    if (i59 != 8) {
                                                    }
                                                } else {
                                                    i33 = i54;
                                                    objArr3 = objArr7;
                                                }
                                                if (i58 != length) {
                                                    i58++;
                                                    c5582b3 = c5582b2;
                                                    jArr3 = jArr4;
                                                    objArr7 = objArr3;
                                                    i54 = i33;
                                                }
                                            }
                                        } else {
                                            c5582b2 = c5582b3;
                                        }
                                    } else {
                                        int i62 = i54;
                                        c5582b2 = c5582b3;
                                        arrayList2 = arrayList5;
                                        hashSet = hashSet2;
                                        if (i47 > i53) {
                                            Object[] objArr8 = c10838r.f46078c;
                                            long[] jArr5 = c10838r.f46076a;
                                            int length2 = jArr5.length - 2;
                                            if (length2 >= 0) {
                                                int i63 = 0;
                                                while (true) {
                                                    long j9 = jArr5[i63];
                                                    if ((((~j9) << 7) & j9 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int i64 = 8 - ((~(i63 - length2)) >>> 31);
                                                        int i65 = 0;
                                                        while (i65 < i64) {
                                                            if ((j9 & 255) < 128) {
                                                                objArr2 = objArr8;
                                                                C5093K c5093k5 = (C5093K) objArr8[(i63 << 3) + i65];
                                                                jArr2 = jArr5;
                                                                int i66 = c5093k5.f20589b;
                                                                i32 = i53;
                                                                if (i53 <= i66 && i66 < i32 + i62) {
                                                                    c5093k5.f20589b = (i66 - i32) + i47;
                                                                } else if (i32 + 1 <= i66 && i66 < i47) {
                                                                    c5093k5.f20589b = i66 - i62;
                                                                }
                                                            } else {
                                                                objArr2 = objArr8;
                                                                jArr2 = jArr5;
                                                                i32 = i53;
                                                            }
                                                            j9 >>= 8;
                                                            i65++;
                                                            jArr5 = jArr2;
                                                            objArr8 = objArr2;
                                                            i53 = i32;
                                                        }
                                                        objArr = objArr8;
                                                        jArr = jArr5;
                                                        i31 = i53;
                                                        if (i64 != 8) {
                                                        }
                                                    } else {
                                                        objArr = objArr8;
                                                        jArr = jArr5;
                                                        i31 = i53;
                                                    }
                                                    if (i63 != length2) {
                                                        i63++;
                                                        jArr5 = jArr;
                                                        objArr8 = objArr;
                                                        i53 = i31;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i30 = i50;
                                } else {
                                    c5140i02 = c5140i03;
                                    linkedHashSet = linkedHashSet2;
                                    i29 = size2;
                                    c5582b2 = c5582b3;
                                    arrayList = arrayList4;
                                }
                                arrayList2 = arrayList5;
                                hashSet = hashSet2;
                                i30 = i50;
                            } else {
                                i28 = i48;
                                c5140i02 = c5140i03;
                                linkedHashSet = linkedHashSet2;
                                i29 = size2;
                                c5582b2 = c5582b3;
                                arrayList = arrayList4;
                                arrayList2 = arrayList5;
                                hashSet = hashSet2;
                                i30 = i50 + 1;
                            }
                            int i67 = i28 + 1;
                            C5093K c5093k6 = (C5093K) c10838r.m17424f(c5103p2.f20618c);
                            i47 += c5093k6 != null ? c5093k6.f20590c : c5103p2.f20619d;
                            i49 = i30;
                            i48 = i67;
                            size2 = i29;
                            c1412v2 = c1412v3;
                            c5140i03 = c5140i02;
                            linkedHashSet2 = linkedHashSet;
                            arrayList4 = arrayList;
                            arrayList5 = arrayList2;
                            hashSet2 = hashSet;
                            c5582b3 = c5582b2;
                        } else {
                            c1412v2 = c1412v3;
                            i49 = i50;
                        }
                    }
                    i49 = i50 + 1;
                    c1412v2 = c1412v3;
                }
                c1412v = c1412v2;
                C5582b c5582b4 = c5582b3;
                c5582b4.m9233c();
                if (arrayList4.size() > 0) {
                    C5078C0 c5078c04 = this.f20730F;
                    c5582b = c5582b4;
                    c5582b.f22391f = (c5078c04.f20526h - c5582b.f22386a.f20730F.f20525g) + c5582b.f22391f;
                    c5078c04.m8324m();
                } else {
                    c5582b = c5582b4;
                }
                i8 = this.f20750j;
                while (true) {
                    c5078c0 = this.f20730F;
                    if (c5078c0.f20529k <= 0 && (i27 = c5078c0.f20525g) != c5078c0.f20526h) {
                        m8494L();
                        c5582b.m9235e(i8, this.f20730F.m8323l());
                        AbstractC5157r.m8601u(arrayList3, i27, this.f20730F.f20525g);
                        i45 = i45;
                    }
                }
                z9 = this.f20739O;
                if (z9) {
                    z10 = z9;
                    if (z8) {
                        c5582b.m9231a();
                    }
                    C5078C0 c5078c05 = this.f20730F;
                    int i68 = c5078c05.f20531m - c5078c05.f20530l;
                    if (i68 <= 0) {
                        i9 = i45;
                    } else {
                        if (i68 > 0) {
                            c5582b.m9234d(false);
                            C5078C0 c5078c06 = c5582b.f22386a.f20730F;
                            if (c5078c06.f20521c > 0) {
                                int i69 = c5078c06.f20527i;
                                C1412v c1412v4 = c5582b.f22389d;
                                int i70 = c1412v4.f4925b;
                                if ((i70 > 0 ? c1412v4.f4924a[i70 - 1] : -2) != i69) {
                                    if (c5582b.f22388c || !c5582b.f22390e) {
                                        i9 = i45;
                                    } else {
                                        c5582b.m9234d(false);
                                        C5581a c5581a = c5582b.f22387b;
                                        c5581a.getClass();
                                        i9 = i45;
                                        c5581a.f22385e.m9229p0(C5592l.f22408c);
                                        c5582b.f22388c = true;
                                    }
                                    if (i69 > 0) {
                                        C5127c m8312a = c5078c06.m8312a(i69);
                                        c1412v4.m3100b(i69);
                                        c5582b.m9234d(false);
                                        C5581a c5581a2 = c5582b.f22387b;
                                        c5581a2.getClass();
                                        C5591k c5591k = C5591k.f22407c;
                                        C5580E c5580e = c5581a2.f22385e;
                                        c5580e.m9230q0(c5591k);
                                        AbstractC3487a.m6329e0(c5580e, 0, m8312a);
                                        int i71 = c5580e.f22383k;
                                        int i72 = c5591k.f22371a;
                                        int m9223j04 = C5580E.m9223j0(c5580e, i72);
                                        int i73 = c5591k.f22372b;
                                        if (i71 != m9223j04 || c5580e.f22384l != C5580E.m9223j0(c5580e, i73)) {
                                            int i74 = 1;
                                            StringBuilder sb = new StringBuilder();
                                            int i75 = 0;
                                            int i76 = 0;
                                            while (i75 < i72) {
                                                if (((i74 << i75) & c5580e.f22383k) != 0) {
                                                    if (i76 > 0) {
                                                        sb.append(", ");
                                                    }
                                                    sb.append(c5591k.mo9193b(i75));
                                                    i76++;
                                                }
                                                i75++;
                                                i74 = 1;
                                            }
                                            String sb2 = sb.toString();
                                            StringBuilder m8451v = AbstractC5147m.m8451v(sb2, "StringBuilder().apply(builderAction).toString()");
                                            int i77 = 0;
                                            int i78 = 0;
                                            while (i77 < i73) {
                                                int i79 = i73;
                                                if (((1 << i77) & c5580e.f22384l) != 0) {
                                                    if (i76 > 0) {
                                                        m8451v.append(", ");
                                                    }
                                                    m8451v.append(c5591k.mo9194c(i77));
                                                    i78++;
                                                }
                                                i77++;
                                                i73 = i79;
                                            }
                                            String sb3 = m8451v.toString();
                                            AbstractC5444k.m9027g(sb3, "StringBuilder().apply(builderAction).toString()");
                                            StringBuilder sb4 = new StringBuilder("Error while pushing ");
                                            sb4.append(c5591k);
                                            sb4.append(". Not all arguments were provided. Missing ");
                                            AbstractC5147m.m8425D(sb4, i76, " int arguments (", sb2, ") and ");
                                            AbstractC5147m.m8429H(sb4, i78, " object arguments (", sb3, ").");
                                            throw th;
                                        }
                                        c5582b.f22388c = true;
                                    }
                                    C5581a c5581a3 = c5582b.f22387b;
                                    c5581a3.getClass();
                                    c5604x = C5604x.f22424c;
                                    C5580E c5580e2 = c5581a3.f22385e;
                                    c5580e2.m9230q0(c5604x);
                                    AbstractC3487a.m6327d0(c5580e2, 0, i68);
                                    i10 = c5580e2.f22383k;
                                    i11 = c5604x.f22371a;
                                    m9223j0 = C5580E.m9223j0(c5580e2, i11);
                                    i12 = c5604x.f22372b;
                                    if (i10 == m9223j0 || c5580e2.f22384l != C5580E.m9223j0(c5580e2, i12)) {
                                        StringBuilder sb5 = new StringBuilder();
                                        i13 = 0;
                                        int i80 = 0;
                                        while (i13 < i11) {
                                            int i81 = i11;
                                            if ((c5580e2.f22383k & (1 << i13)) != 0) {
                                                if (i80 > 0) {
                                                    sb5.append(", ");
                                                }
                                                sb5.append(c5604x.mo9193b(i13));
                                                i80++;
                                            }
                                            i13++;
                                            i11 = i81;
                                        }
                                        String sb6 = sb5.toString();
                                        StringBuilder m8451v2 = AbstractC5147m.m8451v(sb6, "StringBuilder().apply(builderAction).toString()");
                                        i14 = 0;
                                        int i82 = 0;
                                        while (i14 < i12) {
                                            int i83 = i12;
                                            if (((1 << i14) & c5580e2.f22384l) != 0) {
                                                if (i80 > 0) {
                                                    m8451v2.append(", ");
                                                }
                                                m8451v2.append(c5604x.mo9194c(i14));
                                                i82++;
                                            }
                                            i14++;
                                            i12 = i83;
                                        }
                                        String sb7 = m8451v2.toString();
                                        AbstractC5444k.m9027g(sb7, "StringBuilder().apply(builderAction).toString()");
                                        StringBuilder sb8 = new StringBuilder("Error while pushing ");
                                        sb8.append(c5604x);
                                        sb8.append(". Not all arguments were provided. Missing ");
                                        AbstractC5147m.m8425D(sb8, i80, " int arguments (", sb6, ") and ");
                                        AbstractC5147m.m8429H(sb8, i82, " object arguments (", sb7, ").");
                                        throw th;
                                    }
                                }
                            }
                            i9 = i45;
                            C5581a c5581a32 = c5582b.f22387b;
                            c5581a32.getClass();
                            c5604x = C5604x.f22424c;
                            C5580E c5580e22 = c5581a32.f22385e;
                            c5580e22.m9230q0(c5604x);
                            AbstractC3487a.m6327d0(c5580e22, 0, i68);
                            i10 = c5580e22.f22383k;
                            i11 = c5604x.f22371a;
                            m9223j0 = C5580E.m9223j0(c5580e22, i11);
                            i12 = c5604x.f22372b;
                            if (i10 == m9223j0) {
                            }
                            StringBuilder sb52 = new StringBuilder();
                            i13 = 0;
                            int i802 = 0;
                            while (i13 < i11) {
                            }
                            String sb62 = sb52.toString();
                            StringBuilder m8451v22 = AbstractC5147m.m8451v(sb62, "StringBuilder().apply(builderAction).toString()");
                            i14 = 0;
                            int i822 = 0;
                            while (i14 < i12) {
                            }
                            String sb72 = m8451v22.toString();
                            AbstractC5444k.m9027g(sb72, "StringBuilder().apply(builderAction).toString()");
                            StringBuilder sb82 = new StringBuilder("Error while pushing ");
                            sb82.append(c5604x);
                            sb82.append(". Not all arguments were provided. Missing ");
                            AbstractC5147m.m8425D(sb82, i802, " int arguments (", sb62, ") and ");
                            AbstractC5147m.m8429H(sb82, i822, " object arguments (", sb72, ").");
                            throw th;
                        }
                        i9 = i45;
                        c5582b.getClass();
                    }
                    int i84 = c5582b.f22386a.f20730F.f20527i;
                    C1412v c1412v5 = c5582b.f22389d;
                    int i85 = c1412v5.f4925b;
                    if ((i85 > 0 ? c1412v5.f4924a[i85 - 1] : -1) > i84) {
                        AbstractC5157r.m8546A("Missed recording an endGroup");
                        throw th;
                    }
                    if ((i85 > 0 ? c1412v5.f4924a[i85 - 1] : -1) == i84) {
                        c5582b.m9234d(false);
                        c1412v5.m3099a();
                        C5581a c5581a4 = c5582b.f22387b;
                        c5581a4.getClass();
                        c5581a4.f22385e.m9229p0(C5589i.f22405c);
                    }
                    c5155q = this;
                    int i86 = c5155q.f20730F.f20527i;
                    int i87 = i9;
                    if (i87 != c5155q.m8529k0(i86)) {
                        c5155q.m8521g0(i86, i87);
                    }
                    i45 = z8 ? 1 : i87;
                    c5155q.f20730F.m8315d();
                    c5582b.m9233c();
                } else {
                    if (z8) {
                        C5583c c5583c2 = this.f20738N;
                        C5580E c5580e3 = c5583c2.f22399f;
                        if (!c5580e3.m9227n0()) {
                            AbstractC5157r.m8546A("Cannot end node insertion, there are no pending operations that can be realized.");
                            throw th;
                        }
                        if (c5580e3.m9226m0()) {
                            throw new NoSuchElementException("Cannot pop(), because the stack is empty.");
                        }
                        AbstractC5578C[] abstractC5578CArr = c5580e3.f22377e;
                        int i88 = c5580e3.f22378f - 1;
                        c5580e3.f22378f = i88;
                        AbstractC5578C abstractC5578C = abstractC5578CArr[i88];
                        AbstractC5444k.m9025e(abstractC5578C);
                        c5580e3.f22377e[c5580e3.f22378f] = th;
                        C5580E c5580e4 = c5583c2.f22398e;
                        c5580e4.m9230q0(abstractC5578C);
                        int i89 = c5580e3.f22382j;
                        int i90 = c5580e4.f22382j;
                        z10 = z9;
                        int i91 = 0;
                        while (true) {
                            int i92 = i89;
                            int i93 = abstractC5578C.f22372b;
                            if (i91 < i93) {
                                i90--;
                                i89 = i92 - 1;
                                int i94 = i91;
                                Object[] objArr9 = c5580e4.f22381i;
                                Object[] objArr10 = c5580e3.f22381i;
                                objArr9[i90] = objArr10[i89];
                                objArr10[i89] = th;
                                i91 = i94 + 1;
                            } else {
                                int i95 = c5580e3.f22380h;
                                int i96 = c5580e4.f22380h;
                                int i97 = i95;
                                int i98 = 0;
                                while (true) {
                                    int i99 = abstractC5578C.f22371a;
                                    if (i98 < i99) {
                                        i96--;
                                        int i100 = i97 - 1;
                                        int i101 = i98;
                                        int[] iArr4 = c5580e4.f22379g;
                                        int[] iArr5 = c5580e3.f22379g;
                                        iArr4[i96] = iArr5[i100];
                                        iArr5[i100] = 0;
                                        i98 = i101 + 1;
                                        i97 = i100;
                                    } else {
                                        c5580e3.f22382j -= i93;
                                        c5580e3.f22380h -= i99;
                                        i45 = 1;
                                    }
                                }
                            }
                        }
                    } else {
                        z10 = z9;
                    }
                    C5078C0 c5078c07 = this.f20730F;
                    int i102 = c5078c07.f20529k;
                    if (i102 <= 0) {
                        AbstractC5157r.m8583f0("Unbalanced begin/end empty");
                        throw th;
                    }
                    c5078c07.f20529k = i102 - 1;
                    C5084F0 c5084f04 = this.f20732H;
                    int i103 = c5084f04.f20578v;
                    c5084f04.m8358i();
                    if (this.f20730F.f20529k > 0) {
                        c5155q2 = this;
                    } else {
                        int i104 = (-2) - i103;
                        this.f20732H.m8359j();
                        this.f20732H.m8355e(true);
                        C5127c c5127c = this.f20737M;
                        if (this.f20738N.f22398e.m9226m0()) {
                            C5080D0 c5080d03 = this.f20731G;
                            c5582b.m9232b();
                            c5582b.m9234d(false);
                            C5078C0 c5078c08 = c5582b.f22386a.f20730F;
                            if (c5078c08.f20521c > 0) {
                                int i105 = c5078c08.f20527i;
                                i15 = i45;
                                C1412v c1412v6 = c5582b.f22389d;
                                i16 = i104;
                                int i106 = c1412v6.f4925b;
                                if ((i106 > 0 ? c1412v6.f4924a[i106 - 1] : -2) != i105) {
                                    if (!c5582b.f22388c && c5582b.f22390e) {
                                        c5582b.m9234d(false);
                                        C5581a c5581a5 = c5582b.f22387b;
                                        c5581a5.getClass();
                                        c5581a5.f22385e.m9229p0(C5592l.f22408c);
                                        c5582b.f22388c = true;
                                    }
                                    if (i105 > 0) {
                                        C5127c m8312a2 = c5078c08.m8312a(i105);
                                        c1412v6.m3100b(i105);
                                        c5582b.m9234d(false);
                                        C5581a c5581a6 = c5582b.f22387b;
                                        c5581a6.getClass();
                                        C5591k c5591k2 = C5591k.f22407c;
                                        C5580E c5580e5 = c5581a6.f22385e;
                                        c5580e5.m9230q0(c5591k2);
                                        AbstractC3487a.m6329e0(c5580e5, 0, m8312a2);
                                        int i107 = c5580e5.f22383k;
                                        int i108 = c5591k2.f22371a;
                                        int m9223j05 = C5580E.m9223j0(c5580e5, i108);
                                        c5080d02 = c5080d03;
                                        int i109 = c5591k2.f22372b;
                                        if (i107 != m9223j05 || c5580e5.f22384l != C5580E.m9223j0(c5580e5, i109)) {
                                            int i110 = 1;
                                            StringBuilder sb9 = new StringBuilder();
                                            int i111 = 0;
                                            int i112 = 0;
                                            while (i111 < i108) {
                                                if (((i110 << i111) & c5580e5.f22383k) != 0) {
                                                    if (i112 > 0) {
                                                        sb9.append(", ");
                                                    }
                                                    sb9.append(c5591k2.mo9193b(i111));
                                                    i112++;
                                                }
                                                i111++;
                                                i110 = 1;
                                            }
                                            String sb10 = sb9.toString();
                                            StringBuilder m8451v3 = AbstractC5147m.m8451v(sb10, "StringBuilder().apply(builderAction).toString()");
                                            int i113 = 0;
                                            int i114 = 0;
                                            while (i113 < i109) {
                                                int i115 = i109;
                                                if (((1 << i113) & c5580e5.f22384l) != 0) {
                                                    if (i112 > 0) {
                                                        m8451v3.append(", ");
                                                    }
                                                    m8451v3.append(c5591k2.mo9194c(i113));
                                                    i114++;
                                                }
                                                i113++;
                                                i109 = i115;
                                            }
                                            String sb11 = m8451v3.toString();
                                            AbstractC5444k.m9027g(sb11, "StringBuilder().apply(builderAction).toString()");
                                            StringBuilder sb12 = new StringBuilder("Error while pushing ");
                                            sb12.append(c5591k2);
                                            sb12.append(". Not all arguments were provided. Missing ");
                                            AbstractC5147m.m8425D(sb12, i112, " int arguments (", sb10, ") and ");
                                            AbstractC5147m.m8429H(sb12, i114, " object arguments (", sb11, ").");
                                            throw th;
                                        }
                                        c5582b.f22388c = true;
                                        c5582b.m9233c();
                                        C5581a c5581a7 = c5582b.f22387b;
                                        c5581a7.getClass();
                                        c5594n = C5594n.f22414c;
                                        C5580E c5580e6 = c5581a7.f22385e;
                                        c5580e6.m9230q0(c5594n);
                                        AbstractC3487a.m6329e0(c5580e6, 0, c5127c);
                                        AbstractC3487a.m6329e0(c5580e6, 1, c5080d02);
                                        i22 = c5580e6.f22383k;
                                        i23 = c5594n.f22371a;
                                        m9223j03 = C5580E.m9223j0(c5580e6, i23);
                                        i24 = c5594n.f22372b;
                                        if (i22 == m9223j03 || c5580e6.f22384l != C5580E.m9223j0(c5580e6, i24)) {
                                            StringBuilder sb13 = new StringBuilder();
                                            i25 = 0;
                                            int i116 = 0;
                                            while (i25 < i23) {
                                                int i117 = i23;
                                                if ((c5580e6.f22383k & (1 << i25)) != 0) {
                                                    if (i116 > 0) {
                                                        sb13.append(", ");
                                                    }
                                                    sb13.append(c5594n.mo9193b(i25));
                                                    i116++;
                                                }
                                                i25++;
                                                i23 = i117;
                                            }
                                            String sb14 = sb13.toString();
                                            StringBuilder m8451v4 = AbstractC5147m.m8451v(sb14, "StringBuilder().apply(builderAction).toString()");
                                            i26 = 0;
                                            int i118 = 0;
                                            while (i26 < i24) {
                                                int i119 = i24;
                                                if (((1 << i26) & c5580e6.f22384l) != 0) {
                                                    if (i116 > 0) {
                                                        m8451v4.append(", ");
                                                    }
                                                    m8451v4.append(c5594n.mo9194c(i26));
                                                    i118++;
                                                }
                                                i26++;
                                                i24 = i119;
                                            }
                                            String sb15 = m8451v4.toString();
                                            AbstractC5444k.m9027g(sb15, "StringBuilder().apply(builderAction).toString()");
                                            StringBuilder sb16 = new StringBuilder("Error while pushing ");
                                            sb16.append(c5594n);
                                            sb16.append(". Not all arguments were provided. Missing ");
                                            AbstractC5147m.m8425D(sb16, i116, " int arguments (", sb14, ") and ");
                                            AbstractC5147m.m8429H(sb16, i118, " object arguments (", sb15, ").");
                                            throw th;
                                        }
                                        c5155q2 = this;
                                    }
                                }
                            } else {
                                i15 = i45;
                                i16 = i104;
                            }
                            c5080d02 = c5080d03;
                            c5582b.m9233c();
                            C5581a c5581a72 = c5582b.f22387b;
                            c5581a72.getClass();
                            c5594n = C5594n.f22414c;
                            C5580E c5580e62 = c5581a72.f22385e;
                            c5580e62.m9230q0(c5594n);
                            AbstractC3487a.m6329e0(c5580e62, 0, c5127c);
                            AbstractC3487a.m6329e0(c5580e62, 1, c5080d02);
                            i22 = c5580e62.f22383k;
                            i23 = c5594n.f22371a;
                            m9223j03 = C5580E.m9223j0(c5580e62, i23);
                            i24 = c5594n.f22372b;
                            if (i22 == m9223j03) {
                            }
                            StringBuilder sb132 = new StringBuilder();
                            i25 = 0;
                            int i1162 = 0;
                            while (i25 < i23) {
                            }
                            String sb142 = sb132.toString();
                            StringBuilder m8451v42 = AbstractC5147m.m8451v(sb142, "StringBuilder().apply(builderAction).toString()");
                            i26 = 0;
                            int i1182 = 0;
                            while (i26 < i24) {
                            }
                            String sb152 = m8451v42.toString();
                            AbstractC5444k.m9027g(sb152, "StringBuilder().apply(builderAction).toString()");
                            StringBuilder sb162 = new StringBuilder("Error while pushing ");
                            sb162.append(c5594n);
                            sb162.append(". Not all arguments were provided. Missing ");
                            AbstractC5147m.m8425D(sb162, i1162, " int arguments (", sb142, ") and ");
                            AbstractC5147m.m8429H(sb162, i1182, " object arguments (", sb152, ").");
                            throw th;
                        }
                        i15 = i45;
                        i16 = i104;
                        C5080D0 c5080d04 = this.f20731G;
                        C5583c c5583c3 = this.f20738N;
                        c5582b.m9232b();
                        c5582b.m9234d(false);
                        C5078C0 c5078c09 = c5582b.f22386a.f20730F;
                        if (c5078c09.f20521c > 0) {
                            int i120 = c5078c09.f20527i;
                            C1412v c1412v7 = c5582b.f22389d;
                            int i121 = c1412v7.f4925b;
                            if ((i121 > 0 ? c1412v7.f4924a[i121 - 1] : -2) != i120) {
                                if (c5582b.f22388c || !c5582b.f22390e) {
                                    c5583c = c5583c3;
                                } else {
                                    c5582b.m9234d(false);
                                    C5581a c5581a8 = c5582b.f22387b;
                                    c5581a8.getClass();
                                    c5583c = c5583c3;
                                    c5581a8.f22385e.m9229p0(C5592l.f22408c);
                                    c5582b.f22388c = true;
                                }
                                if (i120 > 0) {
                                    C5127c m8312a3 = c5078c09.m8312a(i120);
                                    c1412v7.m3100b(i120);
                                    c5582b.m9234d(false);
                                    C5581a c5581a9 = c5582b.f22387b;
                                    c5581a9.getClass();
                                    C5591k c5591k3 = C5591k.f22407c;
                                    C5580E c5580e7 = c5581a9.f22385e;
                                    c5580e7.m9230q0(c5591k3);
                                    AbstractC3487a.m6329e0(c5580e7, 0, m8312a3);
                                    int i122 = c5580e7.f22383k;
                                    int i123 = c5591k3.f22371a;
                                    int m9223j06 = C5580E.m9223j0(c5580e7, i123);
                                    c5080d0 = c5080d04;
                                    int i124 = c5591k3.f22372b;
                                    if (i122 != m9223j06 || c5580e7.f22384l != C5580E.m9223j0(c5580e7, i124)) {
                                        int i125 = 1;
                                        StringBuilder sb17 = new StringBuilder();
                                        int i126 = 0;
                                        int i127 = 0;
                                        while (i126 < i123) {
                                            if (((i125 << i126) & c5580e7.f22383k) != 0) {
                                                if (i127 > 0) {
                                                    sb17.append(", ");
                                                }
                                                sb17.append(c5591k3.mo9193b(i126));
                                                i127++;
                                            }
                                            i126++;
                                            i125 = 1;
                                        }
                                        String sb18 = sb17.toString();
                                        StringBuilder m8451v5 = AbstractC5147m.m8451v(sb18, "StringBuilder().apply(builderAction).toString()");
                                        int i128 = 0;
                                        int i129 = 0;
                                        while (i128 < i124) {
                                            int i130 = i124;
                                            if (((1 << i128) & c5580e7.f22384l) != 0) {
                                                if (i127 > 0) {
                                                    m8451v5.append(", ");
                                                }
                                                m8451v5.append(c5591k3.mo9194c(i128));
                                                i129++;
                                            }
                                            i128++;
                                            i124 = i130;
                                        }
                                        String sb19 = m8451v5.toString();
                                        AbstractC5444k.m9027g(sb19, "StringBuilder().apply(builderAction).toString()");
                                        StringBuilder sb20 = new StringBuilder("Error while pushing ");
                                        sb20.append(c5591k3);
                                        sb20.append(". Not all arguments were provided. Missing ");
                                        AbstractC5147m.m8425D(sb20, i127, " int arguments (", sb18, ") and ");
                                        AbstractC5147m.m8429H(sb20, i129, " object arguments (", sb19, ").");
                                        throw th;
                                    }
                                    c5582b.f22388c = true;
                                } else {
                                    c5080d0 = c5080d04;
                                }
                                c5582b.m9233c();
                                C5581a c5581a10 = c5582b.f22387b;
                                c5581a10.getClass();
                                c5595o = C5595o.f22415c;
                                C5580E c5580e8 = c5581a10.f22385e;
                                c5580e8.m9230q0(c5595o);
                                AbstractC3487a.m6329e0(c5580e8, 0, c5127c);
                                AbstractC3487a.m6329e0(c5580e8, 1, c5080d0);
                                AbstractC3487a.m6329e0(c5580e8, 2, c5583c);
                                i17 = c5580e8.f22383k;
                                i18 = c5595o.f22371a;
                                m9223j02 = C5580E.m9223j0(c5580e8, i18);
                                i19 = c5595o.f22372b;
                                if (i17 == m9223j02 || c5580e8.f22384l != C5580E.m9223j0(c5580e8, i19)) {
                                    StringBuilder sb21 = new StringBuilder();
                                    i20 = 0;
                                    int i131 = 0;
                                    while (i20 < i18) {
                                        int i132 = i18;
                                        if (((1 << i20) & c5580e8.f22383k) != 0) {
                                            if (i131 > 0) {
                                                sb21.append(", ");
                                            }
                                            sb21.append(c5595o.mo9193b(i20));
                                            i131++;
                                        }
                                        i20++;
                                        i18 = i132;
                                    }
                                    String sb22 = sb21.toString();
                                    StringBuilder m8451v6 = AbstractC5147m.m8451v(sb22, "StringBuilder().apply(builderAction).toString()");
                                    i21 = 0;
                                    int i133 = 0;
                                    while (i21 < i19) {
                                        int i134 = i19;
                                        if (((1 << i21) & c5580e8.f22384l) != 0) {
                                            if (i131 > 0) {
                                                m8451v6.append(", ");
                                            }
                                            m8451v6.append(c5595o.mo9194c(i21));
                                            i133++;
                                        }
                                        i21++;
                                        i19 = i134;
                                    }
                                    String sb23 = m8451v6.toString();
                                    AbstractC5444k.m9027g(sb23, "StringBuilder().apply(builderAction).toString()");
                                    StringBuilder sb24 = new StringBuilder("Error while pushing ");
                                    sb24.append(c5595o);
                                    sb24.append(". Not all arguments were provided. Missing ");
                                    AbstractC5147m.m8425D(sb24, i131, " int arguments (", sb22, ") and ");
                                    AbstractC5147m.m8429H(sb24, i133, " object arguments (", sb23, ").");
                                    throw th;
                                }
                                c5155q2 = this;
                                c5155q2.f20738N = new C5583c();
                            }
                        }
                        c5080d0 = c5080d04;
                        c5583c = c5583c3;
                        c5582b.m9233c();
                        C5581a c5581a102 = c5582b.f22387b;
                        c5581a102.getClass();
                        c5595o = C5595o.f22415c;
                        C5580E c5580e82 = c5581a102.f22385e;
                        c5580e82.m9230q0(c5595o);
                        AbstractC3487a.m6329e0(c5580e82, 0, c5127c);
                        AbstractC3487a.m6329e0(c5580e82, 1, c5080d0);
                        AbstractC3487a.m6329e0(c5580e82, 2, c5583c);
                        i17 = c5580e82.f22383k;
                        i18 = c5595o.f22371a;
                        m9223j02 = C5580E.m9223j0(c5580e82, i18);
                        i19 = c5595o.f22372b;
                        if (i17 == m9223j02) {
                        }
                        StringBuilder sb212 = new StringBuilder();
                        i20 = 0;
                        int i1312 = 0;
                        while (i20 < i18) {
                        }
                        String sb222 = sb212.toString();
                        StringBuilder m8451v62 = AbstractC5147m.m8451v(sb222, "StringBuilder().apply(builderAction).toString()");
                        i21 = 0;
                        int i1332 = 0;
                        while (i21 < i19) {
                        }
                        String sb232 = m8451v62.toString();
                        AbstractC5444k.m9027g(sb232, "StringBuilder().apply(builderAction).toString()");
                        StringBuilder sb242 = new StringBuilder("Error while pushing ");
                        sb242.append(c5595o);
                        sb242.append(". Not all arguments were provided. Missing ");
                        AbstractC5147m.m8425D(sb242, i1312, " int arguments (", sb222, ") and ");
                        AbstractC5147m.m8429H(sb242, i1332, " object arguments (", sb232, ").");
                        throw th;
                        c5155q2.f20739O = false;
                        if (c5155q2.f20743c.f20536n == 0) {
                            i45 = i15;
                        } else {
                            int i135 = i16;
                            c5155q2.m8519f0(i135, 0);
                            i45 = i15;
                            c5155q2.m8521g0(i135, i45);
                        }
                    }
                    c5155q = c5155q2;
                }
                c5140i0 = (C5140i0) c5155q.f20748h.f20693a.remove(r1.size() - 1);
                if (c5140i0 != null && !z10) {
                    c5140i0.f20688c++;
                }
                c5155q.f20749i = c5140i0;
                c5155q.f20750j = c1412v.m3099a() + i45;
                c5155q.f20752l = c1412v.m3099a();
                c5155q.f20751k = c1412v.m3099a() + i45;
            }
        }
        c1412v = c1412v2;
        c5582b = c5582b3;
        th = null;
        i8 = this.f20750j;
        while (true) {
            c5078c0 = this.f20730F;
            if (c5078c0.f20529k <= 0) {
                m8494L();
                c5582b.m9235e(i8, this.f20730F.m8323l());
                AbstractC5157r.m8601u(arrayList3, i27, this.f20730F.f20525g);
                i45 = i45;
            }
        }
        z9 = this.f20739O;
        if (z9) {
        }
        c5140i0 = (C5140i0) c5155q.f20748h.f20693a.remove(r1.size() - 1);
        if (c5140i0 != null) {
            c5140i0.f20688c++;
        }
        c5155q.f20749i = c5140i0;
        c5155q.f20750j = c1412v.m3099a() + i45;
        c5155q.f20752l = c1412v.m3099a();
        c5155q.f20751k = c1412v.m3099a() + i45;
    }

    /* renamed from: r */
    public final void m8537r() {
        m8536q(false);
        C5154p0 m8484B = m8484B();
        if (m8484B != null) {
            int i8 = m8484B.f20718a;
            if ((i8 & 1) != 0) {
                m8484B.f20718a = i8 | 2;
            }
        }
    }

    /* renamed from: s */
    public final void m8538s() {
        m8536q(true);
    }

    /* renamed from: t */
    public final void m8539t() {
        m8536q(false);
    }

    /* renamed from: u */
    public final void m8540u() {
        m8536q(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0095  */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v11 */
    /* JADX WARN: Type inference failed for: r16v12 */
    /* JADX WARN: Type inference failed for: r16v4, types: [java.lang.Throwable] */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C5154p0 m8541v() {
        C5154p0 c5154p0;
        ?? r16;
        C5154p0 c5154p02;
        C5127c m8312a;
        C5152o0 c5152o0;
        C5152o0 c5152o02;
        C5144k0 c5144k0 = this.f20728D;
        if (c5144k0.f20693a.isEmpty()) {
            c5154p0 = null;
        } else {
            ArrayList arrayList = c5144k0.f20693a;
            c5154p0 = (C5154p0) arrayList.remove(arrayList.size() - 1);
        }
        if (c5154p0 != null) {
            c5154p0.f20718a &= -9;
        }
        if (c5154p0 != null) {
            int i8 = this.f20725A;
            C10843w c10843w = c5154p0.f20723f;
            if (c10843w != null && (c5154p0.f20718a & 16) == 0) {
                Object[] objArr = c10843w.f46105b;
                int[] iArr = c10843w.f46106c;
                long[] jArr = c10843w.f46104a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i9 = 0;
                    loop0: while (true) {
                        long j8 = jArr[i9];
                        if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i10 = 8 - ((~(i9 - length)) >>> 31);
                            c5152o0 = null;
                            r16 = 0;
                            c5152o0 = null;
                            for (int i11 = 0; i11 < i10; i11++) {
                                if ((j8 & 255) < 128) {
                                    int i12 = (i9 << 3) + i11;
                                    Object obj = objArr[i12];
                                    if (iArr[i12] != i8) {
                                        c5152o02 = new C5152o0(c5154p0, i8, c10843w, 0);
                                        break loop0;
                                    }
                                }
                                j8 >>= 8;
                            }
                            if (i10 != 8) {
                                break;
                            }
                        } else {
                            c5152o0 = null;
                        }
                        if (i9 == length) {
                            break;
                        }
                        i9++;
                    }
                    if (c5152o02 != null) {
                        C5581a c5581a = this.f20736L.f22387b;
                        c5581a.getClass();
                        C5588h c5588h = C5588h.f22404c;
                        C5580E c5580e = c5581a.f22385e;
                        c5580e.m9230q0(c5588h);
                        AbstractC3487a.m6329e0(c5580e, 0, c5152o02);
                        AbstractC3487a.m6329e0(c5580e, 1, this.f20747g);
                        int i13 = c5580e.f22383k;
                        int i14 = c5588h.f22371a;
                        int m9223j0 = C5580E.m9223j0(c5580e, i14);
                        int i15 = c5588h.f22372b;
                        if (i13 != m9223j0 || c5580e.f22384l != C5580E.m9223j0(c5580e, i15)) {
                            StringBuilder sb = new StringBuilder();
                            int i16 = 0;
                            for (int i17 = 0; i17 < i14; i17++) {
                                if (((1 << i17) & c5580e.f22383k) != 0) {
                                    if (i16 > 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(c5588h.mo9193b(i17));
                                    i16++;
                                }
                            }
                            String sb2 = sb.toString();
                            StringBuilder m8451v = AbstractC5147m.m8451v(sb2, "StringBuilder().apply(builderAction).toString()");
                            int i18 = 0;
                            for (int i19 = 0; i19 < i15; i19++) {
                                if (((1 << i19) & c5580e.f22384l) != 0) {
                                    if (i16 > 0) {
                                        m8451v.append(", ");
                                    }
                                    m8451v.append(c5588h.mo9194c(i19));
                                    i18++;
                                }
                            }
                            String sb3 = m8451v.toString();
                            AbstractC5444k.m9027g(sb3, "StringBuilder().apply(builderAction).toString()");
                            StringBuilder sb4 = new StringBuilder("Error while pushing ");
                            sb4.append(c5588h);
                            sb4.append(". Not all arguments were provided. Missing ");
                            AbstractC5147m.m8425D(sb4, i16, " int arguments (", sb2, ") and ");
                            AbstractC5147m.m8429H(sb4, i18, " object arguments (", sb3, ").");
                            throw r16;
                        }
                    }
                }
            }
            c5152o0 = null;
            c5152o02 = c5152o0;
            r16 = c5152o0;
            if (c5152o02 != null) {
            }
        } else {
            r16 = 0;
        }
        if (c5154p0 != null) {
            int i20 = c5154p0.f20718a;
            if ((i20 & 16) == 0 && ((i20 & 1) != 0 || this.f20756p)) {
                if (c5154p0.f20720c == null) {
                    if (this.f20739O) {
                        C5084F0 c5084f0 = this.f20732H;
                        m8312a = c5084f0.m8352b(c5084f0.f20578v);
                    } else {
                        C5078C0 c5078c0 = this.f20730F;
                        m8312a = c5078c0.m8312a(c5078c0.f20527i);
                    }
                    c5154p0.f20720c = m8312a;
                }
                c5154p0.f20718a &= -5;
                c5154p02 = c5154p0;
                m8536q(false);
                return c5154p02;
            }
        }
        c5154p02 = r16;
        m8536q(false);
        return c5154p02;
    }

    /* renamed from: w */
    public final void m8542w() {
        m8536q(false);
        this.f20742b.mo8459b();
        m8536q(false);
        C5582b c5582b = this.f20736L;
        if (c5582b.f22388c) {
            c5582b.m9234d(false);
            c5582b.m9234d(false);
            C5581a c5581a = c5582b.f22387b;
            c5581a.getClass();
            c5581a.f22385e.m9229p0(C5589i.f22405c);
            c5582b.f22388c = false;
        }
        c5582b.m9232b();
        if (!(c5582b.f22389d.f4925b == 0)) {
            AbstractC5157r.m8546A("Missed recording an endGroup()");
            throw null;
        }
        if (!this.f20748h.f20693a.isEmpty()) {
            AbstractC5157r.m8546A("Start/end imbalance");
            throw null;
        }
        m8526j();
        this.f20730F.m8314c();
        this.f20762v = this.f20763w.m3099a() != 0;
    }

    /* renamed from: x */
    public final void m8543x(boolean z8, C5140i0 c5140i0) {
        this.f20748h.f20693a.add(this.f20749i);
        this.f20749i = c5140i0;
        int i8 = this.f20751k;
        C1412v c1412v = this.f20753m;
        c1412v.m3100b(i8);
        c1412v.m3100b(this.f20752l);
        c1412v.m3100b(this.f20750j);
        if (z8) {
            this.f20750j = 0;
        }
        this.f20751k = 0;
        this.f20752l = 0;
    }

    /* renamed from: y */
    public final void m8544y() {
        C5080D0 c5080d0 = new C5080D0();
        if (this.f20726B) {
            c5080d0.m8327h();
        }
        if (this.f20742b.mo8460c()) {
            c5080d0.f20544v = new C10838r();
        }
        this.f20731G = c5080d0;
        C5084F0 m8329k = c5080d0.m8329k();
        m8329k.m8355e(true);
        this.f20732H = m8329k;
    }

    /* renamed from: z */
    public final C6491A m8545z() {
        return this.f20741a;
    }
}
