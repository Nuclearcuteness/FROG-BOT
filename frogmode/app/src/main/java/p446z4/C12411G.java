package p446z4;

import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p317k2.C8991t;
import p449z7.C12501v;

/* renamed from: z4.G */
/* loaded from: classes3.dex */
public final class C12411G extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ C12443g0 f52384q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12411G(C12443g0 c12443g0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f52384q = c12443g0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C12411G) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C12411G(this.f52384q, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C8991t c8991t = new C8991t(14);
        c8991t.m15087A("grant_type", "refresh_token");
        c8991t.m15087A("client_id", "6cb9e1ceb75ce68500b9c2a673a92a24c0fbbde1fe524c1b55b7540352cb090f");
        C12443g0 c12443g0 = this.f52384q;
        c8991t.m15087A("refresh_token", c12443g0.f52447b);
        C12501v m15088C = c8991t.m15088C();
        try {
            C12414J c12414j = C12414J.f52388a;
            C0911j m19658h = C12414J.m19658h("https://api.simkl.com/oauth2/token", m15088C);
            int intValue = ((Number) m19658h.f3268m).intValue();
            String str = (String) m19658h.f3269n;
            if (200 <= intValue && intValue < 300) {
                C12414J.m19659k(C12443g0.m19677a(C12414J.m19660l(str), c12443g0.f52449d));
                C3057n0.m5402f(C3057n0.f11008a, "auth", "simkl.token_refresh", null, 12);
            } else if (400 > intValue || intValue >= 500 || intValue == 429) {
                C3057n0.f11008a.m5415e("Simkl token refresh HTTP " + intValue + "; keeping the session");
            } else {
                C3057n0.m5402f(C3057n0.f11008a, "auth", "simkl.grant_gone", AbstractC1125G.m2226e0(new C0911j("http", new Integer(intValue)), new C0911j("error", C12414J.m19657g(str))), 8);
                C12414J.m19654d();
            }
        } catch (CancellationException e3) {
            throw e3;
        } catch (Exception e8) {
            C3057n0.f11008a.m5419t("Simkl token refresh failed; keeping the session", e8);
        }
        C12443g0 c12443g02 = (C12443g0) C12414J.f52395h.getValue();
        if (c12443g02 != null) {
            return c12443g02.f52446a;
        }
        return null;
    }
}
