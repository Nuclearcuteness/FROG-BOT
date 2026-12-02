package p300i5;

import com.anilili.data.model.Category;
import com.anilili.data.model.EpisodeItem;
import com.anilili.data.model.SourceVariant;
import com.anilili.data.model.SourcesResult;
import com.anilili.data.model.StreamItem;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p008B.AbstractC0203L;
import p041E6.C0911j;
import p050F6.AbstractC1124F;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1154w;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p241b7.C6434f;
import p349o.AbstractC10303E;
import p437y4.C12263z1;
import p437y4.EnumC12257x1;

/* renamed from: i5.F6 */
/* loaded from: classes3.dex */
public final class C7851F6 {

    /* renamed from: A */
    public final String f32261A;

    /* renamed from: B */
    public final String f32262B;

    /* renamed from: a */
    public final List f32263a;

    /* renamed from: b */
    public final int f32264b;

    /* renamed from: c */
    public final String f32265c;

    /* renamed from: d */
    public final Category f32266d;

    /* renamed from: e */
    public final SourceVariant f32267e;

    /* renamed from: f */
    public final List f32268f;

    /* renamed from: g */
    public final int f32269g;

    /* renamed from: h */
    public final SourcesResult f32270h;

    /* renamed from: i */
    public final StreamItem f32271i;

    /* renamed from: j */
    public final EnumC7890J5 f32272j;

    /* renamed from: k */
    public final EnumC7880I5 f32273k;

    /* renamed from: l */
    public final String f32274l;

    /* renamed from: m */
    public final String f32275m;

    /* renamed from: n */
    public final String f32276n;

    /* renamed from: o */
    public final Integer f32277o;

    /* renamed from: p */
    public final Integer f32278p;

    /* renamed from: q */
    public final String f32279q;

    /* renamed from: r */
    public final long f32280r;

    /* renamed from: s */
    public final boolean f32281s;

    /* renamed from: t */
    public final C8243u2 f32282t;

    /* renamed from: u */
    public final int f32283u;

    /* renamed from: v */
    public final String f32284v;

    /* renamed from: w */
    public final boolean f32285w;

    /* renamed from: x */
    public final boolean f32286x;

    /* renamed from: y */
    public final boolean f32287y;

    /* renamed from: z */
    public final Map f32288z;

