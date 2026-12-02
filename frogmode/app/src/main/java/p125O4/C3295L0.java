package p125O4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p322k7.C9497U;
import p322k7.C9528m0;
import p322k7.C9536s;
import p322k7.InterfaceC9517h;
import p322k7.InterfaceC9519i;

/* renamed from: O4.L0 */
/* loaded from: classes3.dex */
public final class C3295L0 implements InterfaceC9517h {

    /* renamed from: m */
    public final /* synthetic */ int f11844m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC9517h f11845n;

    public /* synthetic */ C3295L0(InterfaceC9517h interfaceC9517h, int i8) {
        this.f11844m = i8;
        this.f11845n = interfaceC9517h;
    }

    @Override // p322k7.InterfaceC9517h
    /* renamed from: b */
    public final Object mo5838b(InterfaceC9519i interfaceC9519i, InterfaceC2717d interfaceC2717d) {
        InterfaceC9517h interfaceC9517h = this.f11845n;
        switch (this.f11844m) {
            case 0:
                C3355a1 c3355a1 = C3355a1.f12085a;
                ((C9497U) interfaceC9517h).mo5838b(new C3291K0(interfaceC9519i), interfaceC2717d);
                return EnumC2975a.f10724m;
            case 1:
                Object mo5838b = ((C9536s) interfaceC9517h).mo5838b(new C3291K0(interfaceC9519i, 2), interfaceC2717d);
                return mo5838b == EnumC2975a.f10724m ? mo5838b : C0900B.f3255a;
            default:
                ((C9528m0) interfaceC9517h).mo5838b(new C3291K0(interfaceC9519i, 3), interfaceC2717d);
                return EnumC2975a.f10724m;
        }
    }

    public C3295L0(C9497U c9497u) {
        this.f11844m = 0;
        C3355a1 c3355a1 = C3355a1.f12085a;
        this.f11845n = c9497u;
    }
}
