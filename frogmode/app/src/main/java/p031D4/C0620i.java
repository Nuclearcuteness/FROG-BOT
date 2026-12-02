package p031D4;

import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p266e7.AbstractC7049p;
import p293h7.InterfaceC7631D;
import p322k7.C9528m0;
import p449z7.AbstractC12477K;
import p449z7.C12470D;
import p449z7.C12472F;
import p449z7.C12476J;

/* renamed from: D4.i */
/* loaded from: classes3.dex */
public final class C0620i extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f2202q;

    /* renamed from: r */
    public /* synthetic */ Object f2203r;

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C0620i) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C0620i c0620i = new C0620i(2, interfaceC2717d);
        c0620i.f2203r = obj;
        return c0620i;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C12470D c12470d;
        Object m7903z;
        C12476J m2010f;
        String m19744m;
        String str;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f2202q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f2203r;
            C0624m c0624m = C0624m.f2214a;
            this.f2203r = interfaceC7631D;
            this.f2202q = 1;
            obj = c0624m.m1481e(this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        String str2 = (String) obj;
        if (str2 == null || (c12470d = C0624m.f2220g) == null) {
            return null;
        }
        C12472F c12472f = new C12472F();
        c12472f.m19719i("https://discord.com/api/v10/users/@me");
        c12472f.m19715e("Authorization", "Bearer ".concat(str2));
        try {
            m2010f = c12470d.m19710b(c12472f.m19712b()).m2010f();
            try {
                AbstractC12477K abstractC12477K = m2010f.f52606s;
                m19744m = abstractC12477K != null ? abstractC12477K.m19744m() : null;
                str = "";
                if (m19744m == null) {
                    m19744m = "";
                }
            } finally {
            }
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (!m2010f.m19739e()) {
            throw new IllegalStateException(("Discord users/@me HTTP " + m2010f.f52603p + ": " + AbstractC7049p.m12332D1(200, m19744m)).toString());
        }
        C0609X c0609x = (C0609X) C0624m.f2217d.m19038b(m19744m, C0609X.Companion.serializer());
        String str3 = c0609x.f2156a;
        if (str3 != null || (str3 = c0609x.f2157b) != null) {
            str = str3;
        }
        String str4 = c0609x.f2158c;
        if (str4 == null && (str4 = c0609x.f2159d) == null) {
            str4 = str;
        }
        String str5 = c0609x.f2160e;
        if (str5 == null && (str5 = c0609x.f2161f) == null && (str5 = c0609x.f2162g) == null) {
            str5 = str4;
        }
        m7903z = new C0612a(str, str4, str5);
        m2010f.close();
        boolean z8 = m7903z instanceof C0913l;
        if (!z8) {
            C9528m0 c9528m0 = C0624m.f2224k;
            c9528m0.getClass();
            c9528m0.m15773k(null, (C0612a) m7903z);
        }
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
            C3057n0.f11008a.m5419t("Discord account lookup failed", m1988a);
        }
        if (z8) {
            return null;
        }
        return m7903z;
    }
}
