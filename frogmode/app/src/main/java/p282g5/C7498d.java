package p282g5;

import android.view.View;
import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.p231ui.draw.AbstractC6092a;
import androidx.compose.p231ui.layout.AbstractC6100a;
import androidx.compose.p231ui.platform.AndroidCompositionLocals_androidKt;
import p008B.AbstractC0203L;
import p162T.AbstractC4380k0;
import p162T.C4370i0;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p239b5.C6371W;
import p295i0.InterfaceC7738q;
import p350o0.C10333c;
import p359p0.AbstractC10513V;

/* renamed from: g5.d */
/* loaded from: classes3.dex */
public final class C7498d implements InterfaceC5045f {

    /* renamed from: m */
    public static final C7498d f30931m = new C7498d();

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        InterfaceC7738q m10252a;
        InterfaceC7738q interfaceC7738q = (InterfaceC7738q) obj;
        C5155q c5155q = (C5155q) obj2;
        ((Number) obj3).intValue();
        AbstractC5444k.m9028h(interfaceC7738q, "$this$composed");
        c5155q.m8506Y(-1964045482);
        C7495a c7495a = (C7495a) c5155q.m8530l(AbstractC7501g.f30946a);
        long j8 = ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16781n;
        if (c7495a == null) {
            m10252a = AbstractC6065a.m10176b(interfaceC7738q, j8, AbstractC10513V.f44630a);
        } else {
            View view = (View) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24552f);
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8497O == c5112u) {
                m8497O = AbstractC5157r.m8564S(new C10333c(0L), C5112U.f20651r);
                c5155q.m8525i0(m8497O);
            }
            InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O;
            Object m507h = AbstractC0203L.m507h(5004770, c5155q, false);
            if (m507h == c5112u) {
                m507h = new C6371W(20, interfaceC5122Z);
                c5155q.m8525i0(m507h);
            }
            c5155q.m8536q(false);
            InterfaceC7738q m10275d = AbstractC6100a.m10275d(interfaceC7738q, (InterfaceC5042c) m507h);
            c5155q.m8506Y(-1224400529);
            boolean m8518f = c5155q.m8518f(j8) | c5155q.m8520g(c7495a) | c5155q.m8524i(view);
            Object m8497O2 = c5155q.m8497O();
            if (m8518f || m8497O2 == c5112u) {
                C7497c c7497c = new C7497c(j8, c7495a, view, interfaceC5122Z);
                c5155q.m8525i0(c7497c);
                m8497O2 = c7497c;
            }
            c5155q.m8536q(false);
            m10252a = AbstractC6092a.m10252a(m10275d, (InterfaceC5042c) m8497O2);
        }
        c5155q.m8536q(false);
        return m10252a;
    }
}
