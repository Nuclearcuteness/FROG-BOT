package p039E4;

import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: E4.V */
/* loaded from: classes3.dex */
public final class C0818V {

    /* renamed from: a */
    public final int f2960a;

    /* renamed from: b */
    public final String f2961b;

    /* renamed from: c */
    public final int f2962c;

    /* renamed from: d */
    public final String f2963d;

    public C0818V(int i8, int i9, String str, String str2) {
        this.f2960a = i8;
        this.f2961b = str;
        this.f2962c = i9;
        this.f2963d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0818V)) {
            return false;
        }
        C0818V c0818v = (C0818V) obj;
        return this.f2960a == c0818v.f2960a && AbstractC5444k.m9023c(this.f2961b, c0818v.f2961b) && this.f2962c == c0818v.f2962c && AbstractC5444k.m9023c(this.f2963d, c0818v.f2963d);
    }

    public final int hashCode() {
        return this.f2963d.hashCode() + ((AbstractC0203L.m503d(this.f2960a * 31, 31, this.f2961b) + this.f2962c) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MalImportEntry(malId=");
        sb.append(this.f2960a);
        sb.append(", title=");
        sb.append(this.f2961b);
        sb.append(", watchedEpisodes=");
        sb.append(this.f2962c);
        sb.append(", status=");
        return AbstractC5147m.m8448s(sb, this.f2963d, ")");
    }
}
