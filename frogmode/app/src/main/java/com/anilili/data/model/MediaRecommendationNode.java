package com.anilili.data.model;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11581Z;

/* loaded from: classes.dex */
public final class MediaRecommendationNode {
    private final Media mediaRecommendation;
    private final int rating;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return MediaRecommendationNode$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MediaRecommendationNode() {
        this(0, (Media) null, 3, (AbstractC5439f) (0 == true ? 1 : 0));
    }

    public static /* synthetic */ MediaRecommendationNode copy$default(MediaRecommendationNode mediaRecommendationNode, int i8, Media media, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            i8 = mediaRecommendationNode.rating;
        }
        if ((i9 & 2) != 0) {
            media = mediaRecommendationNode.mediaRecommendation;
        }
        return mediaRecommendationNode.copy(i8, media);
    }

    public static final /* synthetic */ void write$Self$app_mobileRelease(MediaRecommendationNode mediaRecommendationNode, InterfaceC11322b interfaceC11322b, SerialDescriptor serialDescriptor) {
        if (interfaceC11322b.mo16156n(serialDescriptor, 0) || mediaRecommendationNode.rating != 0) {
            interfaceC11322b.mo16158r(0, mediaRecommendationNode.rating, serialDescriptor);
        }
        if (!interfaceC11322b.mo16156n(serialDescriptor, 1) && mediaRecommendationNode.mediaRecommendation == null) {
            return;
        }
        interfaceC11322b.mo16150F(serialDescriptor, 1, Media$$serializer.INSTANCE, mediaRecommendationNode.mediaRecommendation);
    }

    public final int component1() {
        return this.rating;
    }

    public final Media component2() {
        return this.mediaRecommendation;
    }

    public final MediaRecommendationNode copy(int i8, Media media) {
        return new MediaRecommendationNode(i8, media);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaRecommendationNode)) {
            return false;
        }
        MediaRecommendationNode mediaRecommendationNode = (MediaRecommendationNode) obj;
        return this.rating == mediaRecommendationNode.rating && AbstractC5444k.m9023c(this.mediaRecommendation, mediaRecommendationNode.mediaRecommendation);
    }

    public final Media getMediaRecommendation() {
        return this.mediaRecommendation;
    }

    public final int getRating() {
        return this.rating;
    }

    public int hashCode() {
        int i8 = this.rating * 31;
        Media media = this.mediaRecommendation;
        return i8 + (media == null ? 0 : media.hashCode());
    }

    public String toString() {
        return "MediaRecommendationNode(rating=" + this.rating + ", mediaRecommendation=" + this.mediaRecommendation + ")";
    }

    public /* synthetic */ MediaRecommendationNode(int i8, int i9, Media media, AbstractC11581Z abstractC11581Z) {
        this.rating = (i8 & 1) == 0 ? 0 : i9;
        if ((i8 & 2) == 0) {
            this.mediaRecommendation = null;
        } else {
            this.mediaRecommendation = media;
        }
    }

    public MediaRecommendationNode(int i8, Media media) {
        this.rating = i8;
        this.mediaRecommendation = media;
    }

    public /* synthetic */ MediaRecommendationNode(int i8, Media media, int i9, AbstractC5439f abstractC5439f) {
        this((i9 & 1) != 0 ? 0 : i8, (i9 & 2) != 0 ? null : media);
    }
}
