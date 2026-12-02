package p162T;

import p244c1.C6450e;
import p395t2.AbstractC10980c;

/* renamed from: T.p3 */
/* loaded from: classes3.dex */
public final class C4408p3 {

    /* renamed from: a */
    public final float f17005a;

    /* renamed from: b */
    public final float f17006b;

    /* renamed from: c */
    public final float f17007c;

    public C4408p3(float f8, float f9, float f10) {
        this.f17005a = f8;
        this.f17006b = f9;
        this.f17007c = f10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4408p3)) {
            return false;
        }
        C4408p3 c4408p3 = (C4408p3) obj;
        return C6450e.m11067b(this.f17005a, c4408p3.f17005a) && C6450e.m11067b(this.f17006b, c4408p3.f17006b) && C6450e.m11067b(this.f17007c, c4408p3.f17007c);
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f17007c) + AbstractC10980c.m17928j(this.f17006b, Float.floatToIntBits(this.f17005a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TabPosition(left=");
        float f8 = this.f17005a;
        sb.append((Object) C6450e.m11068c(f8));
        sb.append(", right=");
        float f9 = this.f17006b;
        sb.append((Object) C6450e.m11068c(f8 + f9));
        sb.append(", width=");
        sb.append((Object) C6450e.m11068c(f9));
        sb.append(", contentWidth=");
        sb.append((Object) C6450e.m11068c(this.f17007c));
        sb.append(')');
        return sb.toString();
    }
}
