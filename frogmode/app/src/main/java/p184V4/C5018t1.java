package p184V4;

import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.C6077c;
import com.google.android.gms.internal.cast.AbstractC6577C;
import java.util.Map;
import p008B.AbstractC0254s;
import p008B.InterfaceC0267y0;
import p017C.C0404d;
import p041E6.C0900B;
import p044F0.InterfaceC0997J;
import p062H0.C1386i;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p085J7.AbstractC1957d;
import p085J7.AbstractC1965l;
import p129P.AbstractC3487a;
import p150R4.C3822R0;
import p174U3.AbstractC4759u;
import p175U4.C4785j;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5157r;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p244c1.C6450e;
import p248c5.AbstractC6526I;
import p248c5.C6535S;
import p248c5.C6542g;
import p261e0.C6928a;
import p291h5.EnumC7597b;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p300i5.AbstractC7937O3;
import p300i5.AbstractC7998V2;
import p349o.AbstractC10303E;
import p408v0.C11428g;

/* renamed from: V4.t1 */
/* loaded from: classes3.dex */
public final class C5018t1 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f20338m = 0;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5040a f20339n;

    /* renamed from: o */
    public final /* synthetic */ Object f20340o;

    /* renamed from: p */
    public final /* synthetic */ boolean f20341p;

    /* renamed from: q */
    public final /* synthetic */ Object f20342q;

    /* renamed from: r */
    public final /* synthetic */ Object f20343r;

    /* renamed from: s */
    public final /* synthetic */ Object f20344s;

    public C5018t1(EnumC5007q enumC5007q, C4956Y0 c4956y0, InterfaceC5042c interfaceC5042c, InterfaceC5122Z interfaceC5122Z, boolean z8, InterfaceC5040a interfaceC5040a) {
        this.f20342q = enumC5007q;
        this.f20343r = c4956y0;
        this.f20340o = interfaceC5042c;
        this.f20344s = interfaceC5122Z;
        this.f20341p = z8;
        this.f20339n = interfaceC5040a;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        switch (this.f20338m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue & 17) == 16 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    InterfaceC7738q m11708U = AbstractC6577C.m11708U(EnumC7597b.f31358m);
                    InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
                    int i8 = c5155q.f20740P;
                    InterfaceC5142j0 m8533n = c5155q.m8533n();
                    InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m11708U);
                    InterfaceC1392l.f4899d.getClass();
                    InterfaceC5040a interfaceC5040a = C1390k.f4891b;
                    c5155q.m8513c0();
                    if (c5155q.f20739O) {
                        c5155q.m8532m(interfaceC5040a);
                    } else {
                        c5155q.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m587e);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
                    C1386i c1386i = C1390k.f4896g;
                    if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i8))) {
                        AbstractC10303E.m16437A(i8, c5155q, i8, c1386i);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
                    EnumC5007q enumC5007q = (EnumC5007q) this.f20342q;
                    C4956Y0 c4956y0 = (C4956Y0) this.f20343r;
                    c5155q.m8506Y(5004770);
                    InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) this.f20344s;
                    boolean m8520g = c5155q.m8520g(interfaceC5122Z);
                    Object m8497O = c5155q.m8497O();
                    if (m8520g || m8497O == C5145l.f20694a) {
                        m8497O = new C4785j(7, interfaceC5122Z);
                        c5155q.m8525i0(m8497O);
                    }
                    c5155q.m8536q(false);
                    AbstractC4925I1.m8190j(enumC5007q.f20268o, c4956y0.f19934a, (InterfaceC5042c) this.f20340o, (InterfaceC5042c) m8497O, this.f20341p, false, null, this.f20339n, c5155q, 0, 96);
                    c5155q.m8536q(true);
                }
                break;
            case 1:
                C6077c c6077c = (C6077c) obj;
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h(c6077c, "$this$BoxWithConstraints");
                if ((intValue2 & 6) == 0) {
                    intValue2 |= c5155q2.m8520g(c6077c) ? 4 : 2;
                }
                if ((intValue2 & 19) == 18 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    float min = Math.min(Math.min(c6077c.m10204c() - 40, AbstractC6526I.f26361f) * 1.5f, c6077c.m10203b() - 16);
                    AbstractC6526I.m11458c((C6542g) this.f20342q, (C6535S) this.f20343r, this.f20339n, (InterfaceC5042c) this.f20340o, this.f20341p, (Map) this.f20344s, AbstractC6079e.m10222m(C7735n.f31624m, min / 1.5f, min), c5155q2, 0);
                }
                break;
            case 2:
                C5155q c5155q3 = (C5155q) obj2;
                int intValue3 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$PlayerControlsScaffold");
                if ((intValue3 & 17) == 16 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    c5155q3.m8506Y(1716835186);
                    Object obj4 = C5145l.f20694a;
                    InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) this.f20343r;
                    InterfaceC5040a interfaceC5040a3 = this.f20339n;
                    if (interfaceC5040a3 != null) {
                        C11428g m4100B = AbstractC1965l.m4100B();
                        c5155q3.m8506Y(-1633490746);
                        boolean m8520g2 = c5155q3.m8520g(interfaceC5040a3) | c5155q3.m8520g(interfaceC5040a2);
                        Object m8497O2 = c5155q3.m8497O();
                        if (m8520g2 || m8497O2 == obj4) {
                            m8497O2 = new C3822R0(interfaceC5040a3, interfaceC5040a2, 2);
                            c5155q3.m8525i0(m8497O2);
                        }
                        c5155q3.m8536q(false);
                        AbstractC7998V2.m13687i(6, 20, (InterfaceC5040a) m8497O2, c5155q3, null, "Episode list", m4100B, false);
                    }
                    c5155q3.m8536q(false);
                    C11428g m7868J = AbstractC4759u.m7868J();
                    c5155q3.m8506Y(-1633490746);
                    InterfaceC5040a interfaceC5040a4 = (InterfaceC5040a) this.f20342q;
                    boolean m8520g3 = c5155q3.m8520g(interfaceC5040a4) | c5155q3.m8520g(interfaceC5040a2);
                    Object m8497O3 = c5155q3.m8497O();
                    if (m8520g3 || m8497O3 == obj4) {
                        m8497O3 = new C3822R0(interfaceC5040a4, interfaceC5040a2, 3);
                        c5155q3.m8525i0(m8497O3);
                    }
                    c5155q3.m8536q(false);
                    AbstractC7998V2.m13687i(6, 20, (InterfaceC5040a) m8497O3, c5155q3, null, "Captions", m7868J, false);
                    C11428g m6313R = AbstractC3487a.m6313R();
                    c5155q3.m8506Y(-1633490746);
                    InterfaceC5040a interfaceC5040a5 = (InterfaceC5040a) this.f20340o;
                    boolean m8520g4 = c5155q3.m8520g(interfaceC5040a5) | c5155q3.m8520g(interfaceC5040a2);
                    Object m8497O4 = c5155q3.m8497O();
                    if (m8520g4 || m8497O4 == obj4) {
                        m8497O4 = new C3822R0(interfaceC5040a5, interfaceC5040a2, 4);
                        c5155q3.m8525i0(m8497O4);
                    }
                    c5155q3.m8536q(false);
                    AbstractC7998V2.m13687i(6, 20, (InterfaceC5040a) m8497O4, c5155q3, null, "Settings", m6313R, false);
                    InterfaceC5040a interfaceC5040a6 = (InterfaceC5040a) this.f20344s;
                    if (interfaceC5040a6 != null) {
                        boolean z8 = this.f20341p;
                        String str = z8 ? "Exit fullscreen" : "Fullscreen";
                        C11428g m4082q = z8 ? AbstractC1957d.m4082q() : AbstractC1965l.m4124u();
                        c5155q3.m8506Y(-1633490746);
                        boolean m8520g5 = c5155q3.m8520g(interfaceC5040a6) | c5155q3.m8520g(interfaceC5040a2);
                        Object m8497O5 = c5155q3.m8497O();
                        if (m8520g5 || m8497O5 == obj4) {
                            m8497O5 = new C3822R0(interfaceC5040a6, interfaceC5040a2, 5);
                            c5155q3.m8525i0(m8497O5);
                        }
                        c5155q3.m8536q(false);
                        AbstractC7998V2.m13687i(0, 20, (InterfaceC5040a) m8497O5, c5155q3, null, str, m4082q, false);
                    }
                }
                break;
            default:
                C6077c c6077c2 = (C6077c) obj;
                C5155q c5155q4 = (C5155q) obj2;
                int intValue4 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h(c6077c2, "$this$BoxWithConstraints");
                if ((intValue4 & 6) == 0) {
                    intValue4 |= c5155q4.m8520g(c6077c2) ? 4 : 2;
                }
                if ((intValue4 & 19) == 18 && c5155q4.m8487E()) {
                    c5155q4.m8500S();
                } else {
                    int compare = Float.compare(c6077c2.m10204c(), AbstractC7937O3.f33126a);
                    String str2 = (String) this.f20340o;
                    String str3 = (String) this.f20342q;
                    C6928a c6928a = (C6928a) this.f20344s;
                    if (compare < 0 || (!this.f20341p && Float.compare(c6077c2.m10203b(), AbstractC7937O3.f33127b) < 0)) {
                        c5155q4.m8506Y(870788649);
                        AbstractC7937O3.m13556f(str3, str2, this.f20339n, c6928a, c5155q4, 0);
                        c5155q4.m8536q(false);
                    } else {
                        c5155q4.m8506Y(870138889);
                        AbstractC7937O3.m13559i(str3, (String) this.f20343r, str2, this.f20339n, false, ((C6450e) AbstractC3487a.m6305I(new C6450e(c6077c2.m10204c() * 0.42f), new C6450e(AbstractC7937O3.f33128c), new C6450e(AbstractC7937O3.f33129d))).f25985m, c6928a, c5155q4, 24576);
                        c5155q4.m8536q(false);
                    }
                }
                break;
        }
        return C0900B.f3255a;
    }

    public C5018t1(InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, InterfaceC5040a interfaceC5040a3, InterfaceC5040a interfaceC5040a4, InterfaceC5040a interfaceC5040a5, boolean z8) {
        this.f20339n = interfaceC5040a;
        this.f20342q = interfaceC5040a2;
        this.f20343r = interfaceC5040a3;
        this.f20340o = interfaceC5040a4;
        this.f20344s = interfaceC5040a5;
        this.f20341p = z8;
    }

    public C5018t1(C6542g c6542g, C6535S c6535s, InterfaceC5040a interfaceC5040a, InterfaceC5042c interfaceC5042c, boolean z8, Map map) {
        this.f20342q = c6542g;
        this.f20343r = c6535s;
        this.f20339n = interfaceC5040a;
        this.f20340o = interfaceC5042c;
        this.f20341p = z8;
        this.f20344s = map;
    }

    public C5018t1(boolean z8, String str, String str2, String str3, InterfaceC5040a interfaceC5040a, C6928a c6928a) {
        this.f20341p = z8;
        this.f20342q = str;
        this.f20343r = str2;
        this.f20340o = str3;
        this.f20339n = interfaceC5040a;
        this.f20344s = c6928a;
    }
}
