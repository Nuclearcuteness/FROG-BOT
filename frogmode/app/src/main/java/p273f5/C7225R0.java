package p273f5;

import java.util.List;
import p031D4.C0624m;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p100L4.C2880c2;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5136g0;
import p293h7.InterfaceC7631D;

/* renamed from: f5.R0 */
/* loaded from: classes3.dex */
public final class C7225R0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f29356q;

    /* renamed from: r */
    public final /* synthetic */ C5136g0 f29357r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7225R0(C5136g0 c5136g0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f29357r = c5136g0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7225R0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C7225R0(this.f29357r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f29356q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C2880c2 c2880c2 = C2880c2.f10210a;
            C2880c2.m5159d0(C2880c2.f10183U2, false, C2880c2.f10325u0);
            C0624m c0624m = C0624m.f2214a;
            this.f29356q = 1;
            if (C0624m.m1478j(this) == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        List list = AbstractC7277l1.f29576a;
        this.f29357r.setValue("Discord disconnected");
        return C0900B.f3255a;
    }
}
