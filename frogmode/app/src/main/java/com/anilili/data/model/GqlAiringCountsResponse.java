package com.anilili.data.model;

import java.util.Map;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p005A4.C0159g;
import p041E6.EnumC0909h;
import p041E6.InterfaceC0908g;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p333m0.AbstractC10108l;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11581Z;
import p414v7.C11563G;
import p414v7.C11589d0;
import p442z0.AbstractC12295c;

/* loaded from: classes3.dex */
public final class GqlAiringCountsResponse {
    private final Map<String, AiringCountPage> data;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final InterfaceC0908g[] $childSerializers = {AbstractC12295c.m19506A(EnumC0909h.f3265n, new C0159g(28))};

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return GqlAiringCountsResponse$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GqlAiringCountsResponse() {
        this((Map) null, 1, (AbstractC5439f) (0 == true ? 1 : 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new C11563G(C11589d0.f49223a, AbstractC10108l.m16126e0(AiringCountPage$$serializer.INSTANCE));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GqlAiringCountsResponse copy$default(GqlAiringCountsResponse gqlAiringCountsResponse, Map map, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            map = gqlAiringCountsResponse.data;
        }
        return gqlAiringCountsResponse.copy(map);
    }

    public static final /* synthetic */ void write$Self$app_mobileRelease(GqlAiringCountsResponse gqlAiringCountsResponse, InterfaceC11322b interfaceC11322b, SerialDescriptor serialDescriptor) {
        InterfaceC0908g[] interfaceC0908gArr = $childSerializers;
        if (!interfaceC11322b.mo16156n(serialDescriptor, 0) && gqlAiringCountsResponse.data == null) {
            return;
        }
        interfaceC11322b.mo16150F(serialDescriptor, 0, (KSerializer) interfaceC0908gArr[0].getValue(), gqlAiringCountsResponse.data);
    }

    public final Map<String, AiringCountPage> component1() {
        return this.data;
    }

    public final GqlAiringCountsResponse copy(Map<String, AiringCountPage> map) {
        return new GqlAiringCountsResponse(map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof GqlAiringCountsResponse) && AbstractC5444k.m9023c(this.data, ((GqlAiringCountsResponse) obj).data);
    }

    public final Map<String, AiringCountPage> getData() {
        return this.data;
    }

    public int hashCode() {
        Map<String, AiringCountPage> map = this.data;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public String toString() {
        return "GqlAiringCountsResponse(data=" + this.data + ")";
    }

    public /* synthetic */ GqlAiringCountsResponse(int i8, Map map, AbstractC11581Z abstractC11581Z) {
        if ((i8 & 1) == 0) {
            this.data = null;
        } else {
            this.data = map;
        }
    }

    public GqlAiringCountsResponse(Map<String, AiringCountPage> map) {
        this.data = map;
    }

    public /* synthetic */ GqlAiringCountsResponse(Map map, int i8, AbstractC5439f abstractC5439f) {
        this((i8 & 1) != 0 ? null : map);
    }
}
