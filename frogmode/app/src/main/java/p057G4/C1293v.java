package p057G4;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p414v7.AbstractC11572P;

/* renamed from: G4.v */
/* loaded from: classes3.dex */
public final class C1293v implements InterfaceC1255M {
    public static final C1292u Companion = new C1292u();

    /* renamed from: a */
    public final String f4430a;

    public /* synthetic */ C1293v(int i8, String str) {
        if (1 == (i8 & 1)) {
            this.f4430a = str;
        } else {
            AbstractC11572P.m18854e(i8, 1, C1291t.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1293v) && AbstractC5444k.m9023c(this.f4430a, ((C1293v) obj).f4430a);
    }

    public final int hashCode() {
        return this.f4430a.hashCode();
    }

    public final String toString() {
        return AbstractC5147m.m8448s(new StringBuilder("MalCodeCredential(code="), this.f4430a, ")");
    }

    public C1293v(String str) {
        AbstractC5444k.m9028h(str, "code");
        this.f4430a = str;
    }
}
