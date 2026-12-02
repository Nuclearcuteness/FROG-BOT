package com.anilili.data.model;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p271f3.AbstractC7166j;
import p395t2.AbstractC10980c;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11581Z;
import p414v7.C11589d0;

/* loaded from: classes.dex */
public final class StudioNode {
    public static final int $stable = 0;
    public static final Companion Companion = new Companion(null);

    /* renamed from: id */
    private final int f26544id;
    private final boolean isAnimationStudio;
    private final String name;

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return StudioNode$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    public StudioNode() {
        this(0, (String) null, false, 7, (AbstractC5439f) null);
    }

    public static /* synthetic */ StudioNode copy$default(StudioNode studioNode, int i8, String str, boolean z8, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            i8 = studioNode.f26544id;
        }
        if ((i9 & 2) != 0) {
            str = studioNode.name;
        }
        if ((i9 & 4) != 0) {
            z8 = studioNode.isAnimationStudio;
        }
        return studioNode.copy(i8, str, z8);
    }

    public static final /* synthetic */ void write$Self$app_mobileRelease(StudioNode studioNode, InterfaceC11322b interfaceC11322b, SerialDescriptor serialDescriptor) {
        if (interfaceC11322b.mo16156n(serialDescriptor, 0) || studioNode.f26544id != 0) {
            interfaceC11322b.mo16158r(0, studioNode.f26544id, serialDescriptor);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 1) || studioNode.name != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 1, C11589d0.f49223a, studioNode.name);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 2) || studioNode.isAnimationStudio) {
            interfaceC11322b.mo16148C(serialDescriptor, 2, studioNode.isAnimationStudio);
        }
    }

    public final int component1() {
        return this.f26544id;
    }

    public final String component2() {
        return this.name;
    }

    public final boolean component3() {
        return this.isAnimationStudio;
    }

    public final StudioNode copy(int i8, String str, boolean z8) {
        return new StudioNode(i8, str, z8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StudioNode)) {
            return false;
        }
        StudioNode studioNode = (StudioNode) obj;
        return this.f26544id == studioNode.f26544id && AbstractC5444k.m9023c(this.name, studioNode.name) && this.isAnimationStudio == studioNode.isAnimationStudio;
    }

    public final int getId() {
        return this.f26544id;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        int i8 = this.f26544id * 31;
        String str = this.name;
        return AbstractC10980c.m17930l(this.isAnimationStudio) + ((i8 + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final boolean isAnimationStudio() {
        return this.isAnimationStudio;
    }

    public String toString() {
        int i8 = this.f26544id;
        String str = this.name;
        boolean z8 = this.isAnimationStudio;
        StringBuilder sb = new StringBuilder("StudioNode(id=");
        sb.append(i8);
        sb.append(", name=");
        sb.append(str);
        sb.append(", isAnimationStudio=");
        return AbstractC7166j.m12520n(")", sb, z8);
    }

    public /* synthetic */ StudioNode(int i8, int i9, String str, boolean z8, AbstractC11581Z abstractC11581Z) {
        if ((i8 & 1) == 0) {
            this.f26544id = 0;
        } else {
            this.f26544id = i9;
        }
        if ((i8 & 2) == 0) {
            this.name = null;
        } else {
            this.name = str;
        }
        if ((i8 & 4) == 0) {
            this.isAnimationStudio = false;
        } else {
            this.isAnimationStudio = z8;
        }
    }

    public StudioNode(int i8, String str, boolean z8) {
        this.f26544id = i8;
        this.name = str;
        this.isAnimationStudio = z8;
    }

    public /* synthetic */ StudioNode(int i8, String str, boolean z8, int i9, AbstractC5439f abstractC5439f) {
        this((i9 & 1) != 0 ? 0 : i8, (i9 & 2) != 0 ? null : str, (i9 & 4) != 0 ? false : z8);
    }
}
