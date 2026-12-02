package p125O4;

import android.content.Context;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: O4.Z2 */
/* loaded from: classes3.dex */
public final class C3352Z2 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ Context f12073q;

    /* renamed from: r */
    public final /* synthetic */ C3281H2 f12074r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3352Z2(Context context, C3281H2 c3281h2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f12073q = context;
        this.f12074r = c3281h2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C3352Z2) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C3352Z2(this.f12073q, this.f12074r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        return AbstractC3265D2.m5777H(this.f12073q, this.f12074r.f11822a);
    }
}
