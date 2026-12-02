package p072I2;

import p159S4.AbstractC4069E1;

/* renamed from: I2.D */
/* loaded from: classes3.dex */
public final class C1719D {

    /* renamed from: c */
    public static final C1719D f6114c = new C1719D(0, 0);

    /* renamed from: a */
    public final long f6115a;

    /* renamed from: b */
    public final long f6116b;

    public C1719D(long j8, long j9) {
        this.f6115a = j8;
        this.f6116b = j9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1719D.class == obj.getClass()) {
            C1719D c1719d = (C1719D) obj;
            if (this.f6115a == c1719d.f6115a && this.f6116b == c1719d.f6116b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.f6115a) * 31) + ((int) this.f6116b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[timeUs=");
        sb.append(this.f6115a);
        sb.append(", position=");
        return AbstractC4069E1.m7230p(this.f6116b, "]", sb);
    }
}
