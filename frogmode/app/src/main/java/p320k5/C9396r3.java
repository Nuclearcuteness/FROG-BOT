package p320k5;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.regex.Pattern;
import p008B.AbstractC0203L;
import p041E6.C0911j;
import p041E6.C0913l;
import p041E6.C0916o;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.AbstractC1154w;
import p050F6.C1157z;
import p068H7.C1497g;
import p091K4.C1995A1;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p239b5.C6365P;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7047n;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p304j$.time.LocalDate;
import p304j$.time.format.DateTimeFormatter;
import p304j$.util.concurrent.ConcurrentHashMap;
import p375q7.C10730h;
import p442z0.AbstractC12295c;
import p449z7.C12470D;
import p449z7.C12472F;

/* renamed from: k5.r3 */
/* loaded from: classes3.dex */
public final class C9396r3 {

    /* renamed from: a */
    public static final ConcurrentHashMap f39652a = new ConcurrentHashMap();

    /* renamed from: b */
    public static final C10730h f39653b = new C10730h(3);

    /* renamed from: c */
    public static final C0916o f39654c = AbstractC12295c.m19507B(new C6365P(29));

    /* renamed from: d */
    public static final List f39655d = AbstractC1148q.m2345h0(new C0911j("soccer/uefa.champions", AbstractC1148q.m2345h0("uefa champions league", "ucl")), new C0911j("soccer/uefa.europa", AbstractC1148q.m2345h0("uefa europa league", "uel")), new C0911j("soccer/eng.1", AbstractC1148q.m2345h0("english premier league", "england premier league", "epl")), new C0911j("soccer/esp.1", AbstractC1148q.m2345h0("la liga", "laliga")), new C0911j("soccer/ita.1", AbstractC1148q.m2345h0("italian serie a", "italy serie a")), new C0911j("soccer/ger.1", AbstractC1148q.m2345h0("german bundesliga", "germany bundesliga")), new C0911j("soccer/fra.1", AbstractC4759u.m7871M("ligue 1")), new C0911j("soccer/ksa.1", AbstractC1148q.m2345h0("saudi pro league", "saudi professional league")), new C0911j("soccer/usa.1", AbstractC1148q.m2345h0("major league soccer", "mls")));

