package p172U1;

import java.util.Collections;
import java.util.List;
import p199X1.AbstractC5617G;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8367u;

/* renamed from: U1.r0 */
/* loaded from: classes3.dex */
public final class C4710r0 {

    /* renamed from: c */
    public static final String f18494c;

    /* renamed from: d */
    public static final String f18495d;

    /* renamed from: a */
    public final C4708q0 f18496a;

    /* renamed from: b */
    public final AbstractC8318Q f18497b;

    static {
        String str = AbstractC5617G.f22445a;
        f18494c = Integer.toString(0, 36);
        f18495d = Integer.toString(1, 36);
    }

    public C4710r0(C4708q0 c4708q0, int i8) {
        this(c4708q0, AbstractC8318Q.m13924t(Integer.valueOf(i8)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C4710r0.class == obj.getClass()) {
            C4710r0 c4710r0 = (C4710r0) obj;
            if (this.f18496a.equals(c4710r0.f18496a)) {
                AbstractC8318Q abstractC8318Q = this.f18497b;
                abstractC8318Q.getClass();
                if (AbstractC8367u.m13983l(abstractC8318Q, c4710r0.f18497b)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.f18497b.hashCode() * 31) + this.f18496a.hashCode();
    }

    public C4710r0(C4708q0 c4708q0, List list) {
        if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= c4708q0.f18449a)) {
            throw new IndexOutOfBoundsException();
        }
        this.f18496a = c4708q0;
        this.f18497b = AbstractC8318Q.m13922p(list);
    }
}
