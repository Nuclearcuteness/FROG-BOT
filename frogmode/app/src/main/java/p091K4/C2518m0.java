package p091K4;

import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;

/* renamed from: K4.m0 */
/* loaded from: classes3.dex */
public final class C2518m0 {

    /* renamed from: a */
    public final int f9087a;

    /* renamed from: b */
    public final String f9088b;

    /* renamed from: c */
    public final String f9089c;

    /* renamed from: d */
    public final Integer f9090d;

    public C2518m0(int i8, String str, String str2, Integer num) {
        this.f9087a = i8;
        this.f9088b = str;
        this.f9089c = str2;
        this.f9090d = num;
    }

    /* renamed from: a */
    public final int m4741a() {
        return this.f9087a;
    }

    /* renamed from: b */
    public final String m4742b() {
        return this.f9088b;
    }

    /* renamed from: c */
    public final String m4743c() {
        return this.f9089c;
    }

    /* renamed from: d */
    public final Integer m4744d() {
        return this.f9090d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2518m0)) {
            return false;
        }
        C2518m0 c2518m0 = (C2518m0) obj;
        return this.f9087a == c2518m0.f9087a && AbstractC5444k.m9023c(this.f9088b, c2518m0.f9088b) && AbstractC5444k.m9023c(this.f9089c, c2518m0.f9089c) && AbstractC5444k.m9023c(this.f9090d, c2518m0.f9090d);
    }

    public final int hashCode() {
        int m503d = AbstractC0203L.m503d(this.f9087a * 31, 31, this.f9088b);
        String str = this.f9089c;
        int hashCode = (m503d + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.f9090d;
        return hashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "CataloguePost(id=" + this.f9087a + ", title=" + this.f9088b + ", type=" + this.f9089c + ", year=" + this.f9090d + ")";
    }
}
