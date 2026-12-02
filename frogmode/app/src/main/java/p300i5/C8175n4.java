package p300i5;

import java.util.List;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.C5132e0;
import p188W.C5136g0;
import p293h7.InterfaceC7631D;

/* renamed from: i5.n4 */
/* loaded from: classes3.dex */
public final class C8175n4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ C5136g0 f34872q;

    /* renamed from: r */
    public final /* synthetic */ C5132e0 f34873r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8175n4(C5136g0 c5136g0, C5132e0 c5132e0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f34872q = c5136g0;
        this.f34873r = c5132e0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C8175n4 c8175n4 = (C8175n4) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c8175n4.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C8175n4(this.f34872q, this.f34873r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        List list = AbstractC8276x5.f35673a;
        C5136g0 c5136g0 = this.f34872q;
        Long l8 = (Long) c5136g0.getValue();
        C0900B c0900b = C0900B.f3255a;
        if (l8 != null) {
            long longValue = l8.longValue();
            long j8 = longValue - 2500;
            if (j8 < 0) {
                j8 = 0;
            }
            long j9 = 5000 + longValue;
            C5132e0 c5132e0 = this.f34873r;
            long m8391f = c5132e0.m8391f();
            if (j8 <= m8391f && m8391f <= j9) {
                C3057n0 c3057n0 = C3057n0.f11008a;
                StringBuilder m8449t = AbstractC5147m.m8449t(c5132e0.m8391f(), "PlayerSurface skip seek confirmed positionMs=", " targetMs=");
                m8449t.append(longValue);
                c3057n0.m5415e(m8449t.toString());
                c5136g0.setValue(null);
            }
        }
        return c0900b;
    }
}
