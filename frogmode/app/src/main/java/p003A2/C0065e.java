package p003A2;

import java.util.ArrayList;
import java.util.List;
import p029D2.InterfaceC0583x;
import p172U1.AbstractC4668T;
import p172U1.C4711s;
import p199X1.AbstractC5617G;
import p279g2.C7398A0;
import p279g2.C7415Q;

/* renamed from: A2.e */
/* loaded from: classes3.dex */
public final class C0065e implements InterfaceC0037F, InterfaceC0036E {

    /* renamed from: m */
    public final InterfaceC0037F f167m;

    /* renamed from: n */
    public InterfaceC0036E f168n;

    /* renamed from: o */
    public C0063d[] f169o = new C0063d[0];

    /* renamed from: p */
    public long f170p;

    /* renamed from: q */
    public long f171q;

    /* renamed from: r */
    public long f172r;

    /* renamed from: s */
    public C0071h f173s;

    public C0065e(InterfaceC0037F interfaceC0037F, boolean z8, long j8, long j9) {
        this.f167m = interfaceC0037F;
        this.f170p = z8 ? j8 : -9223372036854775807L;
        this.f171q = j8;
        this.f172r = j9;
    }

    /* renamed from: a */
    public final boolean m231a() {
        return this.f170p != -9223372036854775807L;
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: b */
    public final long mo69b(long j8, C7398A0 c7398a0) {
        long j9 = this.f171q;
        if (j8 == j9) {
            return j9;
        }
        long m9300j = AbstractC5617G.m9300j(c7398a0.f30316a, 0L, j8 - j9);
        long j10 = this.f172r;
        long m9300j2 = AbstractC5617G.m9300j(c7398a0.f30317b, 0L, j10 == Long.MIN_VALUE ? Long.MAX_VALUE : j10 - j8);
        if (m9300j != c7398a0.f30316a || m9300j2 != c7398a0.f30317b) {
            c7398a0 = new C7398A0(m9300j, m9300j2);
        }
        return this.f167m.mo69b(j8, c7398a0);
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: d */
    public final void mo70d(InterfaceC0036E interfaceC0036E, long j8) {
        this.f168n = interfaceC0036E;
        this.f167m.mo70d(this, j8);
    }

    @Override // p003A2.InterfaceC0092r0
    /* renamed from: f */
    public final boolean mo156f() {
        return this.f167m.mo156f();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0079  */
    @Override // p003A2.InterfaceC0037F
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long mo71g(InterfaceC0583x[] interfaceC0583xArr, boolean[] zArr, InterfaceC0088p0[] interfaceC0088p0Arr, boolean[] zArr2, long j8) {
        long j9;
        int i8;
        this.f169o = new C0063d[interfaceC0088p0Arr.length];
        InterfaceC0088p0[] interfaceC0088p0Arr2 = new InterfaceC0088p0[interfaceC0088p0Arr.length];
        for (int i9 = 0; i9 < interfaceC0088p0Arr.length; i9++) {
            C0063d[] c0063dArr = this.f169o;
            C0063d c0063d = (C0063d) interfaceC0088p0Arr[i9];
            c0063dArr[i9] = c0063d;
            interfaceC0088p0Arr2[i9] = c0063d != null ? c0063d.f159m : null;
        }
        long mo71g = this.f167m.mo71g(interfaceC0583xArr, zArr, interfaceC0088p0Arr2, zArr2, j8);
        long j10 = this.f172r;
        long max = Math.max(mo71g, j8);
        if (j10 != Long.MIN_VALUE) {
            max = Math.min(max, j10);
        }
        if (m231a()) {
            if (mo71g >= j8) {
                if (mo71g != 0) {
                    for (InterfaceC0583x interfaceC0583x : interfaceC0583xArr) {
                        if (interfaceC0583x != null) {
                            C4711s mo146m = interfaceC0583x.mo146m();
                            if (!AbstractC4668T.m7726a(mo146m.f18564n, mo146m.f18561k)) {
                            }
                        }
                    }
                }
            }
            j9 = max;
            this.f170p = j9;
            for (i8 = 0; i8 < interfaceC0088p0Arr.length; i8++) {
                InterfaceC0088p0 interfaceC0088p0 = interfaceC0088p0Arr2[i8];
                if (interfaceC0088p0 == null) {
                    this.f169o[i8] = null;
                } else {
                    C0063d[] c0063dArr2 = this.f169o;
                    C0063d c0063d2 = c0063dArr2[i8];
                    if (c0063d2 == null || c0063d2.f159m != interfaceC0088p0) {
                        c0063dArr2[i8] = new C0063d(this, interfaceC0088p0);
                    }
                }
                interfaceC0088p0Arr[i8] = this.f169o[i8];
            }
            return max;
        }
        j9 = -9223372036854775807L;
        this.f170p = j9;
        while (i8 < interfaceC0088p0Arr.length) {
        }
        return max;
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: h */
    public final List mo72h(ArrayList arrayList) {
        return this.f167m.mo72h(arrayList);
    }

    @Override // p003A2.InterfaceC0092r0
    /* renamed from: j */
    public final boolean mo157j(C7415Q c7415q) {
        return this.f167m.mo157j(c7415q);
    }

    @Override // p003A2.InterfaceC0036E
    /* renamed from: k */
    public final void mo68k(InterfaceC0037F interfaceC0037F) {
        if (this.f173s != null) {
            return;
        }
        InterfaceC0036E interfaceC0036E = this.f168n;
        interfaceC0036E.getClass();
        interfaceC0036E.mo68k(this);
    }

    @Override // p003A2.InterfaceC0092r0
    /* renamed from: l */
    public final long mo158l() {
        long mo158l = this.f167m.mo158l();
        if (mo158l != Long.MIN_VALUE) {
            long j8 = this.f172r;
            if (j8 == Long.MIN_VALUE || mo158l < j8) {
                return mo158l;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: m */
    public final long mo73m() {
        if (m231a()) {
            long j8 = this.f170p;
            this.f170p = -9223372036854775807L;
            long mo73m = mo73m();
            return mo73m != -9223372036854775807L ? mo73m : j8;
        }
        long mo73m2 = this.f167m.mo73m();
        if (mo73m2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        long j9 = this.f171q;
        long j10 = this.f172r;
        long max = Math.max(mo73m2, j9);
        return j10 != Long.MIN_VALUE ? Math.min(max, j10) : max;
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: o */
    public final C0031B0 mo74o() {
        return this.f167m.mo74o();
    }

    @Override // p003A2.InterfaceC0092r0
    /* renamed from: p */
    public final long mo159p() {
        long mo159p = this.f167m.mo159p();
        if (mo159p != Long.MIN_VALUE) {
            long j8 = this.f172r;
            if (j8 == Long.MIN_VALUE || mo159p < j8) {
                return mo159p;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: r */
    public final void mo75r() {
        C0071h c0071h = this.f173s;
        if (c0071h != null) {
            throw c0071h;
        }
        this.f167m.mo75r();
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: s */
    public final void mo76s(long j8, boolean z8) {
        this.f167m.mo76s(j8, z8);
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: t */
    public final long mo77t(long j8) {
        this.f170p = -9223372036854775807L;
        for (C0063d c0063d : this.f169o) {
            if (c0063d != null) {
                c0063d.f160n = false;
            }
        }
        long mo77t = this.f167m.mo77t(j8);
        long j9 = this.f171q;
        long j10 = this.f172r;
        long max = Math.max(mo77t, j9);
        return j10 != Long.MIN_VALUE ? Math.min(max, j10) : max;
    }

    @Override // p003A2.InterfaceC0092r0
    /* renamed from: u */
    public final void mo160u(long j8) {
        this.f167m.mo160u(j8);
    }

    @Override // p003A2.InterfaceC0090q0
    /* renamed from: v */
    public final void mo161v(InterfaceC0092r0 interfaceC0092r0) {
        InterfaceC0036E interfaceC0036E = this.f168n;
        interfaceC0036E.getClass();
        interfaceC0036E.mo161v(this);
    }
}
