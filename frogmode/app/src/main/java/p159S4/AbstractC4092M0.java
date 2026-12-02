package p159S4;

import com.anilili.data.model.EpisodeItem;
import com.anilili.data.model.EpisodeMetadata;
import com.anilili.data.model.EpisodeMetadataKt;
import com.anilili.data.model.Media;
import com.anilili.data.model.NextAiringEpisode;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p050F6.C1157z;
import p091K4.C2090Gc;
import p091K4.C2211P7;
import p188W.AbstractC5147m;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p241b7.C6433e;
import p241b7.C6434f;
import p266e7.AbstractC7049p;
import p304j$.time.LocalDate;
import p333m0.AbstractC10102f;
import p437y4.C12221l1;

/* renamed from: S4.M0 */
/* loaded from: classes.dex */
public abstract class AbstractC4092M0 {

    /* renamed from: a */
    public static final Set f15004a = AbstractC1130L.m2244W("TV", "TV_SHORT", "ONA");

    /* renamed from: a */
    public static final C2090Gc m7262a(int i8) {
        C12221l1 c12221l1 = AbstractC10102f.f43269a;
        if (c12221l1 != null) {
            if (c12221l1 == null) {
                AbstractC5444k.m9032l("repository");
                throw null;
            }
            C2211P7 c2211p7 = c12221l1.f51594g;
            LinkedHashMap linkedHashMap = c2211p7.f8043g;
            if (linkedHashMap == null) {
                c2211p7.m4376d();
                linkedHashMap = c2211p7.f8043g;
            }
            if (linkedHashMap != null) {
                return (C2090Gc) linkedHashMap.get(Integer.valueOf(i8));
            }
        }
        return null;
    }

