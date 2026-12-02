package com.anilili.data.model;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p008B.AbstractC0203L;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11581Z;
import p414v7.C11589d0;

/* loaded from: classes.dex */
public final class MediaTitle {
    public static final int $stable = 0;
    public static final Companion Companion = new Companion(null);
    private final String english;

    /* renamed from: native, reason: not valid java name */
    private final String f52747native;
    private final String romaji;
    private final String userPreferred;

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return MediaTitle$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    public MediaTitle() {
        this((String) null, (String) null, (String) null, (String) null, 15, (AbstractC5439f) null);
    }

    public static /* synthetic */ MediaTitle copy$default(MediaTitle mediaTitle, String str, String str2, String str3, String str4, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            str = mediaTitle.romaji;
        }
        if ((i8 & 2) != 0) {
            str2 = mediaTitle.english;
        }
        if ((i8 & 4) != 0) {
            str3 = mediaTitle.f52747native;
        }
        if ((i8 & 8) != 0) {
            str4 = mediaTitle.userPreferred;
        }
        return mediaTitle.copy(str, str2, str3, str4);
    }

    public static final /* synthetic */ void write$Self$app_mobileRelease(MediaTitle mediaTitle, InterfaceC11322b interfaceC11322b, SerialDescriptor serialDescriptor) {
        if (interfaceC11322b.mo16156n(serialDescriptor, 0) || mediaTitle.romaji != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 0, C11589d0.f49223a, mediaTitle.romaji);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 1) || mediaTitle.english != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 1, C11589d0.f49223a, mediaTitle.english);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 2) || mediaTitle.f52747native != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 2, C11589d0.f49223a, mediaTitle.f52747native);
        }
        if (!interfaceC11322b.mo16156n(serialDescriptor, 3) && mediaTitle.userPreferred == null) {
            return;
        }
        interfaceC11322b.mo16150F(serialDescriptor, 3, C11589d0.f49223a, mediaTitle.userPreferred);
    }

    public final String component1() {
        return this.romaji;
    }

    public final String component2() {
        return this.english;
    }

    public final String component3() {
        return this.f52747native;
    }

    public final String component4() {
        return this.userPreferred;
    }

    public final MediaTitle copy(String str, String str2, String str3, String str4) {
        return new MediaTitle(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaTitle)) {
            return false;
        }
        MediaTitle mediaTitle = (MediaTitle) obj;
        return AbstractC5444k.m9023c(this.romaji, mediaTitle.romaji) && AbstractC5444k.m9023c(this.english, mediaTitle.english) && AbstractC5444k.m9023c(this.f52747native, mediaTitle.f52747native) && AbstractC5444k.m9023c(this.userPreferred, mediaTitle.userPreferred);
    }

    public final String getEnglish() {
        return this.english;
    }

    public final String getNative() {
        return this.f52747native;
    }

    public final String getPreferred() {
        String str = this.english;
        if (str != null) {
            return str;
        }
        String str2 = this.userPreferred;
        if (str2 != null) {
            return str2;
        }
        String str3 = this.romaji;
        if (str3 != null) {
            return str3;
        }
        String str4 = this.f52747native;
        return str4 == null ? "Untitled" : str4;
    }

    public final String getRomaji() {
        return this.romaji;
    }

    public final String getUserPreferred() {
        return this.userPreferred;
    }

    public int hashCode() {
        String str = this.romaji;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.english;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f52747native;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.userPreferred;
        return hashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        String str = this.romaji;
        String str2 = this.english;
        String str3 = this.f52747native;
        String str4 = this.userPreferred;
        StringBuilder m519t = AbstractC0203L.m519t("MediaTitle(romaji=", str, ", english=", str2, ", native=");
        m519t.append(str3);
        m519t.append(", userPreferred=");
        m519t.append(str4);
        m519t.append(")");
        return m519t.toString();
    }

    public /* synthetic */ MediaTitle(int i8, String str, String str2, String str3, String str4, AbstractC11581Z abstractC11581Z) {
        if ((i8 & 1) == 0) {
            this.romaji = null;
        } else {
            this.romaji = str;
        }
        if ((i8 & 2) == 0) {
            this.english = null;
        } else {
            this.english = str2;
        }
        if ((i8 & 4) == 0) {
            this.f52747native = null;
        } else {
            this.f52747native = str3;
        }
        if ((i8 & 8) == 0) {
            this.userPreferred = null;
        } else {
            this.userPreferred = str4;
        }
    }

    public MediaTitle(String str, String str2, String str3, String str4) {
        this.romaji = str;
        this.english = str2;
        this.f52747native = str3;
        this.userPreferred = str4;
    }

    public /* synthetic */ MediaTitle(String str, String str2, String str3, String str4, int i8, AbstractC5439f abstractC5439f) {
        this((i8 & 1) != 0 ? null : str, (i8 & 2) != 0 ? null : str2, (i8 & 4) != 0 ? null : str3, (i8 & 8) != 0 ? null : str4);
    }
}
