package p279g2;

import p003A2.C0039H;
import p003A2.InterfaceC0088p0;
import p129P.AbstractC3489c;
import p172U1.AbstractC4706p0;
import p172U1.C4709r;
import p172U1.C4711s;
import p199X1.C5612B;
import p262e2.C6939f;
import p288h2.C7557r;
import p304j$.util.Objects;
import p403u3.C11272S;

/* renamed from: g2.f */
/* loaded from: classes3.dex */
public abstract class AbstractC7434f implements InterfaceC7461s0, InterfaceC7465u0 {

    /* renamed from: A */
    public boolean f30577A;

    /* renamed from: C */
    public C0039H f30579C;

    /* renamed from: D */
    public InterfaceC7463t0 f30580D;

    /* renamed from: n */
    public final int f30582n;

    /* renamed from: p */
    public C7469w0 f30584p;

    /* renamed from: q */
    public int f30585q;

    /* renamed from: r */
    public C7557r f30586r;

    /* renamed from: s */
    public C5612B f30587s;

    /* renamed from: t */
    public int f30588t;

    /* renamed from: u */
    public InterfaceC0088p0 f30589u;

    /* renamed from: v */
    public C4711s[] f30590v;

    /* renamed from: w */
    public long f30591w;

    /* renamed from: x */
    public long f30592x;

    /* renamed from: z */
    public boolean f30594z;

    /* renamed from: m */
    public final Object f30581m = new Object();

    /* renamed from: o */
    public final C11272S f30583o = new C11272S(27, false);

    /* renamed from: y */
    public long f30593y = Long.MIN_VALUE;

    /* renamed from: B */
    public AbstractC4706p0 f30578B = AbstractC4706p0.f18442a;

    public AbstractC7434f(int i8) {
        this.f30582n = i8;
    }

    @Override // p279g2.InterfaceC7461s0
    /* renamed from: A */
    public final boolean mo5910A() {
        return this.f30594z;
    }

    @Override // p279g2.InterfaceC7461s0
    /* renamed from: B */
    public InterfaceC7416S mo5911B() {
        return null;
    }

    @Override // p279g2.InterfaceC7461s0
    /* renamed from: C */
    public final void mo5912C(AbstractC4706p0 abstractC4706p0) {
        if (Objects.equals(this.f30578B, abstractC4706p0)) {
            return;
        }
        this.f30578B = abstractC4706p0;
    }

    @Override // p279g2.InterfaceC7465u0
    /* renamed from: D */
    public final void mo5967D(InterfaceC7463t0 interfaceC7463t0) {
        synchronized (this.f30581m) {
            this.f30580D = interfaceC7463t0;
        }
    }

