package p239b5;

import org.chromium.net.UrlRequest;
import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p188W.InterfaceC5122Z;
import p257d5.AbstractC6858D;
import p304j$.time.format.DateTimeFormatter;
import p442z0.AbstractC12295c;

/* renamed from: b5.S */
/* loaded from: classes3.dex */
public final /* synthetic */ class C6367S implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f25731m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5122Z f25732n;

    public /* synthetic */ C6367S(int i8, InterfaceC5122Z interfaceC5122Z) {
        this.f25731m = i8;
        this.f25732n = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z = this.f25732n;
        switch (this.f25731m) {
            case 0:
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case 1:
                interfaceC5122Z.setValue(((EnumC6351B0) interfaceC5122Z.getValue()) == EnumC6351B0.f25661o ? EnumC6351B0.f25660n : EnumC6351B0.f25659m);
                break;
            case 2:
                interfaceC5122Z.setValue(EnumC6351B0.f25659m);
                break;
            case 3:
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case 4:
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
            case 5:
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case 6:
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case 7:
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
            case 8:
                interfaceC5122Z.setValue(null);
                break;
            case 9:
                interfaceC5122Z.setValue(null);
                break;
            case 10:
                interfaceC5122Z.setValue(null);
                break;
            case 11:
                interfaceC5122Z.setValue(null);
                break;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                interfaceC5122Z.setValue(null);
                break;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                interfaceC5122Z.setValue(null);
                break;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case AbstractC12295c.f51960e /* 15 */:
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case 16:
                interfaceC5122Z.setValue(null);
                break;
            case 17:
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case 18:
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
            case 19:
                DateTimeFormatter dateTimeFormatter = AbstractC6858D.f27440a;
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case 20:
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
            case 21:
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case 22:
                interfaceC5122Z.setValue(null);
                break;
            case 23:
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case 24:
                interfaceC5122Z.setValue(null);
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
