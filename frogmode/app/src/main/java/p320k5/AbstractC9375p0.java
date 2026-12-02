package p320k5;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;
import p008B.AbstractC0203L;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p300i5.C8077d6;

/* renamed from: k5.p0 */
/* loaded from: classes3.dex */
public abstract class AbstractC9375p0 {

    /* renamed from: a */
    public static final Set f39561a = AbstractC1130L.m2244W("models-public", "models-cumst");

    /* renamed from: a */
    public static final String m15590a(C9132P2 c9132p2) {
        AbstractC5444k.m9028h(c9132p2, "<this>");
        C9227a m15592c = m15592c(c9132p2);
        String str = c9132p2.f38365p;
        if (m15592c != null) {
            String obj = AbstractC7049p.m12333E1(AbstractC7049p.m12375x1('|', str, str)).toString();
            Locale locale = Locale.ROOT;
            String lowerCase = obj.toLowerCase(locale);
            AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
            String lowerCase2 = m15592c.f38887a.toLowerCase(locale);
            AbstractC5444k.m9027g(lowerCase2, "toLowerCase(...)");
            String lowerCase3 = m15592c.f38888b.toLowerCase(locale);
            AbstractC5444k.m9027g(lowerCase3, "toLowerCase(...)");
            StringBuilder sb = new StringBuilder("model|");
            sb.append(lowerCase2);
            sb.append("|");
            return AbstractC0203L.m515p(sb, lowerCase3, "|", lowerCase);
        }
        String obj2 = AbstractC7049p.m12333E1(c9132p2.f38366q).toString();
        String m12336H1 = AbstractC7049p.m12336H1(AbstractC7049p.m12376y1('#', obj2, obj2), '/');
        Locale locale2 = Locale.ROOT;
        String lowerCase4 = m12336H1.toLowerCase(locale2);
        AbstractC5444k.m9027g(lowerCase4, "toLowerCase(...)");
        if (AbstractC7049p.m12354c1(lowerCase4)) {
            String lowerCase5 = str.toLowerCase(locale2);
            AbstractC5444k.m9027g(lowerCase5, "toLowerCase(...)");
            return lowerCase5 + "|" + c9132p2.f38350a;
        }
        String lowerCase6 = str.toLowerCase(locale2);
        AbstractC5444k.m9027g(lowerCase6, "toLowerCase(...)");
        return lowerCase6 + "|" + lowerCase4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x003a, code lost:
    
        if (m15597h(r1) != false) goto L15;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String m15591b(C9132P2 c9132p2) {
        String str;
        String str2;
        String obj;
        AbstractC5444k.m9028h(c9132p2, "<this>");
        C9227a m15592c = m15592c(c9132p2);
        String m12363l1 = AbstractC7049p.m12363l1(AbstractC7049p.m12333E1(c9132p2.f38367r).toString(), "@");
        if (!m15597h(m12363l1)) {
            m12363l1 = null;
        }
        if (m15592c != null && (str2 = m15592c.f38888b) != null && (obj = AbstractC7049p.m12333E1(str2).toString()) != null) {
            str = AbstractC7049p.m12363l1(obj, "@");
        }
        str = null;
        if (m12363l1 != null) {
            return m12363l1;
        }
        if (str != null) {
            return str;
        }
        String m8442m = m15592c != null ? AbstractC5147m.m8442m(m15595f(m15592c.f38887a), " creator") : null;
        return m8442m == null ? "Creator" : m8442m;
    }

    /* renamed from: c */
    public static final C9227a m15592c(C9132P2 c9132p2) {
        AbstractC5444k.m9028h(c9132p2, "<this>");
        List m12369r1 = AbstractC7049p.m12369r1(c9132p2.f38365p, new char[]{'|'}, 0, 6);
        if (m12369r1.size() != 4 || !f39561a.contains(m12369r1.get(0))) {
            m12369r1 = null;
        }
        if (m12369r1 != null) {
            return new C9227a((String) m12369r1.get(1), (String) m12369r1.get(2), (String) m12369r1.get(0));
        }
        return null;
    }

    /* renamed from: d */
    public static final String m15593d(C9132P2 c9132p2) {
        Object obj;
        AbstractC5444k.m9028h(c9132p2, "<this>");
        Iterator it = c9132p2.f38364o.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            String str = (String) obj;
            if (AbstractC7056w.m12384B0(str, "Photos", true) || AbstractC7056w.m12384B0(str, "Videos", true) || AbstractC7056w.m12384B0(str, "Mixed", true)) {
                break;
            }
        }
        String str2 = (String) obj;
        if (str2 == null) {
            return "Media";
        }
        if (str2.length() > 0) {
            StringBuilder sb = new StringBuilder();
            String valueOf = String.valueOf(str2.charAt(0));
            AbstractC5444k.m9026f(valueOf, "null cannot be cast to non-null type java.lang.String");
            String upperCase = valueOf.toUpperCase(Locale.ROOT);
            AbstractC5444k.m9027g(upperCase, "toUpperCase(...)");
            sb.append((Object) upperCase);
            String substring = str2.substring(1);
            AbstractC5444k.m9027g(substring, "substring(...)");
            sb.append(substring);
            str2 = sb.toString();
        }
        return str2 != null ? str2 : "Media";
    }

