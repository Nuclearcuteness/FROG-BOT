package p329l5;

import java.util.ArrayList;
import java.util.Locale;
import p041E6.C0900B;
import p117N4.C3172c;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p195W6.AbstractC5444k;
import p437y4.C12117A1;
import p437y4.C12144J1;
import p437y4.EnumC12147K1;

/* renamed from: l5.j0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C9907j0 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f42261m;

    /* renamed from: n */
    public final /* synthetic */ Object f42262n;

    public /* synthetic */ C9907j0(int i8, Object obj) {
        this.f42261m = i8;
        this.f42262n = obj;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        C0900B c0900b = C0900B.f3255a;
        Object obj4 = this.f42262n;
        switch (this.f42261m) {
            case 0:
                C3172c c3172c = (C3172c) obj;
                ((Long) obj3).getClass();
                AbstractC5444k.m9028h(c3172c, "failure");
                AbstractC5444k.m9028h((String) obj2, "<unused var>");
                ((InterfaceC5042c) obj4).mo350c(c3172c.m5556e(null));
                break;
            default:
                C12117A1 c12117a1 = (C12117A1) obj;
                EnumC12147K1 enumC12147K1 = (EnumC12147K1) obj2;
                long longValue = ((Long) obj3).longValue();
                AbstractC5444k.m9028h(c12117a1, "candidate");
                AbstractC5444k.m9028h(enumC12147K1, "outcome");
                String str = c12117a1.f51131a;
                String route = c12117a1.f51133c.getRoute();
                String lowerCase = enumC12147K1.name().toLowerCase(Locale.ROOT);
                AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
                ((ArrayList) obj4).add(str + ":" + route + ":" + lowerCase + ":" + longValue);
                C12144J1 c12144j1 = C12144J1.f51226a;
                C12144J1.m19372e(longValue, str, enumC12147K1 == EnumC12147K1.f51240m);
                break;
        }
        return c0900b;
    }
}
