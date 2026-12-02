package p091K4;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p050F6.AbstractC1147p;
import p050F6.C1127I;
import p100L4.C2792A;
import p195W6.AbstractC5444k;
import p241b7.C6434f;
import p259d7.AbstractC6904o;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7045l;
import p266e7.C7047n;
import p266e7.EnumC7048o;
import p311j5.AbstractC8939a;

/* renamed from: K4.E1 */
/* loaded from: classes3.dex */
public abstract class AbstractC2051E1 {

    /* renamed from: a */
    public static final C7047n f7446a;

    /* renamed from: b */
    public static final C7047n f7447b;

    /* renamed from: c */
    public static final C7047n f7448c;

    /* renamed from: d */
    public static final C7047n f7449d;

    /* renamed from: e */
    public static final C7047n f7450e;

    /* renamed from: f */
    public static final C7047n f7451f;

    /* renamed from: g */
    public static final C7047n f7452g;

    /* renamed from: h */
    public static final C7047n f7453h;

    /* renamed from: i */
    public static final C7047n f7454i;

    static {
        EnumC7048o enumC7048o = EnumC7048o.f28389n;
        f7446a = new C7047n("<article\\b[^>]*>([\\s\\S]*?)</article>", enumC7048o);
        AbstractC5444k.m9027g(Pattern.compile("<[^>]+>", C2792A.m5099a(2)), "compile(...)");
        f7447b = new C7047n("<div\\b[^>]*class=[\"'][^\"']*\\bseasons-bx\\b[^\"']*[\"'][^>]*>", enumC7048o);
        f7448c = new C7047n("<ul\\b[^>]*class=[\"'][^\"']*\\bseasons-lst\\b[^\"']*[\"'][^>]*>", enumC7048o);
        f7449d = new C7047n("<li\\b[^>]*>([\\s\\S]*?)</li>", enumC7048o);
        f7450e = new C7047n("<a\\b[^>]*>", enumC7048o);
        f7451f = new C7047n("<h2\\b[^>]*>([\\s\\S]*?)</h2>", enumC7048o);
        f7452g = new C7047n("<iframe\\b[^>]*>", enumC7048o);
        f7453h = new C7047n("\\bS(\\d+)\\s*[-–]\\s*E(\\d+)\\b", enumC7048o);
        f7454i = new C7047n("-(\\d+)x(\\d+)(?:/|$)", enumC7048o);
    }

