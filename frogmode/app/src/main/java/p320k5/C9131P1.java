package p320k5;

import java.util.List;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: k5.P1 */
/* loaded from: classes3.dex */
public final class C9131P1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ C9193W1 f38347q;

    /* renamed from: r */
    public final /* synthetic */ C9199W7 f38348r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9131P1(C9193W1 c9193w1, C9199W7 c9199w7, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f38347q = c9193w1;
        this.f38348r = c9199w7;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C9131P1 c9131p1 = (C9131P1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c9131p1.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9131P1(this.f38347q, this.f38348r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C9199W7 c9199w7 = this.f38348r;
        List list = c9199w7.f38779e;
        C9193W1 c9193w1 = this.f38347q;
        C9193W1.m15330a(c9193w1, list);
        c9193w1.f38717B.setValue(c9199w7);
        return C0900B.f3255a;
    }
}
