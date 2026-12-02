package com.anilili.data.model;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p008B.AbstractC0203L;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p395t2.AbstractC10980c;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11572P;
import p414v7.AbstractC11581Z;
import p414v7.C11561E;
import p414v7.C11589d0;
import p414v7.C11616r;

/* loaded from: classes.dex */
public final class EpisodeMetadata {
    public static final int $stable = 0;
    public static final Companion Companion = new Companion(null);
    private final String airDate;
    private final double number;
    private final String overview;
    private final Double rating;
    private final Integer runtime;
    private final String still;
    private final String title;

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return EpisodeMetadata$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    public /* synthetic */ EpisodeMetadata(int i8, double d8, String str, String str2, String str3, String str4, Integer num, Double d9, AbstractC11581Z abstractC11581Z) {
        if (1 != (i8 & 1)) {
            AbstractC11572P.m18854e(i8, 1, EpisodeMetadata$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.number = d8;
        if ((i8 & 2) == 0) {
            this.title = null;
        } else {
            this.title = str;
        }
        if ((i8 & 4) == 0) {
            this.still = null;
        } else {
            this.still = str2;
        }
        if ((i8 & 8) == 0) {
            this.airDate = null;
        } else {
            this.airDate = str3;
        }
        if ((i8 & 16) == 0) {
            this.overview = null;
        } else {
            this.overview = str4;
        }
        if ((i8 & 32) == 0) {
            this.runtime = null;
        } else {
            this.runtime = num;
        }
        if ((i8 & 64) == 0) {
            this.rating = null;
        } else {
            this.rating = d9;
        }
    }

    public static /* synthetic */ EpisodeMetadata copy$default(EpisodeMetadata episodeMetadata, double d8, String str, String str2, String str3, String str4, Integer num, Double d9, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            d8 = episodeMetadata.number;
        }
        double d10 = d8;
        if ((i8 & 2) != 0) {
            str = episodeMetadata.title;
        }
        String str5 = str;
        if ((i8 & 4) != 0) {
            str2 = episodeMetadata.still;
        }
        String str6 = str2;
        if ((i8 & 8) != 0) {
            str3 = episodeMetadata.airDate;
        }
        String str7 = str3;
        if ((i8 & 16) != 0) {
            str4 = episodeMetadata.overview;
        }
        return episodeMetadata.copy(d10, str5, str6, str7, str4, (i8 & 32) != 0 ? episodeMetadata.runtime : num, (i8 & 64) != 0 ? episodeMetadata.rating : d9);
    }

    public static final /* synthetic */ void write$Self$app_mobileRelease(EpisodeMetadata episodeMetadata, InterfaceC11322b interfaceC11322b, SerialDescriptor serialDescriptor) {
        interfaceC11322b.mo16160v(serialDescriptor, 0, episodeMetadata.number);
        if (interfaceC11322b.mo16156n(serialDescriptor, 1) || episodeMetadata.title != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 1, C11589d0.f49223a, episodeMetadata.title);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 2) || episodeMetadata.still != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 2, C11589d0.f49223a, episodeMetadata.still);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 3) || episodeMetadata.airDate != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 3, C11589d0.f49223a, episodeMetadata.airDate);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 4) || episodeMetadata.overview != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 4, C11589d0.f49223a, episodeMetadata.overview);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 5) || episodeMetadata.runtime != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 5, C11561E.f49173a, episodeMetadata.runtime);
        }
        if (!interfaceC11322b.mo16156n(serialDescriptor, 6) && episodeMetadata.rating == null) {
            return;
        }
        interfaceC11322b.mo16150F(serialDescriptor, 6, C11616r.f49266a, episodeMetadata.rating);
    }

    public final double component1() {
        return this.number;
    }

    public final String component2() {
        return this.title;
    }

    public final String component3() {
        return this.still;
    }

    public final String component4() {
        return this.airDate;
    }

    public final String component5() {
        return this.overview;
    }

    public final Integer component6() {
        return this.runtime;
    }

    public final Double component7() {
        return this.rating;
    }

    public final EpisodeMetadata copy(double d8, String str, String str2, String str3, String str4, Integer num, Double d9) {
        return new EpisodeMetadata(d8, str, str2, str3, str4, num, d9);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EpisodeMetadata)) {
            return false;
        }
        EpisodeMetadata episodeMetadata = (EpisodeMetadata) obj;
        return Double.compare(this.number, episodeMetadata.number) == 0 && AbstractC5444k.m9023c(this.title, episodeMetadata.title) && AbstractC5444k.m9023c(this.still, episodeMetadata.still) && AbstractC5444k.m9023c(this.airDate, episodeMetadata.airDate) && AbstractC5444k.m9023c(this.overview, episodeMetadata.overview) && AbstractC5444k.m9023c(this.runtime, episodeMetadata.runtime) && AbstractC5444k.m9023c(this.rating, episodeMetadata.rating);
    }

    public final String getAirDate() {
        return this.airDate;
    }

    public final double getNumber() {
        return this.number;
    }

    public final String getOverview() {
        return this.overview;
    }

    public final Double getRating() {
        return this.rating;
    }

    public final Integer getRuntime() {
        return this.runtime;
    }

    public final String getStill() {
        return this.still;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int m17927i = AbstractC10980c.m17927i(this.number) * 31;
        String str = this.title;
        int hashCode = (m17927i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.still;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.airDate;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.overview;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.runtime;
        int hashCode5 = (hashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Double d8 = this.rating;
        return hashCode5 + (d8 != null ? d8.hashCode() : 0);
    }

    public String toString() {
        double d8 = this.number;
        String str = this.title;
        String str2 = this.still;
        String str3 = this.airDate;
        String str4 = this.overview;
        Integer num = this.runtime;
        Double d9 = this.rating;
        StringBuilder sb = new StringBuilder("EpisodeMetadata(number=");
        sb.append(d8);
        sb.append(", title=");
        sb.append(str);
        AbstractC0203L.m525z(sb, ", still=", str2, ", airDate=", str3);
        sb.append(", overview=");
        sb.append(str4);
        sb.append(", runtime=");
        sb.append(num);
        sb.append(", rating=");
        sb.append(d9);
        sb.append(")");
        return sb.toString();
    }

    public EpisodeMetadata(double d8, String str, String str2, String str3, String str4, Integer num, Double d9) {
        this.number = d8;
        this.title = str;
        this.still = str2;
        this.airDate = str3;
        this.overview = str4;
        this.runtime = num;
        this.rating = d9;
    }

    public /* synthetic */ EpisodeMetadata(double d8, String str, String str2, String str3, String str4, Integer num, Double d9, int i8, AbstractC5439f abstractC5439f) {
        this(d8, (i8 & 2) != 0 ? null : str, (i8 & 4) != 0 ? null : str2, (i8 & 8) != 0 ? null : str3, (i8 & 16) != 0 ? null : str4, (i8 & 32) != 0 ? null : num, (i8 & 64) != 0 ? null : d9);
    }
}
