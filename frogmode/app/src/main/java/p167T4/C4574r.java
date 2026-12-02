package p167T4;

import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.LayoutWeightElement;
import p008B.AbstractC0240l;
import p008B.AbstractC0261v0;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.C0183B;
import p008B.C0265x0;
import p041E6.C0900B;
import p041E6.InterfaceC0906e;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p091K4.C2492k2;
import p162T.AbstractC4288P1;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5157r;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p189W0.C5208v;
import p195W6.AbstractC5444k;
import p239b5.C6371W;
import p266e7.AbstractC7049p;
import p273f5.AbstractC7293r;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7729h;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p316k1.AbstractC8970b;
import p349o.AbstractC10303E;

/* renamed from: T4.r */
/* loaded from: classes3.dex */
public final class C4574r implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f17748m = 0;

    /* renamed from: n */
    public final /* synthetic */ boolean f17749n;

    /* renamed from: o */
    public final /* synthetic */ String f17750o;

    /* renamed from: p */
    public final /* synthetic */ String f17751p;

    /* renamed from: q */
    public final /* synthetic */ boolean f17752q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5040a f17753r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5040a f17754s;

    /* renamed from: t */
    public final /* synthetic */ Object f17755t;

    /* renamed from: u */
    public final /* synthetic */ Object f17756u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC0906e f17757v;

    public C4574r(String str, String str2, String str3, InterfaceC5045f interfaceC5045f, InterfaceC5040a interfaceC5040a, boolean z8, String str4, InterfaceC5040a interfaceC5040a2, boolean z9) {
        this.f17750o = str;
        this.f17751p = str2;
        this.f17755t = str3;
        this.f17757v = interfaceC5045f;
        this.f17753r = interfaceC5040a;
        this.f17749n = z8;
        this.f17756u = str4;
        this.f17754s = interfaceC5040a2;
        this.f17752q = z9;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x017c, code lost:
    
        if (r9 == r7) goto L42;
     */
    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        String str;
        String str2;
        Object obj4;
        InterfaceC5040a interfaceC5040a;
        C1386i c1386i;
        C1386i c1386i2;
        C1386i c1386i3;
        String str3;
        String str4;
        boolean m8520g;
        Object m8497O;
        switch (this.f17748m) {
            case 0:
                C0183B c0183b = (C0183B) obj;
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h(c0183b, "$this$MidnightModal");
                if ((intValue & 6) == 0) {
                    intValue |= c5155q.m8520g(c0183b) ? 4 : 2;
                }
                if ((intValue & 19) == 18 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    AbstractC4582z.m7613l(this.f17750o, this.f17751p, (String) this.f17755t, null, c5155q, 0);
                    c5155q.m8506Y(-1233387041);
                    InterfaceC5045f interfaceC5045f = (InterfaceC5045f) this.f17757v;
                    if (interfaceC5045f != null) {
                        if (1.0f <= 0.0d) {
                            throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero");
                        }
                        InterfaceC7738q m15015T = AbstractC8970b.m15015T(new LayoutWeightElement(1.0f, false), AbstractC8970b.m15009J(c5155q));
                        C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q, 0);
                        int i8 = c5155q.f20740P;
                        InterfaceC5142j0 m8533n = c5155q.m8533n();
                        InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m15015T);
                        InterfaceC1392l.f4899d.getClass();
                        C1388j c1388j = C1390k.f4891b;
                        c5155q.m8513c0();
                        if (c5155q.f20739O) {
                            c5155q.m8532m(c1388j);
                        } else {
                            c5155q.m8531l0();
                        }
                        AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m591a);
                        AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
                        C1386i c1386i4 = C1390k.f4896g;
                        if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i8))) {
                            AbstractC10303E.m16437A(i8, c5155q, i8, c1386i4);
                        }
                        AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
                        interfaceC5045f.mo360e(C0183B.f648a, c5155q, 6);
                        c5155q.m8536q(true);
                    }
                    c5155q.m8536q(false);
                    C7735n c7735n = C7735n.f31624m;
                    InterfaceC7738q m10201l = AbstractC6075a.m10201l(AbstractC6079e.m10214e(c7735n, 1.0f), 0.0f, 18, 0.0f, 0.0f, 13);
                    C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f807b, C7723b.f31609w, c5155q, 54);
                    int i9 = c5155q.f20740P;
                    InterfaceC5142j0 m8533n2 = c5155q.m8533n();
                    InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, m10201l);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j2 = C1390k.f4891b;
                    c5155q.m8513c0();
                    if (c5155q.f20739O) {
                        c5155q.m8532m(c1388j2);
                    } else {
                        c5155q.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m589b);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n2);
                    C1386i c1386i5 = C1390k.f4896g;
                    if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i9))) {
                        AbstractC10303E.m16437A(i9, c5155q, i9, c1386i5);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c2);
                    c5155q.m8506Y(1173476881);
                    boolean z8 = this.f17749n;
                    AbstractC4582z.m7615n(0, 24, this.f17753r, c5155q, AbstractC6075a.m10201l(AbstractC4537L.m7594l(c7735n, z8), 0.0f, 0.0f, 6, 0.0f, 11), "Cancel", false, false);
                    c5155q.m8536q(false);
                    AbstractC4582z.m7609h(0, 0, this.f17754s, c5155q, AbstractC4537L.m7594l(c7735n, !z8), (String) this.f17756u, this.f17752q, z8);
                    c5155q.m8536q(true);
                }
                return C0900B.f3255a;
            default:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0183B) obj, "$this$MidnightModal");
                if ((intValue2 & 17) == 16 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    boolean z9 = this.f17749n;
                    if (z9) {
                        String str5 = this.f17750o;
                        if (str5 == null) {
                            str5 = "your account";
                        }
                        str = "Connected as ".concat(str5);
                    } else {
                        str = "Sign in";
                    }
                    AbstractC4582z.m7613l("OpenSubtitles", str, z9 ? "Enter credentials below only to reconnect with another account." : "Use a free OpenSubtitles.com account. Credentials are encrypted on this device so the app can renew its short-lived API session automatically.", null, c5155q2, 6);
                    C7735n c7735n2 = C7735n.f31624m;
                    InterfaceC7738q m10201l2 = AbstractC6075a.m10201l(AbstractC6079e.m10214e(c7735n2, 1.0f), 0.0f, 14, 0.0f, 0.0f, 13);
                    C0181A m591a2 = AbstractC0266y.m591a(AbstractC0240l.m577h(10), C7723b.f31611y, c5155q2, 6);
                    int i10 = c5155q2.f20740P;
                    InterfaceC5142j0 m8533n3 = c5155q2.m8533n();
                    InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q2, m10201l2);
                    InterfaceC1392l.f4899d.getClass();
                    InterfaceC5040a interfaceC5040a2 = C1390k.f4891b;
                    c5155q2.m8513c0();
                    if (c5155q2.f20739O) {
                        c5155q2.m8532m(interfaceC5040a2);
                    } else {
                        c5155q2.m8531l0();
                    }
                    C1386i c1386i6 = C1390k.f4895f;
                    AbstractC5157r.m8579d0(c1386i6, c5155q2, m591a2);
                    C1386i c1386i7 = C1390k.f4894e;
                    AbstractC5157r.m8579d0(c1386i7, c5155q2, m8533n3);
                    C1386i c1386i8 = C1390k.f4896g;
                    if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i10))) {
                        AbstractC10303E.m16437A(i10, c5155q2, i10, c1386i8);
                    }
                    C1386i c1386i9 = C1390k.f4893d;
                    AbstractC5157r.m8579d0(c1386i9, c5155q2, m13360c3);
                    InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) this.f17755t;
                    String str6 = (String) interfaceC5122Z.getValue();
                    boolean z10 = this.f17752q;
                    boolean z11 = !z10;
                    InterfaceC7738q m10214e = AbstractC6079e.m10214e(c7735n2, 1.0f);
                    c5155q2.m8506Y(5004770);
                    boolean m8520g2 = c5155q2.m8520g(interfaceC5122Z);
                    Object m8497O2 = c5155q2.m8497O();
                    Object obj5 = C5145l.f20694a;
                    if (m8520g2 || m8497O2 == obj5) {
                        str2 = "Sign in";
                        m8497O2 = new C6371W(14, interfaceC5122Z);
                        c5155q2.m8525i0(m8497O2);
                    } else {
                        str2 = "Sign in";
                    }
                    c5155q2.m8536q(false);
                    AbstractC4288P1.m7427a(str6, (InterfaceC5042c) m8497O2, m10214e, z11, null, AbstractC7293r.f29901n, null, null, null, null, false, null, null, null, true, 0, 0, null, null, c5155q2, 1573248, 12582912, 8257456);
                    InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) this.f17756u;
                    String str7 = (String) interfaceC5122Z2.getValue();
                    C5208v c5208v = new C5208v();
                    InterfaceC7738q m10214e2 = AbstractC6079e.m10214e(c7735n2, 1.0f);
                    c5155q2.m8506Y(5004770);
                    boolean m8520g3 = c5155q2.m8520g(interfaceC5122Z2);
                    Object m8497O3 = c5155q2.m8497O();
                    if (!m8520g3) {
                        obj4 = obj5;
                        break;
                    } else {
                        obj4 = obj5;
                    }
                    m8497O3 = new C6371W(15, interfaceC5122Z2);
                    c5155q2.m8525i0(m8497O3);
                    c5155q2.m8536q(false);
                    Object obj6 = obj4;
                    AbstractC4288P1.m7427a(str7, (InterfaceC5042c) m8497O3, m10214e2, z11, null, AbstractC7293r.f29902o, null, null, null, null, false, c5208v, null, null, true, 0, 0, null, null, c5155q2, 1573248, 12582912, 8241072);
                    c5155q2.m8536q(true);
                    c5155q2.m8506Y(-1930917554);
                    String str8 = this.f17751p;
                    if (str8 != null) {
                        AbstractC4582z.m7610i(str8, null, EnumC4526A.f17482o, c5155q2, 384, 2);
                    }
                    c5155q2.m8536q(false);
                    InterfaceC7738q m10201l3 = AbstractC6075a.m10201l(AbstractC6079e.m10214e(c7735n2, 1.0f), 0.0f, 18, 0.0f, 0.0f, 13);
                    C7729h c7729h = C7723b.f31609w;
                    C0265x0 m589b2 = AbstractC0261v0.m589b(AbstractC0240l.f806a, c7729h, c5155q2, 48);
                    int i11 = c5155q2.f20740P;
                    InterfaceC5142j0 m8533n4 = c5155q2.m8533n();
                    InterfaceC7738q m13360c4 = AbstractC7739r.m13360c(c5155q2, m10201l3);
                    c5155q2.m8513c0();
                    if (c5155q2.f20739O) {
                        interfaceC5040a = interfaceC5040a2;
                        c5155q2.m8532m(interfaceC5040a);
                    } else {
                        interfaceC5040a = interfaceC5040a2;
                        c5155q2.m8531l0();
                    }
                    AbstractC5157r.m8579d0(c1386i6, c5155q2, m589b2);
                    AbstractC5157r.m8579d0(c1386i7, c5155q2, m8533n4);
                    if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i11))) {
                        c1386i = c1386i8;
                        AbstractC10303E.m16437A(i11, c5155q2, i11, c1386i);
                    } else {
                        c1386i = c1386i8;
                    }
                    AbstractC5157r.m8579d0(c1386i9, c5155q2, m13360c4);
                    c5155q2.m8506Y(1442844962);
                    if (z9) {
                        c1386i3 = c1386i9;
                        c1386i2 = c1386i;
                        AbstractC4582z.m7615n(24582, 4, this.f17753r, c5155q2, null, "Sign out", z11, true);
                    } else {
                        c1386i2 = c1386i;
                        c1386i3 = c1386i9;
                    }
                    c5155q2.m8536q(false);
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
                    }
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true);
                    C0265x0 m589b3 = AbstractC0261v0.m589b(AbstractC0240l.f807b, c7729h, c5155q2, 54);
                    int i12 = c5155q2.f20740P;
                    InterfaceC5142j0 m8533n5 = c5155q2.m8533n();
                    InterfaceC7738q m13360c5 = AbstractC7739r.m13360c(c5155q2, layoutWeightElement);
                    c5155q2.m8513c0();
                    if (c5155q2.f20739O) {
                        c5155q2.m8532m(interfaceC5040a);
                    } else {
                        c5155q2.m8531l0();
                    }
                    AbstractC5157r.m8579d0(c1386i6, c5155q2, m589b3);
                    AbstractC5157r.m8579d0(c1386i7, c5155q2, m8533n5);
                    if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i12))) {
                        AbstractC10303E.m16437A(i12, c5155q2, i12, c1386i2);
                    }
                    AbstractC5157r.m8579d0(c1386i3, c5155q2, m13360c5);
                    AbstractC4582z.m7615n(6, 20, this.f17754s, c5155q2, null, "Cancel", z11, false);
                    if (z10) {
                        str4 = "Signing in…";
                    } else if (z9) {
                        str4 = "Reconnect";
                    } else {
                        str3 = str2;
                        boolean z12 = (!z10 || AbstractC7049p.m12354c1((String) interfaceC5122Z.getValue()) || AbstractC7049p.m12354c1((String) interfaceC5122Z2.getValue())) ? false : true;
                        InterfaceC7738q m10201l4 = AbstractC6075a.m10201l(c7735n2, 4, 0.0f, 0.0f, 0.0f, 14);
                        c5155q2.m8506Y(-1746271574);
                        Object obj7 = (InterfaceC5044e) this.f17757v;
                        m8520g = c5155q2.m8520g(obj7) | c5155q2.m8520g(interfaceC5122Z) | c5155q2.m8520g(interfaceC5122Z2);
                        m8497O = c5155q2.m8497O();
                        if (!m8520g || m8497O == obj6) {
                            m8497O = new C2492k2(obj7, interfaceC5122Z, interfaceC5122Z2, 27);
                            c5155q2.m8525i0(m8497O);
                        }
                        c5155q2.m8536q(false);
                        AbstractC4582z.m7609h(24960, 0, (InterfaceC5040a) m8497O, c5155q2, m10201l4, str3, z12, false);
                        c5155q2.m8536q(true);
                        c5155q2.m8536q(true);
                    }
                    str3 = str4;
                    if (!z10) {
                    }
                    InterfaceC7738q m10201l42 = AbstractC6075a.m10201l(c7735n2, 4, 0.0f, 0.0f, 0.0f, 14);
                    c5155q2.m8506Y(-1746271574);
                    Object obj72 = (InterfaceC5044e) this.f17757v;
                    m8520g = c5155q2.m8520g(obj72) | c5155q2.m8520g(interfaceC5122Z) | c5155q2.m8520g(interfaceC5122Z2);
                    m8497O = c5155q2.m8497O();
                    if (!m8520g) {
                    }
                    m8497O = new C2492k2(obj72, interfaceC5122Z, interfaceC5122Z2, 27);
                    c5155q2.m8525i0(m8497O);
                    c5155q2.m8536q(false);
                    AbstractC4582z.m7609h(24960, 0, (InterfaceC5040a) m8497O, c5155q2, m10201l42, str3, z12, false);
                    c5155q2.m8536q(true);
                    c5155q2.m8536q(true);
                }
                return C0900B.f3255a;
        }
    }

    public C4574r(boolean z8, String str, String str2, boolean z9, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, InterfaceC5044e interfaceC5044e) {
        this.f17749n = z8;
        this.f17750o = str;
        this.f17751p = str2;
        this.f17752q = z9;
        this.f17755t = interfaceC5122Z;
        this.f17756u = interfaceC5122Z2;
        this.f17753r = interfaceC5040a;
        this.f17754s = interfaceC5040a2;
        this.f17757v = interfaceC5044e;
    }
}
