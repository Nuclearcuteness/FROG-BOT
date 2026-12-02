package p150R4;

import com.anilili.playback.PlaybackService;
import org.chromium.net.UrlRequest;
import p019C1.C0431a;
import p041E6.C0900B;
import p100L4.C2880c2;
import p109M4.C3057n0;
import p125O4.AbstractC3305N2;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p239b5.C6349A0;
import p322k7.C9528m0;
import p442z0.AbstractC12295c;

/* renamed from: R4.t1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3954t1 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f14507m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5040a f14508n;

    public /* synthetic */ C3954t1(int i8, InterfaceC5040a interfaceC5040a) {
        this.f14507m = i8;
        this.f14508n = interfaceC5040a;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5040a interfaceC5040a = this.f14508n;
        switch (this.f14507m) {
            case 0:
                interfaceC5040a.mo15a();
                break;
            case 1:
                interfaceC5040a.mo15a();
                break;
            case 2:
                interfaceC5040a.mo15a();
                break;
            case 3:
                if (interfaceC5040a != null) {
                    interfaceC5040a.mo15a();
                    break;
                }
                break;
            case 4:
                C9528m0 c9528m0 = C6349A0.f25657f;
                Boolean bool = Boolean.FALSE;
                c9528m0.getClass();
                c9528m0.m15773k(null, bool);
                interfaceC5040a.mo15a();
                break;
            case 5:
                interfaceC5040a.mo15a();
                break;
            case 6:
                C2880c2 c2880c2 = C2880c2.f10210a;
                C2880c2.m5159d0(C2880c2.f10113G2, false, C2880c2.f10130K);
                interfaceC5040a.mo15a();
                break;
            case 7:
                C0431a c0431a = PlaybackService.f26556M;
                AbstractC4759u.m7879W();
                interfaceC5040a.mo15a();
                break;
            case 8:
                C3057n0.f11008a.m5415e("Player screen locked");
                interfaceC5040a.mo15a();
                break;
            case 9:
                C3057n0.f11008a.m5415e("Player screen unlocked");
                interfaceC5040a.mo15a();
                break;
            case 10:
                interfaceC5040a.mo15a();
                break;
            case 11:
                interfaceC5040a.mo15a();
                break;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                interfaceC5040a.mo15a();
                break;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                if (!AbstractC3305N2.m5861b() && ((Boolean) ((C9528m0) C2880c2.f10240f.f40064m).getValue()).booleanValue()) {
                    interfaceC5040a.mo15a();
                    break;
                }
                break;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                interfaceC5040a.mo15a();
                break;
            case AbstractC12295c.f51960e /* 15 */:
                if (interfaceC5040a != null) {
                    interfaceC5040a.mo15a();
                    break;
                }
                break;
            case 16:
                if (interfaceC5040a != null) {
                    interfaceC5040a.mo15a();
                    break;
                }
                break;
            default:
                if (interfaceC5040a != null) {
                    interfaceC5040a.mo15a();
                    break;
                }
                break;
        }
        return c0900b;
    }
}
