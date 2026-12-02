package p159S4;

import java.util.List;
import p005A4.AbstractC0165m;
import p044F0.AbstractC1007U;
import p044F0.InterfaceC0996I;
import p044F0.InterfaceC0997J;
import p044F0.InterfaceC0998K;
import p044F0.InterfaceC0999L;
import p044F0.InterfaceC1038o;
import p050F6.C1119A;
import p129P.AbstractC3487a;
import p133P4.C3510a;
import p195W6.AbstractC5444k;
import p244c1.C6446a;

/* renamed from: S4.H1 */
/* loaded from: classes3.dex */
public final class C4078H1 implements InterfaceC0997J {

    /* renamed from: a */
    public static final C4078H1 f14945a = new C4078H1();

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
        long j9;
        AbstractC5444k.m9028h(interfaceC0999L, "$this$Layout");
        AbstractC5444k.m9028h(list, "measurables");
        InterfaceC0996I interfaceC0996I = (InterfaceC0996I) list.get(0);
        InterfaceC0996I interfaceC0996I2 = (InterfaceC0996I) list.get(1);
        InterfaceC0996I interfaceC0996I3 = (InterfaceC0996I) list.get(2);
        long m11054a = C6446a.m11054a(j8, 0, 0, 0, 0, 10);
        boolean m11056c = C6446a.m11056c(j8);
        int mo611N = interfaceC0999L.mo611N(AbstractC4107R1.f15108d);
        AbstractC1007U mo2100d = interfaceC0996I3.mo2100d(m11054a);
        if (m11056c) {
            int m11060g = (C6446a.m11060g(j8) - mo2100d.f3639n) - interfaceC0999L.mo611N(AbstractC4107R1.f15109e);
            j9 = C6446a.m11054a(m11054a, 0, 0, 0, m11060g < 0 ? 0 : m11060g, 7);
        } else {
            j9 = m11054a;
        }
        AbstractC1007U mo2100d2 = interfaceC0996I2.mo2100d(j9);
        if (m11056c) {
            mo611N = AbstractC3487a.m6301E((C6446a.m11060g(j8) - mo2100d.f3639n) - mo2100d2.f3639n, 0, mo611N);
        }
        AbstractC1007U mo2100d3 = interfaceC0996I.mo2100d(C6446a.m11054a(m11054a, 0, 0, 0, mo611N, 7));
        return interfaceC0999L.mo1534l0(C6446a.m11061h(j8), AbstractC3487a.m6301E(mo2100d3.f3639n + mo2100d2.f3639n + mo2100d.f3639n, C6446a.m11062i(j8), C6446a.m11060g(j8)), C1119A.f3913m, new C3510a(mo2100d3, mo2100d2, mo2100d, 4));
    }
}
