package p300i5;

import java.util.List;
import java.util.Map;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p100L4.C2880c2;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p125O4.C3332U2;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;
import p322k7.C9528m0;

/* renamed from: i5.O4 */
/* loaded from: classes3.dex */
public final class C7938O4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f33136q;

    /* renamed from: r */
    public final /* synthetic */ int f33137r;

    /* renamed from: s */
    public final /* synthetic */ long f33138s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f33139t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7938O4(int i8, long j8, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f33137r = i8;
        this.f33138s = j8;
        this.f33139t = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7938O4) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C7938O4(this.f33137r, this.f33138s, this.f33139t, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f33136q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C2880c2 c2880c2 = C2880c2.f10210a;
            this.f33136q = 1;
            if (C2880c2.m5164g(this) == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        Long l8 = (Long) ((Map) C2880c2.f10081A0.getValue()).get(Integer.valueOf(this.f33137r));
        boolean z8 = l8 != null;
        List list = AbstractC8276x5.f35673a;
        this.f33139t.setValue(Boolean.valueOf(z8));
        long longValue = l8 != null ? l8.longValue() : this.f33138s;
        boolean z9 = l8 == null;
        C9528m0 c9528m0 = C3332U2.f11977a;
        C3332U2.m5900b(longValue, z9);
        return C0900B.f3255a;
    }
}
