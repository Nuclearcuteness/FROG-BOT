package p193W4;

import android.content.Context;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;

/* renamed from: W4.P0 */
/* loaded from: classes3.dex */
public final class C5293P0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ Context f21424q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5122Z f21425r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f21426s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5293P0(Context context, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f21424q = context;
        this.f21425r = interfaceC5122Z;
        this.f21426s = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C5293P0 c5293p0 = (C5293P0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c5293p0.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C5293P0(this.f21424q, this.f21425r, this.f21426s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Long l8;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        InterfaceC5122Z interfaceC5122Z = this.f21425r;
        C5318Y c5318y = (C5318Y) interfaceC5122Z.getValue();
        C0900B c0900b = C0900B.f3255a;
        if (c5318y != null && ((Boolean) this.f21426s.getValue()).booleanValue() && (l8 = c5318y.f21519i) != null) {
            C5417y.f22035a.m8881b(this.f21424q, c5318y, l8.longValue() * 1000);
            interfaceC5122Z.setValue(null);
        }
        return c0900b;
    }
}
