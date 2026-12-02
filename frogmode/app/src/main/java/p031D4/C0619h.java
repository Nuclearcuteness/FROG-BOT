package p031D4;

import android.net.Uri;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1125G;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p247c4.C6491A;
import p266e7.AbstractC7049p;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;
import p317k2.C8991t;

/* renamed from: D4.h */
/* loaded from: classes3.dex */
public final class C0619h extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f2199q;

    /* renamed from: r */
    public /* synthetic */ Object f2200r;

    /* renamed from: s */
    public final /* synthetic */ String f2201s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0619h(String str, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f2201s = str;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C0619h) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C0619h c0619h = new C0619h(this.f2201s, interfaceC2717d);
        c0619h.f2200r = obj;
        return c0619h;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        Object m7903z2;
        Object m7903z3;
        C0637z c0637z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f2199q;
        Object obj2 = null;
        try {
            try {
                if (i8 == 0) {
                    AbstractC4759u.m7881Y(obj);
                    String str = this.f2201s;
                    C0624m c0624m = C0624m.f2214a;
                    Uri m1479k = C0624m.m1479k(str);
                    if (m1479k == null) {
                        throw new IllegalArgumentException("Not a Discord redirect");
                    }
                    C6491A c6491a = C0624m.f2219f;
                    if (c6491a == null) {
                        AbstractC5444k.m9032l("pendingStore");
                        throw null;
                    }
                    String m11275I = c6491a.m11275I();
                    if (m11275I != null) {
                        try {
                            m7903z3 = (C0637z) C0624m.f2217d.m19038b(m11275I, C0637z.Companion.serializer());
                        } catch (Throwable th) {
                            m7903z3 = AbstractC4759u.m7903z(th);
                        }
                        if (m7903z3 instanceof C0913l) {
                            m7903z3 = null;
                        }
                        c0637z = (C0637z) m7903z3;
                    } else {
                        c0637z = null;
                    }
                    if (c0637z == null) {
                        throw new IllegalArgumentException("No Discord login in progress");
                    }
                    String str2 = c0637z.f2258c;
                    C6491A c6491a2 = C0624m.f2219f;
                    if (c6491a2 == null) {
                        AbstractC5444k.m9032l("pendingStore");
                        throw null;
                    }
                    c6491a2.m11295g();
                    if (!AbstractC5444k.m9023c(m1479k.getQueryParameter("state"), c0637z.f2256a)) {
                        throw new IllegalArgumentException("Discord authorization state mismatch");
                    }
                    String queryParameter = m1479k.getQueryParameter("error");
                    if (queryParameter != null) {
                        String queryParameter2 = m1479k.getQueryParameter("error_description");
                        if (queryParameter2 != null) {
                            queryParameter = queryParameter2;
                        }
                        throw new IllegalStateException(queryParameter.toString());
                    }
                    String queryParameter3 = m1479k.getQueryParameter("code");
                    if (queryParameter3 == null || AbstractC7049p.m12354c1(queryParameter3)) {
                        queryParameter3 = null;
                    }
                    if (queryParameter3 == null) {
                        throw new IllegalArgumentException("Discord returned no authorization code");
                    }
                    C8991t c8991t = new C8991t(14);
                    c8991t.m15087A("client_id", "1545324837306634250");
                    c8991t.m15087A("grant_type", "authorization_code");
                    c8991t.m15087A("code", queryParameter3);
                    c8991t.m15087A("redirect_uri", str2);
                    c8991t.m15087A("code_verifier", c0637z.f2257b);
                    C0624m.m1472b(C0624m.m1471a(c8991t.m15088C()));
                    C3057n0.m5402f(C3057n0.f11008a, "auth", "discord.token_exchange", AbstractC1125G.m2225d0(new C0911j("redirect", AbstractC7049p.m12376y1(':', str2, str2))), 8);
                    this.f2199q = 1;
                    obj = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C0620i(2, null), this);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                m7903z2 = (C0612a) obj;
            } catch (Throwable th2) {
                m7903z2 = AbstractC4759u.m7903z(th2);
            }
            if (!(m7903z2 instanceof C0913l)) {
                obj2 = m7903z2;
            }
            m7903z = (C0612a) obj2;
            C0624m.f2224k.m15772i(m7903z);
            if (m7903z == null) {
                m7903z = new C0612a("", "", "Connected");
            }
        } catch (Throwable th3) {
            m7903z = AbstractC4759u.m7903z(th3);
        }
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
            C3057n0.f11008a.m5419t("Discord authorization failed", m1988a);
        }
        return new C0914m(m7903z);
    }
}
