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
import p442z0.AbstractC12295c;

/* loaded from: classes3.dex */
public final class AiringCountPage {
    private final List<AiringCountEntry> airingSchedules;
    private final PageInfo pageInfo;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final InterfaceC0908g[] $childSerializers = {null, AbstractC12295c.m19506A(EnumC0909h.f3265n, new C0159g(16))};

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return AiringCountPage$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AiringCountPage() {
        this((PageInfo) null, (List) (0 == true ? 1 : 0), 3, (AbstractC5439f) (0 == true ? 1 : 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new C11588d(AiringCountEntry$$serializer.INSTANCE, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AiringCountPage copy$default(AiringCountPage airingCountPage, PageInfo pageInfo, List list, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            pageInfo = airingCountPage.pageInfo;
        }
        if ((i8 & 2) != 0) {
            list = airingCountPage.airingSchedules;
        }
        return airingCountPage.copy(pageInfo, list);
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x001d, code lost:
    
        if (p195W6.AbstractC5444k.m9023c(r11.pageInfo, new com.anilili.data.model.PageInfo(0, 0, 0, false, 0, 31, (p195W6.AbstractC5439f) null)) == false) goto L7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ void write$Self$app_mobileRelease(AiringCountPage airingCountPage, InterfaceC11322b interfaceC11322b, SerialDescriptor serialDescriptor) {
        InterfaceC0908g[] interfaceC0908gArr = $childSerializers;
        if (!interfaceC11322b.mo16156n(serialDescriptor, 0)) {
        }
        interfaceC11322b.mo16154i(serialDescriptor, 0, PageInfo$$serializer.INSTANCE, airingCountPage.pageInfo);
        if (!interfaceC11322b.mo16156n(serialDescriptor, 1) && AbstractC5444k.m9023c(airingCountPage.airingSchedules, C1157z.f3959m)) {
            return;
        }
        interfaceC11322b.mo16154i(serialDescriptor, 1, (KSerializer) interfaceC0908gArr[1].getValue(), airingCountPage.airingSchedules);
    }

    public final PageInfo component1() {
        return this.pageInfo;
    }

    public final List<AiringCountEntry> component2() {
        return this.airingSchedules;
    }

    public final AiringCountPage copy(PageInfo pageInfo, List<AiringCountEntry> list) {
        AbstractC5444k.m9028h(pageInfo, "pageInfo");
        AbstractC5444k.m9028h(list, "airingSchedules");
        return new AiringCountPage(pageInfo, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AiringCountPage)) {
            return false;
        }
        AiringCountPage airingCountPage = (AiringCountPage) obj;
        return AbstractC5444k.m9023c(this.pageInfo, airingCountPage.pageInfo) && AbstractC5444k.m9023c(this.airingSchedules, airingCountPage.airingSchedules);
    }

    public final List<AiringCountEntry> getAiringSchedules() {
        return this.airingSchedules;
    }

    public final PageInfo getPageInfo() {
        return this.pageInfo;
    }

    public int hashCode() {
        return this.airingSchedules.hashCode() + (this.pageInfo.hashCode() * 31);
    }

    public String toString() {
        return "AiringCountPage(pageInfo=" + this.pageInfo + ", airingSchedules=" + this.airingSchedules + ")";
    }

    public /* synthetic */ AiringCountPage(int i8, PageInfo pageInfo, List list, AbstractC11581Z abstractC11581Z) {
        if ((i8 & 1) == 0) {
            this.pageInfo = new PageInfo(0, 0, 0, false, 0, 31, (AbstractC5439f) null);
        } else {
            this.pageInfo = pageInfo;
        }
        if ((i8 & 2) == 0) {
            this.airingSchedules = C1157z.f3959m;
        } else {
            this.airingSchedules = list;
        }
    }

    public AiringCountPage(PageInfo pageInfo, List<AiringCountEntry> list) {
        AbstractC5444k.m9028h(pageInfo, "pageInfo");
        AbstractC5444k.m9028h(list, "airingSchedules");
        this.pageInfo = pageInfo;
        this.airingSchedules = list;
    }

    public /* synthetic */ AiringCountPage(PageInfo pageInfo, List list, int i8, AbstractC5439f abstractC5439f) {
        this((i8 & 1) != 0 ? new PageInfo(0, 0, 0, false, 0, 31, (AbstractC5439f) null) : pageInfo, (i8 & 2) != 0 ? C1157z.f3959m : list);
    }
}
