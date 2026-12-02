package p344n2;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.internal.cast.AbstractC6581D;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import p011B2.AbstractC0328l;
import p026D.C0482E;
import p072I2.C1740l;
import p072I2.InterfaceC1743o;
import p085J7.AbstractC1957d;
import p129P.AbstractC3489c;
import p172U1.AbstractC4668T;
import p172U1.C4667S;
import p172U1.C4701n;
import p172U1.C4709r;
import p172U1.C4711s;
import p172U1.InterfaceC4666Q;
import p181V1.AbstractC4881d;
import p191W2.C5229h;
import p191W2.C5234m;
import p194W5.C5429g;
import p199X1.C5615E;
import p199X1.C5642y;
import p225a2.C5889m;
import p225a2.InterfaceC5884h;
import p237b3.C6341d;
import p246c3.C6479i;
import p271f3.InterfaceC7167k;
import p288h2.C7557r;
import p301i6.AbstractC8318Q;
import p301i6.C8316O;
import p301i6.C8354n0;
import p304j$.util.Objects;
import p362p3.C10583D;
import p362p3.C10587a;
import p362p3.C10589c;
import p362p3.C10590d;

/* renamed from: n2.j */
/* loaded from: classes3.dex */
public final class C10280j extends AbstractC0328l {

    /* renamed from: Y */
    public static final AtomicInteger f43794Y = new AtomicInteger();

    /* renamed from: A */
    public final int f43795A;

    /* renamed from: B */
    public final InterfaceC5884h f43796B;

    /* renamed from: C */
    public final C5889m f43797C;

    /* renamed from: D */
    public final C10272b f43798D;

    /* renamed from: E */
    public final boolean f43799E;

    /* renamed from: F */
    public final boolean f43800F;

    /* renamed from: G */
    public final C5615E f43801G;

    /* renamed from: H */
    public final C10273c f43802H;

    /* renamed from: I */
    public final List f43803I;

    /* renamed from: J */
    public final C4701n f43804J;

    /* renamed from: K */
    public final C5229h f43805K;

    /* renamed from: L */
    public final C5642y f43806L;

    /* renamed from: M */
    public final boolean f43807M;

    /* renamed from: N */
    public final boolean f43808N;

    /* renamed from: O */
    public C10272b f43809O;

    /* renamed from: P */
    public C10287q f43810P;

    /* renamed from: Q */
    public int f43811Q;

    /* renamed from: R */
    public boolean f43812R;

    /* renamed from: S */
    public volatile boolean f43813S;

    /* renamed from: T */
    public boolean f43814T;

    /* renamed from: U */
    public C8354n0 f43815U;

    /* renamed from: V */
    public boolean f43816V;

    /* renamed from: W */
    public long f43817W;

    /* renamed from: X */
    public boolean f43818X;

    /* renamed from: w */
    public final int f43819w;

    /* renamed from: x */
    public final int f43820x;

    /* renamed from: y */
    public final Uri f43821y;

    /* renamed from: z */
    public final boolean f43822z;

    public C10280j(C10273c c10273c, InterfaceC5884h interfaceC5884h, C5889m c5889m, C4711s c4711s, boolean z8, InterfaceC5884h interfaceC5884h2, C5889m c5889m2, boolean z9, Uri uri, List list, int i8, Object obj, long j8, long j9, long j10, int i9, boolean z10, int i10, boolean z11, boolean z12, C5615E c5615e, C4701n c4701n, C10272b c10272b, C5229h c5229h, C5642y c5642y, boolean z13, boolean z14, C7557r c7557r) {
        super(interfaceC5884h, c5889m, c4711s, i8, obj, j8, j9, j10);
        this.f43807M = z8;
        this.f43795A = i9;
        this.f43817W = z10 ? j9 - j8 : -9223372036854775807L;
        this.f43820x = i10;
        this.f43797C = c5889m2;
        this.f43796B = interfaceC5884h2;
        this.f43812R = c5889m2 != null;
        this.f43808N = z9;
        this.f43821y = uri;
        this.f43799E = z12;
        this.f43801G = c5615e;
        this.f43800F = z11;
        this.f43802H = c10273c;
        this.f43803I = list;
        this.f43804J = c4701n;
        this.f43798D = c10272b;
        this.f43805K = c5229h;
        this.f43806L = c5642y;
        this.f43818X = z13;
        this.f43822z = z14;
        C8316O c8316o = AbstractC8318Q.f35904n;
        this.f43815U = C8354n0.f35980q;
        this.f43819w = f43794Y.getAndIncrement();
    }

