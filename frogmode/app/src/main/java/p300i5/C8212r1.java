package p300i5;

import java.util.Set;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p100L4.C2880c2;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5128c0;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;
import p322k7.C9528m0;

/* renamed from: i5.r1 */
/* loaded from: classes3.dex */
public final class C8212r1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f35172q;

    /* renamed from: r */
    public final /* synthetic */ String f35173r;

    /* renamed from: s */
    public final /* synthetic */ C5128c0 f35174s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f35175t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8212r1(String str, C5128c0 c5128c0, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f35173r = str;
        this.f35174s = c5128c0;
        this.f35175t = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8212r1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C8212r1(this.f35173r, this.f35174s, this.f35175t, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f35172q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C2880c2 c2880c2 = C2880c2.f10210a;
            this.f35172q = 1;
            if (C2880c2.m5164g(this) == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        float floatValue = ((Number) ((C9528m0) C2880c2.f10105F.f40064m).getValue()).floatValue();
        Set set = AbstractC7979T1.f33363a;
        this.f35174s.m8387g(floatValue);
        this.f35175t.setValue(Boolean.valueOf(AbstractC8276x5.m13836i0(this.f35173r, ((Boolean) ((C9528m0) C2880c2.f10277l0.f40064m).getValue()).booleanValue(), ((Boolean) ((C9528m0) C2880c2.f10253h0.f40064m).getValue()).booleanValue(), false)));
        return C0900B.f3255a;
    }
}
