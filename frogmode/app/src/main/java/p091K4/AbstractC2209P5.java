package p091K4;

import com.anilili.data.model.CoverImage;
import com.anilili.data.model.FuzzyDate;
import com.anilili.data.model.Media;
import com.anilili.data.model.MediaRelationConnection;
import com.anilili.data.model.MediaTitle;
import com.anilili.data.model.NextAiringEpisode;
import com.anilili.data.model.StudioConnection;
import com.anilili.data.model.StudioNode;
import com.anilili.data.model.Trailer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import p005A4.AbstractC0165m;
import p013B4.C0340b;
import p041E6.C0911j;
import p050F6.AbstractC1124F;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.C1157z;
import p070I0.C1554K;
import p085J7.AbstractC1957d;
import p129P.AbstractC3487a;
import p174U3.AbstractC4759u;
import p188W.AbstractC5147m;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p241b7.C6434f;
import p259d7.AbstractC6904o;
import p259d7.C6900k;
import p259d7.C6907r;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7047n;
import p333m0.AbstractC10108l;
import p395t2.AbstractC10980c;
import p423w7.AbstractC11857n;
import p423w7.C11849f;
import p423w7.C11862s;
import p423w7.C11869z;

/* renamed from: K4.P5 */
/* loaded from: classes3.dex */
public abstract class AbstractC2209P5 {

    /* renamed from: a */
    public static final C7047n f8035a = new C7047n("-(\\d{1,2})$");

    /* renamed from: b */
    public static final C7047n f8036b = new C7047n("\\s+\\d{1,2}$");

    /* renamed from: a */
    public static final List m4359a(Media media) {
        AbstractC5444k.m9028h(media, "media");
        ArrayList m2276j0 = AbstractC1145n.m2276j0(new String[]{media.getTitle().getRomaji(), media.getTitle().getEnglish(), media.getTitle().getNative(), media.getTitle().getUserPreferred()});
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(m2276j0, 10));
        int size = m2276j0.size();
        int i8 = 0;
        int i9 = 0;
        while (i9 < size) {
            Object obj = m2276j0.get(i9);
            i9++;
            AbstractC0165m.m382E((String) obj, arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        int size2 = arrayList.size();
        while (i8 < size2) {
            Object obj2 = arrayList.get(i8);
            i8++;
            if (((String) obj2).length() > 0) {
                arrayList2.add(obj2);
            }
        }
        return AbstractC1147p.m2295G0(arrayList2);
    }

    /* renamed from: b */
    public static final List m4360b(String str) {
        if (str.length() < 2) {
            return AbstractC4759u.m7871M(str);
        }
        C6434f m6345m0 = AbstractC3487a.m6345m0(0, str.length() - 1);
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(m6345m0, 10));
        Iterator it = m6345m0.iterator();
        while (it.hasNext()) {
            int mo2221a = ((AbstractC1124F) it).mo2221a();
            String substring = str.substring(mo2221a, mo2221a + 2);
            AbstractC5444k.m9027g(substring, "substring(...)");
            arrayList.add(substring);
        }
        return arrayList;
    }

    /* renamed from: c */
    public static final double m4361c(String str, String str2) {
        String m4368j = m4368j(str2);
        if (AbstractC7049p.m12354c1(m4368j)) {
            return 0.0d;
        }
        if (m4368j.equals(str)) {
            return 1.0d;
        }
        if (AbstractC7056w.m12391I0(m4368j, str, false)) {
            return 0.95d;
        }
        if (AbstractC7049p.m12340O0(m4368j, str, false)) {
            return 0.9d;
        }
        double m4372n = m4372n(str, m4368j);
        Double valueOf = Double.valueOf(m4372n);
        if (m4372n < 0.7d) {
            valueOf = null;
        }
        if (valueOf != null) {
            return valueOf.doubleValue();
        }
        return 0.0d;
    }

