package p057G4;

import java.util.Collection;
import java.util.List;
import p050F6.AbstractC1147p;
import p050F6.C1157z;
import p195W6.AbstractC5444k;
import p322k7.AbstractC9502Z;
import p322k7.C9497U;
import p322k7.C9528m0;

/* renamed from: G4.P */
/* loaded from: classes3.dex */
public abstract class AbstractC1258P {

    /* renamed from: a */
    public static final C9528m0 f4355a;

    /* renamed from: b */
    public static final C9497U f4356b;

    static {
        C9528m0 m15748b = AbstractC9502Z.m15748b(C1157z.f3959m);
        f4355a = m15748b;
        f4356b = new C9497U(m15748b);
    }

    /* renamed from: a */
    public static void m2672a(String str) {
        AbstractC5444k.m9028h(str, "text");
        C1257O c1257o = new C1257O(System.currentTimeMillis(), str);
        C9528m0 c9528m0 = f4355a;
        List m2327m1 = AbstractC1147p.m2327m1(60, AbstractC1147p.m2318d1((Collection) c9528m0.getValue(), c1257o));
        c9528m0.getClass();
        c9528m0.m15773k(null, m2327m1);
    }
}
