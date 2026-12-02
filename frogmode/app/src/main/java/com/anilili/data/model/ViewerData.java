package com.anilili.data.model;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11581Z;

/* loaded from: classes3.dex */
public final class ViewerData {
    public static final int $stable = 0;
    public static final Companion Companion = new Companion(null);
    private final Viewer viewer;

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return ViewerData$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ViewerData() {
        this((Viewer) null, 1, (AbstractC5439f) (0 == true ? 1 : 0));
    }

    public static /* synthetic */ ViewerData copy$default(ViewerData viewerData, Viewer viewer, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            viewer = viewerData.viewer;
        }
        return viewerData.copy(viewer);
    }

    public static /* synthetic */ void getViewer$annotations() {
    }

    public static final /* synthetic */ void write$Self$app_mobileRelease(ViewerData viewerData, InterfaceC11322b interfaceC11322b, SerialDescriptor serialDescriptor) {
        if (!interfaceC11322b.mo16156n(serialDescriptor, 0) && viewerData.viewer == null) {
            return;
        }
        interfaceC11322b.mo16150F(serialDescriptor, 0, Viewer$$serializer.INSTANCE, viewerData.viewer);
    }

    public final Viewer component1() {
        return this.viewer;
    }

    public final ViewerData copy(Viewer viewer) {
        return new ViewerData(viewer);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ViewerData) && AbstractC5444k.m9023c(this.viewer, ((ViewerData) obj).viewer);
    }

    public final Viewer getViewer() {
        return this.viewer;
    }

    public int hashCode() {
        Viewer viewer = this.viewer;
        if (viewer == null) {
            return 0;
        }
        return viewer.hashCode();
    }

    public String toString() {
        return "ViewerData(viewer=" + this.viewer + ")";
    }

    public /* synthetic */ ViewerData(int i8, Viewer viewer, AbstractC11581Z abstractC11581Z) {
        if ((i8 & 1) == 0) {
            this.viewer = null;
        } else {
            this.viewer = viewer;
        }
    }

    public ViewerData(Viewer viewer) {
        this.viewer = viewer;
    }

    public /* synthetic */ ViewerData(Viewer viewer, int i8, AbstractC5439f abstractC5439f) {
        this((i8 & 1) != 0 ? null : viewer);
    }
}
