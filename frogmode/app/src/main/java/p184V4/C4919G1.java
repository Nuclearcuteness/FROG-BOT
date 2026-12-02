package p184V4;

import androidx.compose.p231ui.focus.AbstractC6093a;
import com.anilili.data.model.Media;
import com.anilili.p250ui.adaptive.AbstractC6567a;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import p017C.C0404d;
import p041E6.C0900B;
import p041E6.C0907f;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p141Q4.C3699w;
import p150R4.C3850Y0;
import p159S4.C4094N;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5046g;
import p188W.C5130d0;
import p188W.C5145l;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p261e0.AbstractC6929b;
import p266e7.AbstractC7049p;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p320k5.C9132P2;
import p320k5.C9180U6;
import p320k5.C9181U7;
import p320k5.C9193W1;
import p329l5.AbstractC9802X7;
import p329l5.C9645G2;

/* renamed from: V4.G1 */
/* loaded from: classes3.dex */
public final class C4919G1 extends AbstractC5445l implements InterfaceC5046g {

    /* renamed from: n */
    public final /* synthetic */ int f19717n = 0;

    /* renamed from: o */
    public final /* synthetic */ List f19718o;

    /* renamed from: p */
    public final /* synthetic */ boolean f19719p;

    /* renamed from: q */
    public final /* synthetic */ Object f19720q;

    /* renamed from: r */
    public final /* synthetic */ Object f19721r;

    /* renamed from: s */
    public final /* synthetic */ Object f19722s;

