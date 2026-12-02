package p003A2;

import p262e2.C6939f;
import p403u3.C11272S;

/* renamed from: A2.y0 */
/* loaded from: classes3.dex */
public final class C0106y0 implements InterfaceC0088p0 {

    /* renamed from: m */
    public final InterfaceC0088p0 f410m;

    /* renamed from: n */
    public final long f411n;

    public C0106y0(InterfaceC0088p0 interfaceC0088p0, long j8) {
        this.f410m = interfaceC0088p0;
        this.f411n = j8;
    }

    @Override // p003A2.InterfaceC0088p0
    /* renamed from: c */
    public final void mo177c() {
        this.f410m.mo177c();
    }

    @Override // p003A2.InterfaceC0088p0
    /* renamed from: e */
    public final boolean mo178e() {
        return this.f410m.mo178e();
    }

    @Override // p003A2.InterfaceC0088p0
    /* renamed from: i */
    public final int mo179i(C11272S c11272s, C6939f c6939f, int i8) {
        int mo179i = this.f410m.mo179i(c11272s, c6939f, i8);
        if (mo179i == -4) {
            c6939f.f27788s += this.f411n;
        }
        return mo179i;
    }

    @Override // p003A2.InterfaceC0088p0
    /* renamed from: w */
    public final int mo180w(long j8) {
        return this.f410m.mo180w(j8 - this.f411n);
    }
}
