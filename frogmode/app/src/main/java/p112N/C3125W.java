package p112N;

import p271f3.AbstractC7166j;
import p359p0.C10548x;
import p395t2.AbstractC10980c;

/* renamed from: N.W */
/* loaded from: classes.dex */
public final class C3125W {

    /* renamed from: a */
    public final long f11197a;

    /* renamed from: b */
    public final long f11198b;

    public C3125W(long j8, long j9) {
        this.f11197a = j8;
        this.f11198b = j9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3125W)) {
            return false;
        }
        C3125W c3125w = (C3125W) obj;
        return C10548x.m17062d(this.f11197a, c3125w.f11197a) && C10548x.m17062d(this.f11198b, c3125w.f11198b);
    }

    public final int hashCode() {
        int i8 = C10548x.f44722j;
        return AbstractC7166j.m12518l(this.f11198b) + (AbstractC7166j.m12518l(this.f11197a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SelectionColors(selectionHandleColor=");
        AbstractC10980c.m17934p(this.f11197a, ", selectionBackgroundColor=", sb);
        sb.append((Object) C10548x.m17068j(this.f11198b));
        sb.append(')');
        return sb.toString();
    }
}
