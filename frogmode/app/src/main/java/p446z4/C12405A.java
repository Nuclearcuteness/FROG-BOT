package p446z4;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p414v7.AbstractC11572P;

/* renamed from: z4.A */
/* loaded from: classes3.dex */
public final class C12405A {
    public static final C12462z Companion = new C12462z();

    /* renamed from: a */
    public final String f52366a;

    /* renamed from: b */
    public final String f52367b;

    public /* synthetic */ C12405A(String str, int i8, String str2) {
        if (3 != (i8 & 3)) {
            AbstractC11572P.m18854e(i8, 3, C12461y.INSTANCE.getDescriptor());
            throw null;
        }
        this.f52366a = str;
        this.f52367b = str2;
    }

    /* renamed from: a */
    public final String m19651a() {
        return this.f52366a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12405A)) {
            return false;
        }
        C12405A c12405a = (C12405A) obj;
        return AbstractC5444k.m9023c(this.f52366a, c12405a.f52366a) && AbstractC5444k.m9023c(this.f52367b, c12405a.f52367b);
    }

    public final int hashCode() {
        return this.f52367b.hashCode() + (this.f52366a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OpenSubtitlesCredentials(username=");
        sb.append(this.f52366a);
        sb.append(", password=");
        return AbstractC5147m.m8448s(sb, this.f52367b, ")");
    }

    public C12405A(String str, String str2) {
        AbstractC5444k.m9028h(str, "username");
        AbstractC5444k.m9028h(str2, "password");
        this.f52366a = str;
        this.f52367b = str2;
    }
}
