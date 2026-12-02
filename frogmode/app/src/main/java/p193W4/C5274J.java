package p193W4;

import android.content.Context;
import android.content.SharedPreferences;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import p005A4.C0158f;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1154w;
import p078J.C1799C0;
import p129P.AbstractC3487a;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p241b7.C6433e;
import p241b7.C6434f;
import p403u3.C11272S;

/* renamed from: W4.J */
/* loaded from: classes3.dex */
public final class C5274J {

    /* renamed from: e */
    public static final Object f21299e = new Object();

    /* renamed from: a */
    public final SharedPreferences f21300a;

    /* renamed from: b */
    public final C11272S f21301b;

    /* renamed from: c */
    public final C11272S f21302c;

    /* renamed from: d */
    public final C11272S f21303d;

    public C5274J(Context context) {
        AbstractC5444k.m9028h(context, "context");
        this.f21300a = context.getSharedPreferences("frog_manga_v1", 0);
        this.f21301b = new C11272S(19);
        this.f21302c = new C11272S(19);
        this.f21303d = new C11272S(19);
    }

    /* renamed from: a */
    public static final C5399s2 m8787a(C5274J c5274j, JSONObject jSONObject) {
        c5274j.getClass();
        JSONObject jSONObject2 = jSONObject.getJSONObject("source");
        JSONObject jSONObject3 = jSONObject.getJSONObject("chapter");
        JSONObject jSONObject4 = jSONObject.getJSONObject("title");
        AbstractC5444k.m9027g(jSONObject4, "getJSONObject(...)");
        C5379n2 m8788b = m8788b(jSONObject4);
        String string = jSONObject2.getString("name");
        AbstractC5444k.m9027g(string, "getString(...)");
        String string2 = jSONObject2.getString("url");
        AbstractC5444k.m9027g(string2, "getString(...)");
        String string3 = jSONObject2.getString("kind");
        AbstractC5444k.m9027g(string3, "getString(...)");
        C5359i2 c5359i2 = new C5359i2(string, string2, string3);
        String string4 = jSONObject3.getString("name");
        AbstractC5444k.m9027g(string4, "getString(...)");
        String string5 = jSONObject3.getString("url");
        AbstractC5444k.m9027g(string5, "getString(...)");
        return new C5399s2(m8788b, c5359i2, new C5411w(string4, string5));
    }

    /* renamed from: b */
    public static C5379n2 m8788b(JSONObject jSONObject) {
        JSONArray optJSONArray = jSONObject.optJSONArray("genres");
        int i8 = jSONObject.getInt("id");
        String optString = jSONObject.optString("name");
        AbstractC5444k.m9027g(optString, "optString(...)");
        String optString2 = jSONObject.optString("romaji");
        AbstractC5444k.m9027g(optString2, "optString(...)");
        String optString3 = jSONObject.optString("cover");
        AbstractC5444k.m9027g(optString3, "optString(...)");
        String optString4 = jSONObject.optString("banner");
        AbstractC5444k.m9027g(optString4, "optString(...)");
        String optString5 = jSONObject.optString("description");
        AbstractC5444k.m9027g(optString5, "optString(...)");
        C6434f m6345m0 = AbstractC3487a.m6345m0(0, optJSONArray != null ? optJSONArray.length() : 0);
        ArrayList arrayList = new ArrayList();
        C6433e it = m6345m0.iterator();
        while (it.f25940o) {
            String optString6 = optJSONArray != null ? optJSONArray.optString(it.mo2221a()) : null;
            if (optString6 != null) {
                arrayList.add(optString6);
            }
        }
        int optInt = jSONObject.optInt("score");
        int optInt2 = jSONObject.optInt("chapters");
        long optLong = jSONObject.optLong("updatedAt");
        String optString7 = jSONObject.optString("posterCover");
        AbstractC5444k.m9027g(optString7, "optString(...)");
        int optInt3 = jSONObject.optInt("startYear");
        String optString8 = jSONObject.optString("status");
        AbstractC5444k.m9027g(optString8, "optString(...)");
        return new C5379n2(i8, optString, optString2, optString3, optString4, optString5, arrayList, optInt, optInt2, null, optLong, optString7, optInt3, optString8, Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN);
    }

