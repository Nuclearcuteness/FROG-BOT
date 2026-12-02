package com.anilili.data.model;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11581Z;

/* loaded from: classes3.dex */
public final class GqlPageResponse {
    private final PageData data;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return GqlPageResponse$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GqlPageResponse() {
        this((PageData) null, 1, (AbstractC5439f) (0 == true ? 1 : 0));
    }

    public static /* synthetic */ GqlPageResponse copy$default(GqlPageResponse gqlPageResponse, PageData pageData, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            pageData = gqlPageResponse.data;
        }
        return gqlPageResponse.copy(pageData);
    }

    public static final /* synthetic */ void write$Self$app_mobileRelease(GqlPageResponse gqlPageResponse, InterfaceC11322b interfaceC11322b, SerialDescriptor serialDescriptor) {
        if (!interfaceC11322b.mo16156n(serialDescriptor, 0) && gqlPageResponse.data == null) {
            return;
        }
        interfaceC11322b.mo16150F(serialDescriptor, 0, PageData$$serializer.INSTANCE, gqlPageResponse.data);
    }

    public final PageData component1() {
        return this.data;
    }

    public final GqlPageResponse copy(PageData pageData) {
        return new GqlPageResponse(pageData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof GqlPageResponse) && AbstractC5444k.m9023c(this.data, ((GqlPageResponse) obj).data);
    }

    public final PageData getData() {
        return this.data;
    }

    public int hashCode() {
        PageData pageData = this.data;
        if (pageData == null) {
            return 0;
        }
        return pageData.hashCode();
    }

    public String toString() {
        return "GqlPageResponse(data=" + this.data + ")";
    }

    public /* synthetic */ GqlPageResponse(int i8, PageData pageData, AbstractC11581Z abstractC11581Z) {
        if ((i8 & 1) == 0) {
            this.data = null;
        } else {
            this.data = pageData;
        }
    }

    public GqlPageResponse(PageData pageData) {
        this.data = pageData;
    }

    public /* synthetic */ GqlPageResponse(PageData pageData, int i8, AbstractC5439f abstractC5439f) {
        this((i8 & 1) != 0 ? null : pageData);
    }
}
