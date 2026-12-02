package p300i5;

import java.util.List;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p100L4.C2880c2;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5136g0;
import p293h7.InterfaceC7631D;
import p322k7.C9528m0;
import p396t3.C11122w;

/* renamed from: i5.Q4 */
/* loaded from: classes3.dex */
public final class C7956Q4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C11122w f33236q;

    /* renamed from: r */
    public int f33237r;

    /* renamed from: s */
    public final /* synthetic */ boolean f33238s;

    /* renamed from: t */
    public final /* synthetic */ C5136g0 f33239t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7956Q4(boolean z8, C5136g0 c5136g0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f33238s = z8;
        this.f33239t = c5136g0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7956Q4) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C7956Q4(this.f33238s, this.f33239t, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C11122w c11122w;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f33237r;
        C0900B c0900b = C0900B.f3255a;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            List list = AbstractC8276x5.f35673a;
            C11122w c11122w2 = (C11122w) this.f33239t.getValue();
            if (c11122w2 != null) {
                C2880c2 c2880c2 = C2880c2.f10210a;
                this.f33236q = c11122w2;
                this.f33237r = 1;
                if (C2880c2.m5164g(this) == enumC2975a) {
                    return enumC2975a;
                }
                c11122w = c11122w2;
            }
            return c0900b;
        }
        if (i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c11122w = this.f33236q;
        AbstractC4759u.m7881Y(obj);
        float floatValue = ((Number) ((C9528m0) C2880c2.f10105F.f40064m).getValue()).floatValue();
        List list2 = AbstractC8276x5.f35673a;
        if (this.f33238s) {
            floatValue = 1.0f;
        }
        if (c11122w.mo5718k().f18258a != floatValue) {
            c11122w.mo5706e(floatValue);
            C3057n0.f11008a.m5415e("PlayerSurface default playback speed=" + floatValue);
            return c0900b;
        }
        return c0900b;
    }
}
