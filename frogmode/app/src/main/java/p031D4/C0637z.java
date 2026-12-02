package p031D4;

import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p414v7.AbstractC11572P;

/* renamed from: D4.z */
/* loaded from: classes3.dex */
public final class C0637z {
    public static final C0636y Companion = new C0636y();

    /* renamed from: a */
    public final String f2256a;

    /* renamed from: b */
    public final String f2257b;

    /* renamed from: c */
    public final String f2258c;

    public /* synthetic */ C0637z(int i8, String str, String str2, String str3) {
        if (7 != (i8 & 7)) {
            AbstractC11572P.m18854e(i8, 7, C0635x.INSTANCE.getDescriptor());
            throw null;
        }
        this.f2256a = str;
        this.f2257b = str2;
        this.f2258c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0637z)) {
            return false;
        }
        C0637z c0637z = (C0637z) obj;
        return AbstractC5444k.m9023c(this.f2256a, c0637z.f2256a) && AbstractC5444k.m9023c(this.f2257b, c0637z.f2257b) && AbstractC5444k.m9023c(this.f2258c, c0637z.f2258c);
    }

    public final int hashCode() {
        return this.f2258c.hashCode() + AbstractC0203L.m503d(this.f2256a.hashCode() * 31, 31, this.f2257b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DiscordPendingAuth(state=");
        sb.append(this.f2256a);
        sb.append(", verifier=");
        sb.append(this.f2257b);
        sb.append(", redirectUri=");
        return AbstractC5147m.m8448s(sb, this.f2258c, ")");
    }

    public C0637z(String str, String str2, String str3) {
        AbstractC5444k.m9028h(str3, "redirectUri");
        this.f2256a = str;
        this.f2257b = str2;
        this.f2258c = str3;
    }
}
