package p091K4;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.C1119A;
import p050F6.C1127I;
import p050F6.C1157z;
import p070I0.C1554K;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p241b7.C6434f;
import p259d7.AbstractC6904o;
import p266e7.AbstractC7049p;
import p266e7.C7045l;
import p266e7.C7047n;
import p266e7.EnumC7048o;

/* renamed from: K4.La */
/* loaded from: classes3.dex */
public final class C2158La {

    /* renamed from: a */
    public static final C7047n f7839a;

    /* renamed from: b */
    public static final C7047n f7840b;

    /* renamed from: c */
    public static final C7047n f7841c;

    /* renamed from: d */
    public static final C7047n f7842d;

    /* renamed from: e */
    public static final C7047n f7843e;

    /* renamed from: f */
    public static final C7047n f7844f;

    /* renamed from: g */
    public static final C7047n f7845g;

    /* renamed from: h */
    public static final C7047n f7846h;

    /* renamed from: i */
    public static final C7047n f7847i;

    /* renamed from: j */
    public static final C7047n f7848j;

    /* renamed from: k */
    public static final C7047n f7849k;

    /* renamed from: l */
    public static final C7047n f7850l;

    /* renamed from: m */
    public static final C7047n f7851m;

    /* renamed from: n */
    public static final C7047n f7852n;

    static {
        EnumC7048o enumC7048o = EnumC7048o.f28389n;
        f7839a = new C7047n(">\\s*Episode\\s+0*(\\d+)", enumC7048o);
        f7840b = new C7047n("\\b(Hindi|Tamil|Telugu)\\b", enumC7048o);
        f7841c = new C7047n("\\bfinal\\s+season\\b", enumC7048o);
        f7842d = new C7047n("\\s*(?:[-–—:|]\\s*)?\\b(?:Season|Episodes?|Hindi|Tamil|Telugu|Bengali|Malayalam|Dubbed|Dual\\s+Audio|Download|Watch|Complete|Uncut|Movie|Film|Series)\\b", enumC7048o);
        f7843e = new C7047n("\\s*(?:[-–—:|]\\s*)?\\b(?:Episodes?|Hindi|Tamil|Telugu|Bengali|Malayalam|Dubbed|Dual\\s+Audio|Download|Watch|Complete|Uncut|Film|Series)\\b", enumC7048o);
        f7844f = new C7047n("<a\\b[^>]*?href=\"(https?://codedew\\.com/zipper/\\?url=[^\"]+)\"[^>]*>([\\s\\S]*?)</a>", enumC7048o);
        f7845g = new C7047n("<div\\b[^>]*\\bentry-content\\b[^>]*>", enumC7048o);
        f7846h = new C7047n("herald-related|herald-single-tags|<footer\\b", enumC7048o);
        f7847i = new C7047n("<iframe\\b[^>]*?\\bsrc=\"(https?://[a-z0-9.-]+/embed/[A-Za-z0-9]+)\"", enumC7048o);
        f7848j = new C7047n("https://[a-z0-9.-]+/embed/[A-Za-z0-9]+");
        f7849k = new C7047n("<item>([\\s\\S]*?)</item>", enumC7048o);
        f7850l = new C7047n("<link>([\\s\\S]*?)</link>", enumC7048o);
        f7851m = new C7047n("<title>([\\s\\S]*?)</title>", enumC7048o);
        f7852n = new C7047n("<!\\[CDATA\\[|]]>");
    }

    /* renamed from: a */
    public static String m4300a(String str) {
        AbstractC5444k.m9028h(str, "title");
        return AbstractC2017B9.m4165e(str);
    }

