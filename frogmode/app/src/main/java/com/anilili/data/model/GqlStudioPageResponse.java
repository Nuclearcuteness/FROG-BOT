package com.anilili.data.model;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11581Z;

/* loaded from: classes3.dex */
public final class GqlStudioPageResponse {
    private final StudioPageData data;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return GqlStudioPageResponse$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GqlStudioPageResponse() {
        this((StudioPageData) null, 1, (AbstractC5439f) (0 == true ? 1 : 0));
    }

    public static /* synthetic */ GqlStudioPageResponse copy$default(GqlStudioPageResponse gqlStudioPageResponse, StudioPageData studioPageData, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            studioPageData = gqlStudioPageResponse.data;
        }
        return gqlStudioPageResponse.copy(studioPageData);
    }

    public static final /* synthetic */ void write$Self$app_mobileRelease(GqlStudioPageResponse gqlStudioPageResponse, InterfaceC11322b interfaceC11322b, SerialDescriptor serialDescriptor) {
        if (!interfaceC11322b.mo16156n(serialDescriptor, 0) && gqlStudioPageResponse.data == null) {
            return;
        }
        interfaceC11322b.mo16150F(serialDescriptor, 0, StudioPageData$$serializer.INSTANCE, gqlStudioPageResponse.data);
    }

    public final StudioPageData component1() {
        return this.data;
    }

    public final GqlStudioPageResponse copy(StudioPageData studioPageData) {
        return new GqlStudioPageResponse(studioPageData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof GqlStudioPageResponse) && AbstractC5444k.m9023c(this.data, ((GqlStudioPageResponse) obj).data);
    }

    public final StudioPageData getData() {
        return this.data;
    }

    public int hashCode() {
        StudioPageData studioPageData = this.data;
        if (studioPageData == null) {
            return 0;
        }
        return studioPageData.hashCode();
    }

    public String toString() {
        return "GqlStudioPageResponse(data=" + this.data + ")";
    }

    public /* synthetic */ GqlStudioPageResponse(int i8, StudioPageData studioPageData, AbstractC11581Z abstractC11581Z) {
        if ((i8 & 1) == 0) {
            this.data = null;
        } else {
            this.data = studioPageData;
        }
    }

    public GqlStudioPageResponse(StudioPageData studioPageData) {
        this.data = studioPageData;
    }

    public /* synthetic */ GqlStudioPageResponse(StudioPageData studioPageData, int i8, AbstractC5439f abstractC5439f) {
        this((i8 & 1) != 0 ? null : studioPageData);
    }
}
