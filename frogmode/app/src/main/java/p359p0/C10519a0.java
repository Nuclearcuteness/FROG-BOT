package p359p0;

import p271f3.AbstractC7166j;
import p350o0.C10333c;
import p395t2.AbstractC10980c;

/* renamed from: p0.a0 */
/* loaded from: classes.dex */
public final class C10519a0 {

    /* renamed from: d */
    public static final C10519a0 f44660d = new C10519a0(7, 0);

    /* renamed from: a */
    public final long f44661a;

    /* renamed from: b */
    public final long f44662b;

    /* renamed from: c */
    public final float f44663c;

    public C10519a0(long j8, long j9, float f8) {
        this.f44661a = j8;
        this.f44662b = j9;
        this.f44663c = f8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10519a0)) {
            return false;
        }
        C10519a0 c10519a0 = (C10519a0) obj;
        return C10548x.m17062d(this.f44661a, c10519a0.f44661a) && C10333c.m16530c(this.f44662b, c10519a0.f44662b) && this.f44663c == c10519a0.f44663c;
    }

    public final int hashCode() {
        int i8 = C10548x.f44722j;
        return Float.floatToIntBits(this.f44663c) + ((AbstractC7166j.m12518l(this.f44662b) + (AbstractC7166j.m12518l(this.f44661a) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Shadow(color=");
        AbstractC10980c.m17934p(this.f44661a, ", offset=", sb);
        sb.append((Object) C10333c.m16539l(this.f44662b));
        sb.append(", blurRadius=");
        return AbstractC10980c.m17933o(sb, this.f44663c, ')');
    }

    public /* synthetic */ C10519a0(int i8, long j8) {
        this((i8 & 1) != 0 ? AbstractC10513V.m16895e(4278190080L) : j8, 0L, (i8 & 4) != 0 ? 0.0f : 10.0f);
    }
}
