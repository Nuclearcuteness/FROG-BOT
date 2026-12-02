package p219Z4;

import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p293h7.C7703r;

/* renamed from: Z4.A */
/* loaded from: classes3.dex */
public final /* synthetic */ class C5797A implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f22916m;

    /* renamed from: n */
    public final /* synthetic */ C5816U f22917n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5040a f22918o;

    public /* synthetic */ C5797A(C5816U c5816u, InterfaceC5040a interfaceC5040a, int i8) {
        this.f22916m = i8;
        this.f22917n = c5816u;
        this.f22918o = interfaceC5040a;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f22916m) {
            case 0:
                this.f22917n.m9618h();
                this.f22918o.mo15a();
                break;
            case 1:
                this.f22917n.m9618h();
                this.f22918o.mo15a();
                break;
            default:
                C7703r c7703r = this.f22917n.f22959g;
                if (c7703r != null) {
                    c7703r.m13344c0(Boolean.FALSE);
                }
                this.f22918o.mo15a();
                break;
        }
        return C0900B.f3255a;
    }
}
