package p003A2;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import p070I0.C1557L0;
import p129P.AbstractC3489c;
import p172U1.AbstractC4706p0;
import p172U1.C4644B;
import p172U1.C4648D;
import p172U1.C4650E;
import p172U1.C4652F;
import p172U1.C4654G;
import p172U1.C4656H;
import p172U1.C4658I;
import p172U1.C4662M;
import p172U1.C4665P;
import p172U1.C4700m0;
import p172U1.C4704o0;
import p301i6.C8354n0;

/* renamed from: A2.t0 */
/* loaded from: classes3.dex */
public final class C0096t0 extends AbstractC4706p0 {

    /* renamed from: q */
    public static final Object f348q = new Object();

    /* renamed from: e */
    public final long f349e;

    /* renamed from: f */
    public final long f350f;

    /* renamed from: g */
    public final long f351g;

    /* renamed from: h */
    public final long f352h;

    /* renamed from: i */
    public final long f353i;

    /* renamed from: j */
    public final long f354j;

    /* renamed from: k */
    public final boolean f355k;

    /* renamed from: l */
    public final boolean f356l;

    /* renamed from: m */
    public final boolean f357m;

    /* renamed from: n */
    public final Object f358n;

    /* renamed from: o */
    public final C4662M f359o;

    /* renamed from: p */
    public final C4654G f360p;

    static {
        C4644B c4644b = new C4644B();
        C1557L0 c1557l0 = new C1557L0();
        List list = Collections.EMPTY_LIST;
        C8354n0 c8354n0 = C8354n0.f35980q;
        C4652F c4652f = new C4652F();
        C4658I c4658i = C4658I.f18085d;
        Uri uri = Uri.EMPTY;
        AbstractC3489c.m6426F(((Uri) c1557l0.f5498e) == null || ((UUID) c1557l0.f5497d) != null);
        if (uri != null) {
            new C4656H(uri, null, ((UUID) c1557l0.f5497d) != null ? new C4650E(c1557l0) : null, null, list, null, c8354n0, -9223372036854775807L);
        }
        new C4648D(c4644b);
        new C4654G(c4652f);
        C4665P c4665p = C4665P.f18163K;
    }

    public C0096t0(long j8, boolean z8, boolean z9, C4662M c4662m) {
        this(j8, j8, 0L, 0L, z8, false, z9, null, c4662m);
    }

    @Override // p172U1.AbstractC4706p0
    /* renamed from: b */
    public final int mo37b(Object obj) {
        return f348q.equals(obj) ? 0 : -1;
    }

    @Override // p172U1.AbstractC4706p0
    /* renamed from: f */
    public final C4700m0 mo38f(int i8, C4700m0 c4700m0, boolean z8) {
        AbstractC3489c.m6422B(i8, 1);
        c4700m0.m7787i(null, z8 ? f348q : null, 0, this.f351g, -this.f353i);
        return c4700m0;
    }

    @Override // p172U1.AbstractC4706p0
    /* renamed from: h */
    public final int mo41h() {
        return 1;
    }

    @Override // p172U1.AbstractC4706p0
    /* renamed from: l */
    public final Object mo39l(int i8) {
        AbstractC3489c.m6422B(i8, 1);
        return f348q;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x002a, code lost:
    
        if (r1 > r5) goto L10;
     */
    @Override // p172U1.AbstractC4706p0
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C4704o0 mo40m(int i8, C4704o0 c4704o0, long j8) {
        long j9;
        AbstractC3489c.m6422B(i8, 1);
        long j10 = this.f354j;
        boolean z8 = this.f356l;
        if (z8 && !this.f357m && j8 != 0) {
            long j11 = this.f352h;
            if (j11 != -9223372036854775807L) {
                j10 += j8;
            }
            j9 = -9223372036854775807L;
            c4704o0.m7791b(C4704o0.f18416q, this.f359o, this.f358n, this.f349e, this.f350f, -9223372036854775807L, this.f355k, z8, this.f360p, j9, this.f352h, 0, 0, this.f353i);
            return c4704o0;
        }
        j9 = j10;
        c4704o0.m7791b(C4704o0.f18416q, this.f359o, this.f358n, this.f349e, this.f350f, -9223372036854775807L, this.f355k, z8, this.f360p, j9, this.f352h, 0, 0, this.f353i);
        return c4704o0;
    }

    @Override // p172U1.AbstractC4706p0
    /* renamed from: o */
    public final int mo42o() {
        return 1;
    }

    public C0096t0(long j8, long j9, long j10, long j11, boolean z8, boolean z9, boolean z10, Object obj, C4662M c4662m) {
        this(-9223372036854775807L, -9223372036854775807L, j8, j9, j10, j11, z8, z9, false, obj, c4662m, z10 ? c4662m.f18122c : null);
    }

    public C0096t0(long j8, long j9, long j10, long j11, long j12, long j13, boolean z8, boolean z9, boolean z10, Object obj, C4662M c4662m, C4654G c4654g) {
        this.f349e = j8;
        this.f350f = j9;
        this.f351g = j10;
        this.f352h = j11;
        this.f353i = j12;
        this.f354j = j13;
        this.f355k = z8;
        this.f356l = z9;
        this.f357m = z10;
        this.f358n = obj;
        c4662m.getClass();
        this.f359o = c4662m;
        this.f360p = c4654g;
    }
}
