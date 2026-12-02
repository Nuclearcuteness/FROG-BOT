package p300i5;

import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;

/* renamed from: i5.e7 */
/* loaded from: classes3.dex */
public final class C8088e7 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f34205m;

    /* renamed from: n */
    public final /* synthetic */ int f34206n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5042c f34207o;

    public /* synthetic */ C8088e7(int i8, int i9, InterfaceC5042c interfaceC5042c) {
        this.f34205m = i9;
        this.f34206n = i8;
        this.f34207o = interfaceC5042c;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f34205m) {
            case 0:
                int i8 = this.f34206n;
                if (i8 >= 0) {
                    this.f34207o.mo350c(Integer.valueOf(i8));
                }
                break;
            case 1:
                int i9 = this.f34206n;
                if (i9 >= 0) {
                    this.f34207o.mo350c(Integer.valueOf(i9));
                }
                break;
            default:
                int i10 = this.f34206n;
                if (i10 >= 0) {
                    this.f34207o.mo350c(Integer.valueOf(i10));
                }
                break;
        }
        return C0900B.f3255a;
    }
}
