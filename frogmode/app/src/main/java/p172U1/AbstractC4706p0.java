package p172U1;

import android.util.Pair;
import p129P.AbstractC3489c;
import p199X1.AbstractC5617G;

/* renamed from: U1.p0 */
/* loaded from: classes3.dex */
public abstract class AbstractC4706p0 {

    /* renamed from: a */
    public static final C4698l0 f18442a = new C4698l0();

    /* renamed from: b */
    public static final String f18443b;

    /* renamed from: c */
    public static final String f18444c;

    /* renamed from: d */
    public static final String f18445d;

    static {
        String str = AbstractC5617G.f22445a;
        f18443b = Integer.toString(0, 36);
        f18444c = Integer.toString(1, 36);
        f18445d = Integer.toString(2, 36);
    }

    /* renamed from: a */
    public int mo338a(boolean z8) {
        return m7797p() ? -1 : 0;
    }

    /* renamed from: b */
    public abstract int mo37b(Object obj);

    /* renamed from: c */
    public int mo339c(boolean z8) {
        if (m7797p()) {
            return -1;
        }
        return mo42o() - 1;
    }

    /* renamed from: d */
    public final int m7792d(int i8, C4700m0 c4700m0, C4704o0 c4704o0, int i9, boolean z8) {
        int i10 = mo38f(i8, c4700m0, false).f18397c;
        if (mo40m(i10, c4704o0, 0L).f18440o != i8) {
            return i8 + 1;
        }
        int mo340e = mo340e(i10, i9, z8);
        if (mo340e == -1) {
            return -1;
        }
        return mo40m(mo340e, c4704o0, 0L).f18439n;
    }

    /* renamed from: e */
    public int mo340e(int i8, int i9, boolean z8) {
        if (i9 == 0) {
            if (i8 == mo339c(z8)) {
                return -1;
            }
            return i8 + 1;
        }
        if (i9 == 1) {
            return i8;
        }
        if (i9 == 2) {
            return i8 == mo339c(z8) ? mo338a(z8) : i8 + 1;
        }
        throw new IllegalStateException();
    }

    public boolean equals(Object obj) {
        int mo339c;
        if (this != obj) {
            if (obj instanceof AbstractC4706p0) {
                AbstractC4706p0 abstractC4706p0 = (AbstractC4706p0) obj;
                if (abstractC4706p0.mo42o() == mo42o() && abstractC4706p0.mo41h() == mo41h()) {
                    C4704o0 c4704o0 = new C4704o0();
                    C4700m0 c4700m0 = new C4700m0();
                    C4704o0 c4704o02 = new C4704o0();
                    C4700m0 c4700m02 = new C4700m0();
                    int i8 = 0;
                    while (true) {
                        if (i8 >= mo42o()) {
                            int i9 = 0;
                            while (true) {
                                if (i9 >= mo41h()) {
                                    int mo338a = mo338a(true);
                                    if (mo338a == abstractC4706p0.mo338a(true) && (mo339c = mo339c(true)) == abstractC4706p0.mo339c(true)) {
                                        while (mo338a != mo339c) {
                                            int mo340e = mo340e(mo338a, 0, true);
                                            if (mo340e == abstractC4706p0.mo340e(mo338a, 0, true)) {
                                                mo338a = mo340e;
                                            }
                                        }
                                    }
                                } else {
                                    if (!mo38f(i9, c4700m0, true).equals(abstractC4706p0.mo38f(i9, c4700m02, true))) {
                                        break;
                                    }
                                    i9++;
                                }
                            }
                        } else {
                            if (!mo40m(i8, c4704o0, 0L).equals(abstractC4706p0.mo40m(i8, c4704o02, 0L))) {
                                break;
                            }
                            i8++;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    /* renamed from: f */
    public abstract C4700m0 mo38f(int i8, C4700m0 c4700m0, boolean z8);

    /* renamed from: g */
    public C4700m0 mo7793g(Object obj, C4700m0 c4700m0) {
        return mo38f(mo37b(obj), c4700m0, true);
    }

    /* renamed from: h */
    public abstract int mo41h();

    public int hashCode() {
        C4704o0 c4704o0 = new C4704o0();
        C4700m0 c4700m0 = new C4700m0();
        int mo42o = mo42o() + 217;
        for (int i8 = 0; i8 < mo42o(); i8++) {
            mo42o = (mo42o * 31) + mo40m(i8, c4704o0, 0L).hashCode();
        }
        int mo41h = mo41h() + (mo42o * 31);
        for (int i9 = 0; i9 < mo41h(); i9++) {
            mo41h = (mo41h * 31) + mo38f(i9, c4700m0, true).hashCode();
        }
        int mo338a = mo338a(true);
        while (mo338a != -1) {
            mo41h = (mo41h * 31) + mo338a;
            mo338a = mo340e(mo338a, 0, true);
        }
        return mo41h;
    }

    /* renamed from: i */
    public final Pair m7794i(C4704o0 c4704o0, C4700m0 c4700m0, int i8, long j8) {
        Pair m7795j = m7795j(c4704o0, c4700m0, i8, j8, 0L);
        m7795j.getClass();
        return m7795j;
    }

    /* renamed from: j */
    public final Pair m7795j(C4704o0 c4704o0, C4700m0 c4700m0, int i8, long j8, long j9) {
        AbstractC3489c.m6422B(i8, mo42o());
        mo40m(i8, c4704o0, j9);
        if (j8 == -9223372036854775807L) {
            j8 = c4704o0.f18437l;
            if (j8 == -9223372036854775807L) {
                return null;
            }
        }
        int i9 = c4704o0.f18439n;
        mo38f(i9, c4700m0, false);
        while (i9 < c4704o0.f18440o && c4700m0.f18399e != j8) {
            int i10 = i9 + 1;
            if (mo38f(i10, c4700m0, false).f18399e > j8) {
                break;
            }
            i9 = i10;
        }
        mo38f(i9, c4700m0, true);
        long j10 = j8 - c4700m0.f18399e;
        long j11 = c4700m0.f18398d;
        if (j11 != -9223372036854775807L) {
            j10 = Math.min(j10, j11 - 1);
        }
        long max = Math.max(0L, j10);
        Object obj = c4700m0.f18396b;
        obj.getClass();
        return Pair.create(obj, Long.valueOf(max));
    }

    /* renamed from: k */
    public int mo341k(int i8, int i9, boolean z8) {
        if (i9 == 0) {
            if (i8 == mo338a(z8)) {
                return -1;
            }
            return i8 - 1;
        }
        if (i9 == 1) {
            return i8;
        }
        if (i9 == 2) {
            return i8 == mo338a(z8) ? mo339c(z8) : i8 - 1;
        }
        throw new IllegalStateException();
    }

    /* renamed from: l */
    public abstract Object mo39l(int i8);

    /* renamed from: m */
    public abstract C4704o0 mo40m(int i8, C4704o0 c4704o0, long j8);

    /* renamed from: n */
    public final void m7796n(int i8, C4704o0 c4704o0) {
        mo40m(i8, c4704o0, 0L);
    }

    /* renamed from: o */
    public abstract int mo42o();

    /* renamed from: p */
    public final boolean m7797p() {
        return mo42o() == 0;
    }
}
