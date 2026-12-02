package p184V4;

import androidx.compose.p231ui.focus.AbstractC6093a;
import com.anilili.p250ui.adaptive.AbstractC6567a;
import java.util.List;
import p017C.C0404d;
import p039E4.C0799B;
import p041E6.C0900B;
import p141Q4.C3699w;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5046g;
import p188W.C5130d0;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5445l;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p342n0.C10257p;

/* renamed from: V4.o1 */
/* loaded from: classes3.dex */
public final class C5003o1 extends AbstractC5445l implements InterfaceC5046g {

    /* renamed from: n */
    public final /* synthetic */ List f20220n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5042c f20221o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5042c f20222p;

    /* renamed from: q */
    public final /* synthetic */ List f20223q;

    /* renamed from: r */
    public final /* synthetic */ List f20224r;

    /* renamed from: s */
    public final /* synthetic */ C5130d0 f20225s;

    /* renamed from: t */
    public final /* synthetic */ boolean f20226t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f20227u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f20228v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5003o1(List list, InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, List list2, List list3, C5130d0 c5130d0, boolean z8, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2) {
        super(4);
        this.f20220n = list;
        this.f20221o = interfaceC5042c;
        this.f20222p = interfaceC5042c2;
        this.f20223q = list2;
        this.f20224r = list3;
        this.f20225s = c5130d0;
        this.f20226t = z8;
        this.f20227u = interfaceC5122Z;
        this.f20228v = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    public final Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
        int i8;
        boolean z8;
        Object obj5 = (C0404d) obj;
        int intValue = ((Number) obj2).intValue();
        C5155q c5155q = (C5155q) obj3;
        int intValue2 = ((Number) obj4).intValue();
        if ((intValue2 & 6) == 0) {
            i8 = (c5155q.m8520g(obj5) ? 4 : 2) | intValue2;
        } else {
            i8 = intValue2;
        }
        if ((intValue2 & 48) == 0) {
            i8 |= c5155q.m8516e(intValue) ? 32 : 16;
        }
        if ((i8 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C0799B c0799b = (C0799B) this.f20220n.get(intValue);
            c5155q.m8506Y(-1340057059);
            c5155q.m8506Y(-1633490746);
            InterfaceC5042c interfaceC5042c = this.f20221o;
            boolean m8520g = c5155q.m8520g(interfaceC5042c) | c5155q.m8524i(c0799b);
            Object m8497O = c5155q.m8497O();
            Object obj6 = C5145l.f20694a;
            if (m8520g || m8497O == obj6) {
                m8497O = new C4945T(interfaceC5042c, c0799b, 2);
                c5155q.m8525i0(m8497O);
            }
            InterfaceC5040a interfaceC5040a = (InterfaceC5040a) m8497O;
            c5155q.m8536q(false);
            c5155q.m8506Y(-1633490746);
            boolean m8524i = c5155q.m8524i(c0799b);
            Object m8497O2 = c5155q.m8497O();
            if (m8524i || m8497O2 == obj6) {
                m8497O2 = new C4943S(c0799b, this.f20227u, 2);
                c5155q.m8525i0(m8497O2);
            }
            InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) m8497O2;
            c5155q.m8536q(false);
            c5155q.m8506Y(-1633490746);
            InterfaceC5042c interfaceC5042c2 = this.f20222p;
            boolean m8520g2 = c5155q.m8520g(interfaceC5042c2) | c5155q.m8524i(c0799b);
            Object m8497O3 = c5155q.m8497O();
            if (m8520g2 || m8497O3 == obj6) {
                m8497O3 = new C4945T(interfaceC5042c2, c0799b, 3);
                c5155q.m8525i0(m8497O3);
            }
            InterfaceC5040a interfaceC5040a3 = (InterfaceC5040a) m8497O3;
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            boolean m8524i2 = c5155q.m8524i(c0799b);
            Object m8497O4 = c5155q.m8497O();
            if (m8524i2 || m8497O4 == obj6) {
                m8497O4 = new C4994l1(0, c0799b);
                c5155q.m8525i0(m8497O4);
            }
            InterfaceC5040a interfaceC5040a4 = (InterfaceC5040a) m8497O4;
            c5155q.m8536q(false);
            C10257p c10257p = (C10257p) this.f20223q.get(intValue);
            List list = this.f20224r;
            C10257p c10257p2 = ((C3699w) list.get(intValue)).f13422a;
            c5155q.m8506Y(5004770);
            Object m8497O5 = c5155q.m8497O();
            if (m8497O5 == obj6) {
                m8497O5 = new C4997m1(0, this.f20228v);
                c5155q.m8525i0(m8497O5);
            }
            InterfaceC5042c interfaceC5042c3 = (InterfaceC5042c) m8497O5;
            c5155q.m8536q(false);
            c5155q.m8506Y(-1633490746);
            Object obj7 = this.f20225s;
            boolean m8520g3 = ((((i8 & 112) ^ 48) > 32 && c5155q.m8516e(intValue)) || (i8 & 48) == 32) | c5155q.m8520g(obj7);
            Object m8497O6 = c5155q.m8497O();
            if (m8520g3 || m8497O6 == obj6) {
                m8497O6 = new C4903B0(intValue, obj7, 1);
                c5155q.m8525i0(m8497O6);
            }
            InterfaceC5042c interfaceC5042c4 = (InterfaceC5042c) m8497O6;
            c5155q.m8536q(false);
            InterfaceC7738q interfaceC7738q = C7735n.f31624m;
            InterfaceC7738q m11596c = AbstractC6567a.m11596c(interfaceC7738q, (C3699w) list.get(intValue));
            c5155q.m8506Y(1203724514);
            if (this.f20226t) {
                c5155q.m8506Y(1849434622);
                Object m8497O7 = c5155q.m8497O();
                if (m8497O7 == obj6) {
                    m8497O7 = C5035z0.f20438o;
                    c5155q.m8525i0(m8497O7);
                }
                z8 = false;
                c5155q.m8536q(false);
                interfaceC7738q = AbstractC6093a.m10256a(interfaceC7738q, (InterfaceC5042c) m8497O7);
            } else {
                z8 = false;
            }
            c5155q.m8536q(z8);
            AbstractC4925I1.m8182b(c0799b, interfaceC5040a, interfaceC5040a2, interfaceC5040a3, interfaceC5040a4, c10257p, c10257p2, interfaceC5042c3, interfaceC5042c4, m11596c.mo483j(interfaceC7738q), c5155q, 12582912);
            c5155q.m8536q(z8);
        }
        return C0900B.f3255a;
    }
}