    /* renamed from: b */
    public static ArrayList m4301b(String str) {
        List m4304e = m4304e(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : m4304e) {
            String m4303d = m4303d(((C2144Ka) obj).f7773b);
            if (AbstractC7049p.m12340O0(m4303d, "multiquality", false) || AbstractC7049p.m12340O0(m4303d, "multquality", false)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: c */
    public static String m4302c(String str) {
        String str2;
        C7045l m12323b = f7847i.m12323b(str, 0);
        if (m12323b != null && (str2 = (String) ((C1127I) m12323b.m12317a()).get(1)) != null) {
            return str2;
        }
        C7045l m12323b2 = f7848j.m12323b(str, 0);
        if (m12323b2 != null) {
            return m12323b2.m12319c();
        }
        return null;
    }

    /* renamed from: d */
    public static String m4303d(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        StringBuilder m8451v = AbstractC5147m.m8451v(lowerCase, "toLowerCase(...)");
        int length = lowerCase.length();
        for (int i8 = 0; i8 < length; i8++) {
            char charAt = lowerCase.charAt(i8);
            if (Character.isLetter(charAt)) {
                m8451v.append(charAt);
            }
        }
        return m8451v.toString();
    }

    /* renamed from: e */
    public static List m4304e(String str) {
        return AbstractC6904o.m12199B0(AbstractC6904o.m12210w0(C7047n.m12321c(f7844f, str), new C2171M9(5)));
    }

    /* renamed from: f */
    public static ArrayList m4305f(String str) {
        Map m2232k0;
        C0911j c0911j;
        C6434f m12318b;
        C6434f m12318b2;
        List m12199B0 = AbstractC6904o.m12199B0(C7047n.m12321c(f7839a, str));
        List list = m12199B0;
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list, 10));
        int i8 = 0;
        for (Object obj : list) {
            int i9 = i8 + 1;
            if (i8 < 0) {
                AbstractC1148q.m2353p0();
                throw null;
            }
            C7045l c7045l = (C7045l) obj;
            C7045l c7045l2 = (C7045l) AbstractC1147p.m2302N0(i9, m12199B0);
            String substring = str.substring(c7045l.m12318b().f25935m, (c7045l2 == null || (m12318b2 = c7045l2.m12318b()) == null) ? str.length() : m12318b2.f25935m);
            AbstractC5444k.m9027g(substring, "substring(...)");
            List m12199B02 = AbstractC6904o.m12199B0(C7047n.m12321c(f7840b, substring));
            if (m12199B02.isEmpty()) {
                List m4304e = m4304e(substring);
                if (m4304e.isEmpty()) {
                    m4304e = null;
                }
                m2232k0 = m4304e != null ? AbstractC1125G.m2225d0(new C0911j("hindi", m4304e)) : null;
                if (m2232k0 == null) {
                    m2232k0 = C1119A.f3913m;
                }
            } else {
                ArrayList arrayList2 = new ArrayList();
                int i10 = 0;
                for (Object obj2 : m12199B02) {
                    int i11 = i10 + 1;
                    if (i10 < 0) {
                        AbstractC1148q.m2353p0();
                        throw null;
                    }
                    C7045l c7045l3 = (C7045l) obj2;
                    C7045l c7045l4 = (C7045l) AbstractC1147p.m2302N0(i11, m12199B02);
                    String substring2 = substring.substring(c7045l3.m12318b().f25935m, (c7045l4 == null || (m12318b = c7045l4.m12318b()) == null) ? substring.length() : m12318b.f25935m);
                    AbstractC5444k.m9027g(substring2, "substring(...)");
                    List m4304e2 = m4304e(substring2);
                    if (m4304e2.isEmpty()) {
                        c0911j = null;
                    } else {
                        String lowerCase = c7045l3.m12319c().toLowerCase(Locale.ROOT);
                        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
                        c0911j = new C0911j(lowerCase, m4304e2);
                    }
                    if (c0911j != null) {
                        arrayList2.add(c0911j);
                    }
                    i10 = i11;
                }
                m2232k0 = AbstractC1125G.m2232k0(arrayList2);
            }
            arrayList.add(new C2116Ia(Integer.parseInt((String) ((C1127I) c7045l.m12317a()).get(1)), m2232k0));
            i8 = i9;
        }
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList.size();
        int i12 = 0;
        while (i12 < size) {
            Object obj3 = arrayList.get(i12);
            i12++;
            if (!((C2116Ia) obj3).f7670b.isEmpty()) {
                arrayList3.add(obj3);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList4 = new ArrayList();
        int size2 = arrayList3.size();
        int i13 = 0;
        while (i13 < size2) {
            Object obj4 = arrayList3.get(i13);
            i13++;
            if (hashSet.add(Integer.valueOf(((C2116Ia) obj4).f7669a))) {
                arrayList4.add(obj4);
            }
        }
        return arrayList4;
    }

    /* renamed from: g */
    public static C2116Ia m4306g(String str) {
        Map map;
        C0911j c0911j;
        C6434f m12318b;
        C6434f m12318b2;
        C6434f m12318b3;
        int i8 = 0;
        C7045l m12323b = f7845g.m12323b(str, 0);
        if (m12323b != null && (m12318b2 = m12323b.m12318b()) != null) {
            int i9 = m12318b2.f25936n + 1;
            C7045l m12323b2 = f7846h.m12323b(str, i9);
            str = str.substring(i9, (m12323b2 == null || (m12318b3 = m12323b2.m12318b()) == null) ? str.length() : m12318b3.f25935m);
            AbstractC5444k.m9027g(str, "substring(...)");
        }
        List m12199B0 = AbstractC6904o.m12199B0(C7047n.m12321c(f7840b, str));
        if (m12199B0.isEmpty()) {
            ArrayList m4301b = m4301b(str);
            if (m4301b.isEmpty()) {
                m4301b = null;
            }
            map = m4301b != null ? AbstractC1125G.m2225d0(new C0911j("hindi", m4301b)) : null;
            if (map == null) {
                map = C1119A.f3913m;
            }
        } else {
            ArrayList arrayList = new ArrayList();
            int i10 = 0;
            for (Object obj : m12199B0) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    AbstractC1148q.m2353p0();
                    throw null;
                }
                C7045l c7045l = (C7045l) obj;
                C7045l c7045l2 = (C7045l) AbstractC1147p.m2302N0(i11, m12199B0);
                String substring = str.substring(c7045l.m12318b().f25935m, (c7045l2 == null || (m12318b = c7045l2.m12318b()) == null) ? str.length() : m12318b.f25935m);
                AbstractC5444k.m9027g(substring, "substring(...)");
                ArrayList m4301b2 = m4301b(substring);
                if (m4301b2.isEmpty()) {
                    m4301b2 = null;
                }
                if (m4301b2 != null) {
                    String lowerCase = c7045l.m12319c().toLowerCase(Locale.ROOT);
                    AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
                    c0911j = new C0911j(lowerCase, m4301b2);
                } else {
                    c0911j = null;
                }
                if (c0911j != null) {
                    arrayList.add(c0911j);
                }
                i10 = i11;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int size = arrayList.size();
            while (i8 < size) {
                Object obj2 = arrayList.get(i8);
                i8++;
                C0911j c0911j2 = (C0911j) obj2;
                String str2 = (String) c0911j2.f3268m;
                Object obj3 = linkedHashMap.get(str2);
                if (obj3 == null) {
                    obj3 = AbstractC5147m.m8453x(str2, linkedHashMap);
                }
                ((List) obj3).add((List) c0911j2.f3269n);
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(AbstractC1125G.m2224c0(linkedHashMap.size()));
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                linkedHashMap2.put(entry.getKey(), AbstractC1149r.m2355r0((List) entry.getValue()));
            }
            map = linkedHashMap2;
        }
        if (map.isEmpty()) {
            return null;
        }
        return new C2116Ia(1, map);
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x014f  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List m4307h(List list, ArrayList arrayList, boolean z8) {
        Integer num;
        Integer num2;
        boolean z9;
        if (list.isEmpty() || arrayList.isEmpty()) {
            return C1157z.f3959m;
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i8 = 0;
        int i9 = 0;
        while (i9 < size) {
            Object obj = arrayList.get(i9);
            i9++;
            if (hashSet.add(((C2130Ja) obj).f7713a)) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        int i10 = 0;
        while (i10 < size2) {
            Object obj2 = arrayList2.get(i10);
            i10++;
            if (m4308i(list, (C2130Ja) obj2) >= 0.5d) {
                arrayList3.add(obj2);
            }
        }
        Integer num3 = null;
        if (z8) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                num = m4309j((String) it.next());
                if (num != null) {
                    break;
                }
            }
        }
        num = null;
        if (z8 && num == null) {
            List list2 = list;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    if (f7841c.m12322a((String) it2.next())) {
                        ArrayList arrayList4 = new ArrayList();
                        int size3 = arrayList3.size();
                        int i11 = 0;
                        while (i11 < size3) {
                            Object obj3 = arrayList3.get(i11);
                            i11++;
                            Integer m4173m = AbstractC2017B9.m4173m(((C2130Ja) obj3).f7714b);
                            if (m4173m != null) {
                                arrayList4.add(m4173m);
                            }
                        }
                        num2 = (Integer) AbstractC1147p.m2309U0(arrayList4);
                        if (z8) {
                            List list3 = list;
                            if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                                Iterator it3 = list3.iterator();
                                loop5: while (it3.hasNext()) {
                                    String m4170j = AbstractC2017B9.m4170j((String) it3.next());
                                    if (!AbstractC7049p.m12354c1(m4170j) && !arrayList3.isEmpty()) {
                                        int size4 = arrayList3.size();
                                        int i12 = 0;
                                        while (i12 < size4) {
                                            Object obj4 = arrayList3.get(i12);
                                            i12++;
                                            C7047n c7047n = AbstractC2017B9.f7277a;
                                            if (m4170j.equals(AbstractC2017B9.m4170j(m4311l(((C2130Ja) obj4).f7714b)))) {
                                                z9 = true;
                                                break loop5;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        z9 = false;
                        if (num != null) {
                            if (num2 == null) {
                                num2 = 1;
                                if (z9 && !arrayList3.isEmpty()) {
                                    int size5 = arrayList3.size();
                                    while (i8 < size5) {
                                        Object obj5 = arrayList3.get(i8);
                                        i8++;
                                        Integer m4173m2 = AbstractC2017B9.m4173m(((C2130Ja) obj5).f7714b);
                                        if (m4173m2 != null && m4173m2.intValue() == 1) {
                                        }
                                    }
                                }
                            }
                            num3 = num2;
                            break;
                        } else {
                            num3 = num;
                        }
                        return AbstractC1147p.m2324j1(arrayList3, new C1554K(13, new C2574q0(new C2560p0(1, num3), 4, list)));
                    }
                }
            }
        }
        num2 = null;
        if (z8) {
        }
        z9 = false;
        if (num != null) {
        }
        return AbstractC1147p.m2324j1(arrayList3, new C1554K(13, new C2574q0(new C2560p0(1, num3), 4, list)));
    }

    /* renamed from: i */
    public static final double m4308i(List list, C2130Ja c2130Ja) {
        Iterator it = list.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        String str = (String) it.next();
        C7047n c7047n = AbstractC2017B9.f7277a;
        double m4176p = AbstractC2017B9.m4176p(str, m4311l(c2130Ja.f7714b));
        String str2 = c2130Ja.f7714b;
        double max = Math.max(m4176p, AbstractC2017B9.m4176p(str, m4310k(str2)));
        while (it.hasNext()) {
            String str3 = (String) it.next();
            C7047n c7047n2 = AbstractC2017B9.f7277a;
            max = Math.max(max, Math.max(AbstractC2017B9.m4176p(str3, m4311l(str2)), AbstractC2017B9.m4176p(str3, m4310k(str2))));
        }
        return max;
    }

    /* renamed from: j */
    public static Integer m4309j(String str) {
        AbstractC5444k.m9028h(str, "title");
        return AbstractC2017B9.m4173m(str);
    }

    /* renamed from: k */
    public static String m4310k(String str) {
        C6434f m12318b;
        C7045l m12323b = f7843e.m12323b(str, 0);
        String substring = str.substring(0, (m12323b == null || (m12318b = m12323b.m12318b()) == null) ? str.length() : m12318b.f25935m);
        AbstractC5444k.m9027g(substring, "substring(...)");
        return AbstractC7049p.m12333E1(AbstractC7049p.m12334F1(AbstractC7049p.m12333E1(substring).toString(), '-', 8211, 8212, ':', '|', '(', '[')).toString();
    }

    /* renamed from: l */
    public static String m4311l(String str) {
        C6434f m12318b;
        AbstractC5444k.m9028h(str, "postTitle");
        C7045l m12323b = f7842d.m12323b(str, 0);
        String substring = str.substring(0, (m12323b == null || (m12318b = m12323b.m12318b()) == null) ? str.length() : m12318b.f25935m);
        AbstractC5444k.m9027g(substring, "substring(...)");
        return AbstractC7049p.m12333E1(AbstractC7049p.m12334F1(AbstractC7049p.m12333E1(substring).toString(), '-', 8211, 8212, ':', '|', '(', '[')).toString();
    }
}
