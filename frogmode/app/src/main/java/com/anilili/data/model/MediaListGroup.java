package com.anilili.data.model;

import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p008B.AbstractC0203L;
import p041E6.EnumC0909h;
import p041E6.InterfaceC0908g;
import p048F4.C1084a;
import p050F6.C1157z;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11581Z;
import p414v7.C11588d;
import p414v7.C11589d0;
import p442z0.AbstractC12295c;

/* loaded from: classes3.dex */
public final class MediaListGroup {
    private final List<MediaListEntry> entries;
    private final boolean isCustomList;
    private final String name;
    private final String status;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final InterfaceC0908g[] $childSerializers = {null, null, null, AbstractC12295c.m19506A(EnumC0909h.f3265n, new C1084a(0))};

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return MediaListGroup$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    public MediaListGroup() {
        this((String) null, (String) null, false, (List) null, 15, (AbstractC5439f) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new C11588d(MediaListEntry$$serializer.INSTANCE, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MediaListGroup copy$default(MediaListGroup mediaListGroup, String str, String str2, boolean z8, List list, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            str = mediaListGroup.name;
        }
        if ((i8 & 2) != 0) {
            str2 = mediaListGroup.status;
        }
        if ((i8 & 4) != 0) {
            z8 = mediaListGroup.isCustomList;
        }
        if ((i8 & 8) != 0) {
            list = mediaListGroup.entries;
        }
        return mediaListGroup.copy(str, str2, z8, list);
    }

    public static final /* synthetic */ void write$Self$app_mobileRelease(MediaListGroup mediaListGroup, InterfaceC11322b interfaceC11322b, SerialDescriptor serialDescriptor) {
        InterfaceC0908g[] interfaceC0908gArr = $childSerializers;
        if (interfaceC11322b.mo16156n(serialDescriptor, 0) || mediaListGroup.name != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 0, C11589d0.f49223a, mediaListGroup.name);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 1) || mediaListGroup.status != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 1, C11589d0.f49223a, mediaListGroup.status);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 2) || mediaListGroup.isCustomList) {
            interfaceC11322b.mo16148C(serialDescriptor, 2, mediaListGroup.isCustomList);
        }
        if (!interfaceC11322b.mo16156n(serialDescriptor, 3) && AbstractC5444k.m9023c(mediaListGroup.entries, C1157z.f3959m)) {
            return;
        }
        interfaceC11322b.mo16154i(serialDescriptor, 3, (KSerializer) interfaceC0908gArr[3].getValue(), mediaListGroup.entries);
    }

    public final String component1() {
        return this.name;
    }

    public final String component2() {
        return this.status;
    }

    public final boolean component3() {
        return this.isCustomList;
    }

    public final List<MediaListEntry> component4() {
        return this.entries;
    }

    public final MediaListGroup copy(String str, String str2, boolean z8, List<MediaListEntry> list) {
        AbstractC5444k.m9028h(list, "entries");
        return new MediaListGroup(str, str2, z8, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaListGroup)) {
            return false;
        }
        MediaListGroup mediaListGroup = (MediaListGroup) obj;
        return AbstractC5444k.m9023c(this.name, mediaListGroup.name) && AbstractC5444k.m9023c(this.status, mediaListGroup.status) && this.isCustomList == mediaListGroup.isCustomList && AbstractC5444k.m9023c(this.entries, mediaListGroup.entries);
    }

    public final List<MediaListEntry> getEntries() {
        return this.entries;
    }

    public final String getName() {
        return this.name;
    }

    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        String str = this.name;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.status;
        return this.entries.hashCode() + ((((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.isCustomList ? 1231 : 1237)) * 31);
    }

    public final boolean isCustomList() {
        return this.isCustomList;
    }

    public String toString() {
        String str = this.name;
        String str2 = this.status;
        boolean z8 = this.isCustomList;
        List<MediaListEntry> list = this.entries;
        StringBuilder m519t = AbstractC0203L.m519t("MediaListGroup(name=", str, ", status=", str2, ", isCustomList=");
        m519t.append(z8);
        m519t.append(", entries=");
        m519t.append(list);
        m519t.append(")");
        return m519t.toString();
    }

    public /* synthetic */ MediaListGroup(int i8, String str, String str2, boolean z8, List list, AbstractC11581Z abstractC11581Z) {
        if ((i8 & 1) == 0) {
            this.name = null;
        } else {
            this.name = str;
        }
        if ((i8 & 2) == 0) {
            this.status = null;
        } else {
            this.status = str2;
        }
        if ((i8 & 4) == 0) {
            this.isCustomList = false;
        } else {
            this.isCustomList = z8;
        }
        if ((i8 & 8) == 0) {
            this.entries = C1157z.f3959m;
        } else {
            this.entries = list;
        }
    }

    public MediaListGroup(String str, String str2, boolean z8, List<MediaListEntry> list) {
        AbstractC5444k.m9028h(list, "entries");
        this.name = str;
        this.status = str2;
        this.isCustomList = z8;
        this.entries = list;
    }

    public /* synthetic */ MediaListGroup(String str, String str2, boolean z8, List list, int i8, AbstractC5439f abstractC5439f) {
        this((i8 & 1) != 0 ? null : str, (i8 & 2) != 0 ? null : str2, (i8 & 4) != 0 ? false : z8, (i8 & 8) != 0 ? C1157z.f3959m : list);
    }
}