    public C7851F6(List list, int i8, String str, Category category, SourceVariant sourceVariant, List list2, int i9, SourcesResult sourcesResult, StreamItem streamItem, EnumC7890J5 enumC7890J5, EnumC7880I5 enumC7880I5, String str2, String str3, String str4, Integer num, Integer num2, String str5, long j8, boolean z8, C8243u2 c8243u2, int i10, String str6, boolean z9, boolean z10, boolean z11, Map map, String str7, String str8) {
        AbstractC5444k.m9028h(list, "episodes");
        AbstractC5444k.m9028h(str, "provider");
        AbstractC5444k.m9028h(category, "category");
        AbstractC5444k.m9028h(sourceVariant, "sourceVariant");
        AbstractC5444k.m9028h(enumC7890J5, "skipTimingStatus");
        AbstractC5444k.m9028h(enumC7880I5, "skipReport");
        AbstractC5444k.m9028h(str2, "seriesTitle");
        AbstractC5444k.m9028h(str6, "preferredProvider");
        AbstractC5444k.m9028h(map, "capabilities");
        this.f32263a = list;
        this.f32264b = i8;
        this.f32265c = str;
        this.f32266d = category;
        this.f32267e = sourceVariant;
        this.f32268f = list2;
        this.f32269g = i9;
        this.f32270h = sourcesResult;
        this.f32271i = streamItem;
        this.f32272j = enumC7890J5;
        this.f32273k = enumC7880I5;
        this.f32274l = str2;
        this.f32275m = str3;
        this.f32276n = str4;
        this.f32277o = num;
        this.f32278p = num2;
        this.f32279q = str5;
        this.f32280r = j8;
        this.f32281s = z8;
        this.f32282t = c8243u2;
        this.f32283u = i10;
        this.f32284v = str6;
        this.f32285w = z9;
        this.f32286x = z10;
        this.f32287y = z11;
        this.f32288z = map;
        this.f32261A = str7;
        this.f32262B = str8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v23, types: [java.util.List] */
    /* renamed from: b */
    public static C7851F6 m13456b(C7851F6 c7851f6, List list, int i8, ArrayList arrayList, SourcesResult sourcesResult, StreamItem streamItem, EnumC7890J5 enumC7890J5, EnumC7880I5 enumC7880I5, long j8, C8243u2 c8243u2, int i9, String str, boolean z8, boolean z9, boolean z10, Map map, String str2, int i10) {
        String str3;
        long j9;
        String str4;
        String str5;
        List list2 = (i10 & 1) != 0 ? c7851f6.f32263a : list;
        int i11 = (i10 & 2) != 0 ? c7851f6.f32264b : i8;
        String str6 = c7851f6.f32265c;
        Category category = c7851f6.f32266d;
        SourceVariant sourceVariant = c7851f6.f32267e;
        ArrayList arrayList2 = (i10 & 32) != 0 ? c7851f6.f32268f : arrayList;
        int i12 = c7851f6.f32269g;
        SourcesResult sourcesResult2 = (i10 & 128) != 0 ? c7851f6.f32270h : sourcesResult;
        StreamItem streamItem2 = (i10 & 256) != 0 ? c7851f6.f32271i : streamItem;
        EnumC7890J5 enumC7890J52 = (i10 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) != 0 ? c7851f6.f32272j : enumC7890J5;
        EnumC7880I5 enumC7880I52 = (i10 & 1024) != 0 ? c7851f6.f32273k : enumC7880I5;
        String str7 = c7851f6.f32274l;
        String str8 = c7851f6.f32275m;
        String str9 = c7851f6.f32276n;
        Integer num = c7851f6.f32277o;
        Integer num2 = c7851f6.f32278p;
        String str10 = c7851f6.f32279q;
        if ((i10 & 131072) != 0) {
            str3 = str8;
            j9 = c7851f6.f32280r;
        } else {
            str3 = str8;
            j9 = j8;
        }
        boolean z11 = c7851f6.f32281s;
        C8243u2 c8243u22 = (i10 & 524288) != 0 ? c7851f6.f32282t : c8243u2;
        int i13 = (i10 & 1048576) != 0 ? c7851f6.f32283u : i9;
        String str11 = (i10 & 2097152) != 0 ? c7851f6.f32284v : str;
        boolean z12 = (i10 & 4194304) != 0 ? c7851f6.f32285w : z8;
        boolean z13 = (i10 & 8388608) != 0 ? c7851f6.f32286x : z9;
        boolean z14 = (i10 & 16777216) != 0 ? c7851f6.f32287y : z10;
        Map map2 = (i10 & 33554432) != 0 ? c7851f6.f32288z : map;
        if ((i10 & 67108864) != 0) {
            str4 = str9;
            str5 = c7851f6.f32261A;
        } else {
            str4 = str9;
            str5 = str2;
        }
        String str12 = c7851f6.f32262B;
        c7851f6.getClass();
        AbstractC5444k.m9028h(list2, "episodes");
        AbstractC5444k.m9028h(str6, "provider");
        AbstractC5444k.m9028h(category, "category");
        AbstractC5444k.m9028h(sourceVariant, "sourceVariant");
        AbstractC5444k.m9028h(sourcesResult2, "sources");
        AbstractC5444k.m9028h(enumC7890J52, "skipTimingStatus");
        AbstractC5444k.m9028h(enumC7880I52, "skipReport");
        AbstractC5444k.m9028h(str7, "seriesTitle");
        AbstractC5444k.m9028h(str11, "preferredProvider");
        AbstractC5444k.m9028h(map2, "capabilities");
        return new C7851F6(list2, i11, str6, category, sourceVariant, arrayList2, i12, sourcesResult2, streamItem2, enumC7890J52, enumC7880I52, str7, str3, str4, num, num2, str10, j9, z11, c8243u22, i13, str11, z12, z13, z14, map2, str5, str12);
    }

    /* renamed from: a */
    public final boolean m13457a(boolean z8) {
        if (!z8 || !m13464i()) {
            return m13461f();
        }
        int i8 = this.f32264b + 1;
        List list = this.f32263a;
        Iterable c6434f = new C6434f(i8, AbstractC1148q.m2344g0(list), 1);
        if (!(c6434f instanceof Collection) || !((Collection) c6434f).isEmpty()) {
            Iterator it = c6434f.iterator();
            while (it.hasNext()) {
                if (!((EpisodeItem) list.get(((AbstractC1124F) it).mo2221a())).getFiller()) {
                    return false;
                }
            }
        }
        C8243u2 c8243u2 = this.f32282t;
        if (c8243u2 == null) {
            return false;
        }
        Integer num = c8243u2.f35395c;
        return num == null || ((EpisodeItem) AbstractC1147p.m2307S0(list)).getNumber() >= ((double) num.intValue());
    }

    /* renamed from: c */
    public final int m13458c() {
        return this.f32269g;
    }

    /* renamed from: d */
    public final boolean m13459d() {
        if (!m13462g().getFiller()) {
            return false;
        }
        if (!m13457a(true)) {
            if (m13470o(true) == null) {
                return false;
            }
            if (!(!((EpisodeItem) this.f32263a.get(r1.intValue())).getFiller())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: e */
    public final Category m13460e() {
        return this.f32266d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7851F6)) {
            return false;
        }
        C7851F6 c7851f6 = (C7851F6) obj;
        return AbstractC5444k.m9023c(this.f32263a, c7851f6.f32263a) && this.f32264b == c7851f6.f32264b && AbstractC5444k.m9023c(this.f32265c, c7851f6.f32265c) && this.f32266d == c7851f6.f32266d && this.f32267e == c7851f6.f32267e && AbstractC5444k.m9023c(this.f32268f, c7851f6.f32268f) && this.f32269g == c7851f6.f32269g && AbstractC5444k.m9023c(this.f32270h, c7851f6.f32270h) && AbstractC5444k.m9023c(this.f32271i, c7851f6.f32271i) && this.f32272j == c7851f6.f32272j && this.f32273k == c7851f6.f32273k && AbstractC5444k.m9023c(this.f32274l, c7851f6.f32274l) && AbstractC5444k.m9023c(this.f32275m, c7851f6.f32275m) && AbstractC5444k.m9023c(this.f32276n, c7851f6.f32276n) && AbstractC5444k.m9023c(this.f32277o, c7851f6.f32277o) && AbstractC5444k.m9023c(this.f32278p, c7851f6.f32278p) && AbstractC5444k.m9023c(this.f32279q, c7851f6.f32279q) && this.f32280r == c7851f6.f32280r && this.f32281s == c7851f6.f32281s && AbstractC5444k.m9023c(this.f32282t, c7851f6.f32282t) && this.f32283u == c7851f6.f32283u && AbstractC5444k.m9023c(this.f32284v, c7851f6.f32284v) && this.f32285w == c7851f6.f32285w && this.f32286x == c7851f6.f32286x && this.f32287y == c7851f6.f32287y && AbstractC5444k.m9023c(this.f32288z, c7851f6.f32288z) && AbstractC5444k.m9023c(this.f32261A, c7851f6.f32261A) && AbstractC5444k.m9023c(this.f32262B, c7851f6.f32262B);
    }

    /* renamed from: f */
    public final boolean m13461f() {
        C8243u2 c8243u2;
        if (m13464i() || (c8243u2 = this.f32282t) == null) {
            return false;
        }
        return c8243u2.f35395c == null || m13462g().getNumber() >= ((double) c8243u2.f35395c.intValue());
    }

    /* renamed from: g */
    public final EpisodeItem m13462g() {
        return (EpisodeItem) this.f32263a.get(this.f32264b);
    }

    /* renamed from: h */
    public final boolean m13463h() {
        Set set = AbstractC7913L8.f32795a;
        List<C7994U7> list = this.f32268f;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (C7994U7 c7994u7 : list) {
            C12263z1 c12263z1 = C12263z1.f51811a;
            if (C12263z1.m19482j(c7994u7.f33519a) == EnumC12257x1.f51789m) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (this.f32270h.hashCode() + ((AbstractC10303E.m16462p((this.f32267e.hashCode() + ((this.f32266d.hashCode() + AbstractC0203L.m503d(((this.f32263a.hashCode() * 31) + this.f32264b) * 31, 31, this.f32265c)) * 31)) * 31, 31, this.f32268f) + this.f32269g) * 31)) * 31;
        StreamItem streamItem = this.f32271i;
        int m503d = AbstractC0203L.m503d((this.f32273k.hashCode() + ((this.f32272j.hashCode() + ((hashCode + (streamItem == null ? 0 : streamItem.hashCode())) * 31)) * 31)) * 31, 31, this.f32274l);
        String str = this.f32275m;
        int hashCode2 = (m503d + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f32276n;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.f32277o;
        int hashCode4 = (hashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f32278p;
        int hashCode5 = (hashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str3 = this.f32279q;
        int hashCode6 = str3 == null ? 0 : str3.hashCode();
        long j8 = this.f32280r;
        int i8 = (((((hashCode5 + hashCode6) * 31) + ((int) (j8 ^ (j8 >>> 32)))) * 31) + (this.f32281s ? 1231 : 1237)) * 31;
        C8243u2 c8243u2 = this.f32282t;
        int hashCode7 = (this.f32288z.hashCode() + ((((((AbstractC0203L.m503d((((i8 + (c8243u2 == null ? 0 : c8243u2.hashCode())) * 31) + this.f32283u) * 31, 31, this.f32284v) + (this.f32285w ? 1231 : 1237)) * 31) + (this.f32286x ? 1231 : 1237)) * 31) + (this.f32287y ? 1231 : 1237)) * 31)) * 31;
        String str4 = this.f32261A;
        int hashCode8 = (hashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f32262B;
        return hashCode8 + (str5 != null ? str5.hashCode() : 0);
    }

    /* renamed from: i */
    public final boolean m13464i() {
        return this.f32264b < AbstractC1148q.m2344g0(this.f32263a);
    }

    /* renamed from: j */
    public final List m13465j() {
        Set<Map.Entry> entrySet = this.f32288z.entrySet();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : entrySet) {
            C0911j c0911j = (C0911j) entry.getKey();
            C7910L5 c7910l5 = (C7910L5) entry.getValue();
            Category category = ((SourceVariant) c0911j.f3269n).getCategory();
            c7910l5.getClass();
            AbstractC5444k.m9028h(category, "category");
            AbstractC1154w.m2361v0(arrayList, category == Category.DUB ? c7910l5.f32786a : c7910l5.f32787b);
        }
        List<C7994U7> list = this.f32268f;
        ArrayList arrayList2 = new ArrayList();
        for (C7994U7 c7994u7 : list) {
            C12263z1 c12263z1 = C12263z1.f51811a;
            String m19473a = C12263z1.m19473a(c7994u7.f33519a);
            if (m19473a != null) {
                arrayList2.add(m19473a);
            }
        }
        return AbstractC1147p.m2323i1(AbstractC1147p.m2295G0(AbstractC1147p.m2317c1(arrayList, arrayList2)));
    }

    /* renamed from: k */
    public final SourceVariant m13466k() {
        Object obj;
        SourceVariant sourceVariant;
        List list = this.f32268f;
        List<C7994U7> list2 = list;
        boolean z8 = list2 instanceof Collection;
        SourceVariant sourceVariant2 = this.f32267e;
        String str = this.f32265c;
        if (!z8 || !list2.isEmpty()) {
            for (C7994U7 c7994u7 : list2) {
                if (AbstractC5444k.m9023c(c7994u7.f33519a, str) && c7994u7.f33523e == sourceVariant2) {
                    return sourceVariant2;
                }
            }
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (AbstractC5444k.m9023c(((C7994U7) obj).f33519a, str)) {
                break;
            }
        }
        C7994U7 c7994u72 = (C7994U7) obj;
        return (c7994u72 == null || (sourceVariant = c7994u72.f33523e) == null) ? sourceVariant2 : sourceVariant;
    }

    /* renamed from: l */
    public final String m13467l() {
        return this.f32265c;
    }

    /* renamed from: m */
    public final String m13468m() {
        return this.f32274l;
    }

    /* renamed from: n */
    public final List m13469n() {
        return this.f32268f;
    }

    /* renamed from: o */
    public final Integer m13470o(boolean z8) {
        Object obj;
        if (!m13464i()) {
            return null;
        }
        int i8 = this.f32264b;
        if (!z8) {
            return Integer.valueOf(i8 + 1);
        }
        List list = this.f32263a;
        Iterator it = new C6434f(i8 + 1, AbstractC1148q.m2344g0(list), 1).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (!((EpisodeItem) list.get(((Number) obj).intValue())).getFiller()) {
                break;
            }
        }
        Integer num = (Integer) obj;
        if (num != null) {
            return num;
        }
        Integer valueOf = Integer.valueOf(i8 + 1);
        if (m13457a(true)) {
            return null;
        }
        return valueOf;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WatchData(episodes=");
        sb.append(this.f32263a);
        sb.append(", currentIndex=");
        sb.append(this.f32264b);
        sb.append(", provider=");
        sb.append(this.f32265c);
        sb.append(", category=");
        sb.append(this.f32266d);
        sb.append(", sourceVariant=");
        sb.append(this.f32267e);
        sb.append(", sourceOptions=");
        sb.append(this.f32268f);
        sb.append(", anilistId=");
        sb.append(this.f32269g);
        sb.append(", sources=");
        sb.append(this.f32270h);
        sb.append(", chosenStream=");
        sb.append(this.f32271i);
        sb.append(", skipTimingStatus=");
        sb.append(this.f32272j);
        sb.append(", skipReport=");
        sb.append(this.f32273k);
        sb.append(", seriesTitle=");
        sb.append(this.f32274l);
        sb.append(", artworkUrl=");
        sb.append(this.f32275m);
        sb.append(", seriesFormat=");
        sb.append(this.f32276n);
        sb.append(", averageScore=");
        sb.append(this.f32277o);
        sb.append(", popularity=");
        sb.append(this.f32278p);
        sb.append(", description=");
        sb.append(this.f32279q);
        sb.append(", startPositionMs=");
        sb.append(this.f32280r);
        sb.append(", autoAdvanced=");
        sb.append(this.f32281s);
        sb.append(", nextSeason=");
        sb.append(this.f32282t);
        sb.append(", playbackGeneration=");
        sb.append(this.f32283u);
        sb.append(", preferredProvider=");
        sb.append(this.f32284v);
        sb.append(", isResolving=");
        sb.append(this.f32285w);
        sb.append(", isLoadingMoreSources=");
        sb.append(this.f32286x);
        sb.append(", isRetryingMiruro=");
        sb.append(this.f32287y);
        sb.append(", capabilities=");
        sb.append(this.f32288z);
        sb.append(", notice=");
        sb.append(this.f32261A);
        sb.append(", countryOfOrigin=");
        return AbstractC5147m.m8448s(sb, this.f32262B, ")");
    }
}
