package p031D4;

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
import p449z7.C12470D;
import p449z7.C12472F;
import p449z7.C12501v;

/* renamed from: D4.l */
/* loaded from: classes3.dex */
public final class C0623l extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public /* synthetic */ Object f2212q;

    /* renamed from: r */
    public final /* synthetic */ String f2213r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0623l(String str, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f2213r = str;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C0623l c0623l = (C0623l) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c0623l.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C0623l c0623l = new C0623l(this.f2213r, interfaceC2717d);
        c0623l.f2212q = obj;
        return c0623l;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C12470D c12470d = C0624m.f2220g;
        C0900B c0900b = C0900B.f3255a;
        if (c12470d != null) {
            C8991t c8991t = new C8991t(14);
            c8991t.m15087A("client_id", "1545324837306634250");
            c8991t.m15087A("token", this.f2213r);
            c8991t.m15087A("token_type_hint", "access_token");
            C12501v m15088C = c8991t.m15088C();
            try {
                C12472F c12472f = new C12472F();
                c12472f.m19719i("https://discord.com/api/v10/oauth2/token/revoke");
                c12472f.m19717g("POST", m15088C);
                c12470d.m19710b(c12472f.m19712b()).m2010f().close();
                m7903z = c0900b;
            } catch (Throwable th) {
                m7903z = AbstractC4759u.m7903z(th);
            }
            Throwable m1988a = C0914m.m1988a(m7903z);
            if (m1988a != null) {
                C3057n0.f11008a.m5419t("Discord token revocation failed", m1988a);
            }
        }
        return c0900b;
    }
}
