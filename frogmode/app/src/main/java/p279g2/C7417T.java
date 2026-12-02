package p279g2;

import android.util.Pair;
import p003A2.C0031B0;
import p003A2.C0039H;
import p003A2.C0065e;
import p003A2.C0099v;
import p003A2.C0107z;
import p003A2.InterfaceC0088p0;
import p029D2.AbstractC0558D;
import p029D2.C0559E;
import p029D2.InterfaceC0583x;
import p037E2.C0723e;
import p129P.AbstractC3489c;
import p172U1.AbstractC4706p0;
import p199X1.AbstractC5622e;

/* renamed from: g2.T */
/* loaded from: classes3.dex */
public final class C7417T {

    /* renamed from: a */
    public final Object f30488a;

    /* renamed from: b */
    public final Object f30489b;

    /* renamed from: c */
    public final InterfaceC0088p0[] f30490c;

    /* renamed from: d */
    public boolean f30491d;

    /* renamed from: e */
    public boolean f30492e;

    /* renamed from: f */
    public boolean f30493f;

    /* renamed from: g */
    public C7418U f30494g;

    /* renamed from: h */
    public boolean f30495h;

    /* renamed from: i */
    public final boolean[] f30496i;

    /* renamed from: j */
    public final InterfaceC7465u0[] f30497j;

    /* renamed from: k */
    public final AbstractC0558D f30498k;

    /* renamed from: l */
    public final C7435f0 f30499l;

    /* renamed from: m */
    public C7417T f30500m;

    /* renamed from: n */
    public C0031B0 f30501n;

    /* renamed from: o */
    public C0559E f30502o;

    /* renamed from: p */
    public long f30503p;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [A2.e] */
    public C7417T(InterfaceC7465u0[] interfaceC7465u0Arr, long j8, AbstractC0558D abstractC0558D, C0723e c0723e, C7435f0 c7435f0, C7418U c7418u, C0559E c0559e) {
        this.f30497j = interfaceC7465u0Arr;
        this.f30503p = j8;
        this.f30498k = abstractC0558D;
        this.f30499l = c7435f0;
        C0039H c0039h = c7418u.f30504a;
        this.f30489b = c0039h.f77a;
        this.f30494g = c7418u;
        this.f30501n = C0031B0.f56d;
        this.f30502o = c0559e;
        this.f30490c = new InterfaceC0088p0[interfaceC7465u0Arr.length];
        this.f30496i = new boolean[interfaceC7465u0Arr.length];
        c7435f0.getClass();
        int i8 = C7459r0.f30745n;
        Pair pair = (Pair) c0039h.f77a;
        Object obj = pair.first;
        C0039H m84a = c0039h.m84a(pair.second);
        C7433e0 c7433e0 = (C7433e0) c7435f0.f30598d.get(obj);
        c7433e0.getClass();
        c7435f0.f30601g.add(c7433e0);
        C7431d0 c7431d0 = (C7431d0) c7435f0.f30600f.get(c7433e0);
        if (c7431d0 != null) {
            c7431d0.f30561a.m167f(c7431d0.f30562b);
        }
        c7433e0.f30574c.add(m84a);
        C0107z mo51c = c7433e0.f30572a.mo51c(m84a, c0723e, c7418u.f30505b);
        c7435f0.f30597c.put(mo51c, c7433e0);
        c7435f0.m12933c();
        long j9 = c7418u.f30507d;
        this.f30488a = j9 != -9223372036854775807L ? new C0065e(mo51c, !c7418u.f30509f, 0L, j9) : mo51c;
    }

    /* JADX WARN: Type inference failed for: r9v0, types: [A2.F, java.lang.Object] */
    /* renamed from: a */
    public final long m12891a(C0559E c0559e, long j8, boolean z8, boolean[] zArr) {
        InterfaceC7465u0[] interfaceC7465u0Arr;
        InterfaceC0088p0[] interfaceC0088p0Arr;
        int i8 = 0;
        while (true) {
            boolean z9 = true;
            if (i8 >= c0559e.f1945a) {
                break;
            }
            if (z8 || !c0559e.m1381a(this.f30502o, i8)) {
                z9 = false;
            }
            this.f30496i[i8] = z9;
            i8++;
        }
        int i9 = 0;
        while (true) {
            interfaceC7465u0Arr = this.f30497j;
            int length = interfaceC7465u0Arr.length;
            interfaceC0088p0Arr = this.f30490c;
            if (i9 >= length) {
                break;
            }
            if (interfaceC7465u0Arr[i9].mo5968i() == -2) {
                interfaceC0088p0Arr[i9] = null;
            }
            i9++;
        }
        m12892b();
        this.f30502o = c0559e;
        m12893c();
        long mo71g = this.f30488a.mo71g(c0559e.f1947c, this.f30496i, this.f30490c, zArr, j8);
        for (int i10 = 0; i10 < interfaceC7465u0Arr.length; i10++) {
            if (interfaceC7465u0Arr[i10].mo5968i() == -2 && this.f30502o.m1382b(i10)) {
                interfaceC0088p0Arr[i10] = new C0099v();
            }
        }
        this.f30493f = false;
        for (int i11 = 0; i11 < interfaceC0088p0Arr.length; i11++) {
            if (interfaceC0088p0Arr[i11] != null) {
                AbstractC3489c.m6426F(c0559e.m1382b(i11));
                if (interfaceC7465u0Arr[i11].mo5968i() != -2) {
                    this.f30493f = true;
                }
            } else {
                AbstractC3489c.m6426F(c0559e.f1947c[i11] == null);
            }
        }
        return mo71g;
    }

