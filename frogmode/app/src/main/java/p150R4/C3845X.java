package p150R4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5173z;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;

/* renamed from: R4.X */
/* loaded from: classes3.dex */
public final class C3845X extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ C3858a0 f13960q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5122Z f13961r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3845X(C3858a0 c3858a0, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f13960q = c3858a0;
        this.f13961r = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C3845X c3845x = (C3845X) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c3845x.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C3845X(this.f13960q, this.f13961r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        InterfaceC5122Z interfaceC5122Z = this.f13961r;
        C5173z c5173z = AbstractC3853Z.f14014a;
        if (((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
            this.f13960q.m7075c(true);
        }
        return C0900B.f3255a;
    }
}
