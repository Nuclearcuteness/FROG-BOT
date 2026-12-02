package p247c4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p125O4.C3291K0;
import p210Y3.C5755l;
import p322k7.InterfaceC9517h;
import p322k7.InterfaceC9519i;

/* renamed from: c4.u */
/* loaded from: classes3.dex */
public final class C6512u implements InterfaceC9517h {

    /* renamed from: m */
    public final /* synthetic */ int f26301m;

    /* renamed from: n */
    public final /* synthetic */ C5755l f26302n;

    public /* synthetic */ C6512u(C5755l c5755l, int i8) {
        this.f26301m = i8;
        this.f26302n = c5755l;
    }

    @Override // p322k7.InterfaceC9517h
    /* renamed from: b */
    public final Object mo5838b(InterfaceC9519i interfaceC9519i, InterfaceC2717d interfaceC2717d) {
        switch (this.f26301m) {
            case 0:
                Object mo5838b = this.f26302n.mo5838b(new C3291K0(interfaceC9519i, 1), interfaceC2717d);
                if (mo5838b != EnumC2975a.f10724m) {
                    break;
                }
                break;
            default:
                Object mo5838b2 = this.f26302n.mo5838b(new C3291K0(interfaceC9519i, 4), interfaceC2717d);
                if (mo5838b2 != EnumC2975a.f10724m) {
                    break;
                }
                break;
        }
        return C0900B.f3255a;
    }
}