    /* JADX WARN: Removed duplicated region for block: B:18:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002d  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m15622a(String str, LocalDate localDate, long j8, C12470D c12470d, AbstractC3097c abstractC3097c) {
        C9360n3 c9360n3;
        int i8;
        long j9;
        String str2;
        try {
            if (abstractC3097c instanceof C9360n3) {
                c9360n3 = (C9360n3) abstractC3097c;
                int i9 = c9360n3.f39477s;
                if ((i9 & Integer.MIN_VALUE) != 0) {
                    c9360n3.f39477s = i9 - Integer.MIN_VALUE;
                    Object obj = c9360n3.f39476r;
                    EnumC2975a enumC2975a = EnumC2975a.f10724m;
                    i8 = c9360n3.f39477s;
                    ConcurrentHashMap concurrentHashMap = f39652a;
                    if (i8 != 0) {
                        AbstractC4759u.m7881Y(obj);
                        String str3 = str + "|" + localDate;
                        C9341l3 c9341l3 = (C9341l3) concurrentHashMap.get(str3);
                        if (c9341l3 != null) {
                            if (j8 - c9341l3.f39347b >= 60000) {
                                c9341l3 = null;
                            }
                            if (c9341l3 != null) {
                                return c9341l3.f39346a;
                            }
                        }
                        String str4 = AbstractC5444k.m9023c(str, "football/college-football") ? "&groups=80" : "";
                        String str5 = "https://site.api.espn.com/apis/site/v2/sports/" + str + "/scoreboard?dates=" + localDate.format(DateTimeFormatter.BASIC_ISO_DATE) + "&limit=1000" + str4;
                        C12472F c12472f = new C12472F();
                        c12472f.m19719i(str5);
                        c12472f.m19715e("Cache-Control", "no-cache");
                        c12472f.m19715e("User-Agent", "FrogMode live guide");
                        C1497g m19712b = c12472f.m19712b();
                        C1995A1 c1995a1 = new C1995A1(str, 27);
                        c9360n3.f39475q = str3;
                        c9360n3.f39474p = j8;
                        c9360n3.f39477s = 1;
                        Object m15176g = AbstractC9053G4.m15176g(c12470d, m19712b, c1995a1, c9360n3);
                        if (m15176g == enumC2975a) {
                            return enumC2975a;
                        }
                        obj = m15176g;
                        j9 = j8;
                        str2 = str3;
                    } else {
                        if (i8 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        j9 = c9360n3.f39474p;
                        str2 = c9360n3.f39475q;
                        AbstractC4759u.m7881Y(obj);
                    }
                    List list = (List) obj;
                    concurrentHashMap.put(str2, new C9341l3(j9, list));
                    return list;
                }
            }
            if (i8 != 0) {
            }
            List list2 = (List) obj;
            concurrentHashMap.put(str2, new C9341l3(j9, list2));
            return list2;
        } catch (CancellationException e3) {
            throw e3;
        } catch (Exception unused) {
            return C1157z.f3959m;
        }
        c9360n3 = new C9360n3(abstractC3097c);
        Object obj2 = c9360n3.f39476r;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c9360n3.f39477s;
        ConcurrentHashMap concurrentHashMap2 = f39652a;
    }

    /* renamed from: b */
    public static ArrayList m15623b(List list) {
        Object m7903z;
        Object m7903z2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            C9150R3 c9150r3 = (C9150R3) obj;
            String str = c9150r3.f38462l;
            if (AbstractC7049p.m12354c1(str)) {
                str = c9150r3.f38458h + "|" + m15624c(c9150r3.f38452b);
            }
            Object obj2 = linkedHashMap.get(str);
            if (obj2 == null) {
                obj2 = AbstractC5147m.m8453x(str, linkedHashMap);
            }
            ((List) obj2).add(obj);
        }
        Collection<List> values = linkedHashMap.values();
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(values, 10));
        for (List list2 : values) {
            Iterator it = list2.iterator();
            if (!it.hasNext()) {
                throw new NoSuchElementException();
            }
            Object next = it.next();
            if (it.hasNext()) {
                C9150R3 c9150r32 = (C9150R3) next;
                try {
                    C9352m4 c9352m4 = C9352m4.f39410a;
                    C9150R3 m15282a = C9150R3.m15282a(c9150r32, null, null, null, null, null, null, null, 7935);
                    LocalDate localDate = c9150r32.f38458h;
                    if (localDate == null) {
                        localDate = LocalDate.now();
                    }
                    AbstractC5444k.m9025e(localDate);
                    m7903z = Long.valueOf(C9352m4.m15566o(m15282a, localDate));
                } catch (Throwable th) {
                    m7903z = AbstractC4759u.m7903z(th);
                }
                if (m7903z instanceof C0913l) {
                    m7903z = Long.MAX_VALUE;
                }
                long longValue = ((Number) m7903z).longValue();
                do {
                    Object next2 = it.next();
                    C9150R3 c9150r33 = (C9150R3) next2;
                    try {
                        C9352m4 c9352m42 = C9352m4.f39410a;
                        C9150R3 m15282a2 = C9150R3.m15282a(c9150r33, null, null, null, null, null, null, null, 7935);
                        LocalDate localDate2 = c9150r33.f38458h;
                        if (localDate2 == null) {
                            localDate2 = LocalDate.now();
                        }
                        AbstractC5444k.m9025e(localDate2);
                        m7903z2 = Long.valueOf(C9352m4.m15566o(m15282a2, localDate2));
                    } catch (Throwable th2) {
                        m7903z2 = AbstractC4759u.m7903z(th2);
                    }
                    if (m7903z2 instanceof C0913l) {
                        m7903z2 = Long.MAX_VALUE;
                    }
                    long longValue2 = ((Number) m7903z2).longValue();
                    if (longValue > longValue2) {
                        next = next2;
                        longValue = longValue2;
                    }
                } while (it.hasNext());
            }
            C9150R3 c9150r34 = (C9150R3) next;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj3 : list2) {
                if (AbstractC5444k.m9023c(((C9150R3) obj3).f38451a, c9150r34.f38451a)) {
                    arrayList2.add(obj3);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            int size = arrayList2.size();
            int i8 = 0;
            int i9 = 0;
            while (i9 < size) {
                Object obj4 = arrayList2.get(i9);
                i9++;
                AbstractC1154w.m2361v0(arrayList3, ((C9150R3) obj4).m15285d());
            }
            HashSet hashSet = new HashSet();
            ArrayList arrayList4 = new ArrayList();
            int size2 = arrayList3.size();
            while (i8 < size2) {
                Object obj5 = arrayList3.get(i8);
                i8++;
                if (hashSet.add(((C9159S3) obj5).f38505a)) {
                    arrayList4.add(obj5);
                }
            }
            C9159S3 c9159s3 = (C9159S3) AbstractC1147p.m2301M0(arrayList4);
            String str2 = c9159s3 != null ? c9159s3.f38505a : null;
            String str3 = str2 == null ? "" : str2;
            C9159S3 c9159s32 = (C9159S3) AbstractC1147p.m2301M0(arrayList4);
            String str4 = c9159s32 != null ? c9159s32.f38506b : null;
            arrayList.add(C9150R3.m15282a(c9150r34, str4 == null ? "" : str4, str3, arrayList4, null, null, null, null, 8139));
        }
        return arrayList;
    }

    /* renamed from: c */
    public static String m15624c(String str) {
        String normalize = Normalizer.normalize(str, Normalizer.Form.NFKD);
        AbstractC5444k.m9027g(normalize, "normalize(...)");
        String m12388F0 = AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(normalize, "'", "", false), "’", "", false);
        Locale locale = Locale.ROOT;
        String m516q = AbstractC0203L.m516q(locale, "ROOT", m12388F0, locale, "toLowerCase(...)");
        Pattern compile = Pattern.compile("\\p{M}+");
        AbstractC5444k.m9027g(compile, "compile(...)");
        String replaceAll = compile.matcher(m516q).replaceAll("");
        AbstractC5444k.m9027g(replaceAll, "replaceAll(...)");
        Pattern compile2 = Pattern.compile("[^\\p{L}\\p{N}]+");
        AbstractC5444k.m9027g(compile2, "compile(...)");
        String replaceAll2 = compile2.matcher(replaceAll).replaceAll(" ");
        AbstractC5444k.m9027g(replaceAll2, "replaceAll(...)");
        String obj = AbstractC7049p.m12333E1(replaceAll2).toString();
        Pattern compile3 = Pattern.compile("\\s+");
        AbstractC5444k.m9027g(compile3, "compile(...)");
        AbstractC5444k.m9028h(obj, "input");
        String replaceAll3 = compile3.matcher(obj).replaceAll(" ");
        AbstractC5444k.m9027g(replaceAll3, "replaceAll(...)");
        return replaceAll3;
    }

    /* renamed from: d */
    public static String m15625d(C9150R3 c9150r3) {
        Object obj;
        AbstractC5444k.m9028h(c9150r3, "event");
        String m15624c = m15624c(c9150r3.f38452b + " " + c9150r3.f38457g);
        String str = c9150r3.f38454d;
        if (str.equals("Football")) {
            Pattern compile = Pattern.compile("\\b(nfl)\\b");
            AbstractC5444k.m9027g(compile, "compile(...)");
            if (compile.matcher(m15624c).find()) {
                return "football/nfl";
            }
        }
        if (str.equals("Football") && (AbstractC7049p.m12340O0(m15624c, "ncaaf", false) || AbstractC7049p.m12340O0(m15624c, "college", false))) {
            return "football/college-football";
        }
        if (str.equals("Hockey")) {
            Pattern compile2 = Pattern.compile("\\bnhl\\b");
            AbstractC5444k.m9027g(compile2, "compile(...)");
            if (compile2.matcher(m15624c).find()) {
                return "hockey/nhl";
            }
        }
        if (str.equals("Basketball")) {
            Pattern compile3 = Pattern.compile("\\bnba\\b");
            AbstractC5444k.m9027g(compile3, "compile(...)");
            if (compile3.matcher(m15624c).find() && !AbstractC7049p.m12340O0(m15624c, "g league", false)) {
                return "basketball/nba";
            }
        }
        if (str.equals("Basketball")) {
            Pattern compile4 = Pattern.compile("\\b(ncaaw|ncaawb|wcbb)\\b");
            AbstractC5444k.m9027g(compile4, "compile(...)");
            if (compile4.matcher(m15624c).find() || AbstractC7049p.m12340O0(m15624c, "womens college basketball", false)) {
                return "basketball/womens-college-basketball";
            }
        }
        if (str.equals("Basketball")) {
            Pattern compile5 = Pattern.compile("\\b(ncaab|ncaamb|mcbb)\\b");
            AbstractC5444k.m9027g(compile5, "compile(...)");
            if (compile5.matcher(m15624c).find() || AbstractC7049p.m12340O0(m15624c, "mens college basketball", false)) {
                return "basketball/mens-college-basketball";
            }
        }
        if (str.equals("Baseball")) {
            Pattern compile6 = Pattern.compile("\\bmlb\\b");
            AbstractC5444k.m9027g(compile6, "compile(...)");
            if (compile6.matcher(m15624c).find()) {
                return "baseball/mlb";
            }
        }
        if (str.equals("Soccer")) {
            String m8443n = AbstractC5147m.m8443n(" ", m15624c, " ");
            List m2345h0 = AbstractC1148q.m2345h0(" women ", " womens ", " youth ", " reserve ", " u19 ", " u21 ", " mls next ", " la liga 2 ");
            if (!(m2345h0 instanceof Collection) || !m2345h0.isEmpty()) {
                Iterator it = m2345h0.iterator();
                while (it.hasNext()) {
                    if (AbstractC7049p.m12340O0(m8443n, (String) it.next(), false)) {
                        break;
                    }
                }
            }
            Iterator it2 = f39655d.iterator();
            loop0: while (true) {
                if (!it2.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it2.next();
                List list = (List) ((C0911j) obj).f3269n;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it3 = list.iterator();
                    while (it3.hasNext()) {
                        if (AbstractC7049p.m12340O0(m8443n, " " + ((String) it3.next()) + " ", false)) {
                            break loop0;
                        }
                    }
                }
            }
            C0911j c0911j = (C0911j) obj;
            if (c0911j != null) {
                return (String) c0911j.f3268m;
            }
        }
        return null;
    }

    /* renamed from: e */
    public static boolean m15626e(String str, Set set) {
        String m12364m1 = AbstractC7049p.m12364m1(str, " fc");
        Set set2 = set;
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(set2, 10));
        Iterator it = set2.iterator();
        while (it.hasNext()) {
            arrayList.add(AbstractC7049p.m12364m1((String) it.next(), " fc"));
        }
        if (arrayList.contains(m12364m1)) {
            return true;
        }
        String m12376y1 = AbstractC7049p.m12376y1(' ', m12364m1, m12364m1);
        String m12373v1 = AbstractC7049p.m12373v1(' ', m12364m1, "");
        int length = m12376y1.length();
        if (2 <= length && length < 5 && arrayList.contains(m12376y1) && !AbstractC7049p.m12354c1(m12373v1) && !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj = arrayList.get(i8);
                i8++;
                if (AbstractC7056w.m12383A0((String) obj, " ".concat(m12373v1), false)) {
                    return true;
                }
            }
        }
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            int i9 = 0;
            while (i9 < size2) {
                Object obj2 = arrayList.get(i9);
                i9++;
                String str2 = (String) obj2;
                if (str2.length() >= 3 && !AbstractC7049p.m12341P0(str2, ' ') && AbstractC7056w.m12383A0(m12364m1, " ".concat(str2), false)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: f */
    public static ArrayList m15627f(String str) {
        List m12328h = new C7047n("(?i)\\s+(?:vs?\\.?|at|@)\\s+").m12328h(AbstractC7049p.m12375x1(':', str, str), 0);
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(m12328h, 10));
        Iterator it = m12328h.iterator();
        while (it.hasNext()) {
            arrayList.add(AbstractC7049p.m12363l1(m15624c((String) it.next()), "university of "));
        }
        return arrayList;
    }

    /* renamed from: g */
    public static Object m15628g(List list, LocalDate localDate, AbstractC3097c abstractC3097c) {
        return AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C9387q3(list, localDate, (C12470D) f39654c.getValue(), null), abstractC3097c);
    }
}
