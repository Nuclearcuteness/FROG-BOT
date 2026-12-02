package p159S4;

import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.FillElement;
import com.anilili.data.model.Media;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p005A4.AbstractC0165m;
import p008B.C0253r0;
import p008B.InterfaceC0251q0;
import p015B6.C0377o;
import p017C.C0396I;
import p039E4.AbstractC0802E;
import p039E4.C0854p0;
import p041E6.C0900B;
import p117N4.C3172c;
import p129P.AbstractC3488b;
import p133P4.C3529t;
import p133P4.C3530u;
import p133P4.C3531v;
import p133P4.InterfaceC3532w;
import p150R4.AbstractC3853Z;
import p150R4.AbstractC3980y2;
import p153R7.AbstractC4002a;
import p181V1.AbstractC4881d;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p186V6.InterfaceC5046g;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p244c1.C6450e;
import p244c1.EnumC6458m;
import p261e0.AbstractC6929b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p342n0.C10257p;

/* renamed from: S4.h0 */
/* loaded from: classes3.dex */
public final class C4152h0 implements InterfaceC5045f {

    /* renamed from: A */
    public final /* synthetic */ C10257p f15417A;

    /* renamed from: B */
    public final /* synthetic */ InterfaceC5122Z f15418B;

    /* renamed from: C */
    public final /* synthetic */ InterfaceC5122Z f15419C;

    /* renamed from: m */
    public final /* synthetic */ C4077H0 f15420m;

    /* renamed from: n */
    public final /* synthetic */ int f15421n;

    /* renamed from: o */
    public final /* synthetic */ C0377o f15422o;

    /* renamed from: p */
    public final /* synthetic */ C0396I f15423p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5122Z f15424q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5122Z f15425r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f15426s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f15427t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f15428u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5046g f15429v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5042c f15430w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5042c f15431x;

    /* renamed from: y */
    public final /* synthetic */ InterfaceC5042c f15432y;

    /* renamed from: z */
    public final /* synthetic */ C10257p f15433z;

