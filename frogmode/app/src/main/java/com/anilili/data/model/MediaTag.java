package com.anilili.data.model;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p008B.AbstractC0203L;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p271f3.AbstractC7166j;
import p395t2.AbstractC10980c;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11572P;
import p414v7.AbstractC11581Z;
import p414v7.C11561E;
import p414v7.C11589d0;

/* loaded from: classes.dex */
public final class MediaTag {
    public static final int $stable = 0;
    public static final Companion Companion = new Companion(null);
    private final String category;
    private final String description;
    private final boolean isAdult;
    private final boolean isGeneralSpoiler;
    private final boolean isMediaSpoiler;
    private final String name;
    private final Integer rank;

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return MediaTag$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    public /* synthetic */ MediaTag(int i8, String str, String str2, String str3, boolean z8, Integer num, boolean z9, boolean z10, AbstractC11581Z abstractC11581Z) {
        if (1 != (i8 & 1)) {
            AbstractC11572P.m18854e(i8, 1, MediaTag$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.name = str;
        if ((i8 & 2) == 0) {
            this.description = null;
        } else {
            this.description = str2;
        }
        if ((i8 & 4) == 0) {
            this.category = null;
        } else {
            this.category = str3;
        }
        if ((i8 & 8) == 0) {
            this.isAdult = false;
        } else {
            this.isAdult = z8;
        }
        if ((i8 & 16) == 0) {
            this.rank = null;
        } else {
            this.rank = num;
        }
        if ((i8 & 32) == 0) {
            this.isMediaSpoiler = false;
        } else {
            this.isMediaSpoiler = z9;
        }
        if ((i8 & 64) == 0) {
            this.isGeneralSpoiler = false;
        } else {
            this.isGeneralSpoiler = z10;
        }
    }

    public static /* synthetic */ MediaTag copy$default(MediaTag mediaTag, String str, String str2, String str3, boolean z8, Integer num, boolean z9, boolean z10, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            str = mediaTag.name;
        }
        if ((i8 & 2) != 0) {
            str2 = mediaTag.description;
        }
        if ((i8 & 4) != 0) {
            str3 = mediaTag.category;
        }
        if ((i8 & 8) != 0) {
            z8 = mediaTag.isAdult;
        }
        if ((i8 & 16) != 0) {
            num = mediaTag.rank;
        }
        if ((i8 & 32) != 0) {
            z9 = mediaTag.isMediaSpoiler;
        }
        if ((i8 & 64) != 0) {
            z10 = mediaTag.isGeneralSpoiler;
        }
        boolean z11 = z9;
        boolean z12 = z10;
        Integer num2 = num;
        String str4 = str3;
        return mediaTag.copy(str, str2, str4, z8, num2, z11, z12);
    }

    public static final /* synthetic */ void write$Self$app_mobileRelease(MediaTag mediaTag, InterfaceC11322b interfaceC11322b, SerialDescriptor serialDescriptor) {
        interfaceC11322b.mo16149E(serialDescriptor, 0, mediaTag.name);
        if (interfaceC11322b.mo16156n(serialDescriptor, 1) || mediaTag.description != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 1, C11589d0.f49223a, mediaTag.description);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 2) || mediaTag.category != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 2, C11589d0.f49223a, mediaTag.category);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 3) || mediaTag.isAdult) {
            interfaceC11322b.mo16148C(serialDescriptor, 3, mediaTag.isAdult);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 4) || mediaTag.rank != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 4, C11561E.f49173a, mediaTag.rank);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 5) || mediaTag.isMediaSpoiler) {
            interfaceC11322b.mo16148C(serialDescriptor, 5, mediaTag.isMediaSpoiler);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 6) || mediaTag.isGeneralSpoiler) {
            interfaceC11322b.mo16148C(serialDescriptor, 6, mediaTag.isGeneralSpoiler);
        }
    }

    public final String component1() {
        return this.name;
    }

    public final String component2() {
        return this.description;
    }

    public final String component3() {
        return this.category;
    }

    public final boolean component4() {
        return this.isAdult;
    }

    public final Integer component5() {
        return this.rank;
    }

    public final boolean component6() {
        return this.isMediaSpoiler;
    }

    public final boolean component7() {
        return this.isGeneralSpoiler;
    }

    public final MediaTag copy(String str, String str2, String str3, boolean z8, Integer num, boolean z9, boolean z10) {
        AbstractC5444k.m9028h(str, "name");
        return new MediaTag(str, str2, str3, z8, num, z9, z10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaTag)) {
            return false;
        }
        MediaTag mediaTag = (MediaTag) obj;
        return AbstractC5444k.m9023c(this.name, mediaTag.name) && AbstractC5444k.m9023c(this.description, mediaTag.description) && AbstractC5444k.m9023c(this.category, mediaTag.category) && this.isAdult == mediaTag.isAdult && AbstractC5444k.m9023c(this.rank, mediaTag.rank) && this.isMediaSpoiler == mediaTag.isMediaSpoiler && this.isGeneralSpoiler == mediaTag.isGeneralSpoiler;
    }

    public final String getCategory() {
        return this.category;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getName() {
        return this.name;
    }

    public final Integer getRank() {
        return this.rank;
    }

    public int hashCode() {
        int hashCode = this.name.hashCode() * 31;
        String str = this.description;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.category;
        int m17930l = (AbstractC10980c.m17930l(this.isAdult) + ((hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
        Integer num = this.rank;
        return AbstractC10980c.m17930l(this.isGeneralSpoiler) + ((AbstractC10980c.m17930l(this.isMediaSpoiler) + ((m17930l + (num != null ? num.hashCode() : 0)) * 31)) * 31);
    }

    public final boolean isAdult() {
        return this.isAdult;
    }

    public final boolean isGeneralSpoiler() {
        return this.isGeneralSpoiler;
    }

    public final boolean isMediaSpoiler() {
        return this.isMediaSpoiler;
    }

    public String toString() {
        String str = this.name;
        String str2 = this.description;
        String str3 = this.category;
        boolean z8 = this.isAdult;
        Integer num = this.rank;
        boolean z9 = this.isMediaSpoiler;
        boolean z10 = this.isGeneralSpoiler;
        StringBuilder m519t = AbstractC0203L.m519t("MediaTag(name=", str, ", description=", str2, ", category=");
        m519t.append(str3);
        m519t.append(", isAdult=");
        m519t.append(z8);
        m519t.append(", rank=");
        m519t.append(num);
        m519t.append(", isMediaSpoiler=");
        m519t.append(z9);
        m519t.append(", isGeneralSpoiler=");
        return AbstractC7166j.m12520n(")", m519t, z10);
    }

    public MediaTag(String str, String str2, String str3, boolean z8, Integer num, boolean z9, boolean z10) {
        AbstractC5444k.m9028h(str, "name");
        this.name = str;
        this.description = str2;
        this.category = str3;
        this.isAdult = z8;
        this.rank = num;
        this.isMediaSpoiler = z9;
        this.isGeneralSpoiler = z10;
    }

    public /* synthetic */ MediaTag(String str, String str2, String str3, boolean z8, Integer num, boolean z9, boolean z10, int i8, AbstractC5439f abstractC5439f) {
        this(str, (i8 & 2) != 0 ? null : str2, (i8 & 4) != 0 ? null : str3, (i8 & 8) != 0 ? false : z8, (i8 & 16) != 0 ? null : num, (i8 & 32) != 0 ? false : z9, (i8 & 64) != 0 ? false : z10);
    }
}
