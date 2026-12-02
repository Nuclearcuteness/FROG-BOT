package p320k5;

import android.content.Context;
import android.content.SharedPreferences;
import com.anilili.MiruroApp;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;
import p041E6.C0913l;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.C1120B;
import p050F6.C1157z;
import p129P.AbstractC3487a;
import p152R6.AbstractC4000l;
import p174U3.AbstractC4759u;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5130d0;
import p195W6.AbstractC5444k;
import p241b7.C6433e;
import p241b7.C6434f;
import p247c4.C6491A;
import p266e7.AbstractC7034a;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;

/* renamed from: k5.p4 */
/* loaded from: classes3.dex */
public final class C9379p4 {

    /* renamed from: c */
    public static SharedPreferences f39577c;

    /* renamed from: d */
    public static Context f39578d;

    /* renamed from: e */
    public static File f39579e;

    /* renamed from: a */
    public static final C9379p4 f39575a = new C9379p4();

    /* renamed from: b */
    public static final List f39576b = AbstractC1148q.m2345h0(new C9370o4("iptv-us", 48, "Community TV · United States", "https://iptv-org.github.io/iptv/countries/us.m3u", "United States"), new C9370o4("iptv-ca", 48, "Community TV · Canada", "https://iptv-org.github.io/iptv/countries/ca.m3u", "Canada"), new C9370o4("iptv-uk", 48, "Community TV · United Kingdom", "https://iptv-org.github.io/iptv/countries/uk.m3u", "United Kingdom"), new C9370o4("iptv-sports", 32, "Community Sports · Worldwide", "https://iptv-org.github.io/iptv/categories/sports.m3u", "Worldwide"), new C9370o4("daddy-live", 48, "DaddyLive · 24/7 directory", "https://thedaddy.li/24-7-channels.php", "Worldwide"), new C9370o4("public-iptv", 56, "Public IPTV", "https://publiciptv.com/countries", null), new C9370o4("iptv-world", 56, "Community TV · Worldwide", "https://iptv-org.github.io/iptv/index.m3u", null), new C9370o4("famelack", 56, "Famelack", "https://raw.githubusercontent.com/famelack/famelack-data/main/tv/categories/all.json", null));

    /* renamed from: f */
    public static List f39580f = C1157z.f3959m;

    /* renamed from: g */
    public static Set f39581g = C1120B.f3914m;

    /* renamed from: h */
    public static final C5130d0 f39582h = AbstractC5157r.m8562Q(0);

    /* renamed from: a */
    public static void m15598a(String str, C9370o4 c9370o4) {
        File file;
        AbstractC5444k.m9028h(c9370o4, "source");
        if (AbstractC7049p.m12354c1(str) || (file = f39579e) == null) {
            return;
        }
        Pattern compile = Pattern.compile("[^a-zA-Z0-9._-]");
        AbstractC5444k.m9027g(compile, "compile(...)");
        String str2 = c9370o4.f39535a;
        AbstractC5444k.m9028h(str2, "input");
        String replaceAll = compile.matcher(str2).replaceAll("_");
        AbstractC5444k.m9027g(replaceAll, "replaceAll(...)");
        File m7149z0 = AbstractC4000l.m7149z0(file, replaceAll.concat(".m3u"));
        File m7149z02 = AbstractC4000l.m7149z0(file, replaceAll.concat(".tmp"));
        try {
            AbstractC4000l.m7140B0(m7149z02, str, AbstractC7034a.f28352a);
            if (m7149z02.renameTo(m7149z0)) {
                return;
            }
            AbstractC4000l.m7140B0(m7149z0, str, AbstractC7034a.f28352a);
            m7149z02.delete();
        } catch (Throwable th) {
            AbstractC4759u.m7903z(th);
        }
    }

    /* renamed from: b */
    public static C9361n4 m15599b(C9370o4 c9370o4) {
        Object m7903z;
        AbstractC5444k.m9028h(c9370o4, "source");
        File file = f39579e;
        C9361n4 c9361n4 = null;
        if (file != null) {
            Pattern compile = Pattern.compile("[^a-zA-Z0-9._-]");
            AbstractC5444k.m9027g(compile, "compile(...)");
            String str = c9370o4.f39535a;
            AbstractC5444k.m9028h(str, "input");
            String replaceAll = compile.matcher(str).replaceAll("_");
            AbstractC5444k.m9027g(replaceAll, "replaceAll(...)");
            File m7149z0 = AbstractC4000l.m7149z0(file, replaceAll.concat(".m3u"));
            if (m7149z0.isFile()) {
                try {
                    m7903z = AbstractC4000l.m7148y0(m7149z0);
                } catch (Throwable th) {
                    m7903z = AbstractC4759u.m7903z(th);
                }
                if (m7903z instanceof C0913l) {
                    m7903z = null;
                }
                String str2 = (String) m7903z;
                if (str2 != null) {
                    if (AbstractC7049p.m12354c1(str2)) {
                        str2 = null;
                    }
                    if (str2 != null) {
                        c9361n4 = new C9361n4(str2, System.currentTimeMillis() - m7149z0.lastModified() < 21600000);
                    }
                }
            }
        }
        return c9361n4;
    }

