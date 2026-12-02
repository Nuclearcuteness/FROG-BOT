package com.anilili.data.model;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11581Z;

/* loaded from: classes3.dex */
public final class GqlViewerResponse {
    public static final int $stable = 0;
    public static final Companion Companion = new Companion(null);
    private final ViewerData data;

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return GqlViewerResponse$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GqlViewerResponse() {
        this((ViewerData) null, 1, (AbstractC5439f) (0 == true ? 1 : 0));
    }

    public static /* synthetic */ GqlViewerResponse copy$default(GqlViewerResponse gqlViewerResponse, ViewerData viewerData, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            viewerData = gqlViewerResponse.data;
        }
        return gqlViewerResponse.copy(viewerData);
    }

    public static final /* synthetic */ void write$Self$app_mobileRelease(GqlViewerResponse gqlViewerResponse, InterfaceC11322b interfaceC11322b, SerialDescriptor serialDescriptor) {
        if (!interfaceC11322b.mo16156n(serialDescriptor, 0) && gqlViewerResponse.data == null) {
            return;
        }
        interfaceC11322b.mo16150F(serialDescriptor, 0, ViewerData$$serializer.INSTANCE, gqlViewerResponse.data);
    }

    public final ViewerData component1() {
        return this.data;
    }

    public final GqlViewerResponse copy(ViewerData viewerData) {
        return new GqlViewerResponse(viewerData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof GqlViewerResponse) && AbstractC5444k.m9023c(this.data, ((GqlViewerResponse) obj).data);
    }

    public final ViewerData getData() {
        return this.data;
    }

    public int hashCode() {
        ViewerData viewerData = this.data;
        if (viewerData == null) {
            return 0;
        }
        return viewerData.hashCode();
    }

    public String toString() {
        return "GqlViewerResponse(data=" + this.data + ")";
    }

    public /* synthetic */ GqlViewerResponse(int i8, ViewerData viewerData, AbstractC11581Z abstractC11581Z) {
        if ((i8 & 1) == 0) {
            this.data = null;
        } else {
            this.data = viewerData;
        }
    }

    public GqlViewerResponse(ViewerData viewerData) {
        this.data = viewerData;
    }

    public /* synthetic */ GqlViewerResponse(ViewerData viewerData, int i8, AbstractC5439f abstractC5439f) {
        this((i8 & 1) != 0 ? null : viewerData);
    }
}
