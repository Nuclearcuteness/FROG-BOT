package p091K4;

import com.anilili.data.model.FuzzyDate;
import com.anilili.data.model.Media;
import com.anilili.data.model.MediaRelationEdge;
import java.io.Serializable;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlinx.serialization.KSerializer;
import p008B.AbstractC0203L;
import p013B4.C0340b;
import p013B4.C0358t;
import p041E6.C0911j;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.AbstractC1154w;
import p050F6.C1157z;
import p070I0.C1554K;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7047n;
import p304j$.util.Map;
import p349o.AbstractC10303E;
import p423w7.AbstractC11857n;
import p423w7.C11862s;
import p423w7.C11869z;
import p449z7.AbstractC12477K;
import p449z7.C12470D;
import p449z7.C12472F;
import p449z7.C12476J;

/* renamed from: K4.Fb */
/* loaded from: classes.dex */
public final class C2075Fb {

    /* renamed from: d */
    public static final List f7545d = AbstractC1148q.m2345h0(6, 1, 7);

    /* renamed from: e */
    public static final Set f7546e = AbstractC1130L.m2244W("MOVIE", "OVA", "ONA", "SPECIAL");

    /* renamed from: a */
    public final C12470D f7547a;

    /* renamed from: b */
    public final C11862s f7548b;

    /* renamed from: c */
    public final C0358t f7549c;

