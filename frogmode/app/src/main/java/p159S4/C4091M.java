package p159S4;

import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;

/* renamed from: S4.M */
/* loaded from: classes3.dex */
public final class C4091M implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f15001m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5042c f15002n;

    /* renamed from: o */
    public final /* synthetic */ C4119V1 f15003o;

    public /* synthetic */ C4091M(InterfaceC5042c interfaceC5042c, C4119V1 c4119v1, int i8) {
        this.f15001m = i8;
        this.f15002n = interfaceC5042c;
        this.f15003o = c4119v1;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f15001m) {
            case 0:
                this.f15002n.mo350c(Integer.valueOf(this.f15003o.f15203a.getId()));
                break;
            case 1:
                this.f15002n.mo350c(Integer.valueOf(this.f15003o.f15203a.getId()));
                break;
            default:
                this.f15002n.mo350c(Integer.valueOf(this.f15003o.f15203a.getId()));
                break;
        }
        return C0900B.f3255a;
    }
}
