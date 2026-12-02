package p329l5;

import android.content.Context;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.p231ui.platform.AndroidCompositionLocals_androidKt;
import java.util.Arrays;
import java.util.List;
import p008B.AbstractC0203L;
import p070I0.AbstractC1652w0;
import p141Q4.AbstractC3682f;
import p162T.AbstractC4237E3;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p244c1.InterfaceC6447b;
import p261e0.AbstractC6929b;
import p264e5.C6976W;
import p295i0.C7735n;
import p300i5.C7909L4;
import p320k5.C9180U6;
import p320k5.C9402s0;
import p350o0.C10333c;
import p359p0.C10550z;
import p425x0.InterfaceC11884a;
import p442z0.AbstractC12295c;

/* renamed from: l5.i3 */
/* loaded from: classes3.dex */
public abstract class AbstractC9901i3 {

    /* renamed from: a */
    public static final C10550z f42206a;

    static {
        float[] fArr = {1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f};
        Arrays.fill(fArr, 0, 20, 0.0f);
        fArr[0] = 1.0f;
        fArr[12] = 1.0f;
        fArr[6] = 1.0f;
        fArr[18] = 1.0f;
        float f8 = 1 - 0.0f;
        float f9 = 0.213f * f8;
        float f10 = 0.715f * f8;
        float f11 = f8 * 0.072f;
        fArr[0] = f9 + 0.0f;
        fArr[1] = f10;
        fArr[2] = f11;
        fArr[5] = f9;
        fArr[6] = f10 + 0.0f;
        fArr[7] = f11;
        fArr[10] = f9;
        fArr[11] = f10;
        fArr[12] = f11 + 0.0f;
        f42206a = new C10550z(fArr);
    }

    /* renamed from: a */
    public static final void m16015a(int i8, C5155q c5155q) {
        boolean z8;
        List list;
        c5155q.m8509a0(173035658);
        if (i8 == 0 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C9402s0 c9402s0 = (C9402s0) c5155q.m8530l(AbstractC9778V1.f41425c);
            C9180U6 c9180u6 = (C9180U6) c5155q.m8530l(AbstractC9778V1.f41423a);
            Context context = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
            InterfaceC11884a interfaceC11884a = (InterfaceC11884a) c5155q.m8530l(AbstractC1652w0.f5730j);
            InterfaceC6447b interfaceC6447b = (InterfaceC6447b) c5155q.m8530l(AbstractC1652w0.f5726f);
            boolean m6853f = AbstractC3682f.m6853f(c5155q);
            List list2 = c9402s0.m15633c().f37885a;
            InterfaceC5122Z m8571Z = AbstractC5157r.m8571Z(list2, c5155q);
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            Object obj = C5145l.f20694a;
            C5112U c5112u = C5112U.f20651r;
            if (m8497O == obj) {
                m8497O = AbstractC5157r.m8564S(null, c5112u);
                c5155q.m8525i0(m8497O);
            }
            InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O;
            Object m507h = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h == obj) {
                m507h = AbstractC5157r.m8564S(new C10333c(0L), c5112u);
                c5155q.m8525i0(m507h);
            }
            InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) m507h;
            Object m507h2 = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h2 == obj) {
                z8 = m6853f;
                list = list2;
                m507h2 = AbstractC5157r.m8564S(new C10333c(0L), c5112u);
                c5155q.m8525i0(m507h2);
            } else {
                z8 = m6853f;
                list = list2;
            }
            InterfaceC5122Z interfaceC5122Z3 = (InterfaceC5122Z) m507h2;
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            boolean m8520g = c5155q.m8520g(c9402s0);
            Object m8497O2 = c5155q.m8497O();
            if (m8520g || m8497O2 == obj) {
                m8497O2 = new C9852d0(c9402s0, 6);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8576c(c9402s0, (InterfaceC5042c) m8497O2, c5155q);
            C7735n c7735n = C7735n.f31624m;
            boolean z9 = z8;
            AbstractC12295c.m19524a(AbstractC6079e.m10214e(c7735n, 1.0f), null, false, AbstractC6929b.m12224b(-1235290636, new C7909L4(z9, list, interfaceC6447b, m8571Z, c9402s0, interfaceC11884a, interfaceC5122Z, interfaceC5122Z2, interfaceC5122Z3, context), c5155q), c5155q, 3078, 6);
            AbstractC4237E3.m7395b(z9 ? "Use the arrows to reorder heads and the switches to show or hide them. Keep at least one enabled." : "Hold and drag a head to reorder. Use the switches to show or hide sections. Keep at least one enabled.", AbstractC6075a.m10201l(c7735n, 0.0f, 10, 0.0f, 4, 5), c9180u6.f38631l, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41708g, c5155q, 48, 1572864, 65528);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C6976W(i8, 21);
        }
    }
}
