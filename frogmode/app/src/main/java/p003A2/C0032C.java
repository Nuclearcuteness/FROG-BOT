package p003A2;

import android.util.Pair;
import p037E2.C0723e;
import p129P.AbstractC3489c;
import p172U1.AbstractC4706p0;
import p172U1.C4662M;
import p172U1.C4700m0;
import p172U1.C4704o0;

/* renamed from: A2.C */
/* loaded from: classes3.dex */
public final class C0032C extends AbstractC0035D0 {

    /* renamed from: A */
    public C0028A f61A;

    /* renamed from: B */
    public C0107z f62B;

    /* renamed from: C */
    public boolean f63C;

    /* renamed from: D */
    public boolean f64D;

    /* renamed from: E */
    public boolean f65E;

    /* renamed from: x */
    public final boolean f66x;

    /* renamed from: y */
    public final C4704o0 f67y;

    /* renamed from: z */
    public final C4700m0 f68z;

    public C0032C(AbstractC0057a abstractC0057a, boolean z8) {
        super(abstractC0057a);
        this.f66x = z8 && abstractC0057a.mo64j();
        this.f67y = new C4704o0();
        this.f68z = new C4700m0();
        AbstractC4706p0 mo62h = abstractC0057a.mo62h();
        if (mo62h == null) {
            this.f61A = new C0028A(new C0030B(abstractC0057a.mo63i()), C4704o0.f18416q, C0028A.f50h);
        } else {
            this.f61A = new C0028A(mo62h, null, null);
            this.f65E = true;
        }
    }

