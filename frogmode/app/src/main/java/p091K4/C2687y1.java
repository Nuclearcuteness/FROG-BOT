package p091K4;

import java.util.List;
import p195W6.AbstractC5444k;

/* renamed from: K4.y1 */
/* loaded from: classes3.dex */
public final class C2687y1 {

    /* renamed from: a */
    public final String f9619a;

    /* renamed from: b */
    public final List f9620b;

    public C2687y1(String str, List list) {
        this.f9619a = str;
        this.f9620b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2687y1)) {
            return false;
        }
        C2687y1 c2687y1 = (C2687y1) obj;
        return AbstractC5444k.m9023c(this.f9619a, c2687y1.f9619a) && AbstractC5444k.m9023c(this.f9620b, c2687y1.f9620b);
    }

    public final int hashCode() {
        return this.f9620b.hashCode() + (this.f9619a.hashCode() * 31);
    }

    public final String toString() {
        return "Entry(slug=" + this.f9619a + ", episodes=" + this.f9620b + ")";
    }
}
