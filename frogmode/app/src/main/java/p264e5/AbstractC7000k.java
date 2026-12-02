package p264e5;

import com.anilili.data.model.DiscoverFilters;
import com.anilili.data.model.WatchedFilter;
import java.util.Collection;
import java.util.Locale;
import p050F6.AbstractC1147p;
import p059G6.C1326d;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p228a5.C5963W;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p333m0.AbstractC10102f;
import p423w7.C11862s;

/* renamed from: e5.k */
/* loaded from: classes3.dex */
public abstract class AbstractC7000k {

    /* renamed from: a */
    public static final C11862s f28187a = AbstractC10102f.m16041H(new C5963W(15));

    /* renamed from: a */
    public static final String m12285a(DiscoverFilters discoverFilters) {
        AbstractC5444k.m9028h(discoverFilters, "filters");
        C1326d m7859A = AbstractC4759u.m7859A();
        String obj = AbstractC7049p.m12333E1(discoverFilters.getQuery()).toString();
        if (AbstractC7049p.m12354c1(obj)) {
            obj = null;
        }
        if (obj != null) {
            m7859A.add("“" + obj + "”");
        }
        m7859A.addAll(AbstractC1147p.m2323i1(discoverFilters.getGenres()));
        String format = discoverFilters.getFormat();
        if (format != null) {
            String m12389G0 = AbstractC7056w.m12389G0(format, '_', ' ');
            Locale locale = Locale.ROOT;
            String lowerCase = m12389G0.toLowerCase(locale);
            AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
            if (lowerCase.length() > 0) {
                StringBuilder sb = new StringBuilder();
                String valueOf = String.valueOf(lowerCase.charAt(0));
                AbstractC5444k.m9026f(valueOf, "null cannot be cast to non-null type java.lang.String");
                String upperCase = valueOf.toUpperCase(locale);
                AbstractC5444k.m9027g(upperCase, "toUpperCase(...)");
                sb.append((Object) upperCase);
                String substring = lowerCase.substring(1);
                AbstractC5444k.m9027g(substring, "substring(...)");
                sb.append(substring);
                lowerCase = sb.toString();
            }
            m7859A.add(lowerCase);
        }
        String status = discoverFilters.getStatus();
        if (status != null) {
            String m12389G02 = AbstractC7056w.m12389G0(status, '_', ' ');
            Locale locale2 = Locale.ROOT;
            String lowerCase2 = m12389G02.toLowerCase(locale2);
            AbstractC5444k.m9027g(lowerCase2, "toLowerCase(...)");
            if (lowerCase2.length() > 0) {
                StringBuilder sb2 = new StringBuilder();
                String valueOf2 = String.valueOf(lowerCase2.charAt(0));
                AbstractC5444k.m9026f(valueOf2, "null cannot be cast to non-null type java.lang.String");
                String upperCase2 = valueOf2.toUpperCase(locale2);
                AbstractC5444k.m9027g(upperCase2, "toUpperCase(...)");
                sb2.append((Object) upperCase2);
                String substring2 = lowerCase2.substring(1);
                AbstractC5444k.m9027g(substring2, "substring(...)");
                sb2.append(substring2);
                lowerCase2 = sb2.toString();
            }
            m7859A.add(lowerCase2);
        }
        Integer year = discoverFilters.getYear();
        if (year != null) {
            m7859A.add(String.valueOf(year.intValue()));
        }
        String season = discoverFilters.getSeason();
        if (season != null) {
            Locale locale3 = Locale.ROOT;
            String lowerCase3 = season.toLowerCase(locale3);
            AbstractC5444k.m9027g(lowerCase3, "toLowerCase(...)");
            if (lowerCase3.length() > 0) {
                StringBuilder sb3 = new StringBuilder();
                String valueOf3 = String.valueOf(lowerCase3.charAt(0));
                AbstractC5444k.m9026f(valueOf3, "null cannot be cast to non-null type java.lang.String");
                String upperCase3 = valueOf3.toUpperCase(locale3);
                AbstractC5444k.m9027g(upperCase3, "toUpperCase(...)");
                sb3.append((Object) upperCase3);
                String substring3 = lowerCase3.substring(1);
                AbstractC5444k.m9027g(substring3, "substring(...)");
                sb3.append(substring3);
                lowerCase3 = sb3.toString();
            }
            m7859A.add(lowerCase3);
        }
        Integer yearFrom = discoverFilters.getYearFrom();
        if (yearFrom != null) {
            m7859A.add(yearFrom.intValue() + "+");
        }
        Integer yearTo = discoverFilters.getYearTo();
        if (yearTo != null) {
            m7859A.add("Through " + yearTo.intValue());
        }
        Integer minimumScore = discoverFilters.getMinimumScore();
        if (minimumScore != null) {
            m7859A.add(minimumScore.intValue() + "%+");
        }
        if (discoverFilters.getDubbedOnly()) {
            m7859A.add("Dubbed");
        }
        if (discoverFilters.getHideWatched() != WatchedFilter.OFF) {
            m7859A.add(discoverFilters.getHideWatched().getLabel());
        }
        String country = discoverFilters.getCountry();
        if (country != null) {
            m7859A.add(country);
        }
        String source = discoverFilters.getSource();
        if (source != null) {
            String lowerCase4 = AbstractC7056w.m12389G0(source, '_', ' ').toLowerCase(Locale.ROOT);
            AbstractC5444k.m9027g(lowerCase4, "toLowerCase(...)");
            m7859A.add(lowerCase4);
        }
        if (discoverFilters.getEpisodesMin() != null || discoverFilters.getEpisodesMax() != null) {
            Integer episodesMin = discoverFilters.getEpisodesMin();
            int intValue = episodesMin != null ? episodesMin.intValue() : 1;
            Object episodesMax = discoverFilters.getEpisodesMax();
            if (episodesMax == null) {
                episodesMax = "∞";
            }
            m7859A.add(intValue + "–" + episodesMax + " episodes");
        }
        if (!discoverFilters.getExcludedGenres().isEmpty()) {
            m7859A.add("No " + AbstractC1147p.m2306R0(AbstractC1147p.m2323i1(discoverFilters.getExcludedGenres()), null, null, null, 0, null, null, 63));
        }
        if (!discoverFilters.getTags().isEmpty()) {
            m7859A.add(AbstractC1147p.m2306R0(AbstractC1147p.m2323i1(discoverFilters.getTags()), null, null, null, 0, null, null, 63));
        }
        if (!discoverFilters.getExcludedTags().isEmpty()) {
            m7859A.add("No " + AbstractC1147p.m2306R0(AbstractC1147p.m2323i1(discoverFilters.getExcludedTags()), null, null, null, 0, null, null, 63));
        }
        String studioName = discoverFilters.getStudioName();
        if (studioName != null) {
            m7859A.add(studioName);
        }
        C1326d m7898t = AbstractC4759u.m7898t(m7859A);
        boolean isEmpty = m7898t.isEmpty();
        Collection collection = m7898t;
        if (isEmpty) {
            String lowerCase5 = AbstractC7056w.m12389G0(AbstractC7056w.m12388F0(discoverFilters.getSort(), "_DESC", "", false), '_', ' ').toLowerCase(Locale.ROOT);
            AbstractC5444k.m9027g(lowerCase5, "toLowerCase(...)");
            collection = AbstractC4759u.m7871M(lowerCase5.concat(" catalog"));
        }
        return AbstractC1147p.m2306R0(collection, " · ", null, null, 0, null, null, 62);
    }
}
