package com.anilili.data.model;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11581Z;

/* loaded from: classes3.dex */
public final class ViewerFavouritesData {
    private final ViewerWithFavourites viewer;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return ViewerFavouritesData$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ViewerFavouritesData() {
        this((ViewerWithFavourites) null, 1, (AbstractC5439f) (0 == true ? 1 : 0));
    }

    public static /* synthetic */ ViewerFavouritesData copy$default(ViewerFavouritesData viewerFavouritesData, ViewerWithFavourites viewerWithFavourites, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            viewerWithFavourites = viewerFavouritesData.viewer;
        }
        return viewerFavouritesData.copy(viewerWithFavourites);
    }

    public static /* synthetic */ void getViewer$annotations() {
    }

    public static final /* synthetic */ void write$Self$app_mobileRelease(ViewerFavouritesData viewerFavouritesData, InterfaceC11322b interfaceC11322b, SerialDescriptor serialDescriptor) {
        if (!interfaceC11322b.mo16156n(serialDescriptor, 0) && viewerFavouritesData.viewer == null) {
            return;
        }
        interfaceC11322b.mo16150F(serialDescriptor, 0, ViewerWithFavourites$$serializer.INSTANCE, viewerFavouritesData.viewer);
    }

    public final ViewerWithFavourites component1() {
        return this.viewer;
    }

    public final ViewerFavouritesData copy(ViewerWithFavourites viewerWithFavourites) {
        return new ViewerFavouritesData(viewerWithFavourites);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ViewerFavouritesData) && AbstractC5444k.m9023c(this.viewer, ((ViewerFavouritesData) obj).viewer);
    }

    public final ViewerWithFavourites getViewer() {
        return this.viewer;
    }

    public int hashCode() {
        ViewerWithFavourites viewerWithFavourites = this.viewer;
        if (viewerWithFavourites == null) {
            return 0;
        }
        return viewerWithFavourites.hashCode();
    }

    public String toString() {
        return "ViewerFavouritesData(viewer=" + this.viewer + ")";
    }

    public /* synthetic */ ViewerFavouritesData(int i8, ViewerWithFavourites viewerWithFavourites, AbstractC11581Z abstractC11581Z) {
        if ((i8 & 1) == 0) {
            this.viewer = null;
        } else {
            this.viewer = viewerWithFavourites;
        }
    }

    public ViewerFavouritesData(ViewerWithFavourites viewerWithFavourites) {
        this.viewer = viewerWithFavourites;
    }

    public /* synthetic */ ViewerFavouritesData(ViewerWithFavourites viewerWithFavourites, int i8, AbstractC5439f abstractC5439f) {
        this((i8 & 1) != 0 ? null : viewerWithFavourites);
    }
}
