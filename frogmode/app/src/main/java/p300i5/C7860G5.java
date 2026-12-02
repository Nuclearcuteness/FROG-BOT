package p300i5;

import p159S4.AbstractC4069E1;

/* renamed from: i5.G5 */
/* loaded from: classes3.dex */
public final class C7860G5 {

    /* renamed from: a */
    public final long f32348a;

    /* renamed from: b */
    public final long f32349b;

    /* renamed from: c */
    public final long f32350c;

    public C7860G5(long j8, long j9, long j10) {
        this.f32348a = j8;
        this.f32349b = j9;
        this.f32350c = j10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7860G5)) {
            return false;
        }
        C7860G5 c7860g5 = (C7860G5) obj;
        return this.f32348a == c7860g5.f32348a && this.f32349b == c7860g5.f32349b && this.f32350c == c7860g5.f32350c;
    }

    public final int hashCode() {
        long j8 = this.f32348a;
        long j9 = this.f32349b;
        int i8 = ((((int) (j8 ^ (j8 >>> 32))) * 31) + ((int) (j9 ^ (j9 >>> 32)))) * 31;
        long j10 = this.f32350c;
        return i8 + ((int) (j10 ^ (j10 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SeekGesture(targetMs=");
        sb.append(this.f32348a);
        sb.append(", deltaMs=");
        sb.append(this.f32349b);
        sb.append(", durationMs=");
        return AbstractC4069E1.m7230p(this.f32350c, ")", sb);
    }
}
