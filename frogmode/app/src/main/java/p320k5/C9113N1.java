package p320k5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: k5.N1 */
/* loaded from: classes3.dex */
public final class C9113N1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ C9193W1 f38258q;

    /* renamed from: r */
    public final /* synthetic */ Exception f38259r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9113N1(C9193W1 c9193w1, Exception exc, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f38258q = c9193w1;
        this.f38259r = exc;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C9113N1 c9113n1 = (C9113N1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c9113n1.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9113N1(this.f38258q, this.f38259r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        String message = this.f38259r.getMessage();
        if (message == null) {
            message = "Content source unavailable";
        }
        this.f38258q.f38716A.setValue(message);
        return C0900B.f3255a;
    }
}
