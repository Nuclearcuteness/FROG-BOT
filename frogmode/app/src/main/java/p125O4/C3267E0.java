package p125O4;

import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p322k7.C9497U;
import p322k7.InterfaceC9517h;
import p322k7.InterfaceC9519i;

/* renamed from: O4.E0 */
/* loaded from: classes3.dex */
public final class C3267E0 implements InterfaceC9517h {

    /* renamed from: m */
    public final /* synthetic */ int f11791m;

    /* renamed from: n */
    public final /* synthetic */ C9497U f11792n;

    /* renamed from: o */
    public final /* synthetic */ String f11793o;

    public /* synthetic */ C3267E0(C9497U c9497u, String str, int i8) {
        this.f11791m = i8;
        this.f11792n = c9497u;
        this.f11793o = str;
    }

    @Override // p322k7.InterfaceC9517h
    /* renamed from: b */
    public final Object mo5838b(InterfaceC9519i interfaceC9519i, InterfaceC2717d interfaceC2717d) {
        switch (this.f11791m) {
            case 0:
                this.f11792n.mo5838b(new C3263D0(interfaceC9519i, this.f11793o, 0), interfaceC2717d);
                break;
            default:
                this.f11792n.mo5838b(new C3263D0(interfaceC9519i, this.f11793o, 1), interfaceC2717d);
                break;
        }
        return EnumC2975a.f10724m;
    }
}
