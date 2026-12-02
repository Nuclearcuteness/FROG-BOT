package com.anilili.data.model;

import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11581Z;

/* loaded from: classes.dex */
public final class RecommendedMedia {
    private final MediaRecommendationConnection recommendations;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return RecommendedMedia$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RecommendedMedia() {
        this((MediaRecommendationConnection) null, 1, (AbstractC5439f) (0 == true ? 1 : 0));
    }

    public static /* synthetic */ RecommendedMedia copy$default(RecommendedMedia recommendedMedia, MediaRecommendationConnection mediaRecommendationConnection, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            mediaRecommendationConnection = recommendedMedia.recommendations;
        }
        return recommendedMedia.copy(mediaRecommendationConnection);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ void write$Self$app_mobileRelease(RecommendedMedia recommendedMedia, InterfaceC11322b interfaceC11322b, SerialDescriptor serialDescriptor) {
        if (!interfaceC11322b.mo16156n(serialDescriptor, 0)) {
            if (AbstractC5444k.m9023c(recommendedMedia.recommendations, new MediaRecommendationConnection((List) null, 1, (AbstractC5439f) (0 == true ? 1 : 0)))) {
                return;
            }
        }
        interfaceC11322b.mo16154i(serialDescriptor, 0, MediaRecommendationConnection$$serializer.INSTANCE, recommendedMedia.recommendations);
    }

    public final MediaRecommendationConnection component1() {
        return this.recommendations;
    }

    public final RecommendedMedia copy(MediaRecommendationConnection mediaRecommendationConnection) {
        AbstractC5444k.m9028h(mediaRecommendationConnection, "recommendations");
        return new RecommendedMedia(mediaRecommendationConnection);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof RecommendedMedia) && AbstractC5444k.m9023c(this.recommendations, ((RecommendedMedia) obj).recommendations);
    }

    public final MediaRecommendationConnection getRecommendations() {
        return this.recommendations;
    }

    public int hashCode() {
        return this.recommendations.hashCode();
    }

    public String toString() {
        return "RecommendedMedia(recommendations=" + this.recommendations + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ RecommendedMedia(int i8, MediaRecommendationConnection mediaRecommendationConnection, AbstractC11581Z abstractC11581Z) {
        int i9 = 1;
        if ((i8 & 1) == 0) {
            this.recommendations = new MediaRecommendationConnection((List) null, i9, (AbstractC5439f) (0 == true ? 1 : 0));
        } else {
            this.recommendations = mediaRecommendationConnection;
        }
    }

    public RecommendedMedia(MediaRecommendationConnection mediaRecommendationConnection) {
        AbstractC5444k.m9028h(mediaRecommendationConnection, "recommendations");
        this.recommendations = mediaRecommendationConnection;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ RecommendedMedia(MediaRecommendationConnection mediaRecommendationConnection, int i8, AbstractC5439f abstractC5439f) {
        this((i8 & 1) != 0 ? new MediaRecommendationConnection((List) null, 1, (AbstractC5439f) (0 == true ? 1 : 0)) : mediaRecommendationConnection);
    }
}
