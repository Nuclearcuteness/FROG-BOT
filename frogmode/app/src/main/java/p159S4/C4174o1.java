package p159S4;

import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;

/* renamed from: S4.o1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4174o1 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f15604m = 1;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5040a f15605n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5042c f15606o;

    public /* synthetic */ C4174o1(InterfaceC5040a interfaceC5040a, InterfaceC5042c interfaceC5042c) {
        this.f15605n = interfaceC5040a;
        this.f15606o = interfaceC5042c;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f15604m) {
            case 0:
                this.f15606o.mo350c("");
                this.f15605n.mo15a();
                break;
            default:
                this.f15605n.mo15a();
                this.f15606o.mo350c(null);
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C4174o1(InterfaceC5042c interfaceC5042c, InterfaceC5040a interfaceC5040a) {
        this.f15606o = interfaceC5042c;
        this.f15605n = interfaceC5040a;
    }
}
