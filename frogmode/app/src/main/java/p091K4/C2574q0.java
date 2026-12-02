package p091K4;

import com.anilili.data.model.Media;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import p041E6.C0911j;
import p070I0.C1554K;
import p186V6.InterfaceC5042c;
import p266e7.C7047n;
import p300i5.C7994U7;
import p442z0.AbstractC12295c;

/* renamed from: K4.q0 */
/* loaded from: classes3.dex */
public final class C2574q0 implements Comparator {

    /* renamed from: m */
    public final /* synthetic */ int f9266m;

    /* renamed from: n */
    public final /* synthetic */ Object f9267n;

    /* renamed from: o */
    public final /* synthetic */ Object f9268o;

    public /* synthetic */ C2574q0(Object obj, int i8, Object obj2) {
        this.f9266m = i8;
        this.f9268o = obj;
        this.f9267n = obj2;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Double valueOf;
        Object obj3 = this.f9267n;
        Object obj4 = this.f9268o;
        switch (this.f9266m) {
            case 0:
                C2476j0 c2476j0 = (C2476j0) obj2;
                ((C2588r0) obj4).getClass();
                Media media = (Media) obj3;
                Iterator it = C2588r0.m4821i(media).iterator();
                Double d8 = null;
                if (it.hasNext()) {
                    String str = (String) it.next();
                    C7047n c7047n = AbstractC2017B9.f7277a;
                    double m4176p = AbstractC2017B9.m4176p(str, c2476j0.f8956c);
                    while (it.hasNext()) {
                        String str2 = (String) it.next();
                        C7047n c7047n2 = AbstractC2017B9.f7277a;
                        m4176p = Math.max(m4176p, AbstractC2017B9.m4176p(str2, c2476j0.f8956c));
                    }
                    valueOf = Double.valueOf(m4176p);
                } else {
                    valueOf = null;
                }
                Double valueOf2 = Double.valueOf(valueOf != null ? valueOf.doubleValue() : 0.0d);
                C2476j0 c2476j02 = (C2476j0) obj;
                Iterator it2 = C2588r0.m4821i(media).iterator();
                if (it2.hasNext()) {
                    String str3 = (String) it2.next();
                    C7047n c7047n3 = AbstractC2017B9.f7277a;
                    double m4176p2 = AbstractC2017B9.m4176p(str3, c2476j02.f8956c);
                    while (it2.hasNext()) {
                        String str4 = (String) it2.next();
                        C7047n c7047n4 = AbstractC2017B9.f7277a;
                        m4176p2 = Math.max(m4176p2, AbstractC2017B9.m4176p(str4, c2476j02.f8956c));
                    }
                    d8 = Double.valueOf(m4176p2);
                }
                return AbstractC12295c.m19535l(valueOf2, Double.valueOf(d8 != null ? d8.doubleValue() : 0.0d));
            case 1:
                C2177N1 c2177n1 = (C2177N1) obj4;
                Media media2 = (Media) obj3;
                return AbstractC12295c.m19535l(Integer.valueOf(C2177N1.m4325a(c2177n1, media2, ((C2135K1) ((C0911j) obj2).f3268m).f7728b)), Integer.valueOf(C2177N1.m4325a(c2177n1, media2, ((C2135K1) ((C0911j) obj).f3268m).f7728b)));
            case 2:
                String str5 = ((C2191O1) obj2).f7983b;
                ((C2260T1) obj4).getClass();
                Media media3 = (Media) obj3;
                return AbstractC12295c.m19535l(Double.valueOf(C2260T1.m4419g(str5, media3)), Double.valueOf(C2260T1.m4419g(((C2191O1) obj).f7983b, media3)));
            case 3:
                ((C2382c4) obj4).getClass();
                Media media4 = (Media) obj3;
                return AbstractC12295c.m19535l(Double.valueOf(C2382c4.m4548y(media4, (C2590r2) obj2)), Double.valueOf(C2382c4.m4548y(media4, (C2590r2) obj)));
            case 4:
                int compare = ((C2560p0) obj4).compare(obj, obj2);
                if (compare != 0) {
                    return compare;
                }
                List list = (List) obj3;
                return AbstractC12295c.m19535l(Double.valueOf(C2158La.m4308i(list, (C2130Ja) obj2)), Double.valueOf(C2158La.m4308i(list, (C2130Ja) obj)));
            case 5:
                int compare2 = ((C1554K) obj4).compare(obj, obj2);
                if (compare2 != 0) {
                    return compare2;
                }
                InterfaceC5042c interfaceC5042c = (InterfaceC5042c) obj3;
                return AbstractC12295c.m19535l((Comparable) interfaceC5042c.mo350c(((C7994U7) obj).f33519a), (Comparable) interfaceC5042c.mo350c(((C7994U7) obj2).f33519a));
            default:
                int compare3 = ((C2612sa) obj4).compare(obj, obj2);
                if (compare3 != 0) {
                    return compare3;
                }
                ArrayList arrayList = (ArrayList) obj3;
                return AbstractC12295c.m19535l((Comparable) arrayList.get(((Number) obj).intValue()), (Comparable) arrayList.get(((Number) obj2).intValue()));
        }
    }
}
