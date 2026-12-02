package p091K4;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: K4.E6 */
/* loaded from: classes3.dex */
public final class C2056E6 {
    public static final C2042D6 Companion = new C2042D6();

    /* renamed from: a */
    public final String f7473a;

    public /* synthetic */ C2056E6(int i8, String str) {
        if ((i8 & 1) == 0) {
            this.f7473a = "";
        } else {
            this.f7473a = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2056E6) && AbstractC5444k.m9023c(this.f7473a, ((C2056E6) obj).f7473a);
    }

    public final int hashCode() {
        return this.f7473a.hashCode();
    }

    public final String toString() {
        return AbstractC5147m.m8448s(new StringBuilder("PoolToken(t="), this.f7473a, ")");
    }
}
