package com.anilili.data.model;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11581Z;
import p414v7.C11589d0;

/* loaded from: classes.dex */
public final class CoverImage {
    public static final int $stable = 0;
    public static final Companion Companion = new Companion(null);
    private final String color;
    private final String extraLarge;
    private final String large;

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return CoverImage$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    public CoverImage() {
        this((String) null, (String) null, (String) null, 7, (AbstractC5439f) null);
    }

    public static /* synthetic */ CoverImage copy$default(CoverImage coverImage, String str, String str2, String str3, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            str = coverImage.large;
        }
        if ((i8 & 2) != 0) {
            str2 = coverImage.extraLarge;
        }
        if ((i8 & 4) != 0) {
            str3 = coverImage.color;
        }
        return coverImage.copy(str, str2, str3);
    }

    public static final /* synthetic */ void write$Self$app_mobileRelease(CoverImage coverImage, InterfaceC11322b interfaceC11322b, SerialDescriptor serialDescriptor) {
        if (interfaceC11322b.mo16156n(serialDescriptor, 0) || coverImage.large != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 0, C11589d0.f49223a, coverImage.large);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 1) || coverImage.extraLarge != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 1, C11589d0.f49223a, coverImage.extraLarge);
        }
        if (!interfaceC11322b.mo16156n(serialDescriptor, 2) && coverImage.color == null) {
            return;
        }
        interfaceC11322b.mo16150F(serialDescriptor, 2, C11589d0.f49223a, coverImage.color);
    }

    public final String component1() {
        return this.large;
    }

    public final String component2() {
        return this.extraLarge;
    }

    public final String component3() {
        return this.color;
    }

    public final CoverImage copy(String str, String str2, String str3) {
        return new CoverImage(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CoverImage)) {
            return false;
        }
        CoverImage coverImage = (CoverImage) obj;
        return AbstractC5444k.m9023c(this.large, coverImage.large) && AbstractC5444k.m9023c(this.extraLarge, coverImage.extraLarge) && AbstractC5444k.m9023c(this.color, coverImage.color);
    }

    public final String getBest() {
        String str = this.extraLarge;
        return str == null ? this.large : str;
    }

    public final String getColor() {
        return this.color;
    }

    public final String getExtraLarge() {
        return this.extraLarge;
    }

    public final String getLarge() {
        return this.large;
    }

    public int hashCode() {
        String str = this.large;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.extraLarge;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.color;
        return hashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        String str = this.large;
        String str2 = this.extraLarge;
        return AbstractC5147m.m8448s(AbstractC0203L.m519t("CoverImage(large=", str, ", extraLarge=", str2, ", color="), this.color, ")");
    }

    public /* synthetic */ CoverImage(int i8, String str, String str2, String str3, AbstractC11581Z abstractC11581Z) {
        if ((i8 & 1) == 0) {
            this.large = null;
        } else {
            this.large = str;
        }
        if ((i8 & 2) == 0) {
            this.extraLarge = null;
        } else {
            this.extraLarge = str2;
        }
        if ((i8 & 4) == 0) {
            this.color = null;
        } else {
            this.color = str3;
        }
    }

    public CoverImage(String str, String str2, String str3) {
        this.large = str;
        this.extraLarge = str2;
        this.color = str3;
    }

    public /* synthetic */ CoverImage(String str, String str2, String str3, int i8, AbstractC5439f abstractC5439f) {
        this((i8 & 1) != 0 ? null : str, (i8 & 2) != 0 ? null : str2, (i8 & 4) != 0 ? null : str3);
    }
}
