package p162T;

import p271f3.AbstractC7166j;
import p359p0.C10548x;

/* renamed from: T.f2 */
/* loaded from: classes.dex */
public final class C4357f2 {

    /* renamed from: a */
    public final long f16662a = C10548x.f44721i;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C4357f2) {
            return C10548x.m17062d(this.f16662a, ((C4357f2) obj).f16662a);
        }
        return false;
    }

    public final int hashCode() {
        int i8 = C10548x.f44722j;
        return AbstractC7166j.m12518l(this.f16662a) * 31;
    }

    public final String toString() {
        return "RippleConfiguration(color=" + ((Object) C10548x.m17068j(this.f16662a)) + ", rippleAlpha=null)";
    }
}
