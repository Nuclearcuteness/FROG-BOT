package p399u;

import android.view.ViewConfiguration;
import p009B0.C0307x;
import p070I0.AbstractC1652w0;
import p188W.C5145l;
import p188W.C5155q;
import p244c1.InterfaceC6447b;
import p407v.C11405x;

/* renamed from: u.e0 */
/* loaded from: classes.dex */
public abstract class AbstractC11181e0 {

    /* renamed from: a */
    public static final float f47561a = ViewConfiguration.getScrollFriction();

    /* renamed from: a */
    public static final C11405x m18411a(C5155q c5155q) {
        InterfaceC6447b interfaceC6447b = (InterfaceC6447b) c5155q.m8530l(AbstractC1652w0.f5726f);
        boolean m8514d = c5155q.m8514d(interfaceC6447b.mo615b());
        Object m8497O = c5155q.m8497O();
        if (m8514d || m8497O == C5145l.f20694a) {
            m8497O = new C11405x(new C0307x(interfaceC6447b));
            c5155q.m8525i0(m8497O);
        }
        return (C11405x) m8497O;
    }
}