    public C2075Fb(C12470D c12470d, C11862s c11862s, C0358t c0358t) {
        this.f7547a = c12470d;
        this.f7548b = c11862s;
        this.f7549c = c0358t;
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x0140, code lost:
    
        if (r1 == r3) goto L47;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x01c3 A[LOOP:1: B:31:0x01bd->B:33:0x01c3, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002e  */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.util.List] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Serializable m4239a(C2075Fb c2075Fb, Media media, C2516lc c2516lc, AbstractC3097c abstractC3097c) {
        C2033Cb c2033Cb;
        int i8;
        Media media2;
        C2684xc c2684xc;
        C1157z m4603a;
        Iterator it;
        c2075Fb.getClass();
        if (abstractC3097c instanceof C2033Cb) {
            c2033Cb = (C2033Cb) abstractC3097c;
            int i9 = c2033Cb.f7370s;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c2033Cb.f7370s = i9 - Integer.MIN_VALUE;
                Object obj = c2033Cb.f7368q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c2033Cb.f7370s;
                C1157z c1157z = C1157z.f3959m;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    c2033Cb.f7367p = media;
                    c2033Cb.f7370s = 1;
                    Object m4244f = c2075Fb.m4244f(media, c2516lc);
                    if (m4244f != enumC2975a) {
                        media2 = media;
                        obj = m4244f;
                    }
                    return enumC2975a;
                }
                if (i8 != 1) {
                    if (i8 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    C2460hc c2460hc = (C2460hc) obj;
                    if (c2460hc == null) {
                        return c1157z;
                    }
                    String m514o = AbstractC0203L.m513n("/movie/", c2460hc.m4671b(), "/images");
                    C2418ec c2418ec = (C2418ec) c2075Fb.m4241c(AbstractC5147m.m8442m(m514o, "?include_image_language=null,en,ja"), C2418ec.Companion.serializer());
                    m4603a = c2418ec != null ? c2418ec.m4603a() : null;
                    if (m4603a != null) {
                        c1157z = m4603a;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : c1157z) {
                        if (!AbstractC7049p.m12354c1(((C2376bc) obj2).m4505a())) {
                            arrayList.add(obj2);
                        }
                    }
                    List m2326l1 = AbstractC1147p.m2326l1(AbstractC1147p.m2324j1(arrayList, new C1554K(18, new C2228Qa(4))), 12);
                    ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(m2326l1, 10));
                    it = m2326l1.iterator();
                    while (it.hasNext()) {
                        arrayList2.add("https://image.tmdb.org/t/p/w1280" + ((C2376bc) it.next()).m4505a());
                    }
                    return arrayList2;
                }
                Media media3 = c2033Cb.f7367p;
                AbstractC4759u.m7881Y(obj);
                media2 = media3;
                c2684xc = (C2684xc) obj;
                if (c2684xc != null || (m514o = AbstractC0203L.m514o(new StringBuilder("/tv/"), c2684xc.f9609a, "/images")) == null) {
                    c2033Cb.f7367p = null;
                    c2033Cb.f7370s = 2;
                    if (AbstractC1147p.m2294F0(f7546e, media2.getFormat())) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        Iterator it2 = AbstractC2131Jb.m4267c(media2).iterator();
                        while (it2.hasNext()) {
                            C2502kc c2502kc = (C2502kc) c2075Fb.m4241c(AbstractC5147m.m8427F("/search/movie?query=", URLEncoder.encode((String) it2.next(), "UTF-8")), C2502kc.Companion.serializer());
                            List<C2460hc> m4736a = c2502kc != null ? c2502kc.m4736a() : null;
                            if (m4736a == null) {
                                m4736a = c1157z;
                            }
                            for (C2460hc c2460hc2 : m4736a) {
                                Map.EL.putIfAbsent(linkedHashMap, new Integer(c2460hc2.m4671b()), c2460hc2);
                            }
                        }
                        Integer episodes = media2.getEpisodes();
                        Media copy$default = Media.copy$default(media2, 0, null, null, null, null, null, null, null, null, new Integer(episodes != null ? episodes.intValue() : 1), null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, 134217215, null);
                        Collection values = linkedHashMap.values();
                        AbstractC5444k.m9027g(values, "<get-values>(...)");
                        List m4272h = AbstractC2131Jb.m4272h(AbstractC1147p.m2332r1(values), copy$default);
                        obj = m4272h != null ? (C2460hc) AbstractC1147p.m2301M0(m4272h) : null;
                    }
                }
                C2418ec c2418ec2 = (C2418ec) c2075Fb.m4241c(AbstractC5147m.m8442m(m514o, "?include_image_language=null,en,ja"), C2418ec.Companion.serializer());
                if (c2418ec2 != null) {
                }
                if (m4603a != null) {
                }
                ArrayList arrayList3 = new ArrayList();
                while (r1.hasNext()) {
                }
                List m2326l12 = AbstractC1147p.m2326l1(AbstractC1147p.m2324j1(arrayList3, new C1554K(18, new C2228Qa(4))), 12);
                ArrayList arrayList22 = new ArrayList(AbstractC1149r.m2354q0(m2326l12, 10));
                it = m2326l12.iterator();
                while (it.hasNext()) {
                }
                return arrayList22;
            }
        }
        c2033Cb = new C2033Cb(c2075Fb, abstractC3097c);
        Object obj3 = c2033Cb.f7368q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c2033Cb.f7370s;
        C1157z c1157z2 = C1157z.f3959m;
        if (i8 != 0) {
        }
        c2684xc = (C2684xc) obj3;
        if (c2684xc != null) {
        }
        c2033Cb.f7367p = null;
        c2033Cb.f7370s = 2;
        if (AbstractC1147p.m2294F0(f7546e, media2.getFormat())) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:317:0x0159, code lost:
    
        if (r5 != r6.intValue()) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:319:0x0090, code lost:
    
        if (r3 == r5) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x066d, code lost:
    
        if (java.lang.Math.abs(r5.intValue() - r6.intValue()) > 1) goto L261;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x00bb, code lost:
    
        if (r1 == r5) goto L27;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0222 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x06f3  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x06fa A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x06fb  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x06f5  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x05ee  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0613  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0036  */
    /* JADX WARN: Type inference failed for: r35v0, types: [K4.Fb] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14, types: [java.lang.Object] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m4240b(C2075Fb c2075Fb, Media media, C2516lc c2516lc, AbstractC3097c abstractC3097c) {
        C2047Db c2047Db;
        int i8;
        Media media2;
        Object m4244f;
        C2684xc c2684xc;
        C1157z c1157z;
        String str;
        Media media3;
        C2047Db c2047Db2;
        EnumC2975a enumC2975a;
        List m2324j1;
        String str2;
        C2684xc c2684xc2;
        String str3;
        String str4;
        EnumC2975a enumC2975a2;
        Object obj;
        Integer num;
        Integer num2;
        C2684xc c2684xc3;
        Media media4;
        String m4266b;
        C2335Yb c2335Yb;
        C2335Yb c2335Yb2;
        Iterator it;
        Iterator it2;
        String str5;
        List list;
        Iterator it3;
        List m2340z1;
        Iterator it4;
        String str6;
        String str7;
        List list2;
        Media media5;
        Collection collection;
        C2173Mb c2173Mb;
        C2642uc c2642uc;
        Object obj2;
        Object obj3;
        C2684xc c2684xc4;
        List list3;
        if (abstractC3097c instanceof C2047Db) {
            c2047Db = (C2047Db) abstractC3097c;
            int i9 = c2047Db.f7423v;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c2047Db.f7423v = i9 - Integer.MIN_VALUE;
                Object obj4 = c2047Db.f7421t;
                EnumC2975a enumC2975a3 = EnumC2975a.f10724m;
                i8 = c2047Db.f7423v;
                C1157z c1157z2 = C1157z.f3959m;
                String str8 = " season=";
                String str9 = "/tv/";
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj4);
                    media2 = media;
                    c2047Db.f7417p = media2;
                    c2047Db.f7423v = 1;
                    m4244f = c2075Fb.m4244f(media, c2516lc);
                } else if (i8 == 1) {
                    Media media6 = c2047Db.f7417p;
                    AbstractC4759u.m7881Y(obj4);
                    m4244f = obj4;
                    media2 = media6;
                } else if (i8 == 2) {
                    media5 = c2047Db.f7417p;
                    AbstractC4759u.m7881Y(obj4);
                    collection = (Collection) obj4;
                    if (collection.isEmpty()) {
                        return collection;
                    }
                    c2047Db.f7417p = null;
                    c2047Db.f7423v = 3;
                    obj4 = c2075Fb.m4242d(media5);
                } else {
                    if (i8 == 3) {
                        AbstractC4759u.m7881Y(obj4);
                        return (List) obj4;
                    }
                    if (i8 != 4) {
                        if (i8 != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c2684xc4 = c2047Db.f7418q;
                        Media media7 = c2047Db.f7417p;
                        AbstractC4759u.m7881Y(obj4);
                        media4 = media7;
                        c1157z = c1157z2;
                        obj3 = obj4;
                        obj2 = null;
                        list3 = (List) (((List) obj3).isEmpty() ? obj3 : obj2);
                        if (list3 == null) {
                            return list3;
                        }
                        C3057n0.f11008a.m5415e("TMDB no season matched anilist=" + media4.getId() + " tmdb=" + c2684xc4.f9609a);
                        return c1157z;
                    }
                    num2 = c2047Db.f7420s;
                    num = c2047Db.f7419r;
                    c2684xc3 = c2047Db.f7418q;
                    media4 = c2047Db.f7417p;
                    AbstractC4759u.m7881Y(obj4);
                    c1157z = c1157z2;
                    str4 = " season=";
                    str = "seasons";
                    enumC2975a2 = enumC2975a3;
                    c2173Mb = (C2173Mb) obj4;
                    if (c2173Mb == null) {
                        C3057n0 c3057n0 = C3057n0.f11008a;
                        int id = media4.getId();
                        int i10 = c2684xc3.f9609a;
                        String m4316a = c2173Mb.m4316a();
                        StringBuilder m517r = AbstractC0203L.m517r(id, i10, "TMDB matched anilist=", " tmdb=", " special=");
                        m517r.append(m4316a);
                        c3057n0.m5415e(m517r.toString());
                        return AbstractC2131Jb.m4277m(AbstractC4759u.m7871M(c2173Mb));
                    }
                    List list4 = c2684xc3.f9613e;
                    C7047n c7047n = AbstractC2131Jb.f7715a;
                    AbstractC5444k.m9028h(list4, str);
                    if (num != null) {
                        ArrayList arrayList = new ArrayList();
                        Iterator it5 = list4.iterator();
                        while (it5.hasNext()) {
                            Object next = it5.next();
                            C2642uc c2642uc2 = (C2642uc) next;
                            Iterator it6 = it5;
                            if (c2642uc2.f9476a > 0) {
                                if (c2642uc2.f9477b == num.intValue()) {
                                    arrayList.add(next);
                                }
                            }
                            it5 = it6;
                        }
                        c2642uc = (C2642uc) AbstractC1147p.m2322h1(arrayList);
                        if (c2642uc != null) {
                            if (num2 != null) {
                                Integer m4278n = AbstractC2131Jb.m4278n(c2642uc.f9478c);
                                if (m4278n != null) {
                                }
                            }
                        }
                    }
                    c2642uc = null;
                    if (c2642uc != null) {
                        StringBuilder sb = new StringBuilder(str9);
                        int i11 = c2684xc3.f9609a;
                        sb.append(i11);
                        sb.append("/season/");
                        int i12 = c2642uc.f9476a;
                        sb.append(i12);
                        C2600rc c2600rc = (C2600rc) c2075Fb.m4241c(sb.toString(), C2600rc.Companion.serializer());
                        List m4848a = c2600rc != null ? c2600rc.m4848a() : null;
                        if (m4848a == null) {
                            m4848a = c1157z;
                        }
                        if (!m4848a.isEmpty()) {
                            C3057n0 c3057n02 = C3057n0.f11008a;
                            int id2 = media4.getId();
                            int size = m4848a.size();
                            StringBuilder m517r2 = AbstractC0203L.m517r(id2, i11, "TMDB matched anilist=", " tmdb=", str4);
                            m517r2.append(i12);
                            m517r2.append(" episodes=");
                            m517r2.append(size);
                            m517r2.append(" (year mismatch)");
                            c3057n02.m5415e(m517r2.toString());
                            return AbstractC2131Jb.m4277m(m4848a);
                        }
                    }
                    c2047Db.f7417p = media4;
                    c2047Db.f7418q = c2684xc3;
                    obj2 = null;
                    c2047Db.f7419r = null;
                    c2047Db.f7420s = null;
                    c2047Db.f7423v = 5;
                    Object m4242d = c2075Fb.m4242d(media4);
                    if (m4242d == enumC2975a2) {
                        return enumC2975a2;
                    }
                    obj3 = m4242d;
                    c2684xc4 = c2684xc3;
                    list3 = (List) (((List) obj3).isEmpty() ? obj3 : obj2);
                    if (list3 == null) {
                    }
                }
                c2684xc = (C2684xc) m4244f;
                if (c2684xc != null) {
                    c2047Db.f7417p = media2;
                    c2047Db.f7423v = 2;
                    Serializable m4243e = c2075Fb.m4243e(media2, c2047Db);
                    if (m4243e != enumC2975a3) {
                        media5 = media2;
                        obj4 = m4243e;
                        collection = (Collection) obj4;
                        if (collection.isEmpty()) {
                        }
                    }
                    return enumC2975a3;
                }
                Integer episodes = media2.getEpisodes();
                Integer seasonYear = media2.getSeasonYear();
                if (seasonYear == null) {
                    FuzzyDate startDate = media2.getStartDate();
                    seasonYear = startDate != null ? startDate.getYear() : null;
                }
                String m4266b2 = AbstractC2131Jb.m4266b(media2.getStartDate());
                c1157z = c1157z2;
                List list5 = c2684xc.f9613e;
                AbstractC5444k.m9028h(list5, "seasons");
                str = "seasons";
                if (episodes == null) {
                    media3 = media2;
                    c2047Db2 = c2047Db;
                    enumC2975a = enumC2975a3;
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj5 : list5) {
                        EnumC2975a enumC2975a4 = enumC2975a3;
                        Media media8 = media2;
                        C2642uc c2642uc3 = (C2642uc) obj5;
                        C2047Db c2047Db3 = c2047Db;
                        if (c2642uc3.f9476a > 0 && c2642uc3.f9477b > 0) {
                            arrayList2.add(obj5);
                        }
                        media2 = media8;
                        enumC2975a3 = enumC2975a4;
                        c2047Db = c2047Db3;
                    }
                    media3 = media2;
                    c2047Db2 = c2047Db;
                    enumC2975a = enumC2975a3;
                    m2324j1 = AbstractC1147p.m2324j1(arrayList2, new C2228Qa(7));
                    if (m2324j1.size() >= 2) {
                        Iterator it7 = m2324j1.iterator();
                        int i13 = 0;
                        while (it7.hasNext()) {
                            i13 += ((C2642uc) it7.next()).f9477b;
                        }
                    }
                }
                m2324j1 = c1157z;
                boolean isEmpty = m2324j1.isEmpty();
                int i14 = c2684xc.f9609a;
                if (isEmpty) {
                    str2 = "/tv/";
                    c2684xc2 = c2684xc;
                    str3 = " season=";
                } else {
                    ArrayList m2293E0 = AbstractC1147p.m2293E0(m2324j1, 20);
                    ArrayList arrayList3 = new ArrayList();
                    List list6 = m2324j1;
                    int size2 = m2293E0.size();
                    c2684xc2 = c2684xc;
                    int i15 = 0;
                    while (i15 < size2) {
                        Object obj6 = m2293E0.get(i15);
                        int i16 = i15 + 1;
                        List list7 = (List) obj6;
                        int i17 = size2;
                        String m2306R0 = AbstractC1147p.m2306R0(list7, ",", null, null, 0, null, new C0340b(9), 30);
                        StringBuilder sb2 = new StringBuilder(str9);
                        sb2.append(i14);
                        ArrayList arrayList4 = m2293E0;
                        sb2.append("?append_to_response=");
                        sb2.append(m2306R0);
                        C11869z c11869z = (C11869z) c2075Fb.m4241c(sb2.toString(), C11869z.Companion.serializer());
                        ArrayList arrayList5 = new ArrayList();
                        Iterator it8 = list7.iterator();
                        while (it8.hasNext()) {
                            Iterator it9 = it8;
                            C2642uc c2642uc4 = (C2642uc) it8.next();
                            if (c11869z != null) {
                                str7 = str8;
                                str6 = str9;
                                AbstractC11857n abstractC11857n = (AbstractC11857n) c11869z.get("season/" + c2642uc4.f9476a);
                                if (abstractC11857n != null) {
                                    list2 = ((C2600rc) c2075Fb.f7548b.m19037a(C2600rc.Companion.serializer(), abstractC11857n)).m4848a();
                                    if (list2 != null) {
                                        list2 = c1157z;
                                    }
                                    AbstractC1154w.m2361v0(arrayList5, list2);
                                    str8 = str7;
                                    it8 = it9;
                                    str9 = str6;
                                }
                            } else {
                                str6 = str9;
                                str7 = str8;
                            }
                            list2 = null;
                            if (list2 != null) {
                            }
                            AbstractC1154w.m2361v0(arrayList5, list2);
                            str8 = str7;
                            it8 = it9;
                            str9 = str6;
                        }
                        AbstractC1154w.m2361v0(arrayList3, arrayList5);
                        size2 = i17;
                        m2293E0 = arrayList4;
                        i15 = i16;
                    }
                    str2 = str9;
                    str3 = str8;
                    int size3 = arrayList3.size();
                    if (episodes != null && size3 == episodes.intValue()) {
                        C3057n0 c3057n03 = C3057n0.f11008a;
                        int id3 = media3.getId();
                        int size4 = list6.size();
                        int size5 = arrayList3.size();
                        StringBuilder m517r3 = AbstractC0203L.m517r(id3, i14, "TMDB matched anilist=", " tmdb=", " seasons=");
                        m517r3.append(size4);
                        m517r3.append(" episodes=");
                        m517r3.append(size5);
                        m517r3.append(" (whole series)");
                        c3057n03.m5415e(m517r3.toString());
                        return AbstractC2131Jb.m4277m(arrayList3);
                    }
                }
                C2642uc m4273i = AbstractC2131Jb.m4273i(list5, episodes, seasonYear, m4266b2);
                str9 = str2;
                if (m4273i != null) {
                    StringBuilder m16470x = AbstractC10303E.m16470x(str9, i14, "/season/");
                    int i18 = m4273i.f9476a;
                    m16470x.append(i18);
                    C2600rc c2600rc2 = (C2600rc) c2075Fb.m4241c(m16470x.toString(), C2600rc.Companion.serializer());
                    List m4848a2 = c2600rc2 != null ? c2600rc2.m4848a() : null;
                    if (m4848a2 == null) {
                        m4848a2 = c1157z;
                    }
                    if (!m4848a2.isEmpty()) {
                        C3057n0 c3057n04 = C3057n0.f11008a;
                        int id4 = media3.getId();
                        int size6 = m4848a2.size();
                        StringBuilder m517r4 = AbstractC0203L.m517r(id4, i14, "TMDB matched anilist=", " tmdb=", str3);
                        m517r4.append(i18);
                        m517r4.append(" episodes=");
                        m517r4.append(size6);
                        c3057n04.m5415e(m517r4.toString());
                        return AbstractC2131Jb.m4277m(m4848a2);
                    }
                }
                String str10 = str3;
                C2256Sb c2256Sb = (C2256Sb) c2075Fb.m4241c(AbstractC0203L.m513n(str9, i14, "/episode_groups"), C2256Sb.Companion.serializer());
                List list8 = c2256Sb != null ? c2256Sb.f8189a : null;
                if (list8 == null) {
                    list8 = c1157z;
                }
                ArrayList arrayList6 = new ArrayList();
                Iterator it10 = list8.iterator();
                while (it10.hasNext()) {
                    Object next2 = it10.next();
                    C2296Vb c2296Vb = (C2296Vb) next2;
                    Iterator it11 = it10;
                    if (f7545d.contains(new Integer(c2296Vb.f8318b)) && c2296Vb.f8319c > 1) {
                        arrayList6.add(next2);
                    }
                    it10 = it11;
                }
                Iterator it12 = AbstractC1147p.m2326l1(AbstractC1147p.m2324j1(arrayList6, new C1554K(19, new C2228Qa(5))), 3).iterator();
                while (it12.hasNext()) {
                    C2296Vb c2296Vb2 = (C2296Vb) it12.next();
                    C2215Pb c2215Pb = (C2215Pb) c2075Fb.m4241c(AbstractC5147m.m8427F("/tv/episode_group/", c2296Vb2.f8317a), C2215Pb.Companion.serializer());
                    if (c2215Pb != null) {
                        List m4378a = c2215Pb.m4378a();
                        AbstractC5444k.m9028h(m4378a, "groups");
                        ArrayList arrayList7 = new ArrayList();
                        Iterator it13 = m4378a.iterator();
                        while (it13.hasNext()) {
                            Object next3 = it13.next();
                            C2335Yb c2335Yb3 = (C2335Yb) next3;
                            if (c2335Yb3.m4480a().isEmpty()) {
                                it = it12;
                                it2 = it13;
                                str5 = str10;
                            } else {
                                String m4481b = c2335Yb3.m4481b();
                                if (m4481b != null) {
                                    it = it12;
                                    String obj7 = AbstractC7049p.m12333E1(m4481b).toString();
                                    it2 = it13;
                                    if (obj7 != null) {
                                        String lowerCase = obj7.toLowerCase(Locale.ROOT);
                                        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
                                        str5 = str10;
                                        if (AbstractC7056w.m12391I0(lowerCase, "special", false)) {
                                        }
                                        List m4480a = c2335Yb3.m4480a();
                                        AbstractC5444k.m9028h(m4480a, "episodes");
                                        list = m4480a;
                                        if ((list instanceof Collection) || !list.isEmpty()) {
                                            it3 = list.iterator();
                                            while (it3.hasNext()) {
                                                if (((C2173Mb) it3.next()).m4317b() <= 0) {
                                                    break;
                                                }
                                            }
                                        }
                                        m2340z1 = AbstractC1147p.m2340z1(list);
                                        if ((m2340z1 instanceof Collection) || !m2340z1.isEmpty()) {
                                            it4 = m2340z1.iterator();
                                            while (it4.hasNext()) {
                                                C0911j c0911j = (C0911j) it4.next();
                                                C2173Mb c2173Mb2 = (C2173Mb) c0911j.f3268m;
                                                C2173Mb c2173Mb3 = (C2173Mb) c0911j.f3269n;
                                                Iterator it14 = it4;
                                                if (c2173Mb2.m4321f() < c2173Mb3.m4321f() || (c2173Mb2.m4321f() == c2173Mb3.m4321f() && c2173Mb2.m4317b() < c2173Mb3.m4317b())) {
                                                    it4 = it14;
                                                }
                                            }
                                        }
                                        arrayList7.add(next3);
                                    }
                                } else {
                                    it = it12;
                                    it2 = it13;
                                }
                                str5 = str10;
                                List m4480a2 = c2335Yb3.m4480a();
                                AbstractC5444k.m9028h(m4480a2, "episodes");
                                list = m4480a2;
                                if (list instanceof Collection) {
                                }
                                it3 = list.iterator();
                                while (it3.hasNext()) {
                                }
                                m2340z1 = AbstractC1147p.m2340z1(list);
                                if (m2340z1 instanceof Collection) {
                                }
                                it4 = m2340z1.iterator();
                                while (it4.hasNext()) {
                                }
                                arrayList7.add(next3);
                            }
                            it13 = it2;
                            it12 = it;
                            str10 = str5;
                        }
                        Iterator it15 = it12;
                        String str11 = str10;
                        if (arrayList7.isEmpty()) {
                            c2335Yb = null;
                        } else if (episodes != null) {
                            ArrayList arrayList8 = new ArrayList();
                            int size7 = arrayList7.size();
                            int i19 = 0;
                            while (i19 < size7) {
                                Object obj8 = arrayList7.get(i19);
                                int i20 = i19 + 1;
                                int i21 = size7;
                                if (((C2335Yb) obj8).m4480a().size() == episodes.intValue()) {
                                    arrayList8.add(obj8);
                                }
                                i19 = i20;
                                size7 = i21;
                            }
                            C2335Yb c2335Yb4 = (C2335Yb) AbstractC2131Jb.m4268d(arrayList8, m4266b2, C2103Hb.f7623u);
                            if (c2335Yb4 == null) {
                                c2335Yb4 = (C2335Yb) AbstractC2131Jb.m4268d(arrayList7, m4266b2, C2117Ib.f7671u);
                            }
                            if (c2335Yb4 == null) {
                                int size8 = arrayList8.size();
                                int i22 = 0;
                                while (true) {
                                    if (i22 >= size8) {
                                        c2335Yb2 = 0;
                                        break;
                                    }
                                    c2335Yb2 = arrayList8.get(i22);
                                    i22++;
                                    if (AbstractC5444k.m9023c(AbstractC2131Jb.m4278n(AbstractC2131Jb.m4265a((C2335Yb) c2335Yb2)), seasonYear)) {
                                        break;
                                    }
                                }
                                c2335Yb4 = c2335Yb2;
                                if (c2335Yb4 == null) {
                                    c2335Yb = (C2335Yb) AbstractC1147p.m2322h1(arrayList8);
                                }
                            }
                            c2335Yb = c2335Yb4;
                        } else {
                            if (seasonYear != null) {
                                ArrayList arrayList9 = new ArrayList();
                                int size9 = arrayList7.size();
                                int i23 = 0;
                                while (i23 < size9) {
                                    Object obj9 = arrayList7.get(i23);
                                    int i24 = size9;
                                    i23++;
                                    if (AbstractC5444k.m9023c(AbstractC2131Jb.m4278n(AbstractC2131Jb.m4265a((C2335Yb) obj9)), seasonYear)) {
                                        arrayList9.add(obj9);
                                    }
                                    size9 = i24;
                                }
                                if (arrayList9.size() == 1) {
                                    c2335Yb = (C2335Yb) AbstractC1147p.m2299K0(arrayList9);
                                }
                            }
                            c2335Yb = (C2335Yb) AbstractC2131Jb.m4268d(arrayList7, m4266b2, C2089Gb.f7582u);
                        }
                        if (c2335Yb != null) {
                            C3057n0 c3057n05 = C3057n0.f11008a;
                            int id5 = media3.getId();
                            String m4481b2 = c2335Yb.m4481b();
                            int size10 = c2335Yb.m4480a().size();
                            StringBuilder m517r5 = AbstractC0203L.m517r(id5, i14, "TMDB matched anilist=", " tmdb=", " group=");
                            AbstractC0203L.m525z(m517r5, c2296Vb2.f8317a, " run=", m4481b2, " episodes=");
                            m517r5.append(size10);
                            c3057n05.m5415e(m517r5.toString());
                            return AbstractC2131Jb.m4277m(c2335Yb.m4480a());
                        }
                        it12 = it15;
                        str10 = str11;
                    }
                }
                Media media9 = media3;
                str4 = str10;
                c2047Db = c2047Db2;
                c2047Db.f7417p = media9;
                C2684xc c2684xc5 = c2684xc2;
                c2047Db.f7418q = c2684xc5;
                c2047Db.f7419r = episodes;
                c2047Db.f7420s = seasonYear;
                c2047Db.f7423v = 4;
                if (episodes == null || episodes.intValue() != 1 || (m4266b = AbstractC2131Jb.m4266b(media9.getStartDate())) == null) {
                    enumC2975a2 = enumC2975a;
                    obj = null;
                } else {
                    C2600rc c2600rc3 = (C2600rc) c2075Fb.m4241c(AbstractC0203L.m513n(str9, i14, "/season/0"), C2600rc.Companion.serializer());
                    List m4848a3 = c2600rc3 != null ? c2600rc3.m4848a() : null;
                    if (m4848a3 == null) {
                        m4848a3 = c1157z;
                    }
                    ArrayList arrayList10 = new ArrayList();
                    for (Object obj10 : m4848a3) {
                        if (AbstractC5444k.m9023c(((C2173Mb) obj10).m4316a(), m4266b)) {
                            arrayList10.add(obj10);
                        }
                    }
                    obj = AbstractC1147p.m2322h1(arrayList10);
                    enumC2975a2 = enumC2975a;
                }
                if (obj == enumC2975a2) {
                    return enumC2975a2;
                }
                num = episodes;
                num2 = seasonYear;
                c2684xc3 = c2684xc5;
                media4 = media9;
                obj4 = obj;
                c2173Mb = (C2173Mb) obj4;
                if (c2173Mb == null) {
                }
            }
        }
        c2047Db = new C2047Db(c2075Fb, abstractC3097c);
        Object obj42 = c2047Db.f7421t;
        EnumC2975a enumC2975a32 = EnumC2975a.f10724m;
        i8 = c2047Db.f7423v;
        C1157z c1157z22 = C1157z.f3959m;
        String str82 = " season=";
        String str92 = "/tv/";
        if (i8 != 0) {
        }
        c2684xc = (C2684xc) m4244f;
        if (c2684xc != null) {
        }
    }

    /* renamed from: c */
    public final Object m4241c(String str, KSerializer kSerializer) {
        String str2 = AbstractC7049p.m12341P0(str, '?') ? "&" : "?";
        C12472F c12472f = new C12472F();
        c12472f.m19719i("https://api.themoviedb.org/3" + str + str2 + "language=en-US");
        c12472f.m19715e("Authorization", "Bearer ");
        c12472f.m19715e("Accept", "application/json");
        C12476J m2010f = this.f7547a.m19710b(c12472f.m19712b()).m2010f();
        Object obj = null;
        int i8 = m2010f.f52603p;
        if (i8 != 404) {
            try {
                if (!m2010f.m19739e()) {
                    throw new IllegalStateException(("TMDB HTTP " + i8 + " for " + str).toString());
                }
                C11862s c11862s = this.f7548b;
                KSerializer kSerializer2 = kSerializer;
                AbstractC12477K abstractC12477K = m2010f.f52606s;
                String m19744m = abstractC12477K != null ? abstractC12477K.m19744m() : null;
                if (m19744m == null) {
                    m19744m = "";
                }
                obj = c11862s.m19038b(m19744m, kSerializer2);
            } finally {
            }
        }
        m2010f.close();
        return obj;
    }

    /* renamed from: d */
    public final Object m4242d(Media media) {
        Integer episodes;
        int intValue;
        String str;
        String obj;
        Object obj2;
        boolean m2294F0 = AbstractC1147p.m2294F0(f7546e, media.getFormat());
        C1157z c1157z = C1157z.f3959m;
        if (m2294F0 && (episodes = media.getEpisodes()) != null && 1 <= (intValue = episodes.intValue()) && intValue < 7) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it = AbstractC2131Jb.m4267c(media).iterator();
            while (it.hasNext()) {
                C2502kc c2502kc = (C2502kc) m4241c(AbstractC5147m.m8427F("/search/movie?query=", URLEncoder.encode((String) it.next(), "UTF-8")), C2502kc.Companion.serializer());
                List<C2460hc> m4736a = c2502kc != null ? c2502kc.m4736a() : null;
                if (m4736a == null) {
                    m4736a = c1157z;
                }
                for (C2460hc c2460hc : m4736a) {
                    Map.EL.putIfAbsent(linkedHashMap, new Integer(c2460hc.m4671b()), c2460hc);
                }
            }
            Collection values = linkedHashMap.values();
            AbstractC5444k.m9027g(values, "<get-values>(...)");
            List m4272h = AbstractC2131Jb.m4272h(AbstractC1147p.m2332r1(values), media);
            if (m4272h != null) {
                List list = m4272h;
                C3057n0.f11008a.m5415e("TMDB matched anilist=" + media.getId() + " movies=" + AbstractC1147p.m2306R0(list, ",", null, null, 0, null, new C2171M9(12), 30));
                ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list, 10));
                int i8 = 0;
                for (Object obj3 : list) {
                    int i9 = i8 + 1;
                    if (i8 < 0) {
                        AbstractC1148q.m2353p0();
                        throw null;
                    }
                    C2460hc c2460hc2 = (C2460hc) obj3;
                    AbstractC5444k.m9028h(c2460hc2, "movie");
                    String m4675f = c2460hc2.m4675f();
                    if (m4675f != null && (obj = AbstractC7049p.m12333E1(m4675f).toString()) != null) {
                        if (AbstractC7049p.m12354c1(obj)) {
                            obj = null;
                        }
                        if (obj != null) {
                            List m2345h0 = AbstractC1148q.m2345h0(media.getTitle().getEnglish(), media.getTitle().getRomaji());
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it2 = m2345h0.iterator();
                            while (it2.hasNext()) {
                                String m4275k = AbstractC2131Jb.m4275k((String) it2.next());
                                if (m4275k != null) {
                                    arrayList2.add(m4275k);
                                }
                            }
                            ArrayList arrayList3 = new ArrayList();
                            int size = arrayList2.size();
                            int i10 = 0;
                            while (i10 < size) {
                                Object obj4 = arrayList2.get(i10);
                                i10++;
                                if (((String) obj4).length() >= 6) {
                                    arrayList3.add(obj4);
                                }
                            }
                            int size2 = arrayList3.size();
                            int i11 = 0;
                            while (true) {
                                if (i11 >= size2) {
                                    obj2 = null;
                                    break;
                                }
                                obj2 = arrayList3.get(i11);
                                i11++;
                                if (AbstractC7056w.m12391I0(obj, (String) obj2, true)) {
                                    break;
                                }
                            }
                            String str2 = (String) obj2;
                            if (str2 != null) {
                                String substring = obj.substring(str2.length());
                                AbstractC5444k.m9027g(substring, "substring(...)");
                                String m12334F1 = AbstractC7049p.m12334F1(substring, ' ', '-', ':', 8211, 8212, '~');
                                if (!AbstractC7049p.m12354c1(m12334F1)) {
                                    str = m12334F1;
                                    arrayList.add(new C2173Mb(i9, str, c2460hc2.m4670a(), c2460hc2.m4674e(), c2460hc2.m4673d(), c2460hc2.m4676g()));
                                    i8 = i9;
                                }
                            }
                            str = obj;
                            arrayList.add(new C2173Mb(i9, str, c2460hc2.m4670a(), c2460hc2.m4674e(), c2460hc2.m4673d(), c2460hc2.m4676g()));
                            i8 = i9;
                        }
                    }
                    str = null;
                    arrayList.add(new C2173Mb(i9, str, c2460hc2.m4670a(), c2460hc2.m4674e(), c2460hc2.m4673d(), c2460hc2.m4676g()));
                    i8 = i9;
                }
                return AbstractC2131Jb.m4277m(arrayList);
            }
        }
        return c1157z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x0169, code lost:
    
        if (r0 == r3) goto L71;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable m4243e(Media media, AbstractC3097c abstractC3097c) {
        C2061Eb c2061Eb;
        int i8;
        Object obj;
        Media node;
        Object m4244f;
        C2684xc c2684xc;
        C1157z c1157z;
        if (abstractC3097c instanceof C2061Eb) {
            c2061Eb = (C2061Eb) abstractC3097c;
            int i9 = c2061Eb.f7491t;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c2061Eb.f7491t = i9 - Integer.MIN_VALUE;
                Object obj2 = c2061Eb.f7489r;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c2061Eb.f7491t;
                C1157z c1157z2 = C1157z.f3959m;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj2);
                    Iterator<T> it = media.getRelations().getEdges().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it.next();
                        if (AbstractC5444k.m9023c(((MediaRelationEdge) obj).getRelationType(), "PARENT")) {
                            break;
                        }
                    }
                    MediaRelationEdge mediaRelationEdge = (MediaRelationEdge) obj;
                    if (mediaRelationEdge != null && (node = mediaRelationEdge.getNode()) != null) {
                        c2061Eb.f7487p = media;
                        c2061Eb.f7488q = node;
                        c2061Eb.f7491t = 1;
                        m4244f = m4244f(node, null);
                        if (m4244f == enumC2975a) {
                            return enumC2975a;
                        }
                    }
                    return c1157z2;
                }
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Media media2 = c2061Eb.f7488q;
                Media media3 = c2061Eb.f7487p;
                AbstractC4759u.m7881Y(obj2);
                node = media2;
                media = media3;
                m4244f = obj2;
                c2684xc = (C2684xc) m4244f;
                if (c2684xc != null) {
                    StringBuilder sb = new StringBuilder("/tv/");
                    int i10 = c2684xc.f9609a;
                    C2600rc c2600rc = (C2600rc) m4241c(AbstractC0203L.m514o(sb, i10, "/season/0"), C2600rc.Companion.serializer());
                    List m4848a = c2600rc != null ? c2600rc.m4848a() : null;
                    if (m4848a == null) {
                        m4848a = c1157z2;
                    }
                    C7047n c7047n = AbstractC2131Jb.f7715a;
                    AbstractC5444k.m9028h(media, "media");
                    Integer episodes = media.getEpisodes();
                    if (episodes != null) {
                        int intValue = episodes.intValue();
                        List<String> m2345h0 = AbstractC1148q.m2345h0(media.getTitle().getRomaji(), media.getTitle().getEnglish());
                        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(m2345h0, 10));
                        for (String str : m2345h0) {
                            String m4269e = str != null ? AbstractC2131Jb.m4269e(str) : null;
                            if (m4269e == null) {
                                m4269e = "";
                            }
                            arrayList.add(m4269e);
                        }
                        ArrayList arrayList2 = new ArrayList();
                        int size = arrayList.size();
                        int i11 = 0;
                        while (i11 < size) {
                            Object obj3 = arrayList.get(i11);
                            i11++;
                            if (((String) obj3).length() >= 6) {
                                arrayList2.add(obj3);
                            }
                        }
                        Set m2337w1 = AbstractC1147p.m2337w1(arrayList2);
                        if (!m2337w1.isEmpty()) {
                            ArrayList arrayList3 = new ArrayList();
                            for (Object obj4 : m4848a) {
                                String m4318c = ((C2173Mb) obj4).m4318c();
                                if (m4318c != null && AbstractC7049p.m12341P0(m4318c, ':') && m2337w1.contains(AbstractC2131Jb.m4269e(AbstractC7049p.m12376y1(':', m4318c, m4318c)))) {
                                    arrayList3.add(obj4);
                                }
                            }
                            int size2 = arrayList3.size();
                            c1157z = arrayList3;
                        }
                    }
                    c1157z = c1157z2;
                    if (!c1157z.isEmpty()) {
                        C3057n0 c3057n0 = C3057n0.f11008a;
                        int id = media.getId();
                        int id2 = node.getId();
                        int size3 = c1157z.size();
                        StringBuilder m517r = AbstractC0203L.m517r(id, i10, "TMDB matched anilist=", " tmdb=", " parent=");
                        m517r.append(id2);
                        m517r.append(" specials=");
                        m517r.append(size3);
                        c3057n0.m5415e(m517r.toString());
                        return AbstractC2131Jb.m4277m(c1157z);
                    }
                }
                return c1157z2;
            }
        }
        c2061Eb = new C2061Eb(this, abstractC3097c);
        Object obj22 = c2061Eb.f7489r;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c2061Eb.f7491t;
        C1157z c1157z22 = C1157z.f3959m;
        if (i8 != 0) {
        }
        c2684xc = (C2684xc) m4244f;
        if (c2684xc != null) {
        }
        return c1157z22;
    }

    /* renamed from: f */
    public final Object m4244f(Media media, C2516lc c2516lc) {
        Object obj;
        if (c2516lc != null && !AbstractC5444k.m9023c(c2516lc.f9085b, "movie")) {
            StringBuilder sb = new StringBuilder("/tv/");
            int i8 = c2516lc.f9084a;
            sb.append(i8);
            C2684xc c2684xc = (C2684xc) m4241c(sb.toString(), C2684xc.Companion.serializer());
            if (c2684xc != null) {
                if (AbstractC2131Jb.m4276l(media, c2684xc)) {
                    return c2684xc;
                }
                C3057n0 c3057n0 = C3057n0.f11008a;
                int id = media.getId();
                String preferred = media.getTitle().getPreferred();
                StringBuilder m517r = AbstractC0203L.m517r(id, i8, "TMDB id-map rejected anilist=", " tmdb=", " (");
                m517r.append(c2684xc.f9610b);
                m517r.append(" does not match ");
                m517r.append(preferred);
                m517r.append(")");
                c3057n0.m5415e(m517r.toString());
            }
        }
        List m2345h0 = AbstractC1148q.m2345h0(media.getTitle().getRomaji(), media.getTitle().getEnglish());
        ArrayList arrayList = new ArrayList();
        Iterator it = m2345h0.iterator();
        while (true) {
            String str = null;
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            if (str2 != null) {
                str = AbstractC7049p.m12333E1(str2).toString();
            }
            AbstractC1154w.m2361v0(arrayList, AbstractC1148q.m2345h0(str, AbstractC2131Jb.m4274j(str2)));
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i9 = 0;
        while (i9 < size) {
            Object obj2 = arrayList.get(i9);
            i9++;
            String str3 = (String) obj2;
            if (str3 != null && !AbstractC7049p.m12354c1(str3)) {
                arrayList2.add(obj2);
            }
        }
        Iterator it2 = AbstractC1147p.m2295G0(AbstractC1147p.m2297I0(arrayList2)).iterator();
        while (it2.hasNext()) {
            C2558oc c2558oc = (C2558oc) m4241c(AbstractC5147m.m8427F("/search/tv?query=", URLEncoder.encode((String) it2.next(), "UTF-8")), C2558oc.Companion.serializer());
            List m4785a = c2558oc != null ? c2558oc.m4785a() : null;
            if (m4785a == null) {
                m4785a = C1157z.f3959m;
            }
            Iterator it3 = m4785a.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it3.next();
                if (AbstractC2131Jb.m4276l(media, (C2684xc) obj)) {
                    break;
                }
            }
            C2684xc c2684xc2 = (C2684xc) obj;
            if (c2684xc2 != null) {
                return m4241c("/tv/" + c2684xc2.f9609a, C2684xc.Companion.serializer());
            }
        }
        return null;
    }
}
