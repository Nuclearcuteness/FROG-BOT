package com.anilili.data.model;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11581Z;
import p414v7.C11589d0;

/* loaded from: classes.dex */
public final class MediaRelationEdge {
    private final Media node;
    private final String relationType;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return MediaRelationEdge$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MediaRelationEdge() {
        this((String) null, (Media) (0 == true ? 1 : 0), 3, (AbstractC5439f) (0 == true ? 1 : 0));
    }

    public static /* synthetic */ MediaRelationEdge copy$default(MediaRelationEdge mediaRelationEdge, String str, Media media, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            str = mediaRelationEdge.relationType;
        }
        if ((i8 & 2) != 0) {
            media = mediaRelationEdge.node;
        }
        return mediaRelationEdge.copy(str, media);
    }

    public static final /* synthetic */ void write$Self$app_mobileRelease(MediaRelationEdge mediaRelationEdge, InterfaceC11322b interfaceC11322b, SerialDescriptor serialDescriptor) {
        if (interfaceC11322b.mo16156n(serialDescriptor, 0) || mediaRelationEdge.relationType != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 0, C11589d0.f49223a, mediaRelationEdge.relationType);
        }
        if (!interfaceC11322b.mo16156n(serialDescriptor, 1) && mediaRelationEdge.node == null) {
            return;
        }
        interfaceC11322b.mo16150F(serialDescriptor, 1, Media$$serializer.INSTANCE, mediaRelationEdge.node);
    }

    public final String component1() {
        return this.relationType;
    }

    public final Media component2() {
        return this.node;
    }

    public final MediaRelationEdge copy(String str, Media media) {
        return new MediaRelationEdge(str, media);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaRelationEdge)) {
            return false;
        }
        MediaRelationEdge mediaRelationEdge = (MediaRelationEdge) obj;
        return AbstractC5444k.m9023c(this.relationType, mediaRelationEdge.relationType) && AbstractC5444k.m9023c(this.node, mediaRelationEdge.node);
    }

    public final Media getNode() {
        return this.node;
    }

    public final String getRelationType() {
        return this.relationType;
    }

    public int hashCode() {
        String str = this.relationType;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        Media media = this.node;
        return hashCode + (media != null ? media.hashCode() : 0);
    }

    public String toString() {
        return "MediaRelationEdge(relationType=" + this.relationType + ", node=" + this.node + ")";
    }

    public /* synthetic */ MediaRelationEdge(int i8, String str, Media media, AbstractC11581Z abstractC11581Z) {
        if ((i8 & 1) == 0) {
            this.relationType = null;
        } else {
            this.relationType = str;
        }
        if ((i8 & 2) == 0) {
            this.node = null;
        } else {
            this.node = media;
        }
    }

    public MediaRelationEdge(String str, Media media) {
        this.relationType = str;
        this.node = media;
    }

    public /* synthetic */ MediaRelationEdge(String str, Media media, int i8, AbstractC5439f abstractC5439f) {
        this((i8 & 1) != 0 ? null : str, (i8 & 2) != 0 ? null : media);
    }
}
