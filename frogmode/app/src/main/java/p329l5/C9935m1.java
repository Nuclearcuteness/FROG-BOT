package p329l5;

import com.frogmode.skeleton.ListeningService;
import java.util.List;
import org.chromium.net.UrlRequest;
import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p188W.InterfaceC5122Z;
import p244c1.AbstractC6463r;
import p320k5.C9301h3;
import p359p0.C10550z;
import p442z0.AbstractC12295c;

/* renamed from: l5.m1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C9935m1 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f42448m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5122Z f42449n;

    public /* synthetic */ C9935m1(int i8, InterfaceC5122Z interfaceC5122Z) {
        this.f42448m = i8;
        this.f42449n = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z = this.f42449n;
        switch (this.f42448m) {
            case 0:
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case 1:
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
            case 2:
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case 3:
                C9301h3 c9301h3 = ListeningService.f26594y;
                C9301h3.m15455d(-1);
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case 4:
                interfaceC5122Z.setValue(Boolean.valueOf(!((Boolean) interfaceC5122Z.getValue()).booleanValue()));
                break;
            case 5:
                interfaceC5122Z.setValue(Boolean.valueOf(!((Boolean) interfaceC5122Z.getValue()).booleanValue()));
                break;
            case 6:
                interfaceC5122Z.setValue(Boolean.valueOf(!((Boolean) interfaceC5122Z.getValue()).booleanValue()));
                break;
            case 7:
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case 8:
                List list = AbstractC9761T2.f41287a;
                interfaceC5122Z.setValue(Boolean.valueOf(!((Boolean) interfaceC5122Z.getValue()).booleanValue()));
                break;
            case 9:
                List list2 = AbstractC9761T2.f41287a;
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
            case 10:
                List list3 = AbstractC9761T2.f41287a;
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case 11:
                C10550z c10550z = AbstractC9901i3.f42206a;
                interfaceC5122Z.setValue(null);
                break;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                C10550z c10550z2 = AbstractC9901i3.f42206a;
                interfaceC5122Z.setValue(null);
                break;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case AbstractC12295c.f51960e /* 15 */:
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case 16:
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case 17:
                AbstractC6463r.m11182b(interfaceC5122Z, true);
                break;
            case 18:
                AbstractC6463r.m11182b(interfaceC5122Z, false);
                break;
            case 19:
                AbstractC6463r.m11182b(interfaceC5122Z, false);
                break;
            case 20:
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
            case 21:
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case 22:
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
            case 23:
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case 24:
                interfaceC5122Z.setValue(Boolean.valueOf(!((Boolean) interfaceC5122Z.getValue()).booleanValue()));
                break;
            case 25:
                interfaceC5122Z.setValue(null);
                break;
            case 26:
                interfaceC5122Z.setValue(null);
                break;
            case 27:
                interfaceC5122Z.setValue(null);
                break;
            case 28:
                interfaceC5122Z.setValue(null);
                break;
            default:
                interfaceC5122Z.setValue(null);
                break;
        }
        return c0900b;
    }
}
