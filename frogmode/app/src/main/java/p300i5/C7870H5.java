package p300i5;

import com.anilili.data.model.SourceVariant;
import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;

/* renamed from: i5.H5 */
/* loaded from: classes3.dex */
public final class C7870H5 {

    /* renamed from: a */
    public final double f32421a;

    /* renamed from: b */
    public final String f32422b;

    /* renamed from: c */
    public final SourceVariant f32423c;

    /* renamed from: d */
    public final int f32424d;

    public C7870H5(double d8, int i8, SourceVariant sourceVariant, String str) {
        AbstractC5444k.m9028h(str, "provider");
        AbstractC5444k.m9028h(sourceVariant, "variant");
        this.f32421a = d8;
        this.f32422b = str;
        this.f32423c = sourceVariant;
        this.f32424d = i8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7870H5)) {
            return false;
        }
        C7870H5 c7870h5 = (C7870H5) obj;
        return Double.compare(this.f32421a, c7870h5.f32421a) == 0 && AbstractC5444k.m9023c(this.f32422b, c7870h5.f32422b) && this.f32423c == c7870h5.f32423c && this.f32424d == c7870h5.f32424d;
    }

    public final int hashCode() {
        long doubleToLongBits = Double.doubleToLongBits(this.f32421a);
        return ((this.f32423c.hashCode() + AbstractC0203L.m503d(((int) (doubleToLongBits ^ (doubleToLongBits >>> 32))) * 31, 31, this.f32422b)) * 31) + this.f32424d;
    }

    public final String toString() {
        return "SkipLookupKey(episode=" + this.f32421a + ", provider=" + this.f32422b + ", variant=" + this.f32423c + ", durationSeconds=" + this.f32424d + ")";
    }
}
