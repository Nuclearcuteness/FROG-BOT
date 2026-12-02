package p159S4;

import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import com.anilili.data.model.Media;
import java.util.List;
import p008B.AbstractC0203L;
import p008B.AbstractC0240l;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.InterfaceC0267y0;
import p017C.C0404d;
import p039E4.AbstractC0802E;
import p039E4.C0799B;
import p041E6.C0900B;
import p041E6.C0907f;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p100L4.EnumC2923o;
import p129P.AbstractC3487a;
import p129P.AbstractC3488b;
import p150R4.C3883f0;
import p162T.AbstractC4237E3;
import p162T.AbstractC4239F0;
import p162T.AbstractC4352e2;
import p167T4.AbstractC4554b0;
import p180V0.C4871t;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5136g0;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p261e0.AbstractC6929b;
import p273f5.AbstractC7274k1;
import p273f5.AbstractC7277l1;
import p273f5.C7317z;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p320k5.C9014C1;
import p320k5.C9180U6;
import p320k5.C9181U7;
import p320k5.C9193W1;
import p329l5.AbstractC9761T2;
import p329l5.AbstractC9778V1;
import p329l5.AbstractC9820Z7;
import p349o.AbstractC10303E;
import p408v0.C11428g;

/* renamed from: S4.I1 */
/* loaded from: classes3.dex */
public final class C4081I1 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f14950m;

    /* renamed from: n */
    public final /* synthetic */ boolean f14951n;

    /* renamed from: o */
    public final /* synthetic */ Object f14952o;

    /* renamed from: p */
    public final /* synthetic */ Object f14953p;

    public C4081I1(C9193W1 c9193w1, C9180U6 c9180u6, boolean z8) {
        this.f14950m = 2;
        this.f14952o = c9193w1;
        this.f14953p = c9180u6;
        this.f14951n = z8;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        String m8427F;
        String str;
        boolean z8;
        C5155q c5155q;
        C5112U c5112u = C5145l.f20694a;
        int i8 = 5;
        C0900B c0900b = C0900B.f3255a;
        Object obj4 = this.f14952o;
        Object obj5 = this.f14953p;
        boolean z9 = this.f14951n;
        switch (this.f14950m) {
            case 0:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$Button");
                if ((intValue & 17) == 16 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    C11428g m6312Q = AbstractC3487a.m6312Q();
                    C7735n c7735n = C7735n.f31624m;
                    AbstractC4239F0.m7398b(m6312Q, null, AbstractC6079e.m10221l(c7735n, 21), 0L, c5155q2, 432, 8);
                    String str2 = "Watch";
                    C0799B c0799b = (C0799B) obj5;
                    if (z9) {
                        String format = ((Media) obj4).getFormat();
                        boolean z10 = c0799b != null;
                        if (AbstractC3488b.m6374O(format) && z10) {
                            str2 = "Continue movie";
                        } else if (AbstractC3488b.m6374O(format)) {
                            str2 = "Watch movie";
                        } else if (z10) {
                            str2 = "Continue";
                        }
                    } else if (c0799b != null && (m8427F = AbstractC5147m.m8427F("Continue E", AbstractC0802E.m1836b(c0799b.f2864d))) != null) {
                        str = m8427F;
                        AbstractC4237E3.m7395b(str, AbstractC6075a.m10201l(c7735n, 7, 0.0f, 0.0f, 0.0f, 14), 0L, 0L, C4871t.f19475v, null, 0L, null, 0L, 2, false, 1, 0, null, null, c5155q2, 196656, 3504, 116700);
                    }
                    str = str2;
                    AbstractC4237E3.m7395b(str, AbstractC6075a.m10201l(c7735n, 7, 0.0f, 0.0f, 0.0f, 14), 0L, 0L, C4871t.f19475v, null, 0L, null, 0L, 2, false, 1, 0, null, null, c5155q2, 196656, 3504, 116700);
                }
                return c0900b;
            case 1:
                C5155q c5155q3 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue2 & 17) == 16 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    List list = AbstractC7277l1.f29576a;
                    EnumC2923o enumC2923o = (EnumC2923o) ((InterfaceC5122Z) obj4).getValue();
                    int i9 = AbstractC7274k1.f29563b[enumC2923o.ordinal()];
                    String str3 = enumC2923o.f10562n;
                    if (i9 == 1) {
                        int ordinal = enumC2923o.ordinal();
                        if (ordinal == 0) {
                            z8 = z9;
                        } else if (ordinal == 1) {
                            z8 = false;
                        } else {
                            if (ordinal != 2) {
                                throw new C0907f();
                            }
                            z8 = true;
                        }
                        EnumC2923o enumC2923o2 = z8 ? EnumC2923o.f10558r : EnumC2923o.f10557q;
                        StringBuilder m518s = AbstractC0203L.m518s(str3, " · ");
                        m518s.append(enumC2923o2.f10562n);
                        str3 = m518s.toString();
                    }
                    String str4 = str3;
                    c5155q3.m8506Y(5004770);
                    Object m8497O = c5155q3.m8497O();
                    if (m8497O == c5112u) {
                        m8497O = new C7317z((C5136g0) obj5, 17);
                        c5155q3.m8525i0(m8497O);
                    }
                    c5155q3.m8536q(false);
                    AbstractC4554b0.m7596b("Time format", null, "How clocks and air times are written", str4, (InterfaceC5040a) m8497O, false, false, false, false, null, null, null, c5155q3, 24966, 0, 8162);
                }
                return c0900b;
            case 2:
                C5155q c5155q4 = (C5155q) obj2;
                int intValue3 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue3 & 17) == 16 && c5155q4.m8487E()) {
                    c5155q4.m8500S();
                } else {
                    C7735n c7735n2 = C7735n.f31624m;
                    InterfaceC7738q m10197h = AbstractC6075a.m10197h(AbstractC6079e.m10214e(c7735n2, 1.0f), 20);
                    C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.m577h(8), C7723b.f31611y, c5155q4, 6);
                    int i10 = c5155q4.f20740P;
                    InterfaceC5142j0 m8533n = c5155q4.m8533n();
                    InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q4, m10197h);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j = C1390k.f4891b;
                    c5155q4.m8513c0();
                    if (c5155q4.f20739O) {
                        c5155q4.m8532m(c1388j);
                    } else {
                        c5155q4.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q4, m591a);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q4, m8533n);
                    C1386i c1386i = C1390k.f4896g;
                    if (c5155q4.f20739O || !AbstractC5444k.m9023c(c5155q4.m8497O(), Integer.valueOf(i10))) {
                        AbstractC10303E.m16437A(i10, c5155q4, i10, c1386i);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q4, m13360c);
                    C9193W1 c9193w1 = (C9193W1) obj4;
                    C9180U6 c9180u6 = (C9180U6) obj5;
                    if (c9193w1.m15349q()) {
                        c5155q4.m8506Y(753365183);
                        AbstractC4352e2.m7459d(0.0f, 0, 6, 28, c9180u6.f38620a, 0L, c5155q4, AbstractC6079e.m10214e(c7735n2, 1.0f));
                        c5155q = c5155q4;
                        c5155q.m8536q(false);
                    } else {
                        c5155q = c5155q4;
                        c5155q.m8506Y(1879578032);
                        AbstractC4237E3.m7395b(z9 ? "The music catalogue is unavailable." : "The audiobook catalogue is unavailable.", null, c9180u6.f38631l, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41706e, c5155q, 0, 1572864, 65530);
                        c5155q.m8506Y(5004770);
                        boolean m8520g = c5155q.m8520g(c9193w1);
                        Object m8497O2 = c5155q.m8497O();
                        if (m8520g || m8497O2 == c5112u) {
                            m8497O2 = new C9014C1(c9193w1, 5);
                            c5155q.m8525i0(m8497O2);
                        }
                        c5155q.m8536q(false);
                        AbstractC9778V1.m15952n("Retry catalogue", null, (InterfaceC5040a) m8497O2, null, false, false, c5155q, 24630, 40);
                        c5155q.m8536q(false);
                    }
                    c5155q.m8536q(true);
                }
                return c0900b;
            default:
                C5155q c5155q5 = (C5155q) obj2;
                int intValue4 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue4 & 17) == 16 && c5155q5.m8487E()) {
                    c5155q5.m8500S();
                } else {
                    AbstractC9761T2.m15922k((C9181U7) obj4, "Notifications", AbstractC6929b.m12224b(1722808737, new C3883f0(z9, (InterfaceC5040a) obj5, i8), c5155q5), c5155q5, 432, 0);
                }
                return c0900b;
        }
    }

    public C4081I1(C9181U7 c9181u7, boolean z8, InterfaceC5040a interfaceC5040a) {
        this.f14950m = 3;
        this.f14952o = c9181u7;
        this.f14951n = z8;
        this.f14953p = interfaceC5040a;
    }

    public /* synthetic */ C4081I1(boolean z8, Object obj, Object obj2, int i8) {
        this.f14950m = i8;
        this.f14951n = z8;
        this.f14952o = obj;
        this.f14953p = obj2;
    }
}
