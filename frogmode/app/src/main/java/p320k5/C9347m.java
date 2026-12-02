package p320k5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;
import p050F6.AbstractC1130L;
import p050F6.C1127I;
import p100L4.C2792A;
import p129P.AbstractC3488b;
import p188W.AbstractC5147m;
import p193W4.C5328b;
import p195W6.AbstractC5444k;
import p259d7.AbstractC6904o;
import p259d7.C6911v;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7045l;
import p266e7.C7047n;
import p266e7.EnumC7048o;
import p300i5.C8077d6;

/* renamed from: k5.m */
/* loaded from: classes3.dex */
public final class C9347m {

    /* renamed from: a */
    public static final C9347m f39369a = new C9347m();

    /* renamed from: b */
    public static final C7047n f39370b;

    /* renamed from: c */
    public static final C7047n f39371c;

    /* renamed from: d */
    public static final C7047n f39372d;

    /* renamed from: e */
    public static final C7047n f39373e;

    /* renamed from: f */
    public static final C7047n f39374f;

    /* renamed from: g */
    public static final C7047n f39375g;

    /* renamed from: h */
    public static final C7047n f39376h;

    /* renamed from: i */
    public static final C7047n f39377i;

    static {
        EnumC7048o enumC7048o = EnumC7048o.f28389n;
        f39370b = new C7047n("data-id=[\\\"'](\\d+)[\\\"']", enumC7048o);
        f39371c = new C7047n("href=[\\\"'](/video[^\\\"']+)[\\\"']", enumC7048o);
        f39372d = new C7047n("data-src=[\\\"'](https?://[^\\\"']+)[\\\"']", enumC7048o);
        f39373e = new C7047n("title=[\\\"']([^\\\"']+)[\\\"']", enumC7048o);
        f39374f = new C7047n("class=[\\\"']duration[\\\"'][^>]*>([^<]+)", enumC7048o);
        EnumC7048o enumC7048o2 = EnumC7048o.f28391p;
        f39375g = new C7047n("<div[^>]*class=[\"']thumb[\"'][^>]*>.*?href=[\"']/gallery/(\\d+)/[\"'].*?data-src=[\"']([^\"']+)[\"'].*?<h2[^>]*class=[\"']g_title[\"'][^>]*>\\s*<a[^>]*>(.*?)</a>", AbstractC1130L.m2244W(enumC7048o, enumC7048o2));
        f39376h = new C7047n("<script\\b[^>]*\\btype\\s*=\\s*[\"']application/ld\\+json[\"'][^>]*>(.*?)</script\\s*>", AbstractC1130L.m2244W(enumC7048o, enumC7048o2));
        f39377i = new C7047n("(?:\\bg_th\\s*=\\s*(?:[\\w$.]+\\s*\\(\\s*[\"'])?|(?:\\$\\.parseJSON|JSON\\.parse)\\s*\\(\\s*[\"'])\\s*(\\{\\s*\"\\d+\"\\s*:[^{}]*\\})");
    }

