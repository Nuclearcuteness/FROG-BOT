package p066H4;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p414v7.AbstractC11572P;

/* renamed from: H4.c */
/* loaded from: classes3.dex */
public final class C1450c {
    public static final C1449b Companion = new C1449b();

    /* renamed from: a */
    public final String f5076a;

    /* renamed from: b */
    public final String f5077b;

    public /* synthetic */ C1450c(String str, int i8, String str2) {
        if (3 != (i8 & 3)) {
            AbstractC11572P.m18854e(i8, 3, C1448a.INSTANCE.getDescriptor());
            throw null;
        }
        this.f5076a = str;
        this.f5077b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1450c)) {
            return false;
        }
        C1450c c1450c = (C1450c) obj;
        return AbstractC5444k.m9023c(this.f5076a, c1450c.f5076a) && AbstractC5444k.m9023c(this.f5077b, c1450c.f5077b);
    }

    public final int hashCode() {
        return this.f5077b.hashCode() + (this.f5076a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AvatarChoice(name=");
        sb.append(this.f5076a);
        sb.append(", url=");
        return AbstractC5147m.m8448s(sb, this.f5077b, ")");
    }

    public C1450c(String str, String str2) {
        AbstractC5444k.m9028h(str, "name");
        AbstractC5444k.m9028h(str2, "url");
        this.f5076a = str;
        this.f5077b = str2;
    }
}
