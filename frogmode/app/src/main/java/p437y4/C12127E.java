package p437y4;

import com.anilili.data.model.SourceVariant;
import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;

/* renamed from: y4.E */
/* loaded from: classes3.dex */
public final class C12127E {

    /* renamed from: a */
    public final int f51163a;

    /* renamed from: b */
    public final double f51164b;

    /* renamed from: c */
    public final String f51165c;

    /* renamed from: d */
    public final SourceVariant f51166d;

    public C12127E(double d8, int i8, SourceVariant sourceVariant, String str) {
        AbstractC5444k.m9028h(str, "provider");
        AbstractC5444k.m9028h(sourceVariant, "variant");
        this.f51163a = i8;
        this.f51164b = d8;
        this.f51165c = str;
        this.f51166d = sourceVariant;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12127E)) {
            return false;
        }
        C12127E c12127e = (C12127E) obj;
        return this.f51163a == c12127e.f51163a && Double.compare(this.f51164b, c12127e.f51164b) == 0 && AbstractC5444k.m9023c(this.f51165c, c12127e.f51165c) && this.f51166d == c12127e.f51166d;
    }

    public final int hashCode() {
        int i8 = this.f51163a * 31;
        long doubleToLongBits = Double.doubleToLongBits(this.f51164b);
        return this.f51166d.hashCode() + AbstractC0203L.m503d((i8 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)))) * 31, 31, this.f51165c);
    }

    public final String toString() {
        return "PreheatKey(anilistId=" + this.f51163a + ", number=" + this.f51164b + ", provider=" + this.f51165c + ", variant=" + this.f51166d + ")";
    }
}
