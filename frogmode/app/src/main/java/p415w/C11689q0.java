package p415w;

import androidx.compose.foundation.layout.AbstractC6075a;
import p008B.C0253r0;
import p195W6.AbstractC5444k;
import p271f3.AbstractC7166j;
import p359p0.AbstractC10513V;
import p359p0.C10548x;
import p395t2.AbstractC10980c;

/* renamed from: w.q0 */
/* loaded from: classes.dex */
public final class C11689q0 {

    /* renamed from: a */
    public final long f49499a;

    /* renamed from: b */
    public final C0253r0 f49500b;

    public C11689q0() {
        long m16895e = AbstractC10513V.m16895e(4284900966L);
        C0253r0 m10190a = AbstractC6075a.m10190a(3, 0.0f);
        this.f49499a = m16895e;
        this.f49500b = m10190a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C11689q0.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        AbstractC5444k.m9026f(obj, "null cannot be cast to non-null type androidx.compose.foundation.OverscrollConfiguration");
        C11689q0 c11689q0 = (C11689q0) obj;
        return C10548x.m17062d(this.f49499a, c11689q0.f49499a) && AbstractC5444k.m9023c(this.f49500b, c11689q0.f49500b);
    }

    public final int hashCode() {
        int i8 = C10548x.f44722j;
        return this.f49500b.hashCode() + (AbstractC7166j.m12518l(this.f49499a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OverscrollConfiguration(glowColor=");
        AbstractC10980c.m17934p(this.f49499a, ", drawPadding=", sb);
        sb.append(this.f49500b);
        sb.append(')');
        return sb.toString();
    }
}
