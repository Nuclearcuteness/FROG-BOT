package com.anilili.data.model;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11581Z;

/* loaded from: classes3.dex */
public final class GqlViewerFavouritesResponse {
    private final ViewerFavouritesData data;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return GqlViewerFavouritesResponse$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GqlViewerFavouritesResponse() {
        this((ViewerFavouritesData) null, 1, (AbstractC5439f) (0 == true ? 1 : 0));
    }

    public static /* synthetic */ GqlViewerFavouritesResponse copy$default(GqlViewerFavouritesResponse gqlViewerFavouritesResponse, ViewerFavouritesData viewerFavouritesData, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            viewerFavouritesData = gqlViewerFavouritesResponse.data;
        }
        return gqlViewerFavouritesResponse.copy(viewerFavouritesData);
    }

    public static final /* synthetic */ void write$Self$app_mobileRelease(GqlViewerFavouritesResponse gqlViewerFavouritesResponse, InterfaceC11322b interfaceC11322b, SerialDescriptor serialDescriptor) {
        if (!interfaceC11322b.mo16156n(serialDescriptor, 0) && gqlViewerFavouritesResponse.data == null) {
            return;
        }
        interfaceC11322b.mo16150F(serialDescriptor, 0, ViewerFavouritesData$$serializer.INSTANCE, gqlViewerFavouritesResponse.data);
    }

    public final ViewerFavouritesData component1() {
        return this.data;
    }

    public final GqlViewerFavouritesResponse copy(ViewerFavouritesData viewerFavouritesData) {
        return new GqlViewerFavouritesResponse(viewerFavouritesData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof GqlViewerFavouritesResponse) && AbstractC5444k.m9023c(this.data, ((GqlViewerFavouritesResponse) obj).data);
    }

    public final ViewerFavouritesData getData() {
        return this.data;
    }

    public int hashCode() {
        ViewerFavouritesData viewerFavouritesData = this.data;
        if (viewerFavouritesData == null) {
            return 0;
        }
        return viewerFavouritesData.hashCode();
    }

    public String toString() {
        return "GqlViewerFavouritesResponse(data=" + this.data + ")";
    }

    public /* synthetic */ GqlViewerFavouritesResponse(int i8, ViewerFavouritesData viewerFavouritesData, AbstractC11581Z abstractC11581Z) {
        if ((i8 & 1) == 0) {
            this.data = null;
        } else {
            this.data = viewerFavouritesData;
        }
    }

    public GqlViewerFavouritesResponse(ViewerFavouritesData viewerFavouritesData) {
        this.data = viewerFavouritesData;
    }

    public /* synthetic */ GqlViewerFavouritesResponse(ViewerFavouritesData viewerFavouritesData, int i8, AbstractC5439f abstractC5439f) {
        this((i8 & 1) != 0 ? null : viewerFavouritesData);
    }
}