    /* renamed from: a */
    public static List m4225a(String str) {
        return AbstractC6904o.m12199B0(AbstractC6904o.m12204q0(AbstractC6904o.m12211x0(C7047n.m12321c(f7446a, str), new C2601s(18)), new C2601s(19)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:75:0x019d, code lost:
    
        if (r10 != null) goto L73;
     */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01b2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ef A[SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList m4226b(String str) {
        C2037D1 c2037d1;
        Object obj;
        String str2;
        Integer m12394L0;
        String str3;
        Integer m12394L02;
        String str4;
        C2009B1 c2009b1;
        String str5;
        String str6;
        String str7;
        C6434f m12318b;
        List<C7045l> m12199B0 = AbstractC6904o.m12199B0(C7047n.m12321c(f7447b, str));
        ArrayList arrayList = new ArrayList();
        for (C7045l c7045l : m12199B0) {
            Iterator it = m12199B0.iterator();
            while (true) {
                c2037d1 = null;
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (((C7045l) obj).m12318b().f25935m > c7045l.m12318b().f25935m) {
                    break;
                }
            }
            C7045l c7045l2 = (C7045l) obj;
            String substring = str.substring(c7045l.m12318b().f25935m, (c7045l2 == null || (m12318b = c7045l2.m12318b()) == null) ? str.length() : m12318b.f25935m);
            AbstractC5444k.m9027g(substring, "substring(...)");
            int i8 = 0;
            C7045l m12323b = f7448c.m12323b(substring, 0);
            if (m12323b != null) {
                int m12349X0 = AbstractC7049p.m12349X0(substring, "</ul>", m12323b.m12318b().f25936n + 1, true);
                Integer valueOf = Integer.valueOf(m12349X0);
                if (m12349X0 < 0) {
                    valueOf = null;
                }
                int intValue = valueOf != null ? valueOf.intValue() : substring.length();
                String substring2 = substring.substring(0, m12323b.m12318b().f25935m);
                AbstractC5444k.m9027g(substring2, "substring(...)");
                String substring3 = substring.substring(m12323b.m12318b().f25936n + 1, intValue);
                AbstractC5444k.m9027g(substring3, "substring(...)");
                EnumC7048o enumC7048o = EnumC7048o.f28389n;
                C7045l m12323b2 = AbstractC8939a.m14909c("\\bSeason\\s*(?:<[^>]+>\\s*)*(\\d+)").m12323b(substring2, 0);
                Integer m12394L03 = (m12323b2 == null || (str7 = (String) ((C1127I) m12323b2.m12317a()).get(1)) == null) ? null : AbstractC7056w.m12394L0(str7);
                C7045l m12323b3 = AbstractC8939a.m14907a("\\b(?:19|20)\\d{2}\\b").m12323b(substring2, 0);
                Integer m12394L04 = m12323b3 != null ? AbstractC7056w.m12394L0(m12323b3.m12319c()) : null;
                ArrayList arrayList2 = new ArrayList();
                Matcher matcher = f7449d.f28388m.matcher(substring3);
                while (matcher.find()) {
                    String group = matcher.group(1);
                    if (group == null) {
                        group = "";
                    }
                    Matcher matcher2 = f7450e.f28388m.matcher(group);
                    while (true) {
                        if (!matcher2.find()) {
                            str2 = null;
                            break;
                        }
                        C7047n c7047n = AbstractC2017B9.f7277a;
                        String group2 = matcher2.group();
                        AbstractC5444k.m9027g(group2, "group(...)");
                        str2 = AbstractC2017B9.m4164d(group2, "href");
                        if (!AbstractC7049p.m12340O0(str2, "/epi/", true)) {
                            str2 = null;
                        }
                        if (str2 != null) {
                            break;
                        }
                    }
                    if (str2 != null) {
                        C7045l m12323b4 = f7453h.m12323b(AbstractC2017B9.m4174n(group), 0);
                        C7045l m12323b5 = f7454i.m12323b(str2, 0);
                        if (m12323b4 == null || (str6 = (String) ((C1127I) m12323b4.m12317a()).get(1)) == null || (m12394L0 = AbstractC7056w.m12394L0(str6)) == null) {
                            m12394L0 = (m12323b5 == null || (str3 = (String) ((C1127I) m12323b5.m12317a()).get(1)) == null) ? null : AbstractC7056w.m12394L0(str3);
                        }
                        if (m12323b4 == null || (str5 = (String) ((C1127I) m12323b4.m12317a()).get(2)) == null || (m12394L02 = AbstractC7056w.m12394L0(str5)) == null) {
                            m12394L02 = (m12323b5 == null || (str4 = (String) ((C1127I) m12323b5.m12317a()).get(2)) == null) ? null : AbstractC7056w.m12394L0(str4);
                        }
                        int intValue2 = m12394L02.intValue();
                        if (m12394L03 == null || m12394L0 == null || m12394L03.equals(m12394L0)) {
                            c2009b1 = new C2009B1(intValue2, 2, str2);
                            if (c2009b1 == null) {
                                arrayList2.add(c2009b1);
                            }
                        }
                    }
                    c2009b1 = null;
                    if (c2009b1 == null) {
                    }
                }
                HashSet hashSet = new HashSet();
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList2.size();
                while (i8 < size) {
                    Object obj2 = arrayList2.get(i8);
                    i8++;
                    if (hashSet.add(Integer.valueOf(((C2009B1) obj2).f7254a))) {
                        arrayList3.add(obj2);
                    }
                }
                List m2324j1 = AbstractC1147p.m2324j1(arrayList3, new C2133K(7));
                C2037D1 c2037d12 = new C2037D1(m12394L03, m12394L04, m2324j1);
                if (!m2324j1.isEmpty()) {
                    c2037d1 = c2037d12;
                }
            }
            if (c2037d1 != null) {
                arrayList.add(c2037d1);
            }
        }
        return arrayList;
    }

    /* renamed from: c */
    public static Integer m4227c(List list) {
        return AbstractC2017B9.m4172l(list);
    }

    /* renamed from: d */
    public static C2037D1 m4228d(ArrayList arrayList, Integer num, Integer num2, Integer num3) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            return null;
        }
        int i8 = 0;
        if (num != null) {
            int intValue = num.intValue();
            int size = arrayList.size();
            int i9 = 0;
            while (true) {
                if (i9 >= size) {
                    obj = null;
                    break;
                }
                obj = arrayList.get(i9);
                i9++;
                Integer num4 = ((C2037D1) obj).f7378a;
                if (num4 != null && num4.intValue() == intValue) {
                    break;
                }
            }
            C2037D1 c2037d1 = (C2037D1) obj;
            if (c2037d1 != null) {
                return c2037d1;
            }
        }
        if (num3 != null) {
            int intValue2 = num3.intValue();
            ArrayList arrayList2 = new ArrayList();
            int size2 = arrayList.size();
            int i10 = 0;
            while (i10 < size2) {
                Object obj3 = arrayList.get(i10);
                i10++;
                Integer num5 = ((C2037D1) obj3).f7379b;
                if (num5 != null && num5.intValue() == intValue2) {
                    arrayList2.add(obj3);
                }
            }
            C2037D1 c2037d12 = (C2037D1) AbstractC1147p.m2322h1(arrayList2);
            if (c2037d12 != null) {
                return c2037d12;
            }
        }
        if (num2 != null) {
            int intValue3 = num2.intValue();
            ArrayList arrayList3 = new ArrayList();
            int size3 = arrayList.size();
            int i11 = 0;
            while (i11 < size3) {
                Object obj4 = arrayList.get(i11);
                i11++;
                if (((C2037D1) obj4).f7380c.size() == intValue3) {
                    arrayList3.add(obj4);
                }
            }
            C2037D1 c2037d13 = (C2037D1) AbstractC1147p.m2322h1(arrayList3);
            if (c2037d13 != null) {
                return c2037d13;
            }
        }
        if (arrayList.size() == 1) {
            return (C2037D1) AbstractC1147p.m2299K0(arrayList);
        }
        int size4 = arrayList.size();
        while (true) {
            if (i8 >= size4) {
                break;
            }
            Object obj5 = arrayList.get(i8);
            i8++;
            Integer num6 = ((C2037D1) obj5).f7378a;
            if (num6 != null && num6.intValue() == 1) {
                obj2 = obj5;
                break;
            }
        }
        C2037D1 c2037d14 = (C2037D1) obj2;
        return c2037d14 == null ? (C2037D1) AbstractC1147p.m2299K0(arrayList) : c2037d14;
    }

    /* renamed from: e */
    public static String m4229e(String str) {
        EnumC7048o enumC7048o = EnumC7048o.f28389n;
        C7045l m12323b = AbstractC8939a.m14909c("<body\\b[^>]*>").m12323b(str, 0);
        if (m12323b == null) {
            return null;
        }
        C7045l m12323b2 = AbstractC8939a.m14909c("(?:term|postid)-(\\d+)").m12323b(m12323b.m12319c(), 0);
        if (m12323b2 != null) {
            return (String) ((C1127I) m12323b2.m12317a()).get(1);
        }
        return null;
    }
}
