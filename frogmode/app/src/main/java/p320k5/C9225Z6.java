package p320k5;

import p041E6.C0900B;
import p091K4.C1995A1;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: k5.Z6 */
/* loaded from: classes3.dex */
public final class C9225Z6 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ String f38876q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9225Z6(String str, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f38876q = str;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C9225Z6 c9225z6 = (C9225Z6) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c9225z6.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9225Z6(this.f38876q, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C9235a7 c9235a7 = C9235a7.f38924a;
        C9235a7.m15387b(new C1995A1(this.f38876q, 29));
        return C0900B.f3255a;
    }
}
