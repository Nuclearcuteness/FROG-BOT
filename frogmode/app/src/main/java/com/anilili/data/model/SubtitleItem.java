package com.anilili.data.model;

import java.util.Map;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p008B.AbstractC0203L;
import p041E6.EnumC0909h;
import p041E6.InterfaceC0908g;
import p048F4.C1084a;
import p050F6.C1119A;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11572P;
import p414v7.AbstractC11581Z;
import p414v7.C11563G;
import p414v7.C11589d0;
import p442z0.AbstractC12295c;

/* loaded from: classes3.dex */
public final class SubtitleItem {
    private final Map<String, String> headers;
    private final String label;
    private final String language;
    private final String mimeType;
    private final String referer;
    private final String url;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final InterfaceC0908g[] $childSerializers = {null, null, null, null, null, AbstractC12295c.m19506A(EnumC0909h.f3265n, new C1084a(6))};

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return SubtitleItem$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    public /* synthetic */ SubtitleItem(int i8, String str, String str2, String str3, String str4, String str5, Map map, AbstractC11581Z abstractC11581Z) {
        if (7 != (i8 & 7)) {
            AbstractC11572P.m18854e(i8, 7, SubtitleItem$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.url = str;
        this.label = str2;
        this.language = str3;
        if ((i8 & 8) == 0) {
            this.mimeType = null;
        } else {
            this.mimeType = str4;
        }
        if ((i8 & 16) == 0) {
            this.referer = null;
        } else {
            this.referer = str5;
        }
        if ((i8 & 32) == 0) {
            this.headers = C1119A.f3913m;
        } else {
            this.headers = map;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        C11589d0 c11589d0 = C11589d0.f49223a;
        return new C11563G(c11589d0, c11589d0);
    }

    public static /* synthetic */ SubtitleItem copy$default(SubtitleItem subtitleItem, String str, String str2, String str3, String str4, String str5, Map map, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            str = subtitleItem.url;
        }
        if ((i8 & 2) != 0) {
            str2 = subtitleItem.label;
        }
        if ((i8 & 4) != 0) {
            str3 = subtitleItem.language;
        }
        if ((i8 & 8) != 0) {
            str4 = subtitleItem.mimeType;
        }
        if ((i8 & 16) != 0) {
            str5 = subtitleItem.referer;
        }
        if ((i8 & 32) != 0) {
            map = subtitleItem.headers;
        }
        String str6 = str5;
        Map map2 = map;
        return subtitleItem.copy(str, str2, str3, str4, str6, map2);
    }

    public static final /* synthetic */ void write$Self$app_mobileRelease(SubtitleItem subtitleItem, InterfaceC11322b interfaceC11322b, SerialDescriptor serialDescriptor) {
        InterfaceC0908g[] interfaceC0908gArr = $childSerializers;
        interfaceC11322b.mo16149E(serialDescriptor, 0, subtitleItem.url);
        interfaceC11322b.mo16149E(serialDescriptor, 1, subtitleItem.label);
        interfaceC11322b.mo16149E(serialDescriptor, 2, subtitleItem.language);
        if (interfaceC11322b.mo16156n(serialDescriptor, 3) || subtitleItem.mimeType != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 3, C11589d0.f49223a, subtitleItem.mimeType);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 4) || subtitleItem.referer != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 4, C11589d0.f49223a, subtitleItem.referer);
        }
        if (!interfaceC11322b.mo16156n(serialDescriptor, 5) && AbstractC5444k.m9023c(subtitleItem.headers, C1119A.f3913m)) {
            return;
        }
        interfaceC11322b.mo16154i(serialDescriptor, 5, (KSerializer) interfaceC0908gArr[5].getValue(), subtitleItem.headers);
    }

    public final String component1() {
        return this.url;
    }

    public final String component2() {
        return this.label;
    }

    public final String component3() {
        return this.language;
    }

    public final String component4() {
        return this.mimeType;
    }

    public final String component5() {
        return this.referer;
    }

    public final Map<String, String> component6() {
        return this.headers;
    }

    public final SubtitleItem copy(String str, String str2, String str3, String str4, String str5, Map<String, String> map) {
        AbstractC5444k.m9028h(str, "url");
        AbstractC5444k.m9028h(str2, "label");
        AbstractC5444k.m9028h(str3, "language");
        AbstractC5444k.m9028h(map, "headers");
        return new SubtitleItem(str, str2, str3, str4, str5, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SubtitleItem)) {
            return false;
        }
        SubtitleItem subtitleItem = (SubtitleItem) obj;
        return AbstractC5444k.m9023c(this.url, subtitleItem.url) && AbstractC5444k.m9023c(this.label, subtitleItem.label) && AbstractC5444k.m9023c(this.language, subtitleItem.language) && AbstractC5444k.m9023c(this.mimeType, subtitleItem.mimeType) && AbstractC5444k.m9023c(this.referer, subtitleItem.referer) && AbstractC5444k.m9023c(this.headers, subtitleItem.headers);
    }

    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getLanguage() {
        return this.language;
    }

    public final String getMimeType() {
        return this.mimeType;
    }

    public final String getReferer() {
        return this.referer;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int m503d = AbstractC0203L.m503d(AbstractC0203L.m503d(this.url.hashCode() * 31, 31, this.label), 31, this.language);
        String str = this.mimeType;
        int hashCode = (m503d + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.referer;
        return this.headers.hashCode() + ((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public String toString() {
        String str = this.url;
        String str2 = this.label;
        String str3 = this.language;
        String str4 = this.mimeType;
        String str5 = this.referer;
        Map<String, String> map = this.headers;
        StringBuilder m519t = AbstractC0203L.m519t("SubtitleItem(url=", str, ", label=", str2, ", language=");
        AbstractC0203L.m525z(m519t, str3, ", mimeType=", str4, ", referer=");
        m519t.append(str5);
        m519t.append(", headers=");
        m519t.append(map);
        m519t.append(")");
        return m519t.toString();
    }

    public SubtitleItem(String str, String str2, String str3, String str4, String str5, Map<String, String> map) {
        AbstractC5444k.m9028h(str, "url");
        AbstractC5444k.m9028h(str2, "label");
        AbstractC5444k.m9028h(str3, "language");
        AbstractC5444k.m9028h(map, "headers");
        this.url = str;
        this.label = str2;
        this.language = str3;
        this.mimeType = str4;
        this.referer = str5;
        this.headers = map;
    }

    public /* synthetic */ SubtitleItem(String str, String str2, String str3, String str4, String str5, Map map, int i8, AbstractC5439f abstractC5439f) {
        this(str, str2, str3, (i8 & 8) != 0 ? null : str4, (i8 & 16) != 0 ? null : str5, (i8 & 32) != 0 ? C1119A.f3913m : map);
    }
}
