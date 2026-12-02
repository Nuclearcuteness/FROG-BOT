package p300i5;

import androidx.compose.foundation.layout.AbstractC6075a;
import java.util.List;
import p017C.C0404d;
import p041E6.C0900B;
import p100L4.EnumC2938t;
import p129P.AbstractC3489c;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p349o.AbstractC10303E;

/* renamed from: i5.d7 */
/* loaded from: classes3.dex */
public final class C8078d7 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ float f34144m;

    /* renamed from: n */
    public final /* synthetic */ List f34145n;

    /* renamed from: o */
    public final /* synthetic */ int f34146o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5122Z f34147p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5122Z f34148q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5122Z f34149r;

    public C8078d7(float f8, List list, int i8, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3) {
        this.f34144m = f8;
        this.f34145n = list;
        this.f34146o = i8;
        this.f34147p = interfaceC5122Z;
        this.f34148q = interfaceC5122Z2;
        this.f34149r = interfaceC5122Z3;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h((C0404d) obj, "$this$item");
        if ((intValue & 17) == 16 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            float f8 = AbstractC7985T7.f33415a;
            InterfaceC5122Z interfaceC5122Z = this.f34148q;
            String str = (String) interfaceC5122Z.getValue();
            InterfaceC5122Z interfaceC5122Z2 = this.f34149r;
            EnumC2938t enumC2938t = (EnumC2938t) interfaceC5122Z2.getValue();
            InterfaceC7738q m10201l = AbstractC6075a.m10201l(AbstractC6075a.m10199j(C7735n.f31624m, this.f34144m, 0.0f, 2), 0.0f, 0.0f, 0.0f, 6, 7);
            c5155q.m8506Y(5004770);
            InterfaceC5122Z interfaceC5122Z3 = this.f34147p;
            boolean m8520g = c5155q.m8520g(interfaceC5122Z3);
            Object m8497O = c5155q.m8497O();
            Object obj4 = C5145l.f20694a;
            if (m8520g || m8497O == obj4) {
                m8497O = new C7993U6(2, interfaceC5122Z3);
                c5155q.m8525i0(m8497O);
            }
            InterfaceC5042c interfaceC5042c = (InterfaceC5042c) m8497O;
            boolean m16445I = AbstractC10303E.m16445I(c5155q, false, 5004770, interfaceC5122Z);
            Object m8497O2 = c5155q.m8497O();
            if (m16445I || m8497O2 == obj4) {
                m8497O2 = new C7993U6(3, interfaceC5122Z);
                c5155q.m8525i0(m8497O2);
            }
            InterfaceC5042c interfaceC5042c2 = (InterfaceC5042c) m8497O2;
            boolean m16445I2 = AbstractC10303E.m16445I(c5155q, false, 5004770, interfaceC5122Z2);
            Object m8497O3 = c5155q.m8497O();
            if (m16445I2 || m8497O3 == obj4) {
                m8497O3 = new C7829D4(10, interfaceC5122Z2);
                c5155q.m8525i0(m8497O3);
            }
            c5155q.m8536q(false);
            AbstractC3489c.m6455e(this.f34145n, this.f34146o, interfaceC5042c, str, interfaceC5042c2, enumC2938t, (InterfaceC5040a) m8497O3, m10201l, false, true, null, null, null, null, c5155q, 805306368, 0, 15616);
        }
        return C0900B.f3255a;
    }
}
