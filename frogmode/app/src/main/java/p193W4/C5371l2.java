package p193W4;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;
import p041E6.C0913l;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1148q;
import p050F6.C1120B;
import p050F6.C1157z;
import p129P.AbstractC3487a;
import p174U3.AbstractC4759u;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5130d0;
import p195W6.AbstractC5444k;
import p241b7.C6433e;
import p241b7.C6434f;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;

/* renamed from: W4.l2 */
/* loaded from: classes3.dex */
public final class C5371l2 {

    /* renamed from: a */
    public static final C5371l2 f21793a = new C5371l2();

    /* renamed from: b */
    public static final List f21794b;

    /* renamed from: c */
    public static SharedPreferences f21795c;

    /* renamed from: d */
    public static List f21796d;

    /* renamed from: e */
    public static Set f21797e;

    /* renamed from: f */
    public static final C5130d0 f21798f;

    static {
        C5363j2 c5363j2 = new C5363j2("tcb", "TCB Scans", "", "native", true);
        C5363j2 c5363j22 = new C5363j2("mangadex", "MangaDex", "", "native", true);
        C5363j2 c5363j23 = new C5363j2("weeb", "Weeb Central", "", "native", true);
        C5363j2 c5363j24 = new C5363j2("park", "MangaPark", "", "native", true);
        C5363j2 c5363j25 = new C5363j2("read", "MangaRead", "", "native", true);
        C5363j2 c5363j26 = new C5363j2("qi", "Qi Scans", "", "native", true);
        C5363j2 c5363j27 = new C5363j2("vortex", "Vortex Scans", "", "native", true);
        C5363j2 c5363j28 = new C5363j2("demon", "Manga Demon", "", "native", true);
        C5363j2 c5363j29 = new C5363j2("flame", "Flame Comics", "", "native", true);
        C5363j2 c5363j210 = new C5363j2("asura", "Asura Scans", "", "native", true);
        C5363j2 c5363j211 = new C5363j2("mangabat", "Mangabat", "", "native", true);
        C5363j2 c5363j212 = new C5363j2("mangakakalot", "MangaKakalot", "", "native", true);
        C5363j2 c5363j213 = new C5363j2("mangak", "MangaK", "", "native", true);
        AbstractC5309V.f21480a.getClass();
        f21794b = AbstractC1148q.m2345h0(c5363j2, c5363j22, c5363j23, c5363j24, c5363j25, c5363j26, c5363j27, c5363j28, c5363j29, c5363j210, c5363j211, c5363j212, c5363j213, new C5363j2("king-of-shojo", "King of Shojo", "", "native", true), new C5363j2("qtoon", "QToon", "", "native", true), new C5363j2("web", "Official publisher links", "", "native", true));
        f21796d = C1157z.f3959m;
        f21797e = C1120B.f3914m;
        f21798f = AbstractC5157r.m8562Q(0);
    }

    /* renamed from: b */
    public static boolean m8862b(String str) {
        AbstractC5444k.m9028h(str, "idOrKind");
        return m8865e(str) && !f21797e.contains(m8864d(str));
    }

    /* renamed from: c */
    public static void m8863c() {
        SharedPreferences.Editor edit;
        SharedPreferences.Editor putStringSet;
        SharedPreferences.Editor putString;
        JSONArray jSONArray = new JSONArray();
        for (C5363j2 c5363j2 : f21796d) {
            jSONArray.put(new JSONObject().put("id", c5363j2.f21766a).put("name", c5363j2.f21767b).put("baseUrl", c5363j2.f21768c).put("engine", c5363j2.f21769d));
        }
        SharedPreferences sharedPreferences = f21795c;
        if (sharedPreferences != null && (edit = sharedPreferences.edit()) != null && (putStringSet = edit.putStringSet("disabled", f21797e)) != null && (putString = putStringSet.putString("custom", jSONArray.toString())) != null) {
            putString.apply();
        }
        C5257D0.f21194o.evictAll();
        C5257D0.f21195p.evictAll();
        C5257D0.f21196q.evictAll();
        AbstractC5147m.m8423B(f21798f, 1);
    }

    /* renamed from: d */
    public static String m8864d(String str) {
        AbstractC5444k.m9028h(str, "kind");
        return AbstractC7056w.m12391I0(str, "custom-madara:", false) ? AbstractC7049p.m12363l1(str, "custom-madara:") : str;
    }

    /* renamed from: e */
    public static boolean m8865e(String str) {
        AbstractC5444k.m9028h(str, "idOrKind");
        return !AbstractC1130L.m2244W("lelmanga-fr", "mangaworld-it").contains(m8864d(str));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [E6.l] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.util.ArrayList] */
    /* renamed from: a */
    public final synchronized void m8866a(Context context) {
        ?? m7903z;
        AbstractC5444k.m9028h(context, "context");
        if (f21795c != null) {
            return;
        }
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("frog_manga_sources", 0);
        f21795c = sharedPreferences;
        Set<String> set = C1120B.f3914m;
        Set<String> stringSet = sharedPreferences.getStringSet("disabled", set);
        if (stringSet != null) {
            set = stringSet;
        }
        f21797e = set;
        try {
            JSONArray jSONArray = new JSONArray(sharedPreferences.getString("custom", "[]"));
            C6434f m6345m0 = AbstractC3487a.m6345m0(0, jSONArray.length());
            m7903z = new ArrayList();
            C6433e it = m6345m0.iterator();
            while (it.f25940o) {
                JSONObject optJSONObject = jSONArray.optJSONObject(it.mo2221a());
                C5363j2 c5363j2 = null;
                if (optJSONObject != null) {
                    String optString = optJSONObject.optString("id");
                    String optString2 = optJSONObject.optString("name");
                    String optString3 = optJSONObject.optString("baseUrl");
                    AbstractC5444k.m9025e(optString);
                    if (!AbstractC7049p.m12354c1(optString)) {
                        AbstractC5444k.m9025e(optString2);
                        if (!AbstractC7049p.m12354c1(optString2)) {
                            AbstractC5444k.m9025e(optString3);
                            if (!AbstractC7049p.m12354c1(optString3)) {
                                String optString4 = optJSONObject.optString("engine", "madara");
                                AbstractC5444k.m9027g(optString4, "optString(...)");
                                c5363j2 = new C5363j2(optString, optString2, optString3, optString4, false);
                            }
                        }
                    }
                }
                if (c5363j2 != null) {
                    m7903z.add(c5363j2);
                }
            }
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        C1157z c1157z = C1157z.f3959m;
        boolean z8 = m7903z instanceof C0913l;
        C1157z c1157z2 = m7903z;
        if (z8) {
            c1157z2 = c1157z;
        }
        f21796d = c1157z2;
        C5130d0 c5130d0 = f21798f;
        c5130d0.m8390g(c5130d0.m8389f() + 1);
    }
}
