package p008B;

import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p395t2.AbstractC10980c;

/* renamed from: B.u0 */
/* loaded from: classes.dex */
public final class C0259u0 {

    /* renamed from: a */
    public float f864a = 0.0f;

    /* renamed from: b */
    public boolean f865b = true;

    /* renamed from: c */
    public AbstractC4759u f866c = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0259u0)) {
            return false;
        }
        C0259u0 c0259u0 = (C0259u0) obj;
        return Float.compare(this.f864a, c0259u0.f864a) == 0 && this.f865b == c0259u0.f865b && AbstractC5444k.m9023c(this.f866c, c0259u0.f866c);
    }

    public final int hashCode() {
        int m17930l = (AbstractC10980c.m17930l(this.f865b) + (Float.floatToIntBits(this.f864a) * 31)) * 31;
        AbstractC4759u abstractC4759u = this.f866c;
        return (m17930l + (abstractC4759u == null ? 0 : abstractC4759u.hashCode())) * 31;
    }

    public final String toString() {
        return "RowColumnParentData(weight=" + this.f864a + ", fill=" + this.f865b + ", crossAxisAlignment=" + this.f866c + ", flowLayoutData=null)";
    }
}
