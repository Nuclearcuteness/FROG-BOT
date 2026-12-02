package p069I;

import p195W6.AbstractC5444k;
import p244c1.EnumC6458m;
import p333m0.AbstractC10108l;
import p350o0.C10336f;
import p359p0.AbstractC10510S;
import p359p0.AbstractC10513V;
import p359p0.C10507O;
import p359p0.C10508P;
import p359p0.C10535k;

/* renamed from: I.c */
/* loaded from: classes3.dex */
public final class C1519c extends AbstractC1517a {
    @Override // p069I.AbstractC1517a
    /* renamed from: b */
    public final AbstractC10510S mo3263b(long j8, float f8, float f9, float f10, float f11, EnumC6458m enumC6458m) {
        if (f8 + f9 + f11 + f10 == 0.0f) {
            return new C10508P(AbstractC10108l.m16111N(0L, j8));
        }
        C10535k m16899i = AbstractC10513V.m16899i();
        EnumC6458m enumC6458m2 = EnumC6458m.f25999m;
        float f12 = enumC6458m == enumC6458m2 ? f8 : f9;
        m16899i.m17046d(0.0f, f12);
        m16899i.m17045c(f12, 0.0f);
        if (enumC6458m == enumC6458m2) {
            f8 = f9;
        }
        m16899i.m17045c(C10336f.m16555e(j8) - f8, 0.0f);
        m16899i.m17045c(C10336f.m16555e(j8), f8);
        float f13 = enumC6458m == enumC6458m2 ? f10 : f11;
        m16899i.m17045c(C10336f.m16555e(j8), C10336f.m16552b(j8) - f13);
        m16899i.m17045c(C10336f.m16555e(j8) - f13, C10336f.m16552b(j8));
        if (enumC6458m == enumC6458m2) {
            f10 = f11;
        }
        m16899i.m17045c(f10, C10336f.m16552b(j8));
        m16899i.m17045c(0.0f, C10336f.m16552b(j8) - f10);
        m16899i.m17043a();
        return new C10507O(m16899i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1519c)) {
            return false;
        }
        C1519c c1519c = (C1519c) obj;
        if (!AbstractC5444k.m9023c(this.f5353m, c1519c.f5353m)) {
            return false;
        }
        if (!AbstractC5444k.m9023c(this.f5354n, c1519c.f5354n)) {
            return false;
        }
        if (AbstractC5444k.m9023c(this.f5355o, c1519c.f5355o)) {
            return AbstractC5444k.m9023c(this.f5356p, c1519c.f5356p);
        }
        return false;
    }

    public final int hashCode() {
        return this.f5356p.hashCode() + ((this.f5355o.hashCode() + ((this.f5354n.hashCode() + (this.f5353m.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "CutCornerShape(topStart = " + this.f5353m + ", topEnd = " + this.f5354n + ", bottomEnd = " + this.f5355o + ", bottomStart = " + this.f5356p + ')';
    }
}
