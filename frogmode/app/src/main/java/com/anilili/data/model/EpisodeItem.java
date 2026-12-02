package com.anilili.data.model;

import fr.acinq.secp256k1.Secp256k1CFunctions;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p008B.AbstractC0203L;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p395t2.AbstractC10980c;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11572P;
import p414v7.AbstractC11581Z;
import p414v7.C11561E;
import p414v7.C11567K;
import p414v7.C11589d0;
import p414v7.C11616r;

/* loaded from: classes.dex */
public final class EpisodeItem {
    public static final int $stable = 0;
    public static final Companion Companion = new Companion(null);
    private final String airDate;
    private final Long airingAt;
    private final boolean dubbed;
    private final boolean filler;
    private final String image;
    private final double number;
    private final String overview;
    private final String pipeId;
    private final Double rating;
    private final Integer runtime;
    private final String title;

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return EpisodeItem$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    public /* synthetic */ EpisodeItem(int i8, String str, double d8, String str2, String str3, boolean z8, String str4, String str5, Integer num, Double d9, boolean z9, Long l8, AbstractC11581Z abstractC11581Z) {
        if (31 != (i8 & 31)) {
            AbstractC11572P.m18854e(i8, 31, EpisodeItem$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.pipeId = str;
        this.number = d8;
        this.title = str2;
        this.image = str3;
        this.filler = z8;
        if ((i8 & 32) == 0) {
            this.airDate = null;
        } else {
            this.airDate = str4;
        }
        if ((i8 & 64) == 0) {
            this.overview = null;
        } else {
            this.overview = str5;
        }
        if ((i8 & 128) == 0) {
            this.runtime = null;
        } else {
            this.runtime = num;
        }
        if ((i8 & 256) == 0) {
            this.rating = null;
        } else {
            this.rating = d9;
        }
        if ((i8 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) == 0) {
            this.dubbed = false;
        } else {
            this.dubbed = z9;
        }
        if ((i8 & 1024) == 0) {
            this.airingAt = null;
        } else {
            this.airingAt = l8;
        }
    }

    public static /* synthetic */ EpisodeItem copy$default(EpisodeItem episodeItem, String str, double d8, String str2, String str3, boolean z8, String str4, String str5, Integer num, Double d9, boolean z9, Long l8, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            str = episodeItem.pipeId;
        }
        if ((i8 & 2) != 0) {
            d8 = episodeItem.number;
        }
        if ((i8 & 4) != 0) {
            str2 = episodeItem.title;
        }
        if ((i8 & 8) != 0) {
            str3 = episodeItem.image;
        }
        if ((i8 & 16) != 0) {
            z8 = episodeItem.filler;
        }
        if ((i8 & 32) != 0) {
            str4 = episodeItem.airDate;
        }
        if ((i8 & 64) != 0) {
            str5 = episodeItem.overview;
        }
        if ((i8 & 128) != 0) {
            num = episodeItem.runtime;
        }
        if ((i8 & 256) != 0) {
            d9 = episodeItem.rating;
        }
        if ((i8 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) != 0) {
            z9 = episodeItem.dubbed;
        }
        if ((i8 & 1024) != 0) {
            l8 = episodeItem.airingAt;
        }
        boolean z10 = z9;
        Long l9 = l8;
        Integer num2 = num;
        Double d10 = d9;
        String str6 = str5;
        boolean z11 = z8;
        String str7 = str2;
        return episodeItem.copy(str, d8, str7, str3, z11, str4, str6, num2, d10, z10, l9);
    }

    public static final /* synthetic */ void write$Self$app_mobileRelease(EpisodeItem episodeItem, InterfaceC11322b interfaceC11322b, SerialDescriptor serialDescriptor) {
        interfaceC11322b.mo16149E(serialDescriptor, 0, episodeItem.pipeId);
        interfaceC11322b.mo16160v(serialDescriptor, 1, episodeItem.number);
        C11589d0 c11589d0 = C11589d0.f49223a;
        interfaceC11322b.mo16150F(serialDescriptor, 2, c11589d0, episodeItem.title);
        interfaceC11322b.mo16150F(serialDescriptor, 3, c11589d0, episodeItem.image);
        interfaceC11322b.mo16148C(serialDescriptor, 4, episodeItem.filler);
        if (interfaceC11322b.mo16156n(serialDescriptor, 5) || episodeItem.airDate != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 5, c11589d0, episodeItem.airDate);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 6) || episodeItem.overview != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 6, c11589d0, episodeItem.overview);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 7) || episodeItem.runtime != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 7, C11561E.f49173a, episodeItem.runtime);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 8) || episodeItem.rating != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 8, C11616r.f49266a, episodeItem.rating);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 9) || episodeItem.dubbed) {
            interfaceC11322b.mo16148C(serialDescriptor, 9, episodeItem.dubbed);
        }
        if (!interfaceC11322b.mo16156n(serialDescriptor, 10) && episodeItem.airingAt == null) {
            return;
        }
        interfaceC11322b.mo16150F(serialDescriptor, 10, C11567K.f49184a, episodeItem.airingAt);
    }

    public final String component1() {
        return this.pipeId;
    }

    public final boolean component10() {
        return this.dubbed;
    }

    public final Long component11() {
        return this.airingAt;
    }

    public final double component2() {
        return this.number;
    }

    public final String component3() {
        return this.title;
    }

    public final String component4() {
        return this.image;
    }

    public final boolean component5() {
        return this.filler;
    }

    public final String component6() {
        return this.airDate;
    }

    public final String component7() {
        return this.overview;
    }

    public final Integer component8() {
        return this.runtime;
    }

    public final Double component9() {
        return this.rating;
    }

    public final EpisodeItem copy(String str, double d8, String str2, String str3, boolean z8, String str4, String str5, Integer num, Double d9, boolean z9, Long l8) {
        AbstractC5444k.m9028h(str, "pipeId");
        return new EpisodeItem(str, d8, str2, str3, z8, str4, str5, num, d9, z9, l8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EpisodeItem)) {
            return false;
        }
        EpisodeItem episodeItem = (EpisodeItem) obj;
        return AbstractC5444k.m9023c(this.pipeId, episodeItem.pipeId) && Double.compare(this.number, episodeItem.number) == 0 && AbstractC5444k.m9023c(this.title, episodeItem.title) && AbstractC5444k.m9023c(this.image, episodeItem.image) && this.filler == episodeItem.filler && AbstractC5444k.m9023c(this.airDate, episodeItem.airDate) && AbstractC5444k.m9023c(this.overview, episodeItem.overview) && AbstractC5444k.m9023c(this.runtime, episodeItem.runtime) && AbstractC5444k.m9023c(this.rating, episodeItem.rating) && this.dubbed == episodeItem.dubbed && AbstractC5444k.m9023c(this.airingAt, episodeItem.airingAt);
    }

    public final String getAirDate() {
        return this.airDate;
    }

    public final Long getAiringAt() {
        return this.airingAt;
    }

    public final String getDisplayNumber() {
        double d8 = this.number;
        return d8 % 1.0d == 0.0d ? String.valueOf((int) d8) : String.valueOf(d8);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005a A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String getDistinctTitle() {
        String obj;
        boolean z8;
        String str = this.title;
        if (str != null && (obj = AbstractC7049p.m12333E1(str).toString()) != null) {
            if (obj.length() <= 0) {
                obj = null;
            }
            if (obj != null) {
                if (!obj.equalsIgnoreCase("Episode " + getDisplayNumber())) {
                    if (!obj.equalsIgnoreCase("EP " + getDisplayNumber()) && !obj.equals(getDisplayNumber())) {
                        z8 = false;
                        if (z8) {
                            return obj;
                        }
                    }
                }
                z8 = true;
                if (z8) {
                }
            }
        }
        return null;
    }

    public final boolean getDubbed() {
        return this.dubbed;
    }

    public final boolean getFiller() {
        return this.filler;
    }

    public final String getImage() {
        return this.image;
    }

    public final double getNumber() {
        return this.number;
    }

    public final String getOverview() {
        return this.overview;
    }

    public final String getPipeId() {
        return this.pipeId;
    }

    public final Double getRating() {
        return this.rating;
    }

    public final Integer getRuntime() {
        return this.runtime;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int m17927i = (AbstractC10980c.m17927i(this.number) + (this.pipeId.hashCode() * 31)) * 31;
        String str = this.title;
        int hashCode = (m17927i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.image;
        int m17930l = (AbstractC10980c.m17930l(this.filler) + ((hashCode + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
        String str3 = this.airDate;
        int hashCode2 = (m17930l + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.overview;
        int hashCode3 = (hashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.runtime;
        int hashCode4 = (hashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Double d8 = this.rating;
        int m17930l2 = (AbstractC10980c.m17930l(this.dubbed) + ((hashCode4 + (d8 == null ? 0 : d8.hashCode())) * 31)) * 31;
        Long l8 = this.airingAt;
        return m17930l2 + (l8 != null ? l8.hashCode() : 0);
    }

    public String toString() {
        String str = this.pipeId;
        double d8 = this.number;
        String str2 = this.title;
        String str3 = this.image;
        boolean z8 = this.filler;
        String str4 = this.airDate;
        String str5 = this.overview;
        Integer num = this.runtime;
        Double d9 = this.rating;
        boolean z9 = this.dubbed;
        Long l8 = this.airingAt;
        StringBuilder sb = new StringBuilder("EpisodeItem(pipeId=");
        sb.append(str);
        sb.append(", number=");
        sb.append(d8);
        AbstractC0203L.m525z(sb, ", title=", str2, ", image=", str3);
        sb.append(", filler=");
        sb.append(z8);
        sb.append(", airDate=");
        sb.append(str4);
        sb.append(", overview=");
        sb.append(str5);
        sb.append(", runtime=");
        sb.append(num);
        sb.append(", rating=");
        sb.append(d9);
        sb.append(", dubbed=");
        sb.append(z9);
        sb.append(", airingAt=");
        sb.append(l8);
        sb.append(")");
        return sb.toString();
    }

    public EpisodeItem(String str, double d8, String str2, String str3, boolean z8, String str4, String str5, Integer num, Double d9, boolean z9, Long l8) {
        AbstractC5444k.m9028h(str, "pipeId");
        this.pipeId = str;
        this.number = d8;
        this.title = str2;
        this.image = str3;
        this.filler = z8;
        this.airDate = str4;
        this.overview = str5;
        this.runtime = num;
        this.rating = d9;
        this.dubbed = z9;
        this.airingAt = l8;
    }

    public /* synthetic */ EpisodeItem(String str, double d8, String str2, String str3, boolean z8, String str4, String str5, Integer num, Double d9, boolean z9, Long l8, int i8, AbstractC5439f abstractC5439f) {
        this(str, d8, str2, str3, z8, (i8 & 32) != 0 ? null : str4, (i8 & 64) != 0 ? null : str5, (i8 & 128) != 0 ? null : num, (i8 & 256) != 0 ? null : d9, (i8 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) != 0 ? false : z9, (i8 & 1024) != 0 ? null : l8);
    }
}
