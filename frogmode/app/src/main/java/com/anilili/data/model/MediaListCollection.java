package com.anilili.data.model;

import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p005A4.C0159g;
import p041E6.EnumC0909h;
import p041E6.InterfaceC0908g;
import p050F6.C1157z;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11581Z;
import p414v7.C11588d;
import p442z0.AbstractC12295c;

/* loaded from: classes3.dex */
public final class MediaListCollection {
    private final List<MediaListGroup> lists;
    private final MediaListCollectionUser user;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final InterfaceC0908g[] $childSerializers = {AbstractC12295c.m19506A(EnumC0909h.f3265n, new C0159g(29)), null};

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return MediaListCollection$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MediaListCollection() {
        this((List) null, (MediaListCollectionUser) (0 == true ? 1 : 0), 3, (AbstractC5439f) (0 == true ? 1 : 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new C11588d(MediaListGroup$$serializer.INSTANCE, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MediaListCollection copy$default(MediaListCollection mediaListCollection, List list, MediaListCollectionUser mediaListCollectionUser, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            list = mediaListCollection.lists;
        }
        if ((i8 & 2) != 0) {
            mediaListCollectionUser = mediaListCollection.user;
        }
        return mediaListCollection.copy(list, mediaListCollectionUser);
    }

    public static final /* synthetic */ void write$Self$app_mobileRelease(MediaListCollection mediaListCollection, InterfaceC11322b interfaceC11322b, SerialDescriptor serialDescriptor) {
        InterfaceC0908g[] interfaceC0908gArr = $childSerializers;
        if (interfaceC11322b.mo16156n(serialDescriptor, 0) || !AbstractC5444k.m9023c(mediaListCollection.lists, C1157z.f3959m)) {
            interfaceC11322b.mo16154i(serialDescriptor, 0, (KSerializer) interfaceC0908gArr[0].getValue(), mediaListCollection.lists);
        }
        if (!interfaceC11322b.mo16156n(serialDescriptor, 1) && mediaListCollection.user == null) {
            return;
        }
        interfaceC11322b.mo16150F(serialDescriptor, 1, MediaListCollectionUser$$serializer.INSTANCE, mediaListCollection.user);
    }

    public final List<MediaListGroup> component1() {
        return this.lists;
    }

    public final MediaListCollectionUser component2() {
        return this.user;
    }

    public final MediaListCollection copy(List<MediaListGroup> list, MediaListCollectionUser mediaListCollectionUser) {
        AbstractC5444k.m9028h(list, "lists");
        return new MediaListCollection(list, mediaListCollectionUser);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaListCollection)) {
            return false;
        }
        MediaListCollection mediaListCollection = (MediaListCollection) obj;
        return AbstractC5444k.m9023c(this.lists, mediaListCollection.lists) && AbstractC5444k.m9023c(this.user, mediaListCollection.user);
    }

    public final List<String> getCustomListNames() {
        MediaListOptionsSnapshot mediaListOptions;
        MediaListTypeOptionsSnapshot animeList;
        MediaListCollectionUser mediaListCollectionUser = this.user;
        List<String> customLists = (mediaListCollectionUser == null || (mediaListOptions = mediaListCollectionUser.getMediaListOptions()) == null || (animeList = mediaListOptions.getAnimeList()) == null) ? null : animeList.getCustomLists();
        if (customLists == null) {
            customLists = C1157z.f3959m;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : customLists) {
            if (!AbstractC7049p.m12354c1((String) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final List<MediaListGroup> getLists() {
        return this.lists;
    }

    public final MediaListCollectionUser getUser() {
        return this.user;
    }

    public int hashCode() {
        int hashCode = this.lists.hashCode() * 31;
        MediaListCollectionUser mediaListCollectionUser = this.user;
        return hashCode + (mediaListCollectionUser == null ? 0 : mediaListCollectionUser.hashCode());
    }

    public String toString() {
        return "MediaListCollection(lists=" + this.lists + ", user=" + this.user + ")";
    }

    public /* synthetic */ MediaListCollection(int i8, List list, MediaListCollectionUser mediaListCollectionUser, AbstractC11581Z abstractC11581Z) {
        this.lists = (i8 & 1) == 0 ? C1157z.f3959m : list;
        if ((i8 & 2) == 0) {
            this.user = null;
        } else {
            this.user = mediaListCollectionUser;
        }
    }

    public MediaListCollection(List<MediaListGroup> list, MediaListCollectionUser mediaListCollectionUser) {
        AbstractC5444k.m9028h(list, "lists");
        this.lists = list;
        this.user = mediaListCollectionUser;
    }

    public /* synthetic */ MediaListCollection(List list, MediaListCollectionUser mediaListCollectionUser, int i8, AbstractC5439f abstractC5439f) {
        this((i8 & 1) != 0 ? C1157z.f3959m : list, (i8 & 2) != 0 ? null : mediaListCollectionUser);
    }
}
