package p300i5;

import com.anilili.data.model.SourceVariant;
import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;

/* renamed from: i5.V1 */
/* loaded from: classes3.dex */
public final class C7997V1 {

    /* renamed from: a */
    public final double f33534a;

    /* renamed from: b */
    public final String f33535b;

    /* renamed from: c */
    public final SourceVariant f33536c;

    public C7997V1(double d8, String str, SourceVariant sourceVariant) {
        AbstractC5444k.m9028h(str, "provider");
        AbstractC5444k.m9028h(sourceVariant, "variant");
        this.f33534a = d8;
        this.f33535b = str;
        this.f33536c = sourceVariant;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7997V1)) {
            return false;
        }
        C7997V1 c7997v1 = (C7997V1) obj;
        return Double.compare(this.f33534a, c7997v1.f33534a) == 0 && AbstractC5444k.m9023c(this.f33535b, c7997v1.f33535b) && this.f33536c == c7997v1.f33536c;
    }

    public final int hashCode() {
        long doubleToLongBits = Double.doubleToLongBits(this.f33534a);
        return this.f33536c.hashCode() + AbstractC0203L.m503d(((int) (doubleToLongBits ^ (doubleToLongBits >>> 32))) * 31, 31, this.f33535b);
    }

    public final String toString() {
        return "EpisodeSourceKey(episode=" + this.f33534a + ", provider=" + this.f33535b + ", variant=" + this.f33536c + ")";
    }
}