    @Override // p279g2.InterfaceC7461s0
    /* renamed from: F */
    public /* synthetic */ void mo2577F(float f8, float f9) {
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0029  */
    /* renamed from: G */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C7452o m12929G(Exception exc, C4711s c4711s, boolean z8, int i8) {
        int i9;
        if (c4711s != null && !this.f30577A) {
            this.f30577A = true;
            try {
                i9 = mo1097j(c4711s) & 7;
            } catch (C7452o unused) {
            } finally {
                this.f30577A = false;
            }
            return new C7452o(1, exc, i8, getName(), this.f30585q, c4711s, c4711s != null ? 4 : i9, this.f30579C, z8);
        }
        i9 = 4;
        return new C7452o(1, exc, i8, getName(), this.f30585q, c4711s, c4711s != null ? 4 : i9, this.f30579C, z8);
    }

    /* renamed from: Q */
    public final int m12930Q(C11272S c11272s, C6939f c6939f, int i8) {
        InterfaceC0088p0 interfaceC0088p0 = this.f30589u;
        interfaceC0088p0.getClass();
        int mo179i = interfaceC0088p0.mo179i(c11272s, c6939f, i8);
        if (mo179i == -4) {
            if (c6939f.m9532d(4)) {
                this.f30593y = Long.MIN_VALUE;
                return this.f30594z ? -4 : -3;
            }
            long j8 = c6939f.f27788s + this.f30591w;
            c6939f.f27788s = j8;
            this.f30593y = Math.max(this.f30593y, j8);
            return mo179i;
        }
        if (mo179i == -5) {
            C4711s c4711s = (C4711s) c11272s.f47927o;
            c4711s.getClass();
            long j9 = c4711s.f18569s;
            if (j9 != Long.MAX_VALUE) {
                C4709r m7810a = c4711s.m7810a();
                m7810a.f18485r = j9 + this.f30591w;
                c11272s.f47927o = new C4711s(m7810a);
            }
        }
        return mo179i;
    }

    @Override // p279g2.InterfaceC7461s0
    /* renamed from: a */
    public final void mo5914a() {
        AbstractC3489c.m6426F(this.f30588t == 0);
        mo2583K();
    }

    @Override // p279g2.InterfaceC7461s0
    /* renamed from: b */
    public final void mo5915b() {
        AbstractC3489c.m6426F(this.f30588t == 1);
        this.f30583o.m18497B();
        this.f30588t = 0;
        this.f30589u = null;
        this.f30590v = null;
        this.f30594z = false;
        mo1086H();
        this.f30579C = null;
    }

    @Override // p279g2.InterfaceC7461s0
    /* renamed from: c */
    public final void mo5916c() {
        AbstractC3489c.m6426F(this.f30588t == 0);
        this.f30583o.m18497B();
        mo2585L();
    }

    @Override // p279g2.InterfaceC7461s0
    /* renamed from: d */
    public final int mo5917d() {
        return this.f30588t;
    }

    @Override // p279g2.InterfaceC7461s0
    /* renamed from: f */
    public boolean mo1095f() {
        return mo5920n();
    }

    @Override // p279g2.InterfaceC7461s0
    /* renamed from: i */
    public final int mo5918i() {
        return this.f30582n;
    }

    @Override // p279g2.InterfaceC7465u0
    /* renamed from: l */
    public final void mo5969l() {
        synchronized (this.f30581m) {
            this.f30580D = null;
        }
    }

    @Override // p279g2.InterfaceC7461s0
    /* renamed from: m */
    public final void mo5919m(C4711s[] c4711sArr, InterfaceC0088p0 interfaceC0088p0, long j8, long j9, C0039H c0039h) {
        AbstractC3489c.m6426F(!this.f30594z);
        this.f30589u = interfaceC0088p0;
        this.f30579C = c0039h;
        if (this.f30593y == Long.MIN_VALUE) {
            this.f30593y = j8;
        }
        this.f30590v = c4711sArr;
        this.f30591w = j9;
        mo1088O(c4711sArr, j8, j9, c0039h);
    }

    @Override // p279g2.InterfaceC7461s0
    /* renamed from: n */
    public final boolean mo5920n() {
        return this.f30593y == Long.MIN_VALUE;
    }

    @Override // p279g2.InterfaceC7461s0
    /* renamed from: o */
    public long mo5921o(long j8, long j9) {
        if (this.f30588t == 1) {
            return (mo1094e() || mo1095f()) ? 1000000L : 10000L;
        }
        return 10000L;
    }

    @Override // p279g2.InterfaceC7465u0
    /* renamed from: q */
    public int mo5970q() {
        return 0;
    }

    @Override // p279g2.InterfaceC7461s0
    /* renamed from: r */
    public final void mo5922r(int i8, C7557r c7557r, C5612B c5612b) {
        this.f30585q = i8;
        this.f30586r = c7557r;
        this.f30587s = c5612b;
    }

    @Override // p279g2.InterfaceC7461s0
    public final void start() {
        AbstractC3489c.m6426F(this.f30588t == 1);
        this.f30588t = 2;
        mo2586M();
    }

    @Override // p279g2.InterfaceC7461s0
    public final void stop() {
        AbstractC3489c.m6426F(this.f30588t == 2);
        this.f30588t = 1;
        mo2587N();
    }

    @Override // p279g2.InterfaceC7461s0
    /* renamed from: t */
    public final InterfaceC0088p0 mo5923t() {
        return this.f30589u;
    }

    @Override // p279g2.InterfaceC7461s0
    /* renamed from: u */
    public /* synthetic */ void mo2617u() {
    }

    @Override // p279g2.InterfaceC7461s0
    /* renamed from: v */
    public final void mo5924v() {
        this.f30594z = true;
    }

    @Override // p279g2.InterfaceC7461s0
    /* renamed from: w */
    public final void mo5925w() {
        InterfaceC0088p0 interfaceC0088p0 = this.f30589u;
        interfaceC0088p0.getClass();
        interfaceC0088p0.mo177c();
    }

    @Override // p279g2.InterfaceC7461s0
    /* renamed from: x */
    public final long mo5926x() {
        return this.f30593y;
    }

    @Override // p279g2.InterfaceC7461s0
    /* renamed from: y */
    public final void mo5927y(C7469w0 c7469w0, C4711s[] c4711sArr, InterfaceC0088p0 interfaceC0088p0, long j8, boolean z8, boolean z9, long j9, long j10, C0039H c0039h) {
        AbstractC3489c.m6426F(this.f30588t == 0);
        this.f30584p = c7469w0;
        this.f30579C = c0039h;
        this.f30588t = 1;
        mo2581I(z8, z9);
        mo5919m(c4711sArr, interfaceC0088p0, j9, j10, c0039h);
        this.f30594z = false;
        this.f30592x = j9;
        this.f30593y = j9;
        mo1087J(j9, z8);
    }

    @Override // p279g2.InterfaceC7461s0
    /* renamed from: z */
    public final void mo5928z(long j8) {
        this.f30594z = false;
        this.f30592x = j8;
        this.f30593y = j8;
        mo1087J(j8, false);
    }

    @Override // p279g2.InterfaceC7461s0
    /* renamed from: E */
    public final InterfaceC7465u0 mo5913E() {
        return this;
    }

    /* renamed from: H */
    public void mo1086H() {
    }

    /* renamed from: K */
    public void mo2583K() {
    }

    /* renamed from: L */
    public void mo2585L() {
    }

    /* renamed from: M */
    public void mo2586M() {
    }

    /* renamed from: N */
    public void mo2587N() {
    }

    /* renamed from: I */
    public void mo2581I(boolean z8, boolean z9) {
    }

    /* renamed from: J */
    public void mo1087J(long j8, boolean z8) {
    }

    @Override // p279g2.InterfaceC7455p0
    /* renamed from: s */
    public void mo2614s(int i8, Object obj) {
    }

    /* renamed from: O */
    public void mo1088O(C4711s[] c4711sArr, long j8, long j9, C0039H c0039h) {
    }
}
