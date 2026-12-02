package p039E4;

import android.content.Context;
import android.content.SharedPreferences;
import com.anilili.MiruroApp;
import com.anilili.data.model.Media;
import com.anilili.data.model.MediaListEntry;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlinx.serialization.KSerializer;
import p005A4.C0153a;
import p005A4.C0158f;
import p013B4.C0340b;
import p041E6.C0900B;
import p041E6.C0907f;
import p041E6.C0911j;
import p041E6.C0913l;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.C1119A;
import p050F6.C1120B;
import p050F6.C1157z;
import p059G6.C1325c;
import p059G6.C1326d;
import p074I4.AbstractC1787y;
import p082J4.AbstractC1922p;
import p091K4.AbstractC2209P5;
import p091K4.C2285V0;
import p100L4.C2880c2;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p152R6.C3998j;
import p166T3.C4503d;
import p174U3.AbstractC4759u;
import p176U5.AbstractC4802a;
import p181V1.AbstractC4881d;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p259d7.AbstractC6904o;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7055v;
import p266e7.AbstractC7056w;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.C7636F0;
import p322k7.AbstractC9502Z;
import p322k7.C9497U;
import p322k7.C9528m0;
import p333m0.AbstractC10102f;
import p333m0.AbstractC10108l;
import p340m7.C10207e;
import p375q7.C10725c;
import p395t2.AbstractC10980c;
import p414v7.C11561E;
import p423w7.AbstractC11847d;
import p423w7.AbstractC11857n;
import p423w7.AbstractC11858o;
import p423w7.C11849f;
import p423w7.C11862s;
import p423w7.C11869z;
import p437y4.C12221l1;
import p445z3.C12387i;
import p446z4.C12414J;
import p446z4.EnumC12436d;

/* renamed from: E4.O */
/* loaded from: classes.dex */
public final class C0812O {

    /* renamed from: c */
    public static SharedPreferences f2915c;

    /* renamed from: d */
    public static Context f2916d;

    /* renamed from: g */
    public static C7636F0 f2919g;

    /* renamed from: h */
    public static volatile long f2920h;

    /* renamed from: i */
    public static final C9528m0 f2921i;

    /* renamed from: j */
    public static final C9497U f2922j;

    /* renamed from: k */
    public static final C9528m0 f2923k;

    /* renamed from: l */
    public static final C9497U f2924l;

    /* renamed from: m */
    public static final C9528m0 f2925m;

    /* renamed from: n */
    public static final C9497U f2926n;

    /* renamed from: o */
    public static final C9528m0 f2927o;

    /* renamed from: p */
    public static final C9497U f2928p;

    /* renamed from: q */
    public static Map f2929q;

    /* renamed from: r */
    public static Set f2930r;

    /* renamed from: s */
    public static Object f2931s;

    /* renamed from: a */
    public static final C0812O f2913a = new C0812O();

    /* renamed from: b */
    public static final C11862s f2914b = AbstractC10102f.m16041H(new C0340b(3));

    /* renamed from: e */
    public static final C10207e f2917e = AbstractC7635F.m13221b(AbstractC4759u.m7874R(AbstractC7635F.m13223d(), AbstractC7655P.f31476b));

    /* renamed from: f */
    public static final C10725c f2918f = new C10725c();

    static {
        C1157z c1157z = C1157z.f3959m;
        C9528m0 m15748b = AbstractC9502Z.m15748b(c1157z);
        f2921i = m15748b;
        f2922j = new C9497U(m15748b);
        C9528m0 m15748b2 = AbstractC9502Z.m15748b(c1157z);
        f2923k = m15748b2;
        f2924l = new C9497U(m15748b2);
        C1119A c1119a = C1119A.f3913m;
        C9528m0 m15748b3 = AbstractC9502Z.m15748b(c1119a);
        f2925m = m15748b3;
        f2926n = new C9497U(m15748b3);
        C9528m0 m15748b4 = AbstractC9502Z.m15748b(c1119a);
        f2927o = m15748b4;
        f2928p = new C9497U(m15748b4);
        f2929q = c1119a;
        f2930r = C1120B.f3914m;
        f2931s = c1119a;
    }

    /* renamed from: a */
    public static final void m1845a(Set set) {
        Set m2241T = AbstractC1130L.m2241T(f2930r, set);
        if (m2241T.equals(f2930r)) {
            return;
        }
        f2930r = m2241T;
        m1858n("pending_saved_sync", AbstractC1147p.m2332r1(m2241T), C11561E.f49173a);
    }

