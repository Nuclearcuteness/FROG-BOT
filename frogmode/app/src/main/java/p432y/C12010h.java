package p432y;

import p052G.C1170e;
import p129P.AbstractC3487a;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7629C;
import p293h7.C7691l;
import p395t2.AbstractC10980c;

/* renamed from: y.h */
/* loaded from: classes.dex */
public final class C12010h {

    /* renamed from: a */
    public final C1170e f50698a;

    /* renamed from: b */
    public final C7691l f50699b;

    public C12010h(C1170e c1170e, C7691l c7691l) {
        this.f50698a = c1170e;
        this.f50699b = c7691l;
    }

    public final String toString() {
        C7691l c7691l = this.f50699b;
        AbstractC10980c.m17935q(c7691l.f31525q.mo3363z(AbstractC7629C.f31441n));
        StringBuilder sb = new StringBuilder("Request@");
        int hashCode = hashCode();
        AbstractC3487a.m6356w(16);
        String num = Integer.toString(hashCode, 16);
        AbstractC5444k.m9027g(num, "toString(this, checkRadix(radix))");
        sb.append(num);
        sb.append("(currentBounds()=");
        sb.append(this.f50698a.mo15a());
        sb.append(", continuation=");
        sb.append(c7691l);
        sb.append(')');
        return sb.toString();
    }
}
