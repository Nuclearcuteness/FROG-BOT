package com.anilili.data.model;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11581Z;

/* loaded from: classes.dex */
public final class GqlMediaResponse {
    private final MediaData data;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return GqlMediaResponse$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GqlMediaResponse() {
        this((MediaData) null, 1, (AbstractC5439f) (0 == true ? 1 : 0));
    }

    public static /* synthetic */ GqlMediaResponse copy$default(GqlMediaResponse gqlMediaResponse, MediaData mediaData, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            mediaData = gqlMediaResponse.data;
        }
        return gqlMediaResponse.copy(mediaData);
    }

    public static final /* synthetic */ void write$Self$app_mobileRelease(GqlMediaResponse gqlMediaResponse, InterfaceC11322b interfaceC11322b, SerialDescriptor serialDescriptor) {
        if (!interfaceC11322b.mo16156n(serialDescriptor, 0) && gqlMediaResponse.data == null) {
            return;
        }
        interfaceC11322b.mo16150F(serialDescriptor, 0, MediaData$$serializer.INSTANCE, gqlMediaResponse.data);
    }

    public final MediaData component1() {
        return this.data;
    }

    public final GqlMediaResponse copy(MediaData mediaData) {
        return new GqlMediaResponse(mediaData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof GqlMediaResponse) && AbstractC5444k.m9023c(this.data, ((GqlMediaResponse) obj).data);
    }

    public final MediaData getData() {
        return this.data;
    }

    public int hashCode() {
        MediaData mediaData = this.data;
        if (mediaData == null) {
            return 0;
        }
        return mediaData.hashCode();
    }

    public String toString() {
        return "GqlMediaResponse(data=" + this.data + ")";
    }

    public /* synthetic */ GqlMediaResponse(int i8, MediaData mediaData, AbstractC11581Z abstractC11581Z) {
        if ((i8 & 1) == 0) {
            this.data = null;
        } else {
            this.data = mediaData;
        }
    }

    public GqlMediaResponse(MediaData mediaData) {
        this.data = mediaData;
    }

    public /* synthetic */ GqlMediaResponse(MediaData mediaData, int i8, AbstractC5439f abstractC5439f) {
        this((i8 & 1) != 0 ? null : mediaData);
    }
}
