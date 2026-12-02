package p091K4;

import p008B.AbstractC0203L;
import p414v7.AbstractC11572P;

/* renamed from: K4.h8 */
/* loaded from: classes3.dex */
public final class C2456h8 {
    public static final C2442g8 Companion = new C2442g8();

    /* renamed from: a */
    public final int f8898a;

    public /* synthetic */ C2456h8(int i8, int i9) {
        if (1 == (i8 & 1)) {
            this.f8898a = i9;
        } else {
            AbstractC11572P.m18854e(i8, 1, C2428f8.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2456h8) && this.f8898a == ((C2456h8) obj).f8898a;
    }

    public final int hashCode() {
        return this.f8898a;
    }

    public final String toString() {
        return AbstractC0203L.m514o(new StringBuilder("KonohaMappingResponse(anilist_id="), this.f8898a, ")");
    }
}
