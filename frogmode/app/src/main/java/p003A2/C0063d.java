package p003A2;

import p172U1.C4709r;
import p172U1.C4711s;
import p262e2.C6939f;
import p403u3.C11272S;

/* renamed from: A2.d */
/* loaded from: classes3.dex */
public final class C0063d implements InterfaceC0088p0 {

    /* renamed from: m */
    public final InterfaceC0088p0 f159m;

    /* renamed from: n */
    public boolean f160n;

    /* renamed from: o */
    public final /* synthetic */ C0065e f161o;

    public C0063d(C0065e c0065e, InterfaceC0088p0 interfaceC0088p0) {
        this.f161o = c0065e;
        this.f159m = interfaceC0088p0;
    }

    @Override // p003A2.InterfaceC0088p0
    /* renamed from: c */
    public final void mo177c() {
        this.f159m.mo177c();
    }

    @Override // p003A2.InterfaceC0088p0
    /* renamed from: e */
    public final boolean mo178e() {
        return !this.f161o.m231a() && this.f159m.mo178e();
    }

    @Override // p003A2.InterfaceC0088p0
    /* renamed from: i */
    public final int mo179i(C11272S c11272s, C6939f c6939f, int i8) {
        C0065e c0065e = this.f161o;
        if (c0065e.m231a()) {
            return -3;
        }
        if (this.f160n) {
            c6939f.f22682n = 4;
            return -4;
        }
        long mo159p = c0065e.mo159p();
        int mo179i = this.f159m.mo179i(c11272s, c6939f, i8);
        if (mo179i != -5) {
            long j8 = c0065e.f172r;
            if (j8 == Long.MIN_VALUE || ((mo179i != -4 || c6939f.f27788s < j8) && !(mo179i == -3 && mo159p == Long.MIN_VALUE && !c6939f.f27787r))) {
                return mo179i;
            }
            c6939f.mo12234f();
            c6939f.f22682n = 4;
            this.f160n = true;
            return -4;
        }
        C4711s c4711s = (C4711s) c11272s.f47927o;
        c4711s.getClass();
        int i9 = c4711s.f18544J;
        int i10 = c4711s.f18543I;
        if (i10 == 0 && i9 == 0) {
            return -5;
        }
        if (c0065e.f171q != 0) {
            i10 = 0;
        }
        if (c0065e.f172r != Long.MIN_VALUE) {
            i9 = 0;
        }
        C4709r m7810a = c4711s.m7810a();
        m7810a.f18461H = i10;
        m7810a.f18462I = i9;
        c11272s.f47927o = new C4711s(m7810a);
        return -5;
    }

    @Override // p003A2.InterfaceC0088p0
    /* renamed from: w */
    public final int mo180w(long j8) {
        if (this.f161o.m231a()) {
            return -3;
        }
        return this.f159m.mo180w(j8);
    }
}
