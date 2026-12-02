package p191W2;

import java.util.Arrays;
import p008B.AbstractC0203L;

/* renamed from: W2.b */
/* loaded from: classes3.dex */
public final class C5223b extends AbstractC5230i {

    /* renamed from: b */
    public final byte[] f21046b;

    public C5223b(String str, byte[] bArr) {
        super(str);
        this.f21046b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C5223b.class == obj.getClass()) {
            C5223b c5223b = (C5223b) obj;
            if (this.f21070a.equals(c5223b.f21070a) && Arrays.equals(this.f21046b, c5223b.f21046b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f21046b) + AbstractC0203L.m503d(527, 31, this.f21070a);
    }
}
