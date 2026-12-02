package com.anilili.data.model;

import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.util.Map;
import p008B.AbstractC0203L;
import p050F6.C1119A;
import p125O4.AbstractC3252A1;
import p125O4.EnumC3464x1;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7056w;

/* loaded from: classes3.dex */
public final class StreamItem {
    public static final int $stable = 8;
    private final String audio;
    private final boolean avoidCronet;
    private final Long clipEndMs;
    private final long clipStartMs;
    private final Map<String, String> headers;
    private final Integer height;
    private final boolean isActive;
    private final String playlistKey;
    private final String quality;
    private final String referer;
    private final String type;
    private final String url;
    private final VerifiedProgressiveFile verifiedFile;
    private final Integer width;

    public StreamItem(String str, String str2, String str3, String str4, String str5, boolean z8, Integer num, Integer num2, String str6, Map<String, String> map, boolean z9, long j8, Long l8, VerifiedProgressiveFile verifiedProgressiveFile) {
        AbstractC5444k.m9028h(str, "url");
        AbstractC5444k.m9028h(str2, "type");
        AbstractC5444k.m9028h(map, "headers");
        this.url = str;
        this.type = str2;
        this.quality = str3;
        this.audio = str4;
        this.referer = str5;
        this.isActive = z8;
        this.width = num;
        this.height = num2;
        this.playlistKey = str6;
        this.headers = map;
        this.avoidCronet = z9;
        this.clipStartMs = j8;
        this.clipEndMs = l8;
        this.verifiedFile = verifiedProgressiveFile;
    }

    public final String component1() {
        return this.url;
    }

    public final Map<String, String> component10() {
        return this.headers;
    }

    public final boolean component11() {
        return this.avoidCronet;
    }

    public final long component12() {
        return this.clipStartMs;
    }

    public final Long component13() {
        return this.clipEndMs;
    }

    public final VerifiedProgressiveFile component14() {
        return this.verifiedFile;
    }

    public final String component2() {
        return this.type;
    }

    public final String component3() {
        return this.quality;
    }

    public final String component4() {
        return this.audio;
    }

    public final String component5() {
        return this.referer;
    }

    public final boolean component6() {
        return this.isActive;
    }

    public final Integer component7() {
        return this.width;
    }

    public final Integer component8() {
        return this.height;
    }

    public final String component9() {
        return this.playlistKey;
    }

