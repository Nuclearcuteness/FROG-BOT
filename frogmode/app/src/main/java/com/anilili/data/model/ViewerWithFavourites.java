package com.anilili.data.model;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11581Z;

/* loaded from: classes3.dex */
public final class ViewerWithFavourites {
    private final ViewerFavourites favourites;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return ViewerWithFavourites$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ViewerWithFavourites() {
        this((ViewerFavourites) null, 1, (AbstractC5439f) (0 == true ? 1 : 0));
    }

    public static /* synthetic */ ViewerWithFavourites copy$default(ViewerWithFavourites viewerWithFavourites, ViewerFavourites viewerFavourites, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            viewerFavourites = viewerWithFavourites.favourites;
        }
        return viewerWithFavourites.copy(viewerFavourites);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ void write$Self$app_mobileRelease(ViewerWithFavourites viewerWithFavourites, InterfaceC11322b interfaceC11322b, SerialDescriptor serialDescriptor) {
        if (!interfaceC11322b.mo16156n(serialDescriptor, 0)) {
            if (AbstractC5444k.m9023c(viewerWithFavourites.favourites, new ViewerFavourites((FavouriteAnimeConnection) null, 1, (AbstractC5439f) (0 == true ? 1 : 0)))) {
                return;
            }
        }
        interfaceC11322b.mo16154i(serialDescriptor, 0, ViewerFavourites$$serializer.INSTANCE, viewerWithFavourites.favourites);
    }

    public final ViewerFavourites component1() {
        return this.favourites;
    }

    public final ViewerWithFavourites copy(ViewerFavourites viewerFavourites) {
        AbstractC5444k.m9028h(viewerFavourites, "favourites");
        return new ViewerWithFavourites(viewerFavourites);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ViewerWithFavourites) && AbstractC5444k.m9023c(this.favourites, ((ViewerWithFavourites) obj).favourites);
    }

    public final ViewerFavourites getFavourites() {
        return this.favourites;
    }

    public int hashCode() {
        return this.favourites.hashCode();
    }

    public String toString() {
        return "ViewerWithFavourites(favourites=" + this.favourites + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ViewerWithFavourites(int i8, ViewerFavourites viewerFavourites, AbstractC11581Z abstractC11581Z) {
        int i9 = 1;
        if ((i8 & 1) == 0) {
            this.favourites = new ViewerFavourites((FavouriteAnimeConnection) null, i9, (AbstractC5439f) (0 == true ? 1 : 0));
        } else {
            this.favourites = viewerFavourites;
        }
    }

    public ViewerWithFavourites(ViewerFavourites viewerFavourites) {
        AbstractC5444k.m9028h(viewerFavourites, "favourites");
        this.favourites = viewerFavourites;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ViewerWithFavourites(ViewerFavourites viewerFavourites, int i8, AbstractC5439f abstractC5439f) {
        this((i8 & 1) != 0 ? new ViewerFavourites((FavouriteAnimeConnection) null, 1, (AbstractC5439f) (0 == true ? 1 : 0)) : viewerFavourites);
    }
}
