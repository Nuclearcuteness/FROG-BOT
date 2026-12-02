package p091K4;

import p195W6.AbstractC5444k;
import p414v7.AbstractC11572P;

/* renamed from: K4.G4 */
/* loaded from: classes3.dex */
public final class C2082G4 {
    public static final C2068F4 Companion = new C2068F4();

    /* renamed from: a */
    public final Integer f7570a;

    public /* synthetic */ C2082G4(int i8, Integer num) {
        if (1 == (i8 & 1)) {
            this.f7570a = num;
        } else {
            AbstractC11572P.m18854e(i8, 1, C2054E4.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2082G4) && AbstractC5444k.m9023c(this.f7570a, ((C2082G4) obj).f7570a);
    }

    public final int hashCode() {
        Integer num = this.f7570a;
        if (num == null) {
            return 0;
        }
        return num.hashCode();
    }

    public final String toString() {
        return "CachedMapping(anilistId=" + this.f7570a + ")";
    }

    public C2082G4(Integer num) {
        this.f7570a = num;
    }
}
