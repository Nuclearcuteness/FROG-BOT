package p300i5;

import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.p231ui.input.key.AbstractC6097a;
import java.util.List;
import p008B.InterfaceC0267y0;
import p041E6.C0900B;
import p050F6.AbstractC1148q;
import p121O0.AbstractC3225m;
import p162T.AbstractC4300S2;
import p162T.C4231D2;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p188W.C5112U;
import p188W.C5145l;
import p188W.C5155q;
import p193W4.C5330b1;
import p194W5.AbstractC5427e;
import p195W6.AbstractC5444k;
import p239b5.C6413t;
import p241b7.C6429a;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;

/* renamed from: i5.N3 */
/* loaded from: classes3.dex */
public final class C7928N3 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f32955m;

    /* renamed from: n */
    public final /* synthetic */ List f32956n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5042c f32957o;

    /* renamed from: p */
    public final /* synthetic */ float f32958p;

    public C7928N3(int i8, List list, InterfaceC5042c interfaceC5042c, float f8) {
        this.f32955m = i8;
        this.f32956n = list;
        this.f32957o = interfaceC5042c;
        this.f32958p = f8;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        InterfaceC0267y0 interfaceC0267y0 = (InterfaceC0267y0) obj;
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h(interfaceC0267y0, "$this$PlayerSliderRow");
        if ((intValue & 6) == 0) {
            intValue |= c5155q.m8520g(interfaceC0267y0) ? 4 : 2;
        }
        if ((intValue & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            AbstractC7937O3.m13560j(AbstractC5427e.m8941y(), c5155q, 0);
            int i8 = this.f32955m;
            float f8 = i8;
            List list = this.f32956n;
            C6429a c6429a = new C6429a(0.0f, AbstractC1148q.m2344g0(list));
            int size = list.size() - 2;
            if (size < 0) {
                size = 0;
            }
            C4231D2 m13567q = AbstractC7937O3.m13567q(c5155q);
            InterfaceC7738q m10199j = AbstractC6075a.m10199j(interfaceC0267y0.mo536a(C7735n.f31624m, 1.0f, true), AbstractC7937O3.f33134i, 0.0f, 2);
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8497O == c5112u) {
                m8497O = new C8103g2(19);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            InterfaceC7738q m5612a = AbstractC3225m.m5612a(m10199j, false, (InterfaceC5042c) m8497O);
            c5155q.m8506Y(-1746271574);
            boolean m8516e = c5155q.m8516e(i8) | c5155q.m8524i(list);
            InterfaceC5042c interfaceC5042c = this.f32957o;
            boolean m8520g = m8516e | c5155q.m8520g(interfaceC5042c);
            Object m8497O2 = c5155q.m8497O();
            if (m8520g || m8497O2 == c5112u) {
                m8497O2 = new C6413t(i8, interfaceC5042c, list);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            InterfaceC7738q m10269b = AbstractC6097a.m10269b(m5612a, (InterfaceC5042c) m8497O2);
            c5155q.m8506Y(-1633490746);
            boolean m8520g2 = c5155q.m8520g(interfaceC5042c) | c5155q.m8524i(list);
            Object m8497O3 = c5155q.m8497O();
            if (m8520g2 || m8497O3 == c5112u) {
                m8497O3 = new C5330b1(interfaceC5042c, list);
                c5155q.m8525i0(m8497O3);
            }
            c5155q.m8536q(false);
            AbstractC4300S2.m7443b(f8, (InterfaceC5042c) m8497O3, m10269b, false, c6429a, size, null, m13567q, null, c5155q, 0, 328);
            AbstractC7937O3.m13562l(AbstractC8276x5.m13820a0(this.f32958p), 0L, c5155q, 0, 2);
        }
        return C0900B.f3255a;
    }
}
