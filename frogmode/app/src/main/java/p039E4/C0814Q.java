package p039E4;

import android.content.SharedPreferences;
import com.anilili.data.model.Media;
import com.anilili.data.model.MediaListEntry;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import p005A4.C0153a;
import p041E6.C0911j;
import p041E6.C0913l;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p050F6.C1157z;
import p091K4.AbstractC2209P5;
import p109M4.C3057n0;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p266e7.C7047n;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p322k7.AbstractC9502Z;
import p322k7.C9497U;
import p322k7.C9528m0;
import p333m0.AbstractC10102f;
import p333m0.AbstractC10108l;
import p340m7.C10207e;
import p375q7.C10725c;
import p423w7.C11862s;
import p445z3.C12387i;
import p446z4.EnumC12436d;

/* renamed from: E4.Q */
/* loaded from: classes3.dex */
public final class C0814Q {

    /* renamed from: c */
    public static SharedPreferences f2942c;

    /* renamed from: g */
    public static final C9528m0 f2946g;

    /* renamed from: h */
    public static final C9497U f2947h;

    /* renamed from: a */
    public static final C0814Q f2940a = new C0814Q();

    /* renamed from: b */
    public static final C11862s f2941b = AbstractC10102f.m16041H(new C0153a(11));

    /* renamed from: d */
    public static final C10207e f2943d = AbstractC7635F.m13221b(AbstractC4759u.m7874R(AbstractC7635F.m13223d(), AbstractC7655P.f31476b));

    /* renamed from: e */
    public static final C10725c f2944e = new C10725c();

    /* renamed from: f */
    public static final LinkedHashSet f2945f = new LinkedHashSet();

    static {
        C9528m0 m15748b = AbstractC9502Z.m15748b(C1157z.f3959m);
        f2946g = m15748b;
        f2947h = new C9497U(m15748b);
    }

    /* renamed from: c */
    public static C9497U m1869c() {
        return f2947h;
    }

