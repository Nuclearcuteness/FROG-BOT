package p031D4;

import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;
import p041E6.C0900B;
import p041E6.C0913l;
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
import p449z7.AbstractC12474H;
import p449z7.AbstractC12477K;
import p449z7.C12468B;
import p449z7.C12470D;
import p449z7.C12472F;
import p449z7.C12473G;
import p449z7.C12476J;
import p449z7.C12481b;

/* renamed from: D4.d */
/* loaded from: classes3.dex */
public final class C0615d extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public /* synthetic */ Object f2183q;

    /* renamed from: r */
    public final /* synthetic */ String f2184r;

    /* renamed from: s */
    public final /* synthetic */ String f2185s;

    /* renamed from: t */
    public final /* synthetic */ C12470D f2186t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0615d(String str, String str2, C12470D c12470d, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f2184r = str;
        this.f2185s = str2;
        this.f2186t = c12470d;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C0615d) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C0615d c0615d = new C0615d(this.f2184r, this.f2185s, this.f2186t, interfaceC2717d);
        c0615d.f2183q = obj;
        return c0615d;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x00a1, code lost:
    
        if (r1 == false) goto L27;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.CharSequence, java.lang.String] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C0913l c0913l;
        C12476J m2010f;
        String m19744m;
        C0913l c0913l2;
        JSONObject optJSONObject;
        ?? optString;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        String jSONObject = new JSONObject().put("urls", new JSONArray().put(this.f2184r)).toString();
        AbstractC5444k.m9027g(jSONObject, "toString(...)");
        Pattern pattern = C12468B.f52508d;
        C12473G m19748d = C12481b.m19748d(jSONObject, AbstractC12474H.m19727g("application/json"));
        C12472F c12472f = new C12472F();
        c12472f.m19719i("https://discord.com/api/v10/applications/1545324837306634250/external-assets");
        c12472f.m19715e("Authorization", "Bearer " + this.f2185s);
        c12472f.m19717g("POST", m19748d);
        try {
            m2010f = this.f2186t.m19710b(c12472f.m19712b()).m2010f();
            try {
                AbstractC12477K abstractC12477K = m2010f.f52606s;
                m19744m = abstractC12477K != null ? abstractC12477K.m19744m() : null;
                if (m19744m == null) {
                    m19744m = "";
                }
            } finally {
            }
        } catch (Throwable th) {
            c0913l = AbstractC4759u.m7903z(th);
        }
        if (!m2010f.m19739e()) {
            throw new IllegalStateException(("Discord external-assets HTTP " + m2010f.f52603p + ": " + AbstractC7049p.m12332D1(200, m19744m)).toString());
        }
        JSONArray jSONArray = new JSONArray(m19744m);
        if (jSONArray.length() <= 0) {
            jSONArray = null;
        }
        if (jSONArray != null && (optJSONObject = jSONArray.optJSONObject(0)) != null && (optString = optJSONObject.optString("external_asset_path")) != 0) {
            boolean m12354c1 = AbstractC7049p.m12354c1(optString);
            c0913l2 = optString;
        }
        c0913l2 = null;
        m2010f.close();
        c0913l = c0913l2;
        Throwable m1988a = C0914m.m1988a(c0913l);
        if (m1988a != null) {
            C3057n0.f11008a.m5419t("Discord cover registration failed", m1988a);
        }
        if (c0913l instanceof C0913l) {
            return null;
        }
        return c0913l;
    }
}
