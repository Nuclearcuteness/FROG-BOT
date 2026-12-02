package p167T4;

import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;

/* renamed from: T4.C */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4528C implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f17496m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5042c f17497n;

    /* renamed from: o */
    public final /* synthetic */ boolean f17498o;

    public /* synthetic */ C4528C(InterfaceC5042c interfaceC5042c, boolean z8, int i8) {
        this.f17496m = i8;
        this.f17497n = interfaceC5042c;
        this.f17498o = z8;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f17496m) {
            case 0:
                this.f17497n.mo350c(Boolean.valueOf(!this.f17498o));
                break;
            case 1:
                this.f17497n.mo350c(Boolean.valueOf(!this.f17498o));
                break;
            case 2:
                this.f17497n.mo350c(Boolean.valueOf(!this.f17498o));
                break;
            default:
                this.f17497n.mo350c(Boolean.valueOf(!this.f17498o));
                break;
        }
        return C0900B.f3255a;
    }
}
