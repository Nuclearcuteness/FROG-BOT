package com.anilili.data.model;

import java.util.Locale;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11581Z;
import p414v7.C11589d0;

/* loaded from: classes.dex */
public final class Trailer {
    public static final int $stable = 0;
    public static final Companion Companion = new Companion(null);

    /* renamed from: id */
    private final String f26545id;
    private final String site;
    private final String thumbnail;

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return Trailer$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    public Trailer() {
        this((String) null, (String) null, (String) null, 7, (AbstractC5439f) null);
    }

    public static /* synthetic */ Trailer copy$default(Trailer trailer, String str, String str2, String str3, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            str = trailer.f26545id;
        }
        if ((i8 & 2) != 0) {
            str2 = trailer.site;
        }
        if ((i8 & 4) != 0) {
            str3 = trailer.thumbnail;
        }
        return trailer.copy(str, str2, str3);
    }

    public static final /* synthetic */ void write$Self$app_mobileRelease(Trailer trailer, InterfaceC11322b interfaceC11322b, SerialDescriptor serialDescriptor) {
        if (interfaceC11322b.mo16156n(serialDescriptor, 0) || trailer.f26545id != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 0, C11589d0.f49223a, trailer.f26545id);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 1) || trailer.site != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 1, C11589d0.f49223a, trailer.site);
        }
        if (!interfaceC11322b.mo16156n(serialDescriptor, 2) && trailer.thumbnail == null) {
            return;
        }
        interfaceC11322b.mo16150F(serialDescriptor, 2, C11589d0.f49223a, trailer.thumbnail);
    }

    public final String component1() {
        return this.f26545id;
    }

    public final String component2() {
        return this.site;
    }

    public final String component3() {
        return this.thumbnail;
    }

    public final Trailer copy(String str, String str2, String str3) {
        return new Trailer(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Trailer)) {
            return false;
        }
        Trailer trailer = (Trailer) obj;
        return AbstractC5444k.m9023c(this.f26545id, trailer.f26545id) && AbstractC5444k.m9023c(this.site, trailer.site) && AbstractC5444k.m9023c(this.thumbnail, trailer.thumbnail);
    }

    public final String getId() {
        return this.f26545id;
    }

    public final String getSite() {
        return this.site;
    }

    public final String getThumbnail() {
        return this.thumbnail;
    }

    public final String getWatchUrl() {
        String obj;
        String str;
        String str2 = this.f26545id;
        if (str2 != null && (obj = AbstractC7049p.m12333E1(str2).toString()) != null) {
            if (obj.length() <= 0) {
                obj = null;
            }
            if (obj != null) {
                String str3 = this.site;
                if (str3 != null) {
                    str = str3.toLowerCase(Locale.ROOT);
                    AbstractC5444k.m9027g(str, "toLowerCase(...)");
                } else {
                    str = null;
                }
                if (AbstractC5444k.m9023c(str, "youtube")) {
                    return "https://www.youtube.com/watch?v=".concat(obj);
                }
                if (AbstractC5444k.m9023c(str, "dailymotion")) {
                    return "https://www.dailymotion.com/video/".concat(obj);
                }
            }
        }
        return null;
    }

    public int hashCode() {
        String str = this.f26545id;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.site;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.thumbnail;
        return hashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        String str = this.f26545id;
        String str2 = this.site;
        return AbstractC5147m.m8448s(AbstractC0203L.m519t("Trailer(id=", str, ", site=", str2, ", thumbnail="), this.thumbnail, ")");
    }

    public /* synthetic */ Trailer(int i8, String str, String str2, String str3, AbstractC11581Z abstractC11581Z) {
        if ((i8 & 1) == 0) {
            this.f26545id = null;
        } else {
            this.f26545id = str;
        }
        if ((i8 & 2) == 0) {
            this.site = null;
        } else {
            this.site = str2;
        }
        if ((i8 & 4) == 0) {
            this.thumbnail = null;
        } else {
            this.thumbnail = str3;
        }
    }

    public Trailer(String str, String str2, String str3) {
        this.f26545id = str;
        this.site = str2;
        this.thumbnail = str3;
    }

    public /* synthetic */ Trailer(String str, String str2, String str3, int i8, AbstractC5439f abstractC5439f) {
        this((i8 & 1) != 0 ? null : str, (i8 & 2) != 0 ? null : str2, (i8 & 4) != 0 ? null : str3);
    }
}