    /* renamed from: d */
    public static JSONObject m8789d(C5379n2 c5379n2) {
        return new JSONObject().put("id", c5379n2.f21844a).put("name", c5379n2.f21845b).put("romaji", c5379n2.f21846c).put("cover", c5379n2.f21847d).put("banner", c5379n2.f21848e).put("description", c5379n2.f21849f).put("score", c5379n2.f21851h).put("chapters", c5379n2.f21852i).put("updatedAt", c5379n2.f21854k).put("posterCover", c5379n2.f21855l).put("startYear", c5379n2.f21856m).put("status", c5379n2.f21857n).put("genres", new JSONArray((Collection) c5379n2.f21850g));
    }

    /* renamed from: e */
    public static JSONObject m8790e(C5399s2 c5399s2) {
        JSONObject put = new JSONObject().put("title", m8789d(c5399s2.f21973a));
        JSONObject jSONObject = new JSONObject();
        C5359i2 c5359i2 = c5399s2.f21974b;
        JSONObject put2 = put.put("source", jSONObject.put("name", c5359i2.f21755a).put("url", c5359i2.f21756b).put("kind", c5359i2.f21757c));
        JSONObject jSONObject2 = new JSONObject();
        C5411w c5411w = c5399s2.f21975c;
        return put2.put("chapter", jSONObject2.put("name", c5411w.f22017a).put("url", c5411w.f22018b));
    }

    /* renamed from: c */
    public final List m8791c() {
        String string = this.f21300a.getString("downloads", "[]");
        return this.f21303d.m18507N(new C1799C0(1, this, C5274J.class, "decodeEntry", "decodeEntry(Lorg/json/JSONObject;)Lcom/anilili/ui/manga/ReadingEntry;", 0, 29), string);
    }

    /* renamed from: f */
    public final List m8792f() {
        String string = this.f21300a.getString("history", "[]");
        return this.f21302c.m18507N(new C5271I(1, this, C5274J.class, "decodeEntry", "decodeEntry(Lorg/json/JSONObject;)Lcom/anilili/ui/manga/ReadingEntry;", 0, 0), string);
    }

