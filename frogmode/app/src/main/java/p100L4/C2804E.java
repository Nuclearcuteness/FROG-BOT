package p100L4;

import p195W6.AbstractC5444k;
import p395t2.AbstractC10980c;

/* renamed from: L4.E */
/* loaded from: classes3.dex */
public final class C2804E {

    /* renamed from: a */
    public final Integer f9903a;

    /* renamed from: b */
    public final String f9904b;

    /* renamed from: c */
    public final float f9905c;

    /* renamed from: d */
    public final boolean f9906d;

    public C2804E(Integer num, String str, float f8, boolean z8) {
        this.f9903a = num;
        this.f9904b = str;
        this.f9905c = f8;
        this.f9906d = z8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2804E)) {
            return false;
        }
        C2804E c2804e = (C2804E) obj;
        return AbstractC5444k.m9023c(this.f9903a, c2804e.f9903a) && AbstractC5444k.m9023c(this.f9904b, c2804e.f9904b) && Float.compare(this.f9905c, c2804e.f9905c) == 0 && this.f9906d == c2804e.f9906d;
    }

    public final int hashCode() {
        Integer num = this.f9903a;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.f9904b;
        return AbstractC10980c.m17928j(this.f9905c, (hashCode + (str != null ? str.hashCode() : 0)) * 31, 31) + (this.f9906d ? 1231 : 1237);
    }

    public final String toString() {
        return "ProfileLook(accent=" + this.f9903a + ", backdropUrl=" + this.f9904b + ", dim=" + this.f9905c + ", blur=" + this.f9906d + ")";
    }
}