    /* renamed from: a */
    public static String m15543a(JSONObject jSONObject) {
        Object obj;
        AbstractC5444k.m9028h(jSONObject, "row");
        C6911v m12210w0 = AbstractC6904o.m12210w0(AbstractC6904o.m12211x0(AbstractC6904o.m12213z0("audioLanguage", "audio_language"), new C5328b(jSONObject, 2)), C9327k.f39296u);
        Iterator it = m12210w0.f27721a.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = m12210w0.f27722b.mo350c(it.next());
            if (((String) obj).length() > 0) {
                break;
            }
        }
        return (String) obj;
    }

    /* renamed from: b */
    public static final void m15544b(LinkedHashMap linkedHashMap, Object obj) {
        if (obj instanceof JSONArray) {
            JSONArray jSONArray = (JSONArray) obj;
            int length = jSONArray.length();
            for (int i8 = 0; i8 < length; i8++) {
                m15544b(linkedHashMap, jSONArray.opt(i8));
            }
            return;
        }
        if (obj instanceof JSONObject) {
            JSONObject jSONObject = (JSONObject) obj;
            m15544b(linkedHashMap, jSONObject.opt("@graph"));
            if (AbstractC7056w.m12384B0(jSONObject.optString("@type"), "VideoObject", true)) {
                Object opt = jSONObject.opt("contentUrl");
                String str = null;
                String str2 = opt instanceof String ? (String) opt : null;
                String m15545c = str2 != null ? m15545c(str2) : null;
                String m15543a = m15543a(jSONObject);
                if (m15543a == null) {
                    Object opt2 = jSONObject.opt("inLanguage");
                    if (opt2 instanceof String) {
                        str = (String) opt2;
                    }
                } else {
                    str = m15543a;
                }
                if (m15545c == null || AbstractC7049p.m12354c1(m15545c) || str == null || AbstractC7049p.m12354c1(str)) {
                    return;
                }
                linkedHashMap.put(m15545c, str);
            }
        }
    }

    /* renamed from: c */
    public static String m15545c(String str) {
        EnumC7048o enumC7048o = EnumC7048o.f28389n;
        String obj = AbstractC7049p.m12333E1(AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(new C7047n("\\\\x([0-9a-f]{2})", enumC7048o).m12326f(new C8077d6(15), new C7047n("\\\\u([0-9a-f]{4})", enumC7048o).m12326f(new C8077d6(14), str)), "\\/", "/", false), "\\&", "&", false), "&amp;", "&", true)).toString();
        return AbstractC7056w.m12391I0(obj, "//", false) ? "https:".concat(obj) : AbstractC7056w.m12391I0(obj, "http://", true) ? "https://".concat(AbstractC7049p.m12374w1(obj, "://", obj)) : obj;
    }

    /* renamed from: d */
    public static String m15546d(String str, String str2) {
        String m8443n = AbstractC5147m.m8443n("name=[\\\"']", str2, "[\\\"'][^>]*value=[\\\"']([^\\\"']+)");
        EnumC7048o enumC7048o = EnumC7048o.f28389n;
        AbstractC5444k.m9028h(m8443n, "pattern");
        Pattern compile = Pattern.compile(m8443n, C2792A.m5099a(2));
        AbstractC5444k.m9027g(compile, "compile(...)");
        Matcher matcher = compile.matcher(str);
        AbstractC5444k.m9027g(matcher, "matcher(...)");
        C7045l m6403k = AbstractC3488b.m6403k(matcher, 0, str);
        String str3 = "value=[\\\"']([^\\\"']+)[\\\"'][^>]*name=[\\\"']" + str2 + "[\\\"']";
        AbstractC5444k.m9028h(str3, "pattern");
        Pattern compile2 = Pattern.compile(str3, C2792A.m5099a(2));
        AbstractC5444k.m9027g(compile2, "compile(...)");
        Matcher matcher2 = compile2.matcher(str);
        AbstractC5444k.m9027g(matcher2, "matcher(...)");
        C7045l m6403k2 = AbstractC3488b.m6403k(matcher2, 0, str);
        if (m6403k == null) {
            m6403k = m6403k2;
        }
        if (m6403k != null) {
            return (String) ((C1127I) m6403k.m12317a()).get(1);
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0025, code lost:
    
        if (r0.matcher(r6).find() != false) goto L11;
     */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m15547e(ArrayList arrayList, String str, String str2) {
        String m15545c;
        if (str2 == null || (m15545c = m15545c(str2)) == null) {
            return;
        }
        if (AbstractC7056w.m12391I0(m15545c, "https://", true)) {
            Pattern compile = Pattern.compile("(?i)\\.(?:m3u8|mp4|webm)(?:[?#].*)?$");
            AbstractC5444k.m9027g(compile, "compile(...)");
        }
        m15545c = null;
        if (m15545c == null) {
            return;
        }
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj = arrayList.get(i8);
                i8++;
                if (((C9317j) obj).f39261b.equals(m15545c)) {
                    return;
                }
            }
        }
        arrayList.add(new C9317j(str, m15545c, null));
    }
}
