package p072I2;

import java.util.Arrays;

/* renamed from: I2.H */
/* loaded from: classes3.dex */
public final class C1723H {

    /* renamed from: a */
    public final int f6124a;

    /* renamed from: b */
    public final byte[] f6125b;

    /* renamed from: c */
    public final int f6126c;

    /* renamed from: d */
    public final int f6127d;

    public C1723H(int i8, int i9, int i10, byte[] bArr) {
        this.f6124a = i8;
        this.f6125b = bArr;
        this.f6126c = i9;
        this.f6127d = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1723H.class == obj.getClass()) {
            C1723H c1723h = (C1723H) obj;
            if (this.f6124a == c1723h.f6124a && this.f6126c == c1723h.f6126c && this.f6127d == c1723h.f6127d && Arrays.equals(this.f6125b, c1723h.f6125b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.f6125b) + (this.f6124a * 31)) * 31) + this.f6126c) * 31) + this.f6127d;
    }
}
