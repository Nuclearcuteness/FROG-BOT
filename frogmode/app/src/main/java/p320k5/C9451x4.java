package p320k5;

import p195W6.AbstractC5444k;

/* renamed from: k5.x4 */
/* loaded from: classes3.dex */
public final class C9451x4 {

    /* renamed from: a */
    public final Integer f39918a;

    /* renamed from: b */
    public final Integer f39919b;

    public C9451x4(Integer num, Integer num2) {
        this.f39918a = num;
        this.f39919b = num2;
    }

    /* renamed from: a */
    public final Integer m15691a() {
        return this.f39919b;
    }

    /* renamed from: b */
    public final Integer m15692b() {
        return this.f39918a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9451x4)) {
            return false;
        }
        C9451x4 c9451x4 = (C9451x4) obj;
        return AbstractC5444k.m9023c(this.f39918a, c9451x4.f39918a) && AbstractC5444k.m9023c(this.f39919b, c9451x4.f39919b);
    }

    public final int hashCode() {
        Integer num = this.f39918a;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.f39919b;
        return hashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        return "MangaChapterNeighbors(previous=" + this.f39918a + ", next=" + this.f39919b + ")";
    }
}
