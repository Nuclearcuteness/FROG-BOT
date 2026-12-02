package p159S4;

import com.anilili.data.model.Media;
import p195W6.AbstractC5444k;

/* renamed from: S4.V1 */
/* loaded from: classes3.dex */
public final class C4119V1 {

    /* renamed from: a */
    public final Media f15203a;

    /* renamed from: b */
    public final EnumC4122W1 f15204b;

    /* renamed from: c */
    public final int f15205c;

    /* renamed from: d */
    public final Integer f15206d;

    /* renamed from: e */
    public final String f15207e;

    /* renamed from: f */
    public final boolean f15208f;

    public C4119V1(Media media, EnumC4122W1 enumC4122W1, int i8, Integer num, String str, boolean z8) {
        this.f15203a = media;
        this.f15204b = enumC4122W1;
        this.f15205c = i8;
        this.f15206d = num;
        this.f15207e = str;
        this.f15208f = z8;
    }

    /* renamed from: a */
    public final EnumC4122W1 m7323a() {
        return this.f15204b;
    }

    /* renamed from: b */
    public final Media m7324b() {
        return this.f15203a;
    }

    /* renamed from: c */
    public final int m7325c() {
        return this.f15205c;
    }

    /* renamed from: d */
    public final boolean m7326d() {
        return this.f15208f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4119V1)) {
            return false;
        }
        C4119V1 c4119v1 = (C4119V1) obj;
        return AbstractC5444k.m9023c(this.f15203a, c4119v1.f15203a) && this.f15204b == c4119v1.f15204b && this.f15205c == c4119v1.f15205c && AbstractC5444k.m9023c(this.f15206d, c4119v1.f15206d) && AbstractC5444k.m9023c(this.f15207e, c4119v1.f15207e) && this.f15208f == c4119v1.f15208f;
    }

    public final int hashCode() {
        int hashCode = (((this.f15204b.hashCode() + (this.f15203a.hashCode() * 31)) * 31) + this.f15205c) * 31;
        Integer num = this.f15206d;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.f15207e;
        return ((hashCode2 + (str != null ? str.hashCode() : 0)) * 31) + (this.f15208f ? 1231 : 1237);
    }

    public final String toString() {
        return "WatchOrderEntry(media=" + this.f15203a + ", group=" + this.f15204b + ", position=" + this.f15205c + ", seasonNumber=" + this.f15206d + ", relationLabel=" + this.f15207e + ", isCurrent=" + this.f15208f + ")";
    }
}
