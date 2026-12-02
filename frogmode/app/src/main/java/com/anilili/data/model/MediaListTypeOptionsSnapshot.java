package com.anilili.data.model;

import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p041E6.EnumC0909h;
import p041E6.InterfaceC0908g;
import p048F4.C1084a;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11581Z;
import p414v7.C11588d;
import p414v7.C11589d0;
import p442z0.AbstractC12295c;

/* loaded from: classes3.dex */
public final class MediaListTypeOptionsSnapshot {
    private final List<String> customLists;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final InterfaceC0908g[] $childSerializers = {AbstractC12295c.m19506A(EnumC0909h.f3265n, new C1084a(1))};

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return MediaListTypeOptionsSnapshot$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MediaListTypeOptionsSnapshot() {
        this((List) null, 1, (AbstractC5439f) (0 == true ? 1 : 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new C11588d(C11589d0.f49223a, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MediaListTypeOptionsSnapshot copy$default(MediaListTypeOptionsSnapshot mediaListTypeOptionsSnapshot, List list, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            list = mediaListTypeOptionsSnapshot.customLists;
        }
        return mediaListTypeOptionsSnapshot.copy(list);
    }

    public static final /* synthetic */ void write$Self$app_mobileRelease(MediaListTypeOptionsSnapshot mediaListTypeOptionsSnapshot, InterfaceC11322b interfaceC11322b, SerialDescriptor serialDescriptor) {
        InterfaceC0908g[] interfaceC0908gArr = $childSerializers;
        if (!interfaceC11322b.mo16156n(serialDescriptor, 0) && mediaListTypeOptionsSnapshot.customLists == null) {
            return;
        }
        interfaceC11322b.mo16150F(serialDescriptor, 0, (KSerializer) interfaceC0908gArr[0].getValue(), mediaListTypeOptionsSnapshot.customLists);
    }

    public final List<String> component1() {
        return this.customLists;
    }

    public final MediaListTypeOptionsSnapshot copy(List<String> list) {
        return new MediaListTypeOptionsSnapshot(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MediaListTypeOptionsSnapshot) && AbstractC5444k.m9023c(this.customLists, ((MediaListTypeOptionsSnapshot) obj).customLists);
    }

    public final List<String> getCustomLists() {
        return this.customLists;
    }

    public int hashCode() {
        List<String> list = this.customLists;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        return "MediaListTypeOptionsSnapshot(customLists=" + this.customLists + ")";
    }

    public /* synthetic */ MediaListTypeOptionsSnapshot(int i8, List list, AbstractC11581Z abstractC11581Z) {
        if ((i8 & 1) == 0) {
            this.customLists = null;
        } else {
            this.customLists = list;
        }
    }

    public MediaListTypeOptionsSnapshot(List<String> list) {
        this.customLists = list;
    }

    public /* synthetic */ MediaListTypeOptionsSnapshot(List list, int i8, AbstractC5439f abstractC5439f) {
        this((i8 & 1) != 0 ? null : list);
    }
}
