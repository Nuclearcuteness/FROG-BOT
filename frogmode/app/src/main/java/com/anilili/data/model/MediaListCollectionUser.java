package com.anilili.data.model;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11581Z;

/* loaded from: classes3.dex */
public final class MediaListCollectionUser {
    private final MediaListOptionsSnapshot mediaListOptions;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return MediaListCollectionUser$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MediaListCollectionUser() {
        this((MediaListOptionsSnapshot) null, 1, (AbstractC5439f) (0 == true ? 1 : 0));
    }

    public static /* synthetic */ MediaListCollectionUser copy$default(MediaListCollectionUser mediaListCollectionUser, MediaListOptionsSnapshot mediaListOptionsSnapshot, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            mediaListOptionsSnapshot = mediaListCollectionUser.mediaListOptions;
        }
        return mediaListCollectionUser.copy(mediaListOptionsSnapshot);
    }

    public static final /* synthetic */ void write$Self$app_mobileRelease(MediaListCollectionUser mediaListCollectionUser, InterfaceC11322b interfaceC11322b, SerialDescriptor serialDescriptor) {
        if (!interfaceC11322b.mo16156n(serialDescriptor, 0) && mediaListCollectionUser.mediaListOptions == null) {
            return;
        }
        interfaceC11322b.mo16150F(serialDescriptor, 0, MediaListOptionsSnapshot$$serializer.INSTANCE, mediaListCollectionUser.mediaListOptions);
    }

    public final MediaListOptionsSnapshot component1() {
        return this.mediaListOptions;
    }

    public final MediaListCollectionUser copy(MediaListOptionsSnapshot mediaListOptionsSnapshot) {
        return new MediaListCollectionUser(mediaListOptionsSnapshot);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MediaListCollectionUser) && AbstractC5444k.m9023c(this.mediaListOptions, ((MediaListCollectionUser) obj).mediaListOptions);
    }

    public final MediaListOptionsSnapshot getMediaListOptions() {
        return this.mediaListOptions;
    }

    public int hashCode() {
        MediaListOptionsSnapshot mediaListOptionsSnapshot = this.mediaListOptions;
        if (mediaListOptionsSnapshot == null) {
            return 0;
        }
        return mediaListOptionsSnapshot.hashCode();
    }

    public String toString() {
        return "MediaListCollectionUser(mediaListOptions=" + this.mediaListOptions + ")";
    }

    public /* synthetic */ MediaListCollectionUser(int i8, MediaListOptionsSnapshot mediaListOptionsSnapshot, AbstractC11581Z abstractC11581Z) {
        if ((i8 & 1) == 0) {
            this.mediaListOptions = null;
        } else {
            this.mediaListOptions = mediaListOptionsSnapshot;
        }
    }

    public MediaListCollectionUser(MediaListOptionsSnapshot mediaListOptionsSnapshot) {
        this.mediaListOptions = mediaListOptionsSnapshot;
    }

    public /* synthetic */ MediaListCollectionUser(MediaListOptionsSnapshot mediaListOptionsSnapshot, int i8, AbstractC5439f abstractC5439f) {
        this((i8 & 1) != 0 ? null : mediaListOptionsSnapshot);
    }
}
