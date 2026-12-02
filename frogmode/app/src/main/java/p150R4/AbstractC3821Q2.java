package p150R4;

import androidx.compose.p231ui.graphics.AbstractC6096a;
import androidx.compose.p231ui.input.pointer.SuspendPointerInputElement;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5145l;
import p188W.C5155q;
import p188W.C5171y;
import p195W6.AbstractC5444k;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p340m7.C10207e;
import p399u.AbstractC11155I;
import p399u.C11160N;
import p399u.C11161O;
import p407v.AbstractC11365d;

/* renamed from: R4.Q2 */
/* loaded from: classes3.dex */
public abstract class AbstractC3821Q2 {

    /* renamed from: a */
    public static final C11160N f13874a = AbstractC11155I.m18401b(AbstractC11365d.m18587r(700, 0, null, 6), 2);

    /* renamed from: b */
    public static final C11161O f13875b = AbstractC11155I.m18402c(AbstractC11365d.m18587r(700, 0, null, 6), 2);

    /* renamed from: a */
    public static final C3824R2 m7051a(C5155q c5155q) {
        c5155q.m8506Y(1509960155);
        Object m8497O = c5155q.m8497O();
        C5112U c5112u = C5145l.f20694a;
        if (m8497O == c5112u) {
            m8497O = AbstractC5147m.m8440k(AbstractC5157r.m8548C(c5155q), c5155q);
        }
        C10207e c10207e = ((C5171y) m8497O).f20858m;
        c5155q.m8506Y(1849434622);
        Object m8497O2 = c5155q.m8497O();
        if (m8497O2 == c5112u) {
            m8497O2 = new C3824R2(c10207e);
            c5155q.m8525i0(m8497O2);
        }
        C3824R2 c3824r2 = (C3824R2) m8497O2;
        c5155q.m8536q(false);
        c5155q.m8536q(false);
        return c3824r2;
    }

    /* renamed from: b */
    public static final InterfaceC7738q m7052b(InterfaceC7738q interfaceC7738q, C3824R2 c3824r2, boolean z8, boolean z9, boolean z10, InterfaceC5042c interfaceC5042c) {
        AbstractC5444k.m9028h(interfaceC7738q, "<this>");
        AbstractC5444k.m9028h(c3824r2, "state");
        AbstractC5444k.m9028h(interfaceC5042c, "onTurn");
        c3824r2.f13883d = interfaceC5042c;
        return AbstractC6096a.m10266a(interfaceC7738q, new C3793J2(c3824r2, 0)).mo483j(!z8 ? C7735n.f31624m : new SuspendPointerInputElement(null, null, new Object[]{c3824r2, Boolean.valueOf(z9), Boolean.valueOf(z10)}, new C3817P2(c3824r2, z10, z9, null), 3));
    }
}
