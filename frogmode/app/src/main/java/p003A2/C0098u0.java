package p003A2;

import p172U1.AbstractC4668T;
import p262e2.C6939f;
import p403u3.C11272S;

/* renamed from: A2.u0 */
/* loaded from: classes3.dex */
public final class C0098u0 implements InterfaceC0088p0 {

    /* renamed from: m */
    public int f371m;

    /* renamed from: n */
    public boolean f372n;

    /* renamed from: o */
    public final /* synthetic */ C0102w0 f373o;

    public C0098u0(C0102w0 c0102w0) {
        this.f373o = c0102w0;
    }

    /* renamed from: a */
    public final void m337a() {
        if (this.f372n) {
            return;
        }
        C0102w0 c0102w0 = this.f373o;
        c0102w0.f382q.m110h(AbstractC4668T.m7734i(c0102w0.f387v.f18564n), c0102w0.f387v, 0, null, 0L);
        this.f372n = true;
    }

    @Override // p003A2.InterfaceC0088p0
    /* renamed from: c */
    public final void mo177c() {
        C0102w0 c0102w0 = this.f373o;
        if (c0102w0.f388w) {
            return;
        }
        c0102w0.f386u.mo1596c();
    }

    @Override // p003A2.InterfaceC0088p0
    /* renamed from: e */
    public final boolean mo178e() {
        return this.f373o.f389x;
    }

    @Override // p003A2.InterfaceC0088p0
    /* renamed from: i */
    public final int mo179i(C11272S c11272s, C6939f c6939f, int i8) {
        m337a();
        C0102w0 c0102w0 = this.f373o;
        boolean z8 = c0102w0.f389x;
        if (z8 && c0102w0.f390y == null) {
            this.f371m = 2;
        }
        int i9 = this.f371m;
        if (i9 == 2) {
            c6939f.m9531b(4);
            return -4;
        }
        if ((i8 & 2) != 0 || i9 == 0) {
            c11272s.f47927o = c0102w0.f387v;
            this.f371m = 1;
            return -5;
        }
        if (!z8) {
            return -3;
        }
        c0102w0.f390y.getClass();
        c6939f.m9531b(1);
        c6939f.f27788s = 0L;
        if ((i8 & 4) == 0) {
            c6939f.m12236h(c0102w0.f391z);
            c6939f.f27786q.put(c0102w0.f390y, 0, c0102w0.f391z);
        }
        if ((i8 & 1) == 0) {
            this.f371m = 2;
        }
        return -4;
    }

    @Override // p003A2.InterfaceC0088p0
    /* renamed from: w */
    public final int mo180w(long j8) {
        m337a();
        if (j8 <= 0 || this.f371m == 2) {
            return 0;
        }
        this.f371m = 2;
        return 1;
    }
}
