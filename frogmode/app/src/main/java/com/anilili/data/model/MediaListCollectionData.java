package com.anilili.data.model;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11581Z;

/* loaded from: classes3.dex */
public final class MediaListCollectionData {
    private final MediaListCollection collection;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return MediaListCollectionData$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MediaListCollectionData() {
        this((MediaListCollection) null, 1, (AbstractC5439f) (0 == true ? 1 : 0));
    }

    public static /* synthetic */ MediaListCollectionData copy$default(MediaListCollectionData mediaListCollectionData, MediaListCollection mediaListCollection, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            mediaListCollection = mediaListCollectionData.collection;
        }
        return mediaListCollectionData.copy(mediaListCollection);
    }

    public static /* synthetic */ void getCollection$annotations() {
    }

    public static final /* synthetic */ void write$Self$app_mobileRelease(MediaListCollectionData mediaListCollectionData, InterfaceC11322b interfaceC11322b, SerialDescriptor serialDescriptor) {
        if (!interfaceC11322b.mo16156n(serialDescriptor, 0) && mediaListCollectionData.collection == null) {
            return;
        }
        interfaceC11322b.mo16150F(serialDescriptor, 0, MediaListCollection$$serializer.INSTANCE, mediaListCollectionData.collection);
    }

    public final MediaListCollection component1() {
        return this.collection;
    }

    public final MediaListCollectionData copy(MediaListCollection mediaListCollection) {
        return new MediaListCollectionData(mediaListCollection);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MediaListCollectionData) && AbstractC5444k.m9023c(this.collection, ((MediaListCollectionData) obj).collection);
    }

    public final MediaListCollection getCollection() {
        return this.collection;
    }

    public int hashCode() {
        MediaListCollection mediaListCollection = this.collection;
        if (mediaListCollection == null) {
            return 0;
        }
        return mediaListCollection.hashCode();
    }

    public String toString() {
        return "MediaListCollectionData(collection=" + this.collection + ")";
    }

    public /* synthetic */ MediaListCollectionData(int i8, MediaListCollection mediaListCollection, AbstractC11581Z abstractC11581Z) {
        if ((i8 & 1) == 0) {
            this.collection = null;
        } else {
            this.collection = mediaListCollection;
        }
    }

    public MediaListCollectionData(MediaListCollection mediaListCollection) {
        this.collection = mediaListCollection;
    }

    public /* synthetic */ MediaListCollectionData(MediaListCollection mediaListCollection, int i8, AbstractC5439f abstractC5439f) {
        this((i8 & 1) != 0 ? null : mediaListCollection);
    }
}