    /* renamed from: g */
    public final boolean m8793g(int i8) {
        List m8797k = m8797k();
        if ((m8797k instanceof Collection) && m8797k.isEmpty()) {
            return false;
        }
        Iterator it = m8797k.iterator();
        while (it.hasNext()) {
            if (((C5379n2) it.next()).f21844a == i8) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: h */
    public final void m8794h(C5379n2 c5379n2, C5359i2 c5359i2, C5411w c5411w) {
        AbstractC5444k.m9028h(c5379n2, "title");
        AbstractC5444k.m9028h(c5359i2, "source");
        AbstractC5444k.m9028h(c5411w, "chapter");
        synchronized (f21299e) {
            try {
                List m8791c = m8791c();
                ArrayList arrayList = new ArrayList();
                for (Object obj : m8791c) {
                    C5399s2 c5399s2 = (C5399s2) obj;
                    if (c5399s2.f21973a.f21844a != c5379n2.f21844a || !AbstractC5444k.m9023c(c5399s2.f21974b.f21756b, c5359i2.f21756b) || !AbstractC5444k.m9023c(c5399s2.f21975c.f22018b, c5411w.f22018b)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList m2334t1 = AbstractC1147p.m2334t1(arrayList);
                C5399s2 c5399s22 = new C5399s2(c5379n2, c5359i2, c5411w);
                int i8 = 0;
                m2334t1.add(0, c5399s22);
                SharedPreferences.Editor edit = this.f21300a.edit();
                JSONArray jSONArray = new JSONArray();
                int size = m2334t1.size();
                while (i8 < size) {
                    Object obj2 = m2334t1.get(i8);
                    i8++;
                    jSONArray.put(m8790e((C5399s2) obj2));
                }
                edit.putString("downloads", jSONArray.toString()).apply();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: i */
    public final void m8795i(C5379n2 c5379n2, C5359i2 c5359i2, C5411w c5411w) {
        AbstractC5444k.m9028h(c5379n2, "title");
        AbstractC5444k.m9028h(c5359i2, "source");
        AbstractC5444k.m9028h(c5411w, "chapter");
        ArrayList m2334t1 = AbstractC1147p.m2334t1(m8792f());
        AbstractC1154w.m2364y0(new C0158f(26, c5379n2), m2334t1);
        m2334t1.add(0, new C5399s2(c5379n2, c5359i2, c5411w));
        SharedPreferences.Editor edit = this.f21300a.edit();
        JSONArray jSONArray = new JSONArray();
        Iterator it = AbstractC1147p.m2326l1(m2334t1, 100).iterator();
        while (it.hasNext()) {
            jSONArray.put(m8790e((C5399s2) it.next()));
        }
        edit.putString("history", jSONArray.toString()).apply();
    }

    /* renamed from: j */
    public final void m8796j(C5379n2 c5379n2, C5359i2 c5359i2, C5411w c5411w) {
        AbstractC5444k.m9028h(c5379n2, "title");
        AbstractC5444k.m9028h(c5359i2, "source");
        AbstractC5444k.m9028h(c5411w, "chapter");
        synchronized (f21299e) {
            try {
                List m8791c = m8791c();
                ArrayList arrayList = new ArrayList();
                for (Object obj : m8791c) {
                    C5399s2 c5399s2 = (C5399s2) obj;
                    if (c5399s2.f21973a.f21844a != c5379n2.f21844a || !AbstractC5444k.m9023c(c5399s2.f21974b.f21756b, c5359i2.f21756b) || !AbstractC5444k.m9023c(c5399s2.f21975c.f22018b, c5411w.f22018b)) {
                        arrayList.add(obj);
                    }
                }
                SharedPreferences.Editor edit = this.f21300a.edit();
                JSONArray jSONArray = new JSONArray();
                int size = arrayList.size();
                int i8 = 0;
                while (i8 < size) {
                    Object obj2 = arrayList.get(i8);
                    i8++;
                    jSONArray.put(m8790e((C5399s2) obj2));
                }
                edit.putString("downloads", jSONArray.toString()).apply();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: k */
    public final List m8797k() {
        String string = this.f21300a.getString("saved", "[]");
        return this.f21301b.m18507N(new C5271I(1, this, C5274J.class, "decode", "decode(Lorg/json/JSONObject;)Lcom/anilili/ui/manga/MangaTitle;", 0, 1), string);
    }

    /* renamed from: l */
    public final Integer m8798l(C5411w c5411w) {
        String m8427F = AbstractC5147m.m8427F("page_", AbstractC3487a.m6337i0(c5411w.f22018b.hashCode(), 16));
        SharedPreferences sharedPreferences = this.f21300a;
        if (sharedPreferences.contains(m8427F)) {
            return Integer.valueOf(sharedPreferences.getInt(m8427F, 0));
        }
        return null;
    }

    /* renamed from: m */
    public final void m8799m(C5411w c5411w, int i8) {
        SharedPreferences.Editor edit = this.f21300a.edit();
        String m8427F = AbstractC5147m.m8427F("page_", AbstractC3487a.m6337i0(c5411w.f22018b.hashCode(), 16));
        if (i8 < 0) {
            i8 = 0;
        }
        edit.putInt(m8427F, i8).apply();
    }

    /* renamed from: n */
    public final void m8800n(C5379n2 c5379n2) {
        AbstractC5444k.m9028h(c5379n2, "title");
        ArrayList m2334t1 = AbstractC1147p.m2334t1(m8797k());
        int size = m2334t1.size();
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                i9 = -1;
                break;
            }
            Object obj = m2334t1.get(i10);
            i10++;
            if (((C5379n2) obj).f21844a == c5379n2.f21844a) {
                break;
            } else {
                i9++;
            }
        }
        if (i9 >= 0) {
            m2334t1.remove(i9);
        } else {
            m2334t1.add(0, c5379n2);
        }
        SharedPreferences.Editor edit = this.f21300a.edit();
        JSONArray jSONArray = new JSONArray();
        int size2 = m2334t1.size();
        while (i8 < size2) {
            Object obj2 = m2334t1.get(i8);
            i8++;
            jSONArray.put(m8789d((C5379n2) obj2));
        }
        edit.putString("saved", jSONArray.toString()).apply();
    }
}
