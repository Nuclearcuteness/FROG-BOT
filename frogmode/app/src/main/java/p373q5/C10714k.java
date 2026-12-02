package p373q5;

import java.util.Arrays;
import p347n5.C10296b;

/* renamed from: q5.k */
/* loaded from: classes3.dex */
public final class C10714k {

    /* renamed from: a */
    public final C10296b f45635a;

    /* renamed from: b */
    public final byte[] f45636b;

    public C10714k(C10296b c10296b, byte[] bArr) {
        if (c10296b == null) {
            throw new NullPointerException("encoding is null");
        }
        if (bArr == null) {
            throw new NullPointerException("bytes is null");
        }
        this.f45635a = c10296b;
        this.f45636b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10714k)) {
            return false;
        }
        C10714k c10714k = (C10714k) obj;
        if (this.f45635a.equals(c10714k.f45635a)) {
            return Arrays.equals(this.f45636b, c10714k.f45636b);
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f45635a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f45636b);
    }

    public final String toString() {
        return "EncodedPayload{encoding=" + this.f45635a + ", bytes=[...]}";
    }
}
