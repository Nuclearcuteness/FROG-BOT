package p359p0;

import android.graphics.ColorFilter;
import p271f3.AbstractC7166j;
import p395t2.AbstractC10980c;

/* renamed from: p0.o */
/* loaded from: classes.dex */
public final class C10539o extends AbstractC10549y {

    /* renamed from: b */
    public final long f44704b;

    /* renamed from: c */
    public final int f44705c;

    public C10539o(long j8, int i8, ColorFilter colorFilter) {
        super(colorFilter);
        this.f44704b = j8;
        this.f44705c = i8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10539o)) {
            return false;
        }
        C10539o c10539o = (C10539o) obj;
        if (C10548x.m17062d(this.f44704b, c10539o.f44704b)) {
            return this.f44705c == c10539o.f44705c;
        }
        return false;
    }

    public final int hashCode() {
        int i8 = C10548x.f44722j;
        return (AbstractC7166j.m12518l(this.f44704b) * 31) + this.f44705c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BlendModeColorFilter(color=");
        AbstractC10980c.m17934p(this.f44704b, ", blendMode=", sb);
        sb.append((Object) AbstractC10513V.m16887H(this.f44705c));
        sb.append(')');
        return sb.toString();
    }
}
