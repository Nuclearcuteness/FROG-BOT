package p125O4;

import p195W6.AbstractC5444k;

/* renamed from: O4.z2 */
/* loaded from: classes3.dex */
public final class C3473z2 {

    /* renamed from: a */
    public final String f12583a;

    /* renamed from: b */
    public final int f12584b;

    public C3473z2(String str, int i8) {
        AbstractC5444k.m9028h(str, "provider");
        this.f12583a = str;
        this.f12584b = i8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3473z2)) {
            return false;
        }
        C3473z2 c3473z2 = (C3473z2) obj;
        return AbstractC5444k.m9023c(this.f12583a, c3473z2.f12583a) && this.f12584b == c3473z2.f12584b;
    }

    public final int hashCode() {
        return (this.f12583a.hashCode() * 31) + this.f12584b;
    }

    public final String toString() {
        return "QualityAlternative(provider=" + this.f12583a + ", height=" + this.f12584b + ")";
    }
}
