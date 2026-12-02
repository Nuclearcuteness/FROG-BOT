package p437y4;

import com.anilili.data.model.Category;
import com.anilili.data.model.SourceVariant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import p039E4.C0801D;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p349o.AbstractC10303E;
import p442z0.AbstractC12295c;

/* renamed from: y4.z1 */
/* loaded from: classes.dex */
public final class C12263z1 {

    /* renamed from: a */
    public static final C12263z1 f51811a = new C12263z1();

    /* renamed from: b */
    public static final Set f51812b;

    /* renamed from: c */
    public static final Set f51813c;

    /* renamed from: d */
    public static final Object f51814d;

    /* renamed from: e */
    public static final List f51815e;

    /* renamed from: f */
    public static final Object f51816f;

    /* renamed from: g */
    public static final Set f51817g;

    /* renamed from: h */
    public static final Map f51818h;

    /* renamed from: i */
    public static final Set f51819i;

    /* renamed from: j */
    public static final Set f51820j;

    /* renamed from: k */
    public static final Set f51821k;

    /* renamed from: l */
    public static final Set f51822l;

    /* renamed from: m */
    public static final List f51823m;

    /* renamed from: n */
    public static final Set f51824n;

    /* renamed from: o */
    public static final List f51825o;

    /* renamed from: p */
    public static final List f51826p;

    /* renamed from: q */
    public static final ArrayList f51827q;

    /* renamed from: r */
    public static final Set f51828r;

