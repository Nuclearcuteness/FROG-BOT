package p069I;

import p195W6.AbstractC5444k;
import p244c1.EnumC6458m;
import p316k1.AbstractC8970b;
import p333m0.AbstractC10108l;
import p350o0.C10334d;
import p350o0.C10335e;
import p359p0.AbstractC10510S;
import p359p0.C10508P;
import p359p0.C10509Q;

/* renamed from: I.f */
/* loaded from: classes.dex */
public final class C1522f extends AbstractC1517a {
    @Override // p069I.AbstractC1517a
    /* renamed from: b */
    public final AbstractC10510S mo3263b(long j8, float f8, float f9, float f10, float f11, EnumC6458m enumC6458m) {
        if (f8 + f9 + f10 + f11 == 0.0f) {
            return new C10508P(AbstractC10108l.m16111N(0L, j8));
        }
        C10334d m16111N = AbstractC10108l.m16111N(0L, j8);
        EnumC6458m enumC6458m2 = EnumC6458m.f25999m;
        float f12 = enumC6458m == enumC6458m2 ? f8 : f9;
        long m15017b = AbstractC8970b.m15017b(f12, f12);
        float f13 = enumC6458m == enumC6458m2 ? f9 : f8;
        long m15017b2 = AbstractC8970b.m15017b(f13, f13);
        float f14 = enumC6458m == enumC6458m2 ? f10 : f11;
        long m15017b3 = AbstractC8970b.m15017b(f14, f14);
        float f15 = enumC6458m == enumC6458m2 ? f11 : f10;
        return new C10509Q(new C10335e(m16111N.f44135a, m16111N.f44136b, m16111N.f44137c, m16111N.f44138d, m15017b, m15017b2, m15017b3, AbstractC8970b.m15017b(f15, f15)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1522f)) {
            return false;
        }
        C1522f c1522f = (C1522f) obj;
        if (!AbstractC5444k.m9023c(this.f5353m, c1522f.f5353m)) {
            return false;
        }
        if (!AbstractC5444k.m9023c(this.f5354n, c1522f.f5354n)) {
            return false;
        }
        if (AbstractC5444k.m9023c(this.f5355o, c1522f.f5355o)) {
            return AbstractC5444k.m9023c(this.f5356p, c1522f.f5356p);
        }
        return false;
    }

    public final int hashCode() {
        return this.f5356p.hashCode() + ((this.f5355o.hashCode() + ((this.f5354n.hashCode() + (this.f5353m.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "RoundedCornerShape(topStart = " + this.f5353m + ", topEnd = " + this.f5354n + ", bottomEnd = " + this.f5355o + ", bottomStart = " + this.f5356p + ')';
    }
}
