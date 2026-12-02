package p246c3;

import android.util.Pair;
import android.util.SparseArray;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.math.RoundingMode;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.PriorityQueue;
import java.util.UUID;
import p020C2.C0445e;
import p029D2.C0575p;
import p029D2.C0585z;
import p072I2.C1739k;
import p072I2.C1740l;
import p072I2.C1747s;
import p072I2.C1748t;
import p072I2.C1751w;
import p072I2.InterfaceC1718C;
import p072I2.InterfaceC1722G;
import p072I2.InterfaceC1724I;
import p072I2.InterfaceC1743o;
import p072I2.InterfaceC1744p;
import p072I2.InterfaceC1745q;
import p129P.AbstractC3487a;
import p129P.AbstractC3489c;
import p159S4.AbstractC4069E1;
import p165T2.C4484a;
import p172U1.AbstractC4668T;
import p172U1.C4667S;
import p172U1.C4670V;
import p172U1.C4699m;
import p172U1.C4701n;
import p172U1.C4709r;
import p172U1.C4711s;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p199X1.C5615E;
import p199X1.C5642y;
import p208Y1.AbstractC5735p;
import p208Y1.C5722c;
import p208Y1.C5723d;
import p244c1.AbstractC6453h;
import p271f3.InterfaceC7167k;
import p301i6.AbstractC8318Q;
import p301i6.C8316O;
import p301i6.C8354n0;
import p304j$.util.Objects;
import p308j2.C8925n;
import p349o.AbstractC10303E;
import p403u3.C11272S;

/* renamed from: c3.i */
/* loaded from: classes3.dex */
public final class C6479i implements InterfaceC1743o {

