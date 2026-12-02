package p219Z4;

import java.net.InetSocketAddress;
import java.net.ServerSocket;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p057G4.AbstractC1258P;
import p057G4.C1266Y;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p176U5.AbstractC4802a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p293h7.InterfaceC7631D;
import p322k7.C9528m0;

/* renamed from: Z4.S */
/* loaded from: classes3.dex */
public final class C5814S extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ C1266Y f22949q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5814S(C1266Y c1266y, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f22949q = c1266y;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5814S) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C5814S(this.f22949q, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        ServerSocket serverSocket = this.f22949q.f4374o;
        serverSocket.setReuseAddress(true);
        serverSocket.bind(new InetSocketAddress(0));
        C3057n0.m5402f(C3057n0.f11008a, "pairing", "pairing.listening", AbstractC1125G.m2225d0(new C0911j("port", Integer.valueOf(serverSocket.getLocalPort()))), 8);
        C9528m0 c9528m0 = AbstractC1258P.f4355a;
        AbstractC1258P.m2672a("Listening on port " + serverSocket.getLocalPort());
        for (C0911j c0911j : AbstractC4802a.m7953x()) {
            String str = (String) c0911j.f3268m;
            String str2 = (String) c0911j.f3269n;
            C9528m0 c9528m02 = AbstractC1258P.f4355a;
            StringBuilder m8450u = AbstractC5147m.m8450u("Reachable at ", serverSocket.getLocalPort(), str2, ":", " (");
            m8450u.append(str);
            m8450u.append(")");
            AbstractC1258P.m2672a(m8450u.toString());
        }
        if (AbstractC4802a.m7953x().isEmpty()) {
            AbstractC1258P.m2672a("WARNING no site-local IPv4 address on any interface");
        }
        return new Integer(serverSocket.getLocalPort());
    }
}
