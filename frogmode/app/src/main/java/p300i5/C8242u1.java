package p300i5;

import java.util.Set;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.C5132e0;
import p188W.InterfaceC5122Z;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;

/* renamed from: i5.u1 */
/* loaded from: classes3.dex */
public final class C8242u1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public long f35389q;

    /* renamed from: r */
    public int f35390r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f35391s;

    /* renamed from: t */
    public final /* synthetic */ C5132e0 f35392t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8242u1(InterfaceC5122Z interfaceC5122Z, C5132e0 c5132e0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f35391s = interfaceC5122Z;
        this.f35392t = c5132e0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8242u1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C8242u1(this.f35391s, this.f35392t, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        long j8;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f35390r;
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z = this.f35391s;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            Set set = AbstractC7979T1.f33363a;
            Long l8 = (Long) interfaceC5122Z.getValue();
            if (l8 != null) {
                long longValue = l8.longValue();
                this.f35389q = longValue;
                this.f35390r = 1;
                if (AbstractC7635F.m13231l(5000L, this) == enumC2975a) {
                    return enumC2975a;
                }
                j8 = longValue;
            }
            return c0900b;
        }
        if (i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        j8 = this.f35389q;
        AbstractC4759u.m7881Y(obj);
        Set set2 = AbstractC7979T1.f33363a;
        Long l9 = (Long) interfaceC5122Z.getValue();
        if (l9 != null && l9.longValue() == j8) {
            C3057n0 c3057n0 = C3057n0.f11008a;
            StringBuilder m8449t = AbstractC5147m.m8449t(this.f35392t.m8391f(), "EmbedWebView skip seek unconfirmed positionMs=", " targetMs=");
            m8449t.append(j8);
            c3057n0.m5415e(m8449t.toString());
            interfaceC5122Z.setValue(null);
        }
        return c0900b;
    }
}
