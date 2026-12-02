package p170U;

import p129P.AbstractC3487a;
import p244c1.C6455j;
import p244c1.EnumC6458m;
import p295i0.C7726e;

/* renamed from: U.Y */
/* loaded from: classes3.dex */
public final class C4612Y implements InterfaceC4594F {

    /* renamed from: a */
    public final C7726e f17890a;

    public C4612Y(C7726e c7726e) {
        this.f17890a = c7726e;
    }

    @Override // p170U.InterfaceC4594F
    /* renamed from: a */
    public final int mo7669a(C6455j c6455j, long j8, int i8, EnumC6458m enumC6458m) {
        int i9 = (int) (j8 >> 32);
        if (i8 >= i9) {
            return Math.round((1 + (enumC6458m != EnumC6458m.f25999m ? 0.0f * (-1) : 0.0f)) * ((i9 - i8) / 2.0f));
        }
        return AbstractC3487a.m6301E(this.f17890a.mo13354a(i8, i9, enumC6458m), 0, i9 - i8);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C4612Y) {
            return this.f17890a.equals(((C4612Y) obj).f17890a);
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f17890a.f31613a) * 31;
    }

    public final String toString() {
        return "Horizontal(alignment=" + this.f17890a + ", margin=0)";
    }
}
