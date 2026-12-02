package p159S4;

import p041E6.C0900B;
import p050F6.C1120B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.InterfaceC5122Z;

/* renamed from: S4.l1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4165l1 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f15546m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5042c f15547n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f15548o;

    public /* synthetic */ C4165l1(int i8, InterfaceC5042c interfaceC5042c, InterfaceC5122Z interfaceC5122Z) {
        this.f15546m = i8;
        this.f15547n = interfaceC5042c;
        this.f15548o = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f15546m) {
            case 0:
                this.f15548o.setValue(Boolean.TRUE);
                this.f15547n.mo350c(Boolean.FALSE);
                break;
            default:
                this.f15548o.setValue(Boolean.TRUE);
                this.f15547n.mo350c(C1120B.f3914m);
                break;
        }
        return C0900B.f3255a;
    }
}
