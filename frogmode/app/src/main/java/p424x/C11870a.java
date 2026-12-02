package p424x;

import p271f3.AbstractC7166j;
import p359p0.C10548x;
import p395t2.AbstractC10980c;

/* renamed from: x.a */
/* loaded from: classes3.dex */
public final class C11870a {

    /* renamed from: a */
    public final long f50185a;

    /* renamed from: b */
    public final long f50186b;

    /* renamed from: c */
    public final long f50187c;

    /* renamed from: d */
    public final long f50188d;

    /* renamed from: e */
    public final long f50189e;

    public C11870a(long j8, long j9, long j10, long j11, long j12) {
        this.f50185a = j8;
        this.f50186b = j9;
        this.f50187c = j10;
        this.f50188d = j11;
        this.f50189e = j12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C11870a)) {
            return false;
        }
        C11870a c11870a = (C11870a) obj;
        return C10548x.m17062d(this.f50185a, c11870a.f50185a) && C10548x.m17062d(this.f50186b, c11870a.f50186b) && C10548x.m17062d(this.f50187c, c11870a.f50187c) && C10548x.m17062d(this.f50188d, c11870a.f50188d) && C10548x.m17062d(this.f50189e, c11870a.f50189e);
    }

    public final int hashCode() {
        int i8 = C10548x.f44722j;
        return AbstractC7166j.m12518l(this.f50189e) + AbstractC10980c.m17929k(AbstractC10980c.m17929k(AbstractC10980c.m17929k(AbstractC7166j.m12518l(this.f50185a) * 31, this.f50186b, 31), this.f50187c, 31), this.f50188d, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ContextMenuColors(backgroundColor=");
        AbstractC10980c.m17934p(this.f50185a, ", textColor=", sb);
        AbstractC10980c.m17934p(this.f50186b, ", iconColor=", sb);
        AbstractC10980c.m17934p(this.f50187c, ", disabledTextColor=", sb);
        AbstractC10980c.m17934p(this.f50188d, ", disabledIconColor=", sb);
        sb.append((Object) C10548x.m17068j(this.f50189e));
        sb.append(')');
        return sb.toString();
    }
}
