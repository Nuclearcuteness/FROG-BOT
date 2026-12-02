package p066H4;

import java.net.InetSocketAddress;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1147p;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p176U5.AbstractC4802a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p293h7.InterfaceC7631D;
import p349o.AbstractC10303E;

/* renamed from: H4.r */
/* loaded from: classes3.dex */
public final class C1465r extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ C1466s f5111q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1465r(C1466s c1466s, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f5111q = c1466s;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C1465r) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C1465r(this.f5111q, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C0911j c0911j = (C0911j) AbstractC1147p.m2301M0(AbstractC4802a.m7953x());
        String str = c0911j != null ? (String) c0911j.f3269n : null;
        if (str == null) {
            return null;
        }
        C1466s c1466s = this.f5111q;
        c1466s.f5114o.setReuseAddress(true);
        c1466s.f5114o.bind(new InetSocketAddress(0));
        AbstractC10303E.m16439C("Profile picture upload listening port=", c1466s.f5114o.getLocalPort(), C3057n0.f11008a);
        int localPort = c1466s.f5114o.getLocalPort();
        String str2 = c1466s.f5115p;
        StringBuilder m8450u = AbstractC5147m.m8450u("http://", localPort, str, ":", "/");
        m8450u.append(str2);
        return m8450u.toString();
    }
}
