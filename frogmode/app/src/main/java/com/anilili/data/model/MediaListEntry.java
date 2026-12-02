package com.anilili.data.model;

import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p005A4.AbstractC0165m;
import p008B.AbstractC0203L;
import p050F6.C1157z;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11581Z;
import p414v7.C11589d0;

/* loaded from: classes3.dex */
public final class MediaListEntry {
    private final List<String> customLists;
    private final boolean hiddenFromStatusLists;

    /* renamed from: id */
    private final int f26543id;
    private final Media media;
    private final int progress;
    private final double score;
    private final String status;
    private final long updatedAt;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return MediaListEntry$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    public MediaListEntry() {
        this(0, 0, 0.0d, (String) null, 0L, (Media) null, false, (List) null, 255, (AbstractC5439f) null);
    }

    public static /* synthetic */ MediaListEntry copy$default(MediaListEntry mediaListEntry, int i8, int i9, double d8, String str, long j8, Media media, boolean z8, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i8 = mediaListEntry.f26543id;
        }
        if ((i10 & 2) != 0) {
            i9 = mediaListEntry.progress;
        }
        if ((i10 & 4) != 0) {
            d8 = mediaListEntry.score;
        }
        if ((i10 & 8) != 0) {
            str = mediaListEntry.status;
        }
        if ((i10 & 16) != 0) {
            j8 = mediaListEntry.updatedAt;
        }
        if ((i10 & 32) != 0) {
            media = mediaListEntry.media;
        }
        if ((i10 & 64) != 0) {
            z8 = mediaListEntry.hiddenFromStatusLists;
        }
        if ((i10 & 128) != 0) {
            list = mediaListEntry.customLists;
        }
        List list2 = list;
        Media media2 = media;
        String str2 = str;
        double d9 = d8;
        return mediaListEntry.copy(i8, i9, d9, str2, j8, media2, z8, list2);
    }

    public static /* synthetic */ void getCustomLists$annotations() {
    }

    public static final /* synthetic */ void write$Self$app_mobileRelease(MediaListEntry mediaListEntry, InterfaceC11322b interfaceC11322b, SerialDescriptor serialDescriptor) {
        if (interfaceC11322b.mo16156n(serialDescriptor, 0) || mediaListEntry.f26543id != 0) {
            interfaceC11322b.mo16158r(0, mediaListEntry.f26543id, serialDescriptor);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 1) || mediaListEntry.progress != 0) {
            interfaceC11322b.mo16158r(1, mediaListEntry.progress, serialDescriptor);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 2) || Double.compare(mediaListEntry.score, 0.0d) != 0) {
            interfaceC11322b.mo16160v(serialDescriptor, 2, mediaListEntry.score);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 3) || mediaListEntry.status != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 3, C11589d0.f49223a, mediaListEntry.status);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 4) || mediaListEntry.updatedAt != 0) {
            interfaceC11322b.mo16147B(serialDescriptor, 4, mediaListEntry.updatedAt);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 5) || mediaListEntry.media != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 5, Media$$serializer.INSTANCE, mediaListEntry.media);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 6) || mediaListEntry.hiddenFromStatusLists) {
            interfaceC11322b.mo16148C(serialDescriptor, 6, mediaListEntry.hiddenFromStatusLists);
        }
        if (!interfaceC11322b.mo16156n(serialDescriptor, 7) && AbstractC5444k.m9023c(mediaListEntry.customLists, C1157z.f3959m)) {
            return;
        }
        interfaceC11322b.mo16154i(serialDescriptor, 7, CustomListNamesSerializer.INSTANCE, mediaListEntry.customLists);
    }

    public final int component1() {
        return this.f26543id;
    }

    public final int component2() {
        return this.progress;
    }

    public final double component3() {
        return this.score;
    }

    public final String component4() {
        return this.status;
    }

    public final long component5() {
        return this.updatedAt;
    }

    public final Media component6() {
        return this.media;
    }

    public final boolean component7() {
        return this.hiddenFromStatusLists;
    }

    public final List<String> component8() {
        return this.customLists;
    }

    public final MediaListEntry copy(int i8, int i9, double d8, String str, long j8, Media media, boolean z8, List<String> list) {
        AbstractC5444k.m9028h(list, "customLists");
        return new MediaListEntry(i8, i9, d8, str, j8, media, z8, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaListEntry)) {
            return false;
        }
        MediaListEntry mediaListEntry = (MediaListEntry) obj;
        return this.f26543id == mediaListEntry.f26543id && this.progress == mediaListEntry.progress && Double.compare(this.score, mediaListEntry.score) == 0 && AbstractC5444k.m9023c(this.status, mediaListEntry.status) && this.updatedAt == mediaListEntry.updatedAt && AbstractC5444k.m9023c(this.media, mediaListEntry.media) && this.hiddenFromStatusLists == mediaListEntry.hiddenFromStatusLists && AbstractC5444k.m9023c(this.customLists, mediaListEntry.customLists);
    }

    public final List<String> getCustomLists() {
        return this.customLists;
    }

    public final boolean getHiddenFromStatusLists() {
        return this.hiddenFromStatusLists;
    }

    public final int getId() {
        return this.f26543id;
    }

    public final Media getMedia() {
        return this.media;
    }

    public final int getProgress() {
        return this.progress;
    }

    public final double getScore() {
        return this.score;
    }

    public final String getStatus() {
        return this.status;
    }

    public final long getUpdatedAt() {
        return this.updatedAt;
    }

    public int hashCode() {
        int i8 = ((this.f26543id * 31) + this.progress) * 31;
        long doubleToLongBits = Double.doubleToLongBits(this.score);
        int i9 = (i8 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)))) * 31;
        String str = this.status;
        int hashCode = str == null ? 0 : str.hashCode();
        long j8 = this.updatedAt;
        int i10 = (((i9 + hashCode) * 31) + ((int) (j8 ^ (j8 >>> 32)))) * 31;
        Media media = this.media;
        return this.customLists.hashCode() + ((((i10 + (media != null ? media.hashCode() : 0)) * 31) + (this.hiddenFromStatusLists ? 1231 : 1237)) * 31);
    }

    public String toString() {
        int i8 = this.f26543id;
        int i9 = this.progress;
        double d8 = this.score;
        String str = this.status;
        long j8 = this.updatedAt;
        Media media = this.media;
        boolean z8 = this.hiddenFromStatusLists;
        List<String> list = this.customLists;
        StringBuilder m517r = AbstractC0203L.m517r(i8, i9, "MediaListEntry(id=", ", progress=", ", score=");
        m517r.append(d8);
        m517r.append(", status=");
        m517r.append(str);
        m517r.append(", updatedAt=");
        m517r.append(j8);
        m517r.append(", media=");
        m517r.append(media);
        m517r.append(", hiddenFromStatusLists=");
        m517r.append(z8);
        m517r.append(", customLists=");
        return AbstractC0165m.m379B(m517r, list, ")");
    }

    public /* synthetic */ MediaListEntry(int i8, int i9, int i10, double d8, String str, long j8, Media media, boolean z8, List list, AbstractC11581Z abstractC11581Z) {
        if ((i8 & 1) == 0) {
            this.f26543id = 0;
        } else {
            this.f26543id = i9;
        }
        if ((i8 & 2) == 0) {
            this.progress = 0;
        } else {
            this.progress = i10;
        }
        if ((i8 & 4) == 0) {
            this.score = 0.0d;
        } else {
            this.score = d8;
        }
        if ((i8 & 8) == 0) {
            this.status = null;
        } else {
            this.status = str;
        }
        if ((i8 & 16) == 0) {
            this.updatedAt = 0L;
        } else {
            this.updatedAt = j8;
        }
        if ((i8 & 32) == 0) {
            this.media = null;
        } else {
            this.media = media;
        }
        if ((i8 & 64) == 0) {
            this.hiddenFromStatusLists = false;
        } else {
            this.hiddenFromStatusLists = z8;
        }
        if ((i8 & 128) == 0) {
            this.customLists = C1157z.f3959m;
        } else {
            this.customLists = list;
        }
    }

    public MediaListEntry(int i8, int i9, double d8, String str, long j8, Media media, boolean z8, List<String> list) {
        AbstractC5444k.m9028h(list, "customLists");
        this.f26543id = i8;
        this.progress = i9;
        this.score = d8;
        this.status = str;
        this.updatedAt = j8;
        this.media = media;
        this.hiddenFromStatusLists = z8;
        this.customLists = list;
    }

    public /* synthetic */ MediaListEntry(int i8, int i9, double d8, String str, long j8, Media media, boolean z8, List list, int i10, AbstractC5439f abstractC5439f) {
        this((i10 & 1) != 0 ? 0 : i8, (i10 & 2) != 0 ? 0 : i9, (i10 & 4) != 0 ? 0.0d : d8, (i10 & 8) != 0 ? null : str, (i10 & 16) != 0 ? 0L : j8, (i10 & 32) != 0 ? null : media, (i10 & 64) != 0 ? false : z8, (i10 & 128) != 0 ? C1157z.f3959m : list);
    }
}
