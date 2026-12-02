package p288h2;

import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import java.io.IOException;
import java.util.List;
import p003A2.C0034D;
import p003A2.C0039H;
import p003A2.C0043L;
import p003A2.C0070g0;
import p003A2.C0087p;
import p003A2.C0105y;
import p003A2.InterfaceC0048Q;
import p129P.AbstractC3489c;
import p134P5.C3540c;
import p172U1.AbstractC4706p0;
import p172U1.C4657H0;
import p172U1.C4662M;
import p172U1.C4665P;
import p172U1.C4667S;
import p172U1.C4672X;
import p172U1.C4673Y;
import p172U1.C4676a0;
import p172U1.C4678b0;
import p172U1.C4681d;
import p172U1.C4682d0;
import p172U1.C4695k;
import p172U1.C4700m0;
import p172U1.C4704o0;
import p172U1.C4718v0;
import p172U1.C4722x0;
import p172U1.InterfaceC4680c0;
import p172U1.InterfaceC4684e0;
import p190W1.C5215c;
import p199X1.AbstractC5617G;
import p199X1.C5612B;
import p199X1.C5614D;
import p199X1.C5637t;
import p199X1.InterfaceC5634q;
import p270f2.C7107T;
import p279g2.C7402D;
import p279g2.C7446l;
import p279g2.C7452o;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8321U;
import p301i6.C8316O;
import p301i6.C8354n0;
import p301i6.C8364s0;
import p335m2.InterfaceC10133n;

/* renamed from: h2.h */
/* loaded from: classes3.dex */
public final class C7547h implements InterfaceC4680c0, InterfaceC0048Q, InterfaceC10133n {

    /* renamed from: m */
    public final C5612B f31052m;

    /* renamed from: n */
    public final C4700m0 f31053n;

    /* renamed from: o */
    public final C4704o0 f31054o;

    /* renamed from: p */
    public final C3540c f31055p;

    /* renamed from: q */
    public final SparseArray f31056q;

    /* renamed from: r */
    public C5637t f31057r;

    /* renamed from: s */
    public C7402D f31058s;

    /* renamed from: t */
    public C5614D f31059t;

    /* renamed from: u */
    public boolean f31060u;

