package com.anilili.data.model;

import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11581Z;

/* loaded from: classes3.dex */
public final class ViewerFavourites {
    private final FavouriteAnimeConnection anime;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return ViewerFavourites$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ViewerFavourites() {
        this((FavouriteAnimeConnection) null, 1, (AbstractC5439f) (0 == true ? 1 : 0));
    }

    public static /* synthetic */ ViewerFavourites copy$default(ViewerFavourites viewerFavourites, FavouriteAnimeConnection favouriteAnimeConnection, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            favouriteAnimeConnection = viewerFavourites.anime;
        }
        return viewerFavourites.copy(favouriteAnimeConnection);
    }

    public static final /* synthetic */ void write$Self$app_mobileRelease(ViewerFavourites viewerFavourites, InterfaceC11322b interfaceC11322b, SerialDescriptor serialDescriptor) {
        if (!interfaceC11322b.mo16156n(serialDescriptor, 0) && AbstractC5444k.m9023c(viewerFavourites.anime, new FavouriteAnimeConnection((PageInfo) null, (List) null, 3, (AbstractC5439f) null))) {
            return;
        }
        interfaceC11322b.mo16154i(serialDescriptor, 0, FavouriteAnimeConnection$$serializer.INSTANCE, viewerFavourites.anime);
    }

    public final FavouriteAnimeConnection component1() {
        return this.anime;
    }

    public final ViewerFavourites copy(FavouriteAnimeConnection favouriteAnimeConnection) {
        AbstractC5444k.m9028h(favouriteAnimeConnection, "anime");
        return new ViewerFavourites(favouriteAnimeConnection);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ViewerFavourites) && AbstractC5444k.m9023c(this.anime, ((ViewerFavourites) obj).anime);
    }

    public final FavouriteAnimeConnection getAnime() {
        return this.anime;
    }

    public int hashCode() {
        return this.anime.hashCode();
    }

    public String toString() {
        return "ViewerFavourites(anime=" + this.anime + ")";
    }

    public /* synthetic */ ViewerFavourites(int i8, FavouriteAnimeConnection favouriteAnimeConnection, AbstractC11581Z abstractC11581Z) {
        if ((i8 & 1) == 0) {
            this.anime = new FavouriteAnimeConnection((PageInfo) null, (List) null, 3, (AbstractC5439f) null);
        } else {
            this.anime = favouriteAnimeConnection;
        }
    }

    public ViewerFavourites(FavouriteAnimeConnection favouriteAnimeConnection) {
        AbstractC5444k.m9028h(favouriteAnimeConnection, "anime");
        this.anime = favouriteAnimeConnection;
    }

    public /* synthetic */ ViewerFavourites(FavouriteAnimeConnection favouriteAnimeConnection, int i8, AbstractC5439f abstractC5439f) {
        this((i8 & 1) != 0 ? new FavouriteAnimeConnection((PageInfo) null, (List) null, 3, (AbstractC5439f) null) : favouriteAnimeConnection);
    }
}