    public C4152h0(C4077H0 c4077h0, int i8, C0377o c0377o, C0396I c0396i, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4, InterfaceC5122Z interfaceC5122Z5, InterfaceC5046g interfaceC5046g, InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, InterfaceC5042c interfaceC5042c3, C10257p c10257p, C10257p c10257p2, InterfaceC5122Z interfaceC5122Z6, InterfaceC5122Z interfaceC5122Z7) {
        this.f15420m = c4077h0;
        this.f15421n = i8;
        this.f15422o = c0377o;
        this.f15423p = c0396i;
        this.f15424q = interfaceC5122Z;
        this.f15425r = interfaceC5122Z2;
        this.f15426s = interfaceC5122Z3;
        this.f15427t = interfaceC5122Z4;
        this.f15428u = interfaceC5122Z5;
        this.f15429v = interfaceC5046g;
        this.f15430w = interfaceC5042c;
        this.f15431x = interfaceC5042c2;
        this.f15432y = interfaceC5042c3;
        this.f15433z = c10257p;
        this.f15417A = c10257p2;
        this.f15418B = interfaceC5122Z6;
        this.f15419C = interfaceC5122Z7;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        boolean z8;
        InterfaceC0251q0 interfaceC0251q0 = (InterfaceC0251q0) obj;
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h(interfaceC0251q0, "scaffoldPadding");
        if ((intValue & 6) == 0) {
            intValue |= c5155q.m8520g(interfaceC0251q0) ? 4 : 2;
        }
        if ((intValue & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            float f8 = ((C6450e) c5155q.m8530l(AbstractC3853Z.f14016c)).f25985m;
            EnumC6458m enumC6458m = EnumC6458m.f25999m;
            float m10195f = AbstractC6075a.m10195f(interfaceC0251q0, enumC6458m);
            float mo566c = interfaceC0251q0.mo566c();
            float m10194e = AbstractC6075a.m10194e(interfaceC0251q0, enumC6458m);
            C6450e c6450e = new C6450e(interfaceC0251q0.mo564a());
            C6450e c6450e2 = new C6450e(f8);
            if (c6450e.compareTo(c6450e2) < 0) {
                c6450e = c6450e2;
            }
            C0253r0 c0253r0 = new C0253r0(m10195f, mo566c, m10194e, c6450e.f25985m);
            InterfaceC3532w interfaceC3532w = (InterfaceC3532w) this.f15424q.getValue();
            boolean z9 = interfaceC3532w instanceof C3530u;
            InterfaceC7738q interfaceC7738q = C7735n.f31624m;
            if (z9) {
                c5155q.m8506Y(-1976752338);
                AbstractC3488b.m6396g(0, 2, c5155q, AbstractC6075a.m10196g(interfaceC7738q, c0253r0), null);
                c5155q.m8536q(false);
            } else {
                boolean z10 = interfaceC3532w instanceof C3529t;
                Object obj4 = C5145l.f20694a;
                C4077H0 c4077h0 = this.f15420m;
                int i8 = this.f15421n;
                if (z10) {
                    c5155q.m8506Y(-1976749959);
                    C3172c c3172c = ((C3529t) interfaceC3532w).f12818a;
                    c5155q.m8506Y(-1633490746);
                    boolean m8524i = c5155q.m8524i(c4077h0) | c5155q.m8516e(i8);
                    Object m8497O = c5155q.m8497O();
                    if (m8524i || m8497O == obj4) {
                        m8497O = new C4205z(c4077h0, i8, 3);
                        c5155q.m8525i0(m8497O);
                    }
                    c5155q.m8536q(false);
                    AbstractC3488b.m6394f(c3172c, (InterfaceC5040a) m8497O, AbstractC6075a.m10196g(interfaceC7738q, c0253r0), c5155q, 0, 0);
                    c5155q.m8536q(false);
                } else {
                    if (!(interfaceC3532w instanceof C3531v)) {
                        throw AbstractC0165m.m411w(-1976751134, c5155q, false);
                    }
                    c5155q.m8506Y(-1149418500);
                    Media media = ((C4148g) ((C3531v) interfaceC3532w).f12820a).f15380a;
                    List list = (List) this.f15425r.getValue();
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            if (((C0854p0) it.next()).f3045a == media.getId()) {
                                z8 = true;
                                break;
                            }
                        }
                    }
                    z8 = false;
                    String m1840f = AbstractC0802E.m1840f((String) ((Map) this.f15426s.getValue()).get(Integer.valueOf(media.getId())));
                    if (m1840f == null) {
                        m1840f = AbstractC4881d.m8082P(media.getId(), (List) this.f15427t.getValue());
                    }
                    String str = m1840f;
                    boolean booleanValue = ((Boolean) this.f15428u.getValue()).booleanValue();
                    c5155q.m8506Y(-1633490746);
                    boolean m8524i2 = c5155q.m8524i(c4077h0) | c5155q.m8516e(i8);
                    Object m8497O2 = c5155q.m8497O();
                    if (m8524i2 || m8497O2 == obj4) {
                        m8497O2 = new C4205z(c4077h0, i8, 4);
                        c5155q.m8525i0(m8497O2);
                    }
                    InterfaceC5040a interfaceC5040a = (InterfaceC5040a) m8497O2;
                    c5155q.m8536q(false);
                    FillElement fillElement = AbstractC6079e.f24408c;
                    C0377o c0377o = this.f15422o;
                    if (c0377o != null) {
                        interfaceC7738q = AbstractC4002a.m7181w(interfaceC7738q, c0377o);
                    }
                    InterfaceC7738q mo483j = fillElement.mo483j(interfaceC7738q);
                    c5155q.m8506Y(5004770);
                    C0396I c0396i = this.f15423p;
                    boolean m8520g = c5155q.m8520g(c0396i);
                    Object m8497O3 = c5155q.m8497O();
                    if (m8520g || m8497O3 == obj4) {
                        m8497O3 = new C4067E(c0396i, 1);
                        c5155q.m8525i0(m8497O3);
                    }
                    c5155q.m8536q(false);
                    AbstractC3980y2.m7129a(booleanValue, interfaceC5040a, mo483j, c0253r0.f845b, c0253r0.f847d, (InterfaceC5040a) m8497O3, AbstractC6929b.m12224b(122516510, new C4149g0((C3531v) interfaceC3532w, media, c4077h0, z8, str, this.f15429v, this.f15430w, this.f15431x, this.f15432y, this.f15433z, this.f15417A, this.f15418B, this.f15423p, c0253r0, this.f15419C, this.f15421n), c5155q), c5155q, 1572864, 0);
                    c5155q.m8536q(false);
                }
            }
        }
        return C0900B.f3255a;
    }
}
