package p290h4;

import android.content.Context;
import androidx.compose.p231ui.platform.AndroidCompositionLocals_androidKt;
import p044F0.C1029i;
import p044F0.InterfaceC1031j;
import p129P.AbstractC3489c;
import p188W.AbstractC5147m;
import p188W.C5145l;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p380r4.C10780g;
import p380r4.C10781h;
import p389s4.C10883e;
import p389s4.C10886h;
import p389s4.InterfaceC10887i;

/* renamed from: h4.D */
/* loaded from: classes.dex */
public abstract class AbstractC7569D {

    /* renamed from: a */
    public static final long f31269a = AbstractC3489c.m6434N(0, 0, 0, 0);

    /* renamed from: b */
    public static final C10883e f31270b = new C10883e(C10886h.f46292c);

    /* renamed from: a */
    public static final C10781h m13173a(Object obj, C5155q c5155q) {
        c5155q.m8507Z(1087186730);
        if (obj instanceof C10781h) {
            C10781h c10781h = (C10781h) obj;
            c5155q.m8536q(false);
            return c10781h;
        }
        Context context = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
        c5155q.m8507Z(-1245195153);
        boolean m8520g = c5155q.m8520g(context) | c5155q.m8520g(obj);
        Object m8497O = c5155q.m8497O();
        if (m8520g || m8497O == C5145l.f20694a) {
            C10780g c10780g = new C10780g(context);
            c10780g.f45883c = obj;
            m8497O = c10780g.m17337a();
            c5155q.m8525i0(m8497O);
        }
        C10781h c10781h2 = (C10781h) m8497O;
        c5155q.m8536q(false);
        c5155q.m8536q(false);
        return c10781h2;
    }

    /* renamed from: b */
    public static final C10781h m13174b(Object obj, InterfaceC1031j interfaceC1031j, C5155q c5155q) {
        InterfaceC10887i interfaceC10887i;
        c5155q.m8507Z(1677680258);
        boolean z8 = obj instanceof C10781h;
        if (z8) {
            C10781h c10781h = (C10781h) obj;
            if (c10781h.f45903A.f45869a != null) {
                c5155q.m8536q(false);
                return c10781h;
            }
        }
        c5155q.m8507Z(408306591);
        boolean m9023c = AbstractC5444k.m9023c(interfaceC1031j, C1029i.f3684f);
        Object obj2 = C5145l.f20694a;
        if (m9023c) {
            interfaceC10887i = f31270b;
        } else {
            c5155q.m8507Z(408309406);
            Object m8497O = c5155q.m8497O();
            if (m8497O == obj2) {
                m8497O = new C7590u();
                c5155q.m8525i0(m8497O);
            }
            interfaceC10887i = (C7590u) m8497O;
            c5155q.m8536q(false);
        }
        c5155q.m8536q(false);
        if (z8) {
            c5155q.m8507Z(-227230258);
            C10781h c10781h2 = (C10781h) obj;
            c5155q.m8507Z(408312509);
            boolean m8520g = c5155q.m8520g(c10781h2) | c5155q.m8520g(interfaceC10887i);
            Object m8497O2 = c5155q.m8497O();
            if (m8520g || m8497O2 == obj2) {
                C10780g m17339a = C10781h.m17339a(c10781h2);
                m17339a.f45898r = interfaceC10887i;
                m17339a.f45900t = null;
                m17339a.f45901u = null;
                m17339a.f45902v = null;
                m8497O2 = m17339a.m17337a();
                c5155q.m8525i0(m8497O2);
            }
            C10781h c10781h3 = (C10781h) m8497O2;
            AbstractC5147m.m8422A(c5155q, false, false, false);
            return c10781h3;
        }
        c5155q.m8507Z(-227066702);
        Context context = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
        c5155q.m8507Z(408319118);
        boolean m8520g2 = c5155q.m8520g(context) | c5155q.m8520g(obj) | c5155q.m8520g(interfaceC10887i);
        Object m8497O3 = c5155q.m8497O();
        if (m8520g2 || m8497O3 == obj2) {
            C10780g c10780g = new C10780g(context);
            c10780g.f45883c = obj;
            c10780g.f45898r = interfaceC10887i;
            c10780g.f45900t = null;
            c10780g.f45901u = null;
            c10780g.f45902v = null;
            m8497O3 = c10780g.m17337a();
            c5155q.m8525i0(m8497O3);
        }
        C10781h c10781h4 = (C10781h) m8497O3;
        AbstractC5147m.m8422A(c5155q, false, false, false);
        return c10781h4;
    }
}
