package p159S4;

import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;

/* renamed from: S4.p1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4177p1 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f15612m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5042c f15613n;

    /* renamed from: o */
    public final /* synthetic */ int f15614o;

    public /* synthetic */ C4177p1(int i8, int i9, InterfaceC5042c interfaceC5042c) {
        this.f15612m = i9;
        this.f15613n = interfaceC5042c;
        this.f15614o = i8;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f15612m) {
            case 0:
                this.f15613n.mo350c(Integer.valueOf(this.f15614o));
                break;
            case 1:
                this.f15613n.mo350c(Integer.valueOf(this.f15614o - 1));
                break;
            case 2:
                this.f15613n.mo350c(Integer.valueOf(this.f15614o + 1));
                break;
            case 3:
                this.f15613n.mo350c(Integer.valueOf(this.f15614o));
                break;
            default:
                int i8 = this.f15614o;
                if (i8 < 2) {
                    i8 = 2;
                }
                this.f15613n.mo350c(Integer.valueOf(i8));
                break;
        }
        return C0900B.f3255a;
    }
}
