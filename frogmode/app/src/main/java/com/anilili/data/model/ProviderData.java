package com.anilili.data.model;

import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p005A4.AbstractC0165m;
import p041E6.EnumC0909h;
import p041E6.InterfaceC0908g;
import p048F4.C1084a;
import p059G6.C1326d;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p349o.AbstractC10303E;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11572P;
import p414v7.AbstractC11581Z;
import p414v7.C11588d;
import p437y4.C12263z1;
import p442z0.AbstractC12295c;

/* loaded from: classes3.dex */
public final class ProviderData {
    private static final InterfaceC0908g[] $childSerializers;
    private final List<EpisodeItem> dub;
    private final String name;
    private final List<EpisodeItem> sub;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return ProviderData$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    static {
        EnumC0909h enumC0909h = EnumC0909h.f3265n;
        $childSerializers = new InterfaceC0908g[]{null, AbstractC12295c.m19506A(enumC0909h, new C1084a(3)), AbstractC12295c.m19506A(enumC0909h, new C1084a(4))};
    }

    public /* synthetic */ ProviderData(int i8, String str, List list, List list2, AbstractC11581Z abstractC11581Z) {
        if (7 != (i8 & 7)) {
            AbstractC11572P.m18854e(i8, 7, ProviderData$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.name = str;
        this.sub = list;
        this.dub = list2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new C11588d(EpisodeItem$$serializer.INSTANCE, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return new C11588d(EpisodeItem$$serializer.INSTANCE, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProviderData copy$default(ProviderData providerData, String str, List list, List list2, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            str = providerData.name;
        }
        if ((i8 & 2) != 0) {
            list = providerData.sub;
        }
        if ((i8 & 4) != 0) {
            list2 = providerData.dub;
        }
        return providerData.copy(str, list, list2);
    }

    public static final /* synthetic */ void write$Self$app_mobileRelease(ProviderData providerData, InterfaceC11322b interfaceC11322b, SerialDescriptor serialDescriptor) {
        InterfaceC0908g[] interfaceC0908gArr = $childSerializers;
        interfaceC11322b.mo16149E(serialDescriptor, 0, providerData.name);
        interfaceC11322b.mo16154i(serialDescriptor, 1, (KSerializer) interfaceC0908gArr[1].getValue(), providerData.sub);
        interfaceC11322b.mo16154i(serialDescriptor, 2, (KSerializer) interfaceC0908gArr[2].getValue(), providerData.dub);
    }

    public final String component1() {
        return this.name;
    }

    public final List<EpisodeItem> component2() {
        return this.sub;
    }

    public final List<EpisodeItem> component3() {
        return this.dub;
    }

    public final ProviderData copy(String str, List<EpisodeItem> list, List<EpisodeItem> list2) {
        AbstractC5444k.m9028h(str, "name");
        AbstractC5444k.m9028h(list, "sub");
        AbstractC5444k.m9028h(list2, "dub");
        return new ProviderData(str, list, list2);
    }

    public final List<EpisodeItem> episodes(Category category) {
        AbstractC5444k.m9028h(category, "category");
        return category == Category.SUB ? this.sub : this.dub;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProviderData)) {
            return false;
        }
        ProviderData providerData = (ProviderData) obj;
        return AbstractC5444k.m9023c(this.name, providerData.name) && AbstractC5444k.m9023c(this.sub, providerData.sub) && AbstractC5444k.m9023c(this.dub, providerData.dub);
    }

    public final List<Category> getCategories() {
        C1326d m7859A = AbstractC4759u.m7859A();
        if (!this.sub.isEmpty()) {
            m7859A.add(Category.SUB);
        }
        if (!this.dub.isEmpty()) {
            m7859A.add(Category.DUB);
        }
        return AbstractC4759u.m7898t(m7859A);
    }

    public final List<EpisodeItem> getDub() {
        return this.dub;
    }

    public final String getName() {
        return this.name;
    }

    public final List<EpisodeItem> getSub() {
        return this.sub;
    }

    public final boolean hasCategory(Category category) {
        AbstractC5444k.m9028h(category, "category");
        return !episodes(category).isEmpty();
    }

    public int hashCode() {
        return this.dub.hashCode() + AbstractC10303E.m16462p(this.name.hashCode() * 31, 31, this.sub);
    }

    public final boolean isEmbed() {
        C12263z1 c12263z1 = C12263z1.f51811a;
        String str = this.name;
        AbstractC5444k.m9028h(str, "provider");
        return C12263z1.f51812b.contains(str);
    }

    public String toString() {
        String str = this.name;
        List<EpisodeItem> list = this.sub;
        List<EpisodeItem> list2 = this.dub;
        StringBuilder sb = new StringBuilder("ProviderData(name=");
        sb.append(str);
        sb.append(", sub=");
        sb.append(list);
        sb.append(", dub=");
        return AbstractC0165m.m379B(sb, list2, ")");
    }

    public ProviderData(String str, List<EpisodeItem> list, List<EpisodeItem> list2) {
        AbstractC5444k.m9028h(str, "name");
        AbstractC5444k.m9028h(list, "sub");
        AbstractC5444k.m9028h(list2, "dub");
        this.name = str;
        this.sub = list;
        this.dub = list2;
    }
}
