package p172U1;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import p070I0.C1557L0;
import p129P.AbstractC3489c;
import p301i6.C8354n0;
import p304j$.util.Objects;

/* renamed from: U1.o0 */
/* loaded from: classes3.dex */
public final class C4704o0 {

    /* renamed from: A */
    public static final String f18410A;

    /* renamed from: B */
    public static final String f18411B;

    /* renamed from: C */
    public static final String f18412C;

    /* renamed from: D */
    public static final String f18413D;

    /* renamed from: E */
    public static final String f18414E;

    /* renamed from: F */
    public static final String f18415F;

    /* renamed from: q */
    public static final Object f18416q = new Object();

    /* renamed from: r */
    public static final Object f18417r = new Object();

    /* renamed from: s */
    public static final C4662M f18418s;

    /* renamed from: t */
    public static final String f18419t;

    /* renamed from: u */
    public static final String f18420u;

    /* renamed from: v */
    public static final String f18421v;

    /* renamed from: w */
    public static final String f18422w;

    /* renamed from: x */
    public static final String f18423x;

    /* renamed from: y */
    public static final String f18424y;

    /* renamed from: z */
    public static final String f18425z;

    /* renamed from: b */
    public Object f18427b;

    /* renamed from: d */
    public Object f18429d;

    /* renamed from: e */
    public long f18430e;

    /* renamed from: f */
    public long f18431f;

    /* renamed from: g */
    public long f18432g;

    /* renamed from: h */
    public boolean f18433h;

    /* renamed from: i */
    public boolean f18434i;

    /* renamed from: j */
    public C4654G f18435j;

    /* renamed from: k */
    public boolean f18436k;

    /* renamed from: l */
    public long f18437l;

    /* renamed from: m */
    public long f18438m;

    /* renamed from: n */
    public int f18439n;

    /* renamed from: o */
    public int f18440o;

    /* renamed from: p */
    public long f18441p;

    /* renamed from: a */
    public Object f18426a = f18416q;

    /* renamed from: c */
    public C4662M f18428c = f18418s;

    static {
        C4656H c4656h;
        C4644B c4644b = new C4644B();
        C1557L0 c1557l0 = new C1557L0();
        List list = Collections.EMPTY_LIST;
        C8354n0 c8354n0 = C8354n0.f35980q;
        C4652F c4652f = new C4652F();
        C4658I c4658i = C4658I.f18085d;
        Uri uri = Uri.EMPTY;
        AbstractC3489c.m6426F(((Uri) c1557l0.f5498e) == null || ((UUID) c1557l0.f5497d) != null);
        C4650E c4650e = null;
        if (uri != null) {
            if (((UUID) c1557l0.f5497d) != null) {
                c4650e = new C4650E(c1557l0);
            }
            c4656h = new C4656H(uri, null, c4650e, null, list, null, c8354n0, -9223372036854775807L);
        } else {
            c4656h = null;
        }
        f18418s = new C4662M("androidx.media3.common.Timeline", new C4648D(c4644b), c4656h, new C4654G(c4652f), C4665P.f18163K, c4658i);
        f18419t = Integer.toString(1, 36);
        f18420u = Integer.toString(2, 36);
        f18421v = Integer.toString(3, 36);
        f18422w = Integer.toString(4, 36);
        f18423x = Integer.toString(5, 36);
        f18424y = Integer.toString(6, 36);
        f18425z = Integer.toString(7, 36);
        f18410A = Integer.toString(8, 36);
        f18411B = Integer.toString(9, 36);
        f18412C = Integer.toString(10, 36);
        f18413D = Integer.toString(11, 36);
        f18414E = Integer.toString(12, 36);
        f18415F = Integer.toString(13, 36);
    }

    /* renamed from: a */
    public final boolean m7790a() {
        return this.f18435j != null;
    }

    /* renamed from: b */
    public final void m7791b(Object obj, C4662M c4662m, Object obj2, long j8, long j9, long j10, boolean z8, boolean z9, C4654G c4654g, long j11, long j12, int i8, int i9, long j13) {
        this.f18426a = obj;
        this.f18428c = c4662m != null ? c4662m : f18418s;
        if (c4662m != null) {
            C4656H c4656h = c4662m.f18121b;
        }
        this.f18427b = null;
        this.f18429d = obj2;
        this.f18430e = j8;
        this.f18431f = j9;
        this.f18432g = j10;
        this.f18433h = z8;
        this.f18434i = z9;
        this.f18435j = c4654g;
        this.f18437l = j11;
        this.f18438m = j12;
        this.f18439n = i8;
        this.f18440o = i9;
        this.f18441p = j13;
        this.f18436k = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C4704o0.class.equals(obj.getClass())) {
            C4704o0 c4704o0 = (C4704o0) obj;
            if (Objects.equals(this.f18426a, c4704o0.f18426a) && Objects.equals(this.f18428c, c4704o0.f18428c) && Objects.equals(this.f18429d, c4704o0.f18429d) && Objects.equals(this.f18435j, c4704o0.f18435j) && this.f18430e == c4704o0.f18430e && this.f18431f == c4704o0.f18431f && this.f18432g == c4704o0.f18432g && this.f18433h == c4704o0.f18433h && this.f18434i == c4704o0.f18434i && this.f18436k == c4704o0.f18436k && this.f18437l == c4704o0.f18437l && this.f18438m == c4704o0.f18438m && this.f18439n == c4704o0.f18439n && this.f18440o == c4704o0.f18440o && this.f18441p == c4704o0.f18441p) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (this.f18428c.hashCode() + ((this.f18426a.hashCode() + 217) * 31)) * 31;
        Object obj = this.f18429d;
        int hashCode2 = (hashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        C4654G c4654g = this.f18435j;
        int hashCode3 = (hashCode2 + (c4654g != null ? c4654g.hashCode() : 0)) * 31;
        long j8 = this.f18430e;
        int i8 = (hashCode3 + ((int) (j8 ^ (j8 >>> 32)))) * 31;
        long j9 = this.f18431f;
        int i9 = (i8 + ((int) (j9 ^ (j9 >>> 32)))) * 31;
        long j10 = this.f18432g;
        int i10 = (((((((i9 + ((int) (j10 ^ (j10 >>> 32)))) * 31) + (this.f18433h ? 1 : 0)) * 31) + (this.f18434i ? 1 : 0)) * 31) + (this.f18436k ? 1 : 0)) * 31;
        long j11 = this.f18437l;
        int i11 = (i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31;
        long j12 = this.f18438m;
        int i12 = (((((i11 + ((int) (j12 ^ (j12 >>> 32)))) * 31) + this.f18439n) * 31) + this.f18440o) * 31;
        long j13 = this.f18441p;
        return i12 + ((int) (j13 ^ (j13 >>> 32)));
    }
}
