package p320k5;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;
import p041E6.C0911j;
import p050F6.AbstractC1124F;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p050F6.C1119A;
import p050F6.C1127I;
import p050F6.C1157z;
import p068H7.C1497g;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p129P.AbstractC3487a;
import p174U3.AbstractC4759u;
import p184V4.C4986j;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p195W6.C5457x;
import p241b7.C6434f;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7045l;
import p266e7.C7047n;
import p449z7.C12470D;
import p449z7.C12472F;
import p449z7.C12504y;
import p449z7.C12505z;

/* renamed from: k5.q7 */
/* loaded from: classes3.dex */
public abstract class AbstractC9391q7 {

    /* renamed from: a */
    public static final C7047n f39635a = new C7047n("(?i)(?:^|[^a-z0-9])(?:s(\\d{1,3})[ ._-]*e(\\d{1,4})|(\\d{1,3})x(\\d{1,4}))(?!\\d)");

    /* renamed from: b */
    public static final C7047n f39636b = new C7047n("(?i)^(?:[ ._-]*[ex]\\d+|[ _]*[-+&][ _]*(?:s\\d+[ ._-]*e|e)?\\d{1,4})(?![a-z0-9])");

    /* renamed from: c */
    public static final C7047n f39637c = new C7047n("(?i)(?:^|[^a-z])(?:sample|trailer|featurette|promo)(?:[^a-z]|$)");