    @Override // p003A2.AbstractC0035D0
    /* renamed from: D */
    public final C0039H mo45D(C0039H c0039h) {
        Object obj = c0039h.f77a;
        Object obj2 = this.f61A.f52g;
        if (obj2 != null && obj2.equals(obj)) {
            obj = C0028A.f50h;
        }
        return c0039h.m84a(obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00cc  */
    @Override // p003A2.AbstractC0035D0
    /* renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo46E(AbstractC4706p0 abstractC4706p0) {
        long j8;
        C0028A c0028a;
        C0107z c0107z;
        Object obj;
        Object obj2;
        C0039H m84a;
        C0028A c0028a2;
        if (this.f64D) {
            C0028A c0028a3 = this.f61A;
            this.f61A = new C0028A(abstractC4706p0, c0028a3.f51f, c0028a3.f52g);
            C0107z c0107z2 = this.f62B;
            if (c0107z2 != null) {
                m49I(c0107z2.f418s);
            }
        } else if (abstractC4706p0.m7797p()) {
            if (this.f65E) {
                C0028A c0028a4 = this.f61A;
                c0028a2 = new C0028A(abstractC4706p0, c0028a4.f51f, c0028a4.f52g);
            } else {
                c0028a2 = new C0028A(abstractC4706p0, C4704o0.f18416q, C0028A.f50h);
            }
            this.f61A = c0028a2;
        } else {
            C4704o0 c4704o0 = this.f67y;
            abstractC4706p0.m7796n(0, c4704o0);
            long j9 = c4704o0.f18437l;
            Object obj3 = c4704o0.f18426a;
            C0107z c0107z3 = this.f62B;
            if (c0107z3 != null) {
                C0028A c0028a5 = this.f61A;
                Object obj4 = c0107z3.f412m.f77a;
                C4700m0 c4700m0 = this.f68z;
                c0028a5.mo7793g(obj4, c4700m0);
                long j10 = c4700m0.f18399e + c0107z3.f413n;
                this.f61A.mo40m(0, c4704o0, 0L);
                if (j10 != c4704o0.f18437l) {
                    j8 = j10;
                    Pair m7794i = abstractC4706p0.m7794i(this.f67y, this.f68z, 0, j8);
                    Object obj5 = m7794i.first;
                    long longValue = ((Long) m7794i.second).longValue();
                    if (this.f65E) {
                        c0028a = new C0028A(abstractC4706p0, obj3, obj5);
                    } else {
                        C0028A c0028a6 = this.f61A;
                        c0028a = new C0028A(abstractC4706p0, c0028a6.f51f, c0028a6.f52g);
                    }
                    this.f61A = c0028a;
                    c0107z = this.f62B;
                    if (c0107z != null && m49I(longValue)) {
                        C0039H c0039h = c0107z.f412m;
                        obj = this.f61A.f52g;
                        obj2 = c0039h.f77a;
                        if (obj != null && obj2.equals(C0028A.f50h)) {
                            obj2 = this.f61A.f52g;
                        }
                        m84a = c0039h.m84a(obj2);
                        this.f65E = true;
                        this.f64D = true;
                        m170p(this.f61A);
                        if (m84a != null) {
                            C0107z c0107z4 = this.f62B;
                            c0107z4.getClass();
                            c0107z4.m347a(m84a);
                            return;
                        }
                        return;
                    }
                }
            }
            j8 = j9;
            Pair m7794i2 = abstractC4706p0.m7794i(this.f67y, this.f68z, 0, j8);
            Object obj52 = m7794i2.first;
            long longValue2 = ((Long) m7794i2.second).longValue();
            if (this.f65E) {
            }
            this.f61A = c0028a;
            c0107z = this.f62B;
            if (c0107z != null) {
                C0039H c0039h2 = c0107z.f412m;
                obj = this.f61A.f52g;
                obj2 = c0039h2.f77a;
                if (obj != null) {
                    obj2 = this.f61A.f52g;
                }
                m84a = c0039h2.m84a(obj2);
                this.f65E = true;
                this.f64D = true;
                m170p(this.f61A);
                if (m84a != null) {
                }
            }
        }
        m84a = null;
        this.f65E = true;
        this.f64D = true;
        m170p(this.f61A);
        if (m84a != null) {
        }
    }

    @Override // p003A2.AbstractC0035D0
    /* renamed from: G */
    public final void mo47G() {
        if (this.f66x) {
            return;
        }
        this.f63C = true;
        m61F();
    }

    @Override // p003A2.AbstractC0057a
    /* renamed from: H, reason: merged with bridge method [inline-methods] */
    public final C0107z mo51c(C0039H c0039h, C0723e c0723e, long j8) {
        C0107z c0107z = new C0107z(c0039h, c0723e, j8);
        AbstractC3489c.m6426F(c0107z.f415p == null);
        c0107z.f415p = this.f76w;
        if (!this.f64D) {
            this.f62B = c0107z;
            if (!this.f63C) {
                this.f63C = true;
                m61F();
            }
            return c0107z;
        }
        Object obj = this.f61A.f52g;
        Object obj2 = c0039h.f77a;
        if (obj != null && obj2.equals(C0028A.f50h)) {
            obj2 = this.f61A.f52g;
        }
        c0107z.m347a(c0039h.m84a(obj2));
        return c0107z;
    }

    /* renamed from: I */
    public final boolean m49I(long j8) {
        C0107z c0107z = this.f62B;
        int mo37b = this.f61A.mo37b(c0107z.f412m.f77a);
        if (mo37b == -1) {
            return false;
        }
        C0028A c0028a = this.f61A;
        C4700m0 c4700m0 = this.f68z;
        c0028a.mo38f(mo37b, c4700m0, false);
        long j9 = c4700m0.f18398d;
        if (j9 != -9223372036854775807L && j8 >= j9) {
            j8 = Math.max(0L, j9 - 1);
        }
        c0107z.f418s = j8;
        return true;
    }

    @Override // p003A2.AbstractC0057a
    /* renamed from: a */
    public final boolean mo50a(C4662M c4662m) {
        return this.f76w.mo50a(c4662m);
    }

    @Override // p003A2.AbstractC0057a
    /* renamed from: r */
    public final void mo52r(InterfaceC0037F interfaceC0037F) {
        C0107z c0107z = (C0107z) interfaceC0037F;
        if (c0107z.f416q != null) {
            AbstractC0057a abstractC0057a = c0107z.f415p;
            abstractC0057a.getClass();
            abstractC0057a.mo52r(c0107z.f416q);
        }
        if (interfaceC0037F == this.f62B) {
            this.f62B = null;
        }
    }

    @Override // p003A2.AbstractC0081m, p003A2.AbstractC0057a
    /* renamed from: t */
    public final void mo53t() {
        this.f64D = false;
        this.f63C = false;
        super.mo53t();
    }

    @Override // p003A2.AbstractC0035D0, p003A2.AbstractC0057a
    /* renamed from: w */
    public final void mo54w(C4662M c4662m) {
        if (this.f65E) {
            C0028A c0028a = this.f61A;
            this.f61A = new C0028A(new C0029A0(this.f61A.f377e, c4662m), c0028a.f51f, c0028a.f52g);
        } else {
            this.f61A = new C0028A(new C0030B(c4662m), C4704o0.f18416q, C0028A.f50h);
        }
        this.f76w.mo54w(c4662m);
    }
}
