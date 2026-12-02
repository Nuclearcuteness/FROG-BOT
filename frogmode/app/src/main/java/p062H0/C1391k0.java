package p062H0;

import java.util.Comparator;
import p195W6.AbstractC5444k;

/* renamed from: H0.k0 */
/* loaded from: classes.dex */
public final class C1391k0 implements Comparator {

    /* renamed from: n */
    public static final C1391k0 f4897n = new C1391k0(0);

    /* renamed from: m */
    public final /* synthetic */ int f4898m;

    public /* synthetic */ C1391k0(int i8) {
        this.f4898m = i8;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f4898m) {
            case 0:
                C1351G c1351g = (C1351G) obj;
                C1351G c1351g2 = (C1351G) obj2;
                int m9029i = AbstractC5444k.m9029i(c1351g2.f4675x, c1351g.f4675x);
                return m9029i != 0 ? m9029i : AbstractC5444k.m9029i(c1351g.hashCode(), c1351g2.hashCode());
            default:
                C1351G c1351g3 = (C1351G) obj;
                C1351G c1351g4 = (C1351G) obj2;
                int m9029i2 = AbstractC5444k.m9029i(c1351g3.f4675x, c1351g4.f4675x);
                return m9029i2 != 0 ? m9029i2 : AbstractC5444k.m9029i(c1351g3.hashCode(), c1351g4.hashCode());
        }
    }
}
