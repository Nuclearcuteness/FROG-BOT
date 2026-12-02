package p074I4;

import p159S4.AbstractC4069E1;

/* renamed from: I4.c */
/* loaded from: classes3.dex */
public final class C1765c {

    /* renamed from: a */
    public final int f6302a;

    /* renamed from: b */
    public final int f6303b;

    /* renamed from: c */
    public final long f6304c;

    public C1765c(int i8, long j8, int i9) {
        this.f6302a = i8;
        this.f6303b = i9;
        this.f6304c = j8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1765c)) {
            return false;
        }
        C1765c c1765c = (C1765c) obj;
        return this.f6302a == c1765c.f6302a && this.f6303b == c1765c.f6303b && this.f6304c == c1765c.f6304c;
    }

    public final int hashCode() {
        int i8 = ((this.f6302a * 31) + this.f6303b) * 31;
        long j8 = this.f6304c;
        return i8 + ((int) (j8 ^ (j8 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlayedTitle(anilistId=");
        sb.append(this.f6302a);
        sb.append(", episodesWatched=");
        sb.append(this.f6303b);
        sb.append(", updatedAtMs=");
        return AbstractC4069E1.m7230p(this.f6304c, ")", sb);
    }
}
