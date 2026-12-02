package p184V4;

import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.layout.AbstractC6075a;
import p008B.AbstractC0203L;
import p008B.InterfaceC0262w;
import p041E6.C0900B;
import p069I.AbstractC1523g;
import p109M4.C3022S;
import p121O0.AbstractC3225m;
import p129P.AbstractC3488b;
import p129P.AbstractC3489c;
import p133P4.C3518i;
import p162T.AbstractC4237E3;
import p162T.AbstractC4239F0;
import p162T.AbstractC4454z;
import p180V0.C4871t;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p261e0.AbstractC6929b;
import p282g5.AbstractC7504j;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p333m0.AbstractC10102f;
import p359p0.AbstractC10513V;
import p399u.InterfaceC11202y;
import p408v0.C11428g;

/* renamed from: V4.w0 */
/* loaded from: classes.dex */
public final class C5026w0 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f20405m;

    /* renamed from: n */
    public final /* synthetic */ Object f20406n;

    public /* synthetic */ C5026w0(int i8, Object obj) {
        this.f20405m = i8;
        this.f20406n = obj;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        switch (this.f20405m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0262w) obj, "$this$BadgedBox");
                if ((intValue & 17) == 16 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) this.f20406n;
                    if (((Number) interfaceC5122Z.getValue()).intValue() > 0) {
                        AbstractC4454z.m7520a(null, 0L, 0L, AbstractC6929b.m12224b(1557108282, new C3022S(2, interfaceC5122Z), c5155q), c5155q, 3072);
                    }
                }
                break;
            case 1:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0262w) obj, "$this$BadgedBox");
                if ((intValue2 & 17) == 16 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    C11428g m6446Z = AbstractC3489c.m6446Z();
                    InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) this.f20406n;
                    AbstractC4239F0.m7398b(m6446Z, ((Number) interfaceC5122Z2.getValue()).intValue() > 0 ? AbstractC0203L.m513n("Notifications, ", ((Number) interfaceC5122Z2.getValue()).intValue(), " unread") : "Notifications", null, 0L, c5155q2, 0, 12);
                }
                break;
            default:
                C5155q c5155q3 = (C5155q) obj2;
                ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC11202y) obj, "$this$AnimatedVisibility");
                long m13028f = AbstractC7504j.m13028f(c5155q3);
                long m6368I = AbstractC3488b.m6368I(18);
                C4871t c4871t = C4871t.f19473t;
                float f8 = 999;
                InterfaceC7738q m10198i = AbstractC6075a.m10198i(AbstractC10102f.m16044K(AbstractC6065a.m10176b(AbstractC10102f.m16047N(C7735n.f31624m, AbstractC1523g.m3266b(f8)), AbstractC7504j.m13026d(c5155q3), AbstractC10513V.f44630a), 1, AbstractC7504j.m13023a(c5155q3).f30951d, AbstractC1523g.m3266b(f8)), 24, 14);
                c5155q3.m8506Y(1849434622);
                Object m8497O = c5155q3.m8497O();
                if (m8497O == C5145l.f20694a) {
                    m8497O = new C3518i(7);
                    c5155q3.m8525i0(m8497O);
                }
                c5155q3.m8536q(false);
                AbstractC4237E3.m7395b((String) this.f20406n, AbstractC3225m.m5612a(m10198i, false, (InterfaceC5042c) m8497O), m13028f, m6368I, c4871t, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q3, 199680, 0, 131024);
                break;
        }
        return C0900B.f3255a;
    }
}
