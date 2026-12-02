package p329l5;

import p041E6.C0900B;
import p109M4.AbstractC3046i;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.InterfaceC5122Z;

/* renamed from: l5.X6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C9801X6 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f41584m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5122Z f41585n;

    public /* synthetic */ C9801X6(int i8, InterfaceC5122Z interfaceC5122Z) {
        this.f41584m = i8;
        this.f41585n = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f41584m) {
            case 0:
                this.f41585n.setValue(Boolean.TRUE);
                break;
            case 1:
                ((InterfaceC5042c) this.f41585n.getValue()).mo350c(Boolean.FALSE);
                break;
            case 2:
                ((InterfaceC5042c) this.f41585n.getValue()).mo350c(Boolean.FALSE);
                break;
            case 3:
                AbstractC3046i.m5394b();
                this.f41585n.setValue(null);
                break;
            case 4:
                AbstractC3046i.m5394b();
                this.f41585n.setValue(null);
                break;
            default:
                this.f41585n.setValue(Boolean.FALSE);
                break;
        }
        return C0900B.f3255a;
    }
}
