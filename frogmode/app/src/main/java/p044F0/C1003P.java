package p044F0;

import p062H0.InterfaceC1416x;
import p186V6.InterfaceC5042c;
import p244c1.C6457l;
import p295i0.AbstractC7737p;

/* renamed from: F0.P */
/* loaded from: classes3.dex */
public final class C1003P extends AbstractC7737p implements InterfaceC1416x {

    /* renamed from: A */
    public long f3634A;

    /* renamed from: z */
    public InterfaceC5042c f3635z;

    @Override // p295i0.AbstractC7737p
    /* renamed from: n0 */
    public final boolean mo881n0() {
        return true;
    }

    @Override // p062H0.InterfaceC1416x
    /* renamed from: r */
    public final /* synthetic */ void mo882r(InterfaceC1041r interfaceC1041r) {
    }

    @Override // p062H0.InterfaceC1416x
    /* renamed from: s */
    public final void mo883s(long j8) {
        if (C6457l.m11147a(this.f3634A, j8)) {
            return;
        }
        this.f3635z.mo350c(new C6457l(j8));
        this.f3634A = j8;
    }
}
