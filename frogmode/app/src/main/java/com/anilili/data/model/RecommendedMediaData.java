package com.anilili.data.model;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11581Z;

/* loaded from: classes.dex */
public final class RecommendedMediaData {
    private final RecommendedMedia media;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return RecommendedMediaData$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RecommendedMediaData() {
        this((RecommendedMedia) null, 1, (AbstractC5439f) (0 == true ? 1 : 0));
    }

    public static /* synthetic */ RecommendedMediaData copy$default(RecommendedMediaData recommendedMediaData, RecommendedMedia recommendedMedia, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            recommendedMedia = recommendedMediaData.media;
        }
        return recommendedMediaData.copy(recommendedMedia);
    }

    public static /* synthetic */ void getMedia$annotations() {
    }

    public static final /* synthetic */ void write$Self$app_mobileRelease(RecommendedMediaData recommendedMediaData, InterfaceC11322b interfaceC11322b, SerialDescriptor serialDescriptor) {
        if (!interfaceC11322b.mo16156n(serialDescriptor, 0) && recommendedMediaData.media == null) {
            return;
        }
        interfaceC11322b.mo16150F(serialDescriptor, 0, RecommendedMedia$$serializer.INSTANCE, recommendedMediaData.media);
    }

    public final RecommendedMedia component1() {
        return this.media;
    }

    public final RecommendedMediaData copy(RecommendedMedia recommendedMedia) {
        return new RecommendedMediaData(recommendedMedia);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof RecommendedMediaData) && AbstractC5444k.m9023c(this.media, ((RecommendedMediaData) obj).media);
    }

    public final RecommendedMedia getMedia() {
        return this.media;
    }

    public int hashCode() {
        RecommendedMedia recommendedMedia = this.media;
        if (recommendedMedia == null) {
            return 0;
        }
        return recommendedMedia.hashCode();
    }

    public String toString() {
        return "RecommendedMediaData(media=" + this.media + ")";
    }

    public /* synthetic */ RecommendedMediaData(int i8, RecommendedMedia recommendedMedia, AbstractC11581Z abstractC11581Z) {
        if ((i8 & 1) == 0) {
            this.media = null;
        } else {
            this.media = recommendedMedia;
        }
    }

    public RecommendedMediaData(RecommendedMedia recommendedMedia) {
        this.media = recommendedMedia;
    }

    public /* synthetic */ RecommendedMediaData(RecommendedMedia recommendedMedia, int i8, AbstractC5439f abstractC5439f) {
        this((i8 & 1) != 0 ? null : recommendedMedia);
    }
}
