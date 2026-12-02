package com.anilili.data.model;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11581Z;

/* loaded from: classes.dex */
public final class GqlRecommendationsResponse {
    private final RecommendedMediaData data;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return GqlRecommendationsResponse$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GqlRecommendationsResponse() {
        this((RecommendedMediaData) null, 1, (AbstractC5439f) (0 == true ? 1 : 0));
    }

    public static /* synthetic */ GqlRecommendationsResponse copy$default(GqlRecommendationsResponse gqlRecommendationsResponse, RecommendedMediaData recommendedMediaData, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            recommendedMediaData = gqlRecommendationsResponse.data;
        }
        return gqlRecommendationsResponse.copy(recommendedMediaData);
    }

    public static final /* synthetic */ void write$Self$app_mobileRelease(GqlRecommendationsResponse gqlRecommendationsResponse, InterfaceC11322b interfaceC11322b, SerialDescriptor serialDescriptor) {
        if (!interfaceC11322b.mo16156n(serialDescriptor, 0) && gqlRecommendationsResponse.data == null) {
            return;
        }
        interfaceC11322b.mo16150F(serialDescriptor, 0, RecommendedMediaData$$serializer.INSTANCE, gqlRecommendationsResponse.data);
    }

    public final RecommendedMediaData component1() {
        return this.data;
    }

    public final GqlRecommendationsResponse copy(RecommendedMediaData recommendedMediaData) {
        return new GqlRecommendationsResponse(recommendedMediaData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof GqlRecommendationsResponse) && AbstractC5444k.m9023c(this.data, ((GqlRecommendationsResponse) obj).data);
    }

    public final RecommendedMediaData getData() {
        return this.data;
    }

    public int hashCode() {
        RecommendedMediaData recommendedMediaData = this.data;
        if (recommendedMediaData == null) {
            return 0;
        }
        return recommendedMediaData.hashCode();
    }

    public String toString() {
        return "GqlRecommendationsResponse(data=" + this.data + ")";
    }

    public /* synthetic */ GqlRecommendationsResponse(int i8, RecommendedMediaData recommendedMediaData, AbstractC11581Z abstractC11581Z) {
        if ((i8 & 1) == 0) {
            this.data = null;
        } else {
            this.data = recommendedMediaData;
        }
    }

    public GqlRecommendationsResponse(RecommendedMediaData recommendedMediaData) {
        this.data = recommendedMediaData;
    }

    public /* synthetic */ GqlRecommendationsResponse(RecommendedMediaData recommendedMediaData, int i8, AbstractC5439f abstractC5439f) {
        this((i8 & 1) != 0 ? null : recommendedMediaData);
    }
}
