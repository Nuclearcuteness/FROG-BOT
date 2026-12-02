package p193W4;

import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import p041E6.C0911j;
import p041E6.C0913l;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p050F6.AbstractC1154w;
import p050F6.C1119A;
import p050F6.C1157z;
import p174U3.AbstractC4759u;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7047n;
import p304j$.time.Instant;
import p304j$.time.LocalDate;
import p304j$.time.OffsetDateTime;
import p304j$.time.ZoneId;
import p423w7.AbstractC11841E;
import p423w7.AbstractC11857n;
import p423w7.AbstractC11858o;
import p423w7.C11849f;
import p423w7.C11869z;

/* renamed from: W4.D */
/* loaded from: classes3.dex */
public abstract class AbstractC5256D {

    /* renamed from: a */
    public static final C7047n f21179a = new C7047n("[0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12}");

    /* renamed from: a */
    public static final List m8747a(C11869z c11869z) {
        AbstractC5444k.m9028h(c11869z, "feed");
        ArrayList m8752f = m8752f("data", c11869z);
        ArrayList arrayList = new ArrayList();
        int size = m8752f.size();
        int i8 = 0;
        int i9 = 0;
        while (i9 < size) {
            Object obj = m8752f.get(i9);
            i9++;
            AbstractC1154w.m2361v0(arrayList, m8752f("relationships", (C11869z) obj));
        }
        ArrayList arrayList2 = new ArrayList();
        int size2 = arrayList.size();
        int i10 = 0;
        while (i10 < size2) {
            Object obj2 = arrayList.get(i10);
            i10++;
            if (m8753g("type", (C11869z) obj2).equals("manga")) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList(AbstractC1149r.m2354q0(arrayList2, 10));
        int size3 = arrayList2.size();
        int i11 = 0;
        while (i11 < size3) {
            Object obj3 = arrayList2.get(i11);
            i11++;
            arrayList3.add(m8753g("id", (C11869z) obj3));
        }
        ArrayList arrayList4 = new ArrayList();
        int size4 = arrayList3.size();
        while (i8 < size4) {
            Object obj4 = arrayList3.get(i8);
            i8++;
            if (f21179a.m12325e((String) obj4)) {
                arrayList4.add(obj4);
            }
        }
        return AbstractC1147p.m2326l1(AbstractC1147p.m2295G0(arrayList4), 40);
    }

    /* renamed from: b */
    public static final C11869z m8748b(String str, C11869z c11869z) {
        Object obj = c11869z.get(str);
        C11869z c11869z2 = obj instanceof C11869z ? (C11869z) obj : null;
        return c11869z2 == null ? new C11869z(C1119A.f3913m) : c11869z2;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x027c A[SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList m8749c(C11869z c11869z, LocalDate localDate, Instant instant, Map map) {
        Object obj;
        ArrayList arrayList;
        ZoneId zoneId;
        C5318Y c5318y;
        Object m7903z;
        Object m7903z2;
        String str;
        LocalDate localDate2 = localDate;
        ZoneId systemDefault = ZoneId.systemDefault();
        AbstractC5444k.m9028h(c11869z, "feed");
        AbstractC5444k.m9028h(localDate2, "date");
        AbstractC5444k.m9028h(systemDefault, "zone");
        if (!m8753g("result", c11869z).equals("ok") || !(c11869z.get("data") instanceof C11849f)) {
            throw new IllegalArgumentException("MangaDex feed format changed");
        }
        ArrayList m8752f = m8752f("data", c11869z);
        ArrayList arrayList2 = new ArrayList();
        int size = m8752f.size();
        int i8 = 0;
        while (i8 < size) {
            int i9 = i8 + 1;
            C11869z c11869z2 = (C11869z) m8752f.get(i8);
            String m8753g = m8753g("id", c11869z2);
            String str2 = f21179a.m12325e(m8753g) ? m8753g : null;
            if (str2 != null) {
                C11869z m8748b = m8748b("attributes", c11869z2);
                Iterator it = m8752f("relationships", c11869z2).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    Iterator it2 = it;
                    if (m8753g("type", (C11869z) obj).equals("manga")) {
                        break;
                    }
                    it = it2;
                }
                C11869z c11869z3 = (C11869z) obj;
                if (c11869z3 != null) {
                    C11869z m8748b2 = m8748b("attributes", c11869z3);
                    arrayList = m8752f;
                    if (m8753g("contentRating", m8748b2).equals("safe") && m8753g("translatedLanguage", m8748b).equals("en")) {
                        C11869z m8748b3 = m8748b("title", m8748b2);
                        String m8753g2 = m8753g("en", m8748b3);
                        if (AbstractC7049p.m12354c1(m8753g2)) {
                            m8753g2 = m8753g("ja-ro", m8748b3);
                        }
                        if (AbstractC7049p.m12354c1(m8753g2)) {
                            AbstractC11857n abstractC11857n = (AbstractC11857n) AbstractC1147p.m2300L0(m8748b3.f50184m.values());
                            String m19048e = abstractC11857n != null ? AbstractC11858o.m19048e(AbstractC11858o.m19054k(abstractC11857n)) : null;
                            m8753g2 = m19048e == null ? "" : m19048e;
                        }
                        String str3 = m8753g2;
                        if (!AbstractC7049p.m12354c1(str3)) {
                            try {
                                m7903z = OffsetDateTime.parse(m8753g("publishAt", m8748b)).toInstant();
                            } catch (Throwable th) {
                                m7903z = AbstractC4759u.m7903z(th);
                            }
                            if (m7903z instanceof C0913l) {
                                m7903z = null;
                            }
                            Instant instant2 = (Instant) m7903z;
                            if (instant2 != null) {
                                try {
                                    m7903z2 = OffsetDateTime.parse(m8753g("readableAt", m8748b)).toInstant();
                                } catch (Throwable th2) {
                                    m7903z2 = AbstractC4759u.m7903z(th2);
                                }
                                if (m7903z2 instanceof C0913l) {
                                    m7903z2 = instant2;
                                }
                                Instant instant3 = (Instant) m7903z2;
                                AbstractC5444k.m9025e(instant3);
                                if (instant2.compareTo(instant3) < 0) {
                                    instant2 = instant3;
                                }
                                if (AbstractC5444k.m9023c(instant2.atZone(systemDefault).mo14199c(), localDate2)) {
                                    ArrayList m8752f2 = m8752f("relationships", c11869z2);
                                    ArrayList arrayList3 = new ArrayList();
                                    int size2 = m8752f2.size();
                                    int i10 = 0;
                                    while (i10 < size2) {
                                        Object obj2 = m8752f2.get(i10);
                                        i10++;
                                        ArrayList arrayList4 = m8752f2;
                                        ZoneId zoneId2 = systemDefault;
                                        if (m8753g("type", (C11869z) obj2).equals("scanlation_group")) {
                                            arrayList3.add(obj2);
                                        }
                                        m8752f2 = arrayList4;
                                        systemDefault = zoneId2;
                                    }
                                    zoneId = systemDefault;
                                    ArrayList arrayList5 = new ArrayList(AbstractC1149r.m2354q0(arrayList3, 10));
                                    int size3 = arrayList3.size();
                                    int i11 = 0;
                                    while (i11 < size3) {
                                        Object obj3 = arrayList3.get(i11);
                                        i11++;
                                        arrayList5.add(m8753g("name", m8748b("attributes", (C11869z) obj3)));
                                    }
                                    ArrayList arrayList6 = new ArrayList();
                                    int size4 = arrayList5.size();
                                    int i12 = 0;
                                    while (i12 < size4) {
                                        Object obj4 = arrayList5.get(i12);
                                        i12++;
                                        if (!AbstractC7049p.m12354c1((String) obj4)) {
                                            arrayList6.add(obj4);
                                        }
                                    }
                                    String m2306R0 = AbstractC1147p.m2306R0(arrayList6, ", ", null, null, 0, null, null, 62);
                                    String str4 = (String) map.get(m8753g("id", c11869z3));
                                    String str5 = str4 == null ? "" : str4;
                                    String concat = "https://mangadex.org/chapter/".concat(str2);
                                    String localDate3 = localDate.toString();
                                    AbstractC5444k.m9027g(localDate3, "toString(...)");
                                    String m8753g3 = m8753g("chapter", m8748b);
                                    String str6 = !AbstractC7049p.m12354c1(m8753g3) ? m8753g3 : null;
                                    if (str6 == null || (str = "Chapter ".concat(str6)) == null) {
                                        str = "One-shot";
                                    }
                                    c5318y = new C5318Y(str3, str5, concat, "MangaDex", localDate3, str, instant2.compareTo(instant) > 0, AbstractC5147m.m8443n("Community upload metadata. ", AbstractC7049p.m12354c1(m2306R0) ? "" : AbstractC5147m.m8443n("Scanlation group: ", m2306R0, ". "), "This is the upload time, not the original publication time."), Long.valueOf(instant2.getEpochSecond()), (String) null, Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN);
                                }
                            }
                        }
                        zoneId = systemDefault;
                        c5318y = null;
                    } else {
                        zoneId = systemDefault;
                        c5318y = null;
                    }
                    if (c5318y == null) {
                        arrayList2.add(c5318y);
                    }
                    localDate2 = localDate;
                    i8 = i9;
                    m8752f = arrayList;
                    systemDefault = zoneId;
                }
            }
            zoneId = systemDefault;
            arrayList = m8752f;
            c5318y = null;
            if (c5318y == null) {
            }
            localDate2 = localDate;
            i8 = i9;
            m8752f = arrayList;
            systemDefault = zoneId;
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList7 = new ArrayList();
        int size5 = arrayList2.size();
        int i13 = 0;
        while (i13 < size5) {
            Object obj5 = arrayList2.get(i13);
            i13++;
            if (hashSet.add(((C5318Y) obj5).m8811c())) {
                arrayList7.add(obj5);
            }
        }
        return arrayList7;
    }

    /* renamed from: d */
    public static final Map m8750d(C11869z c11869z) {
        Object obj;
        AbstractC5444k.m9028h(c11869z, "feed");
        ArrayList m8752f = m8752f("data", c11869z);
        ArrayList arrayList = new ArrayList();
        int size = m8752f.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj2 = m8752f.get(i8);
            i8++;
            C11869z c11869z2 = (C11869z) obj2;
            String m8753g = m8753g("id", c11869z2);
            C0911j c0911j = null;
            if (!f21179a.m12325e(m8753g)) {
                m8753g = null;
            }
            if (m8753g != null) {
                ArrayList m8752f2 = m8752f("relationships", c11869z2);
                int size2 = m8752f2.size();
                int i9 = 0;
                while (true) {
                    if (i9 >= size2) {
                        obj = null;
                        break;
                    }
                    obj = m8752f2.get(i9);
                    i9++;
                    if (m8753g("type", (C11869z) obj).equals("cover_art")) {
                        break;
                    }
                }
                C11869z c11869z3 = (C11869z) obj;
                String m8753g2 = c11869z3 != null ? m8753g("fileName", m8748b("attributes", c11869z3)) : null;
                if (m8753g2 == null) {
                    m8753g2 = "";
                }
                Pattern compile = Pattern.compile("[a-zA-Z0-9_.-]+\\.(jpg|png|jpeg|webp)");
                AbstractC5444k.m9027g(compile, "compile(...)");
                if (compile.matcher(m8753g2).matches()) {
                    c0911j = new C0911j(m8753g, AbstractC5147m.m8445p("https://uploads.mangadex.org/covers/", m8753g, "/", m8753g2, ".256.jpg"));
                }
            }
            if (c0911j != null) {
                arrayList.add(c0911j);
            }
        }
        return AbstractC1125G.m2232k0(arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x013e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x013b  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ArrayList m8751e(C11869z c11869z, LocalDate localDate) {
        String str;
        C5318Y c5318y;
        AbstractC5444k.m9028h(c11869z, "feed");
        AbstractC5444k.m9028h(localDate, "date");
        if (!(c11869z.get("results") instanceof C11849f)) {
            throw new IllegalArgumentException("MangaUpdates feed format changed");
        }
        ArrayList m8752f = m8752f("results", c11869z);
        ArrayList arrayList = new ArrayList();
        int size = m8752f.size();
        boolean z8 = false;
        int i8 = 0;
        while (i8 < size) {
            Object obj = m8752f.get(i8);
            i8++;
            C11869z c11869z2 = (C11869z) obj;
            C11869z m8748b = m8748b("record", c11869z2);
            if (m8753g("release_date", m8748b).equals(localDate.toString())) {
                C11869z m8748b2 = m8748b("series", m8748b("metadata", c11869z2));
                String m8753g = m8753g("url", m8748b2);
                String str2 = AbstractC7056w.m12391I0(m8753g, "https://www.mangaupdates.com/series/", z8) ? m8753g : null;
                if (str2 != null) {
                    String m8753g2 = m8753g("title", m8748b);
                    if (AbstractC7049p.m12354c1(m8753g2)) {
                        m8753g2 = m8753g("title", m8748b2);
                    }
                    String str3 = m8753g2;
                    if (!AbstractC7049p.m12354c1(str3)) {
                        ArrayList m8752f2 = m8752f("groups", m8748b);
                        ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(m8752f2, 10));
                        int size2 = m8752f2.size();
                        int i9 = 0;
                        while (i9 < size2) {
                            Object obj2 = m8752f2.get(i9);
                            i9++;
                            arrayList2.add(m8753g("name", (C11869z) obj2));
                        }
                        ArrayList arrayList3 = new ArrayList();
                        int size3 = arrayList2.size();
                        int i10 = 0;
                        while (i10 < size3) {
                            Object obj3 = arrayList2.get(i10);
                            i10++;
                            if (!AbstractC7049p.m12354c1((String) obj3)) {
                                arrayList3.add(obj3);
                            }
                        }
                        String m2306R0 = AbstractC1147p.m2306R0(arrayList3, ", ", null, null, 0, null, null, 62);
                        String localDate2 = localDate.toString();
                        AbstractC5444k.m9027g(localDate2, "toString(...)");
                        String m8753g3 = m8753g("chapter", m8748b);
                        if (AbstractC7049p.m12354c1(m8753g3)) {
                            m8753g3 = null;
                        }
                        if (m8753g3 == null || (str = "Chapter ".concat(m8753g3)) == null) {
                            str = "Chapter release";
                        }
                        c5318y = new C5318Y(str3, "", str2, "MangaUpdates", localDate2, str, false, AbstractC5147m.m8443n("Community-reported release date, not the date it was added to the tracker. ", !AbstractC7049p.m12354c1(m2306R0) ? AbstractC5147m.m8443n("Scanlation group: ", m2306R0, ". ") : "", "No exact release time is provided."), (Long) null, m8753g("title", m8748b2), 256);
                        if (c5318y == null) {
                            arrayList.add(c5318y);
                        }
                        z8 = false;
                    }
                }
            }
            c5318y = null;
            if (c5318y == null) {
            }
            z8 = false;
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList4 = new ArrayList();
        int size4 = arrayList.size();
        int i11 = 0;
        while (i11 < size4) {
            Object obj4 = arrayList.get(i11);
            i11++;
            if (hashSet.add(((C5318Y) obj4).m8811c())) {
                arrayList4.add(obj4);
            }
        }
        return arrayList4;
    }

    /* renamed from: f */
    public static final ArrayList m8752f(String str, C11869z c11869z) {
        Object obj = c11869z.get(str);
        Iterable<AbstractC11857n> iterable = obj instanceof C11849f ? (C11849f) obj : null;
        if (iterable == null) {
            iterable = C1157z.f3959m;
        }
        ArrayList arrayList = new ArrayList();
        for (AbstractC11857n abstractC11857n : iterable) {
            C11869z c11869z2 = abstractC11857n instanceof C11869z ? (C11869z) abstractC11857n : null;
            if (c11869z2 != null) {
                arrayList.add(c11869z2);
            }
        }
        return arrayList;
    }

    /* renamed from: g */
    public static final String m8753g(String str, C11869z c11869z) {
        Object obj = c11869z.get(str);
        AbstractC11841E abstractC11841E = obj instanceof AbstractC11841E ? (AbstractC11841E) obj : null;
        String m19048e = abstractC11841E != null ? AbstractC11858o.m19048e(abstractC11841E) : null;
        return m19048e == null ? "" : m19048e;
    }
}
