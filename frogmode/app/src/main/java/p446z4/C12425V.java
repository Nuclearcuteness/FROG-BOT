package p446z4;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p414v7.AbstractC11572P;

/* renamed from: z4.V */
/* loaded from: classes3.dex */
public final class C12425V {
    public static final C12424U Companion = new C12424U();

    /* renamed from: a */
    public final String f52414a;

    /* renamed from: b */
    public final String f52415b;

    public /* synthetic */ C12425V(String str, int i8, String str2) {
        if (3 != (i8 & 3)) {
            AbstractC11572P.m18854e(i8, 3, C12423T.INSTANCE.getDescriptor());
            throw null;
        }
        this.f52414a = str;
        this.f52415b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12425V)) {
            return false;
        }
        C12425V c12425v = (C12425V) obj;
        return AbstractC5444k.m9023c(this.f52414a, c12425v.f52414a) && AbstractC5444k.m9023c(this.f52415b, c12425v.f52415b);
    }

    public final int hashCode() {
        return this.f52415b.hashCode() + (this.f52414a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SimklPendingAuth(state=");
        sb.append(this.f52414a);
        sb.append(", verifier=");
        return AbstractC5147m.m8448s(sb, this.f52415b, ")");
    }

    public C12425V(String str, String str2) {
        this.f52414a = str;
        this.f52415b = str2;
    }
}