    /* renamed from: d */
    public static final List m4362d(C2370b6 c2370b6) {
        AbstractC5444k.m9028h(c2370b6, "video");
        String str = c2370b6.f8542b;
        List m2345h0 = AbstractC1148q.m2345h0(str, m4363e(str), c2370b6.f8544d);
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(m2345h0, 10));
        Iterator it = m2345h0.iterator();
        while (it.hasNext()) {
            arrayList.add(AbstractC7049p.m12333E1((String) it.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return AbstractC1147p.m2295G0(arrayList2);
    }

    /* renamed from: e */
    public static final String m4363e(String str) {
        return AbstractC7049p.m12333E1(f8036b.m12327g(AbstractC10980c.m17932n(str, "value", str), "")).toString();
    }

    /* renamed from: f */
    public static final int m4364f(int i8) {
        return -i8;
    }

    /* renamed from: g */
    public static final boolean m4365g(int i8) {
        return i8 < 0;
    }

    /* renamed from: h */
    public static final boolean m4366h(int i8) {
        return i8 < 0 && !AbstractC1957d.m4043D(i8);
    }

    /* renamed from: i */
    public static C2329Y5 m4367i(List list, Media media) {
        AbstractC5444k.m9028h(list, "catalogue");
        List m4359a = m4359a(media);
        C2329Y5 c2329y5 = null;
        if (!m4359a.isEmpty() && !list.isEmpty()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : list) {
                String m4501c = ((C2370b6) obj).m4501c();
                Object obj2 = linkedHashMap.get(m4501c);
                if (obj2 == null) {
                    obj2 = AbstractC5147m.m8453x(m4501c, linkedHashMap);
                }
                ((List) obj2).add(obj);
            }
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                String str = (String) entry.getKey();
                List list2 = (List) entry.getValue();
                Iterator it = list2.iterator();
                double d8 = 0.0d;
                while (it.hasNext()) {
                    for (String str2 : m4362d((C2370b6) it.next())) {
                        Iterator it2 = m4359a.iterator();
                        while (it2.hasNext()) {
                            double m4372n = m4372n((String) it2.next(), str2);
                            if (m4372n > d8) {
                                d8 = m4372n;
                            }
                        }
                    }
                }
                if (d8 >= 0.85d) {
                    if (d8 > (c2329y5 != null ? c2329y5.f8408c : 0.0d)) {
                        c2329y5 = new C2329Y5(str, AbstractC1147p.m2324j1(list2, new C2133K(19)), d8);
                    }
                }
            }
        }
        return c2329y5;
    }

