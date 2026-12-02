package p437y4;

import p195W6.AbstractC5444k;

/* renamed from: y4.b */
/* loaded from: classes3.dex */
public final class C12189b {

    /* renamed from: a */
    public final int f51443a;

    /* renamed from: b */
    public final Integer f51444b;

    public C12189b(int i8, Integer num) {
        this.f51443a = i8;
        this.f51444b = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12189b)) {
            return false;
        }
        C12189b c12189b = (C12189b) obj;
        return this.f51443a == c12189b.f51443a && AbstractC5444k.m9023c(this.f51444b, c12189b.f51444b);
    }

    public final int hashCode() {
        int i8 = this.f51443a * 31;
        Integer num = this.f51444b;
        return i8 + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "AnimeListProgress(progress=" + this.f51443a + ", maxEpisodes=" + this.f51444b + ")";
    }
}
