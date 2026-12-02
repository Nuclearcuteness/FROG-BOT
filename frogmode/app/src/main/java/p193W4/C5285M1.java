package p193W4;

import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p264e5.C6961I0;
import p342n0.EnumC10262u;

/* renamed from: W4.M1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C5285M1 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f21352m;

    /* renamed from: n */
    public final /* synthetic */ C6961I0 f21353n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f21354o;

    public /* synthetic */ C5285M1(C6961I0 c6961i0, InterfaceC5122Z interfaceC5122Z, int i8) {
        this.f21352m = i8;
        this.f21353n = c6961i0;
        this.f21354o = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C0900B c0900b = C0900B.f3255a;
        C6961I0 c6961i0 = this.f21353n;
        InterfaceC5122Z interfaceC5122Z = this.f21354o;
        switch (this.f21352m) {
            case 0:
                Integer num = (Integer) obj;
                num.intValue();
                C5379n2 c5379n2 = (C5379n2) c6961i0.f27924d.get(num);
                if (c5379n2 != null) {
                    int i8 = AbstractC5343e2.f21676c;
                    interfaceC5122Z.setValue(c5379n2);
                    break;
                }
                break;
            default:
                EnumC10262u enumC10262u = (EnumC10262u) obj;
                AbstractC5444k.m9028h(enumC10262u, "it");
                if (((Boolean) interfaceC5122Z.getValue()).booleanValue() && !enumC10262u.m16368b()) {
                    c6961i0.m12259j();
                }
                interfaceC5122Z.setValue(Boolean.valueOf(enumC10262u.m16368b()));
                break;
        }
        return c0900b;
    }
}
