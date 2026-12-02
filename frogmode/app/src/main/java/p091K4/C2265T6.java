package p091K4;

import p195W6.AbstractC5444k;

/* renamed from: K4.T6 */
/* loaded from: classes3.dex */
public final class C2265T6 {
    public static final C2251S6 Companion = new C2251S6();

    /* renamed from: a */
    public final C2224Q6 f8221a;

    public /* synthetic */ C2265T6(int i8, C2224Q6 c2224q6) {
        if ((i8 & 1) == 0) {
            this.f8221a = null;
        } else {
            this.f8221a = c2224q6;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2265T6) && AbstractC5444k.m9023c(this.f8221a, ((C2265T6) obj).f8221a);
    }

    public final int hashCode() {
        C2224Q6 c2224q6 = this.f8221a;
        if (c2224q6 == null) {
            return 0;
        }
        return c2224q6.hashCode();
    }

    public final String toString() {
        return "ShowResponse(data=" + this.f8221a + ")";
    }
}
