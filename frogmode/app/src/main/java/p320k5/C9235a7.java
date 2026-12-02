package p320k5;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;
import p041E6.C0913l;
import p050F6.C1157z;
import p111M6.AbstractC3103i;
import p129P.AbstractC3487a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p241b7.C6433e;
import p241b7.C6434f;
import p247c4.C6491A;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p449z7.C12469C;
import p449z7.C12470D;
import p449z7.C12472F;
import p449z7.C12505z;

/* renamed from: k5.a7 */
/* loaded from: classes3.dex */
public final class C9235a7 {

    /* renamed from: a */
    public static final C9235a7 f38924a = new C9235a7();

    /* renamed from: b */
    public static C6491A f38925b;

    /* renamed from: c */
    public static volatile List f38926c;

    /* renamed from: d */
    public static final C12470D f38927d;

    static {
        C12469C c12469c = new C12469C();
        c12469c.m19705a(12L, TimeUnit.SECONDS);
        c12469c.f52522h = false;
        f38927d = new C12470D(c12469c);
    }

    /* renamed from: a */
    public static final Object m15386a(C12505z c12505z, EnumC9176U2 enumC9176U2, String str, AbstractC3103i abstractC3103i) {
        C12472F c12472f = new C12472F();
        c12472f.f52579a = c12505z;
        c12472f.m19715e("Accept", "application/json");
        c12472f.m19715e(enumC9176U2 == EnumC9176U2.f38597o ? "X-Plex-Token" : "X-Emby-Token", str);
        c12472f.m19715e("X-Plex-Product", "FrogMode");
        c12472f.m19715e("X-Plex-Client-Identifier", "frogmode-library");
        return AbstractC9053G4.m15176g(f38927d, c12472f.m19712b(), new C9124O3(20), abstractC3103i);
    }

    /* renamed from: b */
    public static final void m15387b(InterfaceC5042c interfaceC5042c) {
        C9235a7 c9235a7 = f38924a;
        synchronized (c9235a7) {
            try {
                List<C9154R7> list = (List) interfaceC5042c.mo350c(c9235a7.m15390c());
                JSONArray jSONArray = new JSONArray();
                for (C9154R7 c9154r7 : list) {
                    C9167T2 c9167t2 = c9154r7.f38483a;
                    jSONArray.put(new JSONObject().put("id", c9167t2.f38554a).put("type", c9167t2.f38555b.name()).put("base", c9167t2.f38556c).put("label", c9167t2.f38557d).put("user", c9167t2.f38558e).put("token", c9154r7.f38484b));
                }
                C6491A c6491a = f38925b;
                if (c6491a == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                String jSONArray2 = jSONArray.toString();
                AbstractC5444k.m9027g(jSONArray2, "toString(...)");
                c6491a.m11282S(jSONArray2);
                f38926c = list;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: e */
    public static C9189V6 m15388e() {
        return new C9189V6();
    }

    /* renamed from: f */
    public static boolean m15389f(C12505z c12505z, C12505z c12505z2) {
        AbstractC5444k.m9028h(c12505z2, "target");
        if (c12505z2.f52741j && AbstractC5444k.m9023c(c12505z.f52735d, c12505z2.f52735d) && c12505z.f52736e == c12505z2.f52736e) {
            if (AbstractC7056w.m12391I0(c12505z2.m19787b(), AbstractC7049p.m12336H1(c12505z.m19787b(), '/') + "/", false)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    public final synchronized List m15390c() {
        String m11275I;
        Object m7903z;
        Object m7903z2;
        C9154R7 c9154r7;
        try {
            List list = f38926c;
            if (list != null) {
                return list;
            }
            C6491A c6491a = f38925b;
            if (c6491a == null || (m11275I = c6491a.m11275I()) == null) {
                return C1157z.f3959m;
            }
            try {
                m7903z = new JSONArray(m11275I);
            } catch (Throwable th) {
                m7903z = AbstractC4759u.m7903z(th);
            }
            if (m7903z instanceof C0913l) {
                m7903z = null;
            }
            JSONArray jSONArray = (JSONArray) m7903z;
            if (jSONArray == null) {
                return C1157z.f3959m;
            }
            C6434f m6345m0 = AbstractC3487a.m6345m0(0, jSONArray.length());
            ArrayList arrayList = new ArrayList();
            C6433e it = m6345m0.iterator();
            while (it.f25940o) {
                JSONObject optJSONObject = jSONArray.optJSONObject(it.mo2221a());
                if (optJSONObject == null) {
                    c9154r7 = null;
                } else {
                    try {
                        String string = optJSONObject.getString("id");
                        AbstractC5444k.m9027g(string, "getString(...)");
                        String string2 = optJSONObject.getString("type");
                        AbstractC5444k.m9027g(string2, "getString(...)");
                        EnumC9176U2 valueOf = EnumC9176U2.valueOf(string2);
                        String string3 = optJSONObject.getString("base");
                        AbstractC5444k.m9027g(string3, "getString(...)");
                        String string4 = optJSONObject.getString("label");
                        AbstractC5444k.m9027g(string4, "getString(...)");
                        String string5 = optJSONObject.getString("user");
                        AbstractC5444k.m9027g(string5, "getString(...)");
                        C9167T2 c9167t2 = new C9167T2(string, valueOf, string3, string4, string5);
                        String string6 = optJSONObject.getString("token");
                        AbstractC5444k.m9027g(string6, "getString(...)");
                        m7903z2 = new C9154R7(c9167t2, string6);
                    } catch (Throwable th2) {
                        m7903z2 = AbstractC4759u.m7903z(th2);
                    }
                    if (m7903z2 instanceof C0913l) {
                        m7903z2 = null;
                    }
                    c9154r7 = (C9154R7) m7903z2;
                }
                if (c9154r7 != null) {
                    arrayList.add(c9154r7);
                }
            }
            f38926c = arrayList;
            return arrayList;
        } catch (Throwable th3) {
            throw th3;
        }
    }

    /* renamed from: d */
    public final synchronized void m15391d(Context context) {
        AbstractC5444k.m9028h(context, "context");
        if (f38925b == null) {
            Context applicationContext = context.getApplicationContext();
            AbstractC5444k.m9027g(applicationContext, "getApplicationContext(...)");
            f38925b = new C6491A(applicationContext, "frog_personal_libraries");
        }
    }
}
