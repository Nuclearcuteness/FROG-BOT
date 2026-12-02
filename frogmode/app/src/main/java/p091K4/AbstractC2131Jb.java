package p091K4;

import com.anilili.data.model.EpisodeMetadata;
import com.anilili.data.model.FuzzyDate;
import com.anilili.data.model.Media;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import p013B4.C0340b;
import p041E6.C0911j;
import p041E6.C0913l;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.AbstractC1154w;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7047n;
import p266e7.EnumC7048o;
import p304j$.time.LocalDate;
import p304j$.time.temporal.ChronoUnit;
import p311j5.AbstractC8939a;

/* renamed from: K4.Jb */
/* loaded from: classes.dex */
public abstract class AbstractC2131Jb {

    /* renamed from: a */
    public static final C7047n f7715a = new C7047n("\\s+");

    /* renamed from: b */
    public static final List f7716b;

    /* renamed from: c */
    public static final C7047n f7717c;

    static {
        EnumC7048o enumC7048o = EnumC7048o.f28389n;
        f7716b = AbstractC1148q.m2345h0(AbstractC8939a.m14909c("\\b\\d+(st|nd|rd|th)\\s+season\\b"), AbstractC8939a.m14909c("\\bseason\\s*\\d+\\b"), AbstractC8939a.m14909c("\\bpart\\s*\\d+\\b"), AbstractC8939a.m14909c("\\bcour\\s*\\d+\\b"), AbstractC8939a.m14909c("\\bfinal\\s+season\\b"), AbstractC8939a.m14909c("\\s+(ii|iii|iv|v|vi|vii|viii|ix|x)\\s*$"));
        f7717c = AbstractC8939a.m14909c("\\b(the\\s+movie|movies?|gekijou-?ban|ovas?|oads?|onas?|specials?)\\b");
    }

    /* renamed from: a */
    public static final String m4265a(C2335Yb c2335Yb) {
        C2173Mb c2173Mb = (C2173Mb) AbstractC1147p.m2301M0(c2335Yb.m4480a());
        if (c2173Mb != null) {
            return c2173Mb.m4316a();
        }
        return null;
    }

    /* renamed from: b */
    public static final String m4266b(FuzzyDate fuzzyDate) {
        Integer year;
        Integer month;
        Integer day;
        if (fuzzyDate == null || (year = fuzzyDate.getYear()) == null || (month = fuzzyDate.getMonth()) == null || (day = fuzzyDate.getDay()) == null) {
            return null;
        }
        return String.format("%04d-%02d-%02d", Arrays.copyOf(new Object[]{year, month, day}, 3));
    }

    /* renamed from: c */
    public static final List m4267c(Media media) {
        AbstractC5444k.m9028h(media, "media");
        List<String> m2345h0 = AbstractC1148q.m2345h0(media.getTitle().getEnglish(), media.getTitle().getRomaji());
        ArrayList arrayList = new ArrayList();
        for (String str : m2345h0) {
            AbstractC1154w.m2361v0(arrayList, AbstractC1148q.m2345h0(str != null ? AbstractC7049p.m12333E1(str).toString() : null, m4275k(str)));
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            String str2 = (String) obj;
            if (str2 != null && !AbstractC7049p.m12354c1(str2)) {
                arrayList2.add(obj);
            }
        }
        return AbstractC1147p.m2295G0(AbstractC1147p.m2297I0(arrayList2));
    }

