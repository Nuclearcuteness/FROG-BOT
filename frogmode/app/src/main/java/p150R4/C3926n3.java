package p150R4;

import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.p231ui.platform.AndroidCompositionLocals_androidKt;
import p008B.AbstractC0254s;
import p008B.C0269z0;
import p041E6.C0900B;
import p044F0.InterfaceC0997J;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p162T.AbstractC4358f3;
import p162T.AbstractC4380k0;
import p162T.C4370i0;
import p167T4.C4569m;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p278g1.InterfaceC7389p;
import p282g5.AbstractC7501g;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.InterfaceC7738q;
import p349o.AbstractC10303E;
import p442z0.AbstractC12295c;

/* renamed from: R4.n3 */
/* loaded from: classes3.dex */
public final class C3926n3 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f14359m;

    /* renamed from: n */
    public final /* synthetic */ C6928a f14360n;

    public /* synthetic */ C3926n3(C6928a c6928a, int i8) {
        this.f14359m = i8;
        this.f14360n = c6928a;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f14359m) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    FillElement fillElement = AbstractC6079e.f24408c;
                    InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31603q, false);
                    int i8 = c5155q.f20740P;
                    InterfaceC5142j0 m8533n = c5155q.m8533n();
                    InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, fillElement);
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
                    if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i8))) {
                        AbstractC10303E.m16437A(i8, c5155q, i8, c1386i);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
                    this.f14360n.mo3i(c5155q, 0);
                    c5155q.m8536q(true);
                }
                break;
            case 1:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    this.f14360n.mo3i(c5155q2, 0);
                }
                break;
            case 2:
                C5155q c5155q3 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    this.f14360n.mo3i(c5155q3, 0);
                }
                break;
            case 3:
                C5155q c5155q4 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q4.m8487E()) {
                    c5155q4.m8500S();
                } else {
                    ViewParent parent = ((View) c5155q4.m8530l(AndroidCompositionLocals_androidKt.f24552f)).getParent();
                    InterfaceC7389p interfaceC7389p = parent instanceof InterfaceC7389p ? (InterfaceC7389p) parent : null;
                    Window mo7451a = interfaceC7389p != null ? interfaceC7389p.mo7451a() : null;
                    c5155q4.m8506Y(5004770);
                    boolean m8524i = c5155q4.m8524i(mo7451a);
                    Object m8497O = c5155q4.m8497O();
                    if (m8524i || m8497O == C5145l.f20694a) {
                        m8497O = new C4569m(mo7451a, 1);
                        c5155q4.m8525i0(m8497O);
                    }
                    c5155q4.m8536q(false);
                    AbstractC5157r.m8591k((InterfaceC5040a) m8497O, c5155q4);
                    AbstractC4358f3.m7462a(AbstractC6079e.f24408c, null, ((C4370i0) c5155q4.m8530l(AbstractC4380k0.f16860a)).f16781n, 0L, 0.0f, 0.0f, null, AbstractC6929b.m12224b(1101737697, new C3926n3(this.f14360n, 2), c5155q4), c5155q4, 12582918, 122);
                }
                break;
            case 4:
                C5155q c5155q5 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q5.m8487E()) {
                    c5155q5.m8500S();
                } else {
                    this.f14360n.mo3i(c5155q5, 6);
                }
                break;
            case 5:
                C5155q c5155q6 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q6.m8487E()) {
                    c5155q6.m8500S();
                } else {
                    AbstractC7501g.m13012a(this.f14360n, c5155q6, 0);
                }
                break;
            case 6:
                C5155q c5155q7 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q7.m8487E()) {
                    c5155q7.m8500S();
                } else {
                    AbstractC12295c.m19524a(AbstractC6079e.f24408c, null, false, this.f14360n, c5155q7, 6, 6);
                }
                break;
            case 7:
                C5155q c5155q8 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q8.m8487E()) {
                    c5155q8.m8500S();
                } else {
                    this.f14360n.mo360e(C0269z0.f889a, c5155q8, 0);
                }
                break;
            case 8:
                C5155q c5155q9 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q9.m8487E()) {
                    c5155q9.m8500S();
                } else {
                    this.f14360n.mo360e(C0269z0.f889a, c5155q9, 0);
                }
                break;
            case 9:
                C5155q c5155q10 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q10.m8487E()) {
                    c5155q10.m8500S();
                } else {
                    this.f14360n.mo360e(C0269z0.f889a, c5155q10, 0);
                }
                break;
            case 10:
                C5155q c5155q11 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q11.m8487E()) {
                    c5155q11.m8500S();
                } else {
                    this.f14360n.mo360e(C0269z0.f889a, c5155q11, 0);
                }
                break;
            case 11:
                C5155q c5155q12 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q12.m8487E()) {
                    c5155q12.m8500S();
                } else {
                    this.f14360n.mo360e(C0269z0.f889a, c5155q12, 0);
                }
                break;
            default:
                C5155q c5155q13 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q13.m8487E()) {
                    c5155q13.m8500S();
                } else {
                    this.f14360n.mo360e(AbstractC6079e.f24408c, c5155q13, 54);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
