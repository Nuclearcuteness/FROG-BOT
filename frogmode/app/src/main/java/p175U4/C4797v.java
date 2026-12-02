package p175U4;

import java.util.Set;
import p041E6.C0900B;
import p050F6.AbstractC1130L;
import p125O4.C3356a2;
import p186V6.InterfaceC5040a;
import p188W.InterfaceC5122Z;

/* renamed from: U4.v */
/* loaded from: classes3.dex */
public final class C4797v implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f19017m;

    /* renamed from: n */
    public final /* synthetic */ C3356a2 f19018n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f19019o;

    public /* synthetic */ C4797v(C3356a2 c3356a2, InterfaceC5122Z interfaceC5122Z, int i8) {
        this.f19017m = i8;
        this.f19018n = c3356a2;
        this.f19019o = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        C0900B c0900b = C0900B.f3255a;
        C3356a2 c3356a2 = this.f19018n;
        InterfaceC5122Z interfaceC5122Z = this.f19019o;
        switch (this.f19017m) {
            case 0:
                float f8 = AbstractC4775K.f18913a;
                Set set = (Set) interfaceC5122Z.getValue();
                String str = c3356a2.f12094a;
                interfaceC5122Z.setValue(set.contains(str) ? AbstractC1130L.m2240S((Set) interfaceC5122Z.getValue(), str) : AbstractC1130L.m2243V((Set) interfaceC5122Z.getValue(), str));
                break;
            case 1:
                float f9 = AbstractC4775K.f18913a;
                interfaceC5122Z.setValue(c3356a2.f12094a);
                break;
            default:
                interfaceC5122Z.setValue(c3356a2);
                break;
        }
        return c0900b;
    }
}
