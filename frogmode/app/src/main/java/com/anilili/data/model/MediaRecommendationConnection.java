package com.anilili.data.model;

import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p039E4.C0863y;
import p041E6.EnumC0909h;
import p041E6.InterfaceC0908g;
import p050F6.C1157z;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11581Z;
import p414v7.C11588d;
import p442z0.AbstractC12295c;

/* loaded from: classes.dex */
public final class MediaRecommendationConnection {
    private final List<MediaRecommendationNode> nodes;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final InterfaceC0908g[] $childSerializers = {AbstractC12295c.m19506A(EnumC0909h.f3265n, new C0863y(11))};

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return MediaRecommendationConnection$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MediaRecommendationConnection() {
        this((List) null, 1, (AbstractC5439f) (0 == true ? 1 : 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new C11588d(MediaRecommendationNode$$serializer.INSTANCE, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MediaRecommendationConnection copy$default(MediaRecommendationConnection mediaRecommendationConnection, List list, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            list = mediaRecommendationConnection.nodes;
        }
        return mediaRecommendationConnection.copy(list);
    }

    public static final /* synthetic */ void write$Self$app_mobileRelease(MediaRecommendationConnection mediaRecommendationConnection, InterfaceC11322b interfaceC11322b, SerialDescriptor serialDescriptor) {
        InterfaceC0908g[] interfaceC0908gArr = $childSerializers;
        if (!interfaceC11322b.mo16156n(serialDescriptor, 0) && AbstractC5444k.m9023c(mediaRecommendationConnection.nodes, C1157z.f3959m)) {
            return;
        }
        interfaceC11322b.mo16154i(serialDescriptor, 0, (KSerializer) interfaceC0908gArr[0].getValue(), mediaRecommendationConnection.nodes);
    }

    public final List<MediaRecommendationNode> component1() {
        return this.nodes;
    }

    public final MediaRecommendationConnection copy(List<MediaRecommendationNode> list) {
        AbstractC5444k.m9028h(list, "nodes");
        return new MediaRecommendationConnection(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MediaRecommendationConnection) && AbstractC5444k.m9023c(this.nodes, ((MediaRecommendationConnection) obj).nodes);
    }

    public final List<MediaRecommendationNode> getNodes() {
        return this.nodes;
    }

    public int hashCode() {
        return this.nodes.hashCode();
    }

    public String toString() {
        return "MediaRecommendationConnection(nodes=" + this.nodes + ")";
    }

    public /* synthetic */ MediaRecommendationConnection(int i8, List list, AbstractC11581Z abstractC11581Z) {
        if ((i8 & 1) == 0) {
            this.nodes = C1157z.f3959m;
        } else {
            this.nodes = list;
        }
    }

    public MediaRecommendationConnection(List<MediaRecommendationNode> list) {
        AbstractC5444k.m9028h(list, "nodes");
        this.nodes = list;
    }

    public /* synthetic */ MediaRecommendationConnection(List list, int i8, AbstractC5439f abstractC5439f) {
        this((i8 & 1) != 0 ? C1157z.f3959m : list);
    }
}
