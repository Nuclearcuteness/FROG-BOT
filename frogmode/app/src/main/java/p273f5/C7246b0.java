package p273f5;

import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import java.util.List;
import p008B.C0183B;
import p017C.C0404d;
import p041E6.C0900B;
import p162T.AbstractC4288P1;
import p167T4.AbstractC4537L;
import p167T4.AbstractC4554b0;
import p167T4.AbstractC4582z;
import p167T4.EnumC4526A;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p188W.C5112U;
import p188W.C5136g0;
import p188W.C5145l;
import p188W.C5155q;
import p189W0.C5208v;
import p195W6.AbstractC5444k;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;

/* renamed from: f5.b0 */
/* loaded from: classes3.dex */
public final class C7246b0 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f29462m;

    /* renamed from: n */
    public final /* synthetic */ C5136g0 f29463n;

    /* renamed from: o */
    public final /* synthetic */ C5136g0 f29464o;

    /* renamed from: p */
    public final /* synthetic */ C5136g0 f29465p;

    public /* synthetic */ C7246b0(C5136g0 c5136g0, C5136g0 c5136g02, C5136g0 c5136g03, int i8) {
        this.f29462m = i8;
        this.f29463n = c5136g0;
        this.f29464o = c5136g02;
        this.f29465p = c5136g03;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        int i8 = 2;
        C0900B c0900b = C0900B.f3255a;
        C5136g0 c5136g0 = this.f29465p;
        C5136g0 c5136g02 = this.f29464o;
        C5112U c5112u = C5145l.f20694a;
        C5136g0 c5136g03 = this.f29463n;
        int i9 = 1;
        switch (this.f29462m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0183B) obj, "$this$MidnightConfirmDialog");
                if ((intValue & 17) != 16 || !c5155q.m8487E()) {
                    String str = (String) c5136g03.getValue();
                    boolean z8 = !((Boolean) c5136g02.getValue()).booleanValue();
                    C5208v c5208v = new C5208v();
                    InterfaceC7738q m10201l = AbstractC6075a.m10201l(AbstractC6079e.m10214e(C7735n.f31624m, 1.0f), 0.0f, 12, 0.0f, 0.0f, 13);
                    c5155q.m8506Y(-1633490746);
                    Object m8497O = c5155q.m8497O();
                    if (m8497O == c5112u) {
                        m8497O = new C7199F(c5136g03, c5136g0, 1);
                        c5155q.m8525i0(m8497O);
                    }
                    c5155q.m8536q(false);
                    AbstractC4288P1.m7427a(str, (InterfaceC5042c) m8497O, m10201l, z8, null, AbstractC7293r.f29888a, null, null, null, null, false, c5208v, null, null, true, 0, 0, null, null, c5155q, 1573296, 12582912, 8241072);
                    String str2 = (String) c5136g0.getValue();
                    c5155q.m8506Y(-827199455);
                    if (str2 != null) {
                        AbstractC4582z.m7610i(str2, null, EnumC4526A.f17482o, c5155q, 384, 2);
                    }
                    c5155q.m8536q(false);
                    AbstractC4537L.m7584b(6, 2, c5155q, null, "Leave it blank to restore everything except the logins.");
                    break;
                } else {
                    c5155q.m8500S();
                    break;
                }
            case 1:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue2 & 17) != 16 || !c5155q2.m8487E()) {
                    List list = AbstractC7277l1.f29576a;
                    boolean z9 = !((Boolean) c5136g03.getValue()).booleanValue();
                    boolean booleanValue = ((Boolean) c5136g03.getValue()).booleanValue();
                    boolean z10 = !((Boolean) c5136g03.getValue()).booleanValue();
                    c5155q2.m8506Y(-1633490746);
                    Object m8497O2 = c5155q2.m8497O();
                    if (m8497O2 == c5112u) {
                        m8497O2 = new C7234W(c5136g02, c5136g0, i9);
                        c5155q2.m8525i0(m8497O2);
                    }
                    c5155q2.m8536q(false);
                    AbstractC4554b0.m7596b("Back up to a file", null, "Settings, saved anime, Continue Watching — and your logins if you want them", null, (InterfaceC5040a) m8497O2, z9, false, booleanValue, z10, null, null, null, c5155q2, 24966, 0, 7754);
                    break;
                } else {
                    c5155q2.m8500S();
                    break;
                }
            default:
                C5155q c5155q3 = (C5155q) obj2;
                int intValue3 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue3 & 17) != 16 || !c5155q3.m8487E()) {
                    List list2 = AbstractC7277l1.f29576a;
                    boolean z11 = !((Boolean) c5136g03.getValue()).booleanValue();
                    boolean booleanValue2 = ((Boolean) c5136g03.getValue()).booleanValue();
                    c5155q3.m8506Y(-1633490746);
                    Object m8497O3 = c5155q3.m8497O();
                    if (m8497O3 == c5112u) {
                        m8497O3 = new C7234W(c5136g02, c5136g0, i8);
                        c5155q3.m8525i0(m8497O3);
                    }
                    c5155q3.m8536q(false);
                    AbstractC4554b0.m7596b("Send diagnostics", null, "Creates a redacted debugging ZIP and lets you send it", null, (InterfaceC5040a) m8497O3, z11, false, booleanValue2, false, null, null, null, c5155q3, 24966, 0, 8010);
                    break;
                } else {
                    c5155q3.m8500S();
                    break;
                }
                break;
        }
        return c0900b;
    }
}
