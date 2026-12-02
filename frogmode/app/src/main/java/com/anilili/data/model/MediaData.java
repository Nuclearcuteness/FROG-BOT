package com.anilili.data.model;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11581Z;

/* loaded from: classes.dex */
public final class MediaData {
    private final Media media;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return MediaData$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MediaData() {
        this((Media) null, 1, (AbstractC5439f) (0 == true ? 1 : 0));
    }

    public static /* synthetic */ MediaData copy$default(MediaData mediaData, Media media, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            media = mediaData.media;
        }
        return mediaData.copy(media);
    }

    public static /* synthetic */ void getMedia$annotations() {
    }

    public static final /* synthetic */ void write$Self$app_mobileRelease(MediaData mediaData, InterfaceC11322b interfaceC11322b, SerialDescriptor serialDescriptor) {
        if (!interfaceC11322b.mo16156n(serialDescriptor, 0) && mediaData.media == null) {
            return;
        }
        interfaceC11322b.mo16150F(serialDescriptor, 0, Media$$serializer.INSTANCE, mediaData.media);
    }

    public final Media component1() {
        return this.media;
    }

    public final MediaData copy(Media media) {
        return new MediaData(media);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MediaData) && AbstractC5444k.m9023c(this.media, ((MediaData) obj).media);
    }

    public final Media getMedia() {
        return this.media;
    }

    public int hashCode() {
        Media media = this.media;
        if (media == null) {
            return 0;
        }
        return media.hashCode();
    }

    public String toString() {
        return "MediaData(media=" + this.media + ")";
    }

    public /* synthetic */ MediaData(int i8, Media media, AbstractC11581Z abstractC11581Z) {
        if ((i8 & 1) == 0) {
            this.media = null;
        } else {
            this.media = media;
        }
    }

    public MediaData(Media media) {
        this.media = media;
    }

    public /* synthetic */ MediaData(Media media, int i8, AbstractC5439f abstractC5439f) {
        this((i8 & 1) != 0 ? null : media);
    }
}