    /* renamed from: b */
    public static final List m7263b(Media media) {
        Integer num;
        int intValue;
        Integer episode;
        if (m7266e(media)) {
            return C1157z.f3959m;
        }
        NextAiringEpisode nextAiringEpisode = media.getNextAiringEpisode();
        if (nextAiringEpisode == null || (episode = nextAiringEpisode.getEpisode()) == null) {
            num = null;
        } else {
            int intValue2 = episode.intValue() - 1;
            if (intValue2 < 0) {
                intValue2 = 0;
            }
            num = Integer.valueOf(intValue2);
        }
        if (num != null && media.getEpisodes() != null) {
            intValue = Math.min(num.intValue(), media.getEpisodes().intValue());
        } else if (num != null) {
            intValue = num.intValue();
        } else {
            Integer episodes = media.getEpisodes();
            intValue = episodes != null ? episodes.intValue() : 0;
        }
        C6434f c6434f = new C6434f(1, intValue >= 0 ? intValue : 0, 1);
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(c6434f, 10));
        C6433e it = c6434f.iterator();
        while (it.f25940o) {
            double mo2221a = it.mo2221a();
            arrayList.add(new EpisodeItem(m7264c(mo2221a, media.getId()), mo2221a, (String) null, (String) null, false, (String) null, (String) null, (Integer) null, (Double) null, false, (Long) null, 2016, (AbstractC5439f) null));
        }
        return arrayList;
    }

    /* renamed from: c */
    public static final String m7264c(double d8, int i8) {
        return "anilist:" + i8 + ":" + (d8 % 1.0d == 0.0d ? String.valueOf((int) d8) : String.valueOf(d8));
    }

    /* renamed from: d */
    public static final boolean m7265d(Media media) {
        return !m7266e(media) && media.getEpisodes() == null && media.getNextAiringEpisode() == null;
    }

    /* renamed from: e */
    public static final boolean m7266e(Media media) {
        AbstractC5444k.m9028h(media, "<this>");
        return AbstractC5444k.m9023c(media.getStatus(), "NOT_YET_RELEASED");
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x011d, code lost:
    
        if (r7 == null) goto L70;
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01ab A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x017a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00fe  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final List m7267f(int i8, List list, List list2) {
        boolean z8;
        boolean z9;
        String distinctTitle;
        String still;
        String airDate;
        String overview;
        Integer runtime;
        Double rating;
        String m7268g;
        Double d8;
        String m7268g2;
        AbstractC5444k.m9028h(list, "base");
        AbstractC5444k.m9028h(list2, "meta");
        if (list2.isEmpty()) {
            return list;
        }
        List list3 = list2;
        int m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(list3, 10));
        if (m2224c0 < 16) {
            m2224c0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(m2224c0);
        for (Object obj : list3) {
            linkedHashMap.put(Double.valueOf(((EpisodeMetadata) obj).getNumber()), obj);
        }
        int i9 = 0;
        if (list.isEmpty()) {
            LocalDate now = LocalDate.now();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list3) {
                EpisodeMetadata episodeMetadata = (EpisodeMetadata) obj2;
                if (episodeMetadata.getNumber() >= 1.0d) {
                    LocalDate episodeAirDate = EpisodeMetadataKt.episodeAirDate(episodeMetadata.getAirDate());
                    if (!(episodeAirDate != null && episodeAirDate.isAfter(now))) {
                        z8 = true;
                        if (!z8) {
                            arrayList.add(obj2);
                        }
                    }
                }
                z8 = false;
                if (!z8) {
                }
            }
            HashSet hashSet = new HashSet();
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            while (i9 < size) {
                Object obj3 = arrayList.get(i9);
                i9++;
                if (hashSet.add(Double.valueOf(((EpisodeMetadata) obj3).getNumber()))) {
                    arrayList2.add(obj3);
                }
            }
            List<EpisodeMetadata> m2324j1 = AbstractC1147p.m2324j1(arrayList2, new C4080I0());
            ArrayList arrayList3 = new ArrayList(AbstractC1149r.m2354q0(m2324j1, 10));
            for (EpisodeMetadata episodeMetadata2 : m2324j1) {
                double number = episodeMetadata2.getNumber();
                arrayList3.add(new EpisodeItem(m7264c(number, i8), number, episodeMetadata2.getTitle(), episodeMetadata2.getStill(), false, episodeMetadata2.getAirDate(), episodeMetadata2.getOverview(), episodeMetadata2.getRuntime(), episodeMetadata2.getRating(), false, (Long) null, 1536, (AbstractC5439f) null));
            }
            return arrayList3;
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it = list3.iterator();
        while (true) {
            C0911j c0911j = null;
            if (!it.hasNext()) {
                break;
            }
            EpisodeMetadata episodeMetadata3 = (EpisodeMetadata) it.next();
            String title = episodeMetadata3.getTitle();
            if (title != null && (m7268g2 = m7268g(title)) != null) {
                if (m7268g2.length() <= 0) {
                    m7268g2 = null;
                }
                if (m7268g2 != null) {
                    c0911j = new C0911j(m7268g2, Double.valueOf(episodeMetadata3.getNumber()));
                }
            }
            if (c0911j != null) {
                arrayList4.add(c0911j);
            }
        }
        Map m2232k0 = AbstractC1125G.m2232k0(arrayList4);
        List<EpisodeItem> list4 = list;
        ArrayList arrayList5 = new ArrayList(AbstractC1149r.m2354q0(list4, 10));
        for (EpisodeItem episodeItem : list4) {
            EpisodeMetadata episodeMetadata4 = (EpisodeMetadata) linkedHashMap.get(Double.valueOf(episodeItem.getNumber()));
            if (episodeMetadata4 != null) {
                String distinctTitle2 = episodeItem.getDistinctTitle();
                if (distinctTitle2 != null && (m7268g = m7268g(distinctTitle2)) != null) {
                    if (m7268g.length() <= 0) {
                        m7268g = null;
                    }
                    if (m7268g != null && (d8 = (Double) m2232k0.get(m7268g)) != null) {
                        z9 = !(d8.doubleValue() == episodeItem.getNumber());
                        if (z9) {
                            distinctTitle = episodeItem.getDistinctTitle();
                            if (distinctTitle == null && (distinctTitle = episodeMetadata4.getTitle()) == null) {
                                distinctTitle = episodeItem.getTitle();
                            }
                        } else {
                            distinctTitle = episodeMetadata4.getTitle();
                        }
                        String str = distinctTitle;
                        still = episodeMetadata4.getStill();
                        if (still != null) {
                            if (AbstractC7049p.m12354c1(still)) {
                                still = null;
                            }
                        }
                        still = episodeItem.getImage();
                        String str2 = still;
                        airDate = episodeMetadata4.getAirDate();
                        if (airDate == null) {
                            airDate = episodeItem.getAirDate();
                        }
                        String str3 = airDate;
                        overview = episodeMetadata4.getOverview();
                        if (overview == null) {
                            overview = episodeItem.getOverview();
                        }
                        String str4 = overview;
                        runtime = episodeMetadata4.getRuntime();
                        if (runtime == null) {
                            runtime = episodeItem.getRuntime();
                        }
                        Integer num = runtime;
                        rating = episodeMetadata4.getRating();
                        if (rating == null) {
                            rating = episodeItem.getRating();
                        }
                        episodeItem = EpisodeItem.copy$default(episodeItem, null, 0.0d, str, str2, false, str3, str4, num, rating, false, null, 1555, null);
                    }
                }
                z9 = false;
                if (z9) {
                }
                String str5 = distinctTitle;
                still = episodeMetadata4.getStill();
                if (still != null) {
                }
                still = episodeItem.getImage();
                String str22 = still;
                airDate = episodeMetadata4.getAirDate();
                if (airDate == null) {
                }
                String str32 = airDate;
                overview = episodeMetadata4.getOverview();
                if (overview == null) {
                }
                String str42 = overview;
                runtime = episodeMetadata4.getRuntime();
                if (runtime == null) {
                }
                Integer num2 = runtime;
                rating = episodeMetadata4.getRating();
                if (rating == null) {
                }
                episodeItem = EpisodeItem.copy$default(episodeItem, null, 0.0d, str5, str22, false, str32, str42, num2, rating, false, null, 1555, null);
            }
            arrayList5.add(episodeItem);
        }
        return arrayList5;
    }

    /* renamed from: g */
    public static final String m7268g(String str) {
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

    /* renamed from: h */
    public static final ArrayList m7269h(List list, Media media) {
        Integer num;
        C4083J0 c4083j0 = C4083J0.f14964u;
        C2090Gc c2090Gc = (C2090Gc) c4083j0.mo350c(Integer.valueOf(media.getId()));
        ArrayList arrayList = null;
        if (c2090Gc != null && c2090Gc.f7584b != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Media media2 = (Media) it.next();
                C2090Gc c2090Gc2 = (C2090Gc) c4083j0.mo350c(Integer.valueOf(media2.getId()));
                C0911j c0911j = (c2090Gc2 != null && c2090Gc2.f7583a == c2090Gc.f7583a && (num = c2090Gc2.f7584b) != null && num.intValue() >= 1) ? new C0911j(num, media2) : null;
                if (c0911j != null) {
                    arrayList2.add(c0911j);
                }
            }
            if (!arrayList2.isEmpty()) {
                int size = arrayList2.size();
                int i8 = 0;
                int i9 = 0;
                while (true) {
                    if (i9 >= size) {
                        break;
                    }
                    Object obj = arrayList2.get(i9);
                    i9++;
                    if (((Media) ((C0911j) obj).f3269n).getId() == media.getId()) {
                        List m2324j1 = AbstractC1147p.m2324j1(arrayList2, new C4089L0());
                        ArrayList arrayList3 = new ArrayList(AbstractC1149r.m2354q0(m2324j1, 10));
                        Iterator it2 = m2324j1.iterator();
                        while (it2.hasNext()) {
                            arrayList3.add((Media) ((C0911j) it2.next()).f3269n);
                        }
                        HashSet hashSet = new HashSet();
                        ArrayList arrayList4 = new ArrayList();
                        int size2 = arrayList3.size();
                        while (i8 < size2) {
                            Object obj2 = arrayList3.get(i8);
                            i8++;
                            if (hashSet.add(Integer.valueOf(((Media) obj2).getId()))) {
                                arrayList4.add(obj2);
                            }
                        }
                        if (arrayList4.size() > 1) {
                            arrayList = arrayList4;
                        }
                    }
                }
            }
        }
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList5 = new ArrayList();
        for (Object obj3 : list) {
            Media media3 = (Media) obj3;
            if (media3.getId() == media.getId() || AbstractC1147p.m2294F0(f15004a, media3.getFormat())) {
                arrayList5.add(obj3);
            }
        }
        return arrayList5;
    }

    /* renamed from: i */
    public static final boolean m7270i(int i8, Media media) {
        return !m7266e(media) || media.getId() == i8;
    }
}
