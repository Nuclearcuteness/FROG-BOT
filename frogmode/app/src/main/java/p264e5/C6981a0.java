package p264e5;

import androidx.compose.p231ui.input.key.AbstractC6097a;
import com.anilili.data.model.Media;
import java.util.List;
import p026D.C0511s;
import p041E6.C0900B;
import p133P4.C3513d;
import p141Q4.C3679c;
import p150R4.AbstractC3902j;
import p159S4.C4094N;
import p184V4.AbstractC4925I1;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5046g;
import p188W.C5145l;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p342n0.C10257p;

/* renamed from: e5.a0 */
/* loaded from: classes3.dex */
public final class C6981a0 extends AbstractC5445l implements InterfaceC5046g {

    /* renamed from: n */
    public final /* synthetic */ List f28034n;

    /* renamed from: o */
    public final /* synthetic */ C3679c f28035o;

    /* renamed from: p */
    public final /* synthetic */ int f28036p;

    /* renamed from: q */
    public final /* synthetic */ C7012q f28037q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5040a f28038r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5042c f28039s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5040a f28040t;

    /* renamed from: u */
    public final /* synthetic */ boolean f28041u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5042c f28042v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5042c f28043w;

    /* renamed from: x */
    public final /* synthetic */ C10257p f28044x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6981a0(List list, C3679c c3679c, int i8, C7012q c7012q, InterfaceC5040a interfaceC5040a, InterfaceC5042c interfaceC5042c, InterfaceC5040a interfaceC5040a2, boolean z8, InterfaceC5042c interfaceC5042c2, InterfaceC5042c interfaceC5042c3, C10257p c10257p) {
        super(4);
        this.f28034n = list;
        this.f28035o = c3679c;
        this.f28036p = i8;
        this.f28037q = c7012q;
        this.f28038r = interfaceC5040a;
        this.f28039s = interfaceC5042c;
        this.f28040t = interfaceC5040a2;
        this.f28041u = z8;
        this.f28042v = interfaceC5042c2;
        this.f28043w = interfaceC5042c3;
        this.f28044x = c10257p;
    }

    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    public final Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
        int i8;
        boolean z8;
        C0511s c0511s = (C0511s) obj;
        int intValue = ((Number) obj2).intValue();
        C5155q c5155q = (C5155q) obj3;
        int intValue2 = ((Number) obj4).intValue();
        if ((intValue2 & 6) == 0) {
            i8 = (c5155q.m8520g(c0511s) ? 4 : 2) | intValue2;
        } else {
            i8 = intValue2;
        }
        if ((intValue2 & 48) == 0) {
            i8 |= c5155q.m8516e(intValue) ? 32 : 16;
        }
        if ((i8 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            Media media = (Media) this.f28034n.get(intValue);
            c5155q.m8506Y(1249437193);
            boolean m6847i = this.f28035o.m6847i();
            Object obj5 = C5145l.f20694a;
            InterfaceC5042c interfaceC5042c = this.f28039s;
            if (m6847i) {
                c5155q.m8506Y(1249438649);
                float f8 = AbstractC7027x0.f28338b;
                C7735n c7735n = C7735n.f31624m;
                c5155q.m8506Y(-1224400529);
                boolean z9 = true;
                boolean m8516e = ((((i8 & 112) ^ 48) > 32 && c5155q.m8516e(intValue)) || (i8 & 48) == 32) | c5155q.m8516e(this.f28036p) | c5155q.m8520g(this.f28037q);
                if ((((i8 & 14) ^ 6) <= 4 || !c5155q.m8520g(c0511s)) && (i8 & 6) != 4) {
                    z9 = false;
                }
                boolean m8520g = m8516e | z9 | c5155q.m8520g(this.f28038r);
                Object m8497O = c5155q.m8497O();
                if (m8520g || m8497O == obj5) {
                    C6979Z c6979z = new C6979Z(intValue, this.f28036p, this.f28037q, c0511s, this.f28038r, this.f28044x);
                    c5155q.m8525i0(c6979z);
                    m8497O = c6979z;
                }
                c5155q.m8536q(false);
                InterfaceC7738q m10269b = AbstractC6097a.m10269b(c7735n, (InterfaceC5042c) m8497O);
                c5155q.m8506Y(-1633490746);
                boolean m8520g2 = c5155q.m8520g(interfaceC5042c) | c5155q.m8524i(media);
                Object m8497O2 = c5155q.m8497O();
                if (m8520g2 || m8497O2 == obj5) {
                    m8497O2 = new C4094N(interfaceC5042c, media, 7);
                    c5155q.m8525i0(m8497O2);
                }
                InterfaceC5040a interfaceC5040a = (InterfaceC5040a) m8497O2;
                c5155q.m8536q(false);
                c5155q.m8506Y(5004770);
                InterfaceC5040a interfaceC5040a2 = this.f28040t;
                boolean m8520g3 = c5155q.m8520g(interfaceC5040a2);
                Object m8497O3 = c5155q.m8497O();
                if (m8520g3 || m8497O3 == obj5) {
                    m8497O3 = new C3513d(7, interfaceC5040a2);
                    c5155q.m8525i0(m8497O3);
                }
                c5155q.m8536q(false);
                AbstractC4925I1.m8189i(media, interfaceC5040a, (InterfaceC5042c) m8497O3, m10269b, f8, c5155q, 24576, 0);
                c5155q.m8536q(false);
                z8 = false;
            } else {
                c5155q.m8506Y(1250797968);
                c5155q.m8506Y(-1633490746);
                boolean m8520g4 = c5155q.m8520g(interfaceC5042c) | c5155q.m8524i(media);
                Object m8497O4 = c5155q.m8497O();
                if (m8520g4 || m8497O4 == obj5) {
                    m8497O4 = new C4094N(interfaceC5042c, media, 8);
                    c5155q.m8525i0(m8497O4);
                }
                InterfaceC5040a interfaceC5040a3 = (InterfaceC5040a) m8497O4;
                c5155q.m8536q(false);
                InterfaceC5040a interfaceC5040a4 = null;
                boolean z10 = this.f28041u;
                String str = z10 ? (String) this.f28042v.mo350c(Integer.valueOf(media.getId())) : null;
                c5155q.m8506Y(594548753);
                if (this.f28041u) {
                    c5155q.m8506Y(-1633490746);
                    InterfaceC5042c interfaceC5042c2 = this.f28043w;
                    boolean m8520g5 = c5155q.m8520g(interfaceC5042c2) | c5155q.m8524i(media);
                    Object m8497O5 = c5155q.m8497O();
                    if (m8520g5 || m8497O5 == obj5) {
                        m8497O5 = new C4094N(interfaceC5042c2, media, 9);
                        c5155q.m8525i0(m8497O5);
                    }
                    interfaceC5040a4 = (InterfaceC5040a) m8497O5;
                    c5155q.m8536q(false);
                }
                c5155q.m8536q(false);
                z8 = false;
                AbstractC3902j.m7090b(media, interfaceC5040a3, null, z10, str, interfaceC5040a4, null, c5155q, 0, 68);
                c5155q = c5155q;
                c5155q.m8536q(false);
            }
            c5155q.m8536q(z8);
        }
        return C0900B.f3255a;
    }
}
