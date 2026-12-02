package com.anilili.data.model;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11581Z;

/* loaded from: classes3.dex */
public final class GqlViewerOptionsResponse {
    public static final int $stable = 0;
    public static final Companion Companion = new Companion(null);
    private final ViewerOptionsData data;

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return GqlViewerOptionsResponse$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GqlViewerOptionsResponse() {
        this((ViewerOptionsData) null, 1, (AbstractC5439f) (0 == true ? 1 : 0));
    }

    public static /* synthetic */ GqlViewerOptionsResponse copy$default(GqlViewerOptionsResponse gqlViewerOptionsResponse, ViewerOptionsData viewerOptionsData, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            viewerOptionsData = gqlViewerOptionsResponse.data;
        }
        return gqlViewerOptionsResponse.copy(viewerOptionsData);
    }

    public static final /* synthetic */ void write$Self$app_mobileRelease(GqlViewerOptionsResponse gqlViewerOptionsResponse, InterfaceC11322b interfaceC11322b, SerialDescriptor serialDescriptor) {
        if (!interfaceC11322b.mo16156n(serialDescriptor, 0) && gqlViewerOptionsResponse.data == null) {
            return;
        }
        interfaceC11322b.mo16150F(serialDescriptor, 0, ViewerOptionsData$$serializer.INSTANCE, gqlViewerOptionsResponse.data);
    }

    public final ViewerOptionsData component1() {
        return this.data;
    }

    public final GqlViewerOptionsResponse copy(ViewerOptionsData viewerOptionsData) {
        return new GqlViewerOptionsResponse(viewerOptionsData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof GqlViewerOptionsResponse) && AbstractC5444k.m9023c(this.data, ((GqlViewerOptionsResponse) obj).data);
    }

    public final ViewerOptionsData getData() {
        return this.data;
    }

    public int hashCode() {
        ViewerOptionsData viewerOptionsData = this.data;
        if (viewerOptionsData == null) {
            return 0;
        }
        return viewerOptionsData.hashCode();
    }

    public String toString() {
        return "GqlViewerOptionsResponse(data=" + this.data + ")";
    }

    public /* synthetic */ GqlViewerOptionsResponse(int i8, ViewerOptionsData viewerOptionsData, AbstractC11581Z abstractC11581Z) {
        if ((i8 & 1) == 0) {
            this.data = null;
        } else {
            this.data = viewerOptionsData;
        }
    }

    public GqlViewerOptionsResponse(ViewerOptionsData viewerOptionsData) {
        this.data = viewerOptionsData;
    }

    public /* synthetic */ GqlViewerOptionsResponse(ViewerOptionsData viewerOptionsData, int i8, AbstractC5439f abstractC5439f) {
        this((i8 & 1) != 0 ? null : viewerOptionsData);
    }
}
