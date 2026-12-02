package com.anilili.data.model;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11581Z;

/* loaded from: classes3.dex */
public final class ViewerWithOptions {
    public static final int $stable = 0;
    public static final Companion Companion = new Companion(null);
    private final ViewerOptions options;

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return ViewerWithOptions$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ViewerWithOptions() {
        this((ViewerOptions) null, 1, (AbstractC5439f) (0 == true ? 1 : 0));
    }

    public static /* synthetic */ ViewerWithOptions copy$default(ViewerWithOptions viewerWithOptions, ViewerOptions viewerOptions, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            viewerOptions = viewerWithOptions.options;
        }
        return viewerWithOptions.copy(viewerOptions);
    }

    public static final /* synthetic */ void write$Self$app_mobileRelease(ViewerWithOptions viewerWithOptions, InterfaceC11322b interfaceC11322b, SerialDescriptor serialDescriptor) {
        if (!interfaceC11322b.mo16156n(serialDescriptor, 0) && viewerWithOptions.options == null) {
            return;
        }
        interfaceC11322b.mo16150F(serialDescriptor, 0, ViewerOptions$$serializer.INSTANCE, viewerWithOptions.options);
    }

    public final ViewerOptions component1() {
        return this.options;
    }

    public final ViewerWithOptions copy(ViewerOptions viewerOptions) {
        return new ViewerWithOptions(viewerOptions);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ViewerWithOptions) && AbstractC5444k.m9023c(this.options, ((ViewerWithOptions) obj).options);
    }

    public final ViewerOptions getOptions() {
        return this.options;
    }

    public int hashCode() {
        ViewerOptions viewerOptions = this.options;
        if (viewerOptions == null) {
            return 0;
        }
        return viewerOptions.hashCode();
    }

    public String toString() {
        return "ViewerWithOptions(options=" + this.options + ")";
    }

    public /* synthetic */ ViewerWithOptions(int i8, ViewerOptions viewerOptions, AbstractC11581Z abstractC11581Z) {
        if ((i8 & 1) == 0) {
            this.options = null;
        } else {
            this.options = viewerOptions;
        }
    }

    public ViewerWithOptions(ViewerOptions viewerOptions) {
        this.options = viewerOptions;
    }

    public /* synthetic */ ViewerWithOptions(ViewerOptions viewerOptions, int i8, AbstractC5439f abstractC5439f) {
        this((i8 & 1) != 0 ? null : viewerOptions);
    }
}
