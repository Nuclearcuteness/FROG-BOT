package p300i5;

import android.webkit.WebView;
import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.p231ui.focus.AbstractC6093a;
import com.anilili.p250ui.adaptive.AbstractC6567a;
import com.google.android.gms.internal.cast.AbstractC6577C;
import java.util.Map;
import p008B.AbstractC0240l;
import p008B.AbstractC0261v0;
import p008B.C0230g;
import p008B.C0265x0;
import p041E6.C0900B;
import p050F6.AbstractC1125G;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p069I.AbstractC1523g;
import p069I.C1522f;
import p100L4.EnumC2950x;
import p141Q4.AbstractC3692p;
import p141Q4.C3693q;
import p141Q4.C3699w;
import p150R4.C3874d1;
import p150R4.C3920m2;
import p159S4.AbstractC4069E1;
import p159S4.C4079I;
import p162T.AbstractC4362g2;
import p162T.AbstractC4380k0;
import p162T.AbstractC4454z;
import p162T.C4224C0;
import p162T.C4370i0;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5130d0;
import p188W.C5136g0;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p239b5.AbstractC6426z0;
import p261e0.AbstractC6929b;
import p273f5.C7206H0;
import p291h5.EnumC7597b;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7729h;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p329l5.C9932l7;
import p342n0.C10257p;
import p349o.AbstractC10303E;
import p359p0.C10548x;
import p420w4.C11778K;
import p420w4.EnumC11818m0;
import p442z0.C12293a;

