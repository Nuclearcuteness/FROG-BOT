package p344n2;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseIntArray;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import p003A2.C0031B0;
import p003A2.C0047P;
import p003A2.C0059b;
import p003A2.C0105y;
import p003A2.InterfaceC0084n0;
import p003A2.InterfaceC0092r0;
import p008B.AbstractC0203L;
import p011B2.AbstractC0322f;
import p029D2.InterfaceC0583x;
import p037E2.C0723e;
import p037E2.C0726h;
import p037E2.C0727i;
import p037E2.C0734p;
import p037E2.InterfaceC0728j;
import p037E2.InterfaceC0730l;
import p037E2.InterfaceC0731m;
import p058G5.AbstractC1302e;
import p072I2.C1742n;
import p072I2.InterfaceC1718C;
import p072I2.InterfaceC1724I;
import p072I2.InterfaceC1745q;
import p101L5.C2967i;
import p112N.C3113J;
import p129P.AbstractC3489c;
import p172U1.AbstractC4668T;
import p172U1.C4667S;
import p172U1.C4701n;
import p172U1.C4708q0;
import p172U1.C4709r;
import p172U1.C4711s;
import p188W.AbstractC5147m;
import p189W0.C5179E;
import p191W2.C5229h;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5619b;
import p199X1.AbstractC5622e;
import p199X1.C5615E;
import p199X1.C5642y;
import p225a2.C5872G;
import p225a2.C5889m;
import p225a2.C5901y;
import p225a2.InterfaceC5884h;
import p279g2.C7414P;
import p279g2.C7415Q;
import p301i6.AbstractC8312K;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8367u;
import p301i6.C8316O;
import p301i6.C8354n0;
import p304j$.util.Objects;
import p335m2.C10132m;
import p335m2.InterfaceC10135p;
import p335m2.RunnableC10124e;
import p361p2.AbstractC10569j;
import p361p2.C10561b;
import p361p2.C10562c;
import p361p2.C10566g;
import p361p2.C10568i;
import p361p2.C10571l;

/* renamed from: n2.q */
/* loaded from: classes3.dex */
public final class C10287q implements InterfaceC0728j, InterfaceC0731m, InterfaceC0092r0, InterfaceC1745q, InterfaceC0084n0 {

