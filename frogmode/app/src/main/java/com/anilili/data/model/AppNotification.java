package com.anilili.data.model;

import fr.acinq.secp256k1.Secp256k1CFunctions;
import p008B.AbstractC0203L;
import p119N6.InterfaceC3207a;
import p195W6.AbstractC5444k;
import p442z0.AbstractC12295c;

/* loaded from: classes3.dex */
public final class AppNotification {
    public static final int $stable = 0;
    private final String badge;
    private final String banner;
    private final long createdAt;
    private final String detail;
    private final Integer episode;

    /* renamed from: id */
    private final int f26541id;
    private final String image;
    private final Kind kind;
    private final Integer mediaId;
    private final String title;
    private final boolean unread;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Kind {
        private static final /* synthetic */ InterfaceC3207a $ENTRIES;
        private static final /* synthetic */ Kind[] $VALUES;
        public static final Kind AIRING = new Kind("AIRING", 0);
        public static final Kind MEDIA = new Kind("MEDIA", 1);
        public static final Kind SOCIAL = new Kind("SOCIAL", 2);

        private static final /* synthetic */ Kind[] $values() {
            return new Kind[]{AIRING, MEDIA, SOCIAL};
        }

        static {
            Kind[] $values = $values();
            $VALUES = $values;
            $ENTRIES = AbstractC12295c.m19540q($values);
        }

        private Kind(String str, int i8) {
        }

        public static InterfaceC3207a getEntries() {
            return $ENTRIES;
        }

        public static Kind valueOf(String str) {
            return (Kind) Enum.valueOf(Kind.class, str);
        }

        public static Kind[] values() {
            return (Kind[]) $VALUES.clone();
        }
    }

    public AppNotification(int i8, Kind kind, long j8, String str, String str2, String str3, Integer num, Integer num2, String str4, String str5, boolean z8) {
        AbstractC5444k.m9028h(kind, "kind");
        AbstractC5444k.m9028h(str, "title");
        this.f26541id = i8;
        this.kind = kind;
        this.createdAt = j8;
        this.title = str;
        this.badge = str2;
        this.detail = str3;
        this.episode = num;
        this.mediaId = num2;
        this.image = str4;
        this.banner = str5;
        this.unread = z8;
    }

    public static /* synthetic */ AppNotification copy$default(AppNotification appNotification, int i8, Kind kind, long j8, String str, String str2, String str3, Integer num, Integer num2, String str4, String str5, boolean z8, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            i8 = appNotification.f26541id;
        }
        if ((i9 & 2) != 0) {
            kind = appNotification.kind;
        }
        if ((i9 & 4) != 0) {
            j8 = appNotification.createdAt;
        }
        if ((i9 & 8) != 0) {
            str = appNotification.title;
        }
        if ((i9 & 16) != 0) {
            str2 = appNotification.badge;
        }
        if ((i9 & 32) != 0) {
            str3 = appNotification.detail;
        }
        if ((i9 & 64) != 0) {
            num = appNotification.episode;
        }
        if ((i9 & 128) != 0) {
            num2 = appNotification.mediaId;
        }
        if ((i9 & 256) != 0) {
            str4 = appNotification.image;
        }
        if ((i9 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) != 0) {
            str5 = appNotification.banner;
        }
        if ((i9 & 1024) != 0) {
            z8 = appNotification.unread;
        }
        String str6 = str5;
        boolean z9 = z8;
        Integer num3 = num2;
        String str7 = str4;
        long j9 = j8;
        return appNotification.copy(i8, kind, j9, str, str2, str3, num, num3, str7, str6, z9);
    }

    public final int component1() {
        return this.f26541id;
    }

    public final String component10() {
        return this.banner;
    }

    public final boolean component11() {
        return this.unread;
    }

    public final Kind component2() {
        return this.kind;
    }

    public final long component3() {
        return this.createdAt;
    }

    public final String component4() {
        return this.title;
    }

    public final String component5() {
        return this.badge;
    }

    public final String component6() {
        return this.detail;
    }

    public final Integer component7() {
        return this.episode;
    }

    public final Integer component8() {
        return this.mediaId;
    }

    public final String component9() {
        return this.image;
    }

    public final AppNotification copy(int i8, Kind kind, long j8, String str, String str2, String str3, Integer num, Integer num2, String str4, String str5, boolean z8) {
        AbstractC5444k.m9028h(kind, "kind");
        AbstractC5444k.m9028h(str, "title");
        return new AppNotification(i8, kind, j8, str, str2, str3, num, num2, str4, str5, z8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppNotification)) {
            return false;
        }
        AppNotification appNotification = (AppNotification) obj;
        return this.f26541id == appNotification.f26541id && this.kind == appNotification.kind && this.createdAt == appNotification.createdAt && AbstractC5444k.m9023c(this.title, appNotification.title) && AbstractC5444k.m9023c(this.badge, appNotification.badge) && AbstractC5444k.m9023c(this.detail, appNotification.detail) && AbstractC5444k.m9023c(this.episode, appNotification.episode) && AbstractC5444k.m9023c(this.mediaId, appNotification.mediaId) && AbstractC5444k.m9023c(this.image, appNotification.image) && AbstractC5444k.m9023c(this.banner, appNotification.banner) && this.unread == appNotification.unread;
    }

    public final String getBadge() {
        return this.badge;
    }

    public final String getBanner() {
        return this.banner;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final String getDetail() {
        return this.detail;
    }

    public final Integer getEpisode() {
        return this.episode;
    }

    public final int getId() {
        return this.f26541id;
    }

    public final String getImage() {
        return this.image;
    }

    public final Kind getKind() {
        return this.kind;
    }

    public final Integer getMediaId() {
        return this.mediaId;
    }

    public final String getTitle() {
        return this.title;
    }

    public final boolean getUnread() {
        return this.unread;
    }

    public int hashCode() {
        int hashCode = (this.kind.hashCode() + (this.f26541id * 31)) * 31;
        long j8 = this.createdAt;
        int m503d = AbstractC0203L.m503d((hashCode + ((int) (j8 ^ (j8 >>> 32)))) * 31, 31, this.title);
        String str = this.badge;
        int hashCode2 = (m503d + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.detail;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.episode;
        int hashCode4 = (hashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.mediaId;
        int hashCode5 = (hashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str3 = this.image;
        int hashCode6 = (hashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.banner;
        return ((hashCode6 + (str4 != null ? str4.hashCode() : 0)) * 31) + (this.unread ? 1231 : 1237);
    }

    public String toString() {
        int i8 = this.f26541id;
        Kind kind = this.kind;
        long j8 = this.createdAt;
        String str = this.title;
        String str2 = this.badge;
        String str3 = this.detail;
        Integer num = this.episode;
        Integer num2 = this.mediaId;
        String str4 = this.image;
        String str5 = this.banner;
        boolean z8 = this.unread;
        StringBuilder sb = new StringBuilder("AppNotification(id=");
        sb.append(i8);
        sb.append(", kind=");
        sb.append(kind);
        sb.append(", createdAt=");
        sb.append(j8);
        sb.append(", title=");
        sb.append(str);
        AbstractC0203L.m525z(sb, ", badge=", str2, ", detail=", str3);
        sb.append(", episode=");
        sb.append(num);
        sb.append(", mediaId=");
        sb.append(num2);
        AbstractC0203L.m525z(sb, ", image=", str4, ", banner=", str5);
        sb.append(", unread=");
        sb.append(z8);
        sb.append(")");
        return sb.toString();
    }
}
