package com.anilili.data.model;

import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p005A4.C0159g;
import p041E6.EnumC0909h;
import p041E6.InterfaceC0908g;
import p050F6.C1157z;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11581Z;
import p414v7.C11588d;
import p414v7.C11589d0;
import p442z0.AbstractC12295c;

/* loaded from: classes3.dex */
public final class DiscoverOptionsData {
    private static final InterfaceC0908g[] $childSerializers;
    private final List<String> genres;
    private final List<MediaTag> tags;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return DiscoverOptionsData$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    static {
        EnumC0909h enumC0909h = EnumC0909h.f3265n;
        $childSerializers = new InterfaceC0908g[]{AbstractC12295c.m19506A(enumC0909h, new C0159g(24)), AbstractC12295c.m19506A(enumC0909h, new C0159g(25))};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DiscoverOptionsData() {
        this((List) null, (List) (0 == true ? 1 : 0), 3, (AbstractC5439f) (0 == true ? 1 : 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new C11588d(C11589d0.f49223a, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new C11588d(MediaTag$$serializer.INSTANCE, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DiscoverOptionsData copy$default(DiscoverOptionsData discoverOptionsData, List list, List list2, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            list = discoverOptionsData.genres;
        }
        if ((i8 & 2) != 0) {
            list2 = discoverOptionsData.tags;
        }
        return discoverOptionsData.copy(list, list2);
    }

    public static /* synthetic */ void getGenres$annotations() {
    }

    public static /* synthetic */ void getTags$annotations() {
    }

    public static final /* synthetic */ void write$Self$app_mobileRelease(DiscoverOptionsData discoverOptionsData, InterfaceC11322b interfaceC11322b, SerialDescriptor serialDescriptor) {
        InterfaceC0908g[] interfaceC0908gArr = $childSerializers;
        boolean mo16156n = interfaceC11322b.mo16156n(serialDescriptor, 0);
        C1157z c1157z = C1157z.f3959m;
        if (mo16156n || !AbstractC5444k.m9023c(discoverOptionsData.genres, c1157z)) {
            interfaceC11322b.mo16154i(serialDescriptor, 0, (KSerializer) interfaceC0908gArr[0].getValue(), discoverOptionsData.genres);
        }
        if (!interfaceC11322b.mo16156n(serialDescriptor, 1) && AbstractC5444k.m9023c(discoverOptionsData.tags, c1157z)) {
            return;
        }
        interfaceC11322b.mo16154i(serialDescriptor, 1, (KSerializer) interfaceC0908gArr[1].getValue(), discoverOptionsData.tags);
    }

    public final List<String> component1() {
        return this.genres;
    }

    public final List<MediaTag> component2() {
        return this.tags;
    }

    public final DiscoverOptionsData copy(List<String> list, List<MediaTag> list2) {
        AbstractC5444k.m9028h(list, "genres");
        AbstractC5444k.m9028h(list2, "tags");
        return new DiscoverOptionsData(list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DiscoverOptionsData)) {
            return false;
        }
        DiscoverOptionsData discoverOptionsData = (DiscoverOptionsData) obj;
        return AbstractC5444k.m9023c(this.genres, discoverOptionsData.genres) && AbstractC5444k.m9023c(this.tags, discoverOptionsData.tags);
    }

    public final List<String> getGenres() {
        return this.genres;
    }

    public final List<MediaTag> getTags() {
        return this.tags;
    }

    public int hashCode() {
        return this.tags.hashCode() + (this.genres.hashCode() * 31);
    }

    public String toString() {
        return "DiscoverOptionsData(genres=" + this.genres + ", tags=" + this.tags + ")";
    }

    public /* synthetic */ DiscoverOptionsData(int i8, List list, List list2, AbstractC11581Z abstractC11581Z) {
        int i9 = i8 & 1;
        C1157z c1157z = C1157z.f3959m;
        if (i9 == 0) {
            this.genres = c1157z;
        } else {
            this.genres = list;
        }
        if ((i8 & 2) == 0) {
            this.tags = c1157z;
        } else {
            this.tags = list2;
        }
    }

    public DiscoverOptionsData(List<String> list, List<MediaTag> list2) {
        AbstractC5444k.m9028h(list, "genres");
        AbstractC5444k.m9028h(list2, "tags");
        this.genres = list;
        this.tags = list2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ DiscoverOptionsData(List list, List list2, int i8, AbstractC5439f abstractC5439f) {
        this(r5 != 0 ? r0 : list, (i8 & 2) != 0 ? r0 : list2);
        int i9 = i8 & 1;
        C1157z c1157z = C1157z.f3959m;
    }
}
