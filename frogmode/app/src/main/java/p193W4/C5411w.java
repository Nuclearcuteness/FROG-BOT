package p193W4;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p414v7.AbstractC11572P;

/* renamed from: W4.w */
/* loaded from: classes3.dex */
public final class C5411w {
    public static final C5408v Companion = new C5408v();

    /* renamed from: a */
    public final String f22017a;

    /* renamed from: b */
    public final String f22018b;

    public /* synthetic */ C5411w(String str, int i8, String str2) {
        if (3 != (i8 & 3)) {
            AbstractC11572P.m18854e(i8, 3, C5404u.INSTANCE.getDescriptor());
            throw null;
        }
        this.f22017a = str;
        this.f22018b = str2;
    }

    /* renamed from: a */
    public final String m8876a() {
        return this.f22018b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5411w)) {
            return false;
        }
        C5411w c5411w = (C5411w) obj;
        return AbstractC5444k.m9023c(this.f22017a, c5411w.f22017a) && AbstractC5444k.m9023c(this.f22018b, c5411w.f22018b);
    }

    public final int hashCode() {
        return this.f22018b.hashCode() + (this.f22017a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MangaChapter(name=");
        sb.append(this.f22017a);
        sb.append(", url=");
        return AbstractC5147m.m8448s(sb, this.f22018b, ")");
    }

    public C5411w(String str, String str2) {
        AbstractC5444k.m9028h(str, "name");
        AbstractC5444k.m9028h(str2, "url");
        this.f22017a = str;
        this.f22018b = str2;
    }
}
