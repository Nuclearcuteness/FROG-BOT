package p420w4;

import android.os.Bundle;
import p041E6.C0900B;
import p141Q4.AbstractC3676Q;
import p150R4.AbstractC3853Z;
import p150R4.C3979y1;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p186V6.InterfaceC5046g;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5145l;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p211Y4.AbstractC5773p;
import p261e0.AbstractC6929b;
import p399u.C11187j;
import p445z3.C12363D;
import p445z3.C12391m;

/* renamed from: w4.y */
/* loaded from: classes3.dex */
public final class C11830y implements InterfaceC5046g {

    /* renamed from: m */
    public final /* synthetic */ int f50101m;

    /* renamed from: n */
    public final /* synthetic */ C12363D f50102n;

    public /* synthetic */ C11830y(C12363D c12363d, int i8) {
        this.f50101m = i8;
        this.f50102n = c12363d;
    }

    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    public final Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
        String string;
        switch (this.f50101m) {
            case 0:
                C5155q c5155q = (C5155q) obj3;
                ((Number) obj4).intValue();
                AbstractC5444k.m9028h((C11187j) obj, "$this$composable");
                AbstractC5444k.m9028h((C12391m) obj2, "it");
                C0900B c0900b = C0900B.f3255a;
                c5155q.m8506Y(1849434622);
                Object m8497O = c5155q.m8497O();
                if (m8497O == C5145l.f20694a) {
                    m8497O = new C11828w(2, null);
                    c5155q.m8525i0(m8497O);
                }
                c5155q.m8536q(false);
                AbstractC5157r.m8584g((InterfaceC5044e) m8497O, c5155q, c0900b);
                AbstractC3853Z.m7070c(AbstractC6929b.m12224b(-1502516323, new C11829x(this.f50102n, 0), c5155q), c5155q, 6);
                return c0900b;
            case 1:
                C12391m c12391m = (C12391m) obj2;
                C5155q c5155q2 = (C5155q) obj3;
                ((Number) obj4).intValue();
                AbstractC5444k.m9028h((C11187j) obj, "$this$composable");
                AbstractC5444k.m9028h(c12391m, "entry");
                Bundle m19630c = c12391m.m19630c();
                if (m19630c != null && (string = m19630c.getString("downloadId")) != null) {
                    c5155q2.m8506Y(5004770);
                    boolean m8520g = c5155q2.m8520g(string);
                    Object m8497O2 = c5155q2.m8497O();
                    if (m8520g || m8497O2 == C5145l.f20694a) {
                        m8497O2 = new C11831z(string, null);
                        c5155q2.m8525i0(m8497O2);
                    }
                    c5155q2.m8536q(false);
                    AbstractC5157r.m8584g((InterfaceC5044e) m8497O2, c5155q2, string);
                    AbstractC3676Q.m6838b(AbstractC6929b.m12224b(678671056, new C3979y1(string, 28, this.f50102n), c5155q2), c5155q2, 6);
                }
                return C0900B.f3255a;
            case 2:
                C5155q c5155q3 = (C5155q) obj3;
                ((Number) obj4).intValue();
                AbstractC5444k.m9028h((C11187j) obj, "$this$composable");
                AbstractC5444k.m9028h((C12391m) obj2, "it");
                C0900B c0900b2 = C0900B.f3255a;
                c5155q3.m8506Y(1849434622);
                Object m8497O3 = c5155q3.m8497O();
                C5112U c5112u = C5145l.f20694a;
                if (m8497O3 == c5112u) {
                    m8497O3 = new C11771D(2, null);
                    c5155q3.m8525i0(m8497O3);
                }
                c5155q3.m8536q(false);
                AbstractC5157r.m8584g((InterfaceC5044e) m8497O3, c5155q3, c0900b2);
                c5155q3.m8506Y(5004770);
                C12363D c12363d = this.f50102n;
                boolean m8524i = c5155q3.m8524i(c12363d);
                Object m8497O4 = c5155q3.m8497O();
                if (m8524i || m8497O4 == c5112u) {
                    m8497O4 = new C11825t(c12363d, 5);
                    c5155q3.m8525i0(m8497O4);
                }
                InterfaceC5040a interfaceC5040a = (InterfaceC5040a) m8497O4;
                c5155q3.m8536q(false);
                c5155q3.m8506Y(5004770);
                boolean m8524i2 = c5155q3.m8524i(c12363d);
                Object m8497O5 = c5155q3.m8497O();
                if (m8524i2 || m8497O5 == c5112u) {
                    m8497O5 = new C11823r(c12363d, 6);
                    c5155q3.m8525i0(m8497O5);
                }
                c5155q3.m8536q(false);
                AbstractC5773p.m9557e(interfaceC5040a, (InterfaceC5042c) m8497O5, null, null, c5155q3, 0);
                return c0900b2;
            default:
                C5155q c5155q4 = (C5155q) obj3;
                ((Number) obj4).intValue();
                AbstractC5444k.m9028h((C11187j) obj, "$this$composable");
                AbstractC5444k.m9028h((C12391m) obj2, "it");
                C0900B c0900b3 = C0900B.f3255a;
                c5155q4.m8506Y(1849434622);
                Object m8497O6 = c5155q4.m8497O();
                if (m8497O6 == C5145l.f20694a) {
                    m8497O6 = new C11774G(2, null);
                    c5155q4.m8525i0(m8497O6);
                }
                c5155q4.m8536q(false);
                AbstractC5157r.m8584g((InterfaceC5044e) m8497O6, c5155q4, c0900b3);
                AbstractC3853Z.m7070c(AbstractC6929b.m12224b(-713708645, new C11829x(this.f50102n, 1), c5155q4), c5155q4, 6);
                return c0900b3;
        }
    }
}
