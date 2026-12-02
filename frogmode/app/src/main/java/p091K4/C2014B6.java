package p091K4;

import java.util.Map;
import p195W6.AbstractC5444k;

/* renamed from: K4.B6 */
/* loaded from: classes3.dex */
public final class C2014B6 {

    /* renamed from: a */
    public final int f7274a;

    /* renamed from: b */
    public final Map f7275b;

    public C2014B6(int i8, Map map) {
        AbstractC5444k.m9028h(map, "local");
        this.f7274a = i8;
        this.f7275b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2014B6)) {
            return false;
        }
        C2014B6 c2014b6 = (C2014B6) obj;
        return this.f7274a == c2014b6.f7274a && AbstractC5444k.m9023c(this.f7275b, c2014b6.f7275b);
    }

    public final int hashCode() {
        return this.f7275b.hashCode() + (this.f7274a * 31);
    }

    public final String toString() {
        return "Numbering(offset=" + this.f7274a + ", local=" + this.f7275b + ")";
    }
}
