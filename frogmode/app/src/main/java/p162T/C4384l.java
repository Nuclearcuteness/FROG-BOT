package p162T;

import androidx.compose.p231ui.semantics.AppendedSemanticsElement;
import p008B.AbstractC0254s;
import p041E6.C0900B;
import p044F0.InterfaceC0997J;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p188W.C5173z;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p244c1.AbstractC6463r;
import p244c1.C6455j;
import p261e0.AbstractC6929b;
import p278g1.AbstractC7382i;
import p278g1.C7375b;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.InterfaceC7738q;
import p349o.AbstractC10303E;
import p359p0.AbstractC10513V;
import p359p0.C10529f0;

/* renamed from: T.l */
/* loaded from: classes3.dex */
public final class C4384l extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ int f16882n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f16883o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4384l(int i8, InterfaceC5122Z interfaceC5122Z) {
        super(2);
        this.f16882n = i8;
        this.f16883o = interfaceC5122Z;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x013c  */
    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo3i(Object obj, Object obj2) {
        float min;
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z = this.f16883o;
        int i8 = 2;
        switch (this.f16882n) {
            case 0:
                C6455j c6455j = (C6455j) obj;
                C6455j c6455j2 = (C6455j) obj2;
                float f8 = AbstractC4274M0.f16164a;
                int i9 = c6455j2.f25994a;
                float f9 = 1.0f;
                if (i9 < c6455j.f25996c) {
                    int i10 = c6455j2.f25996c;
                    if (i10 <= c6455j.f25994a) {
                        min = 1.0f;
                    } else if (i10 - i9 != 0) {
                        min = (((Math.min(c6455j.f25996c, i10) + Math.max(r7, i9)) / 2) - i9) / (i10 - c6455j2.f25994a);
                    }
                    if (c6455j2.f25995b < c6455j.f25997d) {
                        if (c6455j2.f25997d > c6455j.f25995b) {
                            if (c6455j2.m11112a() != 0) {
                                f9 = (((Math.min(r7, r8) + Math.max(r10, r4)) / 2) - r4) / c6455j2.m11112a();
                            }
                        }
                        interfaceC5122Z.setValue(new C10529f0(AbstractC10513V.m16900j(min, f9)));
                        break;
                    }
                    f9 = 0.0f;
                    interfaceC5122Z.setValue(new C10529f0(AbstractC10513V.m16900j(min, f9)));
                }
                min = 0.0f;
                if (c6455j2.f25995b < c6455j.f25997d) {
                }
                f9 = 0.0f;
                interfaceC5122Z.setValue(new C10529f0(AbstractC10513V.m16900j(min, f9)));
            case 1:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q.m8487E()) {
                    AppendedSemanticsElement appendedSemanticsElement = new AppendedSemanticsElement(C4317X.f16404s, false);
                    InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
                    int i11 = c5155q.f20740P;
                    InterfaceC5142j0 m8533n = c5155q.m8533n();
                    InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, appendedSemanticsElement);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j = C1390k.f4891b;
                    c5155q.m8513c0();
                    if (c5155q.f20739O) {
                        c5155q.m8532m(c1388j);
                    } else {
                        c5155q.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m587e);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
                    C1386i c1386i = C1390k.f4896g;
                    if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i11))) {
                        AbstractC10303E.m16437A(i11, c5155q, i11, c1386i);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
                    ((InterfaceC5044e) interfaceC5122Z.getValue()).mo3i(c5155q, 0);
                    c5155q.m8536q(true);
                    break;
                } else {
                    c5155q.m8500S();
                    break;
                }
                break;
            case 2:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q2.m8487E()) {
                    ((InterfaceC5044e) interfaceC5122Z.getValue()).mo3i(c5155q2, 0);
                    break;
                } else {
                    c5155q2.m8500S();
                    break;
                }
            case 3:
                C5155q c5155q3 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q3.m8487E()) {
                    AbstractC6463r.m11198r(new AppendedSemanticsElement(C7375b.f30241o, false), AbstractC6929b.m12224b(-533674951, new C4384l(i8, interfaceC5122Z), c5155q3), c5155q3, 48);
                    break;
                } else {
                    c5155q3.m8500S();
                    break;
                }
            default:
                C5155q c5155q4 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q4.m8487E()) {
                    C5173z c5173z = AbstractC7382i.f30265a;
                    ((InterfaceC5044e) interfaceC5122Z.getValue()).mo3i(c5155q4, 0);
                    break;
                } else {
                    c5155q4.m8500S();
                    break;
                }
                break;
        }
        return c0900b;
    }
}