/* renamed from: i5.y1 */
/* loaded from: classes3.dex */
public final class C8282y1 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f35717m = 1;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5122Z f35718n;

    /* renamed from: o */
    public final /* synthetic */ Object f35719o;

    /* renamed from: p */
    public final /* synthetic */ Object f35720p;

    /* renamed from: q */
    public final /* synthetic */ Object f35721q;

    /* renamed from: r */
    public final /* synthetic */ Object f35722r;

    /* renamed from: s */
    public final /* synthetic */ Object f35723s;

    /* renamed from: t */
    public final /* synthetic */ Object f35724t;

    /* renamed from: u */
    public final /* synthetic */ Object f35725u;

    public C8282y1(C3699w c3699w, InterfaceC5040a interfaceC5040a, Map map, String str, InterfaceC5042c interfaceC5042c, EnumC2950x enumC2950x, InterfaceC5122Z interfaceC5122Z, InterfaceC5040a interfaceC5040a2) {
        this.f35719o = c3699w;
        this.f35720p = interfaceC5040a;
        this.f35721q = map;
        this.f35722r = str;
        this.f35723s = interfaceC5042c;
        this.f35724t = enumC2950x;
        this.f35718n = interfaceC5122Z;
        this.f35725u = interfaceC5040a2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f35717m) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    C5130d0 c5130d0 = (C5130d0) this.f35719o;
                    Integer valueOf = Integer.valueOf(c5130d0.m8389f());
                    c5155q.m8506Y(-1746271574);
                    boolean m8520g = c5155q.m8520g(c5130d0);
                    C5136g0 c5136g0 = (C5136g0) this.f35721q;
                    boolean m8520g2 = m8520g | c5155q.m8520g(c5136g0);
                    C5130d0 c5130d02 = (C5130d0) this.f35720p;
                    boolean m8520g3 = m8520g2 | c5155q.m8520g(c5130d02);
                    Object m8497O = c5155q.m8497O();
                    C5112U c5112u = C5145l.f20694a;
                    if (m8520g3 || m8497O == c5112u) {
                        m8497O = new C8262w1(c5130d0, c5136g0, c5130d02, null);
                        c5155q.m8525i0(m8497O);
                    }
                    c5155q.m8536q(false);
                    AbstractC5157r.m8584g((InterfaceC5044e) m8497O, c5155q, valueOf);
                    String str = (String) ((C5136g0) this.f35722r).getValue();
                    InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) this.f35724t;
                    WebView webView = (WebView) interfaceC5122Z.getValue();
                    Integer m7229o = AbstractC4069E1.m7229o((C5130d0) this.f35725u, c5155q, -1633490746);
                    InterfaceC5122Z interfaceC5122Z2 = this.f35718n;
                    boolean m8520g4 = c5155q.m8520g(interfaceC5122Z2);
                    Object m8497O2 = c5155q.m8497O();
                    if (m8520g4 || m8497O2 == c5112u) {
                        m8497O2 = new C8272x1(interfaceC5122Z2, interfaceC5122Z, null);
                        c5155q.m8525i0(m8497O2);
                    }
                    c5155q.m8536q(false);
                    AbstractC5157r.m8588i(str, webView, m7229o, (InterfaceC5044e) m8497O2, c5155q);
                    WebView webView2 = (WebView) interfaceC5122Z.getValue();
                    c5155q.m8506Y(-1633490746);
                    InterfaceC5122Z interfaceC5122Z3 = (InterfaceC5122Z) this.f35723s;
                    boolean m8520g5 = c5155q.m8520g(interfaceC5122Z3);
                    Object m8497O3 = c5155q.m8497O();
                    if (m8520g5 || m8497O3 == c5112u) {
                        m8497O3 = new C3874d1(interfaceC5122Z, interfaceC5122Z3, 12);
                        c5155q.m8525i0(m8497O3);
                    }
                    c5155q.m8536q(false);
                    AbstractC5157r.m8576c(webView2, (InterfaceC5042c) m8497O3, c5155q);
                }
                break;
            default:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    C0230g m577h = AbstractC0240l.m577h(7);
                    C7729h c7729h = C7723b.f31609w;
                    C7735n c7735n = C7735n.f31624m;
                    C0265x0 m589b = AbstractC0261v0.m589b(m577h, c7729h, c5155q2, 54);
                    int i8 = c5155q2.f20740P;
                    InterfaceC5142j0 m8533n = c5155q2.m8533n();
                    InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, c7735n);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j = C1390k.f4891b;
                    c5155q2.m8513c0();
                    if (c5155q2.f20739O) {
                        c5155q2.m8532m(c1388j);
                    } else {
                        c5155q2.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m589b);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n);
                    C1386i c1386i = C1390k.f4896g;
                    if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i8))) {
                        AbstractC10303E.m16437A(i8, c5155q2, i8, c1386i);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
                    C3693q m6858c = AbstractC3692p.m6858c(c5155q2);
                    C4224C0 m6866h = m6858c.m6866h(AbstractC4362g2.m7474i(c5155q2));
                    InterfaceC7738q m11708U = AbstractC6577C.m11708U(EnumC7597b.f31361p);
                    long j8 = C12293a.f51931d;
                    C3699w c3699w = (C3699w) this.f35719o;
                    InterfaceC7738q m11595b = AbstractC6567a.m11595b(j8, c3699w, m11708U);
                    C1522f c1522f = AbstractC1523g.f5359a;
                    InterfaceC7738q m6856a = AbstractC3692p.m6856a(m11595b, m6858c, c1522f, 1.08f, c5155q2, 3072, 0);
                    EnumC2950x enumC2950x = (EnumC2950x) this.f35724t;
                    AbstractC4362g2.m7468c((InterfaceC5040a) this.f35720p, m6856a, false, m6866h, AbstractC6929b.m12224b(2027695774, new C11778K(enumC2950x, 1, m6858c), c5155q2), c5155q2, 196608, 20);
                    InterfaceC5122Z interfaceC5122Z4 = this.f35718n;
                    AbstractC4454z.m7521b(AbstractC6929b.m12224b(185954889, new C7206H0(17, interfaceC5122Z4), c5155q2), null, AbstractC6929b.m12224b(-1640883833, new C4079I(c3699w, (InterfaceC5040a) this.f35725u, interfaceC5122Z4, 27), c5155q2), c5155q2, 390);
                    C3693q m6858c2 = AbstractC3692p.m6858c(c5155q2);
                    C4224C0 m6866h2 = m6858c2.m6866h(AbstractC4362g2.m7474i(c5155q2));
                    InterfaceC7738q m11708U2 = AbstractC6577C.m11708U(EnumC7597b.f31362q);
                    EnumC11818m0 enumC11818m0 = EnumC11818m0.f50060u;
                    InterfaceC7738q m11595b2 = AbstractC6567a.m11595b(j8, c3699w, AbstractC6093a.m10257b(m11708U2, (C10257p) AbstractC1125G.m2222a0(enumC11818m0, (Map) this.f35721q)));
                    c5155q2.m8506Y(-29975165);
                    String str2 = enumC11818m0.f50063m;
                    String str3 = (String) this.f35722r;
                    long m17061c = AbstractC5444k.m9023c(str3, str2) ? C10548x.m17061c(0.24f, ((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16768a) : C10548x.f44720h;
                    c5155q2.m8536q(false);
                    InterfaceC7738q m6856a2 = AbstractC3692p.m6856a(AbstractC6065a.m10176b(m11595b2, m17061c, c1522f), m6858c2, c1522f, 1.08f, c5155q2, 3072, 0);
                    c5155q2.m8506Y(5004770);
                    InterfaceC5042c interfaceC5042c = (InterfaceC5042c) this.f35723s;
                    boolean m8520g6 = c5155q2.m8520g(interfaceC5042c);
                    Object m8497O4 = c5155q2.m8497O();
                    if (m8520g6 || m8497O4 == C5145l.f20694a) {
                        m8497O4 = new C9932l7(interfaceC5042c, 1);
                        c5155q2.m8525i0(m8497O4);
                    }
                    c5155q2.m8536q(false);
                    AbstractC4362g2.m7468c((InterfaceC5040a) m8497O4, m6856a2, false, m6866h2, AbstractC6929b.m12224b(1960720021, new C3920m2(enumC2950x, m6858c2, str3), c5155q2), c5155q2, 196608, 20);
                    AbstractC6426z0.m10992r(AbstractC6567a.m11595b(j8, c3699w, c7735n), c5155q2, 0);
                    c5155q2.m8536q(true);
                }
                break;
        }
        return C0900B.f3255a;
    }

    public C8282y1(C5130d0 c5130d0, C5136g0 c5136g0, C5130d0 c5130d02, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, C5136g0 c5136g02, InterfaceC5122Z interfaceC5122Z3, C5130d0 c5130d03) {
        this.f35719o = c5130d0;
        this.f35721q = c5136g0;
        this.f35720p = c5130d02;
        this.f35718n = interfaceC5122Z;
        this.f35723s = interfaceC5122Z2;
        this.f35722r = c5136g02;
        this.f35724t = interfaceC5122Z3;
        this.f35725u = c5130d03;
    }
}