    public final StreamItem copy(String str, String str2, String str3, String str4, String str5, boolean z8, Integer num, Integer num2, String str6, Map<String, String> map, boolean z9, long j8, Long l8, VerifiedProgressiveFile verifiedProgressiveFile) {
        AbstractC5444k.m9028h(str, "url");
        AbstractC5444k.m9028h(str2, "type");
        AbstractC5444k.m9028h(map, "headers");
        return new StreamItem(str, str2, str3, str4, str5, z8, num, num2, str6, map, z9, j8, l8, verifiedProgressiveFile);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StreamItem)) {
            return false;
        }
        StreamItem streamItem = (StreamItem) obj;
        return AbstractC5444k.m9023c(this.url, streamItem.url) && AbstractC5444k.m9023c(this.type, streamItem.type) && AbstractC5444k.m9023c(this.quality, streamItem.quality) && AbstractC5444k.m9023c(this.audio, streamItem.audio) && AbstractC5444k.m9023c(this.referer, streamItem.referer) && this.isActive == streamItem.isActive && AbstractC5444k.m9023c(this.width, streamItem.width) && AbstractC5444k.m9023c(this.height, streamItem.height) && AbstractC5444k.m9023c(this.playlistKey, streamItem.playlistKey) && AbstractC5444k.m9023c(this.headers, streamItem.headers) && this.avoidCronet == streamItem.avoidCronet && this.clipStartMs == streamItem.clipStartMs && AbstractC5444k.m9023c(this.clipEndMs, streamItem.clipEndMs) && AbstractC5444k.m9023c(this.verifiedFile, streamItem.verifiedFile);
    }

    public final String getAudio() {
        return this.audio;
    }

    public final boolean getAvoidCronet() {
        return this.avoidCronet;
    }

    public final Long getClipDurationMs() {
        Long l8 = this.clipEndMs;
        if (l8 != null) {
            return Long.valueOf(l8.longValue() - this.clipStartMs);
        }
        return null;
    }

    public final Long getClipEndMs() {
        return this.clipEndMs;
    }

    public final long getClipStartMs() {
        return this.clipStartMs;
    }

    public final EnumC3464x1 getFrogInput$app_mobileRelease() {
        if (isEmbed()) {
            return null;
        }
        return AbstractC3252A1.m5761a(this.type, this.url);
    }

    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final String getLabel() {
        String str = this.quality;
        if (str != null) {
            return str;
        }
        Integer num = this.height;
        String m511l = num != null ? AbstractC0203L.m511l(num.intValue(), "p") : null;
        return m511l == null ? "auto" : m511l;
    }

    public final String getPlaylistKey() {
        return this.playlistKey;
    }

    public final String getQuality() {
        return this.quality;
    }

    public final String getReferer() {
        return this.referer;
    }

    public final String getType() {
        return this.type;
    }

    public final String getUrl() {
        return this.url;
    }

    public final VerifiedProgressiveFile getVerifiedFile() {
        return this.verifiedFile;
    }

    public final Integer getWidth() {
        return this.width;
    }

    public int hashCode() {
        int m503d = AbstractC0203L.m503d(this.url.hashCode() * 31, 31, this.type);
        String str = this.quality;
        int hashCode = (m503d + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.audio;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.referer;
        int hashCode3 = (((hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + (this.isActive ? 1231 : 1237)) * 31;
        Integer num = this.width;
        int hashCode4 = (hashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.height;
        int hashCode5 = (hashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str4 = this.playlistKey;
        int hashCode6 = (((this.headers.hashCode() + ((hashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31)) * 31) + (this.avoidCronet ? 1231 : 1237)) * 31;
        long j8 = this.clipStartMs;
        int i8 = (hashCode6 + ((int) (j8 ^ (j8 >>> 32)))) * 31;
        Long l8 = this.clipEndMs;
        int hashCode7 = (i8 + (l8 == null ? 0 : l8.hashCode())) * 31;
        VerifiedProgressiveFile verifiedProgressiveFile = this.verifiedFile;
        return hashCode7 + (verifiedProgressiveFile != null ? verifiedProgressiveFile.hashCode() : 0);
    }

    public final boolean isActive() {
        return this.isActive;
    }

    public final boolean isDash() {
        return getFrogInput$app_mobileRelease() == EnumC3464x1.f12517p;
    }

    public final boolean isEmbed() {
        return AbstractC7056w.m12384B0(this.type, "embed", true);
    }

    public final boolean isHls() {
        return getFrogInput$app_mobileRelease() == EnumC3464x1.f12516o;
    }

    public final boolean isMediaFile() {
        EnumC3464x1 frogInput$app_mobileRelease;
        return (isEmbed() || (frogInput$app_mobileRelease = getFrogInput$app_mobileRelease()) == null || frogInput$app_mobileRelease.m6251a()) ? false : true;
    }

    public final boolean isProgressive() {
        if (isEmbed()) {
            return false;
        }
        EnumC3464x1 frogInput$app_mobileRelease = getFrogInput$app_mobileRelease();
        return frogInput$app_mobileRelease == null || !frogInput$app_mobileRelease.m6251a();
    }

    public String toString() {
        String str = this.url;
        String str2 = this.type;
        String str3 = this.quality;
        String str4 = this.audio;
        String str5 = this.referer;
        boolean z8 = this.isActive;
        Integer num = this.width;
        Integer num2 = this.height;
        String str6 = this.playlistKey;
        Map<String, String> map = this.headers;
        boolean z9 = this.avoidCronet;
        long j8 = this.clipStartMs;
        Long l8 = this.clipEndMs;
        VerifiedProgressiveFile verifiedProgressiveFile = this.verifiedFile;
        StringBuilder m519t = AbstractC0203L.m519t("StreamItem(url=", str, ", type=", str2, ", quality=");
        AbstractC0203L.m525z(m519t, str3, ", audio=", str4, ", referer=");
        m519t.append(str5);
        m519t.append(", isActive=");
        m519t.append(z8);
        m519t.append(", width=");
        m519t.append(num);
        m519t.append(", height=");
        m519t.append(num2);
        m519t.append(", playlistKey=");
        m519t.append(str6);
        m519t.append(", headers=");
        m519t.append(map);
        m519t.append(", avoidCronet=");
        m519t.append(z9);
        m519t.append(", clipStartMs=");
        m519t.append(j8);
        m519t.append(", clipEndMs=");
        m519t.append(l8);
        m519t.append(", verifiedFile=");
        m519t.append(verifiedProgressiveFile);
        m519t.append(")");
        return m519t.toString();
    }

    public /* synthetic */ StreamItem(String str, String str2, String str3, String str4, String str5, boolean z8, Integer num, Integer num2, String str6, Map map, boolean z9, long j8, Long l8, VerifiedProgressiveFile verifiedProgressiveFile, int i8, AbstractC5439f abstractC5439f) {
        this(str, str2, str3, str4, str5, z8, num, num2, (i8 & 256) != 0 ? null : str6, (i8 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) != 0 ? C1119A.f3913m : map, (i8 & 1024) != 0 ? false : z9, (i8 & 2048) != 0 ? 0L : j8, (i8 & 4096) != 0 ? null : l8, (i8 & 8192) != 0 ? null : verifiedProgressiveFile);
    }
}
