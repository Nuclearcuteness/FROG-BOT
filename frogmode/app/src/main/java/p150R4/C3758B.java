package p150R4;

import p008B.C0183B;
import p041E6.C0900B;
import p167T4.AbstractC4582z;
import p175U4.C4782g;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5045f;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;

/* renamed from: R4.B */
/* loaded from: classes3.dex */
public final class C3758B implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f13582m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5040a f13583n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f13584o;

    public /* synthetic */ C3758B(InterfaceC5040a interfaceC5040a, InterfaceC5122Z interfaceC5122Z, int i8) {
        this.f13582m = i8;
        this.f13583n = interfaceC5040a;
        this.f13584o = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        switch (this.f13582m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0183B) obj, "$this$MidnightDialogHost");
                if ((intValue & 17) == 16 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    AbstractC4582z.m7606e(null, null, null, "Close", this.f13583n, ((String) this.f13584o.getValue()) == null, null, null, c5155q, 3072, 199);
                }
                break;
            case 1:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0183B) obj, "$this$MidnightDialogHost");
                if ((intValue2 & 17) == 16 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    AbstractC4582z.m7606e(null, null, null, "Cancel", this.f13583n, !((Boolean) this.f13584o.getValue()).booleanValue(), null, null, c5155q2, 3072, 199);
                }
                break;
            case 2:
                C5155q c5155q3 = (C5155q) obj2;
                int intValue3 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0183B) obj, "$this$MidnightDialogHost");
                if ((intValue3 & 17) == 16 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    AbstractC4582z.m7606e(null, null, null, "Close", this.f13583n, ((String) this.f13584o.getValue()) == null, null, null, c5155q3, 3072, 199);
                }
                break;
            default:
                C5155q c5155q4 = (C5155q) obj2;
                int intValue4 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0183B) obj, "$this$MidnightDialogHost");
                if ((intValue4 & 17) == 16 && c5155q4.m8487E()) {
                    c5155q4.m8500S();
                } else {
                    String str = ((String) this.f13584o.getValue()) != null ? "Reset" : null;
                    c5155q4.m8506Y(1849434622);
                    Object m8497O = c5155q4.m8497O();
                    if (m8497O == C5145l.f20694a) {
                        m8497O = new C4782g(5);
                        c5155q4.m8525i0(m8497O);
                    }
                    c5155q4.m8536q(false);
                    AbstractC4582z.m7606e(null, null, null, "Done", this.f13583n, false, str, (InterfaceC5040a) m8497O, c5155q4, 12585984, 39);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
