package p091K4;

import p195W6.AbstractC5444k;
import p414v7.AbstractC11572P;

/* renamed from: K4.I9 */
/* loaded from: classes3.dex */
public final class C2115I9 {
    public static final C2101H9 Companion = new C2101H9();

    /* renamed from: a */
    public final String f7667a;

    /* renamed from: b */
    public final Integer f7668b;

    public /* synthetic */ C2115I9(int i8, Integer num, String str) {
        if (1 != (i8 & 1)) {
            AbstractC11572P.m18854e(i8, 1, C2087G9.INSTANCE.getDescriptor());
            throw null;
        }
        this.f7667a = str;
        if ((i8 & 2) == 0) {
            this.f7668b = null;
        } else {
            this.f7668b = num;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2115I9)) {
            return false;
        }
        C2115I9 c2115i9 = (C2115I9) obj;
        return AbstractC5444k.m9023c(this.f7667a, c2115i9.f7667a) && AbstractC5444k.m9023c(this.f7668b, c2115i9.f7668b);
    }

    public final int hashCode() {
        int hashCode = this.f7667a.hashCode() * 31;
        Integer num = this.f7668b;
        return hashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "OnePaceFile(id=" + this.f7667a + ", resolution=" + this.f7668b + ")";
    }

    public C2115I9(String str, Integer num) {
        this.f7667a = str;
        this.f7668b = num;
    }
}
