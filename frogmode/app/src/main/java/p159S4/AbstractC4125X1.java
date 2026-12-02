package p159S4;

import com.anilili.data.model.FuzzyDate;
import com.anilili.data.model.Media;
import com.anilili.data.model.MediaRelationEdge;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import p008B.AbstractC0203L;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.C1144m;
import p129P.AbstractC3488b;
import p195W6.AbstractC5444k;
import p259d7.AbstractC6904o;
import p259d7.C6899j;
import p349o.AbstractC10303E;
import p437y4.AbstractC12248u1;

/* renamed from: S4.X1 */
/* loaded from: classes3.dex */
public abstract class AbstractC4125X1 {

    /* renamed from: a */
    public static final Set f15242a = AbstractC1130L.m2244W("PREQUEL", "SEQUEL", "PARENT", "SIDE_STORY", "SUMMARY", "ALTERNATIVE", "SPIN_OFF", "COMPILATION", "CONTAINS");

    /* renamed from: b */
    public static final Set f15243b = AbstractC1130L.m2244W("PREQUEL", "SEQUEL");

    /* renamed from: c */
    public static final Set f15244c = AbstractC1130L.m2244W("TV", "TV_SHORT", "MOVIE", "SPECIAL", "OVA", "ONA");

    /* renamed from: a */
    public static final ArrayList m7327a(Media media, List list, ArrayList arrayList, boolean z8) {
        Media node;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(Integer.valueOf(media.getId()), media);
        List<Media> list2 = list;
        for (Media media2 : list2) {
            linkedHashMap.put(Integer.valueOf(media2.getId()), media2);
        }
        HashMap hashMap = new HashMap();
        C6899j c6899j = new C6899j(AbstractC6904o.m12212y0(AbstractC6904o.m12213z0(media), AbstractC1147p.m2292D0(list2)));
        while (c6899j.hasNext()) {
            for (MediaRelationEdge mediaRelationEdge : ((Media) c6899j.next()).getRelations().getEdges()) {
                String relationType = mediaRelationEdge.getRelationType();
                if (relationType != null && f15242a.contains(relationType) && (node = mediaRelationEdge.getNode()) != null && (!z8 || !node.isAdult())) {
                    boolean containsKey = linkedHashMap.containsKey(Integer.valueOf(node.getId()));
                    if (containsKey || AbstractC1147p.m2294F0(f15244c, node.getFormat())) {
                        if (!containsKey) {
                            linkedHashMap.put(Integer.valueOf(node.getId()), node);
                        }
                        if (!f15243b.contains(relationType) && !hashMap.containsKey(Integer.valueOf(node.getId()))) {
                            hashMap.put(Integer.valueOf(node.getId()), AbstractC4167m0.m7369z(relationType));
                        }
                    }
                }
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(arrayList, 10));
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            arrayList2.add(Integer.valueOf(((Media) obj).getId()));
        }
        List m2295G0 = AbstractC1147p.m2295G0(arrayList2);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : m2295G0) {
            if (linkedHashMap.containsKey(Integer.valueOf(((Number) obj2).intValue()))) {
                arrayList3.add(obj2);
            }
        }
        HashSet m2330p1 = AbstractC1147p.m2330p1(arrayList3);
        ArrayList arrayList4 = new ArrayList(AbstractC1149r.m2354q0(arrayList3, 10));
        int size2 = arrayList3.size();
        int i9 = 0;
        while (i9 < size2) {
            Object obj3 = arrayList3.get(i9);
            i9++;
            arrayList4.add((Media) AbstractC1125G.m2222a0(Integer.valueOf(((Number) obj3).intValue()), linkedHashMap));
        }
        C1144m c1144m = new C1144m(arrayList4);
        Collection values = linkedHashMap.values();
        AbstractC5444k.m9027g(values, "<get-values>(...)");
        List<Media> m2324j1 = AbstractC1147p.m2324j1(values, AbstractC12248u1.f51755d);
        ArrayList arrayList5 = new ArrayList(AbstractC1149r.m2354q0(m2324j1, 10));
        for (Media media3 : m2324j1) {
            if (m2330p1.contains(Integer.valueOf(media3.getId()))) {
                media3 = (Media) c1144m.removeFirst();
            }
            arrayList5.add(media3);
        }
        ArrayList arrayList6 = new ArrayList(AbstractC1149r.m2354q0(arrayList5, 10));
        int size3 = arrayList5.size();
        int i10 = 0;
        int i11 = 0;
        while (i11 < size3) {
            Object obj4 = arrayList5.get(i11);
            i11++;
            int i12 = i10 + 1;
            if (i10 < 0) {
                AbstractC1148q.m2353p0();
                throw null;
            }
            Media media4 = (Media) obj4;
            int indexOf = arrayList2.indexOf(Integer.valueOf(media4.getId()));
            EnumC4122W1 enumC4122W1 = indexOf >= 0 ? EnumC4122W1.f15223n : AbstractC5444k.m9023c(media4.getFormat(), "MOVIE") ? EnumC4122W1.f15224o : AbstractC5444k.m9023c(media4.getFormat(), "OVA") ? EnumC4122W1.f15225p : AbstractC5444k.m9023c(media4.getFormat(), "SPECIAL") ? EnumC4122W1.f15226q : EnumC4122W1.f15227r;
            Integer valueOf = (indexOf < 0 || arrayList2.size() <= 1) ? null : Integer.valueOf(indexOf + 1);
            String str = (String) hashMap.get(Integer.valueOf(media4.getId()));
            arrayList6.add(new C4119V1(media4, enumC4122W1, i12, valueOf, (str == null || enumC4122W1 == EnumC4122W1.f15223n) ? null : str, media4.getId() == media.getId()));
            i10 = i12;
        }
        return arrayList6;
    }

    /* renamed from: b */
    public static final String m7328b(C4119V1 c4119v1) {
        AbstractC5444k.m9028h(c4119v1, "<this>");
        return AbstractC1147p.m2306R0(AbstractC1147p.m2317c1(AbstractC1148q.m2347j0(c4119v1.f15207e), m7331e(c4119v1.f15203a)), " · ", null, null, 0, null, null, 62);
    }

    /* renamed from: c */
    public static final String m7329c(C4119V1 c4119v1) {
        String m16467u;
        AbstractC5444k.m9028h(c4119v1, "<this>");
        Integer num = c4119v1.f15206d;
        if (num != null && (m16467u = AbstractC10303E.m16467u(num.intValue(), "Season ")) != null) {
            return m16467u;
        }
        String format = c4119v1.f15203a.getFormat();
        if (format != null) {
            return AbstractC4167m0.m7369z(format);
        }
        return null;
    }

    /* renamed from: d */
    public static final String m7330d(C4119V1 c4119v1) {
        AbstractC5444k.m9028h(c4119v1, "<this>");
        String m7329c = m7329c(c4119v1);
        String m7328b = m7328b(c4119v1);
        if (m7328b.length() <= 0) {
            m7328b = null;
        }
        return AbstractC1147p.m2306R0(AbstractC1145n.m2276j0(new String[]{m7329c, m7328b}), " · ", null, null, 0, null, null, 62);
    }

    /* renamed from: e */
    public static final ArrayList m7331e(Media media) {
        Integer seasonYear = media.getSeasonYear();
        String str = null;
        if (seasonYear == null) {
            FuzzyDate startDate = media.getStartDate();
            seasonYear = startDate != null ? startDate.getYear() : null;
        }
        String num = seasonYear != null ? seasonYear.toString() : null;
        Integer episodes = media.getEpisodes();
        if (episodes != null) {
            if (episodes.intValue() <= 1 || AbstractC3488b.m6374O(media.getFormat())) {
                episodes = null;
            }
            if (episodes != null) {
                str = AbstractC0203L.m511l(episodes.intValue(), " eps");
            }
        }
        return AbstractC1145n.m2276j0(new String[]{num, str});
    }
}
