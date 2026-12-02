package p184V4;

import android.content.Context;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.FillElement;
import p005A4.AbstractC0165m;
import p008B.InterfaceC0251q0;
import p015B6.C0367e;
import p015B6.C0377o;
import p017C.C0396I;
import p041E6.C0900B;
import p117N4.C3172c;
import p129P.AbstractC3488b;
import p133P4.C3529t;
import p133P4.C3530u;
import p133P4.C3531v;
import p133P4.InterfaceC3532w;
import p150R4.AbstractC3980y2;
import p153R7.AbstractC4002a;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5444k;
import p261e0.AbstractC6929b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p340m7.C10207e;

/* renamed from: V4.q0 */
/* loaded from: classes3.dex */
public final class C5008q0 implements InterfaceC5045f {

    /* renamed from: A */
    public final /* synthetic */ InterfaceC5122Z f20269A;

    /* renamed from: B */
    public final /* synthetic */ InterfaceC5122Z f20270B;

    /* renamed from: C */
    public final /* synthetic */ InterfaceC5122Z f20271C;

    /* renamed from: D */
    public final /* synthetic */ InterfaceC5122Z f20272D;

    /* renamed from: m */
    public final /* synthetic */ C4954X0 f20273m;

    /* renamed from: n */
    public final /* synthetic */ C10207e f20274n;

    /* renamed from: o */
    public final /* synthetic */ Context f20275o;

    /* renamed from: p */
    public final /* synthetic */ C0377o f20276p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5122Z f20277q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5122Z f20278r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f20279s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f20280t;

    /* renamed from: u */
    public final /* synthetic */ C4977g f20281u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f20282v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5042c f20283w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5042c f20284x;

    /* renamed from: y */
    public final /* synthetic */ InterfaceC5042c f20285y;

    /* renamed from: z */
    public final /* synthetic */ C0396I f20286z;

