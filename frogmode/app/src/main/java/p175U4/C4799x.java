package p175U4;

import p041E6.C0900B;
import p125O4.C3366c2;
import p186V6.InterfaceC5040a;
import p188W.InterfaceC5122Z;

/* renamed from: U4.x */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4799x implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f19023m;

    /* renamed from: n */
    public final /* synthetic */ C3366c2 f19024n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f19025o;

    public /* synthetic */ C4799x(C3366c2 c3366c2, InterfaceC5122Z interfaceC5122Z, int i8) {
        this.f19023m = i8;
        this.f19024n = c3366c2;
        this.f19025o = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        C0900B c0900b = C0900B.f3255a;
        C3366c2 c3366c2 = this.f19024n;
        InterfaceC5122Z interfaceC5122Z = this.f19025o;
        switch (this.f19023m) {
            case 0:
                float f8 = AbstractC4775K.f18913a;
                interfaceC5122Z.setValue(c3366c2);
                break;
            case 1:
                Integer valueOf = Integer.valueOf(c3366c2.f12134a);
                float f9 = AbstractC4775K.f18913a;
                interfaceC5122Z.setValue(valueOf);
                break;
            default:
                float f10 = AbstractC4775K.f18913a;
                interfaceC5122Z.setValue(c3366c2);
                break;
        }
        return c0900b;
    }
}
