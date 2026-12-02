package p184V4;

import p039E4.C0799B;
import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p188W.InterfaceC5122Z;
import p359p0.C10505M;

/* renamed from: V4.S */
/* loaded from: classes3.dex */
public final class C4943S implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f19856m;

    /* renamed from: n */
    public final /* synthetic */ C0799B f19857n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f19858o;

    public /* synthetic */ C4943S(C0799B c0799b, InterfaceC5122Z interfaceC5122Z, int i8) {
        this.f19856m = i8;
        this.f19857n = c0799b;
        this.f19858o = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        C0900B c0900b = C0900B.f3255a;
        C0799B c0799b = this.f19857n;
        InterfaceC5122Z interfaceC5122Z = this.f19858o;
        switch (this.f19856m) {
            case 0:
                C10505M c10505m = AbstractC4912E0.f19679a;
                interfaceC5122Z.setValue(c0799b);
                break;
            case 1:
                C10505M c10505m2 = AbstractC4912E0.f19679a;
                interfaceC5122Z.setValue(c0799b);
                break;
            default:
                float f8 = AbstractC4925I1.f19757a;
                interfaceC5122Z.setValue(c0799b);
                break;
        }
        return c0900b;
    }
}
