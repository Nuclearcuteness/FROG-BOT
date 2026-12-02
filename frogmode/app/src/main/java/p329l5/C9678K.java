package p329l5;

import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import p008B.AbstractC0240l;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p017C.C0404d;
import p026D.C0511s;
import p041E6.C0900B;
import p062H0.C1386i;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p137Q0.C3617M;
import p162T.AbstractC4237E3;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5157r;
import p188W.C5130d0;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p193W4.C5273I1;
import p195W6.AbstractC5444k;
import p235b1.C6307i;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p320k5.C9180U6;
import p349o.AbstractC10303E;

/* renamed from: l5.K */
/* loaded from: classes3.dex */
public final class C9678K implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f40858m;

    /* renamed from: n */
    public final /* synthetic */ C9180U6 f40859n;

    /* renamed from: o */
    public final /* synthetic */ C5130d0 f40860o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5122Z f40861p;

    public /* synthetic */ C9678K(C9180U6 c9180u6, C5130d0 c5130d0, InterfaceC5122Z interfaceC5122Z, int i8) {
        this.f40858m = i8;
        this.f40859n = c9180u6;
        this.f40860o = c5130d0;
        this.f40861p = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        switch (this.f40858m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0511s) obj, "$this$item");
                if ((intValue & 17) == 16 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    C7735n c7735n = C7735n.f31624m;
                    InterfaceC7738q m10198i = AbstractC6075a.m10198i(AbstractC6079e.m10214e(c7735n, 1.0f), 18, 20);
                    C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31612z, c5155q, 48);
                    int i8 = c5155q.f20740P;
                    InterfaceC5142j0 m8533n = c5155q.m8533n();
                    InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10198i);
                    InterfaceC1392l.f4899d.getClass();
                    InterfaceC5040a interfaceC5040a = C1390k.f4891b;
                    c5155q.m8513c0();
                    if (c5155q.f20739O) {
                        c5155q.m8532m(interfaceC5040a);
                    } else {
                        c5155q.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m591a);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
                    C1386i c1386i = C1390k.f4896g;
                    if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i8))) {
                        AbstractC10303E.m16437A(i8, c5155q, i8, c1386i);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
                    String str = (String) this.f40861p.getValue();
                    if (str == null) {
                        str = "";
                    }
                    C3617M c3617m = AbstractC9820Z7.f41708g;
                    C9180U6 c9180u6 = this.f40859n;
                    AbstractC4237E3.m7395b(str, null, c9180u6.f38622c, 0L, null, null, 0L, new C6307i(3), 0L, 0, false, 0, 0, null, c3617m, c5155q, 0, 1572864, 65018);
                    C3617M c3617m2 = AbstractC9820Z7.f41707f;
                    c5155q.m8506Y(5004770);
                    C5130d0 c5130d0 = this.f40860o;
                    boolean m8520g = c5155q.m8520g(c5130d0);
                    Object m8497O = c5155q.m8497O();
                    if (m8520g || m8497O == C5145l.f20694a) {
                        m8497O = new C5273I1(c5130d0, 10);
                        c5155q.m8525i0(m8497O);
                    }
                    c5155q.m8536q(false);
                    AbstractC4237E3.m7395b("Retry creator", AbstractC6075a.m10197h(AbstractC6065a.m10179e(c7735n, false, null, null, (InterfaceC5040a) m8497O, 7), 14), c9180u6.f38620a, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m2, c5155q, 6, 1572864, 65528);
                    c5155q.m8536q(true);
                }
                break;
            default:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue2 & 17) == 16 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    String str2 = (String) this.f40861p.getValue();
                    if (str2 == null) {
                        str2 = "";
                    }
                    String concat = str2.concat("  TAP TO RETRY");
                    C3617M c3617m3 = AbstractC9820Z7.f41710i;
                    long j8 = this.f40859n.f38622c;
                    InterfaceC7738q m10198i2 = AbstractC6075a.m10198i(C7735n.f31624m, 20, 8);
                    c5155q2.m8506Y(5004770);
                    C5130d0 c5130d02 = this.f40860o;
                    boolean m8520g2 = c5155q2.m8520g(c5130d02);
                    Object m8497O2 = c5155q2.m8497O();
                    if (m8520g2 || m8497O2 == C5145l.f20694a) {
                        m8497O2 = new C5273I1(c5130d02, 21);
                        c5155q2.m8525i0(m8497O2);
                    }
                    c5155q2.m8536q(false);
                    AbstractC4237E3.m7395b(concat, AbstractC6065a.m10179e(m10198i2, false, null, null, (InterfaceC5040a) m8497O2, 7), j8, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m3, c5155q2, 0, 1572864, 65528);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
