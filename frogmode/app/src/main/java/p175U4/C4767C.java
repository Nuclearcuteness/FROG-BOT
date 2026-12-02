package p175U4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p125O4.C3356a2;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;

/* renamed from: U4.C */
/* loaded from: classes3.dex */
public final class C4767C extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ C3356a2 f18867q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5122Z f18868r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4767C(C3356a2 c3356a2, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f18867q = c3356a2;
        this.f18868r = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C4767C c4767c = (C4767C) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c4767c.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C4767C(this.f18867q, this.f18868r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        float f8 = AbstractC4775K.f18913a;
        InterfaceC5122Z interfaceC5122Z = this.f18868r;
        if (((String) interfaceC5122Z.getValue()) != null && this.f18867q == null) {
            interfaceC5122Z.setValue(null);
        }
        return C0900B.f3255a;
    }
}
