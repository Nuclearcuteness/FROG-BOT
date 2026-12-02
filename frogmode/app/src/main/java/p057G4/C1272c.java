package p057G4;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p414v7.AbstractC11572P;

/* renamed from: G4.c */
/* loaded from: classes3.dex */
public final class C1272c implements InterfaceC1255M {
    public static final C1270b Companion = new C1270b();

    /* renamed from: a */
    public final String f4393a;

    public /* synthetic */ C1272c(int i8, String str) {
        if (1 == (i8 & 1)) {
            this.f4393a = str;
        } else {
            AbstractC11572P.m18854e(i8, 1, C1268a.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1272c) && AbstractC5444k.m9023c(this.f4393a, ((C1272c) obj).f4393a);
    }

    public final int hashCode() {
        return this.f4393a.hashCode();
    }

    public final String toString() {
        return AbstractC5147m.m8448s(new StringBuilder("AniListTokenCredential(token="), this.f4393a, ")");
    }

    public C1272c(String str) {
        AbstractC5444k.m9028h(str, "token");
        this.f4393a = str;
    }
}
