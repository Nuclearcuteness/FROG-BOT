package p172U1;

import p129P.AbstractC3489c;
import p301i6.C8354n0;

/* renamed from: U1.n0 */
/* loaded from: classes3.dex */
public final class C4702n0 extends AbstractC4706p0 {

    /* renamed from: e */
    public final C8354n0 f18406e;

    /* renamed from: f */
    public final C8354n0 f18407f;

    /* renamed from: g */
    public final int[] f18408g;

    /* renamed from: h */
    public final int[] f18409h;

    public C4702n0(C8354n0 c8354n0, C8354n0 c8354n02, int[] iArr) {
        AbstractC3489c.m6489z(c8354n0.f35982p == iArr.length);
        this.f18406e = c8354n0;
        this.f18407f = c8354n02;
        this.f18408g = iArr;
        this.f18409h = new int[iArr.length];
        for (int i8 = 0; i8 < iArr.length; i8++) {
            this.f18409h[iArr[i8]] = i8;
        }
    }

    @Override // p172U1.AbstractC4706p0
    /* renamed from: a */
    public final int mo338a(boolean z8) {
        if (m7797p()) {
            return -1;
        }
        if (z8) {
            return this.f18408g[0];
        }
        return 0;
    }

    @Override // p172U1.AbstractC4706p0
    /* renamed from: b */
    public final int mo37b(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // p172U1.AbstractC4706p0
    /* renamed from: c */
    public final int mo339c(boolean z8) {
        if (m7797p()) {
            return -1;
        }
        C8354n0 c8354n0 = this.f18406e;
        if (!z8) {
            return c8354n0.f35982p - 1;
        }
        return this.f18408g[c8354n0.f35982p - 1];
    }

    @Override // p172U1.AbstractC4706p0
    /* renamed from: e */
    public final int mo340e(int i8, int i9, boolean z8) {
        if (i9 == 1) {
            return i8;
        }
        if (i8 == mo339c(z8)) {
            if (i9 == 2) {
                return mo338a(z8);
            }
            return -1;
        }
        if (!z8) {
            return i8 + 1;
        }
        return this.f18408g[this.f18409h[i8] + 1];
    }

    @Override // p172U1.AbstractC4706p0
    /* renamed from: f */
    public final C4700m0 mo38f(int i8, C4700m0 c4700m0, boolean z8) {
        C4700m0 c4700m02 = (C4700m0) this.f18407f.get(i8);
        c4700m0.m7788j(c4700m02.f18395a, c4700m02.f18396b, c4700m02.f18397c, c4700m02.f18398d, c4700m02.f18399e, c4700m02.f18401g, c4700m02.f18400f);
        return c4700m0;
    }

    @Override // p172U1.AbstractC4706p0
    /* renamed from: h */
    public final int mo41h() {
        return this.f18407f.f35982p;
    }

    @Override // p172U1.AbstractC4706p0
    /* renamed from: k */
    public final int mo341k(int i8, int i9, boolean z8) {
        if (i9 == 1) {
            return i8;
        }
        if (i8 == mo338a(z8)) {
            if (i9 == 2) {
                return mo339c(z8);
            }
            return -1;
        }
        if (!z8) {
            return i8 - 1;
        }
        return this.f18408g[this.f18409h[i8] - 1];
    }

    @Override // p172U1.AbstractC4706p0
    /* renamed from: l */
    public final Object mo39l(int i8) {
        throw new UnsupportedOperationException();
    }

    @Override // p172U1.AbstractC4706p0
    /* renamed from: m */
    public final C4704o0 mo40m(int i8, C4704o0 c4704o0, long j8) {
        C4704o0 c4704o02 = (C4704o0) this.f18406e.get(i8);
        c4704o0.m7791b(c4704o02.f18426a, c4704o02.f18428c, c4704o02.f18429d, c4704o02.f18430e, c4704o02.f18431f, c4704o02.f18432g, c4704o02.f18433h, c4704o02.f18434i, c4704o02.f18435j, c4704o02.f18437l, c4704o02.f18438m, c4704o02.f18439n, c4704o02.f18440o, c4704o02.f18441p);
        c4704o0.f18436k = c4704o02.f18436k;
        return c4704o0;
    }

    @Override // p172U1.AbstractC4706p0
    /* renamed from: o */
    public final int mo42o() {
        return this.f18406e.f35982p;
    }
}
