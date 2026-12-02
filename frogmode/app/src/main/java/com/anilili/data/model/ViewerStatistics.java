package com.anilili.data.model;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11581Z;

/* loaded from: classes3.dex */
public final class ViewerStatistics {
    public static final int $stable = 0;
    public static final Companion Companion = new Companion(null);
    private final AnimeStat anime;

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return ViewerStatistics$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ViewerStatistics() {
        this((AnimeStat) null, 1, (AbstractC5439f) (0 == true ? 1 : 0));
    }

    public static /* synthetic */ ViewerStatistics copy$default(ViewerStatistics viewerStatistics, AnimeStat animeStat, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            animeStat = viewerStatistics.anime;
        }
        return viewerStatistics.copy(animeStat);
    }

    public static final /* synthetic */ void write$Self$app_mobileRelease(ViewerStatistics viewerStatistics, InterfaceC11322b interfaceC11322b, SerialDescriptor serialDescriptor) {
        if (!interfaceC11322b.mo16156n(serialDescriptor, 0) && viewerStatistics.anime == null) {
            return;
        }
        interfaceC11322b.mo16150F(serialDescriptor, 0, AnimeStat$$serializer.INSTANCE, viewerStatistics.anime);
    }

    public final AnimeStat component1() {
        return this.anime;
    }

    public final ViewerStatistics copy(AnimeStat animeStat) {
        return new ViewerStatistics(animeStat);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ViewerStatistics) && AbstractC5444k.m9023c(this.anime, ((ViewerStatistics) obj).anime);
    }

    public final AnimeStat getAnime() {
        return this.anime;
    }

    public int hashCode() {
        AnimeStat animeStat = this.anime;
        if (animeStat == null) {
            return 0;
        }
        return animeStat.hashCode();
    }

    public String toString() {
        return "ViewerStatistics(anime=" + this.anime + ")";
    }

    public /* synthetic */ ViewerStatistics(int i8, AnimeStat animeStat, AbstractC11581Z abstractC11581Z) {
        if ((i8 & 1) == 0) {
            this.anime = null;
        } else {
            this.anime = animeStat;
        }
    }

    public ViewerStatistics(AnimeStat animeStat) {
        this.anime = animeStat;
    }

    public /* synthetic */ ViewerStatistics(AnimeStat animeStat, int i8, AbstractC5439f abstractC5439f) {
        this((i8 & 1) != 0 ? null : animeStat);
    }
}
