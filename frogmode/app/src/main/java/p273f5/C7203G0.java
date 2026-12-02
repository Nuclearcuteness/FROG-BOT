package p273f5;

import p008B.InterfaceC0267y0;
import p017C.C0404d;
import p041E6.C0900B;
import p167T4.AbstractC4554b0;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5045f;
import p188W.C5136g0;
import p188W.C5145l;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p241b7.AbstractC6437i;
import p300i5.C8265w4;

/* renamed from: f5.G0 */
/* loaded from: classes3.dex */
public final class C7203G0 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f29004m;

    /* renamed from: n */
    public final /* synthetic */ C5136g0 f29005n;

    public /* synthetic */ C7203G0(C5136g0 c5136g0, int i8) {
        this.f29004m = i8;
        this.f29005n = c5136g0;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        switch (this.f29004m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue & 17) == 16 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    c5155q.m8506Y(5004770);
                    Object m8497O = c5155q.m8497O();
                    if (m8497O == C5145l.f20694a) {
                        m8497O = new C7197E0(this.f29005n, 6);
                        c5155q.m8525i0(m8497O);
                    }
                    c5155q.m8536q(false);
                    AbstractC4554b0.m7596b("Caption appearance", null, "Font, size, colour, background and position", null, (InterfaceC5040a) m8497O, false, false, false, false, null, null, null, c5155q, 24966, 0, 8170);
                }
                break;
            case 1:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue2 & 17) == 16 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    c5155q2.m8506Y(5004770);
                    Object m8497O2 = c5155q2.m8497O();
                    if (m8497O2 == C5145l.f20694a) {
                        m8497O2 = new C7197E0(this.f29005n, 17);
                        c5155q2.m8525i0(m8497O2);
                    }
                    c5155q2.m8536q(false);
                    AbstractC4554b0.m7596b("Link a TV", null, "Sign your TV in from this phone", null, (InterfaceC5040a) m8497O2, false, false, false, false, null, null, null, c5155q2, 24966, 0, 8170);
                }
                break;
            case 2:
                C5155q c5155q3 = (C5155q) obj2;
                int intValue3 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue3 & 17) == 16 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    c5155q3.m8506Y(5004770);
                    Object m8497O3 = c5155q3.m8497O();
                    if (m8497O3 == C5145l.f20694a) {
                        m8497O3 = new C7197E0(this.f29005n, 18);
                        c5155q3.m8525i0(m8497O3);
                    }
                    c5155q3.m8536q(false);
                    AbstractC4554b0.m7596b("MyAnimeList tags as lists", null, "Choose which of your tags show up on My List", null, (InterfaceC5040a) m8497O3, false, false, false, false, null, null, null, c5155q3, 24966, 0, 8170);
                }
                break;
            default:
                C5155q c5155q4 = (C5155q) obj2;
                int intValue4 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$PlayerControlsScaffold");
                if ((intValue4 & 17) == 16 && c5155q4.m8487E()) {
                    c5155q4.m8500S();
                } else {
                    c5155q4.m8506Y(5004770);
                    Object m8497O4 = c5155q4.m8497O();
                    if (m8497O4 == C5145l.f20694a) {
                        m8497O4 = new C8265w4(this.f29005n, 6);
                        c5155q4.m8525i0(m8497O4);
                    }
                    c5155q4.m8536q(false);
                    AbstractC6437i.m11041q((InterfaceC5040a) m8497O4, null, c5155q4, 6);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