    static {
        List m2345h0 = AbstractC1148q.m2345h0("bee", "sun", "pewe", "hop", "ally", "kiwi", "moo", "bonk", "knob", "nun", "bun", "cog", "twin", "telli");
        Set m2244W = AbstractC1130L.m2244W("nun", "bun", "twin", "cog", "telli");
        f51812b = m2244W;
        AbstractC1125G.m2226e0(new C0911j("nun", "ally"), new C0911j("bun", "bee"), new C0911j("twin", "bonk"), new C0911j("cog", "moo"));
        Set m19518M = AbstractC12295c.m19518M("twin");
        f51813c = m19518M;
        SourceVariant sourceVariant = SourceVariant.SOFT_SUB;
        SourceVariant sourceVariant2 = SourceVariant.HARD_SUB;
        f51814d = AbstractC1125G.m2226e0(new C0911j("bonk", AbstractC1148q.m2345h0(sourceVariant, sourceVariant2)), new C0911j("kiwi", AbstractC4759u.m7871M(sourceVariant2)), new C0911j("hop", AbstractC4759u.m7871M(sourceVariant)), new C0911j("ally", AbstractC4759u.m7871M(sourceVariant2)), new C0911j("pewe", AbstractC4759u.m7871M(sourceVariant2)), new C0911j("bee", AbstractC4759u.m7871M(sourceVariant)), new C0911j("moo", AbstractC4759u.m7871M(sourceVariant2)), new C0911j("nun", AbstractC4759u.m7871M(sourceVariant2)), new C0911j("bun", AbstractC4759u.m7871M(sourceVariant)), new C0911j("twin", AbstractC1148q.m2345h0(sourceVariant2, sourceVariant)), new C0911j("cog", AbstractC4759u.m7871M(sourceVariant2)), new C0911j("telli", AbstractC4759u.m7871M(sourceVariant2)), new C0911j("sun", AbstractC4759u.m7871M(sourceVariant)), new C0911j("knob", AbstractC4759u.m7871M(sourceVariant2)));
        AbstractC1130L.m2244W("bonk", "kiwi", "ally", "moo");
        List m2345h02 = AbstractC1148q.m2345h0("anipm", "anichan", "zoko", "animepahe", "rareanimes", "anidbapp", "animeheaven", "xfdm", "animeonsen", "anikoto", "kaa", "allanime", "animekai", "reanime", "anizone", "animegg", "anineko", "2dhive", "recloud", "animedekho", "toonhub", "uniquestream", "animekhor", "kartoons", "animeav1", "rift", "hanime", "hentaihaven", "hstream");
        f51815e = m2345h02;
        f51816f = AbstractC1125G.m2226e0(new C0911j("animeav1", "Spanish"), new C0911j("kartoons", "Hindi"), new C0911j("rift", "Arabic"));
        f51817g = AbstractC12295c.m19518M("kartoons");
        f51818h = AbstractC10303E.m16471y("animekhor", "CN");
        f51819i = AbstractC1130L.m2244W("hanime", "hentaihaven", "hstream");
        f51820j = AbstractC1130L.m2244W("reanime", "animepahe", "hanime");
        f51821k = AbstractC1130L.m2244W("reanime", "kaa");
        f51822l = AbstractC12295c.m19518M("kaa");
        List m2345h03 = AbstractC1148q.m2345h0("anikoto", "anipm", "zoko");
        f51823m = m2345h03;
        f51824n = AbstractC1130L.m2241T(AbstractC1130L.m2242U(AbstractC1130L.m2242U(AbstractC1147p.m2337w1(AbstractC1147p.m2316b1(m2345h0, m2244W)), m19518M), m2345h03), AbstractC12295c.m19518M("zoko"));
        List m2345h04 = AbstractC1148q.m2345h0("bee", "anichan", "anikoto", "animepahe", "xfdm");
        f51825o = m2345h04;
        f51826p = m2345h04;
        List list = m2345h04;
        ArrayList m2317c1 = AbstractC1147p.m2317c1(m2345h0, m2345h02);
        ArrayList arrayList = new ArrayList();
        int size = m2317c1.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = m2317c1.get(i8);
            i8++;
            if (!f51826p.contains((String) obj)) {
                arrayList.add(obj);
            }
        }
        f51827q = AbstractC1147p.m2317c1(list, AbstractC1147p.m2324j1(arrayList, new C0801D(2)));
        f51828r = AbstractC12295c.m19518M("onepace");
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map] */
    /* renamed from: a */
    public static String m19473a(String str) {
        AbstractC5444k.m9028h(str, "provider");
        ?? r02 = f51816f;
        String lowerCase = str.toLowerCase(Locale.ROOT);
        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
        return (String) r02.get(lowerCase);
    }

    /* renamed from: b */
    public static Category m19474b(String str, Category category) {
        AbstractC5444k.m9028h(str, "provider");
        AbstractC5444k.m9028h(category, "category");
        if (category == Category.DUB) {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
            if (f51822l.contains(lowerCase)) {
                return Category.SUB;
            }
        }
        return category;
    }

    /* renamed from: c */
    public static List m19475c(List list, Set set) {
        AbstractC5444k.m9028h(list, "providers");
        AbstractC5444k.m9028h(set, "disabled");
        if (set.isEmpty()) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            String lowerCase = ((String) obj).toLowerCase(Locale.ROOT);
            AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
            if (!set.contains(lowerCase)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: d */
    public static boolean m19476d(String str) {
        AbstractC5444k.m9028h(str, "provider");
        return f51819i.contains(str);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /* renamed from: e */
    public static String m19477e(String str) {
        AbstractC5444k.m9028h(str, "provider");
        switch (str.hashCode()) {
            case -1320391303:
                if (str.equals("onepace")) {
                    return "One Pace";
                }
                break;
            case -1140028133:
                if (str.equals("toonhub")) {
                    return "ToonHub4u";
                }
                break;
            case -1014802015:
                if (str.equals("rareanimes")) {
                    return "RareAnimes";
                }
                break;
            case -857227474:
                if (str.equals("anichan")) {
                    return "AniChan";
                }
                break;
            case -803502969:
                if (str.equals("anidbapp")) {
                    return "AniDB App";
                }
                break;
            case -795101784:
                if (str.equals("animeav1")) {
                    return "AnimeAV1 (Español)";
                }
                break;
            case -795092769:
                if (str.equals("animekai")) {
                    return "AnimeKai";
                }
                break;
            case 105931:
                if (str.equals("kaa")) {
                    return "KickAssAnime";
                }
                break;
            case 3500357:
                if (str.equals("rift")) {
                    return "AnimeRift (Arabic)";
                }
                break;
            case 3676151:
                if (str.equals("xfdm")) {
                    return "Lili";
                }
                break;
            case 53641103:
                if (str.equals("animeheaven")) {
                    return "AnimeHeaven";
                }
                break;
            case 92962590:
                if (str.equals("anibd")) {
                    return "AniBD";
                }
                break;
            case 92963033:
                if (str.equals("anipm")) {
                    return "Ani.pm";
                }
                break;
            case 413687453:
                if (str.equals("animedekho")) {
                    return "AnimeDekho";
                }
                break;
            case 424121897:
                if (str.equals("animeonsen")) {
                    return "AnimeOnsen";
                }
                break;
            case 1064924605:
                if (str.equals("kartoons")) {
                    return "Kartoons (Hindi)";
                }
                break;
            case 1082505186:
                if (str.equals("recloud")) {
                    return "ReCloud";
                }
                break;
            case 1121934964:
                if (str.equals("animekhor")) {
                    return "AnimeKhor";
                }
                break;
            case 1122076962:
                if (str.equals("animepahe")) {
                    return "AnimePahe";
                }
                break;
            case 1180564113:
                if (str.equals("uniquestream")) {
                    return "UniqueStream";
                }
                break;
            case 1214079464:
                if (str.equals("hstream")) {
                    return "HStream";
                }
                break;
            case 1527012578:
                if (str.equals("2dhive")) {
                    return "2Dhive";
                }
                break;
            case 1772290043:
                if (str.equals("hentaihaven")) {
                    return "Hentai Haven";
                }
                break;
            case 1799938931:
                if (str.equals("allanime")) {
                    return "MKissa (AllAnime)";
                }
                break;
        }
        if (str.length() <= 0) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        String valueOf = String.valueOf(str.charAt(0));
        AbstractC5444k.m9026f(valueOf, "null cannot be cast to non-null type java.lang.String");
        String upperCase = valueOf.toUpperCase(Locale.ROOT);
        AbstractC5444k.m9027g(upperCase, "toUpperCase(...)");
        sb.append((Object) upperCase);
        String substring = str.substring(1);
        AbstractC5444k.m9027g(substring, "substring(...)");
        sb.append(substring);
        return sb.toString();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Map] */
    /* renamed from: f */
    public static String m19478f(String str) {
        Object obj;
        Iterator it = f51816f.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (AbstractC7056w.m12384B0((String) ((Map.Entry) obj).getValue(), str, true)) {
                break;
            }
        }
        Map.Entry entry = (Map.Entry) obj;
        if (entry != null) {
            return (String) entry.getKey();
        }
        return null;
    }

    /* renamed from: g */
    public static List m19479g(String str, List list) {
        AbstractC5444k.m9028h(list, "providers");
        if (str == null || AbstractC7049p.m12354c1(str)) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            String str2 = (String) f51818h.get((String) obj);
            if (str2 == null ? true : str2.equalsIgnoreCase(str)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: h */
    public static ArrayList m19480h(boolean z8) {
        ArrayList arrayList = f51827q;
        if (!z8) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            if (!m19476d((String) obj)) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    /* renamed from: i */
    public static int m19481i(String str) {
        AbstractC5444k.m9028h(str, "provider");
        int indexOf = f51827q.indexOf(str);
        if (indexOf >= 0) {
            return indexOf;
        }
        return Integer.MAX_VALUE;
    }

    /* renamed from: j */
    public static EnumC12257x1 m19482j(String str) {
        AbstractC5444k.m9028h(str, "provider");
        return (f51815e.contains(str) || f51828r.contains(str)) ? EnumC12257x1.f51790n : EnumC12257x1.f51789m;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, java.util.Map] */
    /* renamed from: k */
    public static List m19483k(String str, Category category) {
        AbstractC5444k.m9028h(str, "provider");
        AbstractC5444k.m9028h(category, "category");
        if (category == Category.DUB) {
            return AbstractC4759u.m7871M(SourceVariant.DUB);
        }
        if (m19482j(str) == EnumC12257x1.f51790n) {
            return AbstractC4759u.m7871M(SourceVariant.GENERIC_SUB);
        }
        ?? r22 = f51814d;
        String lowerCase = str.toLowerCase(Locale.ROOT);
        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
        List list = (List) r22.get(lowerCase);
        return list == null ? AbstractC4759u.m7871M(SourceVariant.HARD_SUB) : list;
    }

    /* renamed from: l */
    public static boolean m19484l(String str) {
        AbstractC5444k.m9028h(str, "provider");
        return !f51812b.contains(str) || f51813c.contains(str);
    }
}
