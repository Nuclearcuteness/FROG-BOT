package p125O4;

import p195W6.AbstractC5444k;
import p279g2.C7402D;
import p322k7.AbstractC9502Z;
import p322k7.C9497U;
import p322k7.C9528m0;

/* renamed from: O4.f */
/* loaded from: classes3.dex */
public abstract class AbstractC3378f {

    /* renamed from: a */
    public static final C9528m0 f12200a;

    /* renamed from: b */
    public static final C9497U f12201b;

    /* renamed from: c */
    public static C7402D f12202c;

    static {
        C9528m0 m15748b = AbstractC9502Z.m15748b(null);
        f12200a = m15748b;
        f12201b = new C9497U(m15748b);
    }

    /* renamed from: a */
    public static void m6069a(C7402D c7402d) {
        AbstractC5444k.m9028h(c7402d, "player");
        c7402d.m12789Z0(new C3373e(c7402d));
    }

    /* renamed from: b */
    public static void m6070b(C7402D c7402d) {
        AbstractC5444k.m9028h(c7402d, "player");
        if (f12202c == c7402d) {
            f12202c = null;
            f12200a.m15772i(null);
        }
    }

    /* renamed from: c */
    public static C9497U m6071c() {
        return f12201b;
    }
}