    /* renamed from: P */
    public static final byte[] f26075P = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};

    /* renamed from: Q */
    public static final C4711s f26076Q;

    /* renamed from: A */
    public long f26077A;

    /* renamed from: B */
    public long f26078B;

    /* renamed from: C */
    public long f26079C;

    /* renamed from: D */
    public C6478h f26080D;

    /* renamed from: E */
    public int f26081E;

    /* renamed from: F */
    public int f26082F;

    /* renamed from: G */
    public int f26083G;

    /* renamed from: H */
    public boolean f26084H;

    /* renamed from: I */
    public boolean f26085I;

    /* renamed from: J */
    public InterfaceC1745q f26086J;

    /* renamed from: K */
    public InterfaceC1724I[] f26087K;

    /* renamed from: L */
    public InterfaceC1724I[] f26088L;

    /* renamed from: M */
    public boolean f26089M;

    /* renamed from: N */
    public boolean f26090N;

    /* renamed from: O */
    public long f26091O;

    /* renamed from: a */
    public final InterfaceC7167k f26092a;

    /* renamed from: b */
    public final int f26093b;

    /* renamed from: c */
    public final C6487q f26094c;

    /* renamed from: d */
    public final List f26095d;

    /* renamed from: e */
    public final SparseArray f26096e;

    /* renamed from: f */
    public final C5642y f26097f;

    /* renamed from: g */
    public final C5642y f26098g;

    /* renamed from: h */
    public final C5642y f26099h;

    /* renamed from: i */
    public final byte[] f26100i;

    /* renamed from: j */
    public final C5642y f26101j;

    /* renamed from: k */
    public final C5615E f26102k;

    /* renamed from: l */
    public final C11272S f26103l;

    /* renamed from: m */
    public final C5642y f26104m;

    /* renamed from: n */
    public final ArrayDeque f26105n;

    /* renamed from: o */
    public final ArrayDeque f26106o;

    /* renamed from: p */
    public final C0585z f26107p;

    /* renamed from: q */
    public final C8925n f26108q;

    /* renamed from: r */
    public final C0445e f26109r;

    /* renamed from: s */
    public C8354n0 f26110s;

    /* renamed from: t */
    public int f26111t;

    /* renamed from: u */
    public int f26112u;

    /* renamed from: v */
    public long f26113v;

    /* renamed from: w */
    public int f26114w;

    /* renamed from: x */
    public C5642y f26115x;

    /* renamed from: y */
    public long f26116y;

    /* renamed from: z */
    public int f26117z;

    static {
        C4709r c4709r = new C4709r();
        c4709r.f18480m = AbstractC4668T.m7742q("application/x-emsg");
        f26076Q = new C4711s(c4709r);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C6479i(InterfaceC7167k interfaceC7167k, int i8) {
        this(interfaceC7167k, i8, null, null, C8354n0.f35980q, null);
        C8316O c8316o = AbstractC8318Q.f35904n;
    }

    /* renamed from: e */
    public static C4701n m11231e(ArrayList arrayList) {
        int size = arrayList.size();
        ArrayList arrayList2 = null;
        for (int i8 = 0; i8 < size; i8++) {
            C5723d c5723d = (C5723d) arrayList.get(i8);
            if (c5723d.f22682n == 1886614376) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                byte[] bArr = c5723d.f22680o.f22535a;
                C6483m m11251j = AbstractC6486p.m11251j(bArr);
                UUID uuid = m11251j == null ? null : (UUID) m11251j.f26160o;
                if (uuid == null) {
                    AbstractC5622e.m9364k("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList2.add(new C4699m(uuid, null, "video/mp4", bArr));
                }
            }
        }
        if (arrayList2 == null) {
            return null;
        }
        return new C4701n(null, false, (C4699m[]) arrayList2.toArray(new C4699m[0]));
    }

    /* renamed from: g */
    public static void m11232g(C5642y c5642y, int i8, C6489s c6489s) {
        c5642y.m9408N(i8 + 8);
        int m9420n = c5642y.m9420n();
        byte[] bArr = AbstractC6474d.f26053a;
        if ((m9420n & 1) != 0) {
            throw C4670V.m7745c("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z8 = (m9420n & 2) != 0;
        int m9400F = c5642y.m9400F();
        if (m9400F == 0) {
            Arrays.fill(c6489s.f26199l, 0, c6489s.f26192e, false);
            return;
        }
        if (m9400F != c6489s.f26192e) {
            StringBuilder m16470x = AbstractC10303E.m16470x("Senc sample count ", m9400F, " is different from fragment sample count");
            m16470x.append(c6489s.f26192e);
            throw C4670V.m7743a(null, m16470x.toString());
        }
        Arrays.fill(c6489s.f26199l, 0, m9400F, z8);
        int m9410a = c5642y.m9410a();
        C5642y c5642y2 = c6489s.f26201n;
        c5642y2.m9405K(m9410a);
        c6489s.f26198k = true;
        c6489s.f26202o = true;
        c5642y.m9418l(c5642y2.f22535a, 0, c5642y2.f22537c);
        c5642y2.m9408N(0);
        c6489s.f26202o = false;
    }

    /* renamed from: j */
    public static Pair m11233j(long j8, C5642y c5642y) {
        long m9401G;
        long m9401G2;
        C5642y c5642y2 = c5642y;
        c5642y2.m9408N(8);
        int m11219e = AbstractC6474d.m11219e(c5642y2.m9420n());
        c5642y2.m9409O(4);
        long m9398D = c5642y2.m9398D();
        if (m11219e == 0) {
            m9401G = c5642y2.m9398D();
            m9401G2 = c5642y2.m9398D();
        } else {
            m9401G = c5642y2.m9401G();
            m9401G2 = c5642y2.m9401G();
        }
        long j9 = m9401G2 + j8;
        String str = AbstractC5617G.f22445a;
        long m9293f0 = AbstractC5617G.m9293f0(m9401G, 1000000L, m9398D, RoundingMode.DOWN);
        c5642y2.m9409O(2);
        int m9402H = c5642y2.m9402H();
        int[] iArr = new int[m9402H];
        long[] jArr = new long[m9402H];
        long[] jArr2 = new long[m9402H];
        long[] jArr3 = new long[m9402H];
        long j10 = j9;
        long j11 = m9293f0;
        int i8 = 0;
        while (i8 < m9402H) {
            int m9420n = c5642y2.m9420n();
            if ((Integer.MIN_VALUE & m9420n) != 0) {
                throw C4670V.m7743a(null, "Unhandled indirect reference");
            }
            long m9398D2 = c5642y2.m9398D();
            iArr[i8] = m9420n & Integer.MAX_VALUE;
            jArr[i8] = j10;
            jArr3[i8] = j11;
            m9401G += m9398D2;
            long[] jArr4 = jArr2;
            long[] jArr5 = jArr3;
            long m9293f02 = AbstractC5617G.m9293f0(m9401G, 1000000L, m9398D, RoundingMode.DOWN);
            jArr4[i8] = m9293f02 - jArr5[i8];
            c5642y2.m9409O(4);
            j10 += iArr[i8];
            i8++;
            m9402H = m9402H;
            c5642y2 = c5642y;
            j11 = m9293f02;
            jArr2 = jArr4;
            jArr3 = jArr5;
        }
        return Pair.create(Long.valueOf(m9293f0), new C1739k(iArr, jArr, jArr2, jArr3));
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: b */
    public final void mo328b(long j8, long j9) {
        SparseArray sparseArray = this.f26096e;
        int size = sparseArray.size();
        for (int i8 = 0; i8 < size; i8++) {
            ((C6478h) sparseArray.valueAt(i8)).m11230e();
        }
        this.f26106o.clear();
        this.f26117z = 0;
        ((PriorityQueue) this.f26107p.f2099e).clear();
        this.f26077A = j9;
        this.f26105n.clear();
        m11234c();
    }

    /* renamed from: c */
    public final void m11234c() {
        this.f26111t = 0;
        this.f26114w = 0;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: d */
    public final InterfaceC1743o mo329d() {
        return this;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: f */
    public final List mo330f() {
        return this.f26110s;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: h */
    public final boolean mo331h(InterfaceC1744p interfaceC1744p) {
        C8354n0 c8354n0;
        InterfaceC1722G m11255n = AbstractC6486p.m11255n(interfaceC1744p, true, false);
        if (m11255n != null) {
            c8354n0 = AbstractC8318Q.m13924t(m11255n);
        } else {
            C8316O c8316o = AbstractC8318Q.f35904n;
            c8354n0 = C8354n0.f35980q;
        }
        this.f26110s = c8354n0;
        return m11255n == null;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: i */
    public final void mo332i(InterfaceC1745q interfaceC1745q) {
        int i8;
        String str;
        int i9 = this.f26093b;
        if ((i9 & 32) == 0) {
            interfaceC1745q = new C0575p(interfaceC1745q, this.f26092a);
        }
        this.f26086J = interfaceC1745q;
        m11234c();
        InterfaceC1724I[] interfaceC1724IArr = new InterfaceC1724I[2];
        this.f26087K = interfaceC1724IArr;
        C8925n c8925n = this.f26108q;
        if (c8925n != null) {
            interfaceC1724IArr[0] = c8925n;
            i8 = 1;
        } else {
            i8 = 0;
        }
        int i10 = 100;
        if ((i9 & 4) != 0) {
            interfaceC1724IArr[i8] = this.f26086J.mo233B(100, 5);
            i10 = 101;
            i8++;
        }
        InterfaceC1724I[] interfaceC1724IArr2 = (InterfaceC1724I[]) AbstractC5617G.m9279X(i8, this.f26087K);
        this.f26087K = interfaceC1724IArr2;
        for (InterfaceC1724I interfaceC1724I : interfaceC1724IArr2) {
            interfaceC1724I.mo298f(f26076Q);
        }
        List list = this.f26095d;
        this.f26088L = new InterfaceC1724I[list.size()];
        int i11 = 0;
        while (i11 < this.f26088L.length) {
            InterfaceC1724I mo233B = this.f26086J.mo233B(i10, 3);
            mo233B.mo298f((C4711s) list.get(i11));
            this.f26088L[i11] = mo233B;
            i11++;
            i10++;
        }
        C6487q c6487q = this.f26094c;
        if (c6487q != null) {
            C4711s c4711s = c6487q.f26177g;
            C4709r m7810a = c4711s.m7810a();
            String str2 = c4711s.f18564n;
            if (AbstractC4668T.m7741p(str2)) {
                str = "video/mp4";
            } else if (AbstractC4668T.m7737l(str2)) {
                str = "audio/mp4";
            } else {
                if (AbstractC4668T.m7739n(str2)) {
                    if (Objects.equals(str2, "image/heic")) {
                        str = "image/heif";
                    } else if (Objects.equals(str2, "image/avif")) {
                        str = "image/avif";
                    }
                }
                str = "application/mp4";
            }
            m7810a.f18479l = AbstractC4668T.m7742q(str);
            this.f26096e.put(0, new C6478h(this.f26086J.mo233B(0, c6487q.f26172b), new C6490t(this.f26094c, new long[0], new int[0], 0, new long[0], new int[0], 0L), new C6475e(0, 0, 0, 0), new C4711s(m7810a)));
            this.f26086J.mo243i();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x045f, code lost:
    
        if ((p199X1.AbstractC5617G.m9293f0(r41, 1000000, r4.f26174d, r47) + p199X1.AbstractC5617G.m9293f0(r40[0], 1000000, r4.f26173c, r47)) >= r4.f26175e) goto L179;
     */
    /* JADX WARN: Code restructure failed: missing block: B:423:0x086c, code lost:
    
        m11234c();
     */
    /* JADX WARN: Code restructure failed: missing block: B:424:0x086f, code lost:
    
        return;
     */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m11235k(long j8) {
        C4667S c4667s;
        C6475e c6475e;
        String str;
        int i8;
        C6475e c6475e2;
        int i9;
        ArrayList arrayList;
        boolean z8;
        ArrayList arrayList2;
        int i10;
        int i11;
        ArrayList arrayList3;
        int i12;
        ArrayList arrayList4;
        int i13;
        int i14;
        int i15;
        byte[] bArr;
        int i16;
        boolean z9;
        int i17;
        ArrayList arrayList5;
        ArrayList arrayList6;
        int i18;
        int i19;
        boolean z10;
        int i20;
        int i21;
        int i22;
        C6475e c6475e3;
        int i23;
        C6487q c6487q;
        long[] jArr;
        long[] jArr2;
        while (true) {
            ArrayDeque arrayDeque = this.f26105n;
            if (arrayDeque.isEmpty() || ((C5722c) arrayDeque.peek()).f22677o != j8) {
                break;
            }
            C5722c c5722c = (C5722c) arrayDeque.pop();
            int i24 = c5722c.f22682n;
            SparseArray sparseArray = this.f26096e;
            ArrayList arrayList7 = c5722c.f22678p;
            int i25 = this.f26093b;
            int i26 = 12;
            char c6 = 0;
            C6487q c6487q2 = this.f26094c;
            if (i24 == 1836019574) {
                AbstractC3489c.m6425E("Unexpected moov box.", c6487q2 == null);
                C4701n m11231e = m11231e(arrayList7);
                C5722c m9528f = c5722c.m9528f(1836475768);
                m9528f.getClass();
                SparseArray sparseArray2 = new SparseArray();
                ArrayList arrayList8 = m9528f.f22678p;
                int size = arrayList8.size();
                long j9 = -9223372036854775807L;
                int i27 = 0;
                while (i27 < size) {
                    C5723d c5723d = (C5723d) arrayList8.get(i27);
                    int i28 = c5723d.f22682n;
                    C5642y c5642y = c5723d.f22680o;
                    if (i28 == 1953654136) {
                        c5642y.m9408N(i26);
                        arrayList = arrayList8;
                        Pair create = Pair.create(Integer.valueOf(c5642y.m9420n()), new C6475e(c5642y.m9420n() - 1, c5642y.m9420n(), c5642y.m9420n(), c5642y.m9420n()));
                        sparseArray2.put(((Integer) create.first).intValue(), (C6475e) create.second);
                    } else {
                        arrayList = arrayList8;
                        if (i28 == 1835362404) {
                            c5642y.m9408N(8);
                            j9 = AbstractC6474d.m11219e(c5642y.m9420n()) == 0 ? c5642y.m9398D() : c5642y.m9401G();
                        }
                    }
                    i27++;
                    arrayList8 = arrayList;
                    i26 = 12;
                }
                C5722c m9528f2 = c5722c.m9528f(1835365473);
                C4667S m11220f = m9528f2 != null ? AbstractC6474d.m11220f(m9528f2) : null;
                C1751w c1751w = new C1751w();
                C5723d m9529g = c5722c.m9529g(1969517665);
                if (m9529g != null) {
                    c4667s = AbstractC6474d.m11225k(m9529g);
                    c1751w.m3835b(c4667s);
                } else {
                    c4667s = null;
                }
                C5723d m9529g2 = c5722c.m9529g(1836476516);
                m9529g2.getClass();
                C4667S c4667s2 = new C4667S(AbstractC6474d.m11221g(m9529g2.f22680o));
                ArrayList m11224j = AbstractC6474d.m11224j(c5722c, c1751w, j9, m11231e, (i25 & 16) != 0, false, new C6476f(this));
                int size2 = m11224j.size();
                if (sparseArray.size() == 0) {
                    String m11244c = AbstractC6486p.m11244c(m11224j);
                    int i29 = 0;
                    while (i29 < size2) {
                        C6490t c6490t = (C6490t) m11224j.get(i29);
                        C6487q c6487q3 = c6490t.f26205a;
                        InterfaceC1724I mo233B = this.f26086J.mo233B(i29, c6487q3.f26172b);
                        mo233B.getClass();
                        C4711s c4711s = c6487q3.f26177g;
                        C4709r m7810a = c4711s.m7810a();
                        C4667S c4667s3 = c4667s;
                        m7810a.f18479l = AbstractC4668T.m7742q(m11244c);
                        int i30 = c6487q3.f26172b;
                        C4667S c4667s4 = c4667s2;
                        if (i30 == 1) {
                            int i31 = c1751w.f6256a;
                            str = m11244c;
                            i8 = i29;
                            if (i31 != -1 && (i9 = c1751w.f6257b) != -1) {
                                m7810a.f18461H = i31;
                                m7810a.f18462I = i9;
                            }
                        } else {
                            str = m11244c;
                            i8 = i29;
                        }
                        C4667S c4667s5 = c4711s.f18562l;
                        C4667S[] c4667sArr = new C4667S[2];
                        c4667sArr[c6] = c4667s3;
                        c4667sArr[1] = c4667s4;
                        AbstractC6486p.m11254m(i30, m11220f, m7810a, c4667s5, c4667sArr);
                        int size3 = sparseArray2.size();
                        int i32 = c6487q3.f26171a;
                        if (size3 == 1) {
                            c6475e2 = (C6475e) sparseArray2.valueAt(0);
                        } else {
                            c6475e2 = (C6475e) sparseArray2.get(i32);
                            c6475e2.getClass();
                        }
                        sparseArray.put(i32, new C6478h(mo233B, c6490t, c6475e2, new C4711s(m7810a)));
                        this.f26078B = Math.max(this.f26078B, c6487q3.f26175e);
                        i29 = i8 + 1;
                        c4667s = c4667s3;
                        c4667s2 = c4667s4;
                        m11244c = str;
                        c6 = 0;
                    }
                    this.f26086J.mo243i();
                } else {
                    AbstractC3489c.m6426F(sparseArray.size() == size2);
                    for (int i33 = 0; i33 < size2; i33++) {
                        C6490t c6490t2 = (C6490t) m11224j.get(i33);
                        C6487q c6487q4 = c6490t2.f26205a;
                        C6478h c6478h = (C6478h) sparseArray.get(c6487q4.f26171a);
                        if (sparseArray2.size() == 1) {
                            c6475e = (C6475e) sparseArray2.valueAt(0);
                        } else {
                            c6475e = (C6475e) sparseArray2.get(c6487q4.f26171a);
                            c6475e.getClass();
                        }
                        c6478h.f26065d = c6490t2;
                        c6478h.f26066e = c6475e;
                        c6478h.f26062a.mo298f(c6478h.f26071j);
                        c6478h.m11230e();
                    }
                }
            } else if (i24 == 1836019558) {
                boolean z11 = c6487q2 != null;
                ArrayList arrayList9 = c5722c.f22679q;
                int i34 = 0;
                for (int size4 = arrayList9.size(); i34 < size4; size4 = i10) {
                    C5722c c5722c2 = (C5722c) arrayList9.get(i34);
                    if (c5722c2.f22682n == 1953653094) {
                        C5723d m9529g3 = c5722c2.m9529g(1952868452);
                        m9529g3.getClass();
                        C5642y c5642y2 = m9529g3.f22680o;
                        c5642y2.m9408N(8);
                        int m9420n = c5642y2.m9420n();
                        byte[] bArr2 = AbstractC6474d.f26053a;
                        C6478h c6478h2 = (C6478h) (z11 ? sparseArray.valueAt(0) : sparseArray.get(c5642y2.m9420n()));
                        if (c6478h2 == null) {
                            z8 = z11;
                            arrayList4 = arrayList9;
                            i13 = size4;
                            c6478h2 = null;
                        } else {
                            int i35 = m9420n & 1;
                            C6489s c6489s = c6478h2.f26063b;
                            if (i35 != 0) {
                                arrayList4 = arrayList9;
                                i13 = size4;
                                long m9401G = c5642y2.m9401G();
                                c6489s.f26189b = m9401G;
                                c6489s.f26190c = m9401G;
                            } else {
                                arrayList4 = arrayList9;
                                i13 = size4;
                            }
                            C6475e c6475e4 = c6478h2.f26066e;
                            int m9420n2 = (m9420n & 2) != 0 ? c5642y2.m9420n() - 1 : c6475e4.f26054a;
                            int m9420n3 = (m9420n & 8) != 0 ? c5642y2.m9420n() : c6475e4.f26055b;
                            if ((m9420n & 16) != 0) {
                                z8 = z11;
                                i14 = c5642y2.m9420n();
                            } else {
                                z8 = z11;
                                i14 = c6475e4.f26056c;
                            }
                            c6489s.f26188a = new C6475e(m9420n2, m9420n3, i14, (m9420n & 32) != 0 ? c5642y2.m9420n() : c6475e4.f26057d);
                        }
                        if (c6478h2 == null) {
                            i11 = i34;
                            arrayList2 = arrayList4;
                            arrayList3 = arrayList7;
                            i10 = i13;
                            i12 = i25;
                        } else {
                            C6489s c6489s2 = c6478h2.f26063b;
                            long j10 = c6489s2.f26203p;
                            boolean z12 = c6489s2.f26204q;
                            c6478h2.m11230e();
                            c6478h2.f26074m = true;
                            C5723d m9529g4 = c5722c2.m9529g(1952867444);
                            if (m9529g4 == null || (i25 & 2) != 0) {
                                c6489s2.f26203p = j10;
                                c6489s2.f26204q = z12;
                            } else {
                                C5642y c5642y3 = m9529g4.f22680o;
                                c5642y3.m9408N(8);
                                c6489s2.f26203p = AbstractC6474d.m11219e(c5642y3.m9420n()) == 1 ? c5642y3.m9401G() : c5642y3.m9398D();
                                c6489s2.f26204q = true;
                            }
                            ArrayList arrayList10 = c5722c2.f22678p;
                            int size5 = arrayList10.size();
                            int i36 = 0;
                            int i37 = 0;
                            int i38 = 0;
                            while (true) {
                                i15 = 1953658222;
                                if (i36 >= size5) {
                                    break;
                                }
                                int i39 = i34;
                                C5723d c5723d2 = (C5723d) arrayList10.get(i36);
                                int i40 = i36;
                                if (c5723d2.f22682n == 1953658222) {
                                    C5642y c5642y4 = c5723d2.f22680o;
                                    c5642y4.m9408N(12);
                                    int m9400F = c5642y4.m9400F();
                                    if (m9400F > 0) {
                                        i38 += m9400F;
                                        i37++;
                                        i36 = i40 + 1;
                                        i34 = i39;
                                    }
                                }
                                i36 = i40 + 1;
                                i34 = i39;
                            }
                            i11 = i34;
                            c6478h2.f26069h = 0;
                            c6478h2.f26068g = 0;
                            c6478h2.f26067f = 0;
                            c6489s2.f26191d = i37;
                            c6489s2.f26192e = i38;
                            if (c6489s2.f26194g.length < i37) {
                                c6489s2.f26193f = new long[i37];
                                c6489s2.f26194g = new int[i37];
                            }
                            if (c6489s2.f26195h.length < i38) {
                                int i41 = (i38 * 125) / 100;
                                c6489s2.f26195h = new int[i41];
                                c6489s2.f26196i = new long[i41];
                                c6489s2.f26197j = new boolean[i41];
                                c6489s2.f26199l = new boolean[i41];
                            }
                            int i42 = 0;
                            int i43 = 0;
                            int i44 = 0;
                            while (true) {
                                long j11 = 0;
                                if (i42 < size5) {
                                    C5723d c5723d3 = (C5723d) arrayList10.get(i42);
                                    int i45 = size5;
                                    if (c5723d3.f22682n == i15) {
                                        int i46 = i43 + 1;
                                        C5642y c5642y5 = c5723d3.f22680o;
                                        c5642y5.m9408N(8);
                                        int m9420n4 = c5642y5.m9420n();
                                        byte[] bArr3 = AbstractC6474d.f26053a;
                                        C6490t c6490t3 = c6478h2.f26065d;
                                        i17 = i42;
                                        C6475e c6475e5 = c6489s2.f26188a;
                                        String str2 = AbstractC5617G.f22445a;
                                        int i47 = i43;
                                        c6489s2.f26194g[i47] = c5642y5.m9400F();
                                        long[] jArr3 = c6489s2.f26193f;
                                        int i48 = i44;
                                        long j12 = c6489s2.f26189b;
                                        jArr3[i47] = j12;
                                        if ((m9420n4 & 1) != 0) {
                                            jArr3[i47] = j12 + c5642y5.m9420n();
                                        }
                                        boolean z13 = (m9420n4 & 4) != 0;
                                        int i49 = c6475e5.f26057d;
                                        if (z13) {
                                            i49 = c5642y5.m9420n();
                                        }
                                        boolean z14 = z13;
                                        boolean z15 = (m9420n4 & 256) != 0;
                                        boolean z16 = (m9420n4 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) != 0;
                                        boolean z17 = (m9420n4 & 1024) != 0;
                                        boolean z18 = (m9420n4 & 2048) != 0;
                                        C6487q c6487q5 = c6490t3.f26205a;
                                        boolean z19 = z17;
                                        long[] jArr4 = c6487q5.f26179i;
                                        int i50 = i49;
                                        if (jArr4 != null && jArr4.length == 1 && (jArr = c6487q5.f26180j) != null) {
                                            long j13 = jArr4[0];
                                            if (j13 == 0) {
                                                jArr2 = jArr;
                                            } else {
                                                RoundingMode roundingMode = RoundingMode.DOWN;
                                                jArr2 = jArr;
                                            }
                                            j11 = jArr2[0];
                                        }
                                        int[] iArr = c6489s2.f26195h;
                                        long[] jArr5 = c6489s2.f26196i;
                                        boolean[] zArr = c6489s2.f26197j;
                                        boolean z20 = c6487q5.f26172b == 2 && (i25 & 1) != 0;
                                        int i51 = i48 + c6489s2.f26194g[i47];
                                        arrayList5 = arrayList4;
                                        arrayList6 = arrayList7;
                                        long j14 = c6489s2.f26203p;
                                        int i52 = i48;
                                        while (i52 < i51) {
                                            if (z15) {
                                                z10 = z20;
                                                i20 = c5642y5.m9420n();
                                            } else {
                                                z10 = z20;
                                                i20 = c6475e5.f26055b;
                                            }
                                            int i53 = i51;
                                            if (i20 < 0) {
                                                throw C4670V.m7743a(null, "Unexpected negative value: " + i20);
                                            }
                                            if (z16) {
                                                i21 = i52;
                                                i22 = c5642y5.m9420n();
                                            } else {
                                                i21 = i52;
                                                i22 = c6475e5.f26056c;
                                            }
                                            if (i22 < 0) {
                                                throw C4670V.m7743a(null, "Unexpected negative value: " + i22);
                                            }
                                            int m9420n5 = z19 ? c5642y5.m9420n() : (i21 == 0 && z14) ? i50 : c6475e5.f26057d;
                                            if (z18) {
                                                c6475e3 = c6475e5;
                                                i23 = c5642y5.m9420n();
                                            } else {
                                                c6475e3 = c6475e5;
                                                i23 = 0;
                                            }
                                            int i54 = i13;
                                            int i55 = i25;
                                            long m9293f0 = AbstractC5617G.m9293f0((i23 + j14) - j11, 1000000L, c6487q5.f26173c, RoundingMode.DOWN);
                                            jArr5[i21] = m9293f0;
                                            if (c6489s2.f26204q) {
                                                c6487q = c6487q5;
                                            } else {
                                                c6487q = c6487q5;
                                                jArr5[i21] = m9293f0 + c6478h2.f26065d.f26212h;
                                            }
                                            iArr[i21] = i22;
                                            zArr[i21] = ((m9420n5 >> 16) & 1) == 0 && (!z10 || i21 == 0);
                                            j14 += i20;
                                            i52 = i21 + 1;
                                            i51 = i53;
                                            z20 = z10;
                                            c6475e5 = c6475e3;
                                            i25 = i55;
                                            i13 = i54;
                                            c6487q5 = c6487q;
                                        }
                                        i18 = i13;
                                        i19 = i25;
                                        c6489s2.f26203p = j14;
                                        i43 = i46;
                                        i44 = i51;
                                    } else {
                                        i17 = i42;
                                        arrayList5 = arrayList4;
                                        arrayList6 = arrayList7;
                                        i18 = i13;
                                        i19 = i25;
                                    }
                                    i42 = i17 + 1;
                                    size5 = i45;
                                    arrayList7 = arrayList6;
                                    arrayList4 = arrayList5;
                                    i25 = i19;
                                    i13 = i18;
                                    i15 = 1953658222;
                                } else {
                                    arrayList2 = arrayList4;
                                    arrayList3 = arrayList7;
                                    i10 = i13;
                                    i12 = i25;
                                    C6490t c6490t4 = c6478h2.f26065d;
                                    C6475e c6475e6 = c6489s2.f26188a;
                                    c6475e6.getClass();
                                    C6488r[] c6488rArr = c6490t4.f26205a.f26182l;
                                    C6488r c6488r = c6488rArr == null ? null : c6488rArr[c6475e6.f26054a];
                                    C5723d m9529g5 = c5722c2.m9529g(1935763834);
                                    if (m9529g5 != null) {
                                        c6488r.getClass();
                                        C5642y c5642y6 = m9529g5.f22680o;
                                        c5642y6.m9408N(8);
                                        int m9420n6 = c5642y6.m9420n();
                                        byte[] bArr4 = AbstractC6474d.f26053a;
                                        if ((m9420n6 & 1) == 1) {
                                            c5642y6.m9409O(8);
                                        }
                                        int m9396B = c5642y6.m9396B();
                                        int m9400F2 = c5642y6.m9400F();
                                        if (m9400F2 > c6489s2.f26192e) {
                                            StringBuilder m16470x = AbstractC10303E.m16470x("Saiz sample count ", m9400F2, " is greater than fragment sample count");
                                            m16470x.append(c6489s2.f26192e);
                                            throw C4670V.m7743a(null, m16470x.toString());
                                        }
                                        int i56 = c6488r.f26186d;
                                        if (m9396B == 0) {
                                            boolean[] zArr2 = c6489s2.f26199l;
                                            i16 = 0;
                                            for (int i57 = 0; i57 < m9400F2; i57++) {
                                                int m9396B2 = c5642y6.m9396B();
                                                i16 += m9396B2;
                                                zArr2[i57] = m9396B2 > i56;
                                            }
                                            z9 = false;
                                        } else {
                                            boolean z21 = m9396B > i56;
                                            i16 = m9396B * m9400F2;
                                            z9 = false;
                                            Arrays.fill(c6489s2.f26199l, 0, m9400F2, z21);
                                        }
                                        Arrays.fill(c6489s2.f26199l, m9400F2, c6489s2.f26192e, z9);
                                        if (i16 > 0) {
                                            c6489s2.f26201n.m9405K(i16);
                                            c6489s2.f26198k = true;
                                            c6489s2.f26202o = true;
                                        }
                                    }
                                    C5723d m9529g6 = c5722c2.m9529g(1935763823);
                                    if (m9529g6 != null) {
                                        C5642y c5642y7 = m9529g6.f22680o;
                                        c5642y7.m9408N(8);
                                        int m9420n7 = c5642y7.m9420n();
                                        byte[] bArr5 = AbstractC6474d.f26053a;
                                        if ((m9420n7 & 1) == 1) {
                                            c5642y7.m9409O(8);
                                        }
                                        int m9400F3 = c5642y7.m9400F();
                                        if (m9400F3 != 1) {
                                            throw C4670V.m7743a(null, "Unexpected saio entry count: " + m9400F3);
                                        }
                                        c6489s2.f26190c += AbstractC6474d.m11219e(m9420n7) == 0 ? c5642y7.m9398D() : c5642y7.m9401G();
                                    }
                                    C5723d m9529g7 = c5722c2.m9529g(1936027235);
                                    if (m9529g7 != null) {
                                        m11232g(m9529g7.f22680o, 0, c6489s2);
                                    }
                                    String str3 = c6488r != null ? c6488r.f26184b : null;
                                    C5642y c5642y8 = null;
                                    C5642y c5642y9 = null;
                                    for (int i58 = 0; i58 < arrayList10.size(); i58++) {
                                        C5723d c5723d4 = (C5723d) arrayList10.get(i58);
                                        C5642y c5642y10 = c5723d4.f22680o;
                                        int i59 = c5723d4.f22682n;
                                        if (i59 == 1935828848) {
                                            c5642y10.m9408N(12);
                                            if (c5642y10.m9420n() == 1936025959) {
                                                c5642y8 = c5642y10;
                                            }
                                        } else if (i59 == 1936158820) {
                                            c5642y10.m9408N(12);
                                            if (c5642y10.m9420n() == 1936025959) {
                                                c5642y9 = c5642y10;
                                            }
                                        }
                                    }
                                    if (c5642y8 != null && c5642y9 != null) {
                                        c5642y8.m9408N(8);
                                        int m11219e = AbstractC6474d.m11219e(c5642y8.m9420n());
                                        c5642y8.m9409O(4);
                                        if (m11219e == 1) {
                                            c5642y8.m9409O(4);
                                        }
                                        if (c5642y8.m9420n() != 1) {
                                            throw C4670V.m7745c("Entry count in sbgp != 1 (unsupported).");
                                        }
                                        c5642y9.m9408N(8);
                                        int m11219e2 = AbstractC6474d.m11219e(c5642y9.m9420n());
                                        c5642y9.m9409O(4);
                                        if (m11219e2 == 1) {
                                            if (c5642y9.m9398D() == 0) {
                                                throw C4670V.m7745c("Variable length description in sgpd found (unsupported)");
                                            }
                                        } else if (m11219e2 >= 2) {
                                            c5642y9.m9409O(4);
                                        }
                                        if (c5642y9.m9398D() != 1) {
                                            throw C4670V.m7745c("Entry count in sgpd != 1 (unsupported).");
                                        }
                                        c5642y9.m9409O(1);
                                        int m9396B3 = c5642y9.m9396B();
                                        int i60 = (m9396B3 & 240) >> 4;
                                        int i61 = m9396B3 & 15;
                                        boolean z22 = c5642y9.m9396B() == 1;
                                        if (z22) {
                                            int m9396B4 = c5642y9.m9396B();
                                            byte[] bArr6 = new byte[16];
                                            c5642y9.m9418l(bArr6, 0, 16);
                                            if (m9396B4 == 0) {
                                                int m9396B5 = c5642y9.m9396B();
                                                byte[] bArr7 = new byte[m9396B5];
                                                c5642y9.m9418l(bArr7, 0, m9396B5);
                                                bArr = bArr7;
                                            } else {
                                                bArr = null;
                                            }
                                            c6489s2.f26198k = true;
                                            c6489s2.f26200m = new C6488r(z22, str3, m9396B4, bArr6, i60, i61, bArr);
                                        }
                                    }
                                    int size6 = arrayList10.size();
                                    for (int i62 = 0; i62 < size6; i62++) {
                                        C5723d c5723d5 = (C5723d) arrayList10.get(i62);
                                        if (c5723d5.f22682n == 1970628964) {
                                            C5642y c5642y11 = c5723d5.f22680o;
                                            c5642y11.m9408N(8);
                                            byte[] bArr8 = this.f26100i;
                                            c5642y11.m9418l(bArr8, 0, 16);
                                            if (Arrays.equals(bArr8, f26075P)) {
                                                m11232g(c5642y11, 16, c6489s2);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        z8 = z11;
                        arrayList2 = arrayList9;
                        i10 = size4;
                        i11 = i34;
                        arrayList3 = arrayList7;
                        i12 = i25;
                    }
                    i34 = i11 + 1;
                    z11 = z8;
                    arrayList7 = arrayList3;
                    arrayList9 = arrayList2;
                    i25 = i12;
                }
                C4701n m11231e2 = m11231e(arrayList7);
                if (m11231e2 != null) {
                    int size7 = sparseArray.size();
                    for (int i63 = 0; i63 < size7; i63++) {
                        C6478h c6478h3 = (C6478h) sparseArray.valueAt(i63);
                        C6490t c6490t5 = c6478h3.f26065d;
                        C6475e c6475e7 = c6478h3.f26063b.f26188a;
                        String str4 = AbstractC5617G.f22445a;
                        int i64 = c6475e7.f26054a;
                        C6488r[] c6488rArr2 = c6490t5.f26205a.f26182l;
                        C6488r c6488r2 = c6488rArr2 == null ? null : c6488rArr2[i64];
                        C4701n m7789a = m11231e2.m7789a(c6488r2 != null ? c6488r2.f26184b : null);
                        C4709r m7810a2 = c6478h3.f26071j.m7810a();
                        m7810a2.f18484q = m7789a;
                        c6478h3.f26062a.mo298f(new C4711s(m7810a2));
                    }
                }
                if (this.f26077A != -9223372036854775807L) {
                    int size8 = sparseArray.size();
                    for (int i65 = 0; i65 < size8; i65++) {
                        C6478h c6478h4 = (C6478h) sparseArray.valueAt(i65);
                        long j15 = this.f26077A;
                        int i66 = c6478h4.f26067f;
                        while (true) {
                            C6489s c6489s3 = c6478h4.f26063b;
                            if (i66 < c6489s3.f26192e && c6489s3.f26196i[i66] <= j15) {
                                if (c6489s3.f26197j[i66]) {
                                    c6478h4.f26070i = i66;
                                }
                                i66++;
                            }
                        }
                    }
                    this.f26077A = -9223372036854775807L;
                }
            } else if (!arrayDeque.isEmpty()) {
                ((C5722c) arrayDeque.peek()).f22679q.add(c5722c);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:371:0x00d2, code lost:
    
        r3 = r40.f26111t;
        r13 = r2.f26063b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:372:0x00dd, code lost:
    
        if (r3 != 3) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:374:0x00e1, code lost:
    
        if (r2.f26074m != false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:375:0x00e3, code lost:
    
        r3 = r2.f26065d.f26208d[r2.f26067f];
     */
    /* JADX WARN: Code restructure failed: missing block: B:376:0x00f2, code lost:
    
        r40.f26081E = r3;
        r3 = r2.f26065d.f26205a.f26177g;
     */
    /* JADX WARN: Code restructure failed: missing block: B:377:0x0100, code lost:
    
        if (p304j$.util.Objects.equals(r3.f18564n, "video/avc") == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:379:0x0104, code lost:
    
        if ((r10 & 64) == 0) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:380:0x0106, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:381:0x0117, code lost:
    
        r40.f26084H = !r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:382:0x011f, code lost:
    
        if (r2.f26067f >= r2.f26070i) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:383:0x0121, code lost:
    
        ((p072I2.C1740l) r41).m3824f(r40.f26081E, false);
        r1 = r2.m11227b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:384:0x012d, code lost:
    
        if (r1 != null) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:385:0x0130, code lost:
    
        r3 = r13.f26201n;
        r1 = r1.f26186d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:386:0x0134, code lost:
    
        if (r1 == 0) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:387:0x0136, code lost:
    
        r3.m9409O(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:388:0x0139, code lost:
    
        r1 = r2.f26067f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:389:0x013d, code lost:
    
        if (r13.f26198k == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:391:0x0143, code lost:
    
        if (r13.f26199l[r1] == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:392:0x0145, code lost:
    
        r3.m9409O(r3.m9402H() * 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:394:0x0152, code lost:
    
        if (r2.m11228c() != false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:395:0x0154, code lost:
    
        r40.f26080D = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:396:0x0157, code lost:
    
        r40.f26111t = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:397:0x015b, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:399:0x0164, code lost:
    
        if (r2.f26065d.f26205a.f26178h != 1) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:400:0x0166, code lost:
    
        r40.f26081E -= 8;
        ((p072I2.C1740l) r41).m3824f(8, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:402:0x0182, code lost:
    
        if ("audio/ac4".equals(r2.f26065d.f26205a.f26177g.f18564n) == false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:403:0x0184, code lost:
    
        r40.f26082F = r2.m11229d(r40.f26081E, 7);
        p072I2.AbstractC1730b.m3799i(r40.f26081E, r11);
        r2.f26062a.mo296d(7, r11);
        r40.f26082F += 7;
        r10 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:404:0x01a7, code lost:
    
        r40.f26081E += r40.f26082F;
        r40.f26111t = 4;
        r40.f26083G = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:405:0x019e, code lost:
    
        r10 = 0;
        r40.f26082F = r2.m11229d(r40.f26081E, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:406:0x0108, code lost:
    
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:408:0x0110, code lost:
    
        if (p304j$.util.Objects.equals(r3.f18564n, "video/hevc") == false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:410:0x0114, code lost:
    
        if ((r10 & 128) == 0) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:411:0x00ec, code lost:
    
        r3 = r13.f26195h[r2.f26067f];
     */
    /* JADX WARN: Code restructure failed: missing block: B:412:0x01b2, code lost:
    
        r3 = r2.f26065d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:413:0x01b6, code lost:
    
        if (r2.f26074m != false) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:414:0x01b8, code lost:
    
        r13 = r3.f26210f[r2.f26067f];
     */
    /* JADX WARN: Code restructure failed: missing block: B:415:0x01c5, code lost:
    
        if (r8 == null) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:416:0x01c7, code lost:
    
        r13 = r8.m9248a(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:417:0x01cb, code lost:
    
        r3 = r3.f26205a;
        r10 = r3.f26181k;
        r11 = r2.f26062a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:418:0x01d1, code lost:
    
        if (r10 == 0) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:419:0x01d3, code lost:
    
        r15 = r40.f26098g;
        r4 = r15.f22535a;
        r4[0] = 0;
        r4[1] = 0;
        r4[r20] = 0;
        r10 = 4 - r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:420:0x01e3, code lost:
    
        r17 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:421:0x01e9, code lost:
    
        if (r40.f26082F >= r40.f26081E) goto L525;
     */
    /* JADX WARN: Code restructure failed: missing block: B:422:0x01eb, code lost:
    
        r2 = r40.f26083G;
        r12 = r3.f26177g;
     */
    /* JADX WARN: Code restructure failed: missing block: B:423:0x01ef, code lost:
    
        if (r2 != 0) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:424:0x01f1, code lost:
    
        r2 = r40.f26088L.length;
        r2 = r3.f26181k;
     */
    /* JADX WARN: Code restructure failed: missing block: B:425:0x01f8, code lost:
    
        if (r2 > 0) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:426:0x01fa, code lost:
    
        r19 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:427:0x01fe, code lost:
    
        if (r40.f26084H != false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:428:0x0201, code lost:
    
        r24 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:429:0x021d, code lost:
    
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:430:0x021e, code lost:
    
        r31 = r7;
        r32 = r8;
        ((p072I2.C1740l) r41).mo1759m(r4, r10, r19 + r2, false);
        r15.m9408N(0);
        r3 = r15.m9420n();
     */
    /* JADX WARN: Code restructure failed: missing block: B:431:0x0232, code lost:
    
        if (r3 < 0) goto L524;
     */
    /* JADX WARN: Code restructure failed: missing block: B:432:0x0234, code lost:
    
        r40.f26083G = r3 - r2;
        r3 = r40.f26097f;
        r3.m9408N(0);
        r11.mo296d(4, r3);
        r40.f26082F += 4;
        r40.f26081E += r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:433:0x024d, code lost:
    
        if (r40.f26088L.length <= 0) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:434:0x024f, code lost:
    
        if (r2 <= 0) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:435:0x0251, code lost:
    
        r3 = r4[4];
        r7 = p304j$.util.Objects.equals(r12.f18564n, "video/avc");
        r8 = r12.f18561k;
     */
    /* JADX WARN: Code restructure failed: missing block: B:436:0x025b, code lost:
    
        if (r7 != false) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:438:0x0261, code lost:
    
        if (p172U1.AbstractC4668T.m7728c(r8, "video/avc") == null) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:439:0x0264, code lost:
    
        r19 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:441:0x0275, code lost:
    
        if (p304j$.util.Objects.equals(r12.f18564n, "video/hevc") != false) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:443:0x027b, code lost:
    
        if (p172U1.AbstractC4668T.m7728c(r8, "video/hevc") == null) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:444:0x028a, code lost:
    
        r7 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:445:0x028b, code lost:
    
        r40.f26085I = r7;
        r11.mo296d(r2, r15);
        r40.f26082F += r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:446:0x0295, code lost:
    
        if (r2 <= 0) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:448:0x0299, code lost:
    
        if (r40.f26084H != false) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:450:0x029f, code lost:
    
        if (p208Y1.AbstractC5735p.m9535c(r4, r2, r12) == false) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:451:0x02a1, code lost:
    
        r40.f26084H = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:452:0x02a4, code lost:
    
        r2 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:454:0x02a6, code lost:
    
        r3 = r24;
        r7 = r31;
        r8 = r32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:456:0x0285, code lost:
    
        if (((r19 & 126) >> 1) != 39) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:457:0x0287, code lost:
    
        r7 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:458:0x0268, code lost:
    
        r19 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:459:0x026d, code lost:
    
        if ((r3 & 31) == 6) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:463:0x02b5, code lost:
    
        throw p172U1.C4670V.m7743a(null, "Invalid NAL length");
     */
    /* JADX WARN: Code restructure failed: missing block: B:464:0x0206, code lost:
    
        r2 = p208Y1.AbstractC5735p.m9536d(r12);
        r24 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:465:0x0218, code lost:
    
        if ((r19 + r2) > (r40.f26081E - r40.f26082F)) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:466:0x021a, code lost:
    
        r2 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:467:0x0204, code lost:
    
        r19 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:468:0x02b6, code lost:
    
        r24 = r3;
        r31 = r7;
        r32 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:469:0x02bf, code lost:
    
        if (r40.f26085I == false) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:470:0x02c1, code lost:
    
        r7 = r40.f26099h;
        r7.m9405K(r2);
        r19 = r4;
        ((p072I2.C1740l) r41).mo1759m(r7.f22535a, 0, r40.f26083G, false);
        r11.mo296d(r40.f26083G, r7);
        r2 = r40.f26083G;
        r3 = p208Y1.AbstractC5735p.m9545m(r7.f22537c, r7.f22535a);
        r7.m9408N(0);
        r7.m9407M(r3);
        r3 = r12.f18566p;
     */
    /* JADX WARN: Code restructure failed: missing block: B:471:0x02eb, code lost:
    
        if (r3 != (-1)) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:473:0x02ef, code lost:
    
        if (r9.f2095a == 0) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:474:0x02f1, code lost:
    
        r9.m1445l(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:475:0x02fc, code lost:
    
        r9.m1434a(r13, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:476:0x0308, code lost:
    
        if ((r17.m11226a() & 4) == 0) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:477:0x030a, code lost:
    
        r9.m1436c(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:478:0x0317, code lost:
    
        r40.f26082F += r2;
        r40.f26083G -= r2;
        r2 = r17;
        r4 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:481:0x02f7, code lost:
    
        if (r9.f2095a == r3) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:482:0x02f9, code lost:
    
        r9.m1445l(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:483:0x030e, code lost:
    
        r19 = r4;
        r2 = r11.mo293a(r41, r2, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:485:0x0326, code lost:
    
        r31 = r7;
        r32 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:486:0x0343, code lost:
    
        r1 = r17.m11226a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:487:0x0349, code lost:
    
        if (r40.f26084H != false) goto L171;
     */
    /* JADX WARN: Code restructure failed: missing block: B:488:0x034b, code lost:
    
        r1 = r1 | 67108864;
     */
    /* JADX WARN: Code restructure failed: missing block: B:489:0x034e, code lost:
    
        r27 = r1;
        r1 = r17.m11227b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:490:0x0354, code lost:
    
        if (r1 == null) goto L174;
     */
    /* JADX WARN: Code restructure failed: missing block: B:491:0x0356, code lost:
    
        r30 = r1.f26185c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:492:0x035d, code lost:
    
        r25 = r13;
        r11.mo294b(r25, r27, r40.f26081E, 0, r30);
     */
    /* JADX WARN: Code restructure failed: missing block: B:494:0x036e, code lost:
    
        if (r31.isEmpty() != false) goto L528;
     */
    /* JADX WARN: Code restructure failed: missing block: B:495:0x0370, code lost:
    
        r1 = (p246c3.C6477g) r31.removeFirst();
        r40.f26117z -= r1.f26061c;
        r2 = r1.f26060b;
        r3 = r1.f26059a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:496:0x0381, code lost:
    
        if (r2 == false) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:497:0x0383, code lost:
    
        r3 = r3 + r25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:498:0x0385, code lost:
    
        r2 = r32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:499:0x0387, code lost:
    
        if (r32 == null) goto L184;
     */
    /* JADX WARN: Code restructure failed: missing block: B:500:0x0389, code lost:
    
        r3 = r2.m9248a(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:501:0x038d, code lost:
    
        r6 = r3;
        r3 = r40.f26087K;
        r4 = r3.length;
        r12 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:502:0x0392, code lost:
    
        if (r12 >= r4) goto L529;
     */
    /* JADX WARN: Code restructure failed: missing block: B:503:0x0394, code lost:
    
        r3[r12].mo294b(r6, 1, r1.f26061c, r40.f26117z, null);
        r12 = r12 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:505:0x03a2, code lost:
    
        r32 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:508:0x03a9, code lost:
    
        if (r17.m11228c() != false) goto L191;
     */
    /* JADX WARN: Code restructure failed: missing block: B:509:0x03ab, code lost:
    
        r40.f26080D = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:510:0x03ae, code lost:
    
        r40.f26111t = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:511:0x03b3, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:512:0x035b, code lost:
    
        r30 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:513:0x032b, code lost:
    
        r17 = r2;
        r31 = r7;
        r32 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:514:0x0331, code lost:
    
        r2 = r40.f26082F;
        r3 = r40.f26081E;
     */
    /* JADX WARN: Code restructure failed: missing block: B:515:0x0335, code lost:
    
        if (r2 >= r3) goto L530;
     */
    /* JADX WARN: Code restructure failed: missing block: B:516:0x0337, code lost:
    
        r40.f26082F += r11.mo293a(r41, r3 - r2, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:518:0x01bf, code lost:
    
        r13 = r13.f26196i[r2.f26067f];
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x072c  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x092c A[SYNTHETIC] */
    @Override // p072I2.InterfaceC1743o
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int mo333m(InterfaceC1744p interfaceC1744p, C1747s c1747s) {
        char c6;
        int i8;
        String m9429w;
        String m9429w2;
        long j8;
        long j9;
        long m9293f0;
        long m9398D;
        long j10;
        long j11;
        long j12;
        long j13;
        while (true) {
            int i9 = this.f26111t;
            ArrayDeque arrayDeque = this.f26105n;
            SparseArray sparseArray = this.f26096e;
            C0585z c0585z = this.f26107p;
            C5642y c5642y = this.f26101j;
            C0445e c0445e = this.f26109r;
            if (i9 != 0) {
                ArrayDeque arrayDeque2 = this.f26106o;
                C5615E c5615e = this.f26102k;
                int i10 = this.f26093b;
                if (i9 != 1) {
                    long j14 = Long.MAX_VALUE;
                    if (i9 != 2) {
                        C6478h c6478h = this.f26080D;
                        if (c6478h != null) {
                            c6 = 2;
                            break;
                        }
                        int size = sparseArray.size();
                        C6478h c6478h2 = null;
                        int i11 = 0;
                        c6 = 2;
                        while (i11 < size) {
                            C6478h c6478h3 = (C6478h) sparseArray.valueAt(i11);
                            boolean z8 = c6478h3.f26074m;
                            if (z8 || c6478h3.f26067f != c6478h3.f26065d.f26206b) {
                                C6489s c6489s = c6478h3.f26063b;
                                if (z8) {
                                    i8 = size;
                                    if (c6478h3.f26069h == c6489s.f26191d) {
                                    }
                                } else {
                                    i8 = size;
                                }
                                long j15 = !z8 ? c6478h3.f26065d.f26207c[c6478h3.f26067f] : c6489s.f26193f[c6478h3.f26069h];
                                if (j15 < j14) {
                                    c6478h2 = c6478h3;
                                    j14 = j15;
                                }
                            } else {
                                i8 = size;
                            }
                            i11++;
                            size = i8;
                        }
                        if (c6478h2 == null) {
                            int i12 = (int) (this.f26116y - ((C1740l) interfaceC1744p).f6224p);
                            if (i12 < 0) {
                                throw C4670V.m7743a(null, "Offset to end of mdat was negative.");
                            }
                            ((C1740l) interfaceC1744p).m3824f(i12, false);
                            m11234c();
                        } else {
                            int i13 = (int) ((!c6478h2.f26074m ? c6478h2.f26065d.f26207c[c6478h2.f26067f] : c6478h2.f26063b.f26193f[c6478h2.f26069h]) - ((C1740l) interfaceC1744p).f6224p);
                            if (i13 < 0) {
                                AbstractC5622e.m9364k("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
                                i13 = 0;
                            }
                            ((C1740l) interfaceC1744p).m3824f(i13, false);
                            this.f26080D = c6478h2;
                            c6478h = c6478h2;
                        }
                    } else {
                        int size2 = sparseArray.size();
                        C6478h c6478h4 = null;
                        for (int i14 = 0; i14 < size2; i14++) {
                            C6489s c6489s2 = ((C6478h) sparseArray.valueAt(i14)).f26063b;
                            if (c6489s2.f26202o) {
                                long j16 = c6489s2.f26190c;
                                if (j16 < j14) {
                                    c6478h4 = (C6478h) sparseArray.valueAt(i14);
                                    j14 = j16;
                                }
                            }
                        }
                        if (c6478h4 == null) {
                            this.f26111t = 3;
                        } else {
                            int i15 = (int) (j14 - ((C1740l) interfaceC1744p).f6224p);
                            if (i15 < 0) {
                                throw C4670V.m7743a(null, "Offset to encryption data was negative.");
                            }
                            C1740l c1740l = (C1740l) interfaceC1744p;
                            c1740l.m3824f(i15, false);
                            C6489s c6489s3 = c6478h4.f26063b;
                            C5642y c5642y2 = c6489s3.f26201n;
                            c1740l.mo1759m(c5642y2.f22535a, 0, c5642y2.f22537c, false);
                            c5642y2.m9408N(0);
                            c6489s3.f26202o = false;
                        }
                    }
                } else {
                    int i16 = (int) (this.f26113v - this.f26114w);
                    C5642y c5642y3 = this.f26115x;
                    if (c5642y3 != null) {
                        ((C1740l) interfaceC1744p).mo1759m(c5642y3.f22535a, 8, i16, false);
                        int i17 = this.f26112u;
                        C5723d c5723d = new C5723d(i17, c5642y3);
                        if (!arrayDeque.isEmpty()) {
                            ((C5722c) arrayDeque.peek()).f22678p.add(c5723d);
                        } else if (i17 == 1936286840) {
                            C1740l c1740l2 = (C1740l) interfaceC1744p;
                            Pair m11233j = m11233j(c1740l2.f6224p, c5642y3);
                            c0445e.m1057A((C1739k) m11233j.second);
                            if (!this.f26089M) {
                                this.f26079C = ((Long) m11233j.first).longValue();
                                this.f26086J.mo239K((InterfaceC1718C) m11233j.second);
                                this.f26089M = true;
                            } else if ((i10 & 256) != 0 && !this.f26090N && ((LinkedHashMap) c0445e.f1553n).size() > 1) {
                                this.f26091O = c1740l2.f6224p;
                            }
                        } else if (i17 == 1701671783 && this.f26087K.length != 0) {
                            c5642y3.m9408N(8);
                            int m11219e = AbstractC6474d.m11219e(c5642y3.m9420n());
                            if (m11219e == 0) {
                                m9429w = c5642y3.m9429w();
                                m9429w.getClass();
                                m9429w2 = c5642y3.m9429w();
                                m9429w2.getClass();
                                long m9398D2 = c5642y3.m9398D();
                                long m9398D3 = c5642y3.m9398D();
                                RoundingMode roundingMode = RoundingMode.DOWN;
                                long m9293f02 = AbstractC5617G.m9293f0(m9398D3, 1000000L, m9398D2, roundingMode);
                                long j17 = this.f26079C;
                                long j18 = j17 != -9223372036854775807L ? j17 + m9293f02 : -9223372036854775807L;
                                j8 = m9293f02;
                                j9 = j18;
                                m9293f0 = AbstractC5617G.m9293f0(c5642y3.m9398D(), 1000L, m9398D2, roundingMode);
                                m9398D = c5642y3.m9398D();
                            } else if (m11219e != 1) {
                                AbstractC4069E1.m7235u("Skipping unsupported emsg version: ", m11219e, "FragmentedMp4Extractor");
                            } else {
                                long m9398D4 = c5642y3.m9398D();
                                long m9401G = c5642y3.m9401G();
                                RoundingMode roundingMode2 = RoundingMode.DOWN;
                                j9 = AbstractC5617G.m9293f0(m9401G, 1000000L, m9398D4, roundingMode2);
                                long m9293f03 = AbstractC5617G.m9293f0(c5642y3.m9398D(), 1000L, m9398D4, roundingMode2);
                                long m9398D5 = c5642y3.m9398D();
                                m9429w = c5642y3.m9429w();
                                m9429w.getClass();
                                m9429w2 = c5642y3.m9429w();
                                m9429w2.getClass();
                                m9293f0 = m9293f03;
                                m9398D = m9398D5;
                                j8 = -9223372036854775807L;
                            }
                            String str = m9429w;
                            String str2 = m9429w2;
                            byte[] bArr = new byte[c5642y3.m9410a()];
                            c5642y3.m9418l(bArr, 0, c5642y3.m9410a());
                            C5642y c5642y4 = new C5642y(this.f26103l.m18500E(new C4484a(str, str2, m9293f0, m9398D, bArr)));
                            int m9410a = c5642y4.m9410a();
                            for (InterfaceC1724I interfaceC1724I : this.f26087K) {
                                c5642y4.m9408N(0);
                                interfaceC1724I.mo296d(m9410a, c5642y4);
                            }
                            if (j9 == -9223372036854775807L) {
                                arrayDeque2.addLast(new C6477g(m9410a, j8, true));
                                this.f26117z += m9410a;
                            } else if (!arrayDeque2.isEmpty()) {
                                arrayDeque2.addLast(new C6477g(m9410a, j9, false));
                                this.f26117z += m9410a;
                            } else if (c5615e == null || c5615e.m9253f()) {
                                if (c5615e != null) {
                                    j9 = c5615e.m9248a(j9);
                                }
                                long j19 = j9;
                                for (InterfaceC1724I interfaceC1724I2 : this.f26087K) {
                                    interfaceC1724I2.mo294b(j19, 1, m9410a, 0, null);
                                }
                            } else {
                                arrayDeque2.addLast(new C6477g(m9410a, j9, false));
                                this.f26117z += m9410a;
                            }
                        }
                    } else {
                        ((C1740l) interfaceC1744p).m3824f(i16, false);
                    }
                    m11235k(((C1740l) interfaceC1744p).f6224p);
                }
            } else {
                int i18 = this.f26114w;
                C5642y c5642y5 = this.f26104m;
                if (i18 == 0) {
                    j10 = 0;
                    if (!((C1740l) interfaceC1744p).mo1759m(c5642y5.f22535a, 0, 8, true)) {
                        long j20 = this.f26091O;
                        if (j20 == -1) {
                            c0585z.m1436c(0);
                            return -1;
                        }
                        c1747s.f6238a = j20;
                        this.f26091O = -1L;
                        InterfaceC1745q interfaceC1745q = this.f26086J;
                        c0445e.getClass();
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = new ArrayList();
                        for (C1739k c1739k : ((LinkedHashMap) c0445e.f1553n).values()) {
                            arrayList.add(c1739k.f6216b);
                            arrayList2.add(c1739k.f6217c);
                            arrayList3.add(c1739k.f6218d);
                            arrayList4.add(c1739k.f6219e);
                        }
                        int[][] iArr = (int[][]) arrayList.toArray(new int[arrayList.size()][]);
                        long j21 = 0;
                        for (int[] iArr2 : iArr) {
                            j21 += iArr2.length;
                        }
                        int i19 = (int) j21;
                        AbstractC3487a.m6349p(j21, "the total number of elements (%s) in the arrays must fit in an int", j21 == ((long) i19));
                        int[] iArr3 = new int[i19];
                        int i20 = 0;
                        for (int[] iArr4 : iArr) {
                            System.arraycopy(iArr4, 0, iArr3, i20, iArr4.length);
                            i20 += iArr4.length;
                        }
                        interfaceC1745q.mo239K(new C1739k(iArr3, AbstractC6453h.m11096p((long[][]) arrayList2.toArray(new long[arrayList2.size()][])), AbstractC6453h.m11096p((long[][]) arrayList3.toArray(new long[arrayList3.size()][])), AbstractC6453h.m11096p((long[][]) arrayList4.toArray(new long[arrayList4.size()][]))));
                        this.f26090N = true;
                        return 1;
                    }
                    this.f26114w = 8;
                    c5642y5.m9408N(0);
                    this.f26113v = c5642y5.m9398D();
                    this.f26112u = c5642y5.m9420n();
                } else {
                    j10 = 0;
                }
                long j22 = this.f26113v;
                if (j22 == 1) {
                    ((C1740l) interfaceC1744p).mo1759m(c5642y5.f22535a, 8, 8, false);
                    this.f26114w += 8;
                    this.f26113v = c5642y5.m9401G();
                } else if (j22 == j10) {
                    long j23 = ((C1740l) interfaceC1744p).f6223o;
                    if (j23 == -1 && !arrayDeque.isEmpty()) {
                        j23 = ((C5722c) arrayDeque.peek()).f22677o;
                    }
                    if (j23 != -1) {
                        j11 = -1;
                        this.f26113v = (j23 - ((C1740l) interfaceC1744p).f6224p) + this.f26114w;
                        j12 = this.f26113v;
                        int i21 = this.f26114w;
                        j13 = i21;
                        if (j12 >= j13) {
                            throw C4670V.m7745c("Atom size less than header length (unsupported).");
                        }
                        if (this.f26091O != j11) {
                            if (this.f26112u == 1936286840) {
                                c5642y.m9405K((int) j12);
                                System.arraycopy(c5642y5.f22535a, 0, c5642y.f22535a, 0, 8);
                                ((C1740l) interfaceC1744p).mo1759m(c5642y.f22535a, 8, (int) (this.f26113v - this.f26114w), false);
                                c0445e.m1057A((C1739k) m11233j(((C1740l) interfaceC1744p).mo1737H(), c5642y).second);
                            } else {
                                ((C1740l) interfaceC1744p).m3824f((int) (j12 - j13), true);
                            }
                            m11234c();
                        } else {
                            long j24 = ((C1740l) interfaceC1744p).f6224p - i21;
                            int i22 = this.f26112u;
                            if ((i22 == 1836019558 || i22 == 1835295092) && !this.f26089M) {
                                this.f26086J.mo239K(new C1748t(this.f26078B, j24));
                                this.f26089M = true;
                            }
                            if (this.f26112u == 1836019558) {
                                int size3 = sparseArray.size();
                                for (int i23 = 0; i23 < size3; i23++) {
                                    C6489s c6489s4 = ((C6478h) sparseArray.valueAt(i23)).f26063b;
                                    c6489s4.getClass();
                                    c6489s4.f26190c = j24;
                                    c6489s4.f26189b = j24;
                                }
                            }
                            int i24 = this.f26112u;
                            if (i24 == 1835295092) {
                                this.f26080D = null;
                                this.f26116y = j24 + this.f26113v;
                                this.f26111t = 2;
                            } else if (i24 == 1836019574 || i24 == 1953653099 || i24 == 1835297121 || i24 == 1835626086 || i24 == 1937007212 || i24 == 1836019558 || i24 == 1953653094 || i24 == 1836475768 || i24 == 1701082227 || i24 == 1835365473) {
                                C1740l c1740l3 = (C1740l) interfaceC1744p;
                                long j25 = c1740l3.f6224p;
                                long j26 = this.f26113v;
                                long j27 = (j25 + j26) - 8;
                                if (j26 != this.f26114w && i24 == 1835365473) {
                                    c5642y.m9405K(8);
                                    c1740l3.mo1735F(c5642y.f22535a, 0, 8, false);
                                    AbstractC6474d.m11215a(c5642y);
                                    c1740l3.m3824f(c5642y.f22536b, false);
                                    c1740l3.f6226r = 0;
                                }
                                arrayDeque.push(new C5722c(this.f26112u, j27));
                                if (this.f26113v == this.f26114w) {
                                    m11235k(j27);
                                } else {
                                    m11234c();
                                }
                            } else if (i24 == 1751411826 || i24 == 1835296868 || i24 == 1836476516 || i24 == 1936286840 || i24 == 1937011556 || i24 == 1937011827 || i24 == 1668576371 || i24 == 1937011555 || i24 == 1937011578 || i24 == 1937013298 || i24 == 1937007471 || i24 == 1668232756 || i24 == 1937011571 || i24 == 1952867444 || i24 == 1952868452 || i24 == 1953196132 || i24 == 1953654136 || i24 == 1953658222 || i24 == 1886614376 || i24 == 1935763834 || i24 == 1935763823 || i24 == 1936027235 || i24 == 1970628964 || i24 == 1935828848 || i24 == 1936158820 || i24 == 1701606260 || i24 == 1835362404 || i24 == 1701671783 || i24 == 1969517665 || i24 == 1801812339 || i24 == 1768715124) {
                                if (this.f26114w != 8) {
                                    throw C4670V.m7745c("Leaf atom defines extended atom size (unsupported).");
                                }
                                if (this.f26113v > 2147483647L) {
                                    throw C4670V.m7745c("Leaf atom with length > 2147483647 (unsupported).");
                                }
                                C5642y c5642y6 = new C5642y((int) this.f26113v);
                                System.arraycopy(c5642y5.f22535a, 0, c5642y6.f22535a, 0, 8);
                                this.f26115x = c5642y6;
                                this.f26111t = 1;
                            } else {
                                if (this.f26113v > 2147483647L) {
                                    throw C4670V.m7745c("Skipping atom with length > 2147483647 (unsupported).");
                                }
                                this.f26115x = null;
                                this.f26111t = 1;
                            }
                        }
                    }
                }
                j11 = -1;
                j12 = this.f26113v;
                int i212 = this.f26114w;
                j13 = i212;
                if (j12 >= j13) {
                }
            }
        }
    }

    public C6479i(InterfaceC7167k interfaceC7167k, int i8, C5615E c5615e, C6487q c6487q, List list, C8925n c8925n) {
        this.f26092a = interfaceC7167k;
        this.f26093b = i8;
        this.f26102k = c5615e;
        this.f26094c = c6487q;
        this.f26095d = Collections.unmodifiableList(list);
        this.f26108q = c8925n;
        this.f26103l = new C11272S(17);
        this.f26104m = new C5642y(16);
        this.f26097f = new C5642y(AbstractC5735p.f22740a);
        this.f26098g = new C5642y(6);
        this.f26099h = new C5642y();
        byte[] bArr = new byte[16];
        this.f26100i = bArr;
        this.f26101j = new C5642y(bArr);
        this.f26105n = new ArrayDeque();
        this.f26106o = new ArrayDeque();
        this.f26096e = new SparseArray();
        C8316O c8316o = AbstractC8318Q.f35904n;
        this.f26110s = C8354n0.f35980q;
        this.f26078B = -9223372036854775807L;
        this.f26077A = -9223372036854775807L;
        this.f26079C = -9223372036854775807L;
        this.f26086J = InterfaceC1745q.f6236e;
        this.f26087K = new InterfaceC1724I[0];
        this.f26088L = new InterfaceC1724I[0];
        this.f26107p = new C0585z(new C6476f(this));
        this.f26109r = new C0445e(14);
        this.f26091O = -1L;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: a */
    public final void mo327a() {
    }
}
