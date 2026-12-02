package p109M4;

import org.chromium.net.UrlRequest;
import p041E6.C0900B;
import p100L4.C2880c2;
import p100L4.C2917m;
import p150R4.AbstractC3780G1;
import p150R4.EnumC3835U1;
import p186V6.InterfaceC5040a;
import p188W.InterfaceC5122Z;
import p442z0.AbstractC12295c;

/* renamed from: M4.O */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3019O implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f10883m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5122Z f10884n;

    public /* synthetic */ C3019O(int i8, InterfaceC5122Z interfaceC5122Z) {
        this.f10883m = i8;
        this.f10884n = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z = this.f10884n;
        switch (this.f10883m) {
            case 0:
                interfaceC5122Z.setValue(null);
                break;
            case 1:
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case 2:
                AbstractC3780G1.m7015c(interfaceC5122Z, false);
                break;
            case 3:
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case 4:
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case 5:
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case 6:
                AbstractC3780G1.m7015c(interfaceC5122Z, true);
                break;
            case 7:
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
            case 8:
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
            case 9:
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
            case 10:
                AbstractC3780G1.m7015c(interfaceC5122Z, true);
                break;
            case 11:
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                AbstractC3780G1.m7015c(interfaceC5122Z, true);
                break;
            case AbstractC12295c.f51960e /* 15 */:
                C2880c2 c2880c2 = C2880c2.f10210a;
                C2880c2.m5165g0(((C2917m) interfaceC5122Z.getValue()).f10535g + 5);
                break;
            case 16:
                C2880c2 c2880c22 = C2880c2.f10210a;
                C2880c2.m5166h0(((C2917m) interfaceC5122Z.getValue()).f10536h - 5);
                break;
            case 17:
                C2880c2 c2880c23 = C2880c2.f10210a;
                C2880c2.m5166h0(((C2917m) interfaceC5122Z.getValue()).f10536h + 5);
                break;
            case 18:
                C2880c2 c2880c24 = C2880c2.f10210a;
                C2880c2.m5168i0(((C2917m) interfaceC5122Z.getValue()).m5215b() - 5);
                break;
            case 19:
                C2880c2 c2880c25 = C2880c2.f10210a;
                C2880c2.m5168i0(((C2917m) interfaceC5122Z.getValue()).m5215b() + 5);
                break;
            case 20:
                C2880c2 c2880c26 = C2880c2.f10210a;
                C2880c2.m5165g0(((C2917m) interfaceC5122Z.getValue()).f10535g - 5);
                break;
            case 21:
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case 22:
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
            case 23:
                interfaceC5122Z.setValue(EnumC3835U1.f13935o);
                break;
            case 24:
                interfaceC5122Z.setValue(EnumC3835U1.f13934n);
                break;
            case 25:
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
            case 26:
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case 27:
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
            case 28:
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            default:
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
        }
        return c0900b;
    }
}
