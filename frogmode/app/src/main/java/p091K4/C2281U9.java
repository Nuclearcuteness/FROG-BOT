package p091K4;

import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;

/* renamed from: K4.U9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C2281U9 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f8255m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5042c f8256n;

    /* renamed from: o */
    public final /* synthetic */ String f8257o;

    public /* synthetic */ C2281U9(int i8, String str, InterfaceC5042c interfaceC5042c) {
        this.f8255m = i8;
        this.f8256n = interfaceC5042c;
        this.f8257o = str;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f8255m) {
            case 0:
                break;
            case 1:
                this.f8256n.mo350c(this.f8257o);
                break;
            case 2:
                this.f8256n.mo350c(this.f8257o);
                break;
            default:
                this.f8256n.mo350c(this.f8257o);
                break;
        }
        return C0900B.f3255a;
    }
}
