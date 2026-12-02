package p402u2;

import com.google.android.gms.internal.cast.AbstractC6577C;
import java.util.Locale;
import p199X1.AbstractC5617G;

/* renamed from: u2.h */
/* loaded from: classes3.dex */
public final class C11236h {

    /* renamed from: g */
    public static final byte[] f47765g = new byte[0];

    /* renamed from: a */
    public final boolean f47766a;

    /* renamed from: b */
    public final byte f47767b;

    /* renamed from: c */
    public final int f47768c;

    /* renamed from: d */
    public final long f47769d;

    /* renamed from: e */
    public final int f47770e;

    /* renamed from: f */
    public final byte[] f47771f;

    public C11236h(C11235g c11235g) {
        this.f47766a = c11235g.f47759a;
        this.f47767b = c11235g.f47760b;
        this.f47768c = c11235g.f47761c;
        this.f47769d = c11235g.f47762d;
        this.f47770e = c11235g.f47763e;
        this.f47771f = c11235g.f47764f;
    }

    /* renamed from: a */
    public static int m18446a(int i8) {
        return AbstractC6577C.m11696I(i8 + 1);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C11236h.class == obj.getClass()) {
            C11236h c11236h = (C11236h) obj;
            if (this.f47767b == c11236h.f47767b && this.f47768c == c11236h.f47768c && this.f47766a == c11236h.f47766a && this.f47769d == c11236h.f47769d && this.f47770e == c11236h.f47770e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i8 = (((((527 + this.f47767b) * 31) + this.f47768c) * 31) + (this.f47766a ? 1 : 0)) * 31;
        long j8 = this.f47769d;
        return ((i8 + ((int) (j8 ^ (j8 >>> 32)))) * 31) + this.f47770e;
    }

    public final String toString() {
        Object[] objArr = {Byte.valueOf(this.f47767b), Integer.valueOf(this.f47768c), Long.valueOf(this.f47769d), Integer.valueOf(this.f47770e), Boolean.valueOf(this.f47766a)};
        String str = AbstractC5617G.f22445a;
        return String.format(Locale.US, "RtpPacket(payloadType=%d, seq=%d, timestamp=%d, ssrc=%x, marker=%b)", objArr);
    }
}
