package p078J;

import androidx.compose.p231ui.layout.AbstractC6100a;
import java.util.List;
import java.util.NoSuchElementException;
import p005A4.AbstractC0165m;
import p026D.C0513u;
import p044F0.AbstractC1007U;
import p044F0.AbstractC1017c;
import p044F0.InterfaceC0996I;
import p044F0.InterfaceC0997J;
import p044F0.InterfaceC0998K;
import p044F0.InterfaceC0999L;
import p044F0.InterfaceC1038o;
import p050F6.C1119A;
import p129P.AbstractC3489c;
import p162T.AbstractC4403o3;
import p162T.C4285O2;
import p162T.C4312V2;
import p162T.C4393m3;
import p162T.EnumC4236E2;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p244c1.C6446a;
import p261e0.C6928a;

/* renamed from: J.k0 */
/* loaded from: classes3.dex */
public final class C1866k0 implements InterfaceC0997J {

    /* renamed from: a */
    public final /* synthetic */ int f6699a;

    /* renamed from: b */
    public final Object f6700b;

    public /* synthetic */ C1866k0(int i8, Object obj) {
        this.f6699a = i8;
        this.f6700b = obj;
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: a */
    public final /* synthetic */ int mo461a(InterfaceC1038o interfaceC1038o, List list, int i8) {
        int i9 = this.f6699a;
        return AbstractC0165m.m390b(this, interfaceC1038o, list, i8);
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: d */
    public final /* synthetic */ int mo464d(InterfaceC1038o interfaceC1038o, List list, int i8) {
        int i9 = this.f6699a;
        return AbstractC0165m.m399k(this, interfaceC1038o, list, i8);
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: f */
    public final /* synthetic */ int mo466f(InterfaceC1038o interfaceC1038o, List list, int i8) {
        int i9 = this.f6699a;
        return AbstractC0165m.m393e(this, interfaceC1038o, list, i8);
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: h */
    public final /* synthetic */ int mo468h(InterfaceC1038o interfaceC1038o, List list, int i8) {
        int i9 = this.f6699a;
        return AbstractC0165m.m396h(this, interfaceC1038o, list, i8);
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: i */
    public final InterfaceC0998K mo469i(InterfaceC0999L interfaceC0999L, List list, long j8) {
        AbstractC1007U abstractC1007U;
        switch (this.f6699a) {
            case 0:
                return interfaceC0999L.mo1534l0(C6446a.m11061h(j8), C6446a.m11060g(j8), C1119A.f3913m, new C0513u(list, 6, this));
            case 1:
                int size = list.size();
                for (int i8 = 0; i8 < size; i8++) {
                    InterfaceC0996I interfaceC0996I = (InterfaceC0996I) list.get(i8);
                    if (AbstractC6100a.m10272a(interfaceC0996I) == EnumC4236E2.f15926m) {
                        AbstractC1007U mo2100d = interfaceC0996I.mo2100d(j8);
                        int size2 = list.size();
                        for (int i9 = 0; i9 < size2; i9++) {
                            InterfaceC0996I interfaceC0996I2 = (InterfaceC0996I) list.get(i9);
                            if (AbstractC6100a.m10272a(interfaceC0996I2) == EnumC4236E2.f15927n) {
                                AbstractC1007U mo2100d2 = interfaceC0996I2.mo2100d(C6446a.m11054a(AbstractC3489c.m6464i0(-mo2100d.f3638m, 0, 2, j8), 0, 0, 0, 0, 11));
                                int i10 = mo2100d.f3638m + mo2100d2.f3638m;
                                int max = Math.max(mo2100d2.f3639n, mo2100d.f3639n);
                                float f8 = mo2100d2.f3639n;
                                C4312V2 c4312v2 = (C4312V2) this.f6700b;
                                c4312v2.f16359u.m8387g(f8);
                                c4312v2.f16357s.m8390g(i10);
                                return interfaceC0999L.mo1534l0(i10, max, C1119A.f3913m, new C4285O2(mo2100d2, mo2100d.f3638m / 2, (max - mo2100d2.f3639n) / 2, mo2100d, AbstractC5779a.m9570M(c4312v2.m7449b() * mo2100d2.f3638m), (max - mo2100d.f3639n) / 2));
                            }
                        }
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            default:
                if (((C6928a) this.f6700b) != null) {
                    int size3 = list.size();
                    for (int i11 = 0; i11 < size3; i11++) {
                        InterfaceC0996I interfaceC0996I3 = (InterfaceC0996I) list.get(i11);
                        if (AbstractC5444k.m9023c(AbstractC6100a.m10272a(interfaceC0996I3), "text")) {
                            abstractC1007U = interfaceC0996I3.mo2100d(C6446a.m11054a(j8, 0, 0, 0, 0, 11));
                        }
                    }
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                }
                abstractC1007U = null;
                int max2 = Math.max(abstractC1007U != null ? abstractC1007U.f3638m : 0, 0);
                int max3 = Math.max(interfaceC0999L.mo611N(AbstractC4403o3.f16974a), interfaceC0999L.mo609F(AbstractC4403o3.f16978e) + 0 + (abstractC1007U != null ? abstractC1007U.f3639n : 0));
                return interfaceC0999L.mo1534l0(max2, max3, C1119A.f3913m, new C4393m3(abstractC1007U, null, interfaceC0999L, max2, max3, abstractC1007U != null ? Integer.valueOf(abstractC1007U.mo2115Y(AbstractC1017c.f3654a)) : null, abstractC1007U != null ? Integer.valueOf(abstractC1007U.mo2115Y(AbstractC1017c.f3655b)) : null));
        }
    }
}
