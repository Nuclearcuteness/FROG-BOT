package p150R4;

import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p186V6.InterfaceC5042c;
import p188W.C5173z;
import p188W.InterfaceC5113U0;
import p195W6.AbstractC5444k;
import p359p0.C10516Y;
import p420w4.AbstractC11802e0;
import p420w4.EnumC11818m0;
import p445z3.C12363D;

/* renamed from: R4.V */
/* loaded from: classes.dex */
public final /* synthetic */ class C3837V implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f13941m;

    /* renamed from: n */
    public final /* synthetic */ int f13942n;

    /* renamed from: o */
    public final /* synthetic */ Object f13943o;

    public /* synthetic */ C3837V(int i8, Object obj, int i9) {
        this.f13941m = i9;
        this.f13942n = i8;
        this.f13943o = obj;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C0900B c0900b = C0900B.f3255a;
        Object obj2 = this.f13943o;
        int i8 = this.f13942n;
        switch (this.f13941m) {
            case 0:
                C10516Y c10516y = (C10516Y) obj;
                AbstractC5444k.m9028h(c10516y, "$this$placeWithLayer");
                C5173z c5173z = AbstractC3853Z.f14014a;
                c10516y.m16937u(((Number) ((InterfaceC5113U0) obj2).getValue()).floatValue() * (-i8));
                break;
            default:
                EnumC11818m0 enumC11818m0 = (EnumC11818m0) AbstractC1147p.m2302N0(i8 + ((Integer) obj).intValue(), AbstractC11802e0.f50029a);
                if (enumC11818m0 != null) {
                    AbstractC11802e0.m19023h((C12363D) obj2, enumC11818m0.f50063m);
                    break;
                }
                break;
        }
        return c0900b;
    }
}
