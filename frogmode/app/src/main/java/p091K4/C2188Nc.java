package p091K4;

import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import p266e7.AbstractC7056w;
import p266e7.C7047n;
import p300i5.C7994U7;
import p442z0.AbstractC12295c;

/* renamed from: K4.Nc */
/* loaded from: classes3.dex */
public final class C2188Nc implements Comparator {

    /* renamed from: m */
    public final /* synthetic */ int f7965m;

    /* renamed from: n */
    public final /* synthetic */ List f7966n;

    public /* synthetic */ C2188Nc(int i8, List list) {
        this.f7965m = i8;
        this.f7966n = list;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i8;
        List list = this.f7966n;
        switch (this.f7965m) {
            case 0:
                C2146Kc c2146Kc = (C2146Kc) obj2;
                List list2 = list;
                Iterator it = list2.iterator();
                if (!it.hasNext()) {
                    throw new NoSuchElementException();
                }
                String str = (String) it.next();
                C7047n c7047n = AbstractC2017B9.f7277a;
                double m4176p = AbstractC2017B9.m4176p(str, c2146Kc.f7775b);
                while (it.hasNext()) {
                    String str2 = (String) it.next();
                    C7047n c7047n2 = AbstractC2017B9.f7277a;
                    m4176p = Math.max(m4176p, AbstractC2017B9.m4176p(str2, c2146Kc.f7775b));
                }
                Double valueOf = Double.valueOf(m4176p);
                C2146Kc c2146Kc2 = (C2146Kc) obj;
                Iterator it2 = list2.iterator();
                if (!it2.hasNext()) {
                    throw new NoSuchElementException();
                }
                String str3 = (String) it2.next();
                C7047n c7047n3 = AbstractC2017B9.f7277a;
                double m4176p2 = AbstractC2017B9.m4176p(str3, c2146Kc2.f7775b);
                while (it2.hasNext()) {
                    String str4 = (String) it2.next();
                    C7047n c7047n4 = AbstractC2017B9.f7277a;
                    m4176p2 = Math.max(m4176p2, AbstractC2017B9.m4176p(str4, c2146Kc2.f7775b));
                }
                return AbstractC12295c.m19535l(valueOf, Double.valueOf(m4176p2));
            default:
                C7994U7 c7994u7 = (C7994U7) obj;
                Iterator it3 = list.iterator();
                int i9 = 0;
                int i10 = 0;
                while (true) {
                    i8 = -1;
                    if (!it3.hasNext()) {
                        i10 = -1;
                    } else if (!AbstractC7056w.m12384B0((String) it3.next(), c7994u7.f33519a, true)) {
                        i10++;
                    }
                }
                Integer valueOf2 = Integer.valueOf(i10);
                if (valueOf2.intValue() < 0) {
                    valueOf2 = null;
                }
                if (valueOf2 == null) {
                    valueOf2 = Integer.MAX_VALUE;
                }
                C7994U7 c7994u72 = (C7994U7) obj2;
                Iterator it4 = list.iterator();
                while (true) {
                    if (it4.hasNext()) {
                        if (AbstractC7056w.m12384B0((String) it4.next(), c7994u72.f33519a, true)) {
                            i8 = i9;
                        } else {
                            i9++;
                        }
                    }
                }
                Integer valueOf3 = Integer.valueOf(i8);
                Integer num = valueOf3.intValue() >= 0 ? valueOf3 : null;
                if (num == null) {
                    num = Integer.MAX_VALUE;
                }
                return AbstractC12295c.m19535l(valueOf2, num);
        }
    }
}
