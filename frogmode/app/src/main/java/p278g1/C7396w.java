package p278g1;

import fr.acinq.secp256k1.Secp256k1CFunctions;
import p188W.C5173z;

/* renamed from: g1.w */
/* loaded from: classes3.dex */
public final class C7396w {

    /* renamed from: a */
    public final int f30309a;

    /* renamed from: b */
    public final boolean f30310b;

    /* renamed from: c */
    public final boolean f30311c;

    /* renamed from: d */
    public final boolean f30312d;

    /* renamed from: e */
    public final boolean f30313e;

    public C7396w(int i8) {
        this(1, (i8 & 1) == 0, true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7396w)) {
            return false;
        }
        C7396w c7396w = (C7396w) obj;
        return this.f30309a == c7396w.f30309a && this.f30310b == c7396w.f30310b && this.f30311c == c7396w.f30311c && this.f30312d == c7396w.f30312d && this.f30313e == c7396w.f30313e;
    }

    public final int hashCode() {
        return (((((((((this.f30309a * 31) + (this.f30310b ? 1231 : 1237)) * 31) + (this.f30311c ? 1231 : 1237)) * 31) + (this.f30312d ? 1231 : 1237)) * 31) + (this.f30313e ? 1231 : 1237)) * 31) + 1237;
    }

    public C7396w(int i8, boolean z8, boolean z9) {
        C5173z c5173z = AbstractC7382i.f30265a;
        int i9 = !z8 ? 262152 : 262144;
        i9 = i8 == 2 ? i9 | 8192 : i9;
        i9 = z9 ? i9 : i9 | Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
        boolean z10 = i8 == 1;
        this.f30309a = i9;
        this.f30310b = z10;
        this.f30311c = true;
        this.f30312d = true;
        this.f30313e = true;
    }
}
