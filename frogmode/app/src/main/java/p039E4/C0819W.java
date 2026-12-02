package p039E4;

import p008B.AbstractC0203L;

/* renamed from: E4.W */
/* loaded from: classes3.dex */
public final class C0819W {

    /* renamed from: a */
    public final int f2964a;

    /* renamed from: b */
    public final int f2965b;

    /* renamed from: c */
    public final int f2966c;

    /* renamed from: d */
    public final int f2967d;

    public C0819W(int i8, int i9, int i10, int i11) {
        this.f2964a = i8;
        this.f2965b = i9;
        this.f2966c = i10;
        this.f2967d = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0819W)) {
            return false;
        }
        C0819W c0819w = (C0819W) obj;
        return this.f2964a == c0819w.f2964a && this.f2965b == c0819w.f2965b && this.f2966c == c0819w.f2966c && this.f2967d == c0819w.f2967d;
    }

    public final int hashCode() {
        return (((((this.f2964a * 31) + this.f2965b) * 31) + this.f2966c) * 31) + this.f2967d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MalImportSummary(totalEntries=");
        sb.append(this.f2964a);
        sb.append(", added=");
        sb.append(this.f2965b);
        sb.append(", alreadySaved=");
        sb.append(this.f2966c);
        sb.append(", unmatched=");
        return AbstractC0203L.m514o(sb, this.f2967d, ")");
    }
}
