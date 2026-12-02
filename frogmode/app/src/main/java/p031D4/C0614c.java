package p031D4;

import org.json.JSONArray;
import org.json.JSONObject;
import p041E6.C0900B;
import p041E6.C0914m;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p293h7.InterfaceC7631D;
import p449z7.AbstractC12477K;
import p449z7.C12470D;
import p449z7.C12472F;
import p449z7.C12476J;

/* renamed from: D4.c */
/* loaded from: classes3.dex */
public final class C0614c extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public /* synthetic */ Object f2181q;

    /* renamed from: r */
    public final /* synthetic */ C12470D f2182r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0614c(C12470D c12470d, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f2182r = c12470d;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C0614c) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C0614c c0614c = new C0614c(this.f2182r, interfaceC2717d);
        c0614c.f2181q = obj;
        return c0614c;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        C12476J m2010f;
        String m19744m;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        if (C0617f.f2194d) {
            return Boolean.TRUE;
        }
        C12472F c12472f = new C12472F();
        c12472f.m19719i("https://discord.com/api/v10/oauth2/applications/1545324837306634250/assets");
        try {
            m2010f = this.f2182r.m19710b(c12472f.m19712b()).m2010f();
            try {
                AbstractC12477K abstractC12477K = m2010f.f52606s;
                m19744m = abstractC12477K != null ? abstractC12477K.m19744m() : null;
                if (m19744m == null) {
                    m19744m = "";
                }
            } finally {
            }
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (!m2010f.m19739e()) {
            throw new IllegalStateException(("Discord application assets HTTP " + m2010f.f52603p + ": " + AbstractC7049p.m12332D1(200, m19744m)).toString());
        }
        JSONArray jSONArray = new JSONArray(m19744m);
        int length = jSONArray.length();
        for (int i8 = 0; i8 < length; i8++) {
            JSONObject optJSONObject = jSONArray.optJSONObject(i8);
            if (optJSONObject != null) {
                String optString = optJSONObject.optString("name");
                AbstractC5444k.m9025e(optString);
                if (optString.length() <= 0) {
                    optString = null;
                }
                if (optString != null) {
                    String optString2 = optJSONObject.optString("id");
                    AbstractC5444k.m9025e(optString2);
                    if (optString2.length() <= 0) {
                        optString2 = null;
                    }
                    if (optString2 != null) {
                        C0617f.f2193c.put(optString, optString2);
                    }
                }
            }
        }
        m2010f.close();
        C0617f c0617f = C0617f.f2191a;
        C0617f.f2194d = true;
        m7903z = Boolean.TRUE;
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a == null) {
            return m7903z;
        }
        C3057n0.f11008a.m5419t("Discord application assets lookup failed", m1988a);
        return Boolean.FALSE;
    }
}
