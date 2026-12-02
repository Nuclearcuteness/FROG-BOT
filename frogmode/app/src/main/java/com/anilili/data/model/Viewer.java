package com.anilili.data.model;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p008B.AbstractC0203L;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11572P;
import p414v7.AbstractC11581Z;
import p414v7.C11567K;
import p414v7.C11589d0;

/* loaded from: classes3.dex */
public final class Viewer {
    public static final int $stable = 0;
    public static final Companion Companion = new Companion(null);
    private final UserAvatar avatar;
    private final String bannerImage;
    private final Long createdAt;

    /* renamed from: id */
    private final int f26546id;
    private final String name;
    private final ViewerStatistics statistics;

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return Viewer$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    public /* synthetic */ Viewer(int i8, int i9, String str, UserAvatar userAvatar, String str2, Long l8, ViewerStatistics viewerStatistics, AbstractC11581Z abstractC11581Z) {
        if (3 != (i8 & 3)) {
            AbstractC11572P.m18854e(i8, 3, Viewer$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.f26546id = i9;
        this.name = str;
        if ((i8 & 4) == 0) {
            this.avatar = null;
        } else {
            this.avatar = userAvatar;
        }
        if ((i8 & 8) == 0) {
            this.bannerImage = null;
        } else {
            this.bannerImage = str2;
        }
        if ((i8 & 16) == 0) {
            this.createdAt = null;
        } else {
            this.createdAt = l8;
        }
        if ((i8 & 32) == 0) {
            this.statistics = null;
        } else {
            this.statistics = viewerStatistics;
        }
    }

    public static /* synthetic */ Viewer copy$default(Viewer viewer, int i8, String str, UserAvatar userAvatar, String str2, Long l8, ViewerStatistics viewerStatistics, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            i8 = viewer.f26546id;
        }
        if ((i9 & 2) != 0) {
            str = viewer.name;
        }
        if ((i9 & 4) != 0) {
            userAvatar = viewer.avatar;
        }
        if ((i9 & 8) != 0) {
            str2 = viewer.bannerImage;
        }
        if ((i9 & 16) != 0) {
            l8 = viewer.createdAt;
        }
        if ((i9 & 32) != 0) {
            viewerStatistics = viewer.statistics;
        }
        Long l9 = l8;
        ViewerStatistics viewerStatistics2 = viewerStatistics;
        return viewer.copy(i8, str, userAvatar, str2, l9, viewerStatistics2);
    }

    public static final /* synthetic */ void write$Self$app_mobileRelease(Viewer viewer, InterfaceC11322b interfaceC11322b, SerialDescriptor serialDescriptor) {
        interfaceC11322b.mo16158r(0, viewer.f26546id, serialDescriptor);
        interfaceC11322b.mo16149E(serialDescriptor, 1, viewer.name);
        if (interfaceC11322b.mo16156n(serialDescriptor, 2) || viewer.avatar != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 2, UserAvatar$$serializer.INSTANCE, viewer.avatar);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 3) || viewer.bannerImage != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 3, C11589d0.f49223a, viewer.bannerImage);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 4) || viewer.createdAt != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 4, C11567K.f49184a, viewer.createdAt);
        }
        if (!interfaceC11322b.mo16156n(serialDescriptor, 5) && viewer.statistics == null) {
            return;
        }
        interfaceC11322b.mo16150F(serialDescriptor, 5, ViewerStatistics$$serializer.INSTANCE, viewer.statistics);
    }

    public final int component1() {
        return this.f26546id;
    }

    public final String component2() {
        return this.name;
    }

    public final UserAvatar component3() {
        return this.avatar;
    }

    public final String component4() {
        return this.bannerImage;
    }

    public final Long component5() {
        return this.createdAt;
    }

    public final ViewerStatistics component6() {
        return this.statistics;
    }

    public final Viewer copy(int i8, String str, UserAvatar userAvatar, String str2, Long l8, ViewerStatistics viewerStatistics) {
        AbstractC5444k.m9028h(str, "name");
        return new Viewer(i8, str, userAvatar, str2, l8, viewerStatistics);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Viewer)) {
            return false;
        }
        Viewer viewer = (Viewer) obj;
        return this.f26546id == viewer.f26546id && AbstractC5444k.m9023c(this.name, viewer.name) && AbstractC5444k.m9023c(this.avatar, viewer.avatar) && AbstractC5444k.m9023c(this.bannerImage, viewer.bannerImage) && AbstractC5444k.m9023c(this.createdAt, viewer.createdAt) && AbstractC5444k.m9023c(this.statistics, viewer.statistics);
    }

    public final UserAvatar getAvatar() {
        return this.avatar;
    }

    public final String getBannerImage() {
        return this.bannerImage;
    }

    public final Long getCreatedAt() {
        return this.createdAt;
    }

    public final int getId() {
        return this.f26546id;
    }

    public final String getName() {
        return this.name;
    }

    public final ViewerStatistics getStatistics() {
        return this.statistics;
    }

    public int hashCode() {
        int m503d = AbstractC0203L.m503d(this.f26546id * 31, 31, this.name);
        UserAvatar userAvatar = this.avatar;
        int hashCode = (m503d + (userAvatar == null ? 0 : userAvatar.hashCode())) * 31;
        String str = this.bannerImage;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l8 = this.createdAt;
        int hashCode3 = (hashCode2 + (l8 == null ? 0 : l8.hashCode())) * 31;
        ViewerStatistics viewerStatistics = this.statistics;
        return hashCode3 + (viewerStatistics != null ? viewerStatistics.hashCode() : 0);
    }

    public String toString() {
        return "Viewer(id=" + this.f26546id + ", name=" + this.name + ", avatar=" + this.avatar + ", bannerImage=" + this.bannerImage + ", createdAt=" + this.createdAt + ", statistics=" + this.statistics + ")";
    }

    public Viewer(int i8, String str, UserAvatar userAvatar, String str2, Long l8, ViewerStatistics viewerStatistics) {
        AbstractC5444k.m9028h(str, "name");
        this.f26546id = i8;
        this.name = str;
        this.avatar = userAvatar;
        this.bannerImage = str2;
        this.createdAt = l8;
        this.statistics = viewerStatistics;
    }

    public /* synthetic */ Viewer(int i8, String str, UserAvatar userAvatar, String str2, Long l8, ViewerStatistics viewerStatistics, int i9, AbstractC5439f abstractC5439f) {
        this(i8, str, (i9 & 4) != 0 ? null : userAvatar, (i9 & 8) != 0 ? null : str2, (i9 & 16) != 0 ? null : l8, (i9 & 32) != 0 ? null : viewerStatistics);
    }
}
