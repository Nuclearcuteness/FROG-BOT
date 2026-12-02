package p300i5;

import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;

/* renamed from: i5.u2 */
/* loaded from: classes3.dex */
public final class C8243u2 {

    /* renamed from: a */
    public final int f35393a;

    /* renamed from: b */
    public final String f35394b;

    /* renamed from: c */
    public final Integer f35395c;

    public C8243u2(int i8, Integer num, String str) {
        AbstractC5444k.m9028h(str, "label");
        this.f35393a = i8;
        this.f35394b = str;
        this.f35395c = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8243u2)) {
            return false;
        }
        C8243u2 c8243u2 = (C8243u2) obj;
        return this.f35393a == c8243u2.f35393a && AbstractC5444k.m9023c(this.f35394b, c8243u2.f35394b) && AbstractC5444k.m9023c(this.f35395c, c8243u2.f35395c);
    }

    public final int hashCode() {
        int m503d = AbstractC0203L.m503d(this.f35393a * 31, 31, this.f35394b);
        Integer num = this.f35395c;
        return m503d + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "NextSeason(anilistId=" + this.f35393a + ", label=" + this.f35394b + ", afterEpisode=" + this.f35395c + ")";
    }
}
