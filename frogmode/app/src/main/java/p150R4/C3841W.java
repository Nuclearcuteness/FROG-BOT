package p150R4;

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
import p050F6.AbstractC1149r;
import p050F6.C1119A;
import p125O4.C3423o;
import p188W.InterfaceC5113U0;
import p195W6.AbstractC5444k;

/* renamed from: R4.W */
/* loaded from: classes.dex */
public final class C3841W implements InterfaceC0997J {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC5113U0 f13949a;

    public C3841W(InterfaceC5113U0 interfaceC5113U0) {
        this.f13949a = interfaceC5113U0;
    }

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
        Integer valueOf;
        AbstractC5444k.m9028h(interfaceC0999L, "$this$Layout");
        AbstractC5444k.m9028h(list, "measurables");
        List list2 = list;
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC0996I) it.next()).mo2100d(j8));
        }
        Iterator it2 = arrayList.iterator();
        Integer num = null;
        if (it2.hasNext()) {
            valueOf = Integer.valueOf(((AbstractC1007U) it2.next()).f3639n);
            while (it2.hasNext()) {
                Integer valueOf2 = Integer.valueOf(((AbstractC1007U) it2.next()).f3639n);
                if (valueOf.compareTo(valueOf2) < 0) {
                    valueOf = valueOf2;
                }
            }
        } else {
            valueOf = null;
        }
        int intValue = valueOf != null ? valueOf.intValue() : 0;
        Iterator it3 = arrayList.iterator();
        if (it3.hasNext()) {
            num = Integer.valueOf(((AbstractC1007U) it3.next()).f3638m);
            while (it3.hasNext()) {
                Integer valueOf3 = Integer.valueOf(((AbstractC1007U) it3.next()).f3638m);
                if (num.compareTo(valueOf3) < 0) {
                    num = valueOf3;
                }
            }
        }
        return interfaceC0999L.mo1534l0(num != null ? num.intValue() : 0, intValue, C1119A.f3913m, new C3423o(arrayList, intValue, this.f13949a, 1));
    }
}
