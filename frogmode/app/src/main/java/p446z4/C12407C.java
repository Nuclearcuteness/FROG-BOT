package p446z4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p449z7.C12501v;

/* renamed from: z4.C */
/* loaded from: classes3.dex */
public final class C12407C extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ C12501v f52373q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12407C(C12501v c12501v, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f52373q = c12501v;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C12407C) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C12407C(this.f52373q, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C12414J c12414j = C12414J.f52388a;
        return C12414J.m19658h("https://api.simkl.com/oauth2/token", this.f52373q);
    }
}
