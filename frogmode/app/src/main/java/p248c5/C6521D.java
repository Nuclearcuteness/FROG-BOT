package p248c5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p005A4.AbstractC0165m;
import p044F0.AbstractC1007U;
import p044F0.InterfaceC0996I;
import p044F0.InterfaceC0997J;
import p044F0.InterfaceC0998K;
import p044F0.InterfaceC0999L;
import p044F0.InterfaceC1038o;
import p050F6.C1119A;
import p129P.AbstractC3489c;
import p141Q4.C3697u;
import p195W6.AbstractC5444k;
import p244c1.C6446a;

/* renamed from: c5.D */
/* loaded from: classes3.dex */
public final class C6521D implements InterfaceC0997J {

    /* renamed from: a */
    public static final C6521D f26334a = new C6521D();

    @Override // p044F0.InterfaceC0997J
    /* renamed from: a */
    public final /* synthetic */ int mo461a(InterfaceC1038o interfaceC1038o, List list, int i8) {
        return AbstractC0165m.m390b(this, interfaceC1038o, list, i8);
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: d */
    public final /* synthetic */ int mo464d(InterfaceC1038o interfaceC1038o, List list, int i8) {
        return AbstractC0165m.m399k(this, interfaceC1038o, list, i8);
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: f */
    public final /* synthetic */ int mo466f(InterfaceC1038o interfaceC1038o, List list, int i8) {
        return AbstractC0165m.m393e(this, interfaceC1038o, list, i8);
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: h */
    public final /* synthetic */ int mo468h(InterfaceC1038o interfaceC1038o, List list, int i8) {
        return AbstractC0165m.m396h(this, interfaceC1038o, list, i8);
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: i */
    public final InterfaceC0998K mo469i(InterfaceC0999L interfaceC0999L, List list, long j8) {
        Integer num;
        AbstractC5444k.m9028h(interfaceC0999L, "$this$Layout");
        AbstractC5444k.m9028h(list, "measurables");
        int mo611N = interfaceC0999L.mo611N(6);
        long m11054a = C6446a.m11054a(j8, 0, 0, 0, 0, 10);
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        int i8 = 0;
        while (it.hasNext()) {
            AbstractC1007U mo2100d = ((InterfaceC0996I) it.next()).mo2100d(m11054a);
            int i9 = (arrayList.isEmpty() ? 0 : mo611N) + i8 + mo2100d.f3638m;
            if (i9 > C6446a.m11061h(j8)) {
                break;
            }
            arrayList.add(mo2100d);
            i8 = i9;
        }
        Iterator it2 = arrayList.iterator();
        if (it2.hasNext()) {
            Integer valueOf = Integer.valueOf(((AbstractC1007U) it2.next()).f3639n);
            while (it2.hasNext()) {
                Integer valueOf2 = Integer.valueOf(((AbstractC1007U) it2.next()).f3639n);
                if (valueOf.compareTo(valueOf2) < 0) {
                    valueOf = valueOf2;
                }
            }
            num = valueOf;
        } else {
            num = null;
        }
        int intValue = num != null ? num.intValue() : 0;
        return interfaceC0999L.mo1534l0(AbstractC3489c.m6433M(i8, j8), intValue, C1119A.f3913m, new C3697u(arrayList, intValue, mo611N, 1));
    }
}
