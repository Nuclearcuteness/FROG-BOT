package p437y4;

import com.anilili.data.model.Media;
import com.anilili.data.model.MediaListEntry;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p013B4.C0340b;
import p013B4.C0358t;
import p041E6.C0900B;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p091K4.C2058E8;
import p091K4.C2170M8;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p247c4.C6507p;
import p266e7.C7047n;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;
import p333m0.AbstractC10108l;
import p349o.AbstractC10303E;
import p375q7.AbstractC10731i;
import p375q7.C10730h;
import p414v7.C11588d;

/* renamed from: y4.n0 */
/* loaded from: classes3.dex */
public final class C12226n0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public Map f51643q;

    /* renamed from: r */
    public Object f51644r;

    /* renamed from: s */
    public Object f51645s;

    /* renamed from: t */
    public C12221l1 f51646t;

    /* renamed from: u */
    public Iterator f51647u;

    /* renamed from: v */
    public int f51648v;

    /* renamed from: w */
    public /* synthetic */ Object f51649w;

    /* renamed from: x */
    public final /* synthetic */ C12221l1 f51650x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12226n0(C12221l1 c12221l1, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f51650x = c12221l1;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C12226n0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C12226n0 c12226n0 = new C12226n0(this.f51650x, interfaceC2717d);
        c12226n0.f51649w = obj;
        return c12226n0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:141:0x0105, code lost:
    
        if (r0 == r15) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x0097, code lost:
    
        if (r6 == r15) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0353, code lost:
    
        if (r4 == null) goto L93;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01ec  */
    /* JADX WARN: Type inference failed for: r10v21, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v7, types: [K6.d, java.util.Iterator, y4.l1] */
    /* JADX WARN: Type inference failed for: r18v4, types: [com.anilili.data.model.MediaListEntry] */
    /* JADX WARN: Type inference failed for: r3v21, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.lang.Integer, java.lang.Number] */
    /* JADX WARN: Type inference failed for: r4v11, types: [java.lang.Integer, java.lang.Number] */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13, types: [java.lang.Integer, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r7v26, types: [java.util.Map] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x02de -> B:8:0x02e4). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:89:0x01d6 -> B:67:0x01e0). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        InterfaceC7631D interfaceC7631D;
        Object m13216H;
        List<C2170M8> list;
        Object m13225f;
        List m2332r1;
        LinkedHashMap linkedHashMap;
        Map map;
        Iterator it;
        List list2;
        List list3;
        LinkedHashMap linkedHashMap2;
        C12221l1 c12221l1;
        Iterator it2;
        List list4;
        LinkedHashMap linkedHashMap3;
        C12221l1 c12221l12;
        InterfaceC2717d interfaceC2717d;
        int i8;
        int i9;
        int i10;
        InterfaceC2717d interfaceC2717d2;
        ?? r13;
        C12226n0 c12226n0 = this;
        int i11 = 1;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i12 = c12226n0.f51648v;
        int i13 = 3;
        InterfaceC2717d interfaceC2717d3 = null;
        C12221l1 c12221l13 = c12226n0.f51650x;
        if (i12 == 0) {
            AbstractC4759u.m7881Y(obj);
            interfaceC7631D = (InterfaceC7631D) c12226n0.f51649w;
            C6507p c6507p = c12221l13.f51593f;
            c12226n0.f51649w = interfaceC7631D;
            c12226n0.f51648v = 1;
            m13216H = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2058E8(c6507p, null), c12226n0);
        } else if (i12 == 1) {
            interfaceC7631D = (InterfaceC7631D) c12226n0.f51649w;
            AbstractC4759u.m7881Y(obj);
            m13216H = obj;
        } else {
            if (i12 == 2) {
                List list5 = (List) c12226n0.f51649w;
                AbstractC4759u.m7881Y(obj);
                list = list5;
                m13225f = obj;
                Map m2232k0 = AbstractC1125G.m2232k0((Iterable) m13225f);
                List m2295G0 = AbstractC1147p.m2295G0(AbstractC1147p.m2297I0(m2232k0.values()));
                LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                for (Map.Entry entry : m2232k0.entrySet()) {
                    if (entry.getValue() == null) {
                        linkedHashMap4.put(entry.getKey(), entry.getValue());
                    }
                }
                m2332r1 = AbstractC1147p.m2332r1(linkedHashMap4.keySet());
                linkedHashMap = new LinkedHashMap();
                if (!m2295G0.isEmpty()) {
                    map = m2232k0;
                    it = AbstractC1147p.m2293E0(AbstractC1147p.m2323i1(m2295G0), 50).iterator();
                    list2 = m2332r1;
                    list3 = list;
                    linkedHashMap2 = linkedHashMap;
                    c12221l1 = c12221l13;
                    if (it.hasNext()) {
                    }
                }
                InterfaceC2717d interfaceC2717d4 = interfaceC2717d3;
                C12221l1 c12221l14 = c12221l13;
                interfaceC2717d = interfaceC2717d4;
                if (!m2332r1.isEmpty()) {
                }
                ArrayList arrayList = new ArrayList();
                i8 = 0;
                while (r1.hasNext()) {
                }
                if (i8 > 0) {
                }
                return arrayList;
            }
            if (i12 == 3) {
                Iterator it3 = c12226n0.f51647u;
                C12221l1 c12221l15 = c12226n0.f51646t;
                ?? r72 = (Map) c12226n0.f51645s;
                List list6 = (List) c12226n0.f51644r;
                Map map2 = c12226n0.f51643q;
                List list7 = (List) c12226n0.f51649w;
                AbstractC4759u.m7881Y(obj);
                c12221l1 = c12221l15;
                linkedHashMap2 = r72;
                list2 = list6;
                map = map2;
                list3 = list7;
                Iterator it4 = it3;
                InterfaceC2717d interfaceC2717d5 = null;
                C12221l1 c12221l16 = c12221l13;
                Object m857f = obj;
                for (Media media : (Iterable) m857f) {
                    Integer idMal = media.getIdMal();
                    if (idMal != null) {
                        linkedHashMap2.put(new Integer(idMal.intValue()), media);
                    }
                    LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                    for (Map.Entry entry2 : map.entrySet()) {
                        Integer num = (Integer) entry2.getValue();
                        int id = media.getId();
                        if (num != null && num.intValue() == id) {
                            linkedHashMap5.put(entry2.getKey(), entry2.getValue());
                        }
                    }
                    Integer num2 = (Integer) AbstractC1147p.m2300L0(linkedHashMap5.keySet());
                    if (num2 != null) {
                        linkedHashMap2.put(num2, media);
                    }
                }
                interfaceC2717d3 = interfaceC2717d5;
                it = it4;
                c12221l13 = c12221l16;
                i13 = 3;
                i11 = 1;
                if (it.hasNext()) {
                    List list8 = (List) it.next();
                    C0358t c0358t = c12221l1.f51596i;
                    String m19461a = AbstractC12248u1.m19461a("anilist_batch:v3:", list8);
                    C11588d m16108K = AbstractC10108l.m16108K(Media.Companion.serializer());
                    C12142J c12142j = new C12142J(c12221l1, list8, interfaceC2717d3, i11);
                    c12226n0.f51649w = list3;
                    c12226n0.f51643q = map;
                    c12226n0.f51644r = list2;
                    c12226n0.f51645s = linkedHashMap2;
                    c12226n0.f51646t = c12221l1;
                    c12226n0.f51647u = it;
                    c12226n0.f51648v = i13;
                    List list9 = list3;
                    it4 = it;
                    c12221l16 = c12221l13;
                    LinkedHashMap linkedHashMap6 = linkedHashMap2;
                    List list10 = list2;
                    Map map3 = map;
                    C12221l1 c12221l17 = c12221l1;
                    interfaceC2717d5 = interfaceC2717d3;
                    m857f = c0358t.m857f(m19461a, m16108K, 86400000L, (r29 & 8) != 0 ? 604800000L : 2592000000L, (r29 & 16) != 0 ? false : false, (r29 & 32) != 0 ? new C0340b(0) : null, (r29 & 64) != 0 ? null : null, (r29 & 128) != 0 ? null : null, (r29 & 256) != 0 ? null : null, c12142j, c12226n0);
                    if (m857f != enumC2975a) {
                        c12221l1 = c12221l17;
                        list3 = list9;
                        linkedHashMap2 = linkedHashMap6;
                        list2 = list10;
                        map = map3;
                        while (r0.hasNext()) {
                        }
                        interfaceC2717d3 = interfaceC2717d5;
                        it = it4;
                        c12221l13 = c12221l16;
                        i13 = 3;
                        i11 = 1;
                        if (it.hasNext()) {
                            LinkedHashMap linkedHashMap7 = linkedHashMap2;
                            list = list3;
                            linkedHashMap = linkedHashMap7;
                            m2332r1 = list2;
                            InterfaceC2717d interfaceC2717d42 = interfaceC2717d3;
                            C12221l1 c12221l142 = c12221l13;
                            interfaceC2717d = interfaceC2717d42;
                            if (!m2332r1.isEmpty()) {
                                it2 = AbstractC1147p.m2293E0(AbstractC1147p.m2323i1(m2332r1), 50).iterator();
                                list4 = list;
                                linkedHashMap3 = linkedHashMap;
                                c12221l12 = c12221l142;
                                r13 = interfaceC2717d42;
                                if (it2.hasNext()) {
                                }
                            }
                            ArrayList arrayList2 = new ArrayList();
                            i8 = 0;
                            while (r1.hasNext()) {
                            }
                            if (i8 > 0) {
                            }
                            return arrayList2;
                        }
                    }
                    return enumC2975a;
                }
            } else {
                if (i12 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Iterator it5 = (Iterator) c12226n0.f51645s;
                c12221l12 = (C12221l1) c12226n0.f51644r;
                ?? r3 = c12226n0.f51643q;
                List list11 = (List) c12226n0.f51649w;
                AbstractC4759u.m7881Y(obj);
                it2 = it5;
                Object obj2 = null;
                list4 = list11;
                Object m857f2 = obj;
                LinkedHashMap linkedHashMap8 = r3;
                for (Media media2 : (Iterable) m857f2) {
                    Integer idMal2 = media2.getIdMal();
                    if (idMal2 != null) {
                        linkedHashMap8.put(new Integer(idMal2.intValue()), media2);
                    }
                }
                c12226n0 = this;
                linkedHashMap3 = linkedHashMap8;
                r13 = obj2;
                if (it2.hasNext()) {
                    List list12 = (List) it2.next();
                    C0358t c0358t2 = c12221l12.f51596i;
                    String m19461a2 = AbstractC12248u1.m19461a("malmap:v2:", list12);
                    C11588d m16108K2 = AbstractC10108l.m16108K(Media.Companion.serializer());
                    C12142J c12142j2 = new C12142J(c12221l12, list12, r13, 2);
                    c12226n0.f51649w = list4;
                    c12226n0.f51643q = linkedHashMap3;
                    c12226n0.f51644r = c12221l12;
                    c12226n0.f51645s = it2;
                    c12226n0.f51646t = r13;
                    c12226n0.f51647u = r13;
                    c12226n0.f51648v = 4;
                    LinkedHashMap linkedHashMap9 = linkedHashMap3;
                    C12221l1 c12221l18 = c12221l12;
                    List list13 = list4;
                    m857f2 = c0358t2.m857f(m19461a2, m16108K2, 86400000L, (r29 & 8) != 0 ? 604800000L : 2592000000L, (r29 & 16) != 0 ? false : false, (r29 & 32) != 0 ? new C0340b(0) : null, (r29 & 64) != 0 ? null : null, (r29 & 128) != 0 ? null : null, (r29 & 256) != 0 ? null : null, c12142j2, c12226n0);
                    if (m857f2 != enumC2975a) {
                        list4 = list13;
                        linkedHashMap8 = linkedHashMap9;
                        c12221l12 = c12221l18;
                        obj2 = r13;
                        while (r0.hasNext()) {
                        }
                        c12226n0 = this;
                        linkedHashMap3 = linkedHashMap8;
                        r13 = obj2;
                        if (it2.hasNext()) {
                            list = list4;
                            linkedHashMap = linkedHashMap3;
                            interfaceC2717d = r13;
                            ArrayList arrayList22 = new ArrayList();
                            i8 = 0;
                            for (C2170M8 c2170m8 : list) {
                                Media media3 = (Media) linkedHashMap.get(new Integer(c2170m8.f7892a));
                                if (media3 == null) {
                                    i10 = i8;
                                    interfaceC2717d2 = interfaceC2717d;
                                } else {
                                    Integer episodes = media3.getEpisodes();
                                    C7047n c7047n = AbstractC12248u1.f51752a;
                                    if (episodes != null) {
                                        if (episodes.intValue() <= 0) {
                                            episodes = interfaceC2717d;
                                        }
                                    }
                                    episodes = c2170m8.f7894c;
                                    if (episodes == null || episodes.intValue() <= 0) {
                                        episodes = interfaceC2717d;
                                    }
                                    if (episodes != null && !episodes.equals(media3.getEpisodes())) {
                                        i8++;
                                    }
                                    if (!AbstractC5444k.m9023c(episodes, media3.getEpisodes())) {
                                        media3 = Media.copy$default(media3, 0, null, null, null, null, null, null, null, null, episodes, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, 134217215, null);
                                    }
                                    Media media4 = media3;
                                    int i14 = c2170m8.f7896e;
                                    if (episodes == null || episodes.intValue() <= 0 || i14 <= (i9 = episodes.intValue())) {
                                        i9 = i14;
                                    }
                                    if (i9 != i14) {
                                        C3057n0 c3057n0 = C3057n0.f11008a;
                                        int id2 = media4.getId();
                                        ?? sb = new StringBuilder("MAL progress clamped malId=");
                                        AbstractC5147m.m8424C(sb, c2170m8.f7892a, " anilistId=", id2, " reported=");
                                        sb.append(i14);
                                        sb.append(" episodes=");
                                        sb.append(episodes);
                                        c3057n0.m5415e(sb.toString());
                                    }
                                    ?? mediaListEntry = new MediaListEntry(c2170m8.f7892a, i9, c2170m8.f7897f, c2170m8.f7895d, c2170m8.f7898g, media4, false, c2170m8.f7899h, 64, (AbstractC5439f) null);
                                    i10 = i8;
                                    interfaceC2717d2 = mediaListEntry;
                                }
                                if (interfaceC2717d2 != null) {
                                    arrayList22.add(interfaceC2717d2);
                                }
                                i8 = i10;
                            }
                            if (i8 > 0) {
                                AbstractC10303E.m16439C("MAL episode counts taken from MyAnimeList entries=", i8, C3057n0.f11008a);
                            }
                            return arrayList22;
                        }
                    }
                    return enumC2975a;
                }
            }
        }
        list = (List) m13216H;
        List list14 = list;
        ArrayList arrayList3 = new ArrayList(AbstractC1149r.m2354q0(list14, 10));
        Iterator it6 = list14.iterator();
        while (it6.hasNext()) {
            arrayList3.add(new Integer(((C2170M8) it6.next()).f7892a));
        }
        List m2295G02 = AbstractC1147p.m2295G0(arrayList3);
        int i15 = AbstractC10731i.f45674a;
        C10730h c10730h = new C10730h(10);
        List list15 = m2295G02;
        ArrayList arrayList4 = new ArrayList(AbstractC1149r.m2354q0(list15, 10));
        Iterator it7 = list15.iterator();
        while (it7.hasNext()) {
            arrayList4.add(AbstractC7635F.m13224e(interfaceC7631D, null, null, new C12223m0(c10730h, ((Number) it7.next()).intValue(), c12221l13, null), 3));
        }
        c12226n0.f51649w = list;
        c12226n0.f51648v = 2;
        m13225f = AbstractC7635F.m13225f(arrayList4, c12226n0);
    }
}
