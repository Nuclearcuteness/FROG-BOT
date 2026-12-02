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
public final class StreamingEpisode {
    public static final int $stable = 0;
    public static final Companion Companion = new Companion(null);
    private final String site;
    private final String thumbnail;
    private final String title;
    private final String url;

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return StreamingEpisode$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    public StreamingEpisode() {
        this((String) null, (String) null, (String) null, (String) null, 15, (AbstractC5439f) null);
    }

    public static /* synthetic */ StreamingEpisode copy$default(StreamingEpisode streamingEpisode, String str, String str2, String str3, String str4, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            str = streamingEpisode.title;
        }
        if ((i8 & 2) != 0) {
            str2 = streamingEpisode.thumbnail;
        }
        if ((i8 & 4) != 0) {
            str3 = streamingEpisode.url;
        }
        if ((i8 & 8) != 0) {
            str4 = streamingEpisode.site;
        }
        return streamingEpisode.copy(str, str2, str3, str4);
    }

    public static final /* synthetic */ void write$Self$app_mobileRelease(StreamingEpisode streamingEpisode, InterfaceC11322b interfaceC11322b, SerialDescriptor serialDescriptor) {
        if (interfaceC11322b.mo16156n(serialDescriptor, 0) || streamingEpisode.title != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 0, C11589d0.f49223a, streamingEpisode.title);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 1) || streamingEpisode.thumbnail != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 1, C11589d0.f49223a, streamingEpisode.thumbnail);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 2) || streamingEpisode.url != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 2, C11589d0.f49223a, streamingEpisode.url);
        }
        if (!interfaceC11322b.mo16156n(serialDescriptor, 3) && streamingEpisode.site == null) {
            return;
        }
        interfaceC11322b.mo16150F(serialDescriptor, 3, C11589d0.f49223a, streamingEpisode.site);
    }

    public final String component1() {
        return this.title;
    }

    public final String component2() {
        return this.thumbnail;
    }

    public final String component3() {
        return this.url;
    }

    public final String component4() {
        return this.site;
    }

    public final StreamingEpisode copy(String str, String str2, String str3, String str4) {
        return new StreamingEpisode(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StreamingEpisode)) {
            return false;
        }
        StreamingEpisode streamingEpisode = (StreamingEpisode) obj;
        return AbstractC5444k.m9023c(this.title, streamingEpisode.title) && AbstractC5444k.m9023c(this.thumbnail, streamingEpisode.thumbnail) && AbstractC5444k.m9023c(this.url, streamingEpisode.url) && AbstractC5444k.m9023c(this.site, streamingEpisode.site);
    }

    public final String getSite() {
        return this.site;
    }

    public final String getThumbnail() {
        return this.thumbnail;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        String str = this.title;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.thumbnail;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.url;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.site;
        return hashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        String str = this.title;
        String str2 = this.thumbnail;
        String str3 = this.url;
        String str4 = this.site;
        StringBuilder m519t = AbstractC0203L.m519t("StreamingEpisode(title=", str, ", thumbnail=", str2, ", url=");
        m519t.append(str3);
        m519t.append(", site=");
        m519t.append(str4);
        m519t.append(")");
        return m519t.toString();
    }

    public /* synthetic */ StreamingEpisode(int i8, String str, String str2, String str3, String str4, AbstractC11581Z abstractC11581Z) {
        if ((i8 & 1) == 0) {
            this.title = null;
        } else {
            this.title = str;
        }
        if ((i8 & 2) == 0) {
            this.thumbnail = null;
        } else {
            this.thumbnail = str2;
        }
        if ((i8 & 4) == 0) {
            this.url = null;
        } else {
            this.url = str3;
        }
        if ((i8 & 8) == 0) {
            this.site = null;
        } else {
            this.site = str4;
        }
    }

    public StreamingEpisode(String str, String str2, String str3, String str4) {
        this.title = str;
        this.thumbnail = str2;
        this.url = str3;
        this.site = str4;
    }

    public /* synthetic */ StreamingEpisode(String str, String str2, String str3, String str4, int i8, AbstractC5439f abstractC5439f) {
        this((i8 & 1) != 0 ? null : str, (i8 & 2) != 0 ? null : str2, (i8 & 4) != 0 ? null : str3, (i8 & 8) != 0 ? null : str4);
    }
}
