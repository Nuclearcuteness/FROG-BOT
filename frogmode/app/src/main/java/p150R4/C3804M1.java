package p150R4;

import java.util.List;
import p005A4.AbstractC0165m;
import p044F0.AbstractC1007U;
import p044F0.InterfaceC0996I;
import p044F0.InterfaceC0997J;
import p044F0.InterfaceC0998K;
import p044F0.InterfaceC0999L;
import p044F0.InterfaceC1038o;
import p050F6.C1119A;
import p091K4.C2095H3;
import p129P.AbstractC3487a;
import p129P.AbstractC3489c;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p244c1.C6446a;

/* renamed from: R4.M1 */
/* loaded from: classes3.dex */
public final class C3804M1 implements InterfaceC0997J {

    /* renamed from: a */
    public final /* synthetic */ float f13784a;

    /* renamed from: b */
    public final /* synthetic */ int f13785b;

    /* renamed from: c */
    public final /* synthetic */ float f13786c;

    /* renamed from: d */
    public final /* synthetic */ InterfaceC5040a f13787d;

    public C3804M1(float f8, int i8, float f9, InterfaceC5040a interfaceC5040a) {
        this.f13784a = f8;
        this.f13785b = i8;
        this.f13786c = f9;
        this.f13787d = interfaceC5040a;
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
        AbstractC5444k.m9028h(interfaceC0999L, "$this$Layout");
        AbstractC5444k.m9028h(list, "measurables");
        int mo611N = interfaceC0999L.mo611N(this.f13784a);
        long m6451c = AbstractC3489c.m6451c(0, 0, C6446a.m11060g(j8), 7);
        AbstractC1007U mo2100d = ((InterfaceC0996I) list.get(0)).mo2100d(m6451c);
        AbstractC1007U mo2100d2 = ((InterfaceC0996I) list.get(1)).mo2100d(m6451c);
        int m6301E = AbstractC3487a.m6301E((this.f13785b * 2) + mo2100d2.f3638m, mo611N, interfaceC0999L.mo611N(this.f13786c));
        int m9570M = AbstractC5779a.m9570M((((Number) this.f13787d.mo15a()).floatValue() * (m6301E - mo611N)) + mo611N);
        if (m9570M >= mo611N) {
            mo611N = m9570M;
        }
        int m11060g = C6446a.m11060g(j8);
        return interfaceC0999L.mo1534l0(mo611N, m11060g, C1119A.f3913m, new C2095H3(mo2100d, mo611N, m11060g, mo2100d2));
    }
}
