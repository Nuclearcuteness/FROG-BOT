package p184V4;

import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import p008B.AbstractC0240l;
import p008B.AbstractC0261v0;
import p008B.C0265x0;
import p041E6.C0900B;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p069I.AbstractC1523g;
import p091K4.C2268T9;
import p129P.AbstractC3489c;
import p137Q0.C3617M;
import p141Q4.AbstractC3692p;
import p141Q4.C3693q;
import p150R4.C3984z1;
import p162T.AbstractC4237E3;
import p162T.AbstractC4239F0;
import p162T.AbstractC4277M3;
import p162T.AbstractC4362g2;
import p162T.C4224C0;
import p162T.C4272L3;
import p180V0.C4871t;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p222a.AbstractC5852a;
import p235b1.C6307i;
import p261e0.AbstractC6929b;
import p282g5.AbstractC7504j;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p300i5.AbstractC7972S3;
import p349o.AbstractC10303E;

/* renamed from: V4.o */
/* loaded from: classes3.dex */
public final class C5001o implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f20216m;

    /* renamed from: n */
    public final /* synthetic */ boolean f20217n;

    /* renamed from: o */
    public final /* synthetic */ String f20218o;

    public /* synthetic */ C5001o(String str, boolean z8, int i8) {
        this.f20216m = i8;
        this.f20218o = str;
        this.f20217n = z8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        long m13028f;
        switch (this.f20216m) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    boolean z8 = this.f20217n;
                    AbstractC4239F0.m7398b(z8 ? AbstractC7972S3.m13604s() : AbstractC5852a.m9640C(), AbstractC5147m.m8443n("Move ", this.f20218o, z8 ? " up" : " down"), null, 0L, c5155q, 0, 12);
                }
                break;
            case 1:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    AbstractC4237E3.m7395b(this.f20218o, AbstractC6075a.m10199j(C7735n.f31624m, 0.0f, 10, 1), 0L, 0L, this.f20217n ? C4871t.f19475v : C4871t.f19473t, null, 0L, new C6307i(3), 0L, 0, false, 1, 0, null, ((C4272L3) c5155q2.m8530l(AbstractC4277M3.f16205a)).f16152m, c5155q2, 48, 3072, 56796);
                }
                break;
            case 2:
                C5155q c5155q3 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    boolean z9 = this.f20217n;
                    String str = this.f20218o;
                    if (z9) {
                        str = AbstractC5147m.m8427F("Not ", str);
                    }
                    AbstractC4237E3.m7395b(str, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q3, 0, 0, 131070);
                }
                break;
            case 3:
                C5155q c5155q4 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q4.m8487E()) {
                    c5155q4.m8500S();
                } else {
                    C3693q m6858c = AbstractC3692p.m6858c(c5155q4);
                    C4224C0 m6866h = m6858c.m6866h(AbstractC4362g2.m7474i(c5155q4));
                    InterfaceC7738q m6856a = AbstractC3692p.m6856a(C7735n.f31624m, m6858c, AbstractC1523g.f5359a, 0.0f, c5155q4, 6, 4);
                    c5155q4.m8506Y(5004770);
                    String str2 = this.f20218o;
                    boolean m8520g = c5155q4.m8520g(str2);
                    Object m8497O = c5155q4.m8497O();
                    if (m8520g || m8497O == C5145l.f20694a) {
                        m8497O = new C2268T9(str2, 3);
                        c5155q4.m8525i0(m8497O);
                    }
                    c5155q4.m8536q(false);
                    AbstractC4362g2.m7468c((InterfaceC5040a) m8497O, m6856a, false, m6866h, AbstractC6929b.m12224b(-1247817089, new C3984z1(this.f20217n, m6858c, 2), c5155q4), c5155q4, 196608, 20);
                }
                break;
            default:
                C5155q c5155q5 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q5.m8487E()) {
                    c5155q5.m8500S();
                } else {
                    C7735n c7735n = C7735n.f31624m;
                    InterfaceC7738q m10198i = AbstractC6075a.m10198i(AbstractC6079e.m10214e(c7735n, 1.0f), 16, 14);
                    C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(12), C7723b.f31609w, c5155q5, 54);
                    int i8 = c5155q5.f20740P;
                    InterfaceC5142j0 m8533n = c5155q5.m8533n();
                    InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q5, m10198i);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j = C1390k.f4891b;
                    c5155q5.m8513c0();
                    if (c5155q5.f20739O) {
                        c5155q5.m8532m(c1388j);
                    } else {
                        c5155q5.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q5, m589b);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q5, m8533n);
                    C1386i c1386i = C1390k.f4896g;
                    if (c5155q5.f20739O || !AbstractC5444k.m9023c(c5155q5.m8497O(), Integer.valueOf(i8))) {
                        AbstractC10303E.m16437A(i8, c5155q5, i8, c1386i);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q5, m13360c);
                    AbstractC4239F0.m7398b(AbstractC3489c.m6448a0(), null, AbstractC6079e.m10221l(c7735n, 20), AbstractC7504j.m13023a(c5155q5).f30949b, c5155q5, 432, 0);
                    String str3 = this.f20218o;
                    String str4 = str3.length() == 0 ? this.f20217n ? "Buscar ajustes" : "Search settings" : str3;
                    C3617M c3617m = ((C4272L3) c5155q5.m8530l(AbstractC4277M3.f16205a)).f16147h;
                    if (str3.length() == 0) {
                        c5155q5.m8506Y(-1027010980);
                        m13028f = AbstractC7504j.m13023a(c5155q5).f30949b;
                    } else {
                        c5155q5.m8506Y(-1027010341);
                        m13028f = AbstractC7504j.m13028f(c5155q5);
                    }
                    c5155q5.m8536q(false);
                    AbstractC4237E3.m7395b(str4, null, m13028f, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, null, c3617m, c5155q5, 0, 3120, 55290);
                    c5155q5.m8536q(true);
                }
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C5001o(boolean z8, String str, int i8) {
        this.f20216m = i8;
        this.f20217n = z8;
        this.f20218o = str;
    }
}
