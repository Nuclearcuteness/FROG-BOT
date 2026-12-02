package com.anilili.data.model;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11581Z;

/* loaded from: classes3.dex */
public final class ViewerOptionsData {
    public static final int $stable = 0;
    public static final Companion Companion = new Companion(null);
    private final ViewerWithOptions viewer;

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return ViewerOptionsData$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ViewerOptionsData() {
        this((ViewerWithOptions) null, 1, (AbstractC5439f) (0 == true ? 1 : 0));
    }

    public static /* synthetic */ ViewerOptionsData copy$default(ViewerOptionsData viewerOptionsData, ViewerWithOptions viewerWithOptions, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            viewerWithOptions = viewerOptionsData.viewer;
        }
        return viewerOptionsData.copy(viewerWithOptions);
    }

    public static /* synthetic */ void getViewer$annotations() {
    }

    public static final /* synthetic */ void write$Self$app_mobileRelease(ViewerOptionsData viewerOptionsData, InterfaceC11322b interfaceC11322b, SerialDescriptor serialDescriptor) {
        if (!interfaceC11322b.mo16156n(serialDescriptor, 0) && viewerOptionsData.viewer == null) {
            return;
        }
        interfaceC11322b.mo16150F(serialDescriptor, 0, ViewerWithOptions$$serializer.INSTANCE, viewerOptionsData.viewer);
    }

    public final ViewerWithOptions component1() {
        return this.viewer;
    }

    public final ViewerOptionsData copy(ViewerWithOptions viewerWithOptions) {
        return new ViewerOptionsData(viewerWithOptions);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ViewerOptionsData) && AbstractC5444k.m9023c(this.viewer, ((ViewerOptionsData) obj).viewer);
    }

    public final ViewerWithOptions getViewer() {
        return this.viewer;
    }

    public int hashCode() {
        ViewerWithOptions viewerWithOptions = this.viewer;
        if (viewerWithOptions == null) {
            return 0;
        }
        return viewerWithOptions.hashCode();
    }

    public String toString() {
        return "ViewerOptionsData(viewer=" + this.viewer + ")";
    }

    public /* synthetic */ ViewerOptionsData(int i8, ViewerWithOptions viewerWithOptions, AbstractC11581Z abstractC11581Z) {
        if ((i8 & 1) == 0) {
            this.viewer = null;
        } else {
            this.viewer = viewerWithOptions;
        }
    }

    public ViewerOptionsData(ViewerWithOptions viewerWithOptions) {
        this.viewer = viewerWithOptions;
    }

    public /* synthetic */ ViewerOptionsData(ViewerWithOptions viewerWithOptions, int i8, AbstractC5439f abstractC5439f) {
        this((i8 & 1) != 0 ? null : viewerWithOptions);
    }
}
