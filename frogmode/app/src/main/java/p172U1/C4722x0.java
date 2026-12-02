package p172U1;

import p199X1.AbstractC5617G;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8367u;
import p301i6.C8316O;
import p301i6.C8354n0;

/* renamed from: U1.x0 */
/* loaded from: classes3.dex */
public final class C4722x0 {

    /* renamed from: b */
    public static final C4722x0 f18706b;

    /* renamed from: c */
    public static final String f18707c;

    /* renamed from: a */
    public final AbstractC8318Q f18708a;

    static {
        C8316O c8316o = AbstractC8318Q.f35904n;
        f18706b = new C4722x0(C8354n0.f35980q);
        String str = AbstractC5617G.f22445a;
        f18707c = Integer.toString(0, 36);
    }

    public C4722x0(AbstractC8318Q abstractC8318Q) {
        this.f18708a = AbstractC8318Q.m13922p(abstractC8318Q);
    }

    /* renamed from: a */
    public final boolean m7822a(int i8) {
        int i9 = 0;
        while (true) {
            AbstractC8318Q abstractC8318Q = this.f18708a;
            if (i9 >= abstractC8318Q.size()) {
                return false;
            }
            C4720w0 c4720w0 = (C4720w0) abstractC8318Q.get(i9);
            if (c4720w0.m7819b() && c4720w0.f18698b.f18451c == i8) {
                return true;
            }
            i9++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4722x0.class != obj.getClass()) {
            return false;
        }
        AbstractC8318Q abstractC8318Q = this.f18708a;
        abstractC8318Q.getClass();
        return AbstractC8367u.m13983l(abstractC8318Q, ((C4722x0) obj).f18708a);
    }

    public final int hashCode() {
        return this.f18708a.hashCode();
    }
}
