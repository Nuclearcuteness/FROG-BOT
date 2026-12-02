package p320k5;

import p166T3.C4494J;
import p195W6.AbstractC5444k;

/* renamed from: k5.T6 */
/* loaded from: classes3.dex */
public final class C9171T6 {

    /* renamed from: a */
    public final C9462y6 f38577a;

    /* renamed from: b */
    public final C4494J f38578b;

    public C9171T6(C9462y6 c9462y6, C4494J c4494j) {
        this.f38577a = c9462y6;
        this.f38578b = c4494j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9171T6)) {
            return false;
        }
        C9171T6 c9171t6 = (C9171T6) obj;
        return AbstractC5444k.m9023c(this.f38577a, c9171t6.f38577a) && AbstractC5444k.m9023c(this.f38578b, c9171t6.f38578b);
    }

    public final int hashCode() {
        return this.f38578b.hashCode() + (this.f38577a.hashCode() * 31);
    }

    public final String toString() {
        return "OfflineTransfer(request=" + this.f38577a + ", work=" + this.f38578b + ")";
    }
}
