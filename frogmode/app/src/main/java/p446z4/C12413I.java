package p446z4;

import p041E6.C0900B;
import p041E6.C0911j;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p266e7.AbstractC7049p;
import p293h7.InterfaceC7631D;
import p317k2.C8991t;
import p449z7.C12501v;

/* renamed from: z4.I */
/* loaded from: classes3.dex */
public final class C12413I extends AbstractC3103i implements InterfaceC5044e {
    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C12413I) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C12413I(2, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C8991t c8991t = new C8991t(14);
        c8991t.m15087A("client_id", "6cb9e1ceb75ce68500b9c2a673a92a24c0fbbde1fe524c1b55b7540352cb090f");
        c8991t.m15087A("scope", "media:read media:write");
        C12501v m15088C = c8991t.m15088C();
        C12414J c12414j = C12414J.f52388a;
        C0911j m19658h = C12414J.m19658h("https://api.simkl.com/oauth2/device", m15088C);
        int intValue = ((Number) m19658h.f3268m).intValue();
        String str = (String) m19658h.f3269n;
        if (200 > intValue || intValue >= 300) {
            throw new IllegalStateException(("Simkl device code HTTP " + intValue + ": " + AbstractC7049p.m12332D1(200, str)).toString());
        }
        C12419O c12419o = (C12419O) C12414J.f52389b.m19038b(str, C12419O.Companion.serializer());
        C3057n0.m5402f(C3057n0.f11008a, "auth", "simkl.device_code", null, 12);
        String str2 = c12419o.f52408b;
        String str3 = c12419o.f52409c;
        String str4 = c12419o.f52410d;
        String str5 = str4 == null ? str3 : str4;
        long min = Math.min(c12419o.f52411e * 1000, 600000L) + System.currentTimeMillis();
        int i8 = c12419o.f52412f;
        return new C12416L(str2, str3, str5, c12419o.f52407a, min, i8 < 5 ? 5 : i8);
    }
}
