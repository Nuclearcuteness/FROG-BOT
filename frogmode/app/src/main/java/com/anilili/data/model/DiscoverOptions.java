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
public final class DiscoverOptions {
    private static final InterfaceC0908g[] $childSerializers;
    private final List<String> genres;
    private final List<MediaTag> tags;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return DiscoverOptions$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    static {
        EnumC0909h enumC0909h = EnumC0909h.f3265n;
        $childSerializers = new InterfaceC0908g[]{AbstractC12295c.m19506A(enumC0909h, new C0159g(22)), AbstractC12295c.m19506A(enumC0909h, new C0159g(23))};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DiscoverOptions() {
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
    public static /* synthetic */ DiscoverOptions copy$default(DiscoverOptions discoverOptions, List list, List list2, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            list = discoverOptions.genres;
        }
        if ((i8 & 2) != 0) {
            list2 = discoverOptions.tags;
        }
        return discoverOptions.copy(list, list2);
    }

    public static final /* synthetic */ void write$Self$app_mobileRelease(DiscoverOptions discoverOptions, InterfaceC11322b interfaceC11322b, SerialDescriptor serialDescriptor) {
        InterfaceC0908g[] interfaceC0908gArr = $childSerializers;
        boolean mo16156n = interfaceC11322b.mo16156n(serialDescriptor, 0);
        C1157z c1157z = C1157z.f3959m;
        if (mo16156n || !AbstractC5444k.m9023c(discoverOptions.genres, c1157z)) {
            interfaceC11322b.mo16154i(serialDescriptor, 0, (KSerializer) interfaceC0908gArr[0].getValue(), discoverOptions.genres);
        }
        if (!interfaceC11322b.mo16156n(serialDescriptor, 1) && AbstractC5444k.m9023c(discoverOptions.tags, c1157z)) {
            return;
        }
        interfaceC11322b.mo16154i(serialDescriptor, 1, (KSerializer) interfaceC0908gArr[1].getValue(), discoverOptions.tags);
    }

    public final List<String> component1() {
        return this.genres;
    }

    public final List<MediaTag> component2() {
        return this.tags;
    }

    public final DiscoverOptions copy(List<String> list, List<MediaTag> list2) {
        AbstractC5444k.m9028h(list, "genres");
        AbstractC5444k.m9028h(list2, "tags");
        return new DiscoverOptions(list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DiscoverOptions)) {
            return false;
        }
        DiscoverOptions discoverOptions = (DiscoverOptions) obj;
        return AbstractC5444k.m9023c(this.genres, discoverOptions.genres) && AbstractC5444k.m9023c(this.tags, discoverOptions.tags);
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
        return "DiscoverOptions(genres=" + this.genres + ", tags=" + this.tags + ")";
    }

    public /* synthetic */ DiscoverOptions(int i8, List list, List list2, AbstractC11581Z abstractC11581Z) {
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

    public DiscoverOptions(List<String> list, List<MediaTag> list2) {
        AbstractC5444k.m9028h(list, "genres");
        AbstractC5444k.m9028h(list2, "tags");
        this.genres = list;
        this.tags = list2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ DiscoverOptions(List list, List list2, int i8, AbstractC5439f abstractC5439f) {
        this(r5 != 0 ? r0 : list, (i8 & 2) != 0 ? r0 : list2);
        int i9 = i8 & 1;
        C1157z c1157z = C1157z.f3959m;
    }
}
