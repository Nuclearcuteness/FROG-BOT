package p300i5;

import java.util.ArrayList;

/* renamed from: i5.V */
/* loaded from: classes3.dex */
public final class C7995V {

    /* renamed from: a */
    public final String f33525a;

    /* renamed from: b */
    public final boolean f33526b;

    /* renamed from: c */
    public final int f33527c;

    /* renamed from: d */
    public final ArrayList f33528d;

    public C7995V(String str, boolean z8, int i8, ArrayList arrayList) {
        this.f33525a = str;
        this.f33526b = z8;
        this.f33527c = i8;
        this.f33528d = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7995V)) {
            return false;
        }
        C7995V c7995v = (C7995V) obj;
        return this.f33525a.equals(c7995v.f33525a) && this.f33526b == c7995v.f33526b && this.f33527c == c7995v.f33527c && this.f33528d.equals(c7995v.f33528d);
    }

    public final int hashCode() {
        return this.f33528d.hashCode() + (((((this.f33525a.hashCode() * 31) + (this.f33526b ? 1231 : 1237)) * 31) + this.f33527c) * 31);
    }

    public final String toString() {
        return "EmbedPageQuality(engine=" + this.f33525a + ", autoSupported=" + this.f33526b + ", current=" + this.f33527c + ", levels=" + this.f33528d + ")";
    }
}
