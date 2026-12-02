package p193W4;

import java.util.List;
import java.util.Set;
import org.chromium.net.UrlRequest;
import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p188W.C5130d0;
import p300i5.AbstractC7985T7;
import p304j$.time.format.DateTimeFormatter;
import p329l5.AbstractC9674J4;
import p329l5.AbstractC9790W4;
import p329l5.AbstractC9802X7;
import p395t2.AbstractC10980c;
import p442z0.AbstractC12295c;

/* renamed from: W4.I1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C5273I1 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f21297m;

    /* renamed from: n */
    public final /* synthetic */ C5130d0 f21298n;

    public /* synthetic */ C5273I1(C5130d0 c5130d0, int i8) {
        this.f21297m = i8;
        this.f21298n = c5130d0;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        C0900B c0900b = C0900B.f3255a;
        C5130d0 c5130d0 = this.f21298n;
        switch (this.f21297m) {
            case 0:
                int i8 = AbstractC5343e2.f21676c;
                AbstractC5343e2.m8830o(c5130d0, c5130d0.m8389f() + 1);
                break;
            case 1:
                int i9 = AbstractC5343e2.f21676c;
                AbstractC10980c.m17936r(c5130d0, 1);
                break;
            case 2:
                AbstractC10980c.m17936r(c5130d0, 1);
                break;
            case 3:
                AbstractC10980c.m17936r(c5130d0, 1);
                break;
            case 4:
                float f8 = AbstractC7985T7.f33415a;
                AbstractC10980c.m17936r(c5130d0, 1);
                break;
            case 5:
                AbstractC10980c.m17936r(c5130d0, 1);
                break;
            case 6:
                AbstractC10980c.m17936r(c5130d0, 1);
                break;
            case 7:
                AbstractC10980c.m17936r(c5130d0, 1);
                break;
            case 8:
                AbstractC10980c.m17936r(c5130d0, 1);
                break;
            case 9:
                AbstractC10980c.m17936r(c5130d0, 1);
                break;
            case 10:
                AbstractC10980c.m17936r(c5130d0, 1);
                break;
            case 11:
                AbstractC10980c.m17936r(c5130d0, 1);
                break;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                AbstractC10980c.m17936r(c5130d0, 1);
                break;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                AbstractC10980c.m17936r(c5130d0, 1);
                break;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                AbstractC10980c.m17936r(c5130d0, 1);
                break;
            case AbstractC12295c.f51960e /* 15 */:
                AbstractC10980c.m17936r(c5130d0, 1);
                break;
            case 16:
                AbstractC10980c.m17936r(c5130d0, 1);
                break;
            case 17:
                List list = AbstractC9674J4.f40847a;
                int m8389f = c5130d0.m8389f() - 14;
                if (m8389f < -3650) {
                    m8389f = -3650;
                }
                c5130d0.m8390g(m8389f);
                break;
            case 18:
                List list2 = AbstractC9674J4.f40847a;
                int m8389f2 = c5130d0.m8389f() + 14;
                if (m8389f2 > 3650) {
                    m8389f2 = 3650;
                }
                c5130d0.m8390g(m8389f2);
                break;
            case 19:
                List list3 = AbstractC9674J4.f40847a;
                AbstractC10980c.m17936r(c5130d0, 1);
                break;
            case 20:
                Set set = AbstractC9790W4.f41535a;
                AbstractC10980c.m17936r(c5130d0, 1);
                break;
            case 21:
                AbstractC10980c.m17936r(c5130d0, 1);
                break;
            case 22:
                AbstractC10980c.m17936r(c5130d0, 1);
                break;
            case 23:
                AbstractC10980c.m17936r(c5130d0, 1);
                break;
            case 24:
                AbstractC10980c.m17936r(c5130d0, 1);
                break;
            default:
                DateTimeFormatter dateTimeFormatter = AbstractC9802X7.f41586a;
                AbstractC10980c.m17936r(c5130d0, 1);
                break;
        }
        return c0900b;
    }
}
