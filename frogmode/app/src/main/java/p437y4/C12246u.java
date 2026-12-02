package p437y4;

import java.util.Comparator;
import java.util.HashMap;
import p012B3.C0331a;
import p041E6.C0911j;
import p422w6.C11835b;
import p442z0.AbstractC12295c;
import p448z6.C12466a;

/* renamed from: y4.u */
/* loaded from: classes3.dex */
public final class C12246u implements Comparator {

    /* renamed from: m */
    public final /* synthetic */ int f51744m;

    /* renamed from: n */
    public final /* synthetic */ Object f51745n;

    public /* synthetic */ C12246u(int i8, Object obj) {
        this.f51744m = i8;
        this.f51745n = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Object obj3 = this.f51745n;
        switch (this.f51744m) {
            case 0:
                int compare = ((C0331a) obj3).compare(obj, obj2);
                if (compare != 0) {
                    return compare;
                }
                int i8 = ((C12243t) ((C0911j) obj2).f3269n).f51738j;
                if (i8 == null) {
                    i8 = 0;
                }
                int i9 = ((C12243t) ((C0911j) obj).f3269n).f51738j;
                if (i9 == null) {
                    i9 = 0;
                }
                return AbstractC12295c.m19535l(i8, i9);
            case 1:
                int compare2 = ((C0331a) obj3).compare(obj, obj2);
                if (compare2 != 0) {
                    return compare2;
                }
                C12263z1 c12263z1 = C12263z1.f51811a;
                return AbstractC12295c.m19535l(Integer.valueOf(C12263z1.m19481i((String) obj)), Integer.valueOf(C12263z1.m19481i((String) obj2)));
            case 2:
                C12167R1 c12167r1 = (C12167R1) obj3;
                return AbstractC12295c.m19535l(Integer.valueOf(c12167r1.f51330f[((Number) obj2).intValue()]), Integer.valueOf(c12167r1.f51330f[((Number) obj).intValue()]));
            default:
                C12466a c12466a = (C12466a) obj3;
                return AbstractC12295c.m19535l((Comparable) ((HashMap) c12466a.m19702d()).get((C11835b) obj), (Comparable) ((HashMap) c12466a.m19702d()).get((C11835b) obj2));
        }
    }
}
