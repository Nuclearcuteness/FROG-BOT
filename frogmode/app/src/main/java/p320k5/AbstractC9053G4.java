package p320k5;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.AtomicFile;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;
import p008B.AbstractC0203L;
import p041E6.C0911j;
import p041E6.C0913l;
import p042E7.C0937j;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.C1127I;
import p050F6.C1157z;
import p059G6.C1325c;
import p059G6.C1326d;
import p068H7.C1497g;
import p091K4.C2465i3;
import p093K6.C2724k;
import p093K6.InterfaceC2717d;
import p100L4.C2792A;
import p102L6.EnumC2975a;
import p129P.AbstractC3487a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5147m;
import p193W4.C5272I0;
import p193W4.C5359i2;
import p193W4.C5379n2;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p241b7.C6433e;
import p241b7.C6434f;
import p266e7.AbstractC7034a;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7045l;
import p266e7.C7047n;
import p266e7.EnumC7048o;
import p288h2.C7541b;
import p293h7.C7691l;
import p300i5.C7903K8;
import p300i5.C8077d6;
import p304j$.time.LocalDate;
import p304j$.time.chrono.ChronoLocalDate;
import p304j$.util.Comparator;
import p304j$.util.Map;
import p313j7.EnumC8943a;
import p322k7.C9511e;
import p349o.AbstractC10303E;
import p395t2.AbstractC10980c;
import p423w7.C11862s;
import p449z7.C12470D;
import p449z7.C12505z;

/* renamed from: k5.G4 */
/* loaded from: classes3.dex */
public abstract class AbstractC9053G4 {

    /* renamed from: a */
    public static final C7903K8 f37892a = new C7903K8(15, new C7903K8(14, new C7903K8(13, new C7903K8(12, new C7903K8(11, new C9392r(17))))));

    /* renamed from: a */
    public static final String m15170a(String str) {
        AbstractC5444k.m9028h(str, "value");
        EnumC7048o enumC7048o = EnumC7048o.f28389n;
        Pattern compile = Pattern.compile("/THUMBNUM/", C2792A.m5099a(2));
        AbstractC5444k.m9027g(compile, "compile(...)");
        String replaceAll = compile.matcher(str).replaceAll("/");
        AbstractC5444k.m9027g(replaceAll, "replaceAll(...)");
        Pattern compile2 = Pattern.compile("THUMBNUM", C2792A.m5099a(2));
        AbstractC5444k.m9027g(compile2, "compile(...)");
        String replaceAll2 = compile2.matcher(replaceAll).replaceAll("1");
        AbstractC5444k.m9027g(replaceAll2, "replaceAll(...)");
        return replaceAll2;
    }

