package p091K4;

import java.util.Comparator;
import java.util.List;
import java.util.Set;
import p041E6.C0911j;
import p195W6.AbstractC5444k;
import p221Z6.C5850c;
import p266e7.C7047n;
import p423w7.AbstractC11841E;
import p423w7.AbstractC11858o;
import p423w7.C11869z;
import p442z0.AbstractC12295c;

/* renamed from: K4.Qa */
/* loaded from: classes3.dex */
public final class C2228Qa implements Comparator {

    /* renamed from: m */
    public final /* synthetic */ int f8092m;

    public /* synthetic */ C2228Qa(int i8) {
        this.f8092m = i8;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f8092m) {
            case 0:
                return AbstractC12295c.m19535l(Integer.valueOf(((C2116Ia) obj).f7669a), Integer.valueOf(((C2116Ia) obj2).f7669a));
            case 1:
                return AbstractC12295c.m19535l(Integer.valueOf(((C2403db) obj).f8708b), Integer.valueOf(((C2403db) obj2).f8708b));
            case 2:
                Set set = C2473ib.f8948b;
                return AbstractC12295c.m19535l(set.contains(((C2417eb) obj).f8756b) ? 1 : 0, set.contains(((C2417eb) obj2).f8756b) ? 1 : 0);
            case 3:
                C5850c c5850c = C2473ib.f8947a;
                return AbstractC12295c.m19535l(C2473ib.m4689c((String) obj2), C2473ib.m4689c((String) obj));
            case 4:
                return AbstractC12295c.m19535l(((C2376bc) obj).f8561b == null ? 0 : 1, ((C2376bc) obj2).f8561b == null ? 0 : 1);
            case 5:
                List list = C2075Fb.f7545d;
                return AbstractC12295c.m19535l(Integer.valueOf(list.indexOf(Integer.valueOf(((C2296Vb) obj).f8318b))), Integer.valueOf(list.indexOf(Integer.valueOf(((C2296Vb) obj2).f8318b))));
            case 6:
                return AbstractC12295c.m19535l(((C2460hc) obj).f8912d, ((C2460hc) obj2).f8912d);
            case 7:
                return AbstractC12295c.m19535l(Integer.valueOf(((C2642uc) obj).f9476a), Integer.valueOf(((C2642uc) obj2).f9476a));
            case 8:
                C7047n c7047n = C2048Dc.f7424a;
                return AbstractC12295c.m19535l(Integer.valueOf(C2048Dc.m4215a(((C2020Bc) obj).f7316b)), Integer.valueOf(C2048Dc.m4215a(((C2020Bc) obj2).f7316b)));
            case 9:
                return AbstractC12295c.m19535l(Double.valueOf(((Number) ((C0911j) obj2).f3269n).doubleValue()), Double.valueOf(((Number) ((C0911j) obj).f3269n).doubleValue()));
            default:
                Object obj3 = ((C11869z) obj2).get("default");
                AbstractC11841E abstractC11841E = obj3 instanceof AbstractC11841E ? (AbstractC11841E) obj3 : null;
                Boolean valueOf = Boolean.valueOf(abstractC11841E != null ? AbstractC5444k.m9023c(AbstractC11858o.m19047d(abstractC11841E), Boolean.TRUE) : false);
                Object obj4 = ((C11869z) obj).get("default");
                AbstractC11841E abstractC11841E2 = obj4 instanceof AbstractC11841E ? (AbstractC11841E) obj4 : null;
                return AbstractC12295c.m19535l(valueOf, Boolean.valueOf(abstractC11841E2 != null ? AbstractC5444k.m9023c(AbstractC11858o.m19047d(abstractC11841E2), Boolean.TRUE) : false));
        }
    }
}