    /* renamed from: b */
    public static final Object m1846b(EnumC12436d enumC12436d, int i8, boolean z8, AbstractC3103i abstractC3103i) {
        int ordinal = enumC12436d.ordinal();
        C0900B c0900b = C0900B.f3255a;
        if (ordinal == 0) {
            C12221l1 c12221l1 = AbstractC10102f.f43269a;
            if (c12221l1 == null) {
                AbstractC5444k.m9032l("repository");
                throw null;
            }
            Object m13216H = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2285V0(c12221l1.f51588a, i8, z8, null), abstractC3103i);
            EnumC2975a enumC2975a = EnumC2975a.f10724m;
            if (m13216H != enumC2975a) {
                m13216H = c0900b;
            }
            if (m13216H != enumC2975a) {
                m13216H = c0900b;
            }
            if (m13216H == enumC2975a) {
                return m13216H;
            }
        } else {
            if (ordinal != 1) {
                throw new C0907f();
            }
            C12221l1 c12221l12 = AbstractC10102f.f43269a;
            if (c12221l12 == null) {
                AbstractC5444k.m9032l("repository");
                throw null;
            }
            Object m19451z = c12221l12.m19451z(i8, z8, abstractC3103i);
            if (m19451z == EnumC2975a.f10724m) {
                return m19451z;
            }
        }
        return c0900b;
    }

    /* renamed from: c */
    public static boolean m1847c(int i8) {
        EnumC12436d.f52427n.getClass();
        if (C12387i.m19628b() == null) {
            C12414J c12414j = C12414J.f52388a;
            if (!C12414J.m19656f()) {
                return false;
            }
        }
        return !AbstractC2209P5.m4365g(i8) && ((Boolean) ((C9528m0) C2880c2.f10309r.f40064m).getValue()).booleanValue();
    }

    /* renamed from: d */
    public static void m1848d() {
        C7636F0 c7636f0 = f2919g;
        if (c7636f0 != null) {
            c7636f0.mo13203c(null);
        }
        f2919g = null;
        f2920h = 0L;
        C9528m0 c9528m0 = f2925m;
        C1119A c1119a = C1119A.f3913m;
        c9528m0.getClass();
        c9528m0.m15773k(null, c1119a);
        C9528m0 c9528m02 = f2927o;
        c9528m02.getClass();
        c9528m02.m15773k(null, c1119a);
        AbstractC1787y.m3859a();
        f2929q = c1119a;
        f2931s = c1119a;
        f2930r = C1120B.f3914m;
        SharedPreferences sharedPreferences = f2915c;
        if (sharedPreferences == null) {
            AbstractC5444k.m9032l("prefs");
            throw null;
        }
        sharedPreferences.edit().remove("remote_statuses").remove("remote_scores").remove("dismissed_remote_history").remove("pending_saved_sync").apply();
        C0853p.f3034a.m1917j();
        Iterable iterable = (Iterable) f2921i.getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (!((C0799B) obj).f2872l) {
                arrayList.add(obj);
            }
        }
        Set set = AbstractC0802E.f2877a;
        List m2324j1 = AbstractC1147p.m2324j1(arrayList, new C0801D(0));
        C9528m0 c9528m03 = f2921i;
        if (m2324j1.equals(c9528m03.getValue())) {
            return;
        }
        c9528m03.getClass();
        c9528m03.m15773k(null, m2324j1);
        m1858n("history", m2324j1, C0799B.Companion.serializer());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [E6.l] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.util.List] */
    /* renamed from: e */
    public static List m1849e(String str, KSerializer kSerializer) {
        C1157z c1157z;
        C1157z c1157z2 = C1157z.f3959m;
        if (str == null || AbstractC7049p.m12354c1(str)) {
            return c1157z2;
        }
        try {
            c1157z = (List) f2914b.m19038b(str, AbstractC10108l.m16108K(kSerializer));
        } catch (Throwable th) {
            c1157z = AbstractC4759u.m7903z(th);
        }
        if (!(c1157z instanceof C0913l)) {
            c1157z2 = c1157z;
        }
        return c1157z2;
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, java.util.Map] */
    /* renamed from: f */
    public static void m1850f(Collection collection) {
        Map map = f2929q;
        Collection collection2 = collection;
        int m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(collection2, 10));
        if (m2224c0 < 16) {
            m2224c0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(m2224c0);
        for (Object obj : collection2) {
            int intValue = ((Number) obj).intValue();
            linkedHashMap.put(obj, new C0858t(intValue, (Integer) f2931s.get(Integer.valueOf(intValue))));
        }
        f2929q = AbstractC1125G.m2229h0(map, linkedHashMap);
        m1859o();
    }

    /* renamed from: g */
    public static void m1851g(int i8, int i9, Integer num) {
        EnumC12436d.f52427n.getClass();
        if (C12387i.m19628b() != null) {
            Context context = f2916d;
            if (context == null) {
                AbstractC5444k.m9032l("appContext");
                throw null;
            }
            AbstractC4881d.m8111q(context, i8, i9, num);
        }
        AbstractC4802a.m7955z(i8, i9);
    }

    /* renamed from: h */
    public static void m1852h(int i8, int i9) {
        C0799B m1853i = m1853i(i8);
        if (m1853i == null) {
            return;
        }
        double d8 = i9;
        double d9 = m1853i.f2864d;
        if (d9 > d8) {
            return;
        }
        C3057n0.f11008a.m5415e("Continue Watching completed by the account id=" + i8 + " episode=" + AbstractC0802E.m1836b(d9) + " progress=" + i9);
        m1861r(i8, false);
    }

    /* renamed from: i */
    public static C0799B m1853i(int i8) {
        Object obj;
        Iterator it = ((Iterable) f2921i.getValue()).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((C0799B) obj).f2861a == i8) {
                break;
            }
        }
        return (C0799B) obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:122:0x0291, code lost:
    
        if (r4.f2871k.contains(java.lang.Double.valueOf(r14)) != false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:266:0x066c, code lost:
    
        if (p195W6.AbstractC5444k.m9023c(r8.getStatus(), r12) == false) goto L209;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:220:0x05d4  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0607 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0715  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0718 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0126 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ec A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v21, types: [k7.m0] */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v16, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v17, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.Object, java.util.Map] */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m1854j(List list, List list2, EnumC12436d enumC12436d) {
        String str;
        Media media;
        String str2;
        LinkedHashSet linkedHashSet;
        C0799B c0799b;
        String str3;
        Map map;
        Integer num;
        boolean z8;
        Integer num2;
        int i8;
        int i9;
        Integer m1843i;
        ArrayList arrayList;
        C0799B m1832a;
        C0799B c0799b2;
        ArrayList arrayList2;
        Map map2;
        int i10;
        int i11;
        C0911j c0911j;
        String obj;
        int i12 = 1;
        AbstractC5444k.m9028h(list, "allEntries");
        if (enumC12436d != null) {
            C0853p.f3034a.m1916f(list, list2, enumC12436d);
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : list) {
            if (!((MediaListEntry) obj2).getHiddenFromStatusLists()) {
                arrayList3.add(obj2);
            }
        }
        Set set = AbstractC0802E.f2877a;
        ArrayList arrayList4 = new ArrayList();
        int size = arrayList3.size();
        int i13 = 0;
        while (true) {
            C0911j c0911j2 = null;
            if (i13 >= size) {
                break;
            }
            Object obj3 = arrayList3.get(i13);
            i13++;
            MediaListEntry mediaListEntry = (MediaListEntry) obj3;
            Media media2 = mediaListEntry.getMedia();
            if (media2 != null) {
                int id = media2.getId();
                String status = mediaListEntry.getStatus();
                if (status != null && (obj = AbstractC7049p.m12333E1(status).toString()) != null) {
                    String upperCase = obj.toUpperCase(Locale.ROOT);
                    AbstractC5444k.m9027g(upperCase, "toUpperCase(...)");
                    if (upperCase.length() <= 0) {
                        upperCase = null;
                    }
                    if (upperCase != null) {
                        c0911j2 = new C0911j(Integer.valueOf(id), upperCase);
                    }
                }
            }
            if (c0911j2 != null) {
                arrayList4.add(c0911j2);
            }
        }
        Map m2232k0 = AbstractC1125G.m2232k0(arrayList4);
        C9528m0 c9528m0 = f2925m;
        Map map3 = (Map) c9528m0.getValue();
        Set keySet = map3.keySet();
        c9528m0.getClass();
        c9528m0.m15773k(null, m2232k0);
        ArrayList arrayList5 = new ArrayList(m2232k0.size());
        for (Map.Entry entry : m2232k0.entrySet()) {
            arrayList5.add(new C0828c0(((Number) entry.getKey()).intValue(), (String) entry.getValue()));
        }
        m1858n("remote_statuses", arrayList5, C0828c0.Companion.serializer());
        ArrayList arrayList6 = new ArrayList();
        int size2 = arrayList3.size();
        int i14 = 0;
        while (i14 < size2) {
            Object obj4 = arrayList3.get(i14);
            i14++;
            MediaListEntry mediaListEntry2 = (MediaListEntry) obj4;
            Media media3 = mediaListEntry2.getMedia();
            if (media3 != null) {
                int id2 = media3.getId();
                double score = mediaListEntry2.getScore();
                Double valueOf = Double.valueOf(score);
                if (score <= 0.0d) {
                    valueOf = null;
                }
                if (valueOf != null) {
                    c0911j = new C0911j(Integer.valueOf(id2), Double.valueOf(valueOf.doubleValue()));
                    if (c0911j == null) {
                        arrayList6.add(c0911j);
                    }
                }
            }
            c0911j = null;
            if (c0911j == null) {
            }
        }
        Map m2232k02 = AbstractC1125G.m2232k0(arrayList6);
        C9528m0 c9528m02 = f2927o;
        c9528m02.getClass();
        c9528m02.m15773k(null, m2232k02);
        m1860p(m2232k02);
        f2920h = System.currentTimeMillis();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry2 : m2232k0.entrySet()) {
            int intValue = ((Number) entry2.getKey()).intValue();
            if (AbstractC0802E.f2878b.contains((String) entry2.getValue()) && AbstractC1147p.m2294F0(AbstractC0802E.f2877a, map3.get(Integer.valueOf(intValue)))) {
                linkedHashMap.put(entry2.getKey(), entry2.getValue());
            }
        }
        Set keySet2 = linkedHashMap.keySet();
        boolean booleanValue = ((Boolean) ((C9528m0) C2880c2.f10319t.f40064m).getValue()).booleanValue();
        ArrayList arrayList7 = new ArrayList();
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (AbstractC5444k.m9023c(((MediaListEntry) next).getStatus(), "COMPLETED")) {
                arrayList7.add(next);
            }
        }
        ArrayList arrayList8 = new ArrayList();
        int size3 = arrayList7.size();
        int i15 = 0;
        while (i15 < size3) {
            Object obj5 = arrayList7.get(i15);
            i15 += i12;
            Media media4 = ((MediaListEntry) obj5).getMedia();
            C0911j c0911j3 = media4 != null ? new C0911j(Integer.valueOf(media4.getId()), media4.getEpisodes()) : null;
            if (c0911j3 != null) {
                arrayList8.add(c0911j3);
            }
            i12 = 1;
        }
        Map m2232k03 = AbstractC1125G.m2232k0(arrayList8);
        C9528m0 c9528m03 = f2921i;
        Iterable iterable = (Iterable) c9528m03.getValue();
        ArrayList arrayList9 = new ArrayList();
        for (Object obj6 : iterable) {
            if (!((C0799B) obj6).f2872l) {
                arrayList9.add(obj6);
            }
        }
        ArrayList arrayList10 = new ArrayList();
        ArrayList arrayList11 = new ArrayList();
        int size4 = arrayList9.size();
        int i16 = 0;
        while (i16 < size4) {
            Object obj7 = arrayList9.get(i16);
            int i17 = i16 + 1;
            C0799B c0799b3 = (C0799B) obj7;
            if (keySet2.contains(Integer.valueOf(c0799b3.f2861a))) {
                map2 = m2232k0;
                i10 = size4;
                i11 = i17;
            } else {
                int i18 = c0799b3.f2861a;
                map2 = m2232k0;
                if (m2232k03.containsKey(Integer.valueOf(i18))) {
                    Integer num3 = (Integer) m2232k03.get(Integer.valueOf(i18));
                    Set set2 = AbstractC0802E.f2877a;
                    if (num3 != null) {
                        if (num3.intValue() <= 0) {
                            num3 = null;
                        }
                        if (num3 != null) {
                            i10 = size4;
                            i11 = i17;
                            double intValue2 = num3.intValue();
                            double d8 = c0799b3.f2864d;
                            if (d8 >= intValue2) {
                            }
                            arrayList11.add(obj7);
                            m2232k0 = map2;
                            size4 = i10;
                            i16 = i11;
                        }
                    }
                }
                i10 = size4;
                i11 = i17;
                arrayList11.add(obj7);
                m2232k0 = map2;
                size4 = i10;
                i16 = i11;
            }
            arrayList10.add(obj7);
            m2232k0 = map2;
            size4 = i10;
            i16 = i11;
        }
        Map map4 = m2232k0;
        if (!arrayList10.isEmpty()) {
            C3057n0.f11008a.m5415e("Continue Watching finished or moved off Watching on the account ids=" + AbstractC1147p.m2306R0(arrayList10, ",", null, null, 0, null, new C0153a(9), 30));
            int size5 = arrayList10.size();
            int i19 = 0;
            while (i19 < size5) {
                Object obj8 = arrayList10.get(i19);
                i19++;
                AbstractC7635F.m13243x(f2917e, null, null, new C0808K((C0799B) obj8, null), 3);
            }
        }
        ArrayList arrayList12 = new ArrayList();
        Iterator it2 = arrayList3.iterator();
        while (true) {
            str = "REPEATING";
            if (!it2.hasNext()) {
                break;
            }
            Object next2 = it2.next();
            MediaListEntry mediaListEntry3 = (MediaListEntry) next2;
            if (AbstractC5444k.m9023c(mediaListEntry3.getStatus(), "CURRENT") || AbstractC5444k.m9023c(mediaListEntry3.getStatus(), "REPEATING")) {
                arrayList12.add(next2);
            }
        }
        ArrayList arrayList13 = new ArrayList();
        int size6 = arrayList12.size();
        int i20 = 0;
        while (i20 < size6) {
            Object obj9 = arrayList12.get(i20);
            i20++;
            MediaListEntry mediaListEntry4 = (MediaListEntry) obj9;
            Media media5 = mediaListEntry4.getMedia();
            C0911j c0911j4 = media5 != null ? new C0911j(Integer.valueOf(media5.getId()), mediaListEntry4) : null;
            if (c0911j4 != null) {
                arrayList13.add(c0911j4);
            }
        }
        Map m2232k04 = AbstractC1125G.m2232k0(arrayList13);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(AbstractC1125G.m2224c0(m2232k04.size()));
        for (Map.Entry entry3 : m2232k04.entrySet()) {
            linkedHashMap2.put(entry3.getKey(), Integer.valueOf(((MediaListEntry) entry3.getValue()).getProgress()));
        }
        f2931s = linkedHashMap2;
        Collection<C0858t> values = f2929q.values();
        ?? r3 = f2931s;
        Set set3 = AbstractC0802E.f2877a;
        AbstractC5444k.m9028h(values, "dismissed");
        AbstractC5444k.m9028h(r3, "remoteProgressById");
        ArrayList arrayList14 = new ArrayList();
        for (C0858t c0858t : values) {
            Integer num4 = (Integer) r3.get(Integer.valueOf(c0858t.m1927b()));
            if (num4 != null) {
                int intValue3 = num4.intValue();
                Integer m1928c = c0858t.m1928c();
                if (m1928c == null) {
                    c0858t = C0858t.m1926a(c0858t, num4);
                } else if (m1928c.intValue() != intValue3) {
                    c0858t = null;
                }
            }
            if (c0858t != null) {
                arrayList14.add(c0858t);
            }
        }
        int m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(arrayList14, 10));
        if (m2224c0 < 16) {
            m2224c0 = 16;
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(m2224c0);
        int size7 = arrayList14.size();
        int i21 = 0;
        while (i21 < size7) {
            Object obj10 = arrayList14.get(i21);
            i21++;
            linkedHashMap3.put(Integer.valueOf(((C0858t) obj10).m1927b()), obj10);
        }
        if (!linkedHashMap3.equals(f2929q)) {
            Set m2241T = AbstractC1130L.m2241T(f2929q.keySet(), linkedHashMap3.keySet());
            if (!m2241T.isEmpty()) {
                AbstractC10980c.m17938t("Continue Watching dismissals lapsed ids=", AbstractC1147p.m2306R0(m2241T, ",", null, null, 0, null, null, 62), C3057n0.f11008a);
            }
            f2929q = linkedHashMap3;
            m1859o();
        }
        ArrayList arrayList15 = new ArrayList(AbstractC1149r.m2354q0(arrayList11, 10));
        int size8 = arrayList11.size();
        int i22 = 0;
        while (i22 < size8) {
            Object obj11 = arrayList11.get(i22);
            int i23 = i22 + 1;
            C0799B c0799b4 = (C0799B) obj11;
            MediaListEntry mediaListEntry5 = (MediaListEntry) m2232k04.get(Integer.valueOf(c0799b4.f2861a));
            if (mediaListEntry5 == null) {
                map = m2232k04;
                str3 = str;
                z8 = booleanValue;
                i8 = size8;
                i9 = i23;
                arrayList = arrayList11;
            } else {
                int progress = mediaListEntry5.getProgress();
                str3 = str;
                long updatedAt = mediaListEntry5.getUpdatedAt() * 1000;
                Media media6 = mediaListEntry5.getMedia();
                if (media6 != null) {
                    map = m2232k04;
                    num = media6.getEpisodes();
                } else {
                    map = m2232k04;
                    num = null;
                }
                Media media7 = mediaListEntry5.getMedia();
                if (media7 != null) {
                    z8 = booleanValue;
                    num2 = media7.getAiredEpisodes();
                } else {
                    z8 = booleanValue;
                    num2 = null;
                }
                i8 = size8;
                i9 = i23;
                double d9 = c0799b4.f2864d;
                if (progress >= 1 && (m1843i = AbstractC0802E.m1843i(progress, num, num2)) != null) {
                    double intValue4 = m1843i.intValue();
                    Set m12201D0 = AbstractC6904o.m12201D0(new C3998j(AbstractC6904o.m12207t0(Double.valueOf(1.0d), new C0153a(8)), new C0800C(progress, 0), 2));
                    Set set4 = c0799b4.f2871k;
                    LinkedHashSet m2242U = AbstractC1130L.m2242U(set4, m12201D0);
                    LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                    Map map5 = c0799b4.f2873m;
                    for (Map.Entry entry4 : map5.entrySet()) {
                        Double m12381w0 = AbstractC7055v.m12381w0((String) entry4.getKey());
                        if (m12381w0 != null) {
                            double doubleValue = m12381w0.doubleValue();
                            c0799b2 = c0799b4;
                            arrayList2 = arrayList11;
                            if (doubleValue <= progress) {
                                c0799b4 = c0799b2;
                                arrayList11 = arrayList2;
                            }
                        } else {
                            c0799b2 = c0799b4;
                            arrayList2 = arrayList11;
                        }
                        linkedHashMap4.put(entry4.getKey(), entry4.getValue());
                        c0799b4 = c0799b2;
                        arrayList11 = arrayList2;
                    }
                    C0799B c0799b5 = c0799b4;
                    arrayList = arrayList11;
                    if (intValue4 > d9) {
                        c0799b4 = c0799b5;
                        C0861w c0861w = (C0861w) linkedHashMap4.get(AbstractC0802E.m1836b(intValue4));
                        long m1930b = c0861w != null ? c0861w.m1930b() : 0L;
                        C0861w c0861w2 = (C0861w) linkedHashMap4.get(AbstractC0802E.m1836b(intValue4));
                        m1832a = C0799B.m1832a(c0799b4, intValue4, null, m1930b, c0861w2 != null ? c0861w2.m1929a() : 0L, Math.max(c0799b4.f2870j, updatedAt), m2242U, linkedHashMap4, 2151);
                    } else if (m2242U.equals(set4) && linkedHashMap4.equals(map5)) {
                        c0799b4 = c0799b5;
                    } else {
                        m1832a = C0799B.m1832a(c0799b5, 0.0d, null, 0L, 0L, 0L, m2242U, linkedHashMap4, 3071);
                        c0799b4 = c0799b5;
                    }
                    if (m1832a == null) {
                        C3057n0 c3057n0 = C3057n0.f11008a;
                        String m1836b = AbstractC0802E.m1836b(d9);
                        String m1836b2 = AbstractC0802E.m1836b(m1832a.f2864d);
                        int progress2 = mediaListEntry5.getProgress();
                        StringBuilder sb = new StringBuilder("Continue Watching reconciled id=");
                        AbstractC5147m.m8425D(sb, c0799b4.f2861a, " from=", m1836b, " to=");
                        sb.append(m1836b2);
                        sb.append(" remoteProgress=");
                        sb.append(progress2);
                        c3057n0.m5415e(sb.toString());
                        c0799b4 = m1832a;
                    }
                } else {
                    arrayList = arrayList11;
                }
                m1832a = null;
                if (m1832a == null) {
                }
            }
            arrayList15.add(c0799b4);
            m2232k04 = map;
            booleanValue = z8;
            str = str3;
            size8 = i8;
            i22 = i9;
            arrayList11 = arrayList;
        }
        String str4 = str;
        boolean z9 = booleanValue;
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        int size9 = arrayList15.size();
        int i24 = 0;
        while (i24 < size9) {
            Object obj12 = arrayList15.get(i24);
            i24++;
            linkedHashSet2.add(Integer.valueOf(((C0799B) obj12).f2861a));
        }
        ArrayList arrayList16 = new ArrayList();
        int size10 = arrayList3.size();
        int i25 = 0;
        while (i25 < size10) {
            Object obj13 = arrayList3.get(i25);
            i25++;
            MediaListEntry mediaListEntry6 = (MediaListEntry) obj13;
            if (AbstractC5444k.m9023c(mediaListEntry6.getStatus(), "CURRENT")) {
                str2 = str4;
            } else {
                str2 = str4;
            }
            Media media8 = mediaListEntry6.getMedia();
            if (media8 != null && !f2929q.containsKey(Integer.valueOf(media8.getId())) && !linkedHashSet2.contains(Integer.valueOf(media8.getId()))) {
                if (AbstractC0802E.m1843i(mediaListEntry6.getProgress(), media8.getEpisodes(), media8.getAiredEpisodes()) != null) {
                    linkedHashSet = linkedHashSet2;
                    c0799b = new C0799B(media8.getId(), media8.getTitle().getPreferred(), media8.getCoverImage().getBest(), r13.intValue(), (String) null, "auto", z9 ? "dub" : "sub", 0L, 0L, mediaListEntry6.getUpdatedAt() * 1000, AbstractC6904o.m12201D0(new C3998j(AbstractC6904o.m12207t0(Double.valueOf(1.0d), new C0153a(10)), new C0158f(3, mediaListEntry6), 2)), (Map) null, 4496);
                } else {
                    linkedHashSet = linkedHashSet2;
                    c0799b = null;
                }
                if (c0799b == null) {
                    arrayList16.add(c0799b);
                }
                str4 = str2;
                linkedHashSet2 = linkedHashSet;
            }
            linkedHashSet = linkedHashSet2;
            c0799b = null;
            if (c0799b == null) {
            }
            str4 = str2;
            linkedHashSet2 = linkedHashSet;
        }
        List m1841g = AbstractC0802E.m1841g(arrayList15, arrayList16);
        if (!m1841g.equals(c9528m03.getValue())) {
            c9528m03.m15773k(null, m1841g);
            m1858n("history", m1841g, C0799B.Companion.serializer());
        }
        AbstractC1787y.m3863e(arrayList3);
        if (enumC12436d != null) {
            C0814Q.f2940a.m1874a(enumC12436d, arrayList3);
        }
        if (((Boolean) ((C9528m0) C2880c2.f10339x.f40064m).getValue()).booleanValue()) {
            ArrayList arrayList17 = new ArrayList();
            int size11 = arrayList3.size();
            int i26 = 0;
            while (i26 < size11) {
                Object obj14 = arrayList3.get(i26);
                i26++;
                MediaListEntry mediaListEntry7 = (MediaListEntry) obj14;
                C0854p0 c0854p0 = (AbstractC5444k.m9023c(mediaListEntry7.getStatus(), "PLANNING") && (media = mediaListEntry7.getMedia()) != null) ? new C0854p0(media.getId(), 32, media.getAverageScore(), media.getTitle().getPreferred(), media.getCoverImage().getBest(), media.getFormat()) : null;
                if (c0854p0 != null) {
                    arrayList17.add(c0854p0);
                }
            }
            Set keySet3 = map4.keySet();
            AbstractC5444k.m9028h(keySet3, "knownRemoteIds");
            AbstractC5444k.m9028h(keySet, "previousRemoteIds");
            ?? r22 = f2923k;
            Iterable iterable2 = (List) r22.getValue();
            Set set5 = AbstractC0802E.f2877a;
            Set set6 = C1120B.f3914m;
            long currentTimeMillis = System.currentTimeMillis();
            AbstractC5444k.m9028h(iterable2, "local");
            if (!keySet3.isEmpty()) {
                set6 = AbstractC1130L.m2241T(keySet, keySet3);
            }
            if (!arrayList17.isEmpty() || !set6.isEmpty()) {
                int m2224c02 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(arrayList17, 10));
                if (m2224c02 < 16) {
                    m2224c02 = 16;
                }
                LinkedHashMap linkedHashMap5 = new LinkedHashMap(m2224c02);
                int size12 = arrayList17.size();
                int i27 = 0;
                while (i27 < size12) {
                    Object obj15 = arrayList17.get(i27);
                    i27++;
                    linkedHashMap5.put(Integer.valueOf(((C0854p0) obj15).f3045a), obj15);
                }
                Iterable<C0854p0> iterable3 = (Iterable) iterable2;
                LinkedHashSet linkedHashSet3 = new LinkedHashSet();
                Iterator it3 = iterable3.iterator();
                while (it3.hasNext()) {
                    linkedHashSet3.add(Integer.valueOf(((C0854p0) it3.next()).f3045a));
                }
                C1326d m7859A = AbstractC4759u.m7859A();
                for (C0854p0 c0854p02 : iterable3) {
                    if (!set6.contains(Integer.valueOf(c0854p02.f3045a))) {
                        C0854p0 c0854p03 = (C0854p0) linkedHashMap5.get(Integer.valueOf(c0854p02.f3045a));
                        if (c0854p03 != null) {
                            c0854p02 = C0854p0.m1919a(c0854p03, c0854p02.f3050f);
                        }
                        m7859A.add(c0854p02);
                    }
                }
                int size13 = arrayList17.size();
                int i28 = 0;
                while (i28 < size13) {
                    Object obj16 = arrayList17.get(i28);
                    i28++;
                    C0854p0 c0854p04 = (C0854p0) obj16;
                    if (!linkedHashSet3.contains(Integer.valueOf(c0854p04.f3045a))) {
                        m7859A.add(C0854p0.m1919a(c0854p04, currentTimeMillis));
                    }
                }
                C1326d m7898t = AbstractC4759u.m7898t(m7859A);
                HashSet hashSet = new HashSet();
                iterable2 = new ArrayList();
                ListIterator listIterator = m7898t.listIterator(0);
                while (true) {
                    C1325c c1325c = (C1325c) listIterator;
                    if (!c1325c.hasNext()) {
                        break;
                    }
                    Object next3 = c1325c.next();
                    if (hashSet.add(Integer.valueOf(((C0854p0) next3).f3045a))) {
                        iterable2.add(next3);
                    }
                }
            }
            if (iterable2.equals(r22.getValue())) {
                return;
            }
            Iterable iterable4 = (Iterable) r22.getValue();
            ArrayList arrayList18 = new ArrayList(AbstractC1149r.m2354q0(iterable4, 10));
            Iterator it4 = iterable4.iterator();
            while (it4.hasNext()) {
                arrayList18.add(Integer.valueOf(((C0854p0) it4.next()).f3045a));
            }
            Iterable iterable5 = iterable2;
            ArrayList arrayList19 = new ArrayList(AbstractC1149r.m2354q0(iterable5, 10));
            Iterator it5 = iterable5.iterator();
            while (it5.hasNext()) {
                arrayList19.add(Integer.valueOf(((C0854p0) it5.next()).f3045a));
            }
            List m2316b1 = AbstractC1147p.m2316b1(arrayList18, AbstractC1147p.m2337w1(arrayList19));
            if (!m2316b1.isEmpty()) {
                AbstractC10980c.m17938t("Watchlist removals from account ids=", AbstractC1147p.m2306R0(m2316b1, ",", null, null, 0, null, null, 62), C3057n0.f11008a);
            }
            r22.m15773k(null, iterable2);
            m1858n("watchlist", iterable2, C0854p0.Companion.serializer());
            C4503d c4503d = AbstractC1922p.f6944a;
            Context context = f2916d;
            if (context == null) {
                AbstractC5444k.m9032l("appContext");
                throw null;
            }
            AbstractC1922p.m3962b(context);
        }
    }

    /* renamed from: k */
    public static int m1855k(List list) {
        AbstractC5444k.m9028h(list, "entries");
        C9528m0 c9528m0 = f2923k;
        List list2 = (List) c9528m0.getValue();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(Integer.valueOf(((C0854p0) it.next()).f3045a));
        }
        long currentTimeMillis = System.currentTimeMillis();
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (hashSet.add(Integer.valueOf(((C0854p0) obj).f3045a))) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj2 = arrayList.get(i8);
            i8++;
            if (!linkedHashSet.contains(Integer.valueOf(((C0854p0) obj2).f3045a))) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList(AbstractC1149r.m2354q0(arrayList2, 10));
        int size2 = arrayList2.size();
        int i9 = 0;
        while (i9 < size2) {
            Object obj3 = arrayList2.get(i9);
            i9++;
            arrayList3.add(C0854p0.m1919a((C0854p0) obj3, currentTimeMillis));
        }
        if (arrayList3.isEmpty()) {
            return 0;
        }
        ArrayList m2317c1 = AbstractC1147p.m2317c1(arrayList3, list2);
        c9528m0.getClass();
        c9528m0.m15773k(null, m2317c1);
        m1858n("watchlist", m2317c1, C0854p0.Companion.serializer());
        C4503d c4503d = AbstractC1922p.f6944a;
        Context context = f2916d;
        if (context == null) {
            AbstractC5444k.m9032l("appContext");
            throw null;
        }
        AbstractC1922p.m3962b(context);
        m1863t();
        return arrayList3.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v30, types: [java.util.Set] */
    /* renamed from: l */
    public static void m1856l(MiruroApp miruroApp) {
        Object m7903z;
        Object m7903z2;
        LinkedHashMap linkedHashMap;
        SharedPreferences sharedPreferences;
        SharedPreferences sharedPreferences2;
        Object m7903z3;
        int i8 = 2;
        Context applicationContext = miruroApp.getApplicationContext();
        f2916d = applicationContext;
        if (applicationContext == null) {
            AbstractC5444k.m9032l("appContext");
            throw null;
        }
        int i9 = 0;
        SharedPreferences sharedPreferences3 = applicationContext.getSharedPreferences("miruro_library", 0);
        f2915c = sharedPreferences3;
        if (sharedPreferences3 == null) {
            AbstractC5444k.m9032l("prefs");
            throw null;
        }
        String string = sharedPreferences3.getString("history", null);
        List m1849e = m1849e(string, C0799B.Companion.serializer());
        Set set = AbstractC0802E.f2877a;
        AbstractC5444k.m9028h(m1849e, "entries");
        if (!m1849e.isEmpty() && string != null && !AbstractC7049p.m12354c1(string)) {
            try {
                m7903z3 = AbstractC11858o.m19052i(AbstractC11847d.f50142d.m19040d(string));
            } catch (Throwable th) {
                m7903z3 = AbstractC4759u.m7903z(th);
            }
            if (m7903z3 instanceof C0913l) {
                m7903z3 = null;
            }
            C11849f c11849f = (C11849f) m7903z3;
            if (c11849f != null && c11849f.f50146m.size() == m1849e.size()) {
                List list = m1849e;
                ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list, 10));
                int i10 = 0;
                for (Object obj : list) {
                    int i11 = i10 + 1;
                    if (i10 < 0) {
                        AbstractC1148q.m2353p0();
                        throw null;
                    }
                    C0799B c0799b = (C0799B) obj;
                    AbstractC11857n abstractC11857n = c11849f.get(i10);
                    C11869z c11869z = abstractC11857n instanceof C11869z ? (C11869z) abstractC11857n : null;
                    if (c11869z != null && !c11869z.containsKey("watchedEpisodes") && c0799b.f2864d > 1.0d) {
                        c0799b = C0799B.m1832a(c0799b, 0.0d, null, 0L, 0L, 0L, AbstractC6904o.m12201D0(new C3998j(AbstractC6904o.m12207t0(Double.valueOf(1.0d), new C0153a(7)), new C0158f(i8, c0799b), 2)), null, 7167);
                    }
                    arrayList.add(c0799b);
                    i10 = i11;
                }
                m1849e = arrayList;
            }
        }
        List m1841g = AbstractC0802E.m1841g(m1849e, C1157z.f3959m);
        C9528m0 c9528m0 = f2921i;
        c9528m0.getClass();
        c9528m0.m15773k(null, m1841g);
        if (!m1841g.equals(m1849e)) {
            m1858n("history", m1841g, C0799B.Companion.serializer());
        }
        SharedPreferences sharedPreferences4 = f2915c;
        if (sharedPreferences4 == null) {
            AbstractC5444k.m9032l("prefs");
            throw null;
        }
        f2923k.m15772i(m1849e(sharedPreferences4.getString("watchlist", null), C0854p0.Companion.serializer()));
        SharedPreferences sharedPreferences5 = f2915c;
        if (sharedPreferences5 == null) {
            AbstractC5444k.m9032l("prefs");
            throw null;
        }
        List<C0828c0> m1849e2 = m1849e(sharedPreferences5.getString("remote_statuses", null), C0828c0.Companion.serializer());
        int m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(m1849e2, 10));
        if (m2224c0 < 16) {
            m2224c0 = 16;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(m2224c0);
        for (C0828c0 c0828c0 : m1849e2) {
            linkedHashMap2.put(Integer.valueOf(c0828c0.f2974a), c0828c0.f2975b);
        }
        C9528m0 c9528m02 = f2925m;
        c9528m02.getClass();
        c9528m02.m15773k(null, linkedHashMap2);
        SharedPreferences sharedPreferences6 = f2915c;
        if (sharedPreferences6 == null) {
            AbstractC5444k.m9032l("prefs");
            throw null;
        }
        List<C0822Z> m1849e3 = m1849e(sharedPreferences6.getString("remote_scores", null), C0822Z.Companion.serializer());
        int m2224c02 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(m1849e3, 10));
        if (m2224c02 < 16) {
            m2224c02 = 16;
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(m2224c02);
        for (C0822Z c0822z : m1849e3) {
            linkedHashMap3.put(Integer.valueOf(c0822z.m1881a()), Double.valueOf(c0822z.m1882b()));
        }
        C9528m0 c9528m03 = f2927o;
        c9528m03.getClass();
        c9528m03.m15773k(null, linkedHashMap3);
        C1120B c1120b = C1120B.f3914m;
        try {
            sharedPreferences2 = f2915c;
        } catch (Throwable th2) {
            m7903z = AbstractC4759u.m7903z(th2);
        }
        if (sharedPreferences2 == null) {
            AbstractC5444k.m9032l("prefs");
            throw null;
        }
        m7903z = sharedPreferences2.getString("dismissed_remote_history", null);
        if (m7903z instanceof C0913l) {
            m7903z = null;
        }
        String str = (String) m7903z;
        if (str != null) {
            List m1849e4 = m1849e(str, C0858t.Companion.serializer());
            int m2224c03 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(m1849e4, 10));
            linkedHashMap = new LinkedHashMap(m2224c03 >= 16 ? m2224c03 : 16);
            for (Object obj2 : m1849e4) {
                linkedHashMap.put(Integer.valueOf(((C0858t) obj2).m1927b()), obj2);
            }
        } else {
            try {
                sharedPreferences = f2915c;
            } catch (Throwable th3) {
                m7903z2 = AbstractC4759u.m7903z(th3);
            }
            if (sharedPreferences == null) {
                AbstractC5444k.m9032l("prefs");
                throw null;
            }
            m7903z2 = sharedPreferences.getStringSet("dismissed_remote_history", c1120b);
            if (m7903z2 instanceof C0913l) {
                m7903z2 = null;
            }
            ?? r02 = (Set) m7903z2;
            if (r02 != 0) {
                c1120b = r02;
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = c1120b.iterator();
            while (it.hasNext()) {
                Integer m12394L0 = AbstractC7056w.m12394L0((String) it.next());
                if (m12394L0 != null) {
                    arrayList2.add(m12394L0);
                }
            }
            int m2224c04 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(arrayList2, 10));
            linkedHashMap = new LinkedHashMap(m2224c04 >= 16 ? m2224c04 : 16);
            int size = arrayList2.size();
            while (i9 < size) {
                Object obj3 = arrayList2.get(i9);
                i9++;
                linkedHashMap.put(obj3, new C0858t(((Number) obj3).intValue()));
            }
        }
        f2929q = linkedHashMap;
        SharedPreferences sharedPreferences7 = f2915c;
        if (sharedPreferences7 == null) {
            AbstractC5444k.m9032l("prefs");
            throw null;
        }
        f2930r = AbstractC1147p.m2337w1(m1849e(sharedPreferences7.getString("pending_saved_sync", null), C11561E.f49173a));
        C0853p c0853p = C0853p.f3034a;
        SharedPreferences sharedPreferences8 = f2915c;
        if (sharedPreferences8 == null) {
            AbstractC5444k.m9032l("prefs");
            throw null;
        }
        C0853p.m1909h(sharedPreferences8);
        C0814Q c0814q = C0814Q.f2940a;
        SharedPreferences sharedPreferences9 = f2915c;
        if (sharedPreferences9 == null) {
            AbstractC5444k.m9032l("prefs");
            throw null;
        }
        C0814Q.m1871f(sharedPreferences9);
        C0834f0 c0834f0 = C0834f0.f2988a;
        SharedPreferences sharedPreferences10 = f2915c;
        if (sharedPreferences10 == null) {
            AbstractC5444k.m9032l("prefs");
            throw null;
        }
        C0834f0.m1887a(sharedPreferences10);
        C11862s c11862s = AbstractC1787y.f6359a;
        SharedPreferences sharedPreferences11 = f2915c;
        if (sharedPreferences11 == null) {
            AbstractC5444k.m9032l("prefs");
            throw null;
        }
        AbstractC1787y.m3861c(sharedPreferences11);
    }

    /* renamed from: m */
    public static void m1857m(int i8, double d8, Double d9, String str, boolean z8, Integer num) {
        double d10;
        C0799B c0799b;
        C0799B m1853i = m1853i(i8);
        if (m1853i == null) {
            return;
        }
        if (z8) {
            C0814Q.f2940a.m1877h(i8, m1853i.f2862b, m1853i.f2863c, num);
        }
        Set set = AbstractC0802E.f2877a;
        double d11 = m1853i.f2864d;
        if (d11 == d8) {
            LinkedHashSet m2243V = AbstractC1130L.m2243V(m1853i.f2871k, Double.valueOf(d8));
            Map m2227f0 = AbstractC1125G.m2227f0(AbstractC0802E.m1836b(d8), m1853i.f2873m);
            if (z8) {
                d10 = d11;
                c0799b = null;
            } else {
                if (d9 != null) {
                    Double d12 = d9.doubleValue() > d8 ? d9 : null;
                    if (d12 != null) {
                        double doubleValue = d12.doubleValue();
                        C0861w c0861w = (C0861w) m2227f0.get(AbstractC0802E.m1836b(doubleValue));
                        d10 = d11;
                        c0799b = C0799B.m1832a(m1853i, doubleValue, str, c0861w != null ? c0861w.m1930b() : 0L, c0861w != null ? c0861w.m1929a() : 0L, 0L, m2243V, m2227f0, 615);
                    }
                }
                d10 = d11;
                c0799b = C0799B.m1832a(m1853i, 0.0d, null, 0L, 0L, 0L, m2243V, m2227f0, 3071);
            }
        } else {
            d10 = d11;
            c0799b = m1853i;
        }
        if (AbstractC5444k.m9023c(c0799b, m1853i)) {
            return;
        }
        C0834f0.m1888b(m1853i, d8);
        if (c0799b == null) {
            C3057n0.f11008a.m5415e("Continue Watching completed id=" + i8 + " episode=" + AbstractC0802E.m1836b(d10));
            EnumC12436d.f52427n.getClass();
            m1861r(i8, C12387i.m19628b() != null);
            return;
        }
        C3057n0.f11008a.m5415e("Continue Watching advanced id=" + i8 + " from=" + AbstractC0802E.m1836b(d10) + " to=" + AbstractC0802E.m1836b(c0799b.f2864d));
        m1867x(c0799b);
    }

    /* renamed from: n */
    public static void m1858n(String str, List list, KSerializer kSerializer) {
        String m19039c = f2914b.m19039c(AbstractC10108l.m16108K(kSerializer), list);
        SharedPreferences sharedPreferences = f2915c;
        if (sharedPreferences != null) {
            sharedPreferences.edit().putString(str, m19039c).apply();
        } else {
            AbstractC5444k.m9032l("prefs");
            throw null;
        }
    }

    /* renamed from: o */
    public static void m1859o() {
        m1858n("dismissed_remote_history", AbstractC1147p.m2332r1(f2929q.values()), C0858t.Companion.serializer());
    }

    /* renamed from: p */
    public static void m1860p(Map map) {
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            arrayList.add(new C0822Z(((Number) entry.getValue()).doubleValue(), ((Number) entry.getKey()).intValue()));
        }
        m1858n("remote_scores", arrayList, C0822Z.Companion.serializer());
    }

    /* renamed from: r */
    public static void m1861r(int i8, boolean z8) {
        C9528m0 c9528m0 = f2921i;
        Iterable iterable = (Iterable) c9528m0.getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (((C0799B) obj).f2861a != i8) {
                arrayList.add(obj);
            }
        }
        if (arrayList.equals(c9528m0.getValue())) {
            return;
        }
        c9528m0.getClass();
        c9528m0.m15773k(null, arrayList);
        m1858n("history", arrayList, C0799B.Companion.serializer());
        if (z8) {
            EnumC12436d.f52427n.getClass();
            if (C12387i.m19628b() != null) {
                m1850f(AbstractC4759u.m7871M(Integer.valueOf(i8)));
            }
        }
        AbstractC7635F.m13243x(f2917e, null, null, new C0806I(i8, null), 3);
    }

    /* renamed from: s */
    public static void m1862s(int i8, double d8, boolean z8, String str, String str2, List list) {
        AbstractC5444k.m9028h(list, "airedEpisodes");
        C0799B m1853i = m1853i(i8);
        if (m1853i != null) {
            C0799B m1838d = AbstractC0802E.m1838d(m1853i, d8, z8, list);
            if (m1838d == null) {
                return;
            }
            C3057n0 c3057n0 = C3057n0.f11008a;
            String str3 = z8 ? "watched" : "unwatched";
            String m1836b = AbstractC0802E.m1836b(d8);
            double d9 = m1838d.f2864d;
            double d10 = m1853i.f2864d;
            String m8444o = d9 == d10 ? "" : AbstractC5147m.m8444o(" row ", AbstractC0802E.m1836b(d10), "->", AbstractC0802E.m1836b(d9));
            StringBuilder m8450u = AbstractC5147m.m8450u("Episode marked ", i8, str3, " id=", " episode=");
            m8450u.append(m1836b);
            m8450u.append(m8444o);
            c3057n0.m5415e(m8450u.toString());
            m1867x(m1838d);
            return;
        }
        if (!z8 || str == null) {
            return;
        }
        C0799B m1838d2 = AbstractC0802E.m1838d(new C0799B(i8, str, str2, d8, (String) null, "auto", ((Boolean) ((C9528m0) C2880c2.f10319t.f40064m).getValue()).booleanValue() ? "dub" : "sub", 0L, 0L, 0L, (Set) null, (Map) null, 8080), d8, true, list);
        if (m1838d2 == null) {
            return;
        }
        m1867x(m1838d2);
        C3057n0.f11008a.m5415e("Episode marked watched id=" + i8 + " episode=" + AbstractC0802E.m1836b(d8) + " (new row on " + AbstractC0802E.m1836b(m1838d2.f2864d) + ")");
    }

    /* renamed from: t */
    public static void m1863t() {
        EnumC12436d.f52427n.getClass();
        EnumC12436d m19628b = C12387i.m19628b();
        if (m19628b != null && ((Boolean) ((C9528m0) C2880c2.f10339x.f40064m).getValue()).booleanValue()) {
            Iterable iterable = (Iterable) f2923k.getValue();
            ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((C0854p0) it.next()).f3045a));
            }
            AbstractC7635F.m13243x(f2917e, null, null, new C0809L(m19628b, arrayList, null), 3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0086  */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m1864u(C0854p0 c0854p0) {
        ArrayList arrayList;
        Context context;
        boolean z8;
        boolean z9 = true;
        AbstractC5444k.m9028h(c0854p0, "entry");
        C9528m0 c9528m0 = f2923k;
        Iterable iterable = (Iterable) c9528m0.getValue();
        boolean z10 = iterable instanceof Collection;
        int i8 = c0854p0.f3045a;
        if (!z10 || !((Collection) iterable).isEmpty()) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                if (((C0854p0) it.next()).f3045a == i8) {
                    Iterable iterable2 = (Iterable) c9528m0.getValue();
                    arrayList = new ArrayList();
                    for (Object obj : iterable2) {
                        if (((C0854p0) obj).f3045a != i8) {
                            arrayList.add(obj);
                        }
                    }
                    c9528m0.getClass();
                    c9528m0.m15773k(null, arrayList);
                    m1858n("watchlist", arrayList, C0854p0.Companion.serializer());
                    C4503d c4503d = AbstractC1922p.f6944a;
                    context = f2916d;
                    if (context != null) {
                        AbstractC5444k.m9032l("appContext");
                        throw null;
                    }
                    AbstractC1922p.m3962b(context);
                    EnumC12436d.f52427n.getClass();
                    EnumC12436d m19628b = C12387i.m19628b();
                    boolean m4365g = AbstractC2209P5.m4365g(i8);
                    if (!m4365g && ((Boolean) ((C9528m0) C2880c2.f10339x.f40064m).getValue()).booleanValue()) {
                        if (!arrayList.isEmpty()) {
                            int size = arrayList.size();
                            int i9 = 0;
                            while (i9 < size) {
                                Object obj2 = arrayList.get(i9);
                                i9++;
                                if (((C0854p0) obj2).f3045a == i8) {
                                    z8 = true;
                                    break;
                                }
                            }
                        }
                        z8 = false;
                        AbstractC4802a.m7924F(i8, z8);
                    }
                    if (m19628b == null || m4365g || !((Boolean) ((C9528m0) C2880c2.f10339x.f40064m).getValue()).booleanValue()) {
                        return;
                    }
                    if (!arrayList.isEmpty()) {
                        int size2 = arrayList.size();
                        int i10 = 0;
                        while (i10 < size2) {
                            Object obj3 = arrayList.get(i10);
                            i10++;
                            if (((C0854p0) obj3).f3045a == i8) {
                                break;
                            }
                        }
                    }
                    z9 = false;
                    AbstractC7635F.m13243x(f2917e, null, null, new C0810M(m19628b, c0854p0, z9, null), 3);
                    return;
                }
            }
        }
        arrayList = AbstractC1147p.m2317c1(AbstractC4759u.m7871M(C0854p0.m1919a(c0854p0, System.currentTimeMillis())), (Iterable) c9528m0.getValue());
        c9528m0.getClass();
        c9528m0.m15773k(null, arrayList);
        m1858n("watchlist", arrayList, C0854p0.Companion.serializer());
        C4503d c4503d2 = AbstractC1922p.f6944a;
        context = f2916d;
        if (context != null) {
        }
    }

    /* renamed from: v */
    public static void m1865v(int i8, double d8, long j8, long j9) {
        Object obj;
        long j10;
        Map m2230i0;
        C0799B c0799b;
        Iterator it = ((Iterable) f2921i.getValue()).iterator();
        while (true) {
            if (it.hasNext()) {
                obj = it.next();
                if (((C0799B) obj).f2861a == i8) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        C0799B c0799b2 = (C0799B) obj;
        if (c0799b2 == null) {
            return;
        }
        Set set = AbstractC0802E.f2877a;
        if (c0799b2.f2871k.contains(Double.valueOf(d8))) {
            c0799b = c0799b2;
        } else {
            String m1836b = AbstractC0802E.m1836b(d8);
            Map map = c0799b2.f2873m;
            if (j8 <= 0) {
                m2230i0 = AbstractC1125G.m2227f0(m1836b, map);
                j10 = j9;
            } else {
                j10 = j9;
                m2230i0 = AbstractC1125G.m2230i0(map, new C0911j(m1836b, new C0861w(j8, j10)));
                if (m2230i0.size() > 24) {
                    List<Map.Entry> m2326l1 = AbstractC1147p.m2326l1(AbstractC1147p.m2324j1(m2230i0.entrySet(), new C0839i(3)), 24);
                    int m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(m2326l1, 10));
                    if (m2224c0 < 16) {
                        m2224c0 = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(m2224c0);
                    for (Map.Entry entry : m2326l1) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                    m2230i0 = linkedHashMap;
                }
            }
            Map map2 = m2230i0;
            if (d8 == c0799b2.f2864d) {
                c0799b = c0799b2;
                c0799b2 = C0799B.m1832a(c0799b2, 0.0d, null, j8, j10, 0L, null, map2, 3711);
            } else {
                c0799b = c0799b2;
                c0799b2 = C0799B.m1832a(c0799b, 0.0d, null, 0L, 0L, 0L, null, map2, 4095);
            }
        }
        if (c0799b2.equals(c0799b)) {
            return;
        }
        m1867x(c0799b2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x001c, code lost:
    
        if (r4.length() > 0) goto L10;
     */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m1866w(int i8, String str) {
        String str2;
        String obj;
        if (str != null && (obj = AbstractC7049p.m12333E1(str).toString()) != null) {
            str2 = obj.toUpperCase(Locale.ROOT);
            AbstractC5444k.m9027g(str2, "toUpperCase(...)");
        }
        str2 = null;
        C9528m0 c9528m0 = f2925m;
        LinkedHashMap m2235n0 = AbstractC1125G.m2235n0((Map) c9528m0.getValue());
        Integer valueOf = Integer.valueOf(i8);
        c9528m0.getClass();
        c9528m0.m15773k(null, m2235n0);
        ArrayList arrayList = new ArrayList(m2235n0.size());
        for (Map.Entry entry : m2235n0.entrySet()) {
            arrayList.add(new C0828c0(((Number) entry.getKey()).intValue(), (String) entry.getValue()));
        }
        m1858n("remote_statuses", arrayList, C0828c0.Companion.serializer());
    }

    /* renamed from: x */
    public static void m1867x(C0799B c0799b) {
        Map map = f2929q;
        int i8 = c0799b.f2861a;
        if (map.containsKey(Integer.valueOf(i8))) {
            f2929q = AbstractC1125G.m2227f0(Integer.valueOf(i8), f2929q);
            m1859o();
        }
        C0799B m1832a = C0799B.m1832a(c0799b, 0.0d, null, 0L, 0L, System.currentTimeMillis(), null, null, 7679);
        C1326d m7859A = AbstractC4759u.m7859A();
        m7859A.add(m1832a);
        C9528m0 c9528m0 = f2921i;
        Iterable iterable = (Iterable) c9528m0.getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (((C0799B) obj).f2861a != i8) {
                arrayList.add(obj);
            }
        }
        m7859A.addAll(arrayList);
        C1326d m7898t = AbstractC4759u.m7898t(m7859A);
        Set set = AbstractC0802E.f2877a;
        AbstractC5444k.m9028h(m7898t, "entries");
        List m2326l1 = AbstractC1147p.m2326l1(AbstractC1147p.m2324j1(m7898t, new C0801D(0)), 100);
        c9528m0.getClass();
        c9528m0.m15773k(null, m2326l1);
        m1858n("history", m2326l1, C0799B.Companion.serializer());
        AbstractC7635F.m13243x(f2917e, null, null, new C0811N(m1832a, null), 3);
    }

    /* renamed from: q */
    public final synchronized void m1868q(boolean z8) {
        EnumC12436d.f52427n.getClass();
        EnumC12436d m19628b = C12387i.m19628b();
        if (m19628b == null) {
            if (!((Map) f2925m.getValue()).isEmpty()) {
                m1848d();
            }
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        C7636F0 c7636f0 = f2919g;
        if (c7636f0 == null || !c7636f0.mo13202b()) {
            if (z8 || currentTimeMillis - f2920h >= 30000) {
                f2920h = currentTimeMillis;
                f2919g = AbstractC7635F.m13243x(f2917e, null, null, new C0805H(m19628b, null), 3);
            }
        }
    }
}
