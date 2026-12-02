package p300i5;

import java.util.List;
import org.chromium.net.UrlRequest;
import p041E6.C0900B;
import p100L4.C2880c2;
import p100L4.EnumC2938t;
import p100L4.EnumC2941u;
import p186V6.InterfaceC5040a;
import p188W.InterfaceC5122Z;
import p442z0.AbstractC12295c;

/* renamed from: i5.D4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7829D4 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f32103m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5122Z f32104n;

    public /* synthetic */ C7829D4(int i8, InterfaceC5122Z interfaceC5122Z) {
        this.f32103m = i8;
        this.f32104n = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z = this.f32104n;
        switch (this.f32103m) {
            case 0:
                List list = AbstractC8276x5.f35673a;
                InterfaceC5040a interfaceC5040a = (InterfaceC5040a) interfaceC5122Z.getValue();
                if (interfaceC5040a != null) {
                    interfaceC5040a.mo15a();
                    break;
                }
                break;
            case 1:
                List list2 = AbstractC8276x5.f35673a;
                InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) interfaceC5122Z.getValue();
                if (interfaceC5040a2 != null) {
                    interfaceC5040a2.mo15a();
                    break;
                }
                break;
            case 2:
                List list3 = AbstractC8276x5.f35673a;
                ((InterfaceC5040a) interfaceC5122Z.getValue()).mo15a();
                break;
            case 3:
                AbstractC7985T7.m13658l(interfaceC5122Z, false);
                break;
            case 4:
                interfaceC5122Z.setValue(Boolean.valueOf(!((Boolean) interfaceC5122Z.getValue()).booleanValue()));
                break;
            case 5:
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
            case 6:
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case 7:
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case 8:
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case 9:
                C2880c2 c2880c2 = C2880c2.f10210a;
                float f8 = AbstractC7985T7.f33415a;
                EnumC2938t enumC2938t = (EnumC2938t) interfaceC5122Z.getValue();
                enumC2938t.getClass();
                EnumC2938t enumC2938t2 = EnumC2938t.f10613o;
                if (enumC2938t == enumC2938t2) {
                    enumC2938t2 = EnumC2938t.f10614p;
                }
                C2880c2.m5178n0(enumC2938t2);
                break;
            case 10:
                C2880c2 c2880c22 = C2880c2.f10210a;
                float f9 = AbstractC7985T7.f33415a;
                EnumC2938t enumC2938t3 = (EnumC2938t) interfaceC5122Z.getValue();
                enumC2938t3.getClass();
                EnumC2938t enumC2938t4 = EnumC2938t.f10613o;
                if (enumC2938t3 == enumC2938t4) {
                    enumC2938t4 = EnumC2938t.f10614p;
                }
                C2880c2.m5178n0(enumC2938t4);
                break;
            case 11:
                AbstractC7985T7.m13658l(interfaceC5122Z, false);
                break;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                float f10 = AbstractC7985T7.f33415a;
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                float f11 = AbstractC7985T7.f33415a;
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                float f12 = AbstractC7985T7.f33415a;
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
            case AbstractC12295c.f51960e /* 15 */:
                float f13 = AbstractC7985T7.f33415a;
                interfaceC5122Z.setValue(Boolean.valueOf(!((Boolean) interfaceC5122Z.getValue()).booleanValue()));
                break;
            case 16:
                interfaceC5122Z.setValue(Boolean.valueOf(!((Boolean) interfaceC5122Z.getValue()).booleanValue()));
                break;
            case 17:
                interfaceC5122Z.setValue(null);
                break;
            case 18:
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
            case 19:
                int size = ((List) interfaceC5122Z.getValue()).size();
                break;
            case 20:
                interfaceC5122Z.setValue(Boolean.valueOf(!((Boolean) interfaceC5122Z.getValue()).booleanValue()));
                break;
            case 21:
                C2880c2 c2880c23 = C2880c2.f10210a;
                C2880c2.m5180o0(((EnumC2941u) interfaceC5122Z.getValue()).m5225a());
                break;
            case 22:
                interfaceC5122Z.setValue(Boolean.valueOf(!((Boolean) interfaceC5122Z.getValue()).booleanValue()));
                break;
            case 23:
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case 24:
                interfaceC5122Z.setValue(Boolean.valueOf(!((Boolean) interfaceC5122Z.getValue()).booleanValue()));
                break;
            case 25:
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
            case 26:
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case 27:
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case 28:
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
            default:
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
        }
        return c0900b;
    }
}