    /* renamed from: d */
    public static final Object m4268d(ArrayList arrayList, String str, InterfaceC5042c interfaceC5042c) {
        LocalDate m4271g;
        if (str != null && !AbstractC7049p.m12354c1(str)) {
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i8 = 0;
            int i9 = 0;
            while (i9 < size) {
                Object obj = arrayList.get(i9);
                i9++;
                LocalDate m4271g2 = m4271g((String) interfaceC5042c.mo350c(obj));
                Long valueOf = (m4271g2 == null || (m4271g = m4271g(str)) == null) ? null : Long.valueOf(Math.abs(ChronoUnit.DAYS.between(m4271g2, m4271g)));
                C0911j c0911j = valueOf != null ? new C0911j(Long.valueOf(valueOf.longValue()), obj) : null;
                if (c0911j != null) {
                    arrayList2.add(c0911j);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            int size2 = arrayList2.size();
            int i10 = 0;
            while (i10 < size2) {
                Object obj2 = arrayList2.get(i10);
                i10++;
                if (((Number) ((C0911j) obj2).f3268m).longValue() <= 21) {
                    arrayList3.add(obj2);
                }
            }
            if (!arrayList3.isEmpty()) {
                Iterator it = arrayList3.iterator();
                if (!it.hasNext()) {
                    throw new NoSuchElementException();
                }
                long longValue = ((Number) ((C0911j) it.next()).f3268m).longValue();
                while (it.hasNext()) {
                    long longValue2 = ((Number) ((C0911j) it.next()).f3268m).longValue();
                    if (longValue > longValue2) {
                        longValue = longValue2;
                    }
                }
                ArrayList arrayList4 = new ArrayList();
                int size3 = arrayList3.size();
                while (i8 < size3) {
                    Object obj3 = arrayList3.get(i8);
                    i8++;
                    if (((Number) ((C0911j) obj3).f3268m).longValue() == longValue) {
                        arrayList4.add(obj3);
                    }
                }
                C0911j c0911j2 = (C0911j) AbstractC1147p.m2322h1(arrayList4);
                if (c0911j2 != null) {
                    return c0911j2.f3269n;
                }
            }
        }
        return null;
    }

    /* renamed from: e */
    public static final String m4269e(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        StringBuilder m8451v = AbstractC5147m.m8451v(lowerCase, "toLowerCase(...)");
        int length = lowerCase.length();
        for (int i8 = 0; i8 < length; i8++) {
            char charAt = lowerCase.charAt(i8);
            if (Character.isLetterOrDigit(charAt)) {
                m8451v.append(charAt);
            }
        }
        return m8451v.toString();
    }

    /* renamed from: f */
    public static final String m4270f(String str) {
        String m4274j = m4274j(str);
        if (m4274j == null) {
            m4274j = "";
        }
        String lowerCase = m4274j.toLowerCase(Locale.ROOT);
        StringBuilder m8451v = AbstractC5147m.m8451v(lowerCase, "toLowerCase(...)");
        int length = lowerCase.length();
        for (int i8 = 0; i8 < length; i8++) {
            char charAt = lowerCase.charAt(i8);
            if (Character.isLetterOrDigit(charAt)) {
                m8451v.append(charAt);
            }
        }
        return m8451v.toString();
    }

    /* renamed from: g */
    public static final LocalDate m4271g(String str) {
        Object m7903z;
        if (str == null) {
            return null;
        }
        if (str.length() < 10) {
            str = null;
        }
        if (str == null) {
            return null;
        }
        try {
            String substring = str.substring(0, 10);
            AbstractC5444k.m9027g(substring, "substring(...)");
            m7903z = LocalDate.parse(substring);
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        return (LocalDate) (m7903z instanceof C0913l ? null : m7903z);
    }

    /* renamed from: h */
    public static final List m4272h(List list, Media media) {
        AbstractC5444k.m9028h(media, "media");
        Integer episodes = media.getEpisodes();
        if (episodes == null) {
            return null;
        }
        int intValue = episodes.intValue();
        LocalDate m4271g = m4271g(m4266b(media.getStartDate()));
        if (m4271g == null) {
            return null;
        }
        LocalDate m4271g2 = m4271g(m4266b(media.getEndDate()));
        if (m4271g2 == null) {
            m4271g2 = m4271g;
        }
        List m2345h0 = AbstractC1148q.m2345h0(media.getTitle().getRomaji(), media.getTitle().getEnglish(), media.getTitle().getNative());
        int i8 = 10;
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(m2345h0, 10));
        Iterator it = m2345h0.iterator();
        while (it.hasNext()) {
            arrayList.add(m4270f(m4275k((String) it.next())));
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i9 = 0;
        while (i9 < size) {
            Object obj = arrayList.get(i9);
            i9++;
            if (((String) obj).length() >= 6) {
                arrayList2.add(obj);
            }
        }
        List m2295G0 = AbstractC1147p.m2295G0(arrayList2);
        if (m2295G0.isEmpty()) {
            return null;
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : list) {
            if (hashSet.add(Integer.valueOf(((C2460hc) obj2).m4671b()))) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        int size2 = arrayList3.size();
        int i10 = 0;
        while (i10 < size2) {
            Object obj3 = arrayList3.get(i10);
            i10++;
            C2460hc c2460hc = (C2460hc) obj3;
            LocalDate m4271g3 = m4271g(c2460hc.m4674e());
            if (m4271g3 != null) {
                boolean z8 = (m4271g3.isBefore(m4271g.minusDays(21L)) || m4271g3.isAfter(m4271g2.plusDays(21L))) ? false : true;
                List m2345h02 = AbstractC1148q.m2345h0(c2460hc.m4675f(), c2460hc.m4672c());
                ArrayList arrayList5 = new ArrayList(AbstractC1149r.m2354q0(m2345h02, i8));
                Iterator it2 = m2345h02.iterator();
                while (it2.hasNext()) {
                    arrayList5.add(m4270f((String) it2.next()));
                }
                ArrayList arrayList6 = new ArrayList();
                int size3 = arrayList5.size();
                int i11 = 0;
                while (i11 < size3) {
                    Object obj4 = arrayList5.get(i11);
                    i11++;
                    if (((String) obj4).length() > 0) {
                        arrayList6.add(obj4);
                    }
                }
                if (z8 && !arrayList6.isEmpty()) {
                    int size4 = arrayList6.size();
                    int i12 = 0;
                    while (true) {
                        if (i12 < size4) {
                            Object obj5 = arrayList6.get(i12);
                            i12++;
                            String str = (String) obj5;
                            List list2 = m2295G0;
                            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                                Iterator it3 = list2.iterator();
                                while (it3.hasNext()) {
                                    if (AbstractC7049p.m12340O0(str, (String) it3.next(), false)) {
                                        arrayList4.add(obj3);
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            i8 = 10;
        }
        List m2324j1 = AbstractC1147p.m2324j1(arrayList4, new C2228Qa(6));
        if (m2324j1.size() == intValue) {
            return m2324j1;
        }
        return null;
    }

    /* renamed from: i */
    public static final C2642uc m4273i(List list, Integer num, Integer num2, String str) {
        Object obj;
        Integer m4278n;
        AbstractC5444k.m9028h(list, "seasons");
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            C2642uc c2642uc = (C2642uc) obj2;
            if (c2642uc.f9476a > 0 && c2642uc.f9477b > 0) {
                arrayList.add(obj2);
            }
        }
        if (!arrayList.isEmpty()) {
            int i8 = 0;
            if (num == null) {
                if (num2 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    int size = arrayList.size();
                    while (i8 < size) {
                        Object obj3 = arrayList.get(i8);
                        i8++;
                        if (AbstractC5444k.m9023c(m4278n(((C2642uc) obj3).f9478c), num2)) {
                            arrayList2.add(obj3);
                        }
                    }
                    if (arrayList2.size() == 1) {
                        return (C2642uc) AbstractC1147p.m2299K0(arrayList2);
                    }
                }
                return (C2642uc) AbstractC1147p.m2322h1(arrayList);
            }
            ArrayList arrayList3 = new ArrayList();
            int size2 = arrayList.size();
            int i9 = 0;
            while (i9 < size2) {
                Object obj4 = arrayList.get(i9);
                i9++;
                if (((C2642uc) obj4).f9477b == num.intValue()) {
                    arrayList3.add(obj4);
                }
            }
            C2642uc c2642uc2 = (C2642uc) m4268d(arrayList3, str, new C0340b(10));
            if (c2642uc2 != null) {
                return c2642uc2;
            }
            int size3 = arrayList3.size();
            while (true) {
                if (i8 >= size3) {
                    obj = null;
                    break;
                }
                obj = arrayList3.get(i8);
                i8++;
                if (AbstractC5444k.m9023c(m4278n(((C2642uc) obj).f9478c), num2)) {
                    break;
                }
            }
            C2642uc c2642uc3 = (C2642uc) obj;
            if (c2642uc3 != null) {
                return c2642uc3;
            }
            C2642uc c2642uc4 = (C2642uc) AbstractC1147p.m2322h1(arrayList3);
            if (c2642uc4 != null) {
                if (num2 == null || (m4278n = m4278n(c2642uc4.f9478c)) == null || Math.abs(m4278n.intValue() - num2.intValue()) <= 1) {
                    return c2642uc4;
                }
                return null;
            }
        }
        return null;
    }

    /* renamed from: j */
    public static final String m4274j(String str) {
        if (str != null && !AbstractC7049p.m12354c1(str)) {
            Iterator it = f7716b.iterator();
            while (it.hasNext()) {
                str = ((C7047n) it.next()).m12327g(str, " ");
            }
            String obj = AbstractC7049p.m12333E1(f7715a.m12327g(str, " ")).toString();
            if (!AbstractC7049p.m12354c1(obj)) {
                return obj;
            }
        }
        return null;
    }

    /* renamed from: k */
    public static final String m4275k(String str) {
        if (str != null && !AbstractC7049p.m12354c1(str)) {
            String obj = AbstractC7049p.m12333E1(f7715a.m12327g(f7717c.m12327g(str, " "), " ")).toString();
            if (!AbstractC7049p.m12354c1(obj)) {
                return obj;
            }
        }
        return null;
    }

    /* renamed from: l */
    public static final boolean m4276l(Media media, C2684xc c2684xc) {
        AbstractC5444k.m9028h(media, "media");
        AbstractC5444k.m9028h(c2684xc, "candidate");
        List m2345h0 = AbstractC1148q.m2345h0(media.getTitle().getRomaji(), media.getTitle().getEnglish(), media.getTitle().getNative());
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(m2345h0, 10));
        Iterator it = m2345h0.iterator();
        while (it.hasNext()) {
            arrayList.add(m4270f((String) it.next()));
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            if (((String) obj).length() >= 6) {
                arrayList2.add(obj);
            }
        }
        List m2345h02 = AbstractC1148q.m2345h0(c2684xc.f9610b, c2684xc.f9611c);
        ArrayList arrayList3 = new ArrayList(AbstractC1149r.m2354q0(m2345h02, 10));
        Iterator it2 = m2345h02.iterator();
        while (it2.hasNext()) {
            arrayList3.add(m4270f((String) it2.next()));
        }
        ArrayList arrayList4 = new ArrayList();
        int size2 = arrayList3.size();
        int i9 = 0;
        while (i9 < size2) {
            Object obj2 = arrayList3.get(i9);
            i9++;
            if (((String) obj2).length() >= 6) {
                arrayList4.add(obj2);
            }
        }
        if (!arrayList2.isEmpty() && !arrayList4.isEmpty() && !arrayList2.isEmpty()) {
            int size3 = arrayList2.size();
            int i10 = 0;
            while (i10 < size3) {
                Object obj3 = arrayList2.get(i10);
                i10++;
                String str = (String) obj3;
                if (!arrayList4.isEmpty()) {
                    int size4 = arrayList4.size();
                    int i11 = 0;
                    while (i11 < size4) {
                        Object obj4 = arrayList4.get(i11);
                        i11++;
                        String str2 = (String) obj4;
                        if (AbstractC5444k.m9023c(str, str2) || AbstractC7049p.m12340O0(str, str2, false) || AbstractC7049p.m12340O0(str2, str, false)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: m */
    public static final ArrayList m4277m(List list) {
        String str;
        AbstractC5444k.m9028h(list, "<this>");
        List list2 = list;
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list2, 10));
        int i8 = 0;
        for (Object obj : list2) {
            int i9 = i8 + 1;
            if (i8 < 0) {
                AbstractC1148q.m2353p0();
                throw null;
            }
            C2173Mb c2173Mb = (C2173Mb) obj;
            double d8 = i9;
            String m4318c = c2173Mb.m4318c();
            String str2 = (m4318c == null || AbstractC7049p.m12354c1(m4318c)) ? null : m4318c;
            String m4322g = c2173Mb.m4322g();
            if (m4322g != null) {
                if (AbstractC7049p.m12354c1(m4322g)) {
                    m4322g = null;
                }
                if (m4322g != null) {
                    str = "https://image.tmdb.org/t/p/w500".concat(m4322g);
                    String m4316a = c2173Mb.m4316a();
                    String str3 = (m4316a != null || AbstractC7049p.m12354c1(m4316a)) ? null : m4316a;
                    String m4319d = c2173Mb.m4319d();
                    String str4 = (m4319d != null || AbstractC7049p.m12354c1(m4319d)) ? null : m4319d;
                    Integer m4320e = c2173Mb.m4320e();
                    Integer num = (m4320e != null || m4320e.intValue() <= 0) ? null : m4320e;
                    Double m4323h = c2173Mb.m4323h();
                    arrayList.add(new EpisodeMetadata(d8, str2, str, str3, str4, num, (m4323h != null || m4323h.doubleValue() <= 0.0d) ? null : m4323h));
                    i8 = i9;
                }
            }
            str = null;
            String m4316a2 = c2173Mb.m4316a();
            if (m4316a2 != null) {
            }
            String m4319d2 = c2173Mb.m4319d();
            if (m4319d2 != null) {
            }
            Integer m4320e2 = c2173Mb.m4320e();
            if (m4320e2 != null) {
            }
            Double m4323h2 = c2173Mb.m4323h();
            arrayList.add(new EpisodeMetadata(d8, str2, str, str3, str4, num, (m4323h2 != null || m4323h2.doubleValue() <= 0.0d) ? null : m4323h2));
            i8 = i9;
        }
        return arrayList;
    }

    /* renamed from: n */
    public static final Integer m4278n(String str) {
        if (str != null) {
            return AbstractC7056w.m12394L0(AbstractC7049p.m12332D1(4, str));
        }
        return null;
    }
}
