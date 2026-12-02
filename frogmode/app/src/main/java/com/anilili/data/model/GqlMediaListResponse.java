package com.anilili.data.model;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11581Z;

/* loaded from: classes3.dex */
public final class GqlMediaListResponse {
    private final MediaListCollectionData data;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return GqlMediaListResponse$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GqlMediaListResponse() {
        this((MediaListCollectionData) null, 1, (AbstractC5439f) (0 == true ? 1 : 0));
    }

    public static /* synthetic */ GqlMediaListResponse copy$default(GqlMediaListResponse gqlMediaListResponse, MediaListCollectionData mediaListCollectionData, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            mediaListCollectionData = gqlMediaListResponse.data;
        }
        return gqlMediaListResponse.copy(mediaListCollectionData);
    }

    public static final /* synthetic */ void write$Self$app_mobileRelease(GqlMediaListResponse gqlMediaListResponse, InterfaceC11322b interfaceC11322b, SerialDescriptor serialDescriptor) {
        if (!interfaceC11322b.mo16156n(serialDescriptor, 0) && gqlMediaListResponse.data == null) {
            return;
        }
        interfaceC11322b.mo16150F(serialDescriptor, 0, MediaListCollectionData$$serializer.INSTANCE, gqlMediaListResponse.data);
    }

    public final MediaListCollectionData component1() {
        return this.data;
    }

    public final GqlMediaListResponse copy(MediaListCollectionData mediaListCollectionData) {
        return new GqlMediaListResponse(mediaListCollectionData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof GqlMediaListResponse) && AbstractC5444k.m9023c(this.data, ((GqlMediaListResponse) obj).data);
    }

    public final MediaListCollectionData getData() {
        return this.data;
    }

    public int hashCode() {
        MediaListCollectionData mediaListCollectionData = this.data;
        if (mediaListCollectionData == null) {
            return 0;
        }
        return mediaListCollectionData.hashCode();
    }

    public String toString() {
        return "GqlMediaListResponse(data=" + this.data + ")";
    }

    public /* synthetic */ GqlMediaListResponse(int i8, MediaListCollectionData mediaListCollectionData, AbstractC11581Z abstractC11581Z) {
        if ((i8 & 1) == 0) {
            this.data = null;
        } else {
            this.data = mediaListCollectionData;
        }
    }

    public GqlMediaListResponse(MediaListCollectionData mediaListCollectionData) {
        this.data = mediaListCollectionData;
    }

    public /* synthetic */ GqlMediaListResponse(MediaListCollectionData mediaListCollectionData, int i8, AbstractC5439f abstractC5439f) {
        this((i8 & 1) != 0 ? null : mediaListCollectionData);
    }
}
