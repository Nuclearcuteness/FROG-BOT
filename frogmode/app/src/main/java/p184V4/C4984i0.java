package p184V4;

import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;

/* renamed from: V4.i0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4984i0 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f20092m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5042c f20093n;

    /* renamed from: o */
    public final /* synthetic */ EnumC4915F0 f20094o;

    public /* synthetic */ C4984i0(InterfaceC5042c interfaceC5042c, EnumC4915F0 enumC4915F0, int i8) {
        this.f20092m = i8;
        this.f20093n = interfaceC5042c;
        this.f20094o = enumC4915F0;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f20092m) {
            case 0:
                this.f20093n.mo350c(this.f20094o);
                break;
            default:
                this.f20093n.mo350c(this.f20094o);
                break;
        }
        return C0900B.f3255a;
    }
}