    /* renamed from: d */
    public static LinkedHashSet m1870d() {
        Iterable iterable = (Iterable) f2946g.getValue();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(Integer.valueOf(((C0844k0) it.next()).f3009a));
        }
        return linkedHashSet;
    }

    /* renamed from: f */
    public static void m1871f(SharedPreferences sharedPreferences) {
        Object m7903z;
        AbstractC5444k.m9028h(sharedPreferences, "prefs");
        f2942c = sharedPreferences;
        try {
            String string = sharedPreferences.getString("local_watched", null);
            m7903z = string != null ? (List) f2941b.m19038b(string, AbstractC10108l.m16108K(C0844k0.Companion.serializer())) : null;
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (m7903z instanceof C0913l) {
            m7903z = null;
        }
        Object obj = (List) m7903z;
        if (obj == null) {
            obj = C1157z.f3959m;
        }
        C9528m0 c9528m0 = f2946g;
        c9528m0.getClass();
        c9528m0.m15773k(null, obj);
    }

    /* renamed from: g */
    public static boolean m1872g(int i8) {
        Iterable iterable = (Iterable) f2946g.getValue();
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            return false;
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            if (((C0844k0) it.next()).f3009a == i8) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: j */
    public static void m1873j(ArrayList arrayList) {
        C9528m0 c9528m0 = f2946g;
        c9528m0.getClass();
        c9528m0.m15773k(null, arrayList);
        SharedPreferences sharedPreferences = f2942c;
        if (sharedPreferences == null) {
            AbstractC5444k.m9032l("prefs");
            throw null;
        }
        sharedPreferences.edit().putString("local_watched", f2941b.m19039c(AbstractC10108l.m16108K(C0844k0.Companion.serializer()), arrayList)).apply();
    }

    /* renamed from: a */
    public final void m1874a(EnumC12436d enumC12436d, ArrayList arrayList) {
        String status;
        AbstractC5444k.m9028h(enumC12436d, "service");
        C9528m0 c9528m0 = f2946g;
        if (((List) c9528m0.getValue()).isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i8 = 0;
        while (true) {
            C0911j c0911j = null;
            if (i8 >= size) {
                break;
            }
            Object obj = arrayList.get(i8);
            i8++;
            MediaListEntry mediaListEntry = (MediaListEntry) obj;
            Media media = mediaListEntry.getMedia();
            if (media != null && (status = mediaListEntry.getStatus()) != null) {
                String upperCase = status.toUpperCase(Locale.ROOT);
                AbstractC5444k.m9027g(upperCase, "toUpperCase(...)");
                c0911j = new C0911j(Integer.valueOf(media.getId()), new C0911j(upperCase, Long.valueOf(mediaListEntry.getUpdatedAt() * 1000)));
            }
            if (c0911j != null) {
                arrayList2.add(c0911j);
            }
        }
        Map m2232k0 = AbstractC1125G.m2232k0(arrayList2);
        List<C0844k0> list = (List) c9528m0.getValue();
        AbstractC5444k.m9028h(list, "local");
        ArrayList arrayList3 = new ArrayList();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (C0844k0 c0844k0 : list) {
            int i9 = c0844k0.f3009a;
            C7047n c7047n = AbstractC2209P5.f8035a;
            if (i9 >= 0) {
                C0911j c0911j2 = (C0911j) m2232k0.get(Integer.valueOf(i9));
                if (c0911j2 == null) {
                    arrayList3.add(c0844k0);
                } else {
                    String str = (String) c0911j2.f3268m;
                    long longValue = ((Number) c0911j2.f3269n).longValue();
                    if (AbstractC5444k.m9023c(str, "COMPLETED") || longValue >= c0844k0.f3015g) {
                        linkedHashSet.add(Integer.valueOf(c0844k0.f3009a));
                    } else {
                        arrayList3.add(c0844k0);
                    }
                }
            }
        }
        C0838h0 c0838h0 = new C0838h0(arrayList3, linkedHashSet);
        if (!linkedHashSet.isEmpty()) {
            m1875b(linkedHashSet);
            C3057n0.f11008a.m5415e("Local watched settled by " + enumC12436d.f52431m + " titles=" + linkedHashSet.size());
        }
        if (arrayList3.isEmpty()) {
            return;
        }
        AbstractC7635F.m13243x(f2943d, null, null, new C0813P(c0838h0, enumC12436d, null), 3);
    }

    /* renamed from: b */
    public final synchronized void m1875b(Set set) {
        try {
            if (set.isEmpty()) {
                return;
            }
            Iterable iterable = (Iterable) f2946g.getValue();
            ArrayList arrayList = new ArrayList();
            for (Object obj : iterable) {
                if (!set.contains(Integer.valueOf(((C0844k0) obj).f3009a))) {
                    arrayList.add(obj);
                }
            }
            m1873j(arrayList);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: e */
    public final synchronized int m1876e(List list) {
        try {
            AbstractC5444k.m9028h(list, "imported");
            LinkedHashSet m1870d = m1870d();
            HashSet hashSet = new HashSet();
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (hashSet.add(Integer.valueOf(((C0844k0) obj).f3009a))) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj2 = arrayList.get(i8);
                i8++;
                if (!m1870d.contains(Integer.valueOf(((C0844k0) obj2).f3009a))) {
                    arrayList2.add(obj2);
                }
            }
            if (arrayList2.isEmpty()) {
                return 0;
            }
            m1873j(AbstractC1147p.m2317c1((Collection) f2946g.getValue(), arrayList2));
            return arrayList2.size();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: h */
    public final synchronized void m1877h(int i8, String str, String str2, Integer num) {
        Object obj;
        try {
            AbstractC5444k.m9028h(str, "title");
            EnumC12436d.f52427n.getClass();
            if (C12387i.m19628b() == null && !m1872g(i8)) {
                Iterator it = ((Iterable) ((C9528m0) C0812O.f2924l.f40064m).getValue()).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    } else {
                        obj = it.next();
                        if (((C0854p0) obj).f3045a == i8) {
                            break;
                        }
                    }
                }
                C0854p0 c0854p0 = (C0854p0) obj;
                m1873j(AbstractC1147p.m2317c1(AbstractC4759u.m7871M(new C0844k0(i8, str, str2, c0854p0 != null ? c0854p0.f3048d : null, c0854p0 != null ? c0854p0.f3049e : null, num, System.currentTimeMillis())), (Iterable) f2946g.getValue()));
                C3057n0.f11008a.m5415e("Local watched marked id=" + i8 + " reason=finished episodes=" + (num == null ? "unknown" : num));
                if (c0854p0 != null) {
                    C0812O c0812o = C0812O.f2913a;
                    C0812O.m1864u(c0854p0);
                }
            }
        } finally {
        }
    }

    /* renamed from: i */
    public final synchronized void m1878i(C0844k0 c0844k0, boolean z8) {
        ArrayList arrayList;
        Object obj;
        try {
            if (m1872g(c0844k0.f3009a) == z8) {
                return;
            }
            if (z8) {
                long currentTimeMillis = System.currentTimeMillis();
                int i8 = c0844k0.f3009a;
                String str = c0844k0.f3010b;
                String str2 = c0844k0.f3011c;
                String str3 = c0844k0.f3012d;
                Integer num = c0844k0.f3013e;
                Integer num2 = c0844k0.f3014f;
                AbstractC5444k.m9028h(str, "title");
                List m7871M = AbstractC4759u.m7871M(new C0844k0(i8, str, str2, str3, num, num2, currentTimeMillis));
                Iterable iterable = (Iterable) f2946g.getValue();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : iterable) {
                    if (((C0844k0) obj2).f3009a != c0844k0.f3009a) {
                        arrayList2.add(obj2);
                    }
                }
                arrayList = AbstractC1147p.m2317c1(m7871M, arrayList2);
            } else {
                Iterable iterable2 = (Iterable) f2946g.getValue();
                ArrayList arrayList3 = new ArrayList();
                for (Object obj3 : iterable2) {
                    if (((C0844k0) obj3).f3009a != c0844k0.f3009a) {
                        arrayList3.add(obj3);
                    }
                }
                arrayList = arrayList3;
            }
            m1873j(arrayList);
            C3057n0 c3057n0 = C3057n0.f11008a;
            String str4 = z8 ? "marked" : "cleared";
            c3057n0.m5415e("Local watched " + str4 + " id=" + c0844k0.f3009a);
            if (z8) {
                Iterator it = ((Iterable) ((C9528m0) C0812O.f2924l.f40064m).getValue()).iterator();
                while (true) {
                    if (it.hasNext()) {
                        obj = it.next();
                        if (((C0854p0) obj).f3045a == c0844k0.f3009a) {
                            break;
                        }
                    } else {
                        obj = null;
                        break;
                    }
                }
                C0854p0 c0854p0 = (C0854p0) obj;
                if (c0854p0 != null) {
                    C0812O c0812o = C0812O.f2913a;
                    C0812O.m1864u(c0854p0);
                }
                C0812O c0812o2 = C0812O.f2913a;
                C0812O.m1861r(c0844k0.f3009a, false);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
