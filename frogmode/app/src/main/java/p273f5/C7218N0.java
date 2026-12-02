package p273f5;

import android.content.Context;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p100L4.C2880c2;
import p100L4.EnumC2916l2;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p125O4.AbstractC3265D2;
import p125O4.C3335V1;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p322k7.C9528m0;

/* renamed from: f5.N0 */
/* loaded from: classes3.dex */
public final class C7218N0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ Context f29326q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7218N0(Context context, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f29326q = context;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7218N0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C7218N0(this.f29326q, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C3335V1 c3335v1 = C3335V1.f11987a;
        return new Long(AbstractC3265D2.m5817k0((EnumC2916l2) ((C9528m0) C2880c2.f10186V0.f40064m).getValue(), C3335V1.m5907e(this.f29326q)));
    }
}
