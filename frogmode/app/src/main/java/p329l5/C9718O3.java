package p329l5;

import java.util.List;
import java.util.Set;
import org.chromium.net.UrlRequest;
import p041E6.C0900B;
import p100L4.C2880c2;
import p100L4.EnumC2941u;
import p186V6.InterfaceC5040a;
import p188W.InterfaceC5122Z;
import p244c1.AbstractC6453h;
import p244c1.AbstractC6463r;
import p442z0.AbstractC12295c;

/* renamed from: l5.O3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C9718O3 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f41054m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5122Z f41055n;

    public /* synthetic */ C9718O3(int i8, InterfaceC5122Z interfaceC5122Z) {
        this.f41054m = i8;
        this.f41055n = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z = this.f41055n;
        switch (this.f41054m) {
            case 0:
                interfaceC5122Z.setValue(null);
                break;
            case 1:
                interfaceC5122Z.setValue(Boolean.valueOf(!((Boolean) interfaceC5122Z.getValue()).booleanValue()));
                break;
            case 2:
                interfaceC5122Z.setValue(null);
                break;
            case 3:
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
            case 4:
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case 5:
                C2880c2 c2880c2 = C2880c2.f10210a;
                C2880c2.m5170j0(((EnumC2941u) interfaceC5122Z.getValue()).m5225a());
                break;
            case 6:
                List list = AbstractC9674J4.f40847a;
                interfaceC5122Z.setValue(Boolean.valueOf(!((Boolean) interfaceC5122Z.getValue()).booleanValue()));
                break;
            case 7:
                interfaceC5122Z.setValue(Boolean.valueOf(!((Boolean) interfaceC5122Z.getValue()).booleanValue()));
                break;
            case 8:
                Set set = AbstractC9790W4.f41535a;
                interfaceC5122Z.setValue(Boolean.valueOf(!((Boolean) interfaceC5122Z.getValue()).booleanValue()));
                break;
            case 9:
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
            case 10:
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case 11:
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                interfaceC5122Z.setValue(Boolean.valueOf(!((Boolean) interfaceC5122Z.getValue()).booleanValue()));
                break;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                C2880c2 c2880c22 = C2880c2.f10210a;
                C2880c2.m5180o0(((EnumC2941u) interfaceC5122Z.getValue()).m5225a());
                break;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                interfaceC5122Z.setValue(Boolean.valueOf(!((Boolean) interfaceC5122Z.getValue()).booleanValue()));
                break;
            case AbstractC12295c.f51960e /* 15 */:
                C2880c2 c2880c23 = C2880c2.f10210a;
                C2880c2.m5180o0(((EnumC2941u) interfaceC5122Z.getValue()).m5225a());
                break;
            case 16:
                AbstractC6453h.m11087g(interfaceC5122Z, true);
                break;
            case 17:
                AbstractC6453h.m11087g(interfaceC5122Z, false);
                break;
            case 18:
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
            case 19:
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case 20:
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case 21:
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case 22:
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
            case 23:
                interfaceC5122Z.setValue(Boolean.valueOf(!AbstractC6463r.m11194n(interfaceC5122Z)));
                break;
            case 24:
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case 25:
                interfaceC5122Z.setValue(Boolean.valueOf(!((Boolean) interfaceC5122Z.getValue()).booleanValue()));
                break;
            case 26:
                interfaceC5122Z.setValue(null);
                break;
            case 27:
                interfaceC5122Z.setValue(null);
                break;
            case 28:
                interfaceC5122Z.setValue(Boolean.valueOf(!((Boolean) interfaceC5122Z.getValue()).booleanValue()));
                break;
            default:
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
        }
        return c0900b;
    }
}