    /* renamed from: b */
    public static final String m15171b(String str) {
        AbstractC5444k.m9028h(str, "value");
        Pattern compile = Pattern.compile("<[^>]+>");
        AbstractC5444k.m9027g(compile, "compile(...)");
        String replaceAll = compile.matcher(str).replaceAll(" ");
        AbstractC5444k.m9027g(replaceAll, "replaceAll(...)");
        String m12326f = new C7047n("&#(\\d+);").m12326f(new C8077d6(18), new C7047n("&#x([0-9a-f]+);", EnumC7048o.f28389n).m12326f(new C8077d6(17), AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(replaceAll, "&nbsp;", " ", true), "&amp;", "&", true), "&quot;", "\"", true), "&apos;", "'", true), "&lt;", "<", true), "&gt;", ">", true)));
        Pattern compile2 = Pattern.compile("\\s+");
        AbstractC5444k.m9027g(compile2, "compile(...)");
        AbstractC5444k.m9028h(m12326f, "input");
        String replaceAll2 = compile2.matcher(m12326f).replaceAll(" ");
        AbstractC5444k.m9027g(replaceAll2, "replaceAll(...)");
        return AbstractC7049p.m12333E1(replaceAll2).toString();
    }

    /* renamed from: c */
    public static final String m15172c(C7045l c7045l, int i8) {
        Object m7903z;
        int parseInt;
        try {
            String str = (String) ((C1127I) c7045l.m12317a()).get(1);
            AbstractC3487a.m6356w(i8);
            parseInt = Integer.parseInt(str, i8);
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (parseInt < 0 || parseInt >= 1114112 || (55296 <= parseInt && parseInt < 57344)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        char[] chars = Character.toChars(parseInt);
        AbstractC5444k.m9027g(chars, "toChars(...)");
        m7903z = new String(chars);
        Object m12319c = c7045l.m12319c();
        if (m7903z instanceof C0913l) {
            m7903z = m12319c;
        }
        return (String) m7903z;
    }

    /* renamed from: d */
    public static final String m15173d(String str, String str2) {
        AbstractC5444k.m9028h(str, "storageKey");
        AbstractC5444k.m9028h(str2, "variantName");
        String m12334F1 = AbstractC7049p.m12334F1(AbstractC7049p.m12333E1(str).toString(), '/');
        String m12389G0 = AbstractC7056w.m12389G0(str2, '\\', '/');
        String m12375x1 = AbstractC7049p.m12375x1('/', m12389G0, m12389G0);
        if (AbstractC7049p.m12354c1(m12375x1)) {
            m12375x1 = "original.mp4";
        }
        return AbstractC5147m.m8444o("https://cdn.cum.st/media/", m12334F1, "/", m12375x1);
    }

    /* renamed from: e */
    public static final String m15174e(String str) {
        return AbstractC5147m.m8443n("https://img.cum.st/thumbnail/", AbstractC7049p.m12334F1(AbstractC10980c.m17932n(str, "storageKey", str), '/'), "/preview.webp");
    }

    /* renamed from: f */
    public static final long m15175f(long j8, long j9, boolean z8) {
        if (z8 || ((j9 > 0 && j8 >= j9 - Math.min(250L, j9 / 100)) || j8 < 0)) {
            return 0L;
        }
        return j8;
    }

    /* renamed from: g */
    public static final Object m15176g(C12470D c12470d, C1497g c1497g, InterfaceC5042c interfaceC5042c, InterfaceC2717d interfaceC2717d) {
        C7691l c7691l = new C7691l(1, AbstractC4759u.m7870L(interfaceC2717d));
        c7691l.m13310u();
        C0937j m19710b = c12470d.m19710b(c1497g);
        c7691l.m13312w(new C2465i3(m19710b, 6));
        m19710b.m2009e(new C7541b(c7691l, interfaceC5042c));
        Object m13309t = c7691l.m13309t();
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        return m13309t;
    }

    /* renamed from: h */
    public static final boolean m15177h(LinkedHashMap linkedHashMap, Map map, LinkedHashMap linkedHashMap2, LinkedHashMap linkedHashMap3, String str, LinkedHashSet linkedHashSet) {
        LinkedHashMap linkedHashMap4;
        LinkedHashMap linkedHashMap5;
        List<C9132P2> list = (List) linkedHashMap.get(str);
        if (list == null) {
            list = C1157z.f3959m;
        }
        for (C9132P2 c9132p2 : list) {
            int intValue = ((Number) AbstractC1125G.m2222a0(Integer.valueOf(c9132p2.f38350a), map)).intValue();
            if (linkedHashSet.add(Integer.valueOf(intValue))) {
                String str2 = (String) linkedHashMap2.get(Integer.valueOf(intValue));
                if (str2 != null) {
                    LinkedHashMap linkedHashMap6 = linkedHashMap;
                    Map map2 = map;
                    linkedHashMap4 = linkedHashMap2;
                    linkedHashMap5 = linkedHashMap3;
                    LinkedHashSet linkedHashSet2 = linkedHashSet;
                    if (!m15177h(linkedHashMap6, map2, linkedHashMap4, linkedHashMap5, str2, linkedHashSet2)) {
                        linkedHashMap = linkedHashMap6;
                        map = map2;
                        linkedHashMap2 = linkedHashMap4;
                        linkedHashMap3 = linkedHashMap5;
                        linkedHashSet = linkedHashSet2;
                    }
                } else {
                    linkedHashMap4 = linkedHashMap2;
                    linkedHashMap5 = linkedHashMap3;
                }
                linkedHashMap4.put(Integer.valueOf(intValue), str);
                linkedHashMap5.put(str, c9132p2);
                return true;
            }
        }
        return false;
    }

    /* renamed from: i */
    public static Map m15178i(List list, Map map) {
        Object obj;
        C1157z c1157z = C1157z.f3959m;
        AbstractC5444k.m9028h(list, "categories");
        AbstractC5444k.m9028h(map, "byCategory");
        List<String> list2 = list;
        int m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(list2, 10));
        if (m2224c0 < 16) {
            m2224c0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(m2224c0);
        for (Object obj2 : list2) {
            List list3 = (List) map.get((String) obj2);
            if (list3 == null) {
                list3 = c1157z;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj3 : list3) {
                C9132P2 c9132p2 = (C9132P2) obj3;
                if (!AbstractC7049p.m12354c1(c9132p2.f38361l) || !AbstractC7049p.m12354c1(c9132p2.f38362m)) {
                    arrayList.add(obj3);
                }
            }
            HashSet hashSet = new HashSet();
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj4 = arrayList.get(i8);
                i8++;
                if (hashSet.add(Integer.valueOf(((C9132P2) obj4).f38350a))) {
                    arrayList2.add(obj4);
                }
            }
            linkedHashMap.put(obj2, arrayList2);
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj5 : c1157z) {
            C9132P2 c9132p22 = (C9132P2) obj5;
            if (!AbstractC7049p.m12354c1(c9132p22.f38361l) || !AbstractC7049p.m12354c1(c9132p22.f38362m)) {
                arrayList3.add(obj5);
            }
        }
        HashSet hashSet2 = new HashSet();
        ArrayList arrayList4 = new ArrayList();
        int size2 = arrayList3.size();
        int i9 = 0;
        while (i9 < size2) {
            Object obj6 = arrayList3.get(i9);
            i9++;
            if (hashSet2.add(Integer.valueOf(((C9132P2) obj6).f38350a))) {
                arrayList4.add(obj6);
            }
        }
        ArrayList m2317c1 = AbstractC1147p.m2317c1(AbstractC1149r.m2355r0(linkedHashMap.values()), arrayList4);
        HashSet hashSet3 = new HashSet();
        ArrayList arrayList5 = new ArrayList();
        int size3 = m2317c1.size();
        int i10 = 0;
        while (i10 < size3) {
            Object obj7 = m2317c1.get(i10);
            i10++;
            if (hashSet3.add(Integer.valueOf(((C9132P2) obj7).f38350a))) {
                arrayList5.add(obj7);
            }
        }
        int size4 = arrayList5.size();
        int[] iArr = new int[size4];
        for (int i11 = 0; i11 < size4; i11++) {
            iArr[i11] = i11;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        int size5 = arrayList5.size();
        int i12 = 0;
        int i13 = 0;
        while (i13 < size5) {
            Object obj8 = arrayList5.get(i13);
            i13++;
            int i14 = i12 + 1;
            if (i12 < 0) {
                AbstractC1148q.m2353p0();
                throw null;
            }
            C9132P2 c9132p23 = (C9132P2) obj8;
            String m15361b = AbstractC9202X1.m15361b(c9132p23.f38352c);
            Pattern compile = Pattern.compile("\\s+(?:season\\s+\\d+|\\d+(?:st|nd|rd|th)\\s+season|part\\s+\\d+)(?:\\s.*)?$");
            AbstractC5444k.m9027g(compile, "compile(...)");
            String replaceAll = compile.matcher(m15361b).replaceAll("");
            AbstractC5444k.m9027g(replaceAll, "replaceAll(...)");
            C1326d m7859A = AbstractC4759u.m7859A();
            if (!AbstractC7049p.m12354c1(replaceAll)) {
                m7859A.add("title:".concat(replaceAll));
            }
            List m2345h0 = AbstractC1148q.m2345h0(c9132p23.f38361l, c9132p23.f38362m);
            ArrayList arrayList6 = new ArrayList();
            for (Object obj9 : m2345h0) {
                if (!AbstractC7049p.m12354c1((String) obj9)) {
                    arrayList6.add(obj9);
                }
            }
            int size6 = arrayList6.size();
            int i15 = 0;
            while (i15 < size6) {
                Object obj10 = arrayList6.get(i15);
                i15++;
                int[] iArr2 = iArr;
                String str = (String) obj10;
                int i16 = size5;
                String m12376y1 = AbstractC7049p.m12376y1('?', str, str);
                String m12376y12 = AbstractC7049p.m12376y1('#', m12376y1, m12376y1);
                Pattern compile2 = Pattern.compile("/t/p/(?:w\\d+|original)/");
                AbstractC5444k.m9027g(compile2, "compile(...)");
                String replaceAll2 = compile2.matcher(m12376y12).replaceAll("/t/p/");
                AbstractC5444k.m9027g(replaceAll2, "replaceAll(...)");
                Pattern compile3 = Pattern.compile("/cover/(?:small|medium|large|extraLarge)/");
                AbstractC5444k.m9027g(compile3, "compile(...)");
                String replaceAll3 = compile3.matcher(replaceAll2).replaceAll("/cover/");
                AbstractC5444k.m9027g(replaceAll3, "replaceAll(...)");
                m7859A.add("image:".concat(replaceAll3));
                iArr = iArr2;
                size5 = i16;
            }
            int[] iArr3 = iArr;
            int i17 = size5;
            ListIterator listIterator = AbstractC4759u.m7898t(m7859A).listIterator(0);
            while (true) {
                C1325c c1325c = (C1325c) listIterator;
                if (c1325c.hasNext()) {
                    Integer num = (Integer) Map.EL.putIfAbsent(linkedHashMap2, (String) c1325c.next(), Integer.valueOf(i12));
                    if (num != null) {
                        int intValue = num.intValue();
                        int i18 = i12;
                        while (true) {
                            int i19 = iArr3[i18];
                            if (i19 == i18) {
                                break;
                            }
                            int i20 = iArr3[i19];
                            iArr3[i18] = i20;
                            i18 = i20;
                        }
                        while (true) {
                            int i21 = iArr3[intValue];
                            if (i21 == intValue) {
                                break;
                            }
                            int i22 = iArr3[i21];
                            iArr3[intValue] = i22;
                            intValue = i22;
                        }
                        iArr3[i18] = intValue;
                    }
                }
            }
            iArr = iArr3;
            i12 = i14;
            size5 = i17;
        }
        int[] iArr4 = iArr;
        ArrayList arrayList7 = new ArrayList(AbstractC1149r.m2354q0(arrayList5, 10));
        int size7 = arrayList5.size();
        int i23 = 0;
        int i24 = 0;
        while (i24 < size7) {
            Object obj11 = arrayList5.get(i24);
            i24++;
            int i25 = i23 + 1;
            if (i23 < 0) {
                AbstractC1148q.m2353p0();
                throw null;
            }
            Integer valueOf = Integer.valueOf(((C9132P2) obj11).f38350a);
            while (true) {
                int i26 = iArr4[i23];
                if (i26 != i23) {
                    int i27 = iArr4[i26];
                    iArr4[i23] = i27;
                    i23 = i27;
                }
            }
            arrayList7.add(new C0911j(valueOf, Integer.valueOf(i23)));
            i23 = i25;
        }
        java.util.Map m2232k0 = AbstractC1125G.m2232k0(arrayList7);
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        Iterator it = AbstractC1147p.m2324j1(list2, new C5272I0(linkedHashMap, 1)).iterator();
        while (it.hasNext()) {
            m15177h(linkedHashMap, m2232k0, linkedHashMap3, linkedHashMap4, (String) it.next(), new LinkedHashSet());
        }
        ArrayList arrayList8 = new ArrayList();
        for (Object obj12 : list2) {
            if (!linkedHashMap4.containsKey((String) obj12)) {
                arrayList8.add(obj12);
            }
        }
        int size8 = arrayList8.size();
        int i28 = 0;
        while (i28 < size8) {
            Object obj13 = arrayList8.get(i28);
            i28++;
            String str2 = (String) obj13;
            int size9 = arrayList4.size();
            int i29 = 0;
            while (true) {
                if (i29 >= size9) {
                    obj = null;
                    break;
                }
                obj = arrayList4.get(i29);
                i29++;
                if (((Integer) m2232k0.get(Integer.valueOf(((C9132P2) obj).f38350a))) != null && (!linkedHashMap3.containsKey(Integer.valueOf(r14.intValue())))) {
                    break;
                }
            }
            C9132P2 c9132p24 = (C9132P2) obj;
            if (c9132p24 != null) {
                linkedHashMap3.put(Integer.valueOf(((Number) AbstractC1125G.m2222a0(Integer.valueOf(c9132p24.f38350a), m2232k0)).intValue()), str2);
                linkedHashMap4.put(str2, c9132p24);
            }
        }
        ArrayList arrayList9 = new ArrayList();
        for (String str3 : list2) {
            C9132P2 c9132p25 = (C9132P2) linkedHashMap4.get(str3);
            C0911j c0911j = c9132p25 != null ? new C0911j(str3, c9132p25) : null;
            if (c0911j != null) {
                arrayList9.add(c0911j);
            }
        }
        return AbstractC1125G.m2232k0(arrayList9);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x006f, code lost:
    
        if (r0.contains(r1) != false) goto L17;
     */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String m15179j(String str) {
        Object m7903z;
        AbstractC5444k.m9028h(str, "url");
        try {
            String path = new URI(str).getPath();
            if (path == null) {
                path = "";
            }
            m7903z = AbstractC7049p.m12375x1('/', path, path);
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (m7903z instanceof C0913l) {
            m7903z = "";
        }
        String m12332D1 = AbstractC7049p.m12332D1(80, AbstractC7049p.m12333E1(AbstractC7056w.m12389G0(AbstractC7056w.m12389G0(AbstractC7049p.m12330B1('.', (String) m7903z, ""), '_', ' '), '-', ' ')).toString());
        if (!AbstractC7049p.m12354c1(m12332D1)) {
            Set m2244W = AbstractC1130L.m2244W("index", "master", "playlist", "stream", "video");
            String lowerCase = m12332D1.toLowerCase(Locale.ROOT);
            AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
        }
        m12332D1 = null;
        return m12332D1 == null ? "Direct video" : m12332D1;
    }

    /* renamed from: k */
    public static C9511e m15180k(Context context, C5379n2 c5379n2, C5359i2 c5359i2, String str, BigDecimal bigDecimal, String str2, BigDecimal bigDecimal2, int i8) {
        BigDecimal bigDecimal3 = (i8 & 16) != 0 ? null : bigDecimal;
        String str3 = (i8 & 32) != 0 ? null : str2;
        BigDecimal bigDecimal4 = (i8 & 64) != 0 ? null : bigDecimal2;
        AbstractC5444k.m9028h(context, "context");
        AbstractC5444k.m9028h(c5379n2, "title");
        return new C9511e(new C9044F4(c5359i2, c5379n2, bigDecimal3, bigDecimal4, str3, str, context, null), C2724k.f9706m, -2, EnumC8943a.f37468m);
    }

    /* renamed from: l */
    public static AtomicFile m15181l(Context context, EnumC9062H4 enumC9062H4) {
        return new AtomicFile(new File(context.getCacheDir(), AbstractC0203L.m513n("audio-", enumC9062H4.f37946m, "-home-v1.json")));
    }

    /* renamed from: m */
    public static final ArrayList m15182m(List list) {
        Integer num;
        AbstractC5444k.m9028h(list, "lists");
        C1326d m7859A = AbstractC4759u.m7859A();
        Iterator it = list.iterator();
        if (it.hasNext()) {
            Integer valueOf = Integer.valueOf(((List) it.next()).size());
            while (it.hasNext()) {
                Integer valueOf2 = Integer.valueOf(((List) it.next()).size());
                if (valueOf.compareTo(valueOf2) < 0) {
                    valueOf = valueOf2;
                }
            }
            num = valueOf;
        } else {
            num = null;
        }
        int intValue = num != null ? num.intValue() : 0;
        for (int i8 = 0; i8 < intValue; i8++) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                C9132P2 c9132p2 = (C9132P2) AbstractC1147p.m2302N0(i8, (List) it2.next());
                if (c9132p2 != null) {
                    m7859A.add(c9132p2);
                }
            }
        }
        C1326d m7898t = AbstractC4759u.m7898t(m7859A);
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        ListIterator listIterator = m7898t.listIterator(0);
        while (true) {
            C1325c c1325c = (C1325c) listIterator;
            if (!c1325c.hasNext()) {
                return arrayList;
            }
            Object next = c1325c.next();
            if (hashSet.add(Integer.valueOf(((C9132P2) next).f38350a))) {
                arrayList.add(next);
            }
        }
    }

    /* renamed from: n */
    public static final boolean m15183n(C12505z c12505z) {
        AbstractC5444k.m9028h(c12505z, "<this>");
        String m12336H1 = AbstractC7049p.m12336H1(c12505z.f52735d, '.');
        return (!c12505z.f52741j || AbstractC5444k.m9023c(m12336H1, "invalid") || AbstractC7056w.m12383A0(m12336H1, ".invalid", false)) ? false : true;
    }

    /* renamed from: o */
    public static final boolean m15184o(String str) {
        AbstractC5444k.m9028h(str, "input");
        EnumC7048o enumC7048o = EnumC7048o.f28389n;
        Pattern compile = Pattern.compile("^(?:https?://|rtsp://|magnet:)", C2792A.m5099a(2));
        AbstractC5444k.m9027g(compile, "compile(...)");
        String obj = AbstractC7049p.m12333E1(str).toString();
        AbstractC5444k.m9028h(obj, "input");
        return compile.matcher(obj).find();
    }

    /* renamed from: p */
    public static final C9245b7 m15185p(int i8, BigDecimal bigDecimal) {
        return new C9245b7(EnumC9062H4.f37938s, String.valueOf(i8), AbstractC5147m.m8427F("chapter:", (bigDecimal.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : bigDecimal.stripTrailingZeros()).toPlainString()));
    }

    /* renamed from: q */
    public static final int m15186q(int i8, int i9) {
        int i10 = (i8 * (-1640531535)) ^ (i9 * (-2048144789));
        int i11 = (i10 ^ (i10 >>> 15)) * 739982445;
        return (i11 ^ (i11 >>> 12)) & Integer.MAX_VALUE;
    }

    /* renamed from: r */
    public static final SharedPreferences m15187r(Context context, EnumC9062H4 enumC9062H4) {
        AbstractC5444k.m9028h(context, "context");
        AbstractC5444k.m9028h(enumC9062H4, "mode");
        int i8 = EnumC9062H4.f37941v.f37946m;
        int i9 = enumC9062H4.f37946m;
        SharedPreferences sharedPreferences = context.getSharedPreferences(i9 <= i8 ? AbstractC0203L.m513n("mode_", i9, "_live") : AbstractC10303E.m16467u(i9, "mode_"), 0);
        AbstractC5444k.m9027g(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

    /* renamed from: s */
    public static final List m15188s(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            C9406s4 c9406s4 = (C9406s4) obj;
            c9406s4.getClass();
            if (c9406s4.f39733e > 0 && !c9406s4.f39730b.isEmpty()) {
                arrayList2.add(obj);
            }
        }
        Comparator reversed = Comparator.EL.reversed(f37892a);
        AbstractC5444k.m9027g(reversed, "reversed(...)");
        return AbstractC1147p.m2324j1(arrayList2, reversed);
    }

    /* renamed from: t */
    public static C9199W7 m15189t(Context context, EnumC9062H4 enumC9062H4) {
        Object m7903z;
        AbstractC5444k.m9028h(context, "context");
        AbstractC5444k.m9028h(enumC9062H4, "mode");
        try {
            FileInputStream openRead = m15181l(context, enumC9062H4).openRead();
            AbstractC5444k.m9027g(openRead, "openRead(...)");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(openRead, AbstractC7034a.f28352a), 8192);
            try {
                String m6318Y = AbstractC3487a.m6318Y(bufferedReader);
                bufferedReader.close();
                JSONObject jSONObject = new JSONObject(m6318Y);
                C11862s c11862s = AbstractC9220Z1.f38865a;
                List m15382a = AbstractC9220Z1.m15382a(jSONObject.getString("items"));
                List list = m15382a;
                int m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(list, 10));
                if (m2224c0 < 16) {
                    m2224c0 = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(m2224c0);
                for (Object obj : list) {
                    linkedHashMap.put(Integer.valueOf(((C9132P2) obj).f38350a), obj);
                }
                m7903z = new C9199W7(m15190u(jSONObject, linkedHashMap, "featured"), m15190u(jSONObject, linkedHashMap, "recent"), m15190u(jSONObject, linkedHashMap, "trending"), m15190u(jSONObject, linkedHashMap, "top"), m15382a);
                if (m15382a.isEmpty()) {
                    m7903z = null;
                }
            } finally {
            }
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        return (C9199W7) (m7903z instanceof C0913l ? null : m7903z);
    }

    /* renamed from: u */
    public static final ArrayList m15190u(JSONObject jSONObject, LinkedHashMap linkedHashMap, String str) {
        JSONArray jSONArray = jSONObject.getJSONArray(str);
        C6434f m6345m0 = AbstractC3487a.m6345m0(0, jSONArray.length());
        ArrayList arrayList = new ArrayList();
        C6433e it = m6345m0.iterator();
        while (it.f25940o) {
            C9132P2 c9132p2 = (C9132P2) linkedHashMap.get(Integer.valueOf(jSONArray.optInt(it.mo2221a())));
            if (c9132p2 != null) {
                arrayList.add(c9132p2);
            }
        }
        return arrayList;
    }

    /* renamed from: v */
    public static final LocalDate m15191v(String str) {
        Object m7903z;
        AbstractC5444k.m9028h(str, "value");
        try {
            m7903z = LocalDate.parse(AbstractC7049p.m12332D1(10, str));
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (m7903z instanceof C0913l) {
            m7903z = null;
        }
        return (LocalDate) m7903z;
    }

    /* renamed from: w */
    public static final List m15192w(String str, ArrayList arrayList) {
        Object obj;
        if (str == null) {
            str = "";
        }
        List<String> m12369r1 = AbstractC7049p.m12369r1(str, new char[]{','}, 0, 6);
        ArrayList arrayList2 = new ArrayList();
        for (String str2 : m12369r1) {
            int size = arrayList.size();
            int i8 = 0;
            while (true) {
                if (i8 >= size) {
                    obj = null;
                    break;
                }
                obj = arrayList.get(i8);
                i8++;
                int i9 = ((EnumC9062H4) obj).f37946m;
                Integer m12394L0 = AbstractC7056w.m12394L0(AbstractC7049p.m12333E1(str2).toString());
                if (m12394L0 != null && i9 == m12394L0.intValue()) {
                    break;
                }
            }
            EnumC9062H4 enumC9062H4 = (EnumC9062H4) obj;
            if (enumC9062H4 != null) {
                arrayList2.add(enumC9062H4);
            }
        }
        return AbstractC1147p.m2295G0(arrayList2);
    }

    /* renamed from: x */
    public static final int m15193x(Integer num, float f8, int i8) {
        if (i8 <= 0) {
            return 0;
        }
        return AbstractC3487a.m6301E(num != null ? num.intValue() : AbstractC5779a.m9570M(AbstractC3487a.m6300D(f8, 0.0f, 1.0f) * i8) - 1, 0, i8 - 1);
    }

    /* renamed from: y */
    public static final EnumC9146Q7 m15194y(LocalDate localDate, String str, LocalDate localDate2, LocalDate localDate3, LocalDate localDate4) {
        if (localDate3 != null && localDate3.compareTo((ChronoLocalDate) localDate2) > 0 && localDate4 != null && localDate4.compareTo((ChronoLocalDate) localDate2) <= 0) {
            return EnumC9146Q7.f38438o;
        }
        if (localDate3 != null && localDate3.compareTo((ChronoLocalDate) localDate2) > 0) {
            return EnumC9146Q7.f38437n;
        }
        if (localDate == null) {
            Set m2244W = AbstractC1130L.m2244W("planned", "in production", "post production", "rumored", "pilot");
            String lowerCase = str.toLowerCase(Locale.ROOT);
            AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
            if (m2244W.contains(lowerCase)) {
                return EnumC9146Q7.f38437n;
            }
        }
        return EnumC9146Q7.f38436m;
    }

    /* renamed from: z */
    public static void m15195z(Context context, EnumC9062H4 enumC9062H4, C9199W7 c9199w7) {
        AbstractC5444k.m9028h(context, "context");
        AbstractC5444k.m9028h(enumC9062H4, "mode");
        AbstractC5444k.m9028h(c9199w7, "rails");
        List list = c9199w7.f38779e;
        if (list.isEmpty()) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            C11862s c11862s = AbstractC9220Z1.f38865a;
            JSONObject put = jSONObject.put("items", AbstractC9220Z1.m15383b(list));
            for (C0911j c0911j : AbstractC1148q.m2345h0(new C0911j("featured", c9199w7.f38775a), new C0911j("recent", c9199w7.f38776b), new C0911j("trending", c9199w7.f38777c), new C0911j("top", c9199w7.f38778d))) {
                String str = (String) c0911j.f3268m;
                List list2 = (List) c0911j.f3269n;
                ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf(((C9132P2) it.next()).f38350a));
                }
                put.put(str, new JSONArray((Collection) arrayList));
            }
            AtomicFile m15181l = m15181l(context, enumC9062H4);
            FileOutputStream startWrite = m15181l.startWrite();
            try {
                String jSONObject2 = put.toString();
                AbstractC5444k.m9027g(jSONObject2, "toString(...)");
                byte[] bytes = jSONObject2.getBytes(AbstractC7034a.f28352a);
                AbstractC5444k.m9027g(bytes, "getBytes(...)");
                startWrite.write(bytes);
                m15181l.finishWrite(startWrite);
            } catch (Exception e3) {
                m15181l.failWrite(startWrite);
                throw e3;
            }
        } catch (Throwable th) {
            AbstractC4759u.m7903z(th);
        }
    }
}
