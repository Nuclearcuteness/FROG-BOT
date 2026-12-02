package p228a5;

import java.util.List;
import org.chromium.net.UrlRequest;
import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p188W.InterfaceC5122Z;
import p442z0.AbstractC12295c;

/* renamed from: a5.U */
/* loaded from: classes3.dex */
public final /* synthetic */ class C5959U implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f23594m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5122Z f23595n;

    public /* synthetic */ C5959U(int i8, InterfaceC5122Z interfaceC5122Z) {
        this.f23594m = i8;
        this.f23595n = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z = this.f23595n;
        switch (this.f23594m) {
            case 0:
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case 1:
                interfaceC5122Z.setValue(null);
                break;
            case 2:
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case 3:
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
            case 4:
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
            case 5:
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
            case 6:
                AbstractC5927D0.m9830t(interfaceC5122Z, false);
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
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
            case 11:
                AbstractC5927D0.m9830t(interfaceC5122Z, false);
                break;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                AbstractC5927D0.m9830t(interfaceC5122Z, false);
                break;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                AbstractC5927D0.m9831u(interfaceC5122Z, true);
                break;
            case AbstractC12295c.f51960e /* 15 */:
                AbstractC5927D0.m9830t(interfaceC5122Z, true);
                break;
            case 16:
                List list = AbstractC5927D0.f23408a;
                interfaceC5122Z.setValue(Boolean.valueOf(!((Boolean) interfaceC5122Z.getValue()).booleanValue()));
                break;
            case 17:
                AbstractC5927D0.m9831u(interfaceC5122Z, true);
                break;
            case 18:
                List list2 = AbstractC5927D0.f23408a;
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case 19:
                AbstractC5927D0.m9830t(interfaceC5122Z, true);
                break;
            case 20:
                List list3 = AbstractC5927D0.f23408a;
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
            case 21:
                List list4 = AbstractC5927D0.f23408a;
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
            case 22:
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
            case 23:
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case 24:
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case 25:
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
            case 26:
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
            case 27:
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
            case 28:
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            default:
                interfaceC5122Z.setValue(null);
                break;
        }
        return c0900b;
    }
}