    /* renamed from: e */
    public static final String m15594e(C9132P2 c9132p2) {
        AbstractC5444k.m9028h(c9132p2, "<this>");
        Pattern compile = Pattern.compile("\\s+");
        AbstractC5444k.m9027g(compile, "compile(...)");
        String str = c9132p2.f38363n;
        AbstractC5444k.m9028h(str, "input");
        String replaceAll = compile.matcher(str).replaceAll(" ");
        AbstractC5444k.m9027g(replaceAll, "replaceAll(...)");
        String obj = AbstractC7049p.m12333E1(replaceAll).toString();
        if (AbstractC7049p.m12354c1(obj)) {
            return m15593d(c9132p2).concat(" post");
        }
        String m12376y1 = AbstractC7049p.m12376y1('\n', obj, obj);
        String obj2 = AbstractC7049p.m12333E1(AbstractC7049p.m12377z1(m12376y1, "  ", m12376y1)).toString();
        return obj2.length() <= 62 ? obj2 : AbstractC5147m.m8442m(AbstractC7049p.m12335G1(AbstractC7049p.m12332D1(59, obj2)).toString(), "…");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /* renamed from: f */
    public static final String m15595f(String str) {
        AbstractC5444k.m9028h(str, "value");
        String lowerCase = str.toLowerCase(Locale.ROOT);
        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
        switch (lowerCase.hashCode()) {
            case -2068561556:
                if (lowerCase.equals("onlyfans")) {
                    return "OnlyFans";
                }
                break;
            case -1383378634:
                if (lowerCase.equals("boosty")) {
                    return "Boosty";
                }
                break;
            case -1281837608:
                if (lowerCase.equals("fanbox")) {
                    return "Fanbox";
                }
                break;
            case -1281821363:
                if (lowerCase.equals("fansly")) {
                    return "Fansly";
                }
                break;
            case -791149963:
                if (lowerCase.equals("patreon")) {
                    return "Patreon";
                }
                break;
            case -122230700:
                if (lowerCase.equals("candfans")) {
                    return "CandFans";
                }
                break;
        }
        List m12369r1 = AbstractC7049p.m12369r1(AbstractC7056w.m12389G0(AbstractC7056w.m12389G0(str, '-', ' '), '_', ' '), new char[]{' '}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : m12369r1) {
            if (!AbstractC7049p.m12354c1((String) obj)) {
                arrayList.add(obj);
            }
        }
        return AbstractC1147p.m2306R0(arrayList, " ", null, null, 0, null, new C8077d6(19), 30);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0147 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e0 A[SYNTHETIC] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ArrayList m15596g(List list) {
        boolean z8;
        String str;
        AbstractC5444k.m9028h(list, "items");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C9132P2 c9132p2 = (C9132P2) it.next();
            String m15590a = m15590a(c9132p2);
            C9132P2 c9132p22 = (C9132P2) linkedHashMap.get(m15590a);
            if (c9132p22 != null) {
                ArrayList m2317c1 = AbstractC1147p.m2317c1(c9132p22.f38364o, c9132p2.f38364o);
                HashSet hashSet = new HashSet();
                ArrayList arrayList = new ArrayList();
                int size = m2317c1.size();
                int i8 = 0;
                while (i8 < size) {
                    Object obj = m2317c1.get(i8);
                    i8++;
                    String lowerCase = ((String) obj).toLowerCase(Locale.ROOT);
                    AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
                    if (hashSet.add(lowerCase)) {
                        arrayList.add(obj);
                    }
                }
                String str2 = c9132p22.f38361l;
                if (AbstractC7049p.m12354c1(str2)) {
                    str2 = c9132p2.f38361l;
                }
                String str3 = str2;
                String str4 = c9132p22.f38362m;
                if (AbstractC7049p.m12354c1(str4)) {
                    str4 = c9132p2.f38362m;
                }
                String str5 = str4;
                String str6 = c9132p22.f38363n;
                if (AbstractC7049p.m12354c1(str6)) {
                    str6 = c9132p2.f38363n;
                }
                String str7 = str6;
                String str8 = c9132p22.f38367r;
                if (!m15597h(str8)) {
                    str8 = null;
                }
                if (str8 == null) {
                    String str9 = c9132p2.f38367r;
                    String str10 = m15597h(str9) ? str9 : null;
                    if (str10 == null) {
                        str8 = "";
                    } else {
                        str = str10;
                        c9132p2 = C9132P2.m15267a(c9132p22, null, null, null, 0, 0, str3, str5, str7, arrayList, null, null, str, 0, null, null, 16615423);
                    }
                }
                str = str8;
                c9132p2 = C9132P2.m15267a(c9132p22, null, null, null, 0, 0, str3, str5, str7, arrayList, null, null, str, 0, null, null, 16615423);
            }
            linkedHashMap.put(m15590a, c9132p2);
        }
        HashSet hashSet2 = new HashSet();
        Collection values = linkedHashMap.values();
        AbstractC5444k.m9027g(values, "<get-values>(...)");
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : values) {
            C9132P2 c9132p23 = (C9132P2) obj2;
            if (AbstractC5444k.m9023c(c9132p23.f38354e, "MODEL_POST")) {
                String str11 = c9132p23.f38361l;
                if (!AbstractC7049p.m12354c1(str11)) {
                    String m12376y1 = AbstractC7049p.m12376y1('?', str11, str11);
                    String m12336H1 = AbstractC7049p.m12336H1(AbstractC7049p.m12376y1('#', m12376y1, m12376y1), '/');
                    Locale locale = Locale.ROOT;
                    String lowerCase2 = m12336H1.toLowerCase(locale);
                    AbstractC5444k.m9027g(lowerCase2, "toLowerCase(...)");
                    String lowerCase3 = m15593d(c9132p23).toLowerCase(locale);
                    AbstractC5444k.m9027g(lowerCase3, "toLowerCase(...)");
                    StringBuilder m518s = AbstractC0203L.m518s(lowerCase2, "|");
                    m518s.append(c9132p23.f38357h);
                    m518s.append("|");
                    m518s.append(lowerCase3);
                    z8 = hashSet2.add(m518s.toString());
                    if (!z8) {
                        arrayList2.add(obj2);
                    }
                }
            }
            z8 = true;
            if (!z8) {
            }
        }
        return arrayList2;
    }

    /* renamed from: h */
    public static final boolean m15597h(String str) {
        String obj = AbstractC7049p.m12333E1(str).toString();
        if (!AbstractC7049p.m12354c1(obj)) {
            for (int i8 = 0; i8 < obj.length(); i8++) {
                if (!Character.isDigit(obj.charAt(i8))) {
                    if (AbstractC7056w.m12391I0(obj, "http://", true) || AbstractC7056w.m12391I0(obj, "https://", true) || AbstractC7056w.m12391I0(obj, "www.", true)) {
                        return false;
                    }
                    Set m2244W = AbstractC1130L.m2244W("model_post", "model post", "post", "creator", "unknown");
                    AbstractC5444k.m9027g(obj.toLowerCase(Locale.ROOT), "toLowerCase(...)");
                    return !m2244W.contains(r6);
                }
            }
        }
        return false;
    }
}