    /* renamed from: b */
    public final void m12892b() {
        if (this.f30500m != null) {
            return;
        }
        int i8 = 0;
        while (true) {
            C0559E c0559e = this.f30502o;
            if (i8 >= c0559e.f1945a) {
                return;
            }
            boolean m1382b = c0559e.m1382b(i8);
            InterfaceC0583x interfaceC0583x = this.f30502o.f1947c[i8];
            if (m1382b && interfaceC0583x != null) {
                interfaceC0583x.mo135b();
            }
            i8++;
        }
    }

    /* renamed from: c */
    public final void m12893c() {
        if (this.f30500m != null) {
            return;
        }
        int i8 = 0;
        while (true) {
            C0559E c0559e = this.f30502o;
            if (i8 >= c0559e.f1945a) {
                return;
            }
            boolean m1382b = c0559e.m1382b(i8);
            InterfaceC0583x interfaceC0583x = this.f30502o.f1947c[i8];
            if (m1382b && interfaceC0583x != null) {
                interfaceC0583x.mo139f();
            }
            i8++;
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [A2.r0, java.lang.Object] */
    /* renamed from: d */
    public final long m12894d() {
        if (!this.f30492e) {
            return this.f30494g.f30505b;
        }
        long mo159p = this.f30493f ? this.f30488a.mo159p() : Long.MIN_VALUE;
        return mo159p == Long.MIN_VALUE ? this.f30494g.f30508e : mo159p;
    }

    /* renamed from: e */
    public final long m12895e() {
        return this.f30494g.f30505b + this.f30503p;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [A2.F, java.lang.Object] */
    /* renamed from: f */
    public final void m12896f(float f8, AbstractC4706p0 abstractC4706p0, boolean z8) {
        this.f30492e = true;
        this.f30501n = this.f30488a.mo74o();
        C0559E m12900j = m12900j(f8, abstractC4706p0, z8);
        C7418U c7418u = this.f30494g;
        long j8 = c7418u.f30505b;
        long j9 = c7418u.f30508e;
        if (j9 != -9223372036854775807L && j8 >= j9) {
            j8 = Math.max(0L, j9 - 1);
        }
        long m12891a = m12891a(m12900j, j8, false, new boolean[this.f30497j.length]);
        long j10 = this.f30503p;
        C7418U c7418u2 = this.f30494g;
        this.f30503p = (c7418u2.f30505b - m12891a) + j10;
        this.f30494g = c7418u2.m12903b(m12891a);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [A2.r0, java.lang.Object] */
    /* renamed from: g */
    public final boolean m12897g() {
        if (this.f30492e) {
            return !this.f30493f || this.f30488a.mo159p() == Long.MIN_VALUE;
        }
        return false;
    }

    /* renamed from: h */
    public final boolean m12898h() {
        if (this.f30492e) {
            return m12897g() || m12894d() - this.f30494g.f30505b >= -9223372036854775807L;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [A2.F, java.lang.Object] */
    /* renamed from: i */
    public final void m12899i() {
        m12892b();
        ?? r02 = this.f30488a;
        try {
            boolean z8 = r02 instanceof C0065e;
            C7435f0 c7435f0 = this.f30499l;
            if (z8) {
                c7435f0.m12936f(((C0065e) r02).f167m);
            } else {
                c7435f0.m12936f(r02);
            }
        } catch (RuntimeException e3) {
            AbstractC5622e.m9358e("MediaPeriodHolder", "Period release failed.", e3);
        }
    }

    /* renamed from: j */
    public final C0559E m12900j(float f8, AbstractC4706p0 abstractC4706p0, boolean z8) {
        InterfaceC0583x[] interfaceC0583xArr;
        C0031B0 c0031b0 = this.f30501n;
        C7418U c7418u = this.f30494g;
        AbstractC0558D abstractC0558D = this.f30498k;
        InterfaceC7465u0[] interfaceC7465u0Arr = this.f30497j;
        C0559E mo1371g = abstractC0558D.mo1371g(interfaceC7465u0Arr, c0031b0, c7418u.f30504a, abstractC4706p0);
        int i8 = 0;
        while (true) {
            int i9 = mo1371g.f1945a;
            interfaceC0583xArr = mo1371g.f1947c;
            if (i8 >= i9) {
                break;
            }
            if (mo1371g.m1382b(i8)) {
                if (interfaceC0583xArr[i8] == null && interfaceC7465u0Arr[i8].mo5968i() != -2) {
                    r5 = false;
                }
                AbstractC3489c.m6426F(r5);
            } else {
                AbstractC3489c.m6426F(interfaceC0583xArr[i8] == null);
            }
            i8++;
        }
        for (InterfaceC0583x interfaceC0583x : interfaceC0583xArr) {
            if (interfaceC0583x != null) {
                interfaceC0583x.mo150q(f8);
                interfaceC0583x.mo136c(z8);
            }
        }
        return mo1371g;
    }

    /* renamed from: k */
    public final void m12901k() {
        Object obj = this.f30488a;
        if (obj instanceof C0065e) {
            long j8 = this.f30494g.f30507d;
            if (j8 == -9223372036854775807L) {
                j8 = Long.MIN_VALUE;
            }
            C0065e c0065e = (C0065e) obj;
            c0065e.f171q = 0L;
            c0065e.f172r = j8;
        }
    }
}
