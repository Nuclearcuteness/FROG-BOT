package p003A2;

import android.net.Uri;
import android.os.Handler;
import android.support.v4.media.session.C6062z;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p029D2.InterfaceC0583x;
import p037E2.C0723e;
import p037E2.C0727i;
import p037E2.C0734p;
import p037E2.HandlerC0729k;
import p037E2.InterfaceC0728j;
import p037E2.InterfaceC0730l;
import p037E2.InterfaceC0731m;
import p046F2.ExecutorC1060a;
import p072I2.C1717B;
import p072I2.C1742n;
import p072I2.C1748t;
import p072I2.C1754z;
import p072I2.InterfaceC1718C;
import p072I2.InterfaceC1724I;
import p072I2.InterfaceC1743o;
import p072I2.InterfaceC1745q;
import p101L5.C2967i;
import p129P.AbstractC3489c;
import p172U1.AbstractC4668T;
import p172U1.C4667S;
import p172U1.C4670V;
import p172U1.C4708q0;
import p172U1.C4709r;
import p172U1.C4711s;
import p182V2.C4893b;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p199X1.C5625h;
import p225a2.C5872G;
import p225a2.InterfaceC5884h;
import p279g2.C7398A0;
import p279g2.C7415Q;
import p335m2.C10132m;
import p335m2.InterfaceC10135p;

/* renamed from: A2.e0 */
/* loaded from: classes3.dex */
public final class C0066e0 implements InterfaceC0037F, InterfaceC1745q, InterfaceC0728j, InterfaceC0731m, InterfaceC0084n0 {

    /* renamed from: c0 */
    public static final Map f174c0;

    /* renamed from: d0 */
    public static final C4711s f175d0;

    /* renamed from: A */
    public final C5625h f176A;

    /* renamed from: B */
    public final RunnableC0055Y f177B;

    /* renamed from: C */
    public final RunnableC0055Y f178C;

    /* renamed from: D */
    public final Handler f179D;

    /* renamed from: E */
    public InterfaceC0036E f180E;

    /* renamed from: F */
    public C4893b f181F;

    /* renamed from: G */
    public C0086o0[] f182G;

    /* renamed from: H */
    public C0062c0[] f183H;

    /* renamed from: I */
    public boolean f184I;

    /* renamed from: J */
    public boolean f185J;

    /* renamed from: K */
    public boolean f186K;

    /* renamed from: L */
    public boolean f187L;

    /* renamed from: M */
    public C0064d0 f188M;

    /* renamed from: N */
    public InterfaceC1718C f189N;

    /* renamed from: O */
    public long f190O;

    /* renamed from: P */
    public boolean f191P;

    /* renamed from: Q */
    public int f192Q;

    /* renamed from: R */
    public boolean f193R;

    /* renamed from: S */
    public boolean f194S;

    /* renamed from: T */
    public boolean f195T;

    /* renamed from: U */
    public int f196U;

    /* renamed from: V */
    public boolean f197V;

    /* renamed from: W */
    public long f198W;

    /* renamed from: X */
    public long f199X;

    /* renamed from: Y */
    public boolean f200Y;

    /* renamed from: Z */
    public int f201Z;

    /* renamed from: a0 */
    public boolean f202a0;

    /* renamed from: b0 */
    public boolean f203b0;

    /* renamed from: m */
    public final Uri f204m;

    /* renamed from: n */
    public final InterfaceC5884h f205n;

    /* renamed from: o */
    public final InterfaceC10135p f206o;

    /* renamed from: p */
    public final C2967i f207p;

    /* renamed from: q */
    public final C0047P f208q;

    /* renamed from: r */
    public final C10132m f209r;

    /* renamed from: s */
    public final C0074i0 f210s;

    /* renamed from: t */
    public final C0723e f211t;

    /* renamed from: u */
    public final String f212u;

    /* renamed from: v */
    public final long f213v;

    /* renamed from: w */
    public final C4711s f214w;

    /* renamed from: x */
    public final long f215x;

    /* renamed from: y */
    public final C0734p f216y;

