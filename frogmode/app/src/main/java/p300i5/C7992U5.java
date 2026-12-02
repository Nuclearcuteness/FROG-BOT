package p300i5;

import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;

/* renamed from: i5.U5 */
/* loaded from: classes3.dex */
public final class C7992U5 {

    /* renamed from: a */
    public final long f33514a;

    /* renamed from: b */
    public final String f33515b;

    /* renamed from: c */
    public final long f33516c;

    public C7992U5(long j8, long j9, String str) {
        AbstractC5444k.m9028h(str, "text");
        this.f33514a = j8;
        this.f33515b = str;
        this.f33516c = j9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7992U5)) {
            return false;
        }
        C7992U5 c7992u5 = (C7992U5) obj;
        return this.f33514a == c7992u5.f33514a && AbstractC5444k.m9023c(this.f33515b, c7992u5.f33515b) && this.f33516c == c7992u5.f33516c;
    }

    public final int hashCode() {
        long j8 = this.f33514a;
        int m503d = AbstractC0203L.m503d(((int) (j8 ^ (j8 >>> 32))) * 31, 31, this.f33515b);
        long j9 = this.f33516c;
        return m503d + ((int) ((j9 >>> 32) ^ j9));
    }

    public final String toString() {
        return "SubtitleSyncChoice(startMs=" + this.f33514a + ", text=" + this.f33515b + ", delayMs=" + this.f33516c + ")";
    }
}