    /* renamed from: e */
    public static byte[] m16389e(String str) {
        if (AbstractC6581D.m11801z(str).startsWith("0x")) {
            str = str.substring(2);
        }
        byte[] byteArray = new BigInteger(str, 16).toByteArray();
        byte[] bArr = new byte[16];
        int length = byteArray.length > 16 ? byteArray.length - 16 : 0;
        System.arraycopy(byteArray, length, bArr, (16 - byteArray.length) + length, byteArray.length - length);
        return bArr;
    }

    @Override // p011B2.AbstractC0328l
    /* renamed from: b */
    public final boolean mo838b() {
        throw null;
    }

    /* renamed from: c */
    public final void m16390c(InterfaceC5884h interfaceC5884h, C5889m c5889m, boolean z8, boolean z9) {
        C5889m m9751c;
        boolean z10;
        long j8;
        long j9;
        if (z8) {
            z10 = this.f43811Q != 0;
            m9751c = c5889m;
        } else {
            m9751c = c5889m.m9751c(this.f43811Q);
            z10 = false;
        }
        try {
            C1740l m16393h = m16393h(interfaceC5884h, m9751c, z9);
            if (z10) {
                m16393h.m3824f(this.f43811Q, false);
            }
            do {
                try {
                    try {
                        if (this.f43813S) {
                            break;
                        }
                    } catch (Throwable th) {
                        this.f43811Q = (int) (m16393h.f6224p - c5889m.f23184f);
                        throw th;
                    }
                } catch (EOFException e3) {
                    if ((this.f1037p.f18556f & 16384) == 0) {
                        throw e3;
                    }
                    this.f43809O.f43757a.mo328b(0L, 0L);
                    j8 = m16393h.f6224p;
                    j9 = c5889m.f23184f;
                }
            } while (this.f43809O.f43757a.mo333m(m16393h, C10272b.f43756f) == 0);
            j8 = m16393h.f6224p;
            j9 = c5889m.f23184f;
            this.f43811Q = (int) (j8 - j9);
        } finally {
            AbstractC4881d.m8105i(interfaceC5884h);
        }
    }

    @Override // p037E2.InterfaceC0730l
    /* renamed from: d */
    public final void mo175d() {
        C10272b c10272b;
        this.f43810P.getClass();
        if (this.f43809O == null && (c10272b = this.f43798D) != null) {
            InterfaceC1743o mo329d = c10272b.f43757a.mo329d();
            if ((mo329d instanceof C10583D) || (mo329d instanceof C6479i)) {
                this.f43809O = this.f43798D;
                this.f43812R = false;
            }
        }
        if (this.f43812R) {
            InterfaceC5884h interfaceC5884h = this.f43796B;
            interfaceC5884h.getClass();
            C5889m c5889m = this.f43797C;
            c5889m.getClass();
            m16390c(interfaceC5884h, c5889m, this.f43808N, false);
            this.f43811Q = 0;
            this.f43812R = false;
        }
        if (this.f43813S) {
            return;
        }
        if (!this.f43800F) {
            m16390c(this.f1042u, this.f1035n, this.f43807M, true);
        }
        this.f43814T = !this.f43813S;
    }

    /* renamed from: f */
    public final int m16391f(int i8) {
        AbstractC3489c.m6426F(!this.f43818X);
        C8354n0 c8354n0 = this.f43815U;
        if (i8 >= c8354n0.f35982p) {
            return 0;
        }
        return ((Integer) c8354n0.get(i8)).intValue();
    }

    /* renamed from: g */
    public final boolean m16392g() {
        return this.f43817W != -9223372036854775807L;
    }

