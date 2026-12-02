package p091K4;

import p195W6.AbstractC5444k;

/* renamed from: K4.A6 */
/* loaded from: classes3.dex */
public final class C2000A6 {
    public static final C2706z6 Companion = new C2706z6();

    /* renamed from: a */
    public final C2678x6 f7224a;

    public /* synthetic */ C2000A6(int i8, C2678x6 c2678x6) {
        if ((i8 & 1) == 0) {
            this.f7224a = null;
        } else {
            this.f7224a = c2678x6;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2000A6) && AbstractC5444k.m9023c(this.f7224a, ((C2000A6) obj).f7224a);
    }

    public final int hashCode() {
        C2678x6 c2678x6 = this.f7224a;
        if (c2678x6 == null) {
            return 0;
        }
        return c2678x6.f9586a.hashCode();
    }

    public final String toString() {
        return "LinksResponse(data=" + this.f7224a + ")";
    }
}