    /* renamed from: d */
    public static final C7047n f39638d = new C7047n("(?i)(?:[0-9a-f-]{12,}|\\d+|file|video|stream|play|master|index|playlist|manifest)?(?:\\.(?:mp4|m4v|mkv|webm|m3u8|mpd))?");

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x011d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x011e A[Catch: IOException -> 0x012b, TRY_LEAVE, TryCatch #0 {IOException -> 0x012b, blocks: (B:11:0x003c, B:13:0x0119, B:17:0x011e, B:20:0x0071, B:22:0x0078, B:24:0x007e, B:26:0x0086, B:29:0x0090, B:32:0x009c, B:35:0x00a4, B:36:0x00c0, B:38:0x00c6, B:40:0x00dc), top: B:10:0x003c }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a4 A[Catch: IOException -> 0x012b, TryCatch #0 {IOException -> 0x012b, blocks: (B:11:0x003c, B:13:0x0119, B:17:0x011e, B:20:0x0071, B:22:0x0078, B:24:0x007e, B:26:0x0086, B:29:0x0090, B:32:0x009c, B:35:0x00a4, B:36:0x00c0, B:38:0x00c6, B:40:0x00dc), top: B:10:0x003c }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.util.Set] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x010e -> B:13:0x0119). Please report as a decompilation issue!!! */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m15617a(C9230a2 c9230a2, C12470D c12470d, Set set, Set set2, C0911j c0911j, AbstractC3097c abstractC3097c) {
        C9364n7 c9364n7;
        int i8;
        Set set3;
        C9230a2 c9230a22;
        C12505z c12505z;
        C12505z c12505z2;
        LinkedHashSet linkedHashSet;
        C12470D c12470d2;
        C0911j c0911j2;
        C9364n7 c9364n72;
        Set set4;
        String str;
        C9230a2 c9230a23;
        if (abstractC3097c instanceof C9364n7) {
            c9364n7 = (C9364n7) abstractC3097c;
            int i9 = c9364n7.f39502y;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c9364n7.f39502y = i9 - Integer.MIN_VALUE;
                Object obj = c9364n7.f39501x;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c9364n7.f39502y;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C12505z m15620d = m15620d(c9230a2.f38902a.getUrl());
                    if (m15620d != null) {
                        set3 = set;
                        c9230a22 = c9230a2;
                        c12505z = m15620d;
                        c12505z2 = c12505z;
                        linkedHashSet = new LinkedHashSet();
                        c12470d2 = c12470d;
                        c0911j2 = c0911j;
                        c9364n72 = c9364n7;
                        set4 = set2;
                        if (linkedHashSet.size() <= 5) {
                            str = (String) AbstractC1147p.m2308T0(c12505z.f52737f);
                            if (str == null) {
                            }
                            if (!m15619c(str, c0911j2, null)) {
                            }
                        }
                    }
                    return null;
                }
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C5457x c5457x = c9364n7.f39500w;
                Set set5 = c9364n7.f39499v;
                C12505z c12505z3 = c9364n7.f39498u;
                C0911j c0911j3 = c9364n7.f39497t;
                Set set6 = c9364n7.f39496s;
                set3 = c9364n7.f39495r;
                C12470D c12470d3 = c9364n7.f39494q;
                c9230a22 = c9364n7.f39493p;
                try {
                    AbstractC4759u.m7881Y(obj);
                    linkedHashSet = set5;
                    c9364n72 = c9364n7;
                    set4 = set6;
                    c9230a23 = (C9230a2) obj;
                } catch (IOException unused) {
                }
                if (c9230a23 != null) {
                    c12505z = (C12505z) c5457x.f22113m;
                    if (c12505z != null) {
                        c0911j2 = c0911j3;
                        c12470d2 = c12470d3;
                        c12505z2 = c12505z3;
                        if (linkedHashSet.size() <= 5 && linkedHashSet.add(c12505z) && !set3.contains(c12505z.f52735d) && !set4.contains(c12505z.f52740i)) {
                            str = (String) AbstractC1147p.m2308T0(c12505z.f52737f);
                            if (str == null) {
                                str = "";
                            }
                            if (!m15619c(str, c0911j2, null)) {
                                C12472F c12472f = new C12472F();
                                c12472f.f52579a = c12505z;
                                c12472f.m19715e("Range", "bytes=0-4095");
                                for (Map.Entry<String, String> entry : c9230a22.f38902a.getHeaders().entrySet()) {
                                    c12472f.m19715e(entry.getKey(), entry.getValue());
                                }
                                C1497g m19712b = c12472f.m19712b();
                                C5457x c5457x2 = new C5457x();
                                C4986j c4986j = new C4986j(c5457x2, c12505z, set3, c12505z2, c9230a22, 9);
                                c9364n72.f39493p = c9230a22;
                                c9364n72.f39494q = c12470d2;
                                c9364n72.f39495r = set3;
                                c9364n72.f39496s = set4;
                                c9364n72.f39497t = c0911j2;
                                c9364n72.f39498u = c12505z2;
                                c9364n72.f39499v = linkedHashSet;
                                c9364n72.f39500w = c5457x2;
                                c9364n72.f39502y = 1;
                                Object m15176g = AbstractC9053G4.m15176g(c12470d2, m19712b, c4986j, c9364n72);
                                if (m15176g == enumC2975a) {
                                    return enumC2975a;
                                }
                                C12505z c12505z4 = c12505z2;
                                c12470d3 = c12470d2;
                                obj = m15176g;
                                c12505z3 = c12505z4;
                                c0911j3 = c0911j2;
                                c5457x = c5457x2;
                                c9230a23 = (C9230a2) obj;
                                if (c9230a23 != null) {
                                    return c9230a23;
                                }
                            }
                        }
                    }
                    return null;
                }
            }
        }
        c9364n7 = new C9364n7(abstractC3097c);
        Object obj2 = c9364n7.f39501x;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c9364n7.f39502y;
        if (i8 != 0) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00e1, code lost:
    
        if (r9.equals("Origin") != false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00e7, code lost:
    
        if (r9.equals("Referer") == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0111, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00e9, code lost:
    
        r10 = new p449z7.C12504y();
        r10.m19782i(null, r7);
        r10 = r10.m19777d();
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00f6, code lost:
    
        r10 = null;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Map m15618b(JSONObject jSONObject) {
        JSONObject optJSONObject;
        LinkedHashMap linkedHashMap;
        String str;
        String obj;
        C12505z c12505z;
        JSONObject optJSONObject2 = jSONObject.optJSONObject("behaviorHints");
        C1119A c1119a = C1119A.f3913m;
        if (optJSONObject2 != null && (optJSONObject = optJSONObject2.optJSONObject("proxyHeaders")) != null) {
            JSONObject optJSONObject3 = optJSONObject.optJSONObject("response");
            if (optJSONObject3 == null || optJSONObject3.length() <= 0) {
                JSONObject optJSONObject4 = optJSONObject.optJSONObject("request");
                if (optJSONObject4 != null) {
                    Map m2226e0 = AbstractC1125G.m2226e0(new C0911j("user-agent", "User-Agent"), new C0911j("referer", "Referer"), new C0911j("origin", "Origin"), new C0911j("accept", "Accept"), new C0911j("accept-language", "Accept-Language"));
                    linkedHashMap = new LinkedHashMap();
                    Iterator<String> keys = optJSONObject4.keys();
                    loop0: while (keys.hasNext()) {
                        String next = keys.next();
                        AbstractC5444k.m9025e(next);
                        String lowerCase = next.toLowerCase(Locale.ROOT);
                        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
                        str = (String) m2226e0.get(lowerCase);
                        if (str != null) {
                            Object opt = optJSONObject4.opt(next);
                            String str2 = opt instanceof String ? (String) opt : null;
                            if (str2 != null && (obj = AbstractC7049p.m12333E1(str2).toString()) != null && obj.length() != 0 && obj.length() <= 1024) {
                                int i8 = 0;
                                while (true) {
                                    if (i8 >= obj.length()) {
                                        break;
                                    }
                                    char charAt = obj.charAt(i8);
                                    if (charAt == '\r' || charAt == '\n') {
                                        break loop0;
                                    }
                                    i8++;
                                }
                            }
                        }
                    }
                    return linkedHashMap;
                }
            }
            return null;
        }
        return c1119a;
        if (c12505z != null && c12505z.f52741j && c12505z.f52733b.length() <= 0 && c12505z.f52734c.length() <= 0) {
            linkedHashMap.put(str, obj);
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x008e, code lost:
    
        if (p320k5.AbstractC9391q7.f39636b.m12322a(r5) == false) goto L20;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean m15619c(String str, C0911j c0911j, String str2) {
        if (!f39637c.m12322a(str)) {
            C7045l m12323b = f39635a.m12323b(str, 0);
            if (m12323b != null) {
                CharSequence charSequence = (CharSequence) ((C1127I) m12323b.m12317a()).get(1);
                if (charSequence.length() == 0) {
                    charSequence = (String) ((C1127I) m12323b.m12317a()).get(3);
                }
                int parseInt = Integer.parseInt((String) charSequence);
                CharSequence charSequence2 = (CharSequence) ((C1127I) m12323b.m12317a()).get(2);
                if (charSequence2.length() == 0) {
                    charSequence2 = (String) ((C1127I) m12323b.m12317a()).get(4);
                }
                int parseInt2 = Integer.parseInt((String) charSequence2);
                String substring = str.substring(m12323b.m12318b().f25936n + 1);
                AbstractC5444k.m9027g(substring, "substring(...)");
                if (AbstractC5444k.m9023c(c0911j, new C0911j(Integer.valueOf(parseInt), Integer.valueOf(parseInt2)))) {
                    if (m12323b.m12320d() == null) {
                    }
                }
            }
            if (str2 != null) {
                if (AbstractC7049p.m12340O0(AbstractC5147m.m8443n(" ", AbstractC9202X1.m15361b(str), " "), " " + AbstractC9202X1.m15361b(str2) + " ", false)) {
                }
            }
            return true;
        }
        return false;
    }

    /* renamed from: d */
    public static final C12505z m15620d(String str) {
        C12505z c12505z;
        int i8 = 0;
        AbstractC5444k.m9028h(str, "<this>");
        try {
            C12504y c12504y = new C12504y();
            c12504y.m19782i(null, str);
            c12505z = c12504y.m19777d();
        } catch (IllegalArgumentException unused) {
            c12505z = null;
        }
        if (c12505z != null) {
            String m12336H1 = AbstractC7049p.m12336H1(c12505z.f52735d, '.');
            if (AbstractC9053G4.m15183n(c12505z) && c12505z.f52733b.length() == 0 && c12505z.f52734c.length() == 0 && c12505z.f52736e == 443 && AbstractC7049p.m12341P0(m12336H1, '.') && !AbstractC7056w.m12383A0(m12336H1, ".local", false) && !AbstractC7056w.m12383A0(m12336H1, ".localhost", false) && !AbstractC7056w.m12383A0(m12336H1, ".internal", false)) {
                while (true) {
                    if (i8 >= m12336H1.length()) {
                        break;
                    }
                    char charAt = m12336H1.charAt(i8);
                    if ('a' > charAt || charAt >= '{') {
                        i8++;
                    } else if (!AbstractC7049p.m12341P0(m12336H1, ':')) {
                        return c12505z;
                    }
                }
            }
        }
        return null;
    }

    /* renamed from: e */
    public static final List m15621e(JSONArray jSONArray) {
        if (jSONArray == null) {
            return C1157z.f3959m;
        }
        C6434f m6345m0 = AbstractC3487a.m6345m0(0, jSONArray.length());
        ArrayList arrayList = new ArrayList();
        Iterator it = m6345m0.iterator();
        while (it.hasNext()) {
            JSONObject optJSONObject = jSONArray.optJSONObject(((AbstractC1124F) it).mo2221a());
            if (optJSONObject != null) {
                arrayList.add(optJSONObject);
            }
        }
        return arrayList;
    }
}
