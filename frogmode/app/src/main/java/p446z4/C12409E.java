package p446z4;

import p041E6.C0900B;
import p041E6.C0914m;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p317k2.C8991t;
import p449z7.C12501v;

/* renamed from: z4.E */
/* loaded from: classes3.dex */
public final class C12409E extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public /* synthetic */ Object f52377q;

    /* renamed from: r */
    public final /* synthetic */ String f52378r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12409E(String str, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f52378r = str;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C12409E) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C12409E c12409e = new C12409E(this.f52378r, interfaceC2717d);
        c12409e.f52377q = obj;
        return c12409e;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C8991t c8991t = new C8991t(14);
        c8991t.m15087A("client_id", "6cb9e1ceb75ce68500b9c2a673a92a24c0fbbde1fe524c1b55b7540352cb090f");
        c8991t.m15087A("token", this.f52378r);
        C12501v m15088C = c8991t.m15088C();
        try {
            C12414J c12414j = C12414J.f52388a;
            m7903z = C12414J.m19658h("https://api.simkl.com/oauth2/revoke", m15088C);
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
            C3057n0.f11008a.m5419t("Simkl token revocation failed", m1988a);
        }
        return new C0914m(m7903z);
    }
}
