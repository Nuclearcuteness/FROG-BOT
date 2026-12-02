package com.anilili.data.model;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import p005A4.C0153a;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p059G6.C1326d;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p259d7.AbstractC6904o;
import p259d7.C6898i;
import p266e7.AbstractC7049p;

/* loaded from: classes3.dex */
public final class ContentAdvisoryKt {
    private static final int MIN_ADVISORY_RANK = 35;
    private static final Set<String> VIOLENCE_TAGS = AbstractC1130L.m2244W("assassins", "body horror", "death game", "gore", "torture", "violence", "war");
    private static final Set<String> SEXUAL_TAGS = AbstractC1130L.m2244W("ecchi", "nudity", "prostitution", "psychosexual", "sex work", "sexual content");
    private static final Set<String> LANGUAGE_TAGS = AbstractC1130L.m2244W("profanity", "strong language");
    private static final Set<String> MATURE_TAGS = AbstractC1130L.m2244W("alcohol", "body horror", "bullying", "cannibalism", "crime", "drug use", "gambling", "human trafficking", "psychosexual", "slavery", "suicide", "torture", "tragedy");

    /* JADX WARN: Code restructure failed: missing block: B:25:0x00e0, code lost:
    
        if (hasAny(r0, com.anilili.data.model.ContentAdvisoryKt.MATURE_TAGS) != false) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ContentAdvisory contentAdvisory(Media media) {
        AbstractC5444k.m9028h(media, "<this>");
        Set m12201D0 = AbstractC6904o.m12201D0(AbstractC6904o.m12210w0(AbstractC6904o.m12205r0(new C6898i(AbstractC1147p.m2292D0(media.getTags()), false, new C0153a(13)), new C0153a(14)), new C0153a(15)));
        List<String> genres = media.getGenres();
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(genres, 10));
        Iterator<T> it = genres.iterator();
        while (it.hasNext()) {
            String lowerCase = ((String) it.next()).toLowerCase(Locale.ROOT);
            AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
            arrayList.add(lowerCase);
        }
        Set m2337w1 = AbstractC1147p.m2337w1(arrayList);
        C1326d m7859A = AbstractC4759u.m7859A();
        if (hasAny(m12201D0, VIOLENCE_TAGS)) {
            m7859A.add("Violence");
        }
        if (media.isAdult() || m2337w1.contains("ecchi") || hasAny(m12201D0, SEXUAL_TAGS)) {
            m7859A.add("Sexual content");
        }
        if (hasAny(m12201D0, LANGUAGE_TAGS)) {
            m7859A.add("Strong language");
        }
        if (!media.isAdult()) {
            Set<String> set = m2337w1;
            if (!(set instanceof Collection) || !set.isEmpty()) {
                for (String str : set) {
                    if (AbstractC5444k.m9023c(str, "horror") || AbstractC5444k.m9023c(str, "psychological")) {
                        break;
                    }
                }
            }
        }
        m7859A.add("Mature themes");
        return new ContentAdvisory(media.isAdult(), AbstractC1147p.m2295G0(AbstractC4759u.m7898t(m7859A)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean contentAdvisory$lambda$0(MediaTag mediaTag) {
        AbstractC5444k.m9028h(mediaTag, "it");
        return mediaTag.isMediaSpoiler() || mediaTag.isGeneralSpoiler();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean contentAdvisory$lambda$1(MediaTag mediaTag) {
        AbstractC5444k.m9028h(mediaTag, "it");
        Integer rank = mediaTag.getRank();
        return (rank != null ? rank.intValue() : 100) >= MIN_ADVISORY_RANK;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String contentAdvisory$lambda$2(MediaTag mediaTag) {
        AbstractC5444k.m9028h(mediaTag, "it");
        String lowerCase = mediaTag.getName().toLowerCase(Locale.ROOT);
        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    private static final boolean hasAny(Set<String> set, Set<String> set2) {
        Set<String> set3 = set;
        if (!(set3 instanceof Collection) || !set3.isEmpty()) {
            for (String str : set3) {
                Set<String> set4 = set2;
                if (!(set4 instanceof Collection) || !set4.isEmpty()) {
                    for (String str2 : set4) {
                        if (AbstractC5444k.m9023c(str, str2) || AbstractC7049p.m12340O0(str, str2, false)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}
