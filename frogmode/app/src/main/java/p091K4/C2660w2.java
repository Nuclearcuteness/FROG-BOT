package p091K4;

import p195W6.AbstractC5444k;

/* renamed from: K4.w2 */
/* loaded from: classes3.dex */
public final class C2660w2 {

    /* renamed from: a */
    public final C2328Y4 f9522a;

    /* renamed from: b */
    public final String f9523b;

    public C2660w2(C2328Y4 c2328y4, String str) {
        this.f9522a = c2328y4;
        this.f9523b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2660w2)) {
            return false;
        }
        C2660w2 c2660w2 = (C2660w2) obj;
        return AbstractC5444k.m9023c(this.f9522a, c2660w2.f9522a) && AbstractC5444k.m9023c(this.f9523b, c2660w2.f9523b);
    }

    public final int hashCode() {
        return this.f9523b.hashCode() + (this.f9522a.hashCode() * 31);
    }

    public final String toString() {
        return "RememberedAvailability(availability=" + this.f9522a + ", tier=" + this.f9523b + ")";
    }
}
