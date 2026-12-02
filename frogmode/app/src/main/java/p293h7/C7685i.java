package p293h7;

import p186V6.InterfaceC5042c;

/* renamed from: h7.i */
/* loaded from: classes.dex */
public final class C7685i implements InterfaceC7687j {

    /* renamed from: m */
    public final /* synthetic */ int f31515m;

    /* renamed from: n */
    public final Object f31516n;

    public /* synthetic */ C7685i(int i8, Object obj) {
        this.f31515m = i8;
        this.f31516n = obj;
    }

    @Override // p293h7.InterfaceC7687j
    /* renamed from: c */
    public final void mo13290c(Throwable th) {
        switch (this.f31515m) {
            case 0:
                ((InterfaceC5042c) this.f31516n).mo350c(th);
                break;
            default:
                ((InterfaceC7660S) this.f31516n).mo13207a();
                break;
        }
    }

    public final String toString() {
        switch (this.f31515m) {
            case 0:
                return "CancelHandler.UserSupplied[" + ((InterfaceC5042c) this.f31516n).getClass().getSimpleName() + '@' + AbstractC7635F.m13237r(this) + ']';
            default:
                return "DisposeOnCancel[" + ((InterfaceC7660S) this.f31516n) + ']';
        }
    }
}
