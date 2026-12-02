package p300i5;

import java.util.List;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5136g0;
import p293h7.InterfaceC7631D;
import p396t3.C11122w;

/* renamed from: i5.W4 */
/* loaded from: classes3.dex */
public final class C8009W4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ C5136g0 f33585q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8009W4(C5136g0 c5136g0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f33585q = c5136g0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C8009W4 c8009w4 = (C8009W4) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c8009w4.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C8009W4(this.f33585q, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        List list = AbstractC8276x5.f35673a;
        C11122w c11122w = (C11122w) this.f33585q.getValue();
        if (c11122w != null) {
            c11122w.mo5729p0(c11122w.mo5747y0().mo1404a().mo1393d(2).mo1394e().mo1403p(2, false).mo1391b());
        }
        return C0900B.f3255a;
    }
}
