package p191W2;

import java.util.Arrays;
import p304j$.util.Objects;

/* renamed from: W2.m */
/* loaded from: classes3.dex */
public final class C5234m extends AbstractC5230i {

    /* renamed from: b */
    public final String f21080b;

    /* renamed from: c */
    public final byte[] f21081c;

    public C5234m(String str, byte[] bArr) {
        super("PRIV");
        this.f21080b = str;
        this.f21081c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C5234m.class == obj.getClass()) {
            C5234m c5234m = (C5234m) obj;
            if (Objects.equals(this.f21080b, c5234m.f21080b) && Arrays.equals(this.f21081c, c5234m.f21081c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f21080b;
        return Arrays.hashCode(this.f21081c) + ((527 + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // p191W2.AbstractC5230i
    public final String toString() {
        return this.f21070a + ": owner=" + this.f21080b;
    }
}
