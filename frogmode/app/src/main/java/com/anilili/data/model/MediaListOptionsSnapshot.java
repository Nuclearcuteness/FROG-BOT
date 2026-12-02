package com.anilili.data.model;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11581Z;

/* loaded from: classes3.dex */
public final class MediaListOptionsSnapshot {
    private final MediaListTypeOptionsSnapshot animeList;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return MediaListOptionsSnapshot$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MediaListOptionsSnapshot() {
        this((MediaListTypeOptionsSnapshot) null, 1, (AbstractC5439f) (0 == true ? 1 : 0));
    }

    public static /* synthetic */ MediaListOptionsSnapshot copy$default(MediaListOptionsSnapshot mediaListOptionsSnapshot, MediaListTypeOptionsSnapshot mediaListTypeOptionsSnapshot, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            mediaListTypeOptionsSnapshot = mediaListOptionsSnapshot.animeList;
        }
        return mediaListOptionsSnapshot.copy(mediaListTypeOptionsSnapshot);
    }

    public static final /* synthetic */ void write$Self$app_mobileRelease(MediaListOptionsSnapshot mediaListOptionsSnapshot, InterfaceC11322b interfaceC11322b, SerialDescriptor serialDescriptor) {
        if (!interfaceC11322b.mo16156n(serialDescriptor, 0) && mediaListOptionsSnapshot.animeList == null) {
            return;
        }
        interfaceC11322b.mo16150F(serialDescriptor, 0, MediaListTypeOptionsSnapshot$$serializer.INSTANCE, mediaListOptionsSnapshot.animeList);
    }

    public final MediaListTypeOptionsSnapshot component1() {
        return this.animeList;
    }

    public final MediaListOptionsSnapshot copy(MediaListTypeOptionsSnapshot mediaListTypeOptionsSnapshot) {
        return new MediaListOptionsSnapshot(mediaListTypeOptionsSnapshot);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MediaListOptionsSnapshot) && AbstractC5444k.m9023c(this.animeList, ((MediaListOptionsSnapshot) obj).animeList);
    }

    public final MediaListTypeOptionsSnapshot getAnimeList() {
        return this.animeList;
    }

    public int hashCode() {
        MediaListTypeOptionsSnapshot mediaListTypeOptionsSnapshot = this.animeList;
        if (mediaListTypeOptionsSnapshot == null) {
            return 0;
        }
        return mediaListTypeOptionsSnapshot.hashCode();
    }

    public String toString() {
        return "MediaListOptionsSnapshot(animeList=" + this.animeList + ")";
    }

    public /* synthetic */ MediaListOptionsSnapshot(int i8, MediaListTypeOptionsSnapshot mediaListTypeOptionsSnapshot, AbstractC11581Z abstractC11581Z) {
        if ((i8 & 1) == 0) {
            this.animeList = null;
        } else {
            this.animeList = mediaListTypeOptionsSnapshot;
        }
    }

    public MediaListOptionsSnapshot(MediaListTypeOptionsSnapshot mediaListTypeOptionsSnapshot) {
        this.animeList = mediaListTypeOptionsSnapshot;
    }

    public /* synthetic */ MediaListOptionsSnapshot(MediaListTypeOptionsSnapshot mediaListTypeOptionsSnapshot, int i8, AbstractC5439f abstractC5439f) {
        this((i8 & 1) != 0 ? null : mediaListTypeOptionsSnapshot);
    }
}
