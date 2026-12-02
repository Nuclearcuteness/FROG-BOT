package com.anilili.data.model;

import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p041E6.EnumC0909h;
import p041E6.InterfaceC0908g;
import p048F4.C1084a;
import p050F6.C1157z;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11581Z;
import p414v7.C11588d;
import p442z0.AbstractC12295c;

/* loaded from: classes3.dex */
public final class StudioPage {
    private final List<StudioNode> studios;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final InterfaceC0908g[] $childSerializers = {AbstractC12295c.m19506A(EnumC0909h.f3265n, new C1084a(5))};

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return StudioPage$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StudioPage() {
        this((List) null, 1, (AbstractC5439f) (0 == true ? 1 : 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new C11588d(StudioNode$$serializer.INSTANCE, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StudioPage copy$default(StudioPage studioPage, List list, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            list = studioPage.studios;
        }
        return studioPage.copy(list);
    }

    public static final /* synthetic */ void write$Self$app_mobileRelease(StudioPage studioPage, InterfaceC11322b interfaceC11322b, SerialDescriptor serialDescriptor) {
        InterfaceC0908g[] interfaceC0908gArr = $childSerializers;
        if (!interfaceC11322b.mo16156n(serialDescriptor, 0) && AbstractC5444k.m9023c(studioPage.studios, C1157z.f3959m)) {
            return;
        }
        interfaceC11322b.mo16154i(serialDescriptor, 0, (KSerializer) interfaceC0908gArr[0].getValue(), studioPage.studios);
    }

    public final List<StudioNode> component1() {
        return this.studios;
    }

    public final StudioPage copy(List<StudioNode> list) {
        AbstractC5444k.m9028h(list, "studios");
        return new StudioPage(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof StudioPage) && AbstractC5444k.m9023c(this.studios, ((StudioPage) obj).studios);
    }

    public final List<StudioNode> getStudios() {
        return this.studios;
    }

    public int hashCode() {
        return this.studios.hashCode();
    }

    public String toString() {
        return "StudioPage(studios=" + this.studios + ")";
    }

    public /* synthetic */ StudioPage(int i8, List list, AbstractC11581Z abstractC11581Z) {
        if ((i8 & 1) == 0) {
            this.studios = C1157z.f3959m;
        } else {
            this.studios = list;
        }
    }

    public StudioPage(List<StudioNode> list) {
        AbstractC5444k.m9028h(list, "studios");
        this.studios = list;
    }

    public /* synthetic */ StudioPage(List list, int i8, AbstractC5439f abstractC5439f) {
        this((i8 & 1) != 0 ? C1157z.f3959m : list);
    }
}
