package p091K4;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p414v7.AbstractC11572P;

/* renamed from: K4.a2 */
/* loaded from: classes3.dex */
public final class C2352a2 {
    public static final C2338Z1 Companion = new C2338Z1();

    /* renamed from: a */
    public final String f8462a;

    public /* synthetic */ C2352a2(int i8, String str) {
        if (1 == (i8 & 1)) {
            this.f8462a = str;
        } else {
            AbstractC11572P.m18854e(i8, 1, C2325Y1.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2352a2) && AbstractC5444k.m9023c(this.f8462a, ((C2352a2) obj).f8462a);
    }

    public final int hashCode() {
        return this.f8462a.hashCode();
    }

    public final String toString() {
        return AbstractC5147m.m8448s(new StringBuilder("SearchQuery(q="), this.f8462a, ")");
    }

    public C2352a2(String str) {
        AbstractC5444k.m9028h(str, "q");
        this.f8462a = str;
    }
}