    /* renamed from: t */
    public final /* synthetic */ Object f19723t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4919G1(List list, InterfaceC5042c interfaceC5042c, C5130d0 c5130d0, InterfaceC5042c interfaceC5042c2, List list2, boolean z8) {
        super(4);
        this.f19718o = list;
        this.f19721r = interfaceC5042c;
        this.f19723t = c5130d0;
        this.f19722s = interfaceC5042c2;
        this.f19720q = list2;
        this.f19719p = z8;
    }

    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    public final Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
        String str;
        switch (this.f19717n) {
            case 0:
                Object obj5 = (C0404d) obj;
                int intValue = ((Number) obj2).intValue();
                C5155q c5155q = (C5155q) obj3;
                int intValue2 = ((Number) obj4).intValue();
                int i8 = (intValue2 & 6) == 0 ? (c5155q.m8520g(obj5) ? 4 : 2) | intValue2 : intValue2;
                if ((intValue2 & 48) == 0) {
                    i8 |= c5155q.m8516e(intValue) ? 32 : 16;
                }
                if ((i8 & 147) == 146 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    Media media = (Media) this.f19718o.get(intValue);
                    c5155q.m8506Y(81261057);
                    c5155q.m8506Y(-1633490746);
                    InterfaceC5042c interfaceC5042c = (InterfaceC5042c) this.f19721r;
                    boolean m8520g = c5155q.m8520g(interfaceC5042c) | c5155q.m8524i(media);
                    Object m8497O = c5155q.m8497O();
                    Object obj6 = C5145l.f20694a;
                    if (m8520g || m8497O == obj6) {
                        m8497O = new C4094N(interfaceC5042c, media, 6);
                        c5155q.m8525i0(m8497O);
                    }
                    InterfaceC5040a interfaceC5040a = (InterfaceC5040a) m8497O;
                    c5155q.m8536q(false);
                    c5155q.m8506Y(-1224400529);
                    C5130d0 c5130d0 = (C5130d0) this.f19723t;
                    boolean m8520g2 = c5155q.m8520g(c5130d0);
                    boolean z8 = (((i8 & 112) ^ 48) > 32 && c5155q.m8516e(intValue)) || (i8 & 48) == 32;
                    InterfaceC5042c interfaceC5042c2 = (InterfaceC5042c) this.f19722s;
                    boolean m8520g3 = z8 | m8520g2 | c5155q.m8520g(interfaceC5042c2) | c5155q.m8524i(media);
                    Object m8497O2 = c5155q.m8497O();
                    if (m8520g3 || m8497O2 == obj6) {
                        m8497O2 = new C4916F1(intValue, interfaceC5042c2, media, c5130d0);
                        c5155q.m8525i0(m8497O2);
                    }
                    InterfaceC5042c interfaceC5042c3 = (InterfaceC5042c) m8497O2;
                    c5155q.m8536q(false);
                    InterfaceC7738q interfaceC7738q = C7735n.f31624m;
                    InterfaceC7738q m11596c = AbstractC6567a.m11596c(interfaceC7738q, (C3699w) ((List) this.f19720q).get(intValue));
                    c5155q.m8506Y(1803753483);
                    if (this.f19719p) {
                        c5155q.m8506Y(1849434622);
                        Object m8497O3 = c5155q.m8497O();
                        if (m8497O3 == obj6) {
                            m8497O3 = C5035z0.f20441r;
                            c5155q.m8525i0(m8497O3);
                        }
                        c5155q.m8536q(false);
                        interfaceC7738q = AbstractC6093a.m10256a(interfaceC7738q, (InterfaceC5042c) m8497O3);
                    }
                    c5155q.m8536q(false);
                    AbstractC4925I1.m8189i(media, interfaceC5040a, interfaceC5042c3, m11596c.mo483j(interfaceC7738q), 0.0f, c5155q, 0, 16);
                    c5155q.m8536q(false);
                }
                return C0900B.f3255a;
            default:
                Object obj7 = (C0404d) obj;
                int intValue3 = ((Number) obj2).intValue();
                C5155q c5155q2 = (C5155q) obj3;
                int intValue4 = ((Number) obj4).intValue();
                int i9 = (intValue4 & 6) == 0 ? (c5155q2.m8520g(obj7) ? 4 : 2) | intValue4 : intValue4;
                if ((intValue4 & 48) == 0) {
                    i9 |= c5155q2.m8516e(intValue3) ? 32 : 16;
                }
                if ((i9 & 147) == 146 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    C9132P2 c9132p2 = (C9132P2) this.f19718o.get(intValue3);
                    c5155q2.m8506Y(-1211821854);
                    C9181U7 c9181u7 = (C9181U7) this.f19720q;
                    switch (c9181u7.f38639a.ordinal()) {
                        case 0:
                            str = "Recently aired";
                            break;
                        case 1:
                            str = "Recently updated";
                            break;
                        case 2:
                            str = "Now playing";
                            break;
                        case 3:
                            str = "On the air";
                            break;
                        case 4:
                            List m2345h0 = AbstractC1148q.m2345h0("On now", c9132p2.f38353d);
                            ArrayList arrayList = new ArrayList();
                            for (Object obj8 : m2345h0) {
                                if (!AbstractC7049p.m12354c1((String) obj8)) {
                                    arrayList.add(obj8);
                                }
                            }
                            str = AbstractC1147p.m2306R0(arrayList, " · ", null, null, 0, null, null, 62);
                            break;
                        case 5:
                            str = "";
                            break;
                        case 6:
                        case 7:
                            str = c9132p2.f38367r;
                            break;
                        default:
                            throw new C0907f();
                    }
                    c5155q2.m8506Y(-1224400529);
                    C9193W1 c9193w1 = (C9193W1) this.f19721r;
                    boolean m8520g4 = c5155q2.m8520g(c9193w1) | c5155q2.m8520g(c9132p2) | c5155q2.m8520g(c9181u7);
                    boolean z9 = this.f19719p;
                    boolean m8522h = m8520g4 | c5155q2.m8522h(z9);
                    Object m8497O4 = c5155q2.m8497O();
                    if (m8522h || m8497O4 == C5145l.f20694a) {
                        m8497O4 = new C9645G2(c9193w1, c9132p2, c9181u7, z9);
                        c5155q2.m8525i0(m8497O4);
                    }
                    c5155q2.m8536q(false);
                    AbstractC9802X7.m16003p(c9132p2, str, (InterfaceC5040a) m8497O4, null, null, AbstractC6929b.m12224b(442171475, new C3850Y0((Set) this.f19722s, c9132p2, (C9180U6) this.f19723t, c9181u7, 15), c5155q2), c5155q2, 196608, 24);
                    c5155q2.m8536q(false);
                }
                return C0900B.f3255a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4919G1(List list, C9181U7 c9181u7, C9193W1 c9193w1, boolean z8, Set set, C9180U6 c9180u6) {
        super(4);
        this.f19718o = list;
        this.f19720q = c9181u7;
        this.f19721r = c9193w1;
        this.f19719p = z8;
        this.f19722s = set;
        this.f19723t = c9180u6;
    }
}