    /* renamed from: z */
    public final C6062z f217z;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("Icy-MetaData", "1");
        f174c0 = Collections.unmodifiableMap(hashMap);
        C4709r c4709r = new C4709r();
        c4709r.f18468a = "icy";
        c4709r.f18480m = AbstractC4668T.m7742q("application/x-icy");
        f175d0 = new C4711s(c4709r);
    }

    public C0066e0(Uri uri, InterfaceC5884h interfaceC5884h, C6062z c6062z, InterfaceC10135p interfaceC10135p, C10132m c10132m, C2967i c2967i, C0047P c0047p, C0074i0 c0074i0, C0723e c0723e, String str, int i8, C4711s c4711s, long j8, ExecutorC1060a executorC1060a) {
        this.f204m = uri;
        this.f205n = interfaceC5884h;
        this.f206o = interfaceC10135p;
        this.f209r = c10132m;
        this.f207p = c2967i;
        this.f208q = c0047p;
        this.f210s = c0074i0;
        this.f211t = c0723e;
        this.f212u = str;
        this.f213v = i8;
        this.f214w = c4711s;
        this.f216y = executorC1060a != null ? new C0734p(executorC1060a) : new C0734p("ProgressiveMediaPeriod");
        this.f217z = c6062z;
        this.f215x = j8;
        this.f176A = new C5625h();
        this.f177B = new RunnableC0055Y(this, 1);
        this.f178C = new RunnableC0055Y(this, 2);
        this.f179D = AbstractC5617G.m9308n(null);
        this.f183H = new C0062c0[0];
        this.f182G = new C0086o0[0];
        this.f199X = -9223372036854775807L;
        this.f192Q = 1;
    }

    /* renamed from: A */
    public final void m232A(int i8) {
        m241c();
        C0064d0 c0064d0 = this.f188M;
        boolean[] zArr = (boolean[]) c0064d0.f166q;
        if (zArr[i8]) {
            return;
        }
        C4711s c4711s = ((C0031B0) c0064d0.f163n).m43a(i8).f18452d[0];
        this.f208q.m110h(AbstractC4668T.m7734i(c4711s.f18564n), c4711s, 0, null, this.f198W);
        zArr[i8] = true;
    }

    @Override // p072I2.InterfaceC1745q
    /* renamed from: B */
    public final InterfaceC1724I mo233B(int i8, int i9) {
        return m235D(new C0062c0(i8, false));
    }

    /* renamed from: C */
    public final void m234C(int i8) {
        m241c();
        if (this.f200Y) {
            if ((!this.f186K || ((boolean[]) this.f188M.f164o)[i8]) && !this.f182G[i8].m316x(false)) {
                this.f199X = 0L;
                this.f200Y = false;
                this.f194S = true;
                this.f198W = 0L;
                this.f201Z = 0;
                for (C0086o0 c0086o0 : this.f182G) {
                    c0086o0.m288E(false);
                }
                InterfaceC0036E interfaceC0036E = this.f180E;
                interfaceC0036E.getClass();
                interfaceC0036E.mo161v(this);
            }
        }
    }

    /* renamed from: D */
    public final InterfaceC1724I m235D(C0062c0 c0062c0) {
        int length = this.f182G.length;
        for (int i8 = 0; i8 < length; i8++) {
            if (c0062c0.equals(this.f183H[i8])) {
                return this.f182G[i8];
            }
        }
        if (this.f184I) {
            AbstractC5622e.m9364k("ProgressiveMediaPeriod", "Extractor added new track (id=" + c0062c0.f157a + ") after finishing tracks.");
            return new C1742n();
        }
        C10132m c10132m = this.f209r;
        InterfaceC10135p interfaceC10135p = this.f206o;
        interfaceC10135p.getClass();
        C0086o0 c0086o0 = new C0086o0(this.f211t, interfaceC10135p, c10132m);
        c0086o0.f307f = this;
        int i9 = length + 1;
        C0062c0[] c0062c0Arr = (C0062c0[]) Arrays.copyOf(this.f183H, i9);
        c0062c0Arr[length] = c0062c0;
        String str = AbstractC5617G.f22445a;
        this.f183H = c0062c0Arr;
        C0086o0[] c0086o0Arr = (C0086o0[]) Arrays.copyOf(this.f182G, i9);
        c0086o0Arr[length] = c0086o0;
        this.f182G = c0086o0Arr;
        return c0086o0;
    }

    /* renamed from: E */
    public final void m236E(InterfaceC1718C interfaceC1718C) {
        this.f189N = this.f181F == null ? interfaceC1718C : new C1748t(-9223372036854775807L);
        this.f190O = interfaceC1718C.mo163l();
        boolean z8 = !this.f197V && interfaceC1718C.mo163l() == -9223372036854775807L;
        this.f191P = z8;
        this.f192Q = z8 ? 7 : 1;
        if (this.f185J) {
            this.f210s.m264z(this.f190O, interfaceC1718C, z8);
        } else {
            m251z();
        }
    }

    /* renamed from: F */
    public final void m237F() {
        C0058a0 c0058a0 = new C0058a0(this, this.f204m, this.f205n, this.f217z, this, this.f176A);
        if (this.f185J) {
            AbstractC3489c.m6426F(m249x());
            long j8 = this.f190O;
            if (j8 != -9223372036854775807L && this.f199X > j8) {
                this.f202a0 = true;
                this.f199X = -9223372036854775807L;
                return;
            }
            InterfaceC1718C interfaceC1718C = this.f189N;
            interfaceC1718C.getClass();
            long j9 = interfaceC1718C.mo3764j(this.f199X).f6112a.f6116b;
            long j10 = this.f199X;
            c0058a0.f146r.f6238a = j9;
            c0058a0.f149u = j10;
            c0058a0.f148t = true;
            c0058a0.f152x = false;
            for (C0086o0 c0086o0 : this.f182G) {
                c0086o0.f321t = this.f199X;
            }
            this.f199X = -9223372036854775807L;
        }
        this.f201Z = m242e();
        this.f216y.m1599f(c0058a0, this, this.f207p.m5261z(this.f192Q));
    }

    /* renamed from: G */
    public final boolean m238G() {
        return this.f194S || m249x();
    }

    @Override // p072I2.InterfaceC1745q
    /* renamed from: K */
    public final void mo239K(InterfaceC1718C interfaceC1718C) {
        this.f179D.post(new RunnableC0045N(this, 1, interfaceC1718C));
    }

    @Override // p037E2.InterfaceC0731m
    /* renamed from: a */
    public final void mo240a() {
        for (C0086o0 c0086o0 : this.f182G) {
            c0086o0.m287D();
        }
        C6062z c6062z = this.f217z;
        InterfaceC1743o interfaceC1743o = (InterfaceC1743o) c6062z.f24122o;
        if (interfaceC1743o != null) {
            interfaceC1743o.mo327a();
            c6062z.f24122o = null;
        }
        c6062z.f24123p = null;
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: b */
    public final long mo69b(long j8, C7398A0 c7398a0) {
        m241c();
        if (!this.f189N.mo3763g()) {
            return 0L;
        }
        C1717B mo3764j = this.f189N.mo3764j(j8);
        return c7398a0.m12776a(j8, mo3764j.f6112a.f6115a, mo3764j.f6113b.f6115a);
    }

    /* renamed from: c */
    public final void m241c() {
        AbstractC3489c.m6426F(this.f185J);
        this.f188M.getClass();
        this.f189N.getClass();
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: d */
    public final void mo70d(InterfaceC0036E interfaceC0036E, long j8) {
        this.f180E = interfaceC0036E;
        C4711s c4711s = this.f214w;
        if (c4711s == null) {
            this.f176A.m9377g();
            m237F();
        } else {
            mo233B(0, 3).mo298f(c4711s);
            m236E(new C1754z(-9223372036854775807L, new long[]{0}, new long[]{0}));
            mo243i();
            this.f199X = j8;
        }
    }

    /* renamed from: e */
    public final int m242e() {
        int i8 = 0;
        for (C0086o0 c0086o0 : this.f182G) {
            i8 += c0086o0.f318q + c0086o0.f317p;
        }
        return i8;
    }

    @Override // p003A2.InterfaceC0092r0
    /* renamed from: f */
    public final boolean mo156f() {
        return this.f216y.m1597d() && this.f176A.m9376f();
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: g */
    public final long mo71g(InterfaceC0583x[] interfaceC0583xArr, boolean[] zArr, InterfaceC0088p0[] interfaceC0088p0Arr, boolean[] zArr2, long j8) {
        InterfaceC0583x interfaceC0583x;
        m241c();
        C0064d0 c0064d0 = this.f188M;
        C0031B0 c0031b0 = (C0031B0) c0064d0.f163n;
        boolean[] zArr3 = (boolean[]) c0064d0.f165p;
        int i8 = this.f196U;
        int i9 = 0;
        for (int i10 = 0; i10 < interfaceC0583xArr.length; i10++) {
            InterfaceC0088p0 interfaceC0088p0 = interfaceC0088p0Arr[i10];
            if (interfaceC0088p0 != null && (interfaceC0583xArr[i10] == null || !zArr[i10])) {
                int i11 = ((C0060b0) interfaceC0088p0).f154m;
                AbstractC3489c.m6426F(zArr3[i11]);
                this.f196U--;
                zArr3[i11] = false;
                interfaceC0088p0Arr[i10] = null;
            }
        }
        boolean z8 = !this.f193R ? j8 == 0 || this.f187L : i8 != 0;
        for (int i12 = 0; i12 < interfaceC0583xArr.length; i12++) {
            if (interfaceC0088p0Arr[i12] == null && (interfaceC0583x = interfaceC0583xArr[i12]) != null) {
                AbstractC3489c.m6426F(interfaceC0583x.length() == 1);
                AbstractC3489c.m6426F(interfaceC0583x.mo140g(0) == 0);
                int m44b = c0031b0.m44b(interfaceC0583x.mo145l());
                AbstractC3489c.m6426F(!zArr3[m44b]);
                this.f196U++;
                zArr3[m44b] = true;
                this.f195T = interfaceC0583x.mo146m().f18570t | this.f195T;
                interfaceC0088p0Arr[i12] = new C0060b0(this, m44b);
                zArr2[i12] = true;
                if (!z8) {
                    C0086o0 c0086o0 = this.f182G[m44b];
                    z8 = (c0086o0.m312t() == 0 || c0086o0.m291H(j8, true)) ? false : true;
                }
            }
        }
        if (this.f196U == 0) {
            this.f200Y = false;
            this.f194S = false;
            this.f195T = false;
            C0734p c0734p = this.f216y;
            if (c0734p.m1597d()) {
                C0086o0[] c0086o0Arr = this.f182G;
                int length = c0086o0Arr.length;
                while (i9 < length) {
                    c0086o0Arr[i9].m303k();
                    i9++;
                }
                c0734p.m1594a();
            } else {
                this.f202a0 = false;
                for (C0086o0 c0086o02 : this.f182G) {
                    c0086o02.m288E(false);
                }
            }
        } else if (z8) {
            j8 = mo77t(j8);
            while (i9 < interfaceC0088p0Arr.length) {
                if (interfaceC0088p0Arr[i9] != null) {
                    zArr2[i9] = true;
                }
                i9++;
            }
        }
        this.f193R = true;
        return j8;
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: h */
    public final List mo72h(ArrayList arrayList) {
        return Collections.EMPTY_LIST;
    }

    @Override // p072I2.InterfaceC1745q
    /* renamed from: i */
    public final void mo243i() {
        this.f184I = true;
        this.f179D.post(this.f177B);
    }

    @Override // p003A2.InterfaceC0092r0
    /* renamed from: j */
    public final boolean mo157j(C7415Q c7415q) {
        if (this.f202a0) {
            return false;
        }
        C0734p c0734p = this.f216y;
        if (c0734p.m1595b() || this.f200Y) {
            return false;
        }
        if ((this.f185J || this.f214w != null) && this.f196U == 0) {
            return false;
        }
        boolean m9377g = this.f176A.m9377g();
        if (c0734p.m1597d()) {
            return m9377g;
        }
        m237F();
        return true;
    }

    @Override // p037E2.InterfaceC0728j
    /* renamed from: k */
    public final C0727i mo244k(InterfaceC0730l interfaceC0730l, long j8, long j9, IOException iOException, int i8) {
        C0727i c0727i;
        InterfaceC1718C interfaceC1718C;
        C0058a0 c0058a0 = (C0058a0) interfaceC0730l;
        C5872G c5872g = c0058a0.f142n;
        C0105y c0105y = new C0105y(c5872g.f23125o, j9, c5872g.f23124n);
        AbstractC5617G.m9307m0(c0058a0.f149u);
        AbstractC5617G.m9307m0(this.f190O);
        long mo5258C = this.f207p.mo5258C(new C0047P(c0105y, iOException, i8, 3));
        if (mo5258C == -9223372036854775807L) {
            c0727i = C0734p.f2568r;
        } else {
            int m242e = m242e();
            int i9 = m242e > this.f201Z ? 1 : 0;
            if (this.f197V || !((interfaceC1718C = this.f189N) == null || interfaceC1718C.mo163l() == -9223372036854775807L)) {
                this.f201Z = m242e;
            } else if (!this.f185J || m238G()) {
                this.f194S = this.f185J;
                this.f198W = 0L;
                this.f201Z = 0;
                for (C0086o0 c0086o0 : this.f182G) {
                    c0086o0.m288E(false);
                }
                c0058a0.f146r.f6238a = 0L;
                c0058a0.f149u = 0L;
                c0058a0.f148t = true;
                c0058a0.f152x = false;
            } else {
                this.f200Y = true;
                c0727i = C0734p.f2567q;
            }
            c0727i = new C0727i(i9, mo5258C, false);
        }
        C0727i c0727i2 = c0727i;
        this.f208q.m121s(c0105y, 1, -1, null, 0, null, c0058a0.f149u, this.f190O, iOException, !c0727i2.m1591a());
        return c0727i2;
    }

    @Override // p003A2.InterfaceC0092r0
    /* renamed from: l */
    public final long mo158l() {
        return mo159p();
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: m */
    public final long mo73m() {
        if (this.f195T) {
            this.f195T = false;
            return this.f198W;
        }
        if (!this.f194S) {
            return -9223372036854775807L;
        }
        if (!this.f202a0 && m242e() <= this.f201Z) {
            return -9223372036854775807L;
        }
        this.f194S = false;
        return this.f198W;
    }

    @Override // p037E2.InterfaceC0728j
    /* renamed from: n */
    public final void mo245n(InterfaceC0730l interfaceC0730l, long j8, long j9) {
        C0058a0 c0058a0 = (C0058a0) interfaceC0730l;
        if (this.f190O == -9223372036854775807L && this.f189N != null) {
            long m247v = m247v(true);
            long j10 = m247v == Long.MIN_VALUE ? 0L : m247v + 10000;
            this.f190O = j10;
            this.f210s.m264z(j10, this.f189N, this.f191P);
        }
        C5872G c5872g = c0058a0.f142n;
        C0105y c0105y = new C0105y(c5872g.f23125o, j9, c5872g.f23124n);
        this.f207p.getClass();
        this.f208q.m120r(c0105y, 1, -1, null, 0, null, c0058a0.f149u, this.f190O);
        this.f202a0 = true;
        InterfaceC0036E interfaceC0036E = this.f180E;
        interfaceC0036E.getClass();
        interfaceC0036E.mo161v(this);
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: o */
    public final C0031B0 mo74o() {
        m241c();
        return (C0031B0) this.f188M.f163n;
    }

    @Override // p003A2.InterfaceC0092r0
    /* renamed from: p */
    public final long mo159p() {
        long j8;
        boolean z8;
        m241c();
        if (this.f202a0 || this.f196U == 0) {
            return Long.MIN_VALUE;
        }
        if (m249x()) {
            return this.f199X;
        }
        if (this.f186K) {
            int length = this.f182G.length;
            j8 = Long.MAX_VALUE;
            for (int i8 = 0; i8 < length; i8++) {
                C0064d0 c0064d0 = this.f188M;
                if (((boolean[]) c0064d0.f164o)[i8] && ((boolean[]) c0064d0.f165p)[i8]) {
                    C0086o0 c0086o0 = this.f182G[i8];
                    synchronized (c0086o0) {
                        z8 = c0086o0.f324w;
                    }
                    if (!z8) {
                        j8 = Math.min(j8, this.f182G[i8].m309q());
                    }
                }
            }
        } else {
            j8 = Long.MAX_VALUE;
        }
        if (j8 == Long.MAX_VALUE) {
            j8 = m247v(false);
        }
        return j8 == Long.MIN_VALUE ? this.f198W : j8;
    }

    @Override // p037E2.InterfaceC0728j
    /* renamed from: q */
    public final void mo246q(InterfaceC0730l interfaceC0730l, long j8, long j9, int i8) {
        C0058a0 c0058a0 = (C0058a0) interfaceC0730l;
        C5872G c5872g = c0058a0.f142n;
        this.f208q.m124v(i8 == 0 ? new C0105y(c0058a0.f150v) : new C0105y(c5872g.f23125o, j9, c5872g.f23124n), 1, -1, null, 0, null, c0058a0.f149u, this.f190O, i8);
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: r */
    public final void mo75r() {
        int m5261z = this.f207p.m5261z(this.f192Q);
        C0734p c0734p = this.f216y;
        IOException iOException = c0734p.f2571o;
        if (iOException != null) {
            throw iOException;
        }
        HandlerC0729k handlerC0729k = c0734p.f2570n;
        if (handlerC0729k != null) {
            if (m5261z == Integer.MIN_VALUE) {
                m5261z = handlerC0729k.f2554m;
            }
            IOException iOException2 = handlerC0729k.f2558q;
            if (iOException2 != null && handlerC0729k.f2559r > m5261z) {
                throw iOException2;
            }
        }
        if (this.f202a0 && !this.f185J) {
            throw C4670V.m7743a(null, "Loading finished before preparation is complete.");
        }
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: s */
    public final void mo76s(long j8, boolean z8) {
        if (this.f187L) {
            return;
        }
        m241c();
        if (m249x()) {
            return;
        }
        boolean[] zArr = (boolean[]) this.f188M.f165p;
        int length = this.f182G.length;
        for (int i8 = 0; i8 < length; i8++) {
            this.f182G[i8].m302j(j8, z8, zArr[i8]);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0070, code lost:
    
        if (r4 != false) goto L49;
     */
    @Override // p003A2.InterfaceC0037F
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long mo77t(long j8) {
        m241c();
        boolean[] zArr = (boolean[]) this.f188M.f164o;
        if (!this.f189N.mo3763g()) {
            j8 = 0;
        }
        this.f194S = false;
        boolean z8 = true;
        boolean z9 = this.f198W == j8;
        this.f198W = j8;
        if (m249x()) {
            this.f199X = j8;
            return j8;
        }
        int i8 = this.f192Q;
        C0734p c0734p = this.f216y;
        if (i8 != 7 && (this.f202a0 || c0734p.m1597d())) {
            int length = this.f182G.length;
            for (int i9 = 0; i9 < length; i9++) {
                C0086o0 c0086o0 = this.f182G[i9];
                if (c0086o0.m312t() != 0 || !z9) {
                    if (!(this.f187L ? c0086o0.m290G(c0086o0.f318q) : c0086o0.m291H(j8, this.f202a0)) && (zArr[i9] || !this.f186K)) {
                        z8 = false;
                        break;
                    }
                }
            }
        }
        this.f200Y = false;
        this.f199X = j8;
        this.f202a0 = false;
        this.f195T = false;
        if (c0734p.m1597d()) {
            for (C0086o0 c0086o02 : this.f182G) {
                c0086o02.m303k();
            }
            c0734p.m1594a();
            return j8;
        }
        c0734p.f2571o = null;
        for (C0086o0 c0086o03 : this.f182G) {
            c0086o03.m288E(false);
        }
        return j8;
    }

    /* renamed from: v */
    public final long m247v(boolean z8) {
        int i8;
        long j8 = Long.MIN_VALUE;
        while (i8 < this.f182G.length) {
            if (!z8) {
                C0064d0 c0064d0 = this.f188M;
                c0064d0.getClass();
                i8 = ((boolean[]) c0064d0.f165p)[i8] ? 0 : i8 + 1;
            }
            j8 = Math.max(j8, this.f182G[i8].m309q());
        }
        return j8;
    }

    @Override // p003A2.InterfaceC0084n0
    /* renamed from: w */
    public final void mo248w() {
        this.f179D.post(this.f177B);
    }

    /* renamed from: x */
    public final boolean m249x() {
        return this.f199X != -9223372036854775807L;
    }

    @Override // p037E2.InterfaceC0728j
    /* renamed from: y */
    public final void mo250y(InterfaceC0730l interfaceC0730l, long j8, long j9, boolean z8) {
        C0058a0 c0058a0 = (C0058a0) interfaceC0730l;
        C5872G c5872g = c0058a0.f142n;
        C0105y c0105y = new C0105y(c5872g.f23125o, j9, c5872g.f23124n);
        this.f207p.getClass();
        this.f208q.m116n(c0105y, 1, -1, null, 0, null, c0058a0.f149u, this.f190O);
        if (z8) {
            return;
        }
        for (C0086o0 c0086o0 : this.f182G) {
            c0086o0.m288E(false);
        }
        if (this.f196U > 0) {
            InterfaceC0036E interfaceC0036E = this.f180E;
            interfaceC0036E.getClass();
            interfaceC0036E.mo161v(this);
        }
    }

    /* renamed from: z */
    public final void m251z() {
        long j8;
        int i8;
        if (this.f203b0 || this.f185J || !this.f184I || this.f189N == null) {
            return;
        }
        for (C0086o0 c0086o0 : this.f182G) {
            if (c0086o0.m315w() == null) {
                return;
            }
        }
        this.f176A.m9375e();
        int length = this.f182G.length;
        C4708q0[] c4708q0Arr = new C4708q0[length];
        boolean[] zArr = new boolean[length];
        int i9 = 0;
        while (true) {
            j8 = this.f215x;
            if (i9 >= length) {
                break;
            }
            C4711s m315w = this.f182G[i9].m315w();
            m315w.getClass();
            String str = m315w.f18564n;
            boolean m7737l = AbstractC4668T.m7737l(str);
            boolean z8 = m7737l || AbstractC4668T.m7741p(str);
            zArr[i9] = z8;
            this.f186K = z8 | this.f186K;
            this.f187L = j8 != -9223372036854775807L && length == 1 && AbstractC4668T.m7739n(str);
            C4893b c4893b = this.f181F;
            if (c4893b != null) {
                if (m7737l || this.f183H[i9].f158b) {
                    C4667S c4667s = m315w.f18562l;
                    C4667S c4667s2 = c4667s == null ? new C4667S(c4893b) : c4667s.m7724a(c4893b);
                    C4709r m7810a = m315w.m7810a();
                    m7810a.f18478k = c4667s2;
                    m315w = new C4711s(m7810a);
                }
                if (m7737l && m315w.f18558h == -1 && m315w.f18559i == -1 && (i8 = c4893b.f19572a) != -1) {
                    C4709r m7810a2 = m315w.m7810a();
                    m7810a2.f18475h = i8;
                    m315w = new C4711s(m7810a2);
                }
            }
            int mo8963F = this.f206o.mo8963F(m315w);
            C4709r m7810a3 = m315w.m7810a();
            m7810a3.f18467N = mo8963F;
            C4711s c4711s = new C4711s(m7810a3);
            c4708q0Arr[i9] = new C4708q0(Integer.toString(i9), c4711s);
            this.f195T = c4711s.f18570t | this.f195T;
            i9++;
        }
        this.f188M = new C0064d0(new C0031B0(c4708q0Arr), zArr);
        if (this.f187L && this.f190O == -9223372036854775807L) {
            this.f190O = j8;
            this.f189N = new C0056Z(this, this.f189N);
        }
        this.f210s.m264z(this.f190O, this.f189N, this.f191P);
        this.f185J = true;
        InterfaceC0036E interfaceC0036E = this.f180E;
        interfaceC0036E.getClass();
        interfaceC0036E.mo68k(this);
    }

    @Override // p003A2.InterfaceC0092r0
    /* renamed from: u */
    public final void mo160u(long j8) {
    }
}
