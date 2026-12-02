package p039E4;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;

/* renamed from: E4.E */
/* loaded from: classes.dex */
public abstract class AbstractC0802E {

    /* renamed from: a */
    public static final Set f2877a = AbstractC1130L.m2244W("CURRENT", "REPEATING");

    /* renamed from: b */
    public static final Set f2878b = AbstractC1130L.m2244W("COMPLETED", "DROPPED", "PAUSED");

    /* renamed from: a */
    public static final String m1835a(C0799B c0799b) {
        AbstractC5444k.m9028h(c0799b, "<this>");
        String str = c0799b.f2866f;
        boolean m9023c = AbstractC5444k.m9023c(str, "auto");
        double d8 = c0799b.f2864d;
        return (m9023c || AbstractC7049p.m12354c1(str)) ? AbstractC5147m.m8427F("EP ", m1836b(d8)) : AbstractC5147m.m8444o("EP ", m1836b(d8), "  ·  ", str);
    }

    /* renamed from: b */
    public static final String m1836b(double d8) {
        return d8 % 1.0d == 0.0d ? String.valueOf((int) d8) : String.valueOf(d8);
    }

    /* renamed from: c */
    public static final String m1837c(double d8) {
        return d8 % 1.0d == 0.0d ? String.valueOf((int) d8) : String.format(Locale.ROOT, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d8)}, 1));
    }

    /* renamed from: d */
    public static final C0799B m1838d(C0799B c0799b, double d8, boolean z8, List list) {
        Object obj;
        Object obj2;
        AbstractC5444k.m9028h(list, "airedEpisodes");
        Double valueOf = Double.valueOf(d8);
        Set set = c0799b.f2871k;
        Object obj3 = null;
        if (z8 == set.contains(valueOf)) {
            return null;
        }
        List m2324j1 = AbstractC1147p.m2324j1(list, new C0839i(4));
        double d9 = c0799b.f2864d;
        if (!z8) {
            C0799B m1832a = C0799B.m1832a(c0799b, 0.0d, null, 0L, 0L, 0L, AbstractC1130L.m2240S(set, Double.valueOf(d8)), null, 7167);
            if (!m2324j1.isEmpty() && d8 < d9 && c0799b.f2868h == 0) {
                List list2 = m2324j1;
                Iterator it = list2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (((C0862x) obj).m1931a() > d8) {
                        break;
                    }
                }
                C0862x c0862x = (C0862x) obj;
                if (AbstractC5444k.m9022b(c0862x != null ? Double.valueOf(c0862x.m1931a()) : null, d9)) {
                    Iterator it2 = list2.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next = it2.next();
                        if (((C0862x) next).m1931a() == d8) {
                            obj3 = next;
                            break;
                        }
                    }
                    C0862x c0862x2 = (C0862x) obj3;
                    if (c0862x2 == null) {
                        c0862x2 = new C0862x(d8);
                    }
                    return m1842h(m1832a, c0862x2);
                }
            }
            return m1832a;
        }
        LinkedHashSet m2243V = AbstractC1130L.m2243V(set, Double.valueOf(d8));
        C0799B m1832a2 = C0799B.m1832a(c0799b, 0.0d, null, 0L, 0L, 0L, m2243V, AbstractC1125G.m2227f0(m1836b(d8), c0799b.f2873m), 3071);
        if (m2324j1.isEmpty() || d8 < d9) {
            return d9 == d8 ? C0799B.m1832a(m1832a2, 0.0d, null, 0L, 0L, 0L, null, null, 7807) : m1832a2;
        }
        List list3 = m2324j1;
        Iterator it3 = list3.iterator();
        while (true) {
            if (!it3.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = it3.next();
            C0862x c0862x3 = (C0862x) obj2;
            if (c0862x3.m1931a() > d8 && !m2243V.contains(Double.valueOf(c0862x3.m1931a()))) {
                break;
            }
        }
        C0862x c0862x4 = (C0862x) obj2;
        if (c0862x4 == null) {
            Iterator it4 = list3.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    break;
                }
                Object next2 = it4.next();
                if (((C0862x) next2).m1931a() == d8) {
                    obj3 = next2;
                    break;
                }
            }
            c0862x4 = (C0862x) obj3;
            if (c0862x4 == null) {
                c0862x4 = new C0862x(d8);
            }
        }
        return m1842h(m1832a2, c0862x4);
    }

    /* renamed from: e */
    public static final String m1839e(int i8) {
        switch (i8) {
            case 1:
                return "Appalling";
            case 2:
                return "Horrible";
            case 3:
                return "Very bad";
            case 4:
                return "Bad";
            case 5:
                return "Average";
            case 6:
                return "Fine";
            case 7:
                return "Good";
            case 8:
                return "Very good";
            case 9:
                return "Great";
            case 10:
                return "Masterpiece";
            default:
                return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* renamed from: f */
    public static final String m1840f(String str) {
        String str2;
        if (str != null) {
            str2 = str.toUpperCase(Locale.ROOT);
            AbstractC5444k.m9027g(str2, "toUpperCase(...)");
        } else {
            str2 = null;
        }
        if (str2 != null) {
            switch (str2.hashCode()) {
                case -1941992146:
                    if (str2.equals("PAUSED")) {
                        return "Paused";
                    }
                    break;
                case -1651248224:
                    if (str2.equals("DROPPED")) {
                        return "Dropped";
                    }
                    break;
                case -1642965155:
                    if (str2.equals("PLANNING")) {
                        return "Plan to watch";
                    }
                    break;
                case 1383663147:
                    if (str2.equals("COMPLETED")) {
                        return "Completed";
                    }
                    break;
                case 1844922713:
                    if (str2.equals("CURRENT")) {
                        return "Watching";
                    }
                    break;
                case 2131284039:
                    if (str2.equals("REPEATING")) {
                        return "Rewatching";
                    }
                    break;
            }
        }
        return null;
    }

    /* renamed from: g */
    public static final List m1841g(List list, List list2) {
        AbstractC5444k.m9028h(list, "local");
        AbstractC5444k.m9028h(list2, "seeded");
        List m2324j1 = AbstractC1147p.m2324j1(AbstractC1147p.m2317c1(list, list2), new C0801D(0));
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : m2324j1) {
            if (hashSet.add(Integer.valueOf(((C0799B) obj).f2861a))) {
                arrayList.add(obj);
            }
        }
        return AbstractC1147p.m2326l1(arrayList, 100);
    }

    /* renamed from: h */
    public static final C0799B m1842h(C0799B c0799b, C0862x c0862x) {
        double m1931a = c0862x.m1931a();
        double d8 = c0799b.f2864d;
        if (m1931a == d8) {
            if (c0799b.f2871k.contains(Double.valueOf(c0862x.m1931a()))) {
                return C0799B.m1832a(c0799b, 0.0d, null, 0L, 0L, 0L, null, null, 7807);
            }
        }
        if (c0862x.m1931a() == d8) {
            return c0799b;
        }
        C0861w c0861w = (C0861w) c0799b.f2873m.get(m1836b(c0862x.m1931a()));
        return C0799B.m1832a(c0799b, c0862x.m1931a(), c0862x.m1932b(), c0861w != null ? c0861w.m1930b() : 0L, c0861w != null ? c0861w.m1929a() : 0L, 0L, null, null, 5735);
    }

    /* renamed from: i */
    public static final Integer m1843i(int i8, Integer num, Integer num2) {
        int i9 = i8 + 1;
        if (num != null && num.intValue() > 0 && i9 > num.intValue()) {
            return null;
        }
        if (num2 == null || num2.intValue() <= 0 || i9 <= num2.intValue()) {
            return Integer.valueOf(i9);
        }
        Integer valueOf = Integer.valueOf(Math.min(i8, num2.intValue()));
        if (valueOf.intValue() >= 1) {
            return valueOf;
        }
        return null;
    }

    /* renamed from: j */
    public static final C0861w m1844j(C0799B c0799b, double d8) {
        AbstractC5444k.m9028h(c0799b, "<this>");
        if (c0799b.f2871k.contains(Double.valueOf(d8))) {
            return null;
        }
        C0861w c0861w = (C0861w) c0799b.f2873m.get(m1836b(d8));
        if (c0861w != null) {
            if (c0861w.m1930b() > 0) {
                return c0861w;
            }
            return null;
        }
        if (d8 == c0799b.f2864d) {
            long j8 = c0799b.f2868h;
            if (j8 > 0) {
                return new C0861w(j8, c0799b.f2869i);
            }
        }
        return null;
    }
}
