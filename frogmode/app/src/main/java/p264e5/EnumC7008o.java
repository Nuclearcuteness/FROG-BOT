package p264e5;

import com.anilili.data.model.DiscoverFilters;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p041E6.C0907f;
import p050F6.AbstractC1148q;
import p119N6.C3208b;
import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: e5.o */
/* loaded from: classes3.dex */
public final class EnumC7008o {

    /* renamed from: n */
    public static final EnumC7008o f28237n;

    /* renamed from: o */
    public static final EnumC7008o f28238o;

    /* renamed from: p */
    public static final EnumC7008o f28239p;

    /* renamed from: q */
    public static final EnumC7008o f28240q;

    /* renamed from: r */
    public static final /* synthetic */ EnumC7008o[] f28241r;

    /* renamed from: s */
    public static final /* synthetic */ C3208b f28242s;

    /* renamed from: m */
    public final String f28243m;

    static {
        EnumC7008o enumC7008o = new EnumC7008o("GENERAL", 0, "General");
        f28237n = enumC7008o;
        EnumC7008o enumC7008o2 = new EnumC7008o("RELEASE", 1, "Release");
        f28238o = enumC7008o2;
        EnumC7008o enumC7008o3 = new EnumC7008o("GENRES", 2, "Genres");
        f28239p = enumC7008o3;
        EnumC7008o enumC7008o4 = new EnumC7008o("TAGS", 3, "Tags");
        f28240q = enumC7008o4;
        EnumC7008o[] enumC7008oArr = {enumC7008o, enumC7008o2, enumC7008o3, enumC7008o4, new EnumC7008o("STUDIO", 4, "Studio")};
        f28241r = enumC7008oArr;
        f28242s = AbstractC12295c.m19540q(enumC7008oArr);
    }

    public EnumC7008o(String str, int i8, String str2) {
        this.f28243m = str2;
    }

    public static EnumC7008o valueOf(String str) {
        return (EnumC7008o) Enum.valueOf(EnumC7008o.class, str);
    }

    public static EnumC7008o[] values() {
        return (EnumC7008o[]) f28241r.clone();
    }

    /* renamed from: a */
    public final int m12286a(DiscoverFilters discoverFilters) {
        int i8;
        int i9;
        int size;
        int size2;
        int ordinal = ordinal();
        if (ordinal == 0) {
            List m2345h0 = AbstractC1148q.m2345h0(discoverFilters.getFormat(), discoverFilters.getStatus(), discoverFilters.getMinimumScore());
            if ((m2345h0 instanceof Collection) && m2345h0.isEmpty()) {
                i8 = 0;
            } else {
                Iterator it = m2345h0.iterator();
                i8 = 0;
                while (it.hasNext()) {
                    if (it.next() != null && (i8 = i8 + 1) < 0) {
                        AbstractC1148q.m2352o0();
                        throw null;
                    }
                }
            }
            return (discoverFilters.getDubbedOnly() ? 1 : 0) + i8 + ((discoverFilters.getEpisodesMin() == null && discoverFilters.getEpisodesMax() == null) ? 0 : 1);
        }
        if (ordinal != 1) {
            if (ordinal == 2) {
                size = discoverFilters.getGenres().size();
                size2 = discoverFilters.getExcludedGenres().size();
            } else {
                if (ordinal != 3) {
                    if (ordinal == 4) {
                        return discoverFilters.getStudioId() != null ? 1 : 0;
                    }
                    throw new C0907f();
                }
                size = discoverFilters.getTags().size();
                size2 = discoverFilters.getExcludedTags().size();
            }
            return size2 + size;
        }
        List m2345h02 = AbstractC1148q.m2345h0(discoverFilters.getSeason(), discoverFilters.getSource(), discoverFilters.getCountry());
        if ((m2345h02 instanceof Collection) && m2345h02.isEmpty()) {
            i9 = 0;
        } else {
            Iterator it2 = m2345h02.iterator();
            i9 = 0;
            while (it2.hasNext()) {
                if (((String) it2.next()) != null && (i9 = i9 + 1) < 0) {
                    AbstractC1148q.m2352o0();
                    throw null;
                }
            }
        }
        return i9 + ((discoverFilters.getYear() == null && discoverFilters.getYearFrom() == null && discoverFilters.getYearTo() == null) ? 0 : 1);
    }
}
