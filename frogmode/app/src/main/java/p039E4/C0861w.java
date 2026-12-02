package p039E4;

import p159S4.AbstractC4069E1;

/* renamed from: E4.w */
/* loaded from: classes3.dex */
public final class C0861w {
    public static final C0860v Companion = new C0860v();

    /* renamed from: a */
    public final long f3054a;

    /* renamed from: b */
    public final long f3055b;

    public /* synthetic */ C0861w(int i8, long j8, long j9) {
        if ((i8 & 1) == 0) {
            this.f3054a = 0L;
        } else {
            this.f3054a = j8;
        }
        if ((i8 & 2) == 0) {
            this.f3055b = 0L;
        } else {
            this.f3055b = j9;
        }
    }

    /* renamed from: a */
    public final long m1929a() {
        return this.f3055b;
    }

    /* renamed from: b */
    public final long m1930b() {
        return this.f3054a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0861w)) {
            return false;
        }
        C0861w c0861w = (C0861w) obj;
        return this.f3054a == c0861w.f3054a && this.f3055b == c0861w.f3055b;
    }

    public final int hashCode() {
        long j8 = this.f3054a;
        int i8 = ((int) (j8 ^ (j8 >>> 32))) * 31;
        long j9 = this.f3055b;
        return i8 + ((int) (j9 ^ (j9 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EpisodeResume(positionMs=");
        sb.append(this.f3054a);
        sb.append(", durationMs=");
        return AbstractC4069E1.m7230p(this.f3055b, ")", sb);
    }

    public C0861w(long j8, long j9) {
        this.f3054a = j8;
        this.f3055b = j9;
    }
}