    /* renamed from: k0 */
    public static final Set f43873k0 = Collections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));

    /* renamed from: A */
    public final List f43874A;

    /* renamed from: B */
    public final RunnableC10284n f43875B;

    /* renamed from: C */
    public final RunnableC10284n f43876C;

    /* renamed from: D */
    public final Handler f43877D;

    /* renamed from: E */
    public final ArrayList f43878E;

    /* renamed from: F */
    public final Map f43879F;

    /* renamed from: G */
    public AbstractC0322f f43880G;

    /* renamed from: H */
    public C10286p[] f43881H;

    /* renamed from: I */
    public int[] f43882I;

    /* renamed from: J */
    public final HashSet f43883J;

    /* renamed from: K */
    public final SparseIntArray f43884K;

    /* renamed from: L */
    public C10285o f43885L;

    /* renamed from: M */
    public int f43886M;

    /* renamed from: N */
    public int f43887N;

    /* renamed from: O */
    public boolean f43888O;

    /* renamed from: P */
    public boolean f43889P;

    /* renamed from: Q */
    public int f43890Q;

    /* renamed from: R */
    public C4711s f43891R;

    /* renamed from: S */
    public C4711s f43892S;

    /* renamed from: T */
    public boolean f43893T;

    /* renamed from: U */
    public C0031B0 f43894U;

    /* renamed from: V */
    public Set f43895V;

    /* renamed from: W */
    public int[] f43896W;

    /* renamed from: X */
    public int f43897X;

    /* renamed from: Y */
    public boolean f43898Y;

    /* renamed from: Z */
    public boolean[] f43899Z;

    /* renamed from: a0 */
    public boolean[] f43900a0;

    /* renamed from: b0 */
    public long f43901b0;

    /* renamed from: c0 */
    public long f43902c0;

    /* renamed from: d0 */
    public boolean f43903d0;

    /* renamed from: e0 */
    public boolean f43904e0;

    /* renamed from: f0 */
    public boolean f43905f0;

    /* renamed from: g0 */
    public boolean f43906g0;

    /* renamed from: h0 */
    public long f43907h0;

    /* renamed from: i0 */
    public C4701n f43908i0;

    /* renamed from: j0 */
    public C10280j f43909j0;

    /* renamed from: m */
    public final String f43910m;

    /* renamed from: n */
    public final int f43911n;

    /* renamed from: o */
    public final C5179E f43912o;

    /* renamed from: p */
    public final C10279i f43913p;

    /* renamed from: q */
    public final C0723e f43914q;

    /* renamed from: r */
    public final C4711s f43915r;

    /* renamed from: s */
    public final InterfaceC10135p f43916s;

    /* renamed from: t */
    public final C10132m f43917t;

    /* renamed from: u */
    public final C2967i f43918u;

    /* renamed from: v */
    public final C0734p f43919v = new C0734p("Loader:HlsSampleStreamWrapper");

    /* renamed from: w */
    public final C0047P f43920w;

    /* renamed from: x */
    public final int f43921x;

    /* renamed from: y */
    public final C3113J f43922y;

    /* renamed from: z */
    public final ArrayList f43923z;

    /* JADX WARN: Type inference failed for: r1v12, types: [n2.n] */
    /* JADX WARN: Type inference failed for: r1v13, types: [n2.n] */
    public C10287q(String str, int i8, C5179E c5179e, C10279i c10279i, Map map, C0723e c0723e, long j8, C4711s c4711s, InterfaceC10135p interfaceC10135p, C10132m c10132m, C2967i c2967i, C0047P c0047p, int i9) {
        this.f43910m = str;
        this.f43911n = i8;
        this.f43912o = c5179e;
        this.f43913p = c10279i;
        this.f43879F = map;
        this.f43914q = c0723e;
        this.f43915r = c4711s;
        this.f43916s = interfaceC10135p;
        this.f43917t = c10132m;
        this.f43918u = c2967i;
        this.f43920w = c0047p;
        this.f43921x = i9;
        C3113J c3113j = new C3113J(2);
        c3113j.f11145o = null;
        c3113j.f11144n = false;
        c3113j.f11146p = null;
        this.f43922y = c3113j;
        this.f43882I = new int[0];
        Set set = f43873k0;
        this.f43883J = new HashSet(set.size());
        this.f43884K = new SparseIntArray(set.size());
        this.f43881H = new C10286p[0];
        this.f43900a0 = new boolean[0];
        this.f43899Z = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.f43923z = arrayList;
        this.f43874A = Collections.unmodifiableList(arrayList);
        this.f43878E = new ArrayList();
        final int i10 = 0;
        this.f43875B = new Runnable(this) { // from class: n2.n

            /* renamed from: n */
            public final /* synthetic */ C10287q f43863n;

            {
                this.f43863n = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i10) {
                    case 0:
                        this.f43863n.m16408F();
                        break;
                    default:
                        C10287q c10287q = this.f43863n;
                        c10287q.f43888O = true;
                        c10287q.m16408F();
                        break;
                }
            }
        };
        final int i11 = 1;
        this.f43876C = new Runnable(this) { // from class: n2.n

            /* renamed from: n */
            public final /* synthetic */ C10287q f43863n;

            {
                this.f43863n = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i11) {
                    case 0:
                        this.f43863n.m16408F();
                        break;
                    default:
                        C10287q c10287q = this.f43863n;
                        c10287q.f43888O = true;
                        c10287q.m16408F();
                        break;
                }
            }
        };
        this.f43877D = AbstractC5617G.m9308n(null);
        this.f43901b0 = j8;
        this.f43902c0 = j8;
    }

    /* renamed from: D */
    public static int m16402D(int i8) {
        if (i8 == 1) {
            return 2;
        }
        if (i8 != 2) {
            return i8 != 3 ? 0 : 1;
        }
        return 3;
    }

    /* renamed from: v */
    public static C1742n m16403v(int i8, int i9) {
        AbstractC5622e.m9364k("HlsSampleStreamWrapper", "Unmapped track with id " + i8 + " of type " + i9);
        return new C1742n();
    }

    /* renamed from: z */
    public static C4711s m16404z(C4711s c4711s, C4711s c4711s2, boolean z8) {
        String str;
        String str2;
        if (c4711s == null) {
            return c4711s2;
        }
        String str3 = c4711s2.f18564n;
        int m7734i = AbstractC4668T.m7734i(str3);
        String str4 = c4711s.f18561k;
        if (AbstractC5617G.m9318x(m7734i, str4) == 1) {
            str2 = AbstractC5617G.m9319y(m7734i, str4);
            str = AbstractC4668T.m7730e(str2);
        } else {
            String m7728c = AbstractC4668T.m7728c(str4, str3);
            str = str3;
            str2 = m7728c;
        }
        C4709r m7810a = c4711s2.m7810a();
        m7810a.f18468a = c4711s.f18551a;
        m7810a.f18469b = c4711s.f18552b;
        m7810a.f18470c = AbstractC8318Q.m13922p(c4711s.f18553c);
        m7810a.f18471d = c4711s.f18554d;
        m7810a.f18472e = c4711s.f18555e;
        m7810a.f18473f = c4711s.f18556f;
        m7810a.f18475h = z8 ? c4711s.f18558h : -1;
        m7810a.f18476i = z8 ? c4711s.f18559i : -1;
        m7810a.f18477j = str2;
        if (m7734i == 2) {
            m7810a.f18487t = c4711s.f18571u;
            m7810a.f18488u = c4711s.f18572v;
            m7810a.f18491x = c4711s.f18575y;
        }
        if (str != null) {
            m7810a.m7807d(str);
        }
        int i8 = c4711s.f18540F;
        if (i8 != -1 && m7734i == 1) {
            m7810a.f18458E = i8;
        }
        C4667S c4667s = c4711s.f18562l;
        if (c4667s != null) {
            C4667S c4667s2 = c4711s2.f18562l;
            if (c4667s2 != null) {
                c4667s = c4667s2.m7725b(c4667s);
            }
            m7810a.f18478k = c4667s;
        }
        return new C4711s(m7810a);
    }

    /* renamed from: A */
    public final void m16405A(int i8) {
        ArrayList arrayList;
        AbstractC3489c.m6426F(!this.f43919v.m1597d());
        while (true) {
            arrayList = this.f43923z;
            if (i8 >= arrayList.size()) {
                i8 = -1;
                break;
            } else if (m16414e(i8)) {
                break;
            } else {
                i8++;
            }
        }
        if (i8 == -1) {
            return;
        }
        long j8 = m16406C().f1041t;
        C10280j c10280j = (C10280j) arrayList.get(i8);
        AbstractC5617G.m9287c0(i8, arrayList.size(), arrayList);
        for (int i9 = 0; i9 < this.f43881H.length; i9++) {
            this.f43881H[i9].m306n(c10280j.m16391f(i9));
        }
        if (arrayList.isEmpty()) {
            this.f43902c0 = this.f43901b0;
        } else {
            ((C10280j) AbstractC8367u.m13987p(arrayList)).f43816V = true;
        }
        this.f43905f0 = false;
        this.f43920w.m102I(this.f43886M, c10280j.f1040s, j8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r1v15, types: [n2.p[]] */
    /* JADX WARN: Type inference failed for: r2v1, types: [n2.p[]] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [I2.I] */
    /* JADX WARN: Type inference failed for: r6v4, types: [A2.o0, n2.p] */
    /* JADX WARN: Type inference failed for: r6v5, types: [I2.n] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    @Override // p072I2.InterfaceC1745q
    /* renamed from: B */
    public final InterfaceC1724I mo233B(int i8, int i9) {
        Integer valueOf = Integer.valueOf(i9);
        Set set = f43873k0;
        boolean contains = set.contains(valueOf);
        HashSet hashSet = this.f43883J;
        SparseIntArray sparseIntArray = this.f43884K;
        ?? r62 = 0;
        r62 = 0;
        if (contains) {
            AbstractC3489c.m6489z(set.contains(Integer.valueOf(i9)));
            int i10 = sparseIntArray.get(i9, -1);
            if (i10 != -1) {
                if (hashSet.add(Integer.valueOf(i9))) {
                    this.f43882I[i10] = i8;
                }
                r62 = this.f43882I[i10] == i8 ? this.f43881H[i10] : m16403v(i8, i9);
            }
        } else {
            int i11 = 0;
            while (true) {
                ?? r22 = this.f43881H;
                if (i11 >= r22.length) {
                    break;
                }
                if (this.f43882I[i11] == i8) {
                    r62 = r22[i11];
                    break;
                }
                i11++;
            }
        }
        if (r62 == 0) {
            if (this.f43906g0) {
                return m16403v(i8, i9);
            }
            int length = this.f43881H.length;
            boolean z8 = i9 == 1 || i9 == 2;
            r62 = new C10286p(this.f43914q, this.f43916s, this.f43917t, this.f43879F);
            r62.f321t = this.f43901b0;
            if (z8) {
                r62.f43872I = this.f43908i0;
                r62.f327z = true;
            }
            long j8 = this.f43907h0;
            if (r62.f300F != j8) {
                r62.f300F = j8;
                r62.f327z = true;
            }
            if (this.f43909j0 != null) {
                r62.f297C = r2.f43819w;
            }
            r62.f307f = this;
            int i12 = length + 1;
            int[] copyOf = Arrays.copyOf(this.f43882I, i12);
            this.f43882I = copyOf;
            copyOf[length] = i8;
            C10286p[] c10286pArr = this.f43881H;
            String str = AbstractC5617G.f22445a;
            ?? copyOf2 = Arrays.copyOf(c10286pArr, c10286pArr.length + 1);
            copyOf2[c10286pArr.length] = r62;
            this.f43881H = (C10286p[]) copyOf2;
            boolean[] copyOf3 = Arrays.copyOf(this.f43900a0, i12);
            this.f43900a0 = copyOf3;
            copyOf3[length] = z8;
            this.f43898Y |= z8;
            hashSet.add(Integer.valueOf(i9));
            sparseIntArray.append(i9, length);
            if (m16402D(i9) > m16402D(this.f43886M)) {
                this.f43887N = length;
                this.f43886M = i9;
            }
            this.f43899Z = Arrays.copyOf(this.f43899Z, i12);
        }
        if (i9 != 5) {
            return r62;
        }
        if (this.f43885L == null) {
            this.f43885L = new C10285o(r62, this.f43921x);
        }
        return this.f43885L;
    }

    /* renamed from: C */
    public final C10280j m16406C() {
        return (C10280j) AbstractC5147m.m8441l(1, this.f43923z);
    }

    /* renamed from: E */
    public final boolean m16407E() {
        return this.f43902c0 != -9223372036854775807L;
    }

    /* renamed from: F */
    public final void m16408F() {
        int i8 = 0;
        if (!this.f43893T && this.f43896W == null && this.f43888O) {
            for (C10286p c10286p : this.f43881H) {
                if (c10286p.m315w() == null) {
                    return;
                }
            }
            C0031B0 c0031b0 = this.f43894U;
            if (c0031b0 != null) {
                int i9 = c0031b0.f58a;
                int[] iArr = new int[i9];
                this.f43896W = iArr;
                Arrays.fill(iArr, -1);
                for (int i10 = 0; i10 < i9; i10++) {
                    int i11 = 0;
                    while (true) {
                        C10286p[] c10286pArr = this.f43881H;
                        if (i11 < c10286pArr.length) {
                            C4711s m315w = c10286pArr[i11].m315w();
                            AbstractC3489c.m6427G(m315w);
                            C4711s c4711s = this.f43894U.m43a(i10).f18452d[0];
                            String str = c4711s.f18564n;
                            String str2 = m315w.f18564n;
                            int m7734i = AbstractC4668T.m7734i(str2);
                            if (m7734i == 3) {
                                if (Objects.equals(str2, str)) {
                                    if ((!"application/cea-608".equals(str2) && !"application/cea-708".equals(str2)) || m315w.f18545K == c4711s.f18545K) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                                i11++;
                            } else if (m7734i == AbstractC4668T.m7734i(str)) {
                                break;
                            } else {
                                i11++;
                            }
                        }
                    }
                    this.f43896W[i10] = i11;
                }
                ArrayList arrayList = this.f43878E;
                int size = arrayList.size();
                while (i8 < size) {
                    Object obj = arrayList.get(i8);
                    i8++;
                    ((C10283m) obj).m16400a();
                }
                return;
            }
            int length = this.f43881H.length;
            int i12 = 0;
            int i13 = -2;
            int i14 = -1;
            while (true) {
                if (i12 >= length) {
                    break;
                }
                C4711s m315w2 = this.f43881H[i12].m315w();
                AbstractC3489c.m6427G(m315w2);
                String str3 = m315w2.f18564n;
                int i15 = AbstractC4668T.m7741p(str3) ? 2 : AbstractC4668T.m7737l(str3) ? 1 : AbstractC4668T.m7740o(str3) ? 3 : -2;
                if (m16402D(i15) > m16402D(i13)) {
                    i14 = i12;
                    i13 = i15;
                } else if (i15 == i13 && i14 != -1) {
                    i14 = -1;
                }
                i12++;
            }
            C4708q0 c4708q0 = this.f43913p.f43782h;
            int i16 = c4708q0.f18449a;
            this.f43897X = -1;
            this.f43896W = new int[length];
            for (int i17 = 0; i17 < length; i17++) {
                this.f43896W[i17] = i17;
            }
            C4708q0[] c4708q0Arr = new C4708q0[length];
            int i18 = 0;
            while (i18 < length) {
                C4711s m315w3 = this.f43881H[i18].m315w();
                AbstractC3489c.m6427G(m315w3);
                String str4 = this.f43910m;
                C4711s c4711s2 = this.f43915r;
                if (i18 == i14) {
                    C4711s[] c4711sArr = new C4711s[i16];
                    for (int i19 = 0; i19 < i16; i19++) {
                        C4711s c4711s3 = c4708q0.f18452d[i19];
                        if (i13 == 1 && c4711s2 != null) {
                            c4711s3 = c4711s3.m7813e(c4711s2);
                        }
                        c4711sArr[i19] = i16 == 1 ? m315w3.m7813e(c4711s3) : m16404z(c4711s3, m315w3, true);
                    }
                    c4708q0Arr[i18] = new C4708q0(str4, c4711sArr);
                    this.f43897X = i18;
                } else {
                    if (i13 != 2 || !AbstractC4668T.m7737l(m315w3.f18564n)) {
                        c4711s2 = null;
                    }
                    StringBuilder m518s = AbstractC0203L.m518s(str4, ":muxed:");
                    m518s.append(i18 < i14 ? i18 : i18 - 1);
                    c4708q0Arr[i18] = new C4708q0(m518s.toString(), m16404z(c4711s2, m315w3, false));
                }
                i18++;
            }
            this.f43894U = m16415x(c4708q0Arr);
            AbstractC3489c.m6426F(this.f43895V == null);
            this.f43895V = Collections.EMPTY_SET;
            this.f43889P = true;
            this.f43912o.m8668w();
        }
    }

    /* renamed from: G */
    public final void m16409G() {
        this.f43919v.mo1596c();
        C10279i c10279i = this.f43913p;
        C0059b c0059b = c10279i.f43788n;
        if (c0059b != null) {
            throw c0059b;
        }
        Uri uri = c10279i.f43789o;
        if (uri == null || !uri.equals(c10279i.f43790p)) {
            return;
        }
        C10561b c10561b = (C10561b) c10279i.f43781g.f44753p.get(c10279i.f43789o);
        c10561b.f44738n.mo1596c();
        IOException iOException = c10561b.f44746v;
        if (iOException != null) {
            throw iOException;
        }
    }

    /* renamed from: H */
    public final void m16410H(C4708q0[] c4708q0Arr, int... iArr) {
        this.f43894U = m16415x(c4708q0Arr);
        this.f43895V = new HashSet();
        for (int i8 : iArr) {
            this.f43895V.add(this.f43894U.m43a(i8));
        }
        this.f43897X = 0;
        this.f43877D.post(new RunnableC10124e(2, this.f43912o));
        this.f43889P = true;
    }

    /* renamed from: I */
    public final void m16411I() {
        for (C10286p c10286p : this.f43881H) {
            c10286p.m288E(this.f43903d0);
        }
        this.f43903d0 = false;
    }

    /* renamed from: J */
    public final boolean m16412J(long j8, boolean z8) {
        C10280j c10280j;
        boolean z9;
        boolean m291H;
        this.f43901b0 = j8;
        if (m16407E()) {
            this.f43902c0 = j8;
            return true;
        }
        boolean z10 = this.f43913p.f43791q;
        ArrayList arrayList = this.f43923z;
        if (z10) {
            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                c10280j = (C10280j) arrayList.get(i8);
                if (c10280j.f1040s == j8) {
                    break;
                }
            }
        }
        c10280j = null;
        if (this.f43888O && !z8 && !arrayList.isEmpty()) {
            int length = this.f43881H.length;
            for (int i9 = 0; i9 < length; i9++) {
                C10286p c10286p = this.f43881H[i9];
                if (c10280j != null) {
                    m291H = c10286p.m290G(c10280j.m16391f(i9));
                } else {
                    long mo158l = mo158l();
                    m291H = c10286p.m291H(j8, mo158l == Long.MIN_VALUE || j8 < mo158l);
                }
                if (!m291H && (this.f43900a0[i9] || !this.f43898Y)) {
                    z9 = false;
                    break;
                }
            }
            z9 = true;
            if (z9) {
                return false;
            }
        }
        this.f43902c0 = j8;
        this.f43905f0 = false;
        arrayList.clear();
        C0734p c0734p = this.f43919v;
        if (!c0734p.m1597d()) {
            c0734p.f2571o = null;
            m16411I();
            return true;
        }
        if (this.f43888O) {
            for (C10286p c10286p2 : this.f43881H) {
                c10286p2.m303k();
            }
        }
        c0734p.m1594a();
        return true;
    }

    @Override // p037E2.InterfaceC0731m
    /* renamed from: a */
    public final void mo240a() {
        for (C10286p c10286p : this.f43881H) {
            c10286p.m287D();
        }
    }

    /* renamed from: c */
    public final void m16413c() {
        AbstractC3489c.m6426F(this.f43889P);
        this.f43894U.getClass();
        this.f43895V.getClass();
    }

    /* renamed from: e */
    public final boolean m16414e(int i8) {
        int i9 = i8;
        while (true) {
            ArrayList arrayList = this.f43923z;
            if (i9 >= arrayList.size()) {
                C10280j c10280j = (C10280j) arrayList.get(i8);
                for (int i10 = 0; i10 < this.f43881H.length; i10++) {
                    if (this.f43881H[i10].m312t() > c10280j.m16391f(i10)) {
                        return false;
                    }
                }
                return true;
            }
            if (((C10280j) arrayList.get(i9)).f43818X) {
                return false;
            }
            i9++;
        }
    }

    @Override // p003A2.InterfaceC0092r0
    /* renamed from: f */
    public final boolean mo156f() {
        return this.f43919v.m1597d();
    }

    @Override // p072I2.InterfaceC1745q
    /* renamed from: i */
    public final void mo243i() {
        this.f43906g0 = true;
        this.f43877D.post(this.f43876C);
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x041e  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x03f8  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0462  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x046a  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0128  */
    @Override // p003A2.InterfaceC0092r0
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean mo157j(C7415Q c7415q) {
        long max;
        long j8;
        long j9;
        List list;
        long j10;
        long j11;
        C10279i c10279i;
        C10279i c10279i2;
        long j12;
        Uri uri;
        C10562c c10562c;
        long j13;
        long j14;
        long j15;
        C10279i c10279i3;
        C10280j c10280j;
        Uri uri2;
        long j16;
        C10571l c10571l;
        int i8;
        C10278h m16384d;
        long j17;
        boolean z8;
        boolean z9;
        long j18;
        byte[] bArr;
        boolean z10;
        byte[] bArr2;
        InterfaceC5884h interfaceC5884h;
        C10568i c10568i;
        C0734p c0734p;
        C10278h c10278h;
        C5889m c5889m;
        InterfaceC5884h interfaceC5884h2;
        boolean z11;
        C5229h c5229h;
        C10272b c10272b;
        C5642y c5642y;
        C5615E c5615e;
        byte[] bArr3;
        InterfaceC5884h interfaceC5884h3;
        String str;
        C10561b c10561b;
        boolean z12;
        if (this.f43905f0) {
            return false;
        }
        C0734p c0734p2 = this.f43919v;
        if (c0734p2.m1597d() || c0734p2.m1595b()) {
            return false;
        }
        long j19 = -9223372036854775807L;
        if (m16407E()) {
            List list2 = Collections.EMPTY_LIST;
            long j20 = this.f43902c0;
            for (C10286p c10286p : this.f43881H) {
                c10286p.f321t = this.f43902c0;
            }
            list = list2;
            j8 = -9223372036854775807L;
            j10 = j20;
            j9 = j10;
        } else {
            C10280j m16406C = m16406C();
            boolean z13 = m16406C.f43814T;
            long j21 = m16406C.f1040s;
            if (z13 && m16406C.m16392g()) {
                long j22 = m16406C.f43817W;
                max = j22 != -9223372036854775807L ? j21 + j22 : -9223372036854775807L;
            } else {
                max = Math.max(this.f43901b0, j21);
            }
            long j23 = this.f43901b0;
            boolean z14 = this.f43888O;
            List list3 = this.f43874A;
            if (z14) {
                C10286p[] c10286pArr = this.f43881H;
                int length = c10286pArr.length;
                int i9 = 0;
                while (i9 < length) {
                    j23 = Math.max(j23, c10286pArr[i9].m310r());
                    i9++;
                    j19 = j19;
                }
            }
            j8 = j19;
            j9 = j23;
            list = list3;
            j10 = max;
        }
        C3113J c3113j = this.f43922y;
        c3113j.f11145o = null;
        c3113j.f11144n = false;
        c3113j.f11146p = null;
        boolean z15 = this.f43889P || !list.isEmpty();
        C10279i c10279i4 = this.f43913p;
        C10280j c10280j2 = list.isEmpty() ? null : (C10280j) AbstractC8367u.m13987p(list);
        int m7802b = c10280j2 == null ? -1 : c10279i4.f43782h.m7802b(c10280j2.f1037p);
        long j24 = c7415q.f30485a;
        long j25 = j10 - j24;
        long j26 = c10279i4.f43793s;
        long j27 = j26 != j8 ? j26 - j24 : j8;
        if (c10280j2 == null || c10279i4.f43791q) {
            j11 = j27;
            c10279i = c10279i4;
        } else {
            c10279i = c10279i4;
            j11 = j27;
            long j28 = c10280j2.f1041t - c10280j2.f1040s;
            j25 = Math.max(0L, j25 - j28);
            if (j11 != j8) {
                j12 = Math.max(0L, j11 - j28);
                c10279i2 = c10279i;
                c10279i2.f43792r.mo143j(j24, j25, j12, list, c10279i2.m16385a(c10280j2, j10));
                int mo144k = c10279i2.f43792r.mo144k();
                C10280j c10280j3 = c10280j2;
                boolean z16 = m7802b == mo144k;
                Uri[] uriArr = c10279i2.f43779e;
                uri = uriArr[mo144k];
                c10562c = c10279i2.f43781g;
                if (c10562c.m17084c(uri)) {
                    c3113j.f11146p = uri;
                    c10279i2.f43790p = uri;
                } else {
                    int i10 = m7802b;
                    C10571l m17082a = c10562c.m17082a(true, uri);
                    m17082a.getClass();
                    c10279i2.f43791q = m17082a.f44866c;
                    boolean z17 = m17082a.f44836o;
                    long j29 = m17082a.f44829h;
                    if (z17) {
                        j13 = j29;
                        j14 = j8;
                    } else {
                        j13 = j29;
                        j14 = (j13 + m17082a.f44842u) - c10562c.f44763z;
                    }
                    c10279i2.f43793s = j14;
                    long j30 = j13 - c10562c.f44763z;
                    Pair m16387c = c10279i2.m16387c(c10280j3, z16, m17082a, j30, j10);
                    C10279i c10279i5 = c10279i2;
                    long longValue = ((Long) m16387c.first).longValue();
                    int intValue = ((Integer) m16387c.second).intValue();
                    if (z16 && c10280j3 != null) {
                        j15 = j30;
                        if (longValue < m17082a.f44832k || ((m16384d = C10279i.m16384d(m17082a, longValue, intValue)) != null && j15 + m16384d.f43771a.f44813q < j9)) {
                            Uri uri3 = uriArr[i10];
                            C10571l m17082a2 = c10562c.m17082a(true, uri3);
                            m17082a2.getClass();
                            long j31 = m17082a2.f44829h - c10562c.f44763z;
                            Pair m16387c2 = c10279i5.m16387c(c10280j3, false, m17082a2, j31, j10);
                            c10279i3 = c10279i5;
                            c10280j = c10280j3;
                            long longValue2 = ((Long) m16387c2.first).longValue();
                            uri2 = uri3;
                            intValue = ((Integer) m16387c2.second).intValue();
                            j16 = longValue2;
                            j15 = j31;
                            c10571l = m17082a2;
                            i8 = i10;
                            if (i8 != i10 && i10 != -1) {
                                c10561b = (C10561b) c10562c.f44753p.get(uriArr[i10]);
                                if (c10561b != null) {
                                    c10561b.f44747w = false;
                                }
                            }
                            j17 = c10571l.f44832k;
                            if (j16 >= j17) {
                                c10279i3.f43788n = new C0059b();
                            } else {
                                C10278h m16384d2 = C10279i.m16384d(c10571l, j16, intValue);
                                if (m16384d2 == null) {
                                    if (c10571l.f44836o) {
                                        if (!z15) {
                                            AbstractC8318Q abstractC8318Q = c10571l.f44839r;
                                            if (!abstractC8318Q.isEmpty()) {
                                                m16384d2 = new C10278h((AbstractC10569j) AbstractC8367u.m13987p(abstractC8318Q), (j17 + abstractC8318Q.size()) - 1, -1);
                                            }
                                        }
                                        c3113j.f11144n = true;
                                    } else {
                                        c3113j.f11146p = uri2;
                                        c10279i3.f43790p = uri2;
                                    }
                                }
                                c10279i3.f43790p = null;
                                SystemClock.elapsedRealtime();
                                AbstractC10569j abstractC10569j = m16384d2.f43771a;
                                C10568i c10568i2 = abstractC10569j.f44810n;
                                String str2 = c10571l.f44864a;
                                Uri m9326F = (c10568i2 == null || (str = c10568i2.f44815s) == null) ? null : AbstractC5619b.m9326F(str2, str);
                                C10275e m16388e = c10279i3.m16388e(m9326F, i8, true);
                                c3113j.f11145o = m16388e;
                                if (m16388e == null) {
                                    String str3 = abstractC10569j.f44815s;
                                    Uri m9326F2 = str3 == null ? null : AbstractC5619b.m9326F(str2, str3);
                                    long j32 = j10;
                                    C10275e m16388e2 = c10279i3.m16388e(m9326F2, i8, false);
                                    c3113j.f11145o = m16388e2;
                                    if (m16388e2 == null) {
                                        boolean z18 = abstractC10569j instanceof C10566g;
                                        boolean z19 = c10571l.f44866c;
                                        boolean z20 = z18 ? ((C10566g) abstractC10569j).f44802x || (m16384d2.f43773c == 0 && z19) : z19;
                                        long j33 = abstractC10569j.f44813q;
                                        if (c10280j == null) {
                                            AtomicInteger atomicInteger = C10280j.f43794Y;
                                        } else if (!uri2.equals(c10280j.f43821y) || !c10280j.f43814T) {
                                            long j34 = j15 + j33;
                                            if (!z20 || j34 < j32) {
                                                z8 = true;
                                                z9 = m16384d2.f43774d;
                                                if (z8 || !z9) {
                                                    C4711s c4711s = c10279i3.f43780f[i8];
                                                    int mo147n = c10279i3.f43792r.mo147n();
                                                    Object mo151r = c10279i3.f43792r.mo151r();
                                                    boolean z21 = c10279i3.f43786l;
                                                    C5179E c5179e = c10279i3.f43784j;
                                                    if (m9326F2 != null) {
                                                        c5179e.getClass();
                                                        j18 = j33;
                                                        bArr = null;
                                                    } else {
                                                        j18 = j33;
                                                        bArr = (byte[]) ((C10274d) c5179e.f20878n).get(m9326F2);
                                                    }
                                                    byte[] bArr4 = m9326F != null ? null : (byte[]) ((C10274d) c5179e.f20878n).get(m9326F);
                                                    AtomicInteger atomicInteger2 = C10280j.f43794Y;
                                                    Map map = Collections.EMPTY_MAP;
                                                    Uri m9326F3 = AbstractC5619b.m9326F(str2, abstractC10569j.f44809m);
                                                    int i11 = !z9 ? 8 : 0;
                                                    AbstractC3489c.m6428H(m9326F3, "The uri must be set.");
                                                    C5889m c5889m2 = new C5889m(m9326F3, 0L, 1, null, map, abstractC10569j.f44817u, abstractC10569j.f44818v, null, i11);
                                                    z10 = bArr == null;
                                                    if (z10) {
                                                        bArr2 = null;
                                                    } else {
                                                        String str4 = abstractC10569j.f44816t;
                                                        str4.getClass();
                                                        bArr2 = C10280j.m16389e(str4);
                                                    }
                                                    InterfaceC5884h interfaceC5884h4 = c10279i3.f43776b;
                                                    if (bArr == null) {
                                                        bArr2.getClass();
                                                        interfaceC5884h = new C10271a(interfaceC5884h4, bArr, bArr2);
                                                    } else {
                                                        interfaceC5884h = interfaceC5884h4;
                                                    }
                                                    c10568i = abstractC10569j.f44810n;
                                                    if (c10568i == null) {
                                                        boolean z22 = bArr4 != null;
                                                        if (z22) {
                                                            String str5 = c10568i.f44816t;
                                                            str5.getClass();
                                                            bArr3 = C10280j.m16389e(str5);
                                                        } else {
                                                            bArr3 = null;
                                                        }
                                                        boolean z23 = z22;
                                                        Uri m9326F4 = AbstractC5619b.m9326F(str2, c10568i.f44809m);
                                                        AbstractC3489c.m6428H(m9326F4, "The uri must be set.");
                                                        c0734p = c0734p2;
                                                        c10278h = m16384d2;
                                                        C5889m c5889m3 = new C5889m(m9326F4, 0L, 1, null, map, c10568i.f44817u, c10568i.f44818v, null, 0);
                                                        if (bArr4 != null) {
                                                            bArr3.getClass();
                                                            interfaceC5884h3 = new C10271a(interfaceC5884h4, bArr4, bArr3);
                                                        } else {
                                                            interfaceC5884h3 = interfaceC5884h4;
                                                        }
                                                        z11 = z23;
                                                        interfaceC5884h2 = interfaceC5884h3;
                                                        c5889m = c5889m3;
                                                    } else {
                                                        c0734p = c0734p2;
                                                        c10278h = m16384d2;
                                                        c5889m = null;
                                                        interfaceC5884h2 = null;
                                                        z11 = false;
                                                    }
                                                    long j35 = j15 + j18;
                                                    long j36 = j35 + abstractC10569j.f44811o;
                                                    int i12 = c10571l.f44831j + abstractC10569j.f44812p;
                                                    if (c10280j == null) {
                                                        C5889m c5889m4 = c10280j.f43797C;
                                                        C10272b c10272b2 = ((c5889m == c5889m4 || (c5889m != null && c5889m4 != null && c5889m.f23179a.equals(c5889m4.f23179a) && (c5889m.f23184f > c5889m4.f23184f ? 1 : (c5889m.f23184f == c5889m4.f23184f ? 0 : -1)) == 0)) && (uri2.equals(c10280j.f43821y) && c10280j.f43814T) && !c10280j.f43816V && c10280j.f43820x == i12) ? c10280j.f43809O : null;
                                                        c5229h = c10280j.f43805K;
                                                        c5642y = c10280j.f43806L;
                                                        c10272b = c10272b2;
                                                    } else {
                                                        c5229h = new C5229h(null);
                                                        c10272b = null;
                                                        c5642y = new C5642y(10);
                                                    }
                                                    C5229h c5229h2 = c5229h;
                                                    boolean z24 = !z9;
                                                    SparseArray sparseArray = (SparseArray) c10279i3.f43778d.f20878n;
                                                    c5615e = (C5615E) sparseArray.get(i12);
                                                    if (c5615e == null) {
                                                        c5615e = new C5615E(9223372036854775806L);
                                                        sparseArray.put(i12, c5615e);
                                                    }
                                                    c3113j.f11145o = new C10280j(c10279i3.f43775a, interfaceC5884h, c5889m2, c4711s, z10, interfaceC5884h2, c5889m, z11, uri2, c10279i3.f43783i, mo147n, mo151r, j35, j36, c10278h.f43772b, c10278h.f43773c, z24, i12, abstractC10569j.f44819w, z21, c5615e, abstractC10569j.f44814r, c10272b, c5229h2, c5642y, z8, z20, c10279i3.f43785k);
                                                    z12 = c3113j.f11144n;
                                                    AbstractC0322f abstractC0322f = (AbstractC0322f) c3113j.f11145o;
                                                    Uri uri4 = (Uri) c3113j.f11146p;
                                                    if (!z12) {
                                                        this.f43902c0 = j8;
                                                        this.f43905f0 = true;
                                                        return true;
                                                    }
                                                    if (abstractC0322f == null) {
                                                        if (uri4 == null) {
                                                            return false;
                                                        }
                                                        ((C10561b) ((C10281k) this.f43912o.f20878n).f43834n.f44753p.get(uri4)).m17078c(true);
                                                        return false;
                                                    }
                                                    if (abstractC0322f instanceof C10280j) {
                                                        C10280j c10280j4 = (C10280j) abstractC0322f;
                                                        ArrayList arrayList = this.f43923z;
                                                        if (!arrayList.isEmpty()) {
                                                            if (!m16406C().m16392g()) {
                                                                m16405A(arrayList.size() - 1);
                                                            }
                                                            if (c10280j4.f43822z && c10280j4.f43818X) {
                                                                int size = arrayList.size() - 1;
                                                                while (true) {
                                                                    if (size < 0) {
                                                                        break;
                                                                    }
                                                                    long j37 = ((C10280j) arrayList.get(size)).f1040s;
                                                                    long j38 = c10280j4.f1040s;
                                                                    if (j37 < j38) {
                                                                        break;
                                                                    }
                                                                    if (j37 == j38 && m16414e(size)) {
                                                                        m16405A(size);
                                                                        c10280j4.f43818X = false;
                                                                        break;
                                                                    }
                                                                    size--;
                                                                }
                                                            }
                                                        }
                                                        this.f43909j0 = c10280j4;
                                                        this.f43891R = c10280j4.f1037p;
                                                        this.f43902c0 = -9223372036854775807L;
                                                        arrayList.add(c10280j4);
                                                        C8316O c8316o = AbstractC8318Q.f35904n;
                                                        AbstractC8367u.m13979g(4, "initialCapacity");
                                                        C10286p[] c10286pArr2 = this.f43881H;
                                                        int length2 = c10286pArr2.length;
                                                        Object[] objArr = new Object[4];
                                                        int i13 = 0;
                                                        int i14 = 0;
                                                        while (i13 < length2) {
                                                            C10286p c10286p2 = c10286pArr2[i13];
                                                            Integer valueOf = Integer.valueOf(c10286p2.f318q + c10286p2.f317p);
                                                            int i15 = i14 + 1;
                                                            int m13903g = AbstractC8312K.m13903g(objArr.length, i15);
                                                            if (m13903g > objArr.length) {
                                                                objArr = Arrays.copyOf(objArr, m13903g);
                                                            }
                                                            objArr[i14] = valueOf;
                                                            i13++;
                                                            i14 = i15;
                                                        }
                                                        C8354n0 m13920n = AbstractC8318Q.m13920n(i14, objArr);
                                                        c10280j4.f43810P = this;
                                                        c10280j4.f43815U = m13920n;
                                                        for (C10286p c10286p3 : this.f43881H) {
                                                            c10286p3.getClass();
                                                            c10286p3.f297C = c10280j4.f43819w;
                                                            if (c10280j4.f43818X) {
                                                                c10286p3.f301G = true;
                                                            }
                                                        }
                                                    }
                                                    this.f43880G = abstractC0322f;
                                                    c0734p.m1599f(abstractC0322f, this, this.f43918u.m5261z(abstractC0322f.f1036o));
                                                    return true;
                                                }
                                            }
                                        }
                                        z8 = false;
                                        z9 = m16384d2.f43774d;
                                        if (z8) {
                                        }
                                        C4711s c4711s2 = c10279i3.f43780f[i8];
                                        int mo147n2 = c10279i3.f43792r.mo147n();
                                        Object mo151r2 = c10279i3.f43792r.mo151r();
                                        boolean z212 = c10279i3.f43786l;
                                        C5179E c5179e2 = c10279i3.f43784j;
                                        if (m9326F2 != null) {
                                        }
                                        if (m9326F != null) {
                                        }
                                        AtomicInteger atomicInteger22 = C10280j.f43794Y;
                                        Map map2 = Collections.EMPTY_MAP;
                                        Uri m9326F32 = AbstractC5619b.m9326F(str2, abstractC10569j.f44809m);
                                        if (!z9) {
                                        }
                                        AbstractC3489c.m6428H(m9326F32, "The uri must be set.");
                                        C5889m c5889m22 = new C5889m(m9326F32, 0L, 1, null, map2, abstractC10569j.f44817u, abstractC10569j.f44818v, null, i11);
                                        if (bArr == null) {
                                        }
                                        if (z10) {
                                        }
                                        InterfaceC5884h interfaceC5884h42 = c10279i3.f43776b;
                                        if (bArr == null) {
                                        }
                                        c10568i = abstractC10569j.f44810n;
                                        if (c10568i == null) {
                                        }
                                        long j352 = j15 + j18;
                                        long j362 = j352 + abstractC10569j.f44811o;
                                        int i122 = c10571l.f44831j + abstractC10569j.f44812p;
                                        if (c10280j == null) {
                                        }
                                        C5229h c5229h22 = c5229h;
                                        boolean z242 = !z9;
                                        SparseArray sparseArray2 = (SparseArray) c10279i3.f43778d.f20878n;
                                        c5615e = (C5615E) sparseArray2.get(i122);
                                        if (c5615e == null) {
                                        }
                                        c3113j.f11145o = new C10280j(c10279i3.f43775a, interfaceC5884h, c5889m22, c4711s2, z10, interfaceC5884h2, c5889m, z11, uri2, c10279i3.f43783i, mo147n2, mo151r2, j352, j362, c10278h.f43772b, c10278h.f43773c, z242, i122, abstractC10569j.f44819w, z212, c5615e, abstractC10569j.f44814r, c10272b, c5229h22, c5642y, z8, z20, c10279i3.f43785k);
                                        z12 = c3113j.f11144n;
                                        AbstractC0322f abstractC0322f2 = (AbstractC0322f) c3113j.f11145o;
                                        Uri uri42 = (Uri) c3113j.f11146p;
                                        if (!z12) {
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        j15 = j30;
                    }
                    c10279i3 = c10279i5;
                    c10280j = c10280j3;
                    j16 = longValue;
                    c10571l = m17082a;
                    uri2 = uri;
                    i8 = mo144k;
                    if (i8 != i10) {
                        c10561b = (C10561b) c10562c.f44753p.get(uriArr[i10]);
                        if (c10561b != null) {
                        }
                    }
                    j17 = c10571l.f44832k;
                    if (j16 >= j17) {
                    }
                }
                c0734p = c0734p2;
                z12 = c3113j.f11144n;
                AbstractC0322f abstractC0322f22 = (AbstractC0322f) c3113j.f11145o;
                Uri uri422 = (Uri) c3113j.f11146p;
                if (!z12) {
                }
            }
        }
        c10279i2 = c10279i;
        j12 = j11;
        c10279i2.f43792r.mo143j(j24, j25, j12, list, c10279i2.m16385a(c10280j2, j10));
        int mo144k2 = c10279i2.f43792r.mo144k();
        C10280j c10280j32 = c10280j2;
        if (m7802b == mo144k2) {
        }
        Uri[] uriArr2 = c10279i2.f43779e;
        uri = uriArr2[mo144k2];
        c10562c = c10279i2.f43781g;
        if (c10562c.m17084c(uri)) {
        }
        c0734p = c0734p2;
        z12 = c3113j.f11144n;
        AbstractC0322f abstractC0322f222 = (AbstractC0322f) c3113j.f11145o;
        Uri uri4222 = (Uri) c3113j.f11146p;
        if (!z12) {
        }
    }

    @Override // p037E2.InterfaceC0728j
    /* renamed from: k */
    public final C0727i mo244k(InterfaceC0730l interfaceC0730l, long j8, long j9, IOException iOException, int i8) {
        boolean z8;
        C0727i c0727i;
        int i9;
        AbstractC0322f abstractC0322f = (AbstractC0322f) interfaceC0730l;
        boolean z9 = abstractC0322f instanceof C10280j;
        if (z9 && !((C10280j) abstractC0322f).m16392g() && (iOException instanceof C5901y) && ((i9 = ((C5901y) iOException).f23223q) == 410 || i9 == 404)) {
            return C0734p.f2566p;
        }
        long j10 = abstractC0322f.f1042u.f23124n;
        C0105y c0105y = new C0105y(abstractC0322f.f1042u.f23125o, j9, j10);
        AbstractC5617G.m9307m0(abstractC0322f.f1040s);
        AbstractC5617G.m9307m0(abstractC0322f.f1041t);
        C0047P c0047p = new C0047P(c0105y, iOException, i8, 3);
        C10279i c10279i = this.f43913p;
        C0726h m2735q = AbstractC1302e.m2735q(c10279i.f43792r);
        C2967i c2967i = this.f43918u;
        C0727i mo5260w = c2967i.mo5260w(m2735q, c0047p);
        if (mo5260w == null || mo5260w.f2552a != 2) {
            z8 = false;
        } else {
            InterfaceC0583x interfaceC0583x = c10279i.f43792r;
            z8 = interfaceC0583x.mo149p(interfaceC0583x.mo155v(c10279i.f43782h.m7802b(abstractC0322f.f1037p)), mo5260w.f2553b);
        }
        if (z8) {
            if (z9 && j10 == 0) {
                ArrayList arrayList = this.f43923z;
                AbstractC3489c.m6426F(((C10280j) arrayList.remove(arrayList.size() - 1)) == abstractC0322f);
                if (arrayList.isEmpty()) {
                    this.f43902c0 = this.f43901b0;
                } else {
                    ((C10280j) AbstractC8367u.m13987p(arrayList)).f43816V = true;
                }
            }
            c0727i = C0734p.f2567q;
        } else {
            long mo5258C = c2967i.mo5258C(c0047p);
            c0727i = mo5258C != -9223372036854775807L ? new C0727i(0, mo5258C, false) : C0734p.f2568r;
        }
        C0727i c0727i2 = c0727i;
        boolean m1591a = c0727i2.m1591a();
        this.f43920w.m121s(c0105y, abstractC0322f.f1036o, this.f43911n, abstractC0322f.f1037p, abstractC0322f.f1038q, abstractC0322f.f1039r, abstractC0322f.f1040s, abstractC0322f.f1041t, iOException, !m1591a);
        if (!m1591a) {
            this.f43880G = null;
        }
        if (z8) {
            if (!this.f43889P) {
                C7414P c7414p = new C7414P();
                c7414p.f30482a = this.f43901b0;
                mo157j(new C7415Q(c7414p));
                return c0727i2;
            }
            this.f43912o.mo161v(this);
        }
        return c0727i2;
    }

    @Override // p003A2.InterfaceC0092r0
    /* renamed from: l */
    public final long mo158l() {
        if (m16407E()) {
            return this.f43902c0;
        }
        if (this.f43905f0) {
            return Long.MIN_VALUE;
        }
        return m16406C().f1041t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p037E2.InterfaceC0728j
    /* renamed from: n */
    public final void mo245n(InterfaceC0730l interfaceC0730l, long j8, long j9) {
        AbstractC0322f abstractC0322f = (AbstractC0322f) interfaceC0730l;
        this.f43880G = null;
        C10279i c10279i = this.f43913p;
        if (abstractC0322f instanceof C10275e) {
            C10275e c10275e = (C10275e) abstractC0322f;
            c10279i.f43787m = c10275e.f43765v;
            Uri uri = c10275e.f1035n.f23179a;
            byte[] bArr = c10275e.f43767x;
            bArr.getClass();
            C5179E c5179e = c10279i.f43784j;
            c5179e.getClass();
            uri.getClass();
        }
        long j10 = abstractC0322f.f1034m;
        C5872G c5872g = abstractC0322f.f1042u;
        C0105y c0105y = new C0105y(c5872g.f23125o, j9, c5872g.f23124n);
        this.f43918u.getClass();
        this.f43920w.m120r(c0105y, abstractC0322f.f1036o, this.f43911n, abstractC0322f.f1037p, abstractC0322f.f1038q, abstractC0322f.f1039r, abstractC0322f.f1040s, abstractC0322f.f1041t);
        if (this.f43889P) {
            this.f43912o.mo161v(this);
            return;
        }
        C7414P c7414p = new C7414P();
        c7414p.f30482a = this.f43901b0;
        mo157j(new C7415Q(c7414p));
    }

    @Override // p003A2.InterfaceC0092r0
    /* renamed from: p */
    public final long mo159p() {
        if (this.f43905f0) {
            return Long.MIN_VALUE;
        }
        if (m16407E()) {
            return this.f43902c0;
        }
        long j8 = this.f43901b0;
        C10280j m16406C = m16406C();
        if (!m16406C.f43814T) {
            ArrayList arrayList = this.f43923z;
            m16406C = arrayList.size() > 1 ? (C10280j) AbstractC5147m.m8441l(2, arrayList) : null;
        }
        if (m16406C != null) {
            j8 = Math.max(j8, m16406C.f1041t);
        }
        if (this.f43888O) {
            for (C10286p c10286p : this.f43881H) {
                j8 = Math.max(j8, c10286p.m309q());
            }
        }
        return j8;
    }

    @Override // p037E2.InterfaceC0728j
    /* renamed from: q */
    public final void mo246q(InterfaceC0730l interfaceC0730l, long j8, long j9, int i8) {
        C0105y c0105y;
        AbstractC0322f abstractC0322f = (AbstractC0322f) interfaceC0730l;
        if (i8 == 0) {
            long j10 = abstractC0322f.f1034m;
            c0105y = new C0105y(abstractC0322f.f1035n);
        } else {
            long j11 = abstractC0322f.f1034m;
            C5872G c5872g = abstractC0322f.f1042u;
            c0105y = new C0105y(c5872g.f23125o, j9, c5872g.f23124n);
        }
        int i9 = abstractC0322f.f1036o;
        this.f43920w.m124v(c0105y, i9, this.f43911n, abstractC0322f.f1037p, abstractC0322f.f1038q, abstractC0322f.f1039r, abstractC0322f.f1040s, abstractC0322f.f1041t, i8);
    }

    @Override // p003A2.InterfaceC0092r0
    /* renamed from: u */
    public final void mo160u(long j8) {
        C0734p c0734p = this.f43919v;
        if (c0734p.m1595b() || m16407E()) {
            return;
        }
        boolean m1597d = c0734p.m1597d();
        C10279i c10279i = this.f43913p;
        List list = this.f43874A;
        if (m1597d) {
            this.f43880G.getClass();
            if (c10279i.f43788n != null ? false : c10279i.f43792r.mo153t(j8, this.f43880G, list)) {
                c0734p.m1594a();
                return;
            }
            return;
        }
        int size = list.size();
        while (size > 0 && c10279i.m16386b((C10280j) list.get(size - 1)) == 2) {
            size--;
        }
        if (size < list.size()) {
            m16405A(size);
        }
        int size2 = (c10279i.f43788n != null || c10279i.f43792r.length() < 2) ? list.size() : c10279i.f43792r.mo141h(j8, list);
        if (size2 < this.f43923z.size()) {
            m16405A(size2);
        }
    }

    @Override // p003A2.InterfaceC0084n0
    /* renamed from: w */
    public final void mo248w() {
        this.f43877D.post(this.f43875B);
    }

    /* renamed from: x */
    public final C0031B0 m16415x(C4708q0[] c4708q0Arr) {
        for (int i8 = 0; i8 < c4708q0Arr.length; i8++) {
            C4708q0 c4708q0 = c4708q0Arr[i8];
            C4711s[] c4711sArr = new C4711s[c4708q0.f18449a];
            for (int i9 = 0; i9 < c4708q0.f18449a; i9++) {
                C4711s c4711s = c4708q0.f18452d[i9];
                int mo8963F = this.f43916s.mo8963F(c4711s);
                C4709r m7810a = c4711s.m7810a();
                m7810a.f18467N = mo8963F;
                c4711sArr[i9] = new C4711s(m7810a);
            }
            c4708q0Arr[i8] = new C4708q0(c4708q0.f18450b, c4711sArr);
        }
        return new C0031B0(c4708q0Arr);
    }

    @Override // p037E2.InterfaceC0728j
    /* renamed from: y */
    public final void mo250y(InterfaceC0730l interfaceC0730l, long j8, long j9, boolean z8) {
        AbstractC0322f abstractC0322f = (AbstractC0322f) interfaceC0730l;
        this.f43880G = null;
        long j10 = abstractC0322f.f1034m;
        C5872G c5872g = abstractC0322f.f1042u;
        C0105y c0105y = new C0105y(c5872g.f23125o, j9, c5872g.f23124n);
        this.f43918u.getClass();
        this.f43920w.m116n(c0105y, abstractC0322f.f1036o, this.f43911n, abstractC0322f.f1037p, abstractC0322f.f1038q, abstractC0322f.f1039r, abstractC0322f.f1040s, abstractC0322f.f1041t);
        if (z8) {
            return;
        }
        if (m16407E() || this.f43890Q == 0) {
            m16411I();
        }
        if (this.f43890Q > 0) {
            this.f43912o.mo161v(this);
        }
    }

    @Override // p072I2.InterfaceC1745q
    /* renamed from: K */
    public final void mo239K(InterfaceC1718C interfaceC1718C) {
    }
}
