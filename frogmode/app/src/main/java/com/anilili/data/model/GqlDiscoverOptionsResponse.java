package com.anilili.data.model;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11581Z;

/* loaded from: classes3.dex */
public final class GqlDiscoverOptionsResponse {
    private final DiscoverOptionsData data;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return GqlDiscoverOptionsResponse$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GqlDiscoverOptionsResponse() {
        this((DiscoverOptionsData) null, 1, (AbstractC5439f) (0 == true ? 1 : 0));
    }

    public static /* synthetic */ GqlDiscoverOptionsResponse copy$default(GqlDiscoverOptionsResponse gqlDiscoverOptionsResponse, DiscoverOptionsData discoverOptionsData, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            discoverOptionsData = gqlDiscoverOptionsResponse.data;
        }
        return gqlDiscoverOptionsResponse.copy(discoverOptionsData);
    }

    public static final /* synthetic */ void write$Self$app_mobileRelease(GqlDiscoverOptionsResponse gqlDiscoverOptionsResponse, InterfaceC11322b interfaceC11322b, SerialDescriptor serialDescriptor) {
        if (!interfaceC11322b.mo16156n(serialDescriptor, 0) && gqlDiscoverOptionsResponse.data == null) {
            return;
        }
        interfaceC11322b.mo16150F(serialDescriptor, 0, DiscoverOptionsData$$serializer.INSTANCE, gqlDiscoverOptionsResponse.data);
    }

    public final DiscoverOptionsData component1() {
        return this.data;
    }

    public final GqlDiscoverOptionsResponse copy(DiscoverOptionsData discoverOptionsData) {
        return new GqlDiscoverOptionsResponse(discoverOptionsData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof GqlDiscoverOptionsResponse) && AbstractC5444k.m9023c(this.data, ((GqlDiscoverOptionsResponse) obj).data);
    }

    public final DiscoverOptionsData getData() {
        return this.data;
    }

    public int hashCode() {
        DiscoverOptionsData discoverOptionsData = this.data;
        if (discoverOptionsData == null) {
            return 0;
        }
        return discoverOptionsData.hashCode();
    }

    public String toString() {
        return "GqlDiscoverOptionsResponse(data=" + this.data + ")";
    }

    public /* synthetic */ GqlDiscoverOptionsResponse(int i8, DiscoverOptionsData discoverOptionsData, AbstractC11581Z abstractC11581Z) {
        if ((i8 & 1) == 0) {
            this.data = null;
        } else {
            this.data = discoverOptionsData;
        }
    }

    public GqlDiscoverOptionsResponse(DiscoverOptionsData discoverOptionsData) {
        this.data = discoverOptionsData;
    }

    public /* synthetic */ GqlDiscoverOptionsResponse(DiscoverOptionsData discoverOptionsData, int i8, AbstractC5439f abstractC5439f) {
        this((i8 & 1) != 0 ? null : discoverOptionsData);
    }
}