    public C5008q0(C4954X0 c4954x0, C10207e c10207e, Context context, C0377o c0377o, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4, C4977g c4977g, InterfaceC5122Z interfaceC5122Z5, InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, InterfaceC5042c interfaceC5042c3, C0396I c0396i, InterfaceC5122Z interfaceC5122Z6, InterfaceC5122Z interfaceC5122Z7, InterfaceC5122Z interfaceC5122Z8, InterfaceC5122Z interfaceC5122Z9) {
        this.f20273m = c4954x0;
        this.f20274n = c10207e;
        this.f20275o = context;
        this.f20276p = c0377o;
        this.f20277q = interfaceC5122Z;
        this.f20278r = interfaceC5122Z2;
        this.f20279s = interfaceC5122Z3;
        this.f20280t = interfaceC5122Z4;
        this.f20281u = c4977g;
        this.f20282v = interfaceC5122Z5;
        this.f20283w = interfaceC5042c;
        this.f20284x = interfaceC5042c2;
        this.f20285y = interfaceC5042c3;
        this.f20286z = c0396i;
        this.f20269A = interfaceC5122Z6;
        this.f20270B = interfaceC5122Z7;
        this.f20271C = interfaceC5122Z8;
        this.f20272D = interfaceC5122Z9;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        InterfaceC0251q0 interfaceC0251q0 = (InterfaceC0251q0) obj;
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h(interfaceC0251q0, "padding");
        if ((intValue & 6) == 0) {
            intValue |= c5155q.m8520g(interfaceC0251q0) ? 4 : 2;
        }
        if ((intValue & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            InterfaceC3532w interfaceC3532w = (InterfaceC3532w) this.f20277q.getValue();
            boolean z8 = interfaceC3532w instanceof C3530u;
            InterfaceC7738q interfaceC7738q = C7735n.f31624m;
            Object obj4 = C5145l.f20694a;
            C4954X0 c4954x0 = this.f20273m;
            if (z8) {
                c5155q.m8506Y(527024292);
                if (((Boolean) this.f20278r.getValue()).booleanValue()) {
                    c5155q.m8506Y(527054920);
                    InterfaceC5122Z interfaceC5122Z = this.f20279s;
                    String str = (String) interfaceC5122Z.getValue();
                    c5155q.m8506Y(5004770);
                    boolean m8524i = c5155q.m8524i(c4954x0);
                    Object m8497O = c5155q.m8497O();
                    if (m8524i || m8497O == obj4) {
                        m8497O = new C4923I(c4954x0, 2);
                        c5155q.m8525i0(m8497O);
                    }
                    InterfaceC5040a interfaceC5040a = (InterfaceC5040a) m8497O;
                    c5155q.m8536q(false);
                    c5155q.m8506Y(-1746271574);
                    C10207e c10207e = this.f20274n;
                    boolean m8524i2 = c5155q.m8524i(c10207e);
                    Context context = this.f20275o;
                    boolean m8524i3 = m8524i2 | c5155q.m8524i(context);
                    Object m8497O2 = c5155q.m8497O();
                    if (m8524i3 || m8497O2 == obj4) {
                        m8497O2 = new C4938P(c10207e, context, interfaceC5122Z, 1);
                        c5155q.m8525i0(m8497O2);
                    }
                    c5155q.m8536q(false);
                    AbstractC4912E0.m8177n(str, interfaceC5040a, (InterfaceC5040a) m8497O2, AbstractC6075a.m10196g(interfaceC7738q, interfaceC0251q0), c5155q, 0);
                    c5155q = c5155q;
                    c5155q.m8536q(false);
                } else {
                    c5155q.m8506Y(527740764);
                    AbstractC3488b.m6396g(0, 2, c5155q, AbstractC6075a.m10196g(interfaceC7738q, interfaceC0251q0), null);
                    c5155q.m8536q(false);
                }
                c5155q.m8536q(false);
            } else if (interfaceC3532w instanceof C3529t) {
                c5155q.m8506Y(-1645540143);
                C3172c c3172c = ((C3529t) interfaceC3532w).f12818a;
                c5155q.m8506Y(5004770);
                boolean m8524i4 = c5155q.m8524i(c4954x0);
                Object m8497O3 = c5155q.m8497O();
                if (m8524i4 || m8497O3 == obj4) {
                    C5002o0 c5002o0 = new C5002o0(0, 0, C4954X0.class, c4954x0, "load", "load(Z)V");
                    c5155q.m8525i0(c5002o0);
                    m8497O3 = c5002o0;
                }
                c5155q.m8536q(false);
                AbstractC3488b.m6394f(c3172c, (InterfaceC5040a) m8497O3, AbstractC6075a.m10196g(interfaceC7738q, interfaceC0251q0), c5155q, 0, 0);
                c5155q.m8536q(false);
            } else {
                C4954X0 c4954x02 = c4954x0;
                if (!(interfaceC3532w instanceof C3531v)) {
                    throw AbstractC0165m.m411w(-1645567518, c5155q, false);
                }
                c5155q.m8506Y(-1645530297);
                boolean booleanValue = ((Boolean) this.f20280t.getValue()).booleanValue();
                c5155q.m8506Y(5004770);
                boolean m8524i5 = c5155q.m8524i(c4954x02);
                Object m8497O4 = c5155q.m8497O();
                if (m8524i5 || m8497O4 == obj4) {
                    C0367e c0367e = new C0367e(0, c4954x02, C4954X0.class, "refresh", "refresh()V", 0, 3);
                    c4954x02 = c4954x02;
                    c5155q.m8525i0(c0367e);
                    m8497O4 = c0367e;
                }
                c5155q.m8536q(false);
                InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) ((AbstractC5442i) m8497O4);
                FillElement fillElement = AbstractC6079e.f24408c;
                C0377o c0377o = this.f20276p;
                if (c0377o != null) {
                    interfaceC7738q = AbstractC4002a.m7181w(interfaceC7738q, c0377o);
                }
                AbstractC3980y2.m7129a(booleanValue, interfaceC5040a2, fillElement.mo483j(interfaceC7738q), interfaceC0251q0.mo566c(), 0.0f, null, AbstractC6929b.m12224b(-1323713458, new C5005p0((C3531v) interfaceC3532w, this.f20281u, this.f20282v, c4954x02, this.f20283w, this.f20284x, this.f20285y, this.f20286z, interfaceC0251q0, this.f20269A, this.f20270B, this.f20271C, this.f20272D), c5155q), c5155q, 1572864, 48);
                c5155q.m8536q(false);
            }
        }
        return C0900B.f3255a;
    }
}
