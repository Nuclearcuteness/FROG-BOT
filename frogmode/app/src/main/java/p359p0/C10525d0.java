package p359p0;

import p271f3.AbstractC7166j;

/* renamed from: p0.d0 */
/* loaded from: classes.dex */
public final class C10525d0 extends AbstractC10543s {

    /* renamed from: a */
    public final long f44680a;

    public C10525d0(long j8) {
        this.f44680a = j8;
    }

    @Override // p359p0.AbstractC10543s
    /* renamed from: a */
    public final void mo16938a(float f8, long j8, C10533i c10533i) {
        c10533i.m17033c(1.0f);
        long j9 = this.f44680a;
        if (f8 != 1.0f) {
            j9 = C10548x.m17061c(C10548x.m17063e(j9) * f8, j9);
        }
        c10533i.m17035e(j9);
        if (c10533i.f44694c != null) {
            c10533i.m17038h(null);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C10525d0) {
            return C10548x.m17062d(this.f44680a, ((C10525d0) obj).f44680a);
        }
        return false;
    }

    public final int hashCode() {
        int i8 = C10548x.f44722j;
        return AbstractC7166j.m12518l(this.f44680a);
    }

    public final String toString() {
        return "SolidColor(value=" + ((Object) C10548x.m17068j(this.f44680a)) + ')';
    }
}
