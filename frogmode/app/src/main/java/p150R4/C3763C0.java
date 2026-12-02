package p150R4;

import p041E6.C0900B;
import p044F0.InterfaceC1041r;
import p100L4.C2880c2;
import p100L4.C2917m;
import p186V6.InterfaceC5042c;
import p188W.C5128c0;
import p195W6.AbstractC5444k;
import p322k7.C9528m0;
import p350o0.C10333c;

/* renamed from: R4.C0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3763C0 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f13610m;

    /* renamed from: n */
    public final /* synthetic */ C5128c0 f13611n;

    /* renamed from: o */
    public final /* synthetic */ C5128c0 f13612o;

    public /* synthetic */ C3763C0(C5128c0 c5128c0, C5128c0 c5128c02, int i8) {
        this.f13610m = i8;
        this.f13611n = c5128c0;
        this.f13612o = c5128c02;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C0900B c0900b = C0900B.f3255a;
        C5128c0 c5128c0 = this.f13612o;
        C5128c0 c5128c02 = this.f13611n;
        switch (this.f13610m) {
            case 0:
                float f8 = ((C2917m) ((C9528m0) C2880c2.f10350z0.f40064m).getValue()).f10536h;
                float f9 = AbstractC3771E0.f13655a;
                c5128c02.m8387g(f8);
                c5128c0.m8387g(r8.f10535g);
                break;
            default:
                InterfaceC1041r interfaceC1041r = (InterfaceC1041r) obj;
                AbstractC5444k.m9028h(interfaceC1041r, "it");
                c5128c02.m8387g(C10333c.m16534g(interfaceC1041r.mo2090g(0L)));
                c5128c0.m8387g(C10333c.m16533f(interfaceC1041r.mo2090g(0L)));
                break;
        }
        return c0900b;
    }
}
