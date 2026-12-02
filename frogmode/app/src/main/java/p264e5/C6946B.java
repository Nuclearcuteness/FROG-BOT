package p264e5;

import android.webkit.WebView;
import java.util.List;
import java.util.Set;
import org.chromium.net.UrlRequest;
import p041E6.C0900B;
import p100L4.C2880c2;
import p100L4.C2917m;
import p109M4.C3057n0;
import p186V6.InterfaceC5040a;
import p188W.InterfaceC5122Z;
import p266e7.AbstractC7049p;
import p273f5.AbstractC7277l1;
import p300i5.AbstractC7979T1;
import p300i5.AbstractC8276x5;
import p442z0.AbstractC12295c;

/* renamed from: e5.B */
/* loaded from: classes3.dex */
public final /* synthetic */ class C6946B implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f27814m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5122Z f27815n;

    public /* synthetic */ C6946B(int i8, InterfaceC5122Z interfaceC5122Z) {
        this.f27814m = i8;
        this.f27815n = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z = this.f27815n;
        switch (this.f27814m) {
            case 0:
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case 1:
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case 2:
                float f8 = AbstractC7027x0.f28337a;
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case 3:
                float f9 = AbstractC7027x0.f28337a;
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
            case 4:
                float f10 = AbstractC7027x0.f28337a;
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
            case 5:
                float f11 = AbstractC7027x0.f28337a;
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
            case 6:
                interfaceC5122Z.setValue(null);
                break;
            case 7:
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case 8:
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case 9:
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
            case 10:
                interfaceC5122Z.setValue(null);
                break;
            case 11:
                C2880c2 c2880c2 = C2880c2.f10210a;
                C2880c2.m5196w0(AbstractC7277l1.m12549L(interfaceC5122Z) - 5);
                break;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                C2880c2 c2880c22 = C2880c2.f10210a;
                C2880c2.m5196w0(AbstractC7277l1.m12549L(interfaceC5122Z) + 5);
                break;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                interfaceC5122Z.setValue(AbstractC7049p.m12344S0(1, (String) interfaceC5122Z.getValue()));
                break;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                interfaceC5122Z.setValue("");
                break;
            case AbstractC12295c.f51960e /* 15 */:
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case 16:
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case 17:
                Set set = AbstractC7979T1.f33363a;
                AbstractC7979T1.m13642v((WebView) interfaceC5122Z.getValue(), -1);
                break;
            case 18:
                Set set2 = AbstractC7979T1.f33363a;
                InterfaceC5040a interfaceC5040a = (InterfaceC5040a) interfaceC5122Z.getValue();
                if (interfaceC5040a != null) {
                    interfaceC5040a.mo15a();
                    break;
                }
                break;
            case 19:
                Set set3 = AbstractC7979T1.f33363a;
                InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) interfaceC5122Z.getValue();
                if (interfaceC5040a2 != null) {
                    interfaceC5040a2.mo15a();
                    break;
                }
                break;
            case 20:
                Set set4 = AbstractC7979T1.f33363a;
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
            case 21:
                Set set5 = AbstractC7979T1.f33363a;
                InterfaceC5040a interfaceC5040a3 = (InterfaceC5040a) interfaceC5122Z.getValue();
                if (interfaceC5040a3 != null) {
                    interfaceC5040a3.mo15a();
                    break;
                }
                break;
            case 22:
                Set set6 = AbstractC7979T1.f33363a;
                InterfaceC5040a interfaceC5040a4 = (InterfaceC5040a) interfaceC5122Z.getValue();
                if (interfaceC5040a4 != null) {
                    interfaceC5040a4.mo15a();
                    break;
                }
                break;
            case 23:
                Set set7 = AbstractC7979T1.f33363a;
                InterfaceC5040a interfaceC5040a5 = (InterfaceC5040a) interfaceC5122Z.getValue();
                if (interfaceC5040a5 != null) {
                    interfaceC5040a5.mo15a();
                    break;
                }
                break;
            case 24:
                Set set8 = AbstractC7979T1.f33363a;
                InterfaceC5040a interfaceC5040a6 = (InterfaceC5040a) interfaceC5122Z.getValue();
                if (interfaceC5040a6 != null) {
                    interfaceC5040a6.mo15a();
                    break;
                }
                break;
            case 25:
                C2880c2 c2880c23 = C2880c2.f10210a;
                C2880c2.m5168i0(((C2917m) interfaceC5122Z.getValue()).m5215b() - 5);
                break;
            case 26:
                C2880c2 c2880c24 = C2880c2.f10210a;
                C2880c2.m5168i0(((C2917m) interfaceC5122Z.getValue()).m5215b() + 5);
                break;
            case 27:
                ((InterfaceC5040a) interfaceC5122Z.getValue()).mo15a();
                break;
            case 28:
                InterfaceC5040a interfaceC5040a7 = (InterfaceC5040a) interfaceC5122Z.getValue();
                if (interfaceC5040a7 != null) {
                    interfaceC5040a7.mo15a();
                    break;
                }
                break;
            default:
                List list = AbstractC8276x5.f35673a;
                interfaceC5122Z.setValue(Boolean.TRUE);
                C3057n0.f11008a.m5415e("PlayerSurface next-episode card dismissed");
                break;
        }
        return c0900b;
    }
}
