package p288h2;

import java.util.Collections;
import java.util.List;
import p003A2.C0039H;
import p129P.AbstractC3489c;
import p172U1.C4711s;
import p304j$.util.Objects;

/* renamed from: h2.p */
/* loaded from: classes3.dex */
public final class C7555p {

    /* renamed from: A */
    public long f31140A;

    /* renamed from: B */
    public long f31141B;

    /* renamed from: C */
    public long f31142C;

    /* renamed from: D */
    public long f31143D;

    /* renamed from: E */
    public int f31144E;

    /* renamed from: F */
    public int f31145F;

    /* renamed from: G */
    public int f31146G;

    /* renamed from: H */
    public long f31147H;

    /* renamed from: I */
    public boolean f31148I;

    /* renamed from: J */
    public boolean f31149J;

    /* renamed from: K */
    public boolean f31150K;

    /* renamed from: L */
    public boolean f31151L;

    /* renamed from: M */
    public boolean f31152M;

    /* renamed from: N */
    public long f31153N;

    /* renamed from: O */
    public C4711s f31154O;

    /* renamed from: P */
    public C4711s f31155P;

    /* renamed from: Q */
    public long f31156Q;

    /* renamed from: R */
    public long f31157R;

    /* renamed from: S */
    public float f31158S;

    /* renamed from: a */
    public final long[] f31159a = new long[16];

    /* renamed from: b */
    public final List f31160b;

    /* renamed from: c */
    public final List f31161c;

    /* renamed from: d */
    public final List f31162d;

    /* renamed from: e */
    public final List f31163e;

    /* renamed from: f */
    public final List f31164f;

    /* renamed from: g */
    public final List f31165g;

    /* renamed from: h */
    public final boolean f31166h;

    /* renamed from: i */
    public long f31167i;

    /* renamed from: j */
    public boolean f31168j;

    /* renamed from: k */
    public boolean f31169k;

    /* renamed from: l */
    public boolean f31170l;

    /* renamed from: m */
    public int f31171m;

    /* renamed from: n */
    public int f31172n;

    /* renamed from: o */
    public int f31173o;

    /* renamed from: p */
    public int f31174p;

    /* renamed from: q */
    public long f31175q;

    /* renamed from: r */
    public int f31176r;

    /* renamed from: s */
    public long f31177s;

    /* renamed from: t */
    public long f31178t;

    /* renamed from: u */
    public long f31179u;

    /* renamed from: v */
    public long f31180v;

    /* renamed from: w */
    public long f31181w;

    /* renamed from: x */
    public long f31182x;

    /* renamed from: y */
    public long f31183y;

    /* renamed from: z */
    public long f31184z;

    public C7555p(C7540a c7540a) {
        List list = Collections.EMPTY_LIST;
        this.f31160b = list;
        this.f31161c = list;
        this.f31162d = list;
        this.f31163e = list;
        this.f31164f = list;
        this.f31165g = list;
        boolean z8 = false;
        this.f31146G = 0;
        this.f31147H = c7540a.f31029a;
        this.f31167i = -9223372036854775807L;
        this.f31175q = -9223372036854775807L;
        C0039H c0039h = c7540a.f31032d;
        if (c0039h != null && c0039h.m85b()) {
            z8 = true;
        }
        this.f31166h = z8;
        this.f31178t = -1L;
        this.f31177s = -1L;
        this.f31176r = -1;
        this.f31158S = 1.0f;
    }

    /* renamed from: a */
    public static boolean m13157a(int i8) {
        return i8 == 6 || i8 == 7 || i8 == 10;
    }

    /* renamed from: b */
    public final void m13158b(long j8) {
        C4711s c4711s;
        int i8;
        if (this.f31146G == 3 && (c4711s = this.f31155P) != null && (i8 = c4711s.f18560j) != -1) {
            long j9 = (long) ((j8 - this.f31157R) * this.f31158S);
            this.f31183y += j9;
            this.f31184z = (j9 * i8) + this.f31184z;
        }
        this.f31157R = j8;
    }

    /* renamed from: c */
    public final void m13159c(long j8) {
        C4711s c4711s;
        if (this.f31146G == 3 && (c4711s = this.f31154O) != null) {
            long j9 = (long) ((j8 - this.f31156Q) * this.f31158S);
            int i8 = c4711s.f18572v;
            if (i8 != -1) {
                this.f31179u += j9;
                this.f31180v = (i8 * j9) + this.f31180v;
            }
            int i9 = c4711s.f18560j;
            if (i9 != -1) {
                this.f31181w += j9;
                this.f31182x = (j9 * i9) + this.f31182x;
            }
        }
        this.f31156Q = j8;
    }

    /* renamed from: d */
    public final void m13160d(C7540a c7540a, C4711s c4711s) {
        int i8;
        if (Objects.equals(this.f31155P, c4711s)) {
            return;
        }
        m13158b(c7540a.f31029a);
        if (c4711s != null && this.f31178t == -1 && (i8 = c4711s.f18560j) != -1) {
            this.f31178t = i8;
        }
        this.f31155P = c4711s;
    }

    /* renamed from: e */
    public final void m13161e(C7540a c7540a, C4711s c4711s) {
        int i8;
        int i9;
        if (Objects.equals(this.f31154O, c4711s)) {
            return;
        }
        m13159c(c7540a.f31029a);
        if (c4711s != null) {
            if (this.f31176r == -1 && (i9 = c4711s.f18572v) != -1) {
                this.f31176r = i9;
            }
            if (this.f31177s == -1 && (i8 = c4711s.f18560j) != -1) {
                this.f31177s = i8;
            }
        }
        this.f31154O = c4711s;
    }

    /* renamed from: f */
    public final void m13162f(int i8, C7540a c7540a) {
        AbstractC3489c.m6489z(c7540a.f31029a >= this.f31147H);
        long j8 = this.f31147H;
        long j9 = c7540a.f31029a;
        int i9 = this.f31146G;
        long[] jArr = this.f31159a;
        jArr[i9] = jArr[i9] + (j9 - j8);
        if (this.f31167i == -9223372036854775807L) {
            this.f31167i = j9;
        }
        this.f31170l |= ((i9 != 1 && i9 != 2 && i9 != 14) || i8 == 1 || i8 == 2 || i8 == 14 || i8 == 3 || i8 == 4 || i8 == 9 || i8 == 11) ? false : true;
        this.f31168j |= i8 == 3 || i8 == 4 || i8 == 9;
        this.f31169k |= i8 == 11;
        if (i9 != 4 && i9 != 7 && (i8 == 4 || i8 == 7)) {
            this.f31171m++;
        }
        if (i8 == 5) {
            this.f31173o++;
        }
        if (!m13157a(i9) && m13157a(i8)) {
            this.f31174p++;
            this.f31153N = j9;
        }
        if (m13157a(this.f31146G) && this.f31146G != 7 && i8 == 7) {
            this.f31172n++;
        }
        if (m13157a(this.f31146G)) {
            long j10 = j9 - this.f31153N;
            long j11 = this.f31175q;
            if (j11 == -9223372036854775807L || j10 > j11) {
                this.f31175q = j10;
            }
        }
        this.f31146G = i8;
        this.f31147H = j9;
    }
}
