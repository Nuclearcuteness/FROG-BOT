package p141Q4;

import android.view.ViewConfiguration;
import androidx.compose.p231ui.input.key.AbstractC6097a;
import java.util.Set;
import p050F6.AbstractC1130L;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.C5145l;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p295i0.InterfaceC7738q;
import p442z0.AbstractC12295c;
import p442z0.C12293a;

/* renamed from: Q4.m */
/* loaded from: classes.dex */
public abstract class AbstractC3689m {

    /* renamed from: a */
    public static final Set f13397a;

    /* renamed from: b */
    public static final Set f13398b;

    static {
        int i8 = C12293a.f51928J;
        f13397a = AbstractC1130L.m2244W(new C12293a(C12293a.f51934g), new C12293a(C12293a.f51946s), new C12293a(C12293a.f51927I));
        f13398b = AbstractC12295c.m19518M(new C12293a(C12293a.f51949v));
    }

    /* renamed from: a */
    public static final InterfaceC7738q m6855a(InterfaceC7738q interfaceC7738q, InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, boolean z8, C5155q c5155q, int i8, int i9) {
        AbstractC5444k.m9028h(interfaceC7738q, "<this>");
        AbstractC5444k.m9028h(interfaceC5040a, "onClick");
        AbstractC5444k.m9028h(interfaceC5040a2, "onLongClick");
        c5155q.m8506Y(-1658504326);
        boolean z9 = true;
        if ((i9 & 4) != 0) {
            z8 = true;
        }
        c5155q.m8506Y(1849434622);
        Object m8497O = c5155q.m8497O();
        Object obj = C5145l.f20694a;
        if (m8497O == obj) {
            m8497O = new C3691o(ViewConfiguration.getLongPressTimeout());
            c5155q.m8525i0(m8497O);
        }
        C3691o c3691o = (C3691o) m8497O;
        c5155q.m8536q(false);
        c5155q.m8506Y(-1224400529);
        boolean m8524i = ((((i8 & 7168) ^ 3072) > 2048 && c5155q.m8522h(z8)) || (i8 & 3072) == 2048) | ((((i8 & 896) ^ 384) > 256 && c5155q.m8520g(interfaceC5040a2)) || (i8 & 384) == 256) | c5155q.m8524i(c3691o);
        if ((((i8 & 112) ^ 48) <= 32 || !c5155q.m8520g(interfaceC5040a)) && (i8 & 48) != 32) {
            z9 = false;
        }
        boolean z10 = m8524i | z9;
        Object m8497O2 = c5155q.m8497O();
        if (z10 || m8497O2 == obj) {
            m8497O2 = new C3688l(z8, interfaceC5040a2, c3691o, interfaceC5040a);
            c5155q.m8525i0(m8497O2);
        }
        c5155q.m8536q(false);
        InterfaceC7738q m10269b = AbstractC6097a.m10269b(interfaceC7738q, (InterfaceC5042c) m8497O2);
        c5155q.m8536q(false);
        return m10269b;
    }
}
