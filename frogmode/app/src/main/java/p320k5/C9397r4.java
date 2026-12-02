package p320k5;

import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.C6076b;
import com.google.android.gms.internal.cast.AbstractC6569A;
import java.util.WeakHashMap;
import p008B.AbstractC0200J0;
import p008B.AbstractC0254s;
import p008B.C0194G0;
import p008B.C0222c;
import p041E6.C0900B;
import p044F0.InterfaceC0997J;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p150R4.C3925n2;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p261e0.AbstractC6929b;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p329l5.AbstractC9761T2;
import p329l5.C9852d0;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p359p0.AbstractC10513V;
import p359p0.C10548x;

/* renamed from: k5.r4 */
/* loaded from: classes3.dex */
public final class C9397r4 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f39656m;

    /* renamed from: n */
    public final /* synthetic */ C9402s0 f39657n;

    public /* synthetic */ C9397r4(C9402s0 c9402s0, int i8) {
        this.f39656m = i8;
        this.f39657n = c9402s0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        int i8 = 1;
        C5112U c5112u = C5145l.f20694a;
        C0900B c0900b = C0900B.f3255a;
        C9402s0 c9402s0 = this.f39657n;
        switch (this.f39656m) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q.m8487E()) {
                    AbstractC6569A.m11669t(c9402s0, c5155q, 0);
                    break;
                } else {
                    c5155q.m8500S();
                    break;
                }
            case 1:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q2.m8487E()) {
                    boolean booleanValue = ((Boolean) c9402s0.f39694m.getValue()).booleanValue();
                    c5155q2.m8506Y(5004770);
                    boolean m8520g = c5155q2.m8520g(c9402s0);
                    Object m8497O = c5155q2.m8497O();
                    if (m8520g || m8497O == c5112u) {
                        m8497O = new C9852d0(c9402s0, 5);
                        c5155q2.m8525i0(m8497O);
                    }
                    c5155q2.m8536q(false);
                    AbstractC9761T2.m15934w("Frame meter", "Show frame rate and worst frame time", booleanValue, (InterfaceC5042c) m8497O, c5155q2, 54);
                    AbstractC9761T2.m15916e(0, c5155q2);
                    AbstractC9761T2.m15933v("FrogMode version", "1.0.30", c5155q2, 54);
                    break;
                } else {
                    c5155q2.m8500S();
                    break;
                }
                break;
            default:
                C5155q c5155q3 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q3.m8487E()) {
                    C7735n c7735n = C7735n.f31624m;
                    InterfaceC7738q m10176b = AbstractC6065a.m10176b(AbstractC6079e.f24408c, C10548x.f44714b, AbstractC10513V.f44630a);
                    InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
                    int i9 = c5155q3.f20740P;
                    InterfaceC5142j0 m8533n = c5155q3.m8533n();
                    InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q3, m10176b);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j = C1390k.f4891b;
                    c5155q3.m8513c0();
                    if (c5155q3.f20739O) {
                        c5155q3.m8532m(c1388j);
                    } else {
                        c5155q3.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q3, m587e);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q3, m8533n);
                    C1386i c1386i = C1390k.f4896g;
                    if (c5155q3.f20739O || !AbstractC5444k.m9023c(c5155q3.m8497O(), Integer.valueOf(i9))) {
                        AbstractC10303E.m16437A(i9, c5155q3, i9, c1386i);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q3, m13360c);
                    C6076b c6076b = C6076b.f24403a;
                    EnumC9062H4 m15636f = c9402s0.m15636f();
                    c5155q3.m8506Y(5004770);
                    boolean m8520g2 = c5155q3.m8520g(c9402s0);
                    Object m8497O2 = c5155q3.m8497O();
                    if (m8520g2 || m8497O2 == c5112u) {
                        m8497O2 = new C9852d0(c9402s0, 8);
                        c5155q3.m8525i0(m8497O2);
                    }
                    c5155q3.m8536q(false);
                    AbstractC10102f.m16038F(m15636f, null, (InterfaceC5042c) m8497O2, null, "mode", null, AbstractC6929b.m12224b(-1727608709, new C3925n2(i8, c9402s0), c5155q3), c5155q3, 1597440, 42);
                    AbstractC6569A.m11663n(c9402s0, c5155q3, 0);
                    c5155q3.m8506Y(1428090705);
                    if (((Boolean) c9402s0.f39694m.getValue()).booleanValue()) {
                        InterfaceC7738q mo590a = c6076b.mo590a(c7735n, C7723b.f31600n);
                        WeakHashMap weakHashMap = C0194G0.f664w;
                        AbstractC6569A.m11656g(AbstractC6075a.m10197h(AbstractC0200J0.m493a(mo590a, C0222c.m557f(c5155q3).f675k), 4), c5155q3, 0);
                    }
                    c5155q3.m8536q(false);
                    c5155q3.m8536q(true);
                    break;
                } else {
                    c5155q3.m8500S();
                    break;
                }
                break;
        }
        return c0900b;
    }
}
