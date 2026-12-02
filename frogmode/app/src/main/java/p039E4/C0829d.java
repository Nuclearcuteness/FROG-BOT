package p039E4;

import p008B.AbstractC0203L;

/* renamed from: E4.d */
/* loaded from: classes3.dex */
public final class C0829d {

    /* renamed from: a */
    public final int f2976a;

    /* renamed from: b */
    public final int f2977b;

    public C0829d(int i8, int i9) {
        this.f2976a = i8;
        this.f2977b = i9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0829d)) {
            return false;
        }
        C0829d c0829d = (C0829d) obj;
        return this.f2976a == c0829d.f2976a && this.f2977b == c0829d.f2977b;
    }

    public final int hashCode() {
        return (this.f2976a * 31) + this.f2977b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Delete(anilistId=");
        sb.append(this.f2976a);
        sb.append(", entryId=");
        return AbstractC0203L.m514o(sb, this.f2977b, ")");
    }
}