    /* JADX WARN: Removed duplicated region for block: B:171:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x02a4  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C1740l m16393h(InterfaceC5884h interfaceC5884h, C5889m c5889m, boolean z8) {
        int i8;
        long j8;
        long j9;
        long j10;
        C10272b c10272b;
        C5615E c5615e;
        ArrayList arrayList;
        InterfaceC1743o c10587a;
        boolean z9;
        C5429g c5429g;
        boolean z10;
        C5429g c5429g2;
        InterfaceC1743o c6479i;
        List singletonList;
        int i9;
        InterfaceC1743o c6341d;
        long mo346w = interfaceC5884h.mo346w(c5889m);
        long j11 = this.f1040s;
        C5615E c5615e2 = this.f43801G;
        if (z8) {
            try {
                c5615e2.m9255h(j11, this.f43799E);
            } catch (InterruptedException unused) {
                throw new InterruptedIOException();
            } catch (TimeoutException e3) {
                throw new IOException(e3);
            }
        }
        C1740l c1740l = new C1740l(interfaceC5884h, c5889m.f23184f, mo346w);
        if (this.f43809O == null) {
            C5642y c5642y = this.f43806L;
            c1740l.f6226r = 0;
            try {
                c5642y.m9405K(10);
                c1740l.mo1735F(c5642y.f22535a, 0, 10, false);
            } catch (EOFException unused2) {
                j8 = -9223372036854775807L;
            }
            if (c5642y.m9399E() != 4801587) {
                j9 = -9223372036854775807L;
                j8 = -9223372036854775807L;
            } else {
                c5642y.m9409O(3);
                int m9395A = c5642y.m9395A();
                int i10 = m9395A + 10;
                byte[] bArr = c5642y.f22535a;
                j8 = -9223372036854775807L;
                if (i10 > bArr.length) {
                    c5642y.m9405K(i10);
                    System.arraycopy(bArr, 0, c5642y.f22535a, 0, 10);
                }
                c1740l.mo1735F(c5642y.f22535a, 10, m9395A, false);
                C4667S m8721e0 = this.f43805K.m8721e0(m9395A, c5642y.f22535a);
                if (m8721e0 != null) {
                    for (InterfaceC4666Q interfaceC4666Q : m8721e0.f18235a) {
                        if (interfaceC4666Q instanceof C5234m) {
                            C5234m c5234m = (C5234m) interfaceC4666Q;
                            if ("com.apple.streaming.transportStreamTimestamp".equals(c5234m.f21080b)) {
                                System.arraycopy(c5234m.f21081c, 0, c5642y.f22535a, 0, 8);
                                c5642y.m9408N(0);
                                c5642y.m9407M(8);
                                j9 = c5642y.m9428v() & 8589934591L;
                                break;
                            }
                        }
                    }
                }
                j9 = j8;
            }
            c1740l.f6226r = 0;
            C10272b c10272b2 = this.f43798D;
            if (c10272b2 == null) {
                Map mo344r = interfaceC5884h.mo344r();
                C10273c c10273c = this.f43802H;
                c10273c.getClass();
                C4711s c4711s = this.f1037p;
                int m4040A = AbstractC1957d.m4040A(c4711s.f18564n);
                List list = (List) mo344r.get("Content-Type");
                int m4040A2 = AbstractC1957d.m4040A((list == null || list.isEmpty()) ? null : (String) list.get(0));
                int m4041B = AbstractC1957d.m4041B(c5889m.f23179a);
                ArrayList arrayList2 = new ArrayList(7);
                C10273c.m16382a(m4040A, arrayList2);
                C10273c.m16382a(m4040A2, arrayList2);
                C10273c.m16382a(m4041B, arrayList2);
                int[] iArr = C10273c.f43762c;
                int i11 = 0;
                for (int i12 = 7; i11 < i12; i12 = 7) {
                    C10273c.m16382a(iArr[i11], arrayList2);
                    i11++;
                }
                c1740l.f6226r = 0;
                int i13 = 0;
                InterfaceC1743o interfaceC1743o = null;
                while (true) {
                    int size = arrayList2.size();
                    C5615E c5615e3 = this.f43801G;
                    if (i13 >= size) {
                        j10 = j11;
                        i8 = 0;
                        interfaceC1743o.getClass();
                        c10272b = new C10272b(interfaceC1743o, c4711s, c5615e3, c10273c.f43763a, c10273c.f43764b);
                        break;
                    }
                    int intValue = ((Integer) arrayList2.get(i13)).intValue();
                    int i14 = i13;
                    if (intValue == 0) {
                        c5615e = c5615e3;
                        j10 = j11;
                        arrayList = arrayList2;
                        c10587a = new C10587a();
                    } else if (intValue == 1) {
                        c5615e = c5615e3;
                        j10 = j11;
                        arrayList = arrayList2;
                        c10587a = new C10589c();
                    } else if (intValue == 2) {
                        c5615e = c5615e3;
                        j10 = j11;
                        arrayList = arrayList2;
                        c10587a = new C10590d();
                    } else if (intValue != 7) {
                        C5429g c5429g3 = InterfaceC7167k.f28844h;
                        List list2 = this.f43803I;
                        if (intValue == 8) {
                            j10 = j11;
                            arrayList = arrayList2;
                            C5429g c5429g4 = c10273c.f43763a;
                            boolean z11 = c10273c.f43764b;
                            C4667S c4667s = c4711s.f18562l;
                            if (c4667s == null) {
                                c5429g = c5429g4;
                            } else {
                                int i15 = 0;
                                while (true) {
                                    InterfaceC4666Q[] interfaceC4666QArr = c4667s.f18235a;
                                    c5429g = c5429g4;
                                    if (i15 >= interfaceC4666QArr.length) {
                                        break;
                                    }
                                    InterfaceC4666Q interfaceC4666Q2 = interfaceC4666QArr[i15];
                                    if (interfaceC4666Q2 instanceof C10289s) {
                                        z10 = !((C10289s) interfaceC4666Q2).f43932c.isEmpty();
                                        break;
                                    }
                                    i15++;
                                    c5429g4 = c5429g;
                                }
                                int i16 = !z10 ? 4 : 0;
                                if (z11) {
                                    i16 |= 32;
                                    c5429g2 = c5429g3;
                                } else {
                                    c5429g2 = c5429g;
                                }
                                c6479i = new C6479i(c5429g2, i16, c5615e3, null, list2 == null ? list2 : C8354n0.f35980q, null);
                                c5615e = c5615e3;
                            }
                            z10 = false;
                            if (!z10) {
                            }
                            if (z11) {
                            }
                            c6479i = new C6479i(c5429g2, i16, c5615e3, null, list2 == null ? list2 : C8354n0.f35980q, null);
                            c5615e = c5615e3;
                        } else if (intValue == 11) {
                            j10 = j11;
                            arrayList = arrayList2;
                            C5429g c5429g5 = c10273c.f43763a;
                            boolean z12 = c10273c.f43764b;
                            if (list2 != null) {
                                singletonList = list2;
                                i9 = 48;
                            } else {
                                C4709r c4709r = new C4709r();
                                c4709r.f18480m = AbstractC4668T.m7742q("application/cea-608");
                                singletonList = Collections.singletonList(new C4711s(c4709r));
                                i9 = 16;
                            }
                            c5615e = c5615e3;
                            String str = c4711s.f18561k;
                            if (!TextUtils.isEmpty(str)) {
                                if (AbstractC4668T.m7728c(str, "audio/mp4a-latm") == null) {
                                    i9 |= 2;
                                }
                                if (AbstractC4668T.m7728c(str, "video/avc") == null) {
                                    i9 |= 4;
                                }
                            }
                            c6479i = new C10583D(2, !z12 ? 1 : 0, !z12 ? c5429g3 : c5429g5, c5615e, new C0482E(i9, 7, singletonList));
                        } else if (intValue != 13) {
                            c5615e = c5615e3;
                            j10 = j11;
                            arrayList = arrayList2;
                            c10587a = null;
                        } else {
                            j10 = j11;
                            arrayList = arrayList2;
                            c10587a = new C10290t(c4711s.f18554d, c5615e3, c10273c.f43763a, c10273c.f43764b);
                            c5615e = c5615e3;
                        }
                        c10587a = c6479i;
                    } else {
                        c5615e = c5615e3;
                        j10 = j11;
                        arrayList = arrayList2;
                        c10587a = new C6341d(0L);
                    }
                    c10587a.getClass();
                    try {
                        z9 = c10587a.mo331h(c1740l);
                        i8 = 0;
                        c1740l.f6226r = 0;
                    } catch (EOFException unused3) {
                        i8 = 0;
                        c1740l.f6226r = 0;
                        z9 = false;
                    } catch (Throwable th) {
                        c1740l.f6226r = 0;
                        throw th;
                    }
                    if (z9) {
                        c10272b = new C10272b(c10587a, c4711s, c5615e, c10273c.f43763a, c10273c.f43764b);
                        break;
                    }
                    C4711s c4711s2 = c4711s;
                    if (interfaceC1743o == null && (intValue == m4040A || intValue == m4040A2 || intValue == m4041B || intValue == 11)) {
                        interfaceC1743o = c10587a;
                    }
                    i13 = i14 + 1;
                    c4711s = c4711s2;
                    arrayList2 = arrayList;
                    j11 = j10;
                }
            } else {
                InterfaceC1743o interfaceC1743o2 = c10272b2.f43757a;
                InterfaceC1743o mo329d = interfaceC1743o2.mo329d();
                AbstractC3489c.m6426F(!((mo329d instanceof C10583D) || (mo329d instanceof C6479i)));
                AbstractC3489c.m6425E("Can't recreate wrapped extractors. Outer type: " + interfaceC1743o2.getClass(), interfaceC1743o2.mo329d() == interfaceC1743o2);
                if (interfaceC1743o2 instanceof C10290t) {
                    c6341d = new C10290t(c10272b2.f43758b.f18554d, c10272b2.f43759c, c10272b2.f43760d, c10272b2.f43761e);
                } else if (interfaceC1743o2 instanceof C10590d) {
                    c6341d = new C10590d();
                } else if (interfaceC1743o2 instanceof C10587a) {
                    c6341d = new C10587a();
                } else if (interfaceC1743o2 instanceof C10589c) {
                    c6341d = new C10589c();
                } else {
                    if (!(interfaceC1743o2 instanceof C6341d)) {
                        throw new IllegalStateException("Unexpected extractor type for recreation: ".concat(interfaceC1743o2.getClass().getSimpleName()));
                    }
                    c6341d = new C6341d();
                }
                c10272b = new C10272b(c6341d, c10272b2.f43758b, c10272b2.f43759c, c10272b2.f43760d, c10272b2.f43761e);
                j10 = j11;
                i8 = 0;
            }
            C10272b c10272b3 = c10272b;
            this.f43809O = c10272b3;
            InterfaceC1743o mo329d2 = c10272b3.f43757a.mo329d();
            if ((mo329d2 instanceof C10590d) || (mo329d2 instanceof C10587a) || (mo329d2 instanceof C10589c) || (mo329d2 instanceof C6341d)) {
                C10287q c10287q = this.f43810P;
                long m9249b = j9 != j8 ? c5615e2.m9249b(j9) : j10;
                if (c10287q.f43907h0 != m9249b) {
                    c10287q.f43907h0 = m9249b;
                    for (C10286p c10286p : c10287q.f43881H) {
                        if (c10286p.f300F != m9249b) {
                            c10286p.f300F = m9249b;
                            c10286p.f327z = true;
                        }
                    }
                }
            } else {
                C10287q c10287q2 = this.f43810P;
                if (c10287q2.f43907h0 != 0) {
                    c10287q2.f43907h0 = 0L;
                    for (C10286p c10286p2 : c10287q2.f43881H) {
                        if (c10286p2.f300F != 0) {
                            c10286p2.f300F = 0L;
                            c10286p2.f327z = true;
                        }
                    }
                }
            }
            this.f43810P.f43883J.clear();
            this.f43809O.f43757a.mo332i(this.f43810P);
        } else {
            i8 = 0;
        }
        C10287q c10287q3 = this.f43810P;
        C4701n c4701n = c10287q3.f43908i0;
        C4701n c4701n2 = this.f43804J;
        if (!Objects.equals(c4701n, c4701n2)) {
            c10287q3.f43908i0 = c4701n2;
            while (true) {
                C10286p[] c10286pArr = c10287q3.f43881H;
                if (i8 >= c10286pArr.length) {
                    break;
                }
                if (c10287q3.f43900a0[i8]) {
                    C10286p c10286p3 = c10286pArr[i8];
                    c10286p3.f43872I = c4701n2;
                    c10286p3.f327z = true;
                }
                i8++;
            }
        }
        return c1740l;
    }

    @Override // p037E2.InterfaceC0730l
    /* renamed from: k */
    public final void mo176k() {
        this.f43813S = true;
    }
}
