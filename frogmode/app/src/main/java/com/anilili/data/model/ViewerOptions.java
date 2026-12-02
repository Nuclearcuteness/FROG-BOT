package com.anilili.data.model;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p195W6.AbstractC5439f;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11581Z;

/* loaded from: classes3.dex */
public final class ViewerOptions {
    public static final int $stable = 0;
    public static final Companion Companion = new Companion(null);
    private final boolean displayAdultContent;

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return ViewerOptions$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    public ViewerOptions() {
        this(false, 1, (AbstractC5439f) null);
    }

    public static /* synthetic */ ViewerOptions copy$default(ViewerOptions viewerOptions, boolean z8, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            z8 = viewerOptions.displayAdultContent;
        }
        return viewerOptions.copy(z8);
    }

    public static final /* synthetic */ void write$Self$app_mobileRelease(ViewerOptions viewerOptions, InterfaceC11322b interfaceC11322b, SerialDescriptor serialDescriptor) {
        if (interfaceC11322b.mo16156n(serialDescriptor, 0) || viewerOptions.displayAdultContent) {
            interfaceC11322b.mo16148C(serialDescriptor, 0, viewerOptions.displayAdultContent);
        }
    }

    public final boolean component1() {
        return this.displayAdultContent;
    }

    public final ViewerOptions copy(boolean z8) {
        return new ViewerOptions(z8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ViewerOptions) && this.displayAdultContent == ((ViewerOptions) obj).displayAdultContent;
    }

    public final boolean getDisplayAdultContent() {
        return this.displayAdultContent;
    }

    public int hashCode() {
        return this.displayAdultContent ? 1231 : 1237;
    }

    public String toString() {
        return "ViewerOptions(displayAdultContent=" + this.displayAdultContent + ")";
    }

    public /* synthetic */ ViewerOptions(int i8, boolean z8, AbstractC11581Z abstractC11581Z) {
        if ((i8 & 1) == 0) {
            this.displayAdultContent = false;
        } else {
            this.displayAdultContent = z8;
        }
    }

    public ViewerOptions(boolean z8) {
        this.displayAdultContent = z8;
    }

    public /* synthetic */ ViewerOptions(boolean z8, int i8, AbstractC5439f abstractC5439f) {
        this((i8 & 1) != 0 ? false : z8);
    }
}
