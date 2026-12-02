package p150R4;

import org.chromium.net.UrlRequest;
import p041E6.C0900B;
import p050F6.C1120B;
import p069I.C1522f;
import p100L4.C2880c2;
import p100L4.C2952x1;
import p100L4.EnumC2807F;
import p100L4.EnumC2938t;
import p100L4.EnumC2941u;
import p159S4.AbstractC4107R1;
import p159S4.AbstractC4167m0;
import p167T4.AbstractC4554b0;
import p175U4.AbstractC4775K;
import p186V6.InterfaceC5040a;
import p188W.C5173z;
import p188W.InterfaceC5122Z;
import p293h7.AbstractC7635F;
import p322k7.C9528m0;
import p442z0.AbstractC12295c;

/* renamed from: R4.e2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3880e2 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f14130m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5122Z f14131n;

    public /* synthetic */ C3880e2(int i8, InterfaceC5122Z interfaceC5122Z) {
        this.f14130m = i8;
        this.f14131n = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        C1120B c1120b = C1120B.f3914m;
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z = this.f14131n;
        switch (this.f14130m) {
            case 0:
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case 1:
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case 2:
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
            case 3:
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case 4:
                C1522f c1522f = AbstractC4167m0.f15566a;
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
            case 5:
                C2880c2 c2880c2 = C2880c2.f10210a;
                C1522f c1522f2 = AbstractC4167m0.f15566a;
                EnumC2938t enumC2938t = (EnumC2938t) interfaceC5122Z.getValue();
                enumC2938t.getClass();
                EnumC2938t enumC2938t2 = EnumC2938t.f10613o;
                if (enumC2938t == enumC2938t2) {
                    enumC2938t2 = EnumC2938t.f10614p;
                }
                C2880c2.m5178n0(enumC2938t2);
                break;
            case 6:
                C2880c2 c2880c22 = C2880c2.f10210a;
                C1522f c1522f3 = AbstractC4167m0.f15566a;
                C2880c2.m5180o0(((EnumC2941u) interfaceC5122Z.getValue()).m5225a());
                break;
            case 7:
                C2880c2 c2880c23 = C2880c2.f10210a;
                C1522f c1522f4 = AbstractC4167m0.f15566a;
                EnumC2807F enumC2807F = (EnumC2807F) interfaceC5122Z.getValue();
                enumC2807F.getClass();
                EnumC2807F enumC2807F2 = EnumC2807F.f9913o;
                if (enumC2807F == enumC2807F2) {
                    enumC2807F2 = EnumC2807F.f9914p;
                }
                C9528m0 c9528m0 = C2880c2.f10162Q1;
                c9528m0.getClass();
                c9528m0.m15773k(null, enumC2807F2);
                AbstractC7635F.m13243x(C2880c2.f10216b, null, null, new C2952x1(enumC2807F2, null), 3);
                break;
            case 8:
                C1522f c1522f5 = AbstractC4167m0.f15566a;
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
            case 9:
                C1522f c1522f6 = AbstractC4167m0.f15566a;
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
            case 10:
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case 11:
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                interfaceC5122Z.setValue(null);
                break;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                interfaceC5122Z.setValue(null);
                break;
            case AbstractC12295c.f51960e /* 15 */:
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case 16:
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case 17:
                C2880c2 c2880c24 = C2880c2.f10210a;
                C2880c2.m5180o0(((EnumC2941u) interfaceC5122Z.getValue()).m5225a());
                break;
            case 18:
                float f8 = AbstractC4107R1.f15105a;
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
            case 19:
                float f9 = AbstractC4107R1.f15105a;
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
            case 20:
                C5173z c5173z = AbstractC4554b0.f17667a;
                break;
            case 21:
                interfaceC5122Z.setValue(c1120b);
                break;
            case 22:
                interfaceC5122Z.setValue(null);
                break;
            case 23:
                interfaceC5122Z.setValue(null);
                break;
            case 24:
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case 25:
                interfaceC5122Z.setValue(null);
                break;
            case 26:
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
            case 27:
                interfaceC5122Z.setValue(null);
                break;
            case 28:
                float f10 = AbstractC4775K.f18913a;
                interfaceC5122Z.setValue(c1120b);
                break;
            default:
                float f11 = AbstractC4775K.f18913a;
                interfaceC5122Z.setValue(null);
                break;
        }
        return c0900b;
    }
}