    /* renamed from: j */
    public static final String m4368j(String str) {
        AbstractC5444k.m9028h(str, "value");
        String lowerCase = str.toLowerCase(Locale.ROOT);
        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
        ArrayList arrayList = new ArrayList(lowerCase.length());
        int i8 = 0;
        while (true) {
            char c6 = ' ';
            if (i8 >= lowerCase.length()) {
                break;
            }
            char charAt = lowerCase.charAt(i8);
            if (Character.isLetterOrDigit(charAt) || AbstractC3487a.m6315U(charAt)) {
                c6 = charAt;
            }
            arrayList.add(Character.valueOf(c6));
            i8++;
        }
        List m12369r1 = AbstractC7049p.m12369r1(AbstractC1147p.m2306R0(arrayList, "", null, null, 0, null, null, 62), new char[]{' '}, 0, 6);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : m12369r1) {
            if (!AbstractC7049p.m12354c1((String) obj)) {
                arrayList2.add(obj);
            }
        }
        return AbstractC1147p.m2306R0(arrayList2, " ", null, null, 0, null, null, 62);
    }

    /* renamed from: k */
    public static final List m4369k(String str, C11862s c11862s) {
        C11849f c11849f;
        AbstractC11857n m19040d = c11862s.m19040d(str);
        if (m19040d instanceof C11849f) {
            c11849f = (C11849f) m19040d;
        } else {
            if (!(m19040d instanceof C11869z)) {
                throw new IllegalStateException("hanime catalogue was neither an array nor an object");
            }
            Object obj = ((C11869z) m19040d).get("data");
            c11849f = obj instanceof C11849f ? (C11849f) obj : null;
            if (c11849f == null) {
                throw new IllegalStateException("hanime catalogue object carried no data array");
            }
        }
        return (List) c11862s.m19037a(AbstractC10108l.m16108K(C2370b6.Companion.serializer()), c11849f);
    }

    /* renamed from: l */
    public static List m4370l(String str, List list) {
        String str2;
        Media media;
        int intValue;
        Double valueOf;
        Double valueOf2;
        AbstractC5444k.m9028h(str, "query");
        AbstractC5444k.m9028h(list, "catalogue");
        String m4368j = m4368j(str);
        if (AbstractC7049p.m12354c1(m4368j)) {
            return C1157z.f3959m;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            String m4501c = ((C2370b6) obj).m4501c();
            Object obj2 = linkedHashMap.get(m4501c);
            if (obj2 == null) {
                obj2 = AbstractC5147m.m8453x(m4501c, linkedHashMap);
            }
            ((List) obj2).add(obj);
        }
        Collection values = linkedHashMap.values();
        ArrayList arrayList = new ArrayList();
        Iterator it = values.iterator();
        while (true) {
            if (!it.hasNext()) {
                List m2326l1 = AbstractC1147p.m2326l1(AbstractC1147p.m2324j1(arrayList, new C1554K(10, new C2133K(20))), 30);
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = m2326l1.iterator();
                while (it2.hasNext()) {
                    List list2 = (List) ((C0911j) it2.next()).f3268m;
                    AbstractC5444k.m9028h(list2, "episodes");
                    List m2324j1 = AbstractC1147p.m2324j1(list2, new C2133K(18));
                    C2370b6 c2370b6 = (C2370b6) AbstractC1147p.m2301M0(m2324j1);
                    if (c2370b6 == null) {
                        media = null;
                    } else {
                        String str3 = c2370b6.f8542b;
                        String m4363e = m4363e(str3);
                        String str4 = AbstractC7049p.m12354c1(m4363e) ? str3 : m4363e;
                        int i8 = -c2370b6.f8541a;
                        MediaTitle mediaTitle = new MediaTitle(str4, str4, (String) null, str4, 4, (AbstractC5439f) null);
                        String str5 = c2370b6.f8547g;
                        CoverImage coverImage = new CoverImage(str5, str5, (String) null, 4, (AbstractC5439f) null);
                        List list3 = m2324j1;
                        Iterator it3 = list3.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                str2 = null;
                                break;
                            }
                            String str6 = ((C2370b6) it3.next()).f8546f;
                            if (AbstractC7049p.m12354c1(str6)) {
                                str6 = null;
                            }
                            if (str6 != null) {
                                str2 = str6;
                                break;
                            }
                        }
                        int size = m2324j1.size();
                        String str7 = c2370b6.f8548h;
                        AbstractC5444k.m9028h(str7, "releasedAt");
                        Integer m12394L0 = AbstractC7056w.m12394L0(AbstractC7049p.m12332D1(4, str7));
                        Integer num = (m12394L0 == null || 1900 > (intValue = m12394L0.intValue()) || intValue >= 3000) ? null : m12394L0;
                        List m7871M = AbstractC4759u.m7871M("Hentai");
                        List m12199B0 = AbstractC6904o.m12199B0(AbstractC6904o.m12210w0(AbstractC6904o.m12204q0(AbstractC6904o.m12205r0(AbstractC6904o.m12210w0(new C6900k(AbstractC1147p.m2292D0(list3), C2167M5.f7888t, C6907r.f27714u), C2181N5.f7946u), C2195O5.f7998u), new C0340b(22)), new C2394d2(15)));
                        String str8 = c2370b6.f8545e;
                        String str9 = !AbstractC7049p.m12354c1(str8) ? str8 : null;
                        media = new Media(i8, (Integer) null, mediaTitle, str2, coverImage, (String) null, (String) null, (String) null, num, Integer.valueOf(size), (Integer) null, (String) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, true, (String) null, m7871M, m12199B0, new StudioConnection(AbstractC1148q.m2347j0(str9 != null ? new StudioNode(0, str9, false, 5, (AbstractC5439f) null) : null)), (NextAiringEpisode) null, (FuzzyDate) null, (FuzzyDate) null, (Trailer) null, (MediaRelationConnection) null, (List) null, 132316386, (AbstractC5439f) null);
                    }
                    if (media != null) {
                        arrayList2.add(media);
                    }
                }
                return arrayList2;
            }
            List list4 = (List) it.next();
            Iterator it4 = list4.iterator();
            if (!it4.hasNext()) {
                throw new NoSuchElementException();
            }
            Iterator it5 = m4362d((C2370b6) it4.next()).iterator();
            if (it5.hasNext()) {
                double m4361c = m4361c(m4368j, (String) it5.next());
                while (it5.hasNext()) {
                    m4361c = Math.max(m4361c, m4361c(m4368j, (String) it5.next()));
                }
                valueOf = Double.valueOf(m4361c);
            } else {
                valueOf = null;
            }
            double doubleValue = valueOf != null ? valueOf.doubleValue() : 0.0d;
            while (it4.hasNext()) {
                Iterator it6 = m4362d((C2370b6) it4.next()).iterator();
                if (it6.hasNext()) {
                    double m4361c2 = m4361c(m4368j, (String) it6.next());
                    while (it6.hasNext()) {
                        m4361c2 = Math.max(m4361c2, m4361c(m4368j, (String) it6.next()));
                    }
                    valueOf2 = Double.valueOf(m4361c2);
                } else {
                    valueOf2 = null;
                }
                doubleValue = Math.max(doubleValue, valueOf2 != null ? valueOf2.doubleValue() : 0.0d);
            }
            C0911j c0911j = doubleValue > 0.0d ? new C0911j(list4, Double.valueOf(doubleValue)) : null;
            if (c0911j != null) {
                arrayList.add(c0911j);
            }
        }
    }

    /* renamed from: m */
    public static final List m4371m(ArrayList arrayList) {
        return AbstractC1147p.m2324j1(arrayList, new C2133K(21));
    }

    /* renamed from: n */
    public static final double m4372n(String str, String str2) {
        AbstractC5444k.m9028h(str, "left");
        AbstractC5444k.m9028h(str2, "right");
        String m4368j = m4368j(str);
        String m4368j2 = m4368j(str2);
        if (m4368j.length() == 0 || m4368j2.length() == 0) {
            return 0.0d;
        }
        if (AbstractC5444k.m9023c(m4368j, m4368j2)) {
            return 1.0d;
        }
        List<String> m4360b = m4360b(m4368j);
        List m4360b2 = m4360b(m4368j2);
        if (m4360b.isEmpty() || m4360b2.isEmpty()) {
            return 0.0d;
        }
        HashMap hashMap = new HashMap(m4360b2.size());
        Iterator it = m4360b2.iterator();
        while (true) {
            int i8 = 0;
            if (!it.hasNext()) {
                break;
            }
            String str3 = (String) it.next();
            Integer num = (Integer) hashMap.get(str3);
            if (num != null) {
                i8 = num.intValue();
            }
            hashMap.put(str3, Integer.valueOf(i8 + 1));
        }
        int i9 = 0;
        for (String str4 : m4360b) {
            Integer num2 = (Integer) hashMap.get(str4);
            int intValue = num2 != null ? num2.intValue() : 0;
            if (intValue > 0) {
                hashMap.put(str4, Integer.valueOf(intValue - 1));
                i9++;
            }
        }
        return (i9 * 2.0d) / (m4360b2.size() + m4360b.size());
    }
}