    /* renamed from: c */
    public static ArrayList m15600c() {
        ArrayList m2317c1 = AbstractC1147p.m2317c1(f39576b, f39580f);
        ArrayList arrayList = new ArrayList();
        int size = m2317c1.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = m2317c1.get(i8);
            i8++;
            if (!f39581g.contains(((C9370o4) obj).f39535a)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: e */
    public static boolean m15601e(C9370o4 c9370o4) {
        AbstractC5444k.m9028h(c9370o4, "source");
        if (!c9370o4.f39540f) {
            String str = c9370o4.f39535a;
            if (AbstractC7056w.m12391I0(str, "pasted-", false)) {
                if (AbstractC5444k.m9023c(c9370o4.f39537c, "local:".concat(str))) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: f */
    public static C6491A m15602f(String str) {
        Context context = f39578d;
        if (context != null) {
            return new C6491A(context, AbstractC5147m.m8427F("live-m3u-", str));
        }
        return null;
    }

    /* renamed from: g */
    public static void m15603g() {
        SharedPreferences.Editor edit;
        SharedPreferences.Editor putStringSet;
        SharedPreferences.Editor putString;
        JSONArray jSONArray = new JSONArray();
        for (C9370o4 c9370o4 : f39580f) {
            jSONArray.put(new JSONObject().put("id", c9370o4.f39535a).put("name", c9370o4.f39536b).put("url", c9370o4.f39537c).put("country", c9370o4.f39538d));
        }
        SharedPreferences sharedPreferences = f39577c;
        if (sharedPreferences != null && (edit = sharedPreferences.edit()) != null && (putStringSet = edit.putStringSet("disabled", f39581g)) != null && (putString = putStringSet.putString("custom", jSONArray.toString())) != null) {
            putString.apply();
        }
        C9352m4 c9352m4 = C9352m4.f39410a;
        C9352m4.f39412c = null;
        AbstractC5147m.m8423B(f39582h, 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v6, types: [E6.l] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* renamed from: d */
    public final synchronized void m15604d(MiruroApp miruroApp) {
        ?? m7903z;
        if (f39577c != null) {
            return;
        }
        SharedPreferences sharedPreferences = miruroApp.getApplicationContext().getSharedPreferences("frog_live_tv_sources", 0);
        f39577c = sharedPreferences;
        f39578d = miruroApp.getApplicationContext();
        File file = new File(miruroApp.getApplicationContext().getCacheDir(), "live-tv-playlists");
        file.mkdirs();
        f39579e = file;
        Set<String> set = C1120B.f3914m;
        Set<String> stringSet = sharedPreferences.getStringSet("disabled", set);
        if (stringSet != null) {
            set = stringSet;
        }
        f39581g = set;
        try {
            JSONArray jSONArray = new JSONArray(sharedPreferences.getString("custom", "[]"));
            C6434f m6345m0 = AbstractC3487a.m6345m0(0, jSONArray.length());
            m7903z = new ArrayList();
            C6433e it = m6345m0.iterator();
            while (it.f25940o) {
                JSONObject optJSONObject = jSONArray.optJSONObject(it.mo2221a());
                C9370o4 c9370o4 = null;
                if (optJSONObject != null) {
                    String optString = optJSONObject.optString("id");
                    String optString2 = optJSONObject.optString("name");
                    String optString3 = optJSONObject.optString("url");
                    AbstractC5444k.m9025e(optString);
                    if (!AbstractC7049p.m12354c1(optString)) {
                        AbstractC5444k.m9025e(optString2);
                        if (!AbstractC7049p.m12354c1(optString2)) {
                            AbstractC5444k.m9025e(optString3);
                            if (!AbstractC7049p.m12354c1(optString3)) {
                                String optString4 = optJSONObject.optString("country", "Custom");
                                AbstractC5444k.m9027g(optString4, "optString(...)");
                                c9370o4 = new C9370o4(optString, 16, optString2, optString3, optString4);
                            }
                        }
                    }
                }
                if (c9370o4 != null) {
                    m7903z.add(c9370o4);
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
        f39580f = c1157z2;
        C5130d0 c5130d0 = f39582h;
        c5130d0.m8390g(c5130d0.m8389f() + 1);
    }
}