    public C7547h(C5612B c5612b) {
        c5612b.getClass();
        this.f31052m = c5612b;
        this.f31057r = new C5637t(AbstractC5617G.m9256A(), c5612b, new C7446l(18));
        C4700m0 c4700m0 = new C4700m0();
        this.f31053n = c4700m0;
        this.f31054o = new C4704o0();
        C3540c c3540c = new C3540c();
        c3540c.f12843m = c4700m0;
        C8316O c8316o = AbstractC8318Q.f35904n;
        c3540c.f12844n = C8354n0.f35980q;
        c3540c.f12845o = C8364s0.f35999s;
        this.f31055p = c3540c;
        this.f31056q = new SparseArray();
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: A */
    public final void mo6189A(boolean z8) {
        C7540a m13068W = m13068W();
        m13073b0(m13068W, 3, new C7546g(6, m13068W, z8));
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: C */
    public final void mo6191C(int i8, C4682d0 c4682d0, C4682d0 c4682d02) {
        if (i8 == 1) {
            this.f31060u = false;
        }
        C7402D c7402d = this.f31058s;
        c7402d.getClass();
        C3540c c3540c = this.f31055p;
        c3540c.f12846p = C3540c.m6518f(c7402d, (AbstractC8318Q) c3540c.f12844n, (C0039H) c3540c.f12847q, (C4700m0) c3540c.f12843m);
        C7540a m13068W = m13068W();
        m13073b0(m13068W, 11, new C7107T(m13068W, i8, c4682d0, c4682d02));
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: D */
    public final void mo6192D(C4722x0 c4722x0) {
        C7540a m13068W = m13068W();
        m13073b0(m13068W, 2, new C7446l(m13068W, c4722x0, 13));
    }

    @Override // p003A2.InterfaceC0048Q
    /* renamed from: E */
    public final void mo128E(int i8, C0039H c0039h, C0034D c0034d) {
        C7540a m13071Z = m13071Z(i8, c0039h);
        m13073b0(m13071Z, 1005, new C7546g(m13071Z, c0034d, 10));
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: F */
    public final void mo6193F(C4695k c4695k) {
        C7540a m13068W = m13068W();
        m13073b0(m13068W, 29, new C7446l(m13068W, c4695k, 20));
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: G */
    public final void mo6194G(int i8, boolean z8) {
        C7540a m13068W = m13068W();
        m13073b0(m13068W, -1, new C7446l(m13068W, z8, i8, 6));
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: H */
    public final void mo6195H(int i8, boolean z8) {
        C7540a m13068W = m13068W();
        m13073b0(m13068W, 5, new C7446l(m13068W, z8, i8, 15));
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: I */
    public final void mo6196I(float f8) {
        C7540a m13072a0 = m13072a0();
        m13073b0(m13072a0, 22, new C7546g(m13072a0, f8));
    }

    @Override // p003A2.InterfaceC0048Q
    /* renamed from: J */
    public final void mo129J(int i8, C0039H c0039h, C0034D c0034d) {
        C7540a m13071Z = m13071Z(i8, c0039h);
        m13073b0(m13071Z, 1004, new C0087p(m13071Z, 7, c0034d));
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: K */
    public final void mo6197K(int i8) {
        C7540a m13068W = m13068W();
        m13073b0(m13068W, 4, new C7446l(m13068W, i8, 19, (char) 0));
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: L */
    public final void mo6198L(long j8) {
        C7540a m13068W = m13068W();
        m13073b0(m13068W, 18, new C7546g(m13068W, j8, 16, (byte) 0));
    }

    @Override // p335m2.InterfaceC10133n
    /* renamed from: M */
    public final void mo268M(int i8, C0039H c0039h, Exception exc) {
        C7540a m13071Z = m13071Z(i8, c0039h);
        m13073b0(m13071Z, 1024, new C0070g0(m13071Z, (Object) exc, 17));
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: N */
    public final void mo6199N(boolean z8) {
        C7540a m13068W = m13068W();
        m13073b0(m13068W, 9, new C7546g(13, m13068W, z8));
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: O */
    public final void mo6200O(C4673Y c4673y) {
        C7540a m13068W = m13068W();
        m13073b0(m13068W, 12, new C7446l(m13068W, c4673y, 4));
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: P */
    public final void mo6201P(int i8, int i9) {
        C7540a m13072a0 = m13072a0();
        m13073b0(m13072a0, 24, new C7446l(m13072a0, i8, i9));
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: Q */
    public final void mo6202Q(C4676a0 c4676a0) {
        C7540a m13068W = m13068W();
        m13073b0(m13068W, 13, new C7546g(m13068W, c4676a0, 24));
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: R */
    public final void mo6203R(C4681d c4681d) {
        C7540a m13072a0 = m13072a0();
        m13073b0(m13072a0, 20, new C7446l(m13072a0, c4681d, 7));
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: T */
    public final void mo6205T(C4672X c4672x) {
        C0039H c0039h;
        C7540a m13068W = (!(c4672x instanceof C7452o) || (c0039h = ((C7452o) c4672x).f30703A) == null) ? m13068W() : m13069X(c0039h);
        m13073b0(m13068W, 10, new C7446l(m13068W, c4672x, 12));
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: U */
    public final void mo6206U(int i8, boolean z8) {
        C7540a m13068W = m13068W();
        m13073b0(m13068W, 30, new C7446l(i8, m13068W, z8));
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: V */
    public final void mo6207V(boolean z8) {
        C7540a m13068W = m13068W();
        m13073b0(m13068W, 7, new C7446l(m13068W, z8));
    }

    /* renamed from: W */
    public final C7540a m13068W() {
        return m13069X((C0039H) this.f31055p.f12846p);
    }

    /* renamed from: X */
    public final C7540a m13069X(C0039H c0039h) {
        this.f31058s.getClass();
        AbstractC4706p0 abstractC4706p0 = c0039h == null ? null : (AbstractC4706p0) ((AbstractC8321U) this.f31055p.f12845o).get(c0039h);
        if (c0039h != null && abstractC4706p0 != null) {
            return m13070Y(abstractC4706p0, abstractC4706p0.mo7793g(c0039h.f77a, this.f31053n).f18397c, c0039h);
        }
        int mo5699a0 = this.f31058s.mo5699a0();
        AbstractC4706p0 mo5733r0 = this.f31058s.mo5733r0();
        if (mo5699a0 >= mo5733r0.mo42o()) {
            mo5733r0 = AbstractC4706p0.f18442a;
        }
        return m13070Y(mo5733r0, mo5699a0, null);
    }

    /* renamed from: Y */
    public final C7540a m13070Y(AbstractC4706p0 abstractC4706p0, int i8, C0039H c0039h) {
        C0039H c0039h2 = abstractC4706p0.m7797p() ? null : c0039h;
        this.f31052m.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z8 = abstractC4706p0.equals(this.f31058s.mo5733r0()) && i8 == this.f31058s.mo5699a0();
        long j8 = 0;
        if (c0039h2 == null || !c0039h2.m85b()) {
            if (z8) {
                j8 = this.f31058s.mo5744x();
            } else if (!abstractC4706p0.m7797p()) {
                j8 = AbstractC5617G.m9307m0(abstractC4706p0.mo40m(i8, this.f31054o, 0L).f18437l);
            }
        } else if (z8 && this.f31058s.mo5697Z() == c0039h2.f78b && this.f31058s.mo5713h0() == c0039h2.f79c) {
            j8 = this.f31058s.mo5670L0();
        }
        return new C7540a(elapsedRealtime, abstractC4706p0, i8, c0039h2, j8, this.f31058s.mo5733r0(), this.f31058s.mo5699a0(), (C0039H) this.f31055p.f12846p, this.f31058s.mo5670L0(), this.f31058s.mo5746y());
    }

    /* renamed from: Z */
    public final C7540a m13071Z(int i8, C0039H c0039h) {
        this.f31058s.getClass();
        if (c0039h != null) {
            return ((AbstractC4706p0) ((AbstractC8321U) this.f31055p.f12845o).get(c0039h)) != null ? m13069X(c0039h) : m13070Y(AbstractC4706p0.f18442a, i8, c0039h);
        }
        AbstractC4706p0 mo5733r0 = this.f31058s.mo5733r0();
        if (i8 >= mo5733r0.mo42o()) {
            mo5733r0 = AbstractC4706p0.f18442a;
        }
        return m13070Y(mo5733r0, i8, null);
    }

    @Override // p335m2.InterfaceC10133n
    /* renamed from: a */
    public final void mo269a(int i8, C0039H c0039h) {
        C7540a m13071Z = m13071Z(i8, c0039h);
        m13073b0(m13071Z, 1023, new C7546g(21, m13071Z));
    }

    /* renamed from: a0 */
    public final C7540a m13072a0() {
        return m13069X((C0039H) this.f31055p.f12848r);
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: b */
    public final void mo6209b(C4657H0 c4657h0) {
        C7540a m13072a0 = m13072a0();
        m13073b0(m13072a0, 25, new C0087p(m13072a0, 9, c4657h0));
    }

    /* renamed from: b0 */
    public final void m13073b0(C7540a c7540a, int i8, InterfaceC5634q interfaceC5634q) {
        this.f31056q.put(i8, c7540a);
        this.f31057r.m9387f(i8, interfaceC5634q);
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: c */
    public final void mo6210c(C5215c c5215c) {
        C7540a m13068W = m13068W();
        m13073b0(m13068W, 27, new C7446l(m13068W, c5215c, 22));
    }

    /* renamed from: c0 */
    public final void m13074c0(C7402D c7402d, Looper looper) {
        AbstractC3489c.m6426F(this.f31058s == null || ((AbstractC8318Q) this.f31055p.f12844n).isEmpty());
        c7402d.getClass();
        this.f31058s = c7402d;
        this.f31059t = this.f31052m.m9237a(looper, null);
        C5637t c5637t = this.f31057r;
        this.f31057r = new C5637t(c5637t.f22514d, looper, c5637t.f22511a, new C0087p(this, 6, c7402d), c5637t.f22519i);
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: d */
    public final void mo6211d(List list) {
        C7540a m13068W = m13068W();
        m13073b0(m13068W, 27, new C7446l(m13068W, list, 17));
    }

    @Override // p003A2.InterfaceC0048Q
    /* renamed from: e */
    public final void mo130e(int i8, C0039H c0039h, C0105y c0105y, C0034D c0034d, int i9) {
        C7540a m13071Z = m13071Z(i8, c0039h);
        m13073b0(m13071Z, 1000, new C7446l(m13071Z, c0105y, c0034d, i9));
    }

    @Override // p335m2.InterfaceC10133n
    /* renamed from: f */
    public final void mo272f(int i8, C0039H c0039h, int i9) {
        C7540a m13071Z = m13071Z(i8, c0039h);
        m13073b0(m13071Z, 1022, new C7546g(m13071Z, i9, 2));
    }

    @Override // p003A2.InterfaceC0048Q
    /* renamed from: g */
    public final void mo131g(int i8, C0039H c0039h, C0105y c0105y, C0034D c0034d, IOException iOException, boolean z8) {
        C7540a m13071Z = m13071Z(i8, c0039h);
        m13073b0(m13071Z, 1003, new C0043L(m13071Z, c0105y, c0034d, iOException, z8));
    }

    @Override // p003A2.InterfaceC0048Q
    /* renamed from: h */
    public final void mo132h(int i8, C0039H c0039h, C0105y c0105y, C0034D c0034d) {
        C7540a m13071Z = m13071Z(i8, c0039h);
        m13073b0(m13071Z, 1002, new C7546g(m13071Z, c0105y, c0034d, 1));
    }

    @Override // p003A2.InterfaceC0048Q
    /* renamed from: i */
    public final void mo133i(int i8, C0039H c0039h, C0105y c0105y, C0034D c0034d) {
        C7540a m13071Z = m13071Z(i8, c0039h);
        m13073b0(m13071Z, 1001, new C7546g(m13071Z, c0105y, c0034d, 3));
    }

    @Override // p335m2.InterfaceC10133n
    /* renamed from: j */
    public final void mo273j(int i8, C0039H c0039h) {
        C7540a m13071Z = m13071Z(i8, c0039h);
        m13073b0(m13071Z, 1025, new C7546g(20, m13071Z));
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: k */
    public final void mo6212k(int i8) {
        C7540a m13068W = m13068W();
        m13073b0(m13068W, 8, new C7546g(m13068W, i8, 9));
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: l */
    public final void mo6213l(boolean z8) {
        C7540a m13072a0 = m13072a0();
        m13073b0(m13072a0, 23, new C7546g(23, m13072a0, z8));
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: m */
    public final void mo6214m(int i8) {
        C7540a m13072a0 = m13072a0();
        m13073b0(m13072a0, 21, new C7546g(m13072a0, i8, 5));
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: n */
    public final void mo6215n(C4672X c4672x) {
        C0039H c0039h;
        C7540a m13068W = (!(c4672x instanceof C7452o) || (c0039h = ((C7452o) c4672x).f30703A) == null) ? m13068W() : m13069X(c0039h);
        m13073b0(m13068W, 10, new C7544e(m13068W, c4672x));
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: o */
    public final void mo6216o(C4667S c4667s) {
        C7540a m13068W = m13068W();
        m13073b0(m13068W, 28, new C7446l(m13068W, c4667s, 8));
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: p */
    public final void mo6217p(int i8) {
        C7540a m13068W = m13068W();
        m13073b0(m13068W, 6, new C7446l(m13068W, i8, 10, (char) 0));
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: q */
    public final void mo6218q(long j8) {
        C7540a m13068W = m13068W();
        m13073b0(m13068W, 16, new C7546g(m13068W, j8, 15, (byte) 0));
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: r */
    public final void mo6219r(C4665P c4665p) {
        C7540a m13068W = m13068W();
        m13073b0(m13068W, 14, new C7446l(m13068W, c4665p, 28));
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: u */
    public final void mo6222u(int i8, C4662M c4662m) {
        C7540a m13068W = m13068W();
        m13073b0(m13068W, 1, new C7546g(m13068W, c4662m, i8));
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: v */
    public final void mo6223v(long j8) {
        C7540a m13068W = m13068W();
        m13073b0(m13068W, 17, new C7546g(m13068W, j8, 18, (byte) 0));
    }

    @Override // p335m2.InterfaceC10133n
    /* renamed from: w */
    public final void mo274w(int i8, C0039H c0039h) {
        C7540a m13071Z = m13071Z(i8, c0039h);
        m13073b0(m13071Z, 1027, new C7546g(11, m13071Z));
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: x */
    public final void mo6224x(C4718v0 c4718v0) {
        C7540a m13068W = m13068W();
        m13073b0(m13068W, 19, new C7546g(m13068W, c4718v0, 17));
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: y */
    public final void mo6225y(C4665P c4665p) {
        C7540a m13068W = m13068W();
        m13073b0(m13068W, 15, new C7546g(m13068W, c4665p, 7));
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: z */
    public final void mo6226z(AbstractC4706p0 abstractC4706p0, int i8) {
        C7402D c7402d = this.f31058s;
        c7402d.getClass();
        C3540c c3540c = this.f31055p;
        c3540c.f12846p = C3540c.m6518f(c7402d, (AbstractC8318Q) c3540c.f12844n, (C0039H) c3540c.f12847q, (C4700m0) c3540c.f12843m);
        c3540c.m6527l(c7402d.mo5733r0());
        C7540a m13068W = m13068W();
        m13073b0(m13068W, 0, new C7546g(m13068W, i8, 25));
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: B */
    public final void mo6190B() {
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: s */
    public final void mo6220s(boolean z8) {
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: t */
    public final void mo6221t(int i8) {
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: S */
    public final void mo6204S(InterfaceC4684e0 interfaceC4684e0, C4678b0 c4678b0) {
    }
}
