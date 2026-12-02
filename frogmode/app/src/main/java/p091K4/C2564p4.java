package p091K4;

import p008B.AbstractC0203L;

/* renamed from: K4.p4 */
/* loaded from: classes3.dex */
public final class C2564p4 {

    /* renamed from: a */
    public final int f9243a;

    /* renamed from: b */
    public final int f9244b;

    public C2564p4(int i8, int i9) {
        this.f9243a = i8;
        this.f9244b = i9;
    }

    /* renamed from: a */
    public final int m4793a() {
        return this.f9243a;
    }

    /* renamed from: b */
    public final int m4794b() {
        return this.f9244b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2564p4)) {
            return false;
        }
        C2564p4 c2564p4 = (C2564p4) obj;
        return this.f9243a == c2564p4.f9243a && this.f9244b == c2564p4.f9244b;
    }

    public final int hashCode() {
        return (this.f9243a * 31) + this.f9244b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BabaStreamCrypto(ivLength=");
        sb.append(this.f9243a);
        sb.append(", tagBits=");
        return AbstractC0203L.m514o(sb, this.f9244b, ")");
    }
}
