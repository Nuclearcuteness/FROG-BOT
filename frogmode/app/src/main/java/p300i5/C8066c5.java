package p300i5;

import java.util.List;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;

/* renamed from: i5.c5 */
/* loaded from: classes3.dex */
public final class C8066c5 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f33984q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5122Z f33985r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8066c5(InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f33985r = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8066c5) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C8066c5(this.f33985r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f33984q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            this.f33984q = 1;
            if (AbstractC7635F.m13231l(2500L, this) == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        C3057n0.f11008a.m5415e("PlayerSurface signs merge over budget; preparing without it");
        List list = AbstractC8276x5.f35673a;
        this.f33985r.setValue(Boolean.FALSE);
        return C0900B.f3255a;
    }
}
