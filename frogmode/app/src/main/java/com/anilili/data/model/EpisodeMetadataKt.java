package com.anilili.data.model;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import p041E6.C0913l;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.C1127I;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7045l;
import p266e7.C7047n;
import p266e7.EnumC7048o;
import p304j$.time.Instant;
import p304j$.time.LocalDate;
import p304j$.time.ZoneId;
import p304j$.time.temporal.ChronoUnit;
import p442z0.AbstractC12295c;

/* loaded from: classes.dex */
public final class EpisodeMetadataKt {
    private static final ZoneId BROADCAST_ZONE;
    public static final long EPISODE_WATCHABLE_AFTER_SEC = 7200;
    private static final long SEASON_OPENER_TOLERANCE_DAYS = 21;
    private static final C7047n STREAMING_EPISODE_NUMBER;

    static {
        ZoneId m14178of = ZoneId.m14178of("Asia/Tokyo");
        AbstractC5444k.m9027g(m14178of, "of(...)");
        BROADCAST_ZONE = m14178of;
        STREAMING_EPISODE_NUMBER = new C7047n("^\\s*(?:episode|ep)\\.?\\s*0*(\\d{1,4})\\b", EnumC7048o.f28389n);
    }

    public static final List<EpisodeMetadata> alignMetadataToSeason(List<EpisodeMetadata> list, Media media) {
        LocalDate localDate;
        Integer episodes;
        AbstractC5444k.m9028h(list, "meta");
        AbstractC5444k.m9028h(media, "season");
        FuzzyDate startDate = media.getStartDate();
        if (startDate != null && (localDate = localDate(startDate)) != null && ((episodes = media.getEpisodes()) == null || list.size() > episodes.intValue())) {
            List m2324j1 = AbstractC1147p.m2324j1(list, new Comparator() { // from class: com.anilili.data.model.EpisodeMetadataKt$alignMetadataToSeason$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t4, T t6) {
                    return AbstractC12295c.m19535l(Double.valueOf(((EpisodeMetadata) t4).getNumber()), Double.valueOf(((EpisodeMetadata) t6).getNumber()));
                }
            });
            Integer valueOf = Integer.valueOf(indexOfSeasonOpener(m2324j1, localDate));
            if (valueOf.intValue() < 0) {
                valueOf = null;
            }
            if (valueOf != null) {
                List m2296H0 = AbstractC1147p.m2296H0(m2324j1, valueOf.intValue());
                if (episodes != null) {
                    m2296H0 = AbstractC1147p.m2326l1(m2296H0, episodes.intValue());
                }
                List list2 = m2296H0;
                ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list2, 10));
                int i8 = 0;
                for (Object obj : list2) {
                    int i9 = i8 + 1;
                    if (i8 < 0) {
                        AbstractC1148q.m2353p0();
                        throw null;
                    }
                    arrayList.add(EpisodeMetadata.copy$default((EpisodeMetadata) obj, i9, null, null, null, null, null, null, 126, null));
                    i8 = i9;
                }
                return arrayList;
            }
        }
        return list;
    }

    private static final LocalDate broadcastDay(long j8) {
        LocalDate mo14199c = Instant.ofEpochSecond(j8 - EPISODE_WATCHABLE_AFTER_SEC).atZone(BROADCAST_ZONE).mo14199c();
        AbstractC5444k.m9027g(mo14199c, "toLocalDate(...)");
        return mo14199c;
    }

    public static final LocalDate episodeAirDate(String str) {
        String obj;
        Object m7903z;
        if (str == null || (obj = AbstractC7049p.m12333E1(str).toString()) == null) {
            return null;
        }
        String m12332D1 = AbstractC7049p.m12332D1(10, obj);
        if (m12332D1.length() != 10) {
            m12332D1 = null;
        }
        if (m12332D1 == null) {
            return null;
        }
        try {
            m7903z = LocalDate.parse(m12332D1);
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        return (LocalDate) (m7903z instanceof C0913l ? null : m7903z);
    }

    public static final boolean episodeIsUnaired(EpisodeItem episodeItem, Media media, long j8, LocalDate localDate) {
        AbstractC5444k.m9028h(episodeItem, "episode");
        AbstractC5444k.m9028h(media, "season");
        AbstractC5444k.m9028h(localDate, "today");
        Long airingAt = episodeItem.getAiringAt();
        if (airingAt != null && j8 < airingAt.longValue() + EPISODE_WATCHABLE_AFTER_SEC) {
            return true;
        }
        if (AbstractC5444k.m9023c(media.getStatus(), "FINISHED")) {
            return false;
        }
        NextAiringEpisode nextAiringEpisode = media.getNextAiringEpisode();
        Integer episode = nextAiringEpisode != null ? nextAiringEpisode.getEpisode() : null;
        if (episode != null && episodeItem.getNumber() < episode.intValue()) {
            return false;
        }
        LocalDate episodeAirDate = episodeAirDate(episodeItem.getAirDate());
        return episodeAirDate != null ? episodeAirDate.isAfter(localDate) : episode != null;
    }

    public static /* synthetic */ boolean episodeIsUnaired$default(EpisodeItem episodeItem, Media media, long j8, LocalDate localDate, int i8, Object obj) {
        if ((i8 & 4) != 0) {
            j8 = System.currentTimeMillis() / 1000;
        }
        if ((i8 & 8) != 0) {
            localDate = broadcastDay(j8);
        }
        return episodeIsUnaired(episodeItem, media, j8, localDate);
    }

    private static final int indexOfSeasonOpener(List<EpisodeMetadata> list, LocalDate localDate) {
        long j8 = Long.MAX_VALUE;
        int i8 = 0;
        int i9 = -1;
        for (Object obj : list) {
            int i10 = i8 + 1;
            if (i8 < 0) {
                AbstractC1148q.m2353p0();
                throw null;
            }
            LocalDate episodeAirDate = episodeAirDate(((EpisodeMetadata) obj).getAirDate());
            if (episodeAirDate != null) {
                long abs = Math.abs(ChronoUnit.DAYS.between(episodeAirDate, localDate));
                if (abs < j8) {
                    j8 = abs;
                } else {
                    i8 = i9;
                }
                i9 = i8;
            }
            i8 = i10;
        }
        if (j8 <= SEASON_OPENER_TOLERANCE_DAYS) {
            return i9;
        }
        return -1;
    }

    private static final LocalDate localDate(FuzzyDate fuzzyDate) {
        Object m7903z;
        Integer year = fuzzyDate.getYear();
        if (year == null) {
            return null;
        }
        int intValue = year.intValue();
        Integer month = fuzzyDate.getMonth();
        if (month == null) {
            return null;
        }
        int intValue2 = month.intValue();
        Integer day = fuzzyDate.getDay();
        if (day == null) {
            return null;
        }
        try {
            m7903z = LocalDate.m14100of(intValue, intValue2, day.intValue());
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        return (LocalDate) (m7903z instanceof C0913l ? null : m7903z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x008d, code lost:
    
        if (r8 == null) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a5, code lost:
    
        if (r8 == null) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00c7, code lost:
    
        if (r9 == null) goto L52;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final List<EpisodeMetadata> mergeEpisodeMetadataSources(List<EpisodeMetadata> list, List<EpisodeMetadata> list2) {
        String overview;
        AbstractC5444k.m9028h(list, "primary");
        AbstractC5444k.m9028h(list2, "fallback");
        if (list2.isEmpty()) {
            return list;
        }
        if (list.isEmpty()) {
            return list2;
        }
        List<EpisodeMetadata> list3 = list2;
        int m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(list3, 10));
        if (m2224c0 < 16) {
            m2224c0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(m2224c0);
        for (Object obj : list3) {
            linkedHashMap.put(Double.valueOf(((EpisodeMetadata) obj).getNumber()), obj);
        }
        List<EpisodeMetadata> list4 = list;
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list4, 10));
        for (EpisodeMetadata episodeMetadata : list4) {
            EpisodeMetadata episodeMetadata2 = (EpisodeMetadata) linkedHashMap.get(Double.valueOf(episodeMetadata.getNumber()));
            if (episodeMetadata2 != null) {
                String title = episodeMetadata.getTitle();
                if (title != null) {
                    if (AbstractC7049p.m12354c1(title)) {
                        title = null;
                    }
                }
                title = episodeMetadata2.getTitle();
                String str = title;
                String still = episodeMetadata.getStill();
                if (still != null) {
                    if (AbstractC7049p.m12354c1(still)) {
                        still = null;
                    }
                }
                still = episodeMetadata2.getStill();
                String str2 = still;
                String airDate = episodeMetadata.getAirDate();
                if (airDate == null) {
                    airDate = episodeMetadata2.getAirDate();
                }
                String str3 = airDate;
                String overview2 = episodeMetadata.getOverview();
                if (overview2 != null) {
                    overview = AbstractC7049p.m12354c1(overview2) ? null : overview2;
                }
                overview = episodeMetadata2.getOverview();
                String str4 = overview;
                Integer runtime = episodeMetadata.getRuntime();
                if (runtime == null) {
                    runtime = episodeMetadata2.getRuntime();
                }
                Integer num = runtime;
                Double rating = episodeMetadata.getRating();
                if (rating == null) {
                    rating = episodeMetadata2.getRating();
                }
                episodeMetadata = EpisodeMetadata.copy$default(episodeMetadata, 0.0d, str, str2, str3, str4, num, rating, 1, null);
            }
            arrayList.add(episodeMetadata);
        }
        ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(list4, 10));
        Iterator<T> it = list4.iterator();
        while (it.hasNext()) {
            arrayList2.add(Double.valueOf(((EpisodeMetadata) it.next()).getNumber()));
        }
        Set m2337w1 = AbstractC1147p.m2337w1(arrayList2);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : list3) {
            if (!m2337w1.contains(Double.valueOf(((EpisodeMetadata) obj2).getNumber()))) {
                arrayList3.add(obj2);
            }
        }
        return AbstractC1147p.m2317c1(arrayList, arrayList3);
    }

    public static final List<EpisodeMetadata> streamingEpisodeMetadata(List<StreamingEpisode> list) {
        AbstractC5444k.m9028h(list, "episodes");
        ArrayList arrayList = new ArrayList();
        for (StreamingEpisode streamingEpisode : list) {
            Integer streamingEpisodeNumber = streamingEpisodeNumber(streamingEpisode.getTitle());
            EpisodeMetadata episodeMetadata = null;
            if (streamingEpisodeNumber != null) {
                int intValue = streamingEpisodeNumber.intValue();
                String thumbnail = streamingEpisode.getThumbnail();
                if (thumbnail != null) {
                    String str = !AbstractC7049p.m12354c1(thumbnail) ? thumbnail : null;
                    if (str != null) {
                        episodeMetadata = new EpisodeMetadata(intValue, (String) null, str, (String) null, (String) null, (Integer) null, (Double) null, 122, (AbstractC5439f) null);
                    }
                }
            }
            if (episodeMetadata != null) {
                arrayList.add(episodeMetadata);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            if (hashSet.add(Double.valueOf(((EpisodeMetadata) obj).getNumber()))) {
                arrayList2.add(obj);
            }
        }
        return AbstractC1147p.m2324j1(arrayList2, new Comparator() { // from class: com.anilili.data.model.EpisodeMetadataKt$streamingEpisodeMetadata$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t4, T t6) {
                return AbstractC12295c.m19535l(Double.valueOf(((EpisodeMetadata) t4).getNumber()), Double.valueOf(((EpisodeMetadata) t6).getNumber()));
            }
        });
    }

    public static final Integer streamingEpisodeNumber(String str) {
        String str2;
        C7047n c7047n = STREAMING_EPISODE_NUMBER;
        if (str == null) {
            str = "";
        }
        C7045l m12323b = c7047n.m12323b(str, 0);
        if (m12323b == null || (str2 = (String) ((C1127I) m12323b.m12317a()).get(1)) == null) {
            return null;
        }
        return AbstractC7056w.m12394L0(str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean streamingRowsFitSeason(Media media, List<EpisodeMetadata> list, List<EpisodeMetadata> list2) {
        Double valueOf;
        double doubleValue;
        Integer episode;
        int intValue;
        List<EpisodeMetadata> list3;
        Iterator<T> it;
        AbstractC5444k.m9028h(media, "season");
        AbstractC5444k.m9028h(list, "rows");
        AbstractC5444k.m9028h(list2, "established");
        if (list.isEmpty()) {
            return false;
        }
        Integer episodes = media.getEpisodes();
        if (episodes != null) {
            intValue = episodes.intValue();
        } else {
            NextAiringEpisode nextAiringEpisode = media.getNextAiringEpisode();
            if (nextAiringEpisode == null || (episode = nextAiringEpisode.getEpisode()) == null) {
                Iterator<T> it2 = list2.iterator();
                if (it2.hasNext()) {
                    double number = ((EpisodeMetadata) it2.next()).getNumber();
                    while (it2.hasNext()) {
                        number = Math.max(number, ((EpisodeMetadata) it2.next()).getNumber());
                    }
                    valueOf = Double.valueOf(number);
                } else {
                    valueOf = null;
                }
                if (valueOf == null) {
                    return false;
                }
                doubleValue = valueOf.doubleValue();
                list3 = list;
                if (!(list3 instanceof Collection) && list3.isEmpty()) {
                    return true;
                }
                it = list3.iterator();
                while (it.hasNext()) {
                    if (((EpisodeMetadata) it.next()).getNumber() > doubleValue) {
                        return false;
                    }
                }
                return true;
            }
            intValue = episode.intValue();
        }
        doubleValue = intValue;
        list3 = list;
        if (!(list3 instanceof Collection)) {
        }
        it = list3.iterator();
        while (it.hasNext()) {
        }
        return true;
    }
}
