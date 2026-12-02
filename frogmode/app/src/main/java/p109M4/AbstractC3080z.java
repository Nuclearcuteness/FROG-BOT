package p109M4;

import java.util.LinkedHashMap;
import java.util.Map;
import p013B4.C0340b;
import p050F6.AbstractC1125G;
import p195W6.AbstractC5444k;
import p266e7.C7047n;

/* renamed from: M4.z */
/* loaded from: classes.dex */
public abstract class AbstractC3080z {

    /* renamed from: a */
    public static final C7047n f11087a = new C7047n("(?i)\\b(?:https?|wss?)://[^\\s\\]})>,\"']+");

    /* renamed from: b */
    public static final C7047n f11088b = new C7047n("(?i)\\bBearer\\s+[A-Za-z0-9._~+\\-/]+=*");

    /* renamed from: c */
    public static final C7047n f11089c = new C7047n("(?i)\\b[A-Z0-9._%+-]+@[A-Z0-9.-]+\\.[A-Z]{2,}\\b");

    /* renamed from: d */
    public static final C7047n f11090d = new C7047n("\\beyJ[A-Za-z0-9_-]{8,}\\.[A-Za-z0-9_-]{8,}\\.[A-Za-z0-9_-]{8,}\\b");

    /* renamed from: e */
    public static final C7047n f11091e = new C7047n("(?i)([\\\"']?)(authorization|cookie|set-cookie|access[_-]?token|refresh[_-]?token|token|password|passwd|secret|query|title|slug|url|uri|referer|mediaId|data|body)\\1\\s*([=:])\\s*(\\\"[^\\\"]*\\\"|'[^']*'|[^\\s,;}]+)");

    /* renamed from: f */
    public static final C7047n f11092f = new C7047n("(?i)^(authorization|cookie|set-cookie|access[_-]?token|refresh[_-]?token|token|password|passwd|secret|query|title|slug|url|uri|referer|mediaId|data|body)$");

    /* renamed from: a */
    public static LinkedHashMap m5457a(Map map) {
        String str;
        String m5458b;
        AbstractC5444k.m9028h(map, "attributes");
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC1125G.m2224c0(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            String str2 = (String) entry.getKey();
            Object value = entry.getValue();
            if (f11092f.m12325e(str2)) {
                m5458b = "<redacted>";
            } else {
                if (value == null || (str = value.toString()) == null) {
                    str = "null";
                }
                m5458b = m5458b(str);
            }
            linkedHashMap.put(key, m5458b);
        }
        return linkedHashMap;
    }

    /* renamed from: b */
    public static String m5458b(String str) {
        AbstractC5444k.m9028h(str, "value");
        String m12327g = f11089c.m12327g(f11090d.m12327g(f11088b.m12327g(f11087a.m12326f(new C0340b(13), str), "Bearer <redacted>"), "<redacted>"), "<redacted-email>");
        return f11091e.m12326f(new C0340b(14), m12327g);
    }
}
