package com.anilili.data.model;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11581Z;

/* loaded from: classes.dex */
public final class GqlHomeCollectionsResponse {
    private final HomeCollectionsData data;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return GqlHomeCollectionsResponse$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GqlHomeCollectionsResponse() {
        this((HomeCollectionsData) null, 1, (AbstractC5439f) (0 == true ? 1 : 0));
    }

    public static /* synthetic */ GqlHomeCollectionsResponse copy$default(GqlHomeCollectionsResponse gqlHomeCollectionsResponse, HomeCollectionsData homeCollectionsData, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            homeCollectionsData = gqlHomeCollectionsResponse.data;
        }
        return gqlHomeCollectionsResponse.copy(homeCollectionsData);
    }

    public static final /* synthetic */ void write$Self$app_mobileRelease(GqlHomeCollectionsResponse gqlHomeCollectionsResponse, InterfaceC11322b interfaceC11322b, SerialDescriptor serialDescriptor) {
        if (!interfaceC11322b.mo16156n(serialDescriptor, 0) && gqlHomeCollectionsResponse.data == null) {
            return;
        }
        interfaceC11322b.mo16150F(serialDescriptor, 0, HomeCollectionsData$$serializer.INSTANCE, gqlHomeCollectionsResponse.data);
    }

    public final HomeCollectionsData component1() {
        return this.data;
    }

    public final GqlHomeCollectionsResponse copy(HomeCollectionsData homeCollectionsData) {
        return new GqlHomeCollectionsResponse(homeCollectionsData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof GqlHomeCollectionsResponse) && AbstractC5444k.m9023c(this.data, ((GqlHomeCollectionsResponse) obj).data);
    }

    public final HomeCollectionsData getData() {
        return this.data;
    }

    public int hashCode() {
        HomeCollectionsData homeCollectionsData = this.data;
        if (homeCollectionsData == null) {
            return 0;
        }
        return homeCollectionsData.hashCode();
    }

    public String toString() {
        return "GqlHomeCollectionsResponse(data=" + this.data + ")";
    }

    public /* synthetic */ GqlHomeCollectionsResponse(int i8, HomeCollectionsData homeCollectionsData, AbstractC11581Z abstractC11581Z) {
        if ((i8 & 1) == 0) {
            this.data = null;
        } else {
            this.data = homeCollectionsData;
        }
    }

    public GqlHomeCollectionsResponse(HomeCollectionsData homeCollectionsData) {
        this.data = homeCollectionsData;
    }

    public /* synthetic */ GqlHomeCollectionsResponse(HomeCollectionsData homeCollectionsData, int i8, AbstractC5439f abstractC5439f) {
        this((i8 & 1) != 0 ? null : homeCollectionsData);
    }
}
