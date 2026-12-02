package p329l5;

import org.chromium.net.UrlRequest;
import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p320k5.C9029D7;
import p320k5.C9083J7;
import p320k5.C9092K7;
import p320k5.C9181U7;
import p442z0.AbstractC12295c;

/* renamed from: l5.i */
/* loaded from: classes3.dex */
public final /* synthetic */ class C9897i implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f42188m;

    /* renamed from: n */
    public final /* synthetic */ C9181U7 f42189n;

    public /* synthetic */ C9897i(int i8, C9181U7 c9181u7) {
        this.f42188m = i8;
        this.f42189n = c9181u7;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f42188m) {
            case 0:
                this.f42189n.m15305b();
                break;
            case 1:
                this.f42189n.m15305b();
                break;
            case 2:
                this.f42189n.m15305b();
                break;
            case 3:
                this.f42189n.m15305b();
                break;
            case 4:
                this.f42189n.m15305b();
                break;
            case 5:
                this.f42189n.m15318o(new C9092K7("Sources"));
                break;
            case 6:
                this.f42189n.m15324u(null);
                break;
            case 7:
                this.f42189n.m15323t(false);
                break;
            case 8:
                this.f42189n.m15305b();
                break;
            case 9:
                this.f42189n.m15323t(false);
                break;
            case 10:
                this.f42189n.m15305b();
                break;
            case 11:
                this.f42189n.m15305b();
                break;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                this.f42189n.m15305b();
                break;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                this.f42189n.m15305b();
                break;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                this.f42189n.m15305b();
                break;
            case AbstractC12295c.f51960e /* 15 */:
                this.f42189n.m15305b();
                break;
            case 16:
                this.f42189n.m15305b();
                break;
            case 17:
                this.f42189n.m15305b();
                break;
            case 18:
                this.f42189n.m15305b();
                break;
            case 19:
                this.f42189n.m15318o(C9029D7.f37777a);
                break;
            case 20:
                this.f42189n.m15323t(true);
                break;
            case 21:
                this.f42189n.m15318o(C9083J7.f38096a);
                break;
            case 22:
                this.f42189n.m15305b();
                break;
            case 23:
                this.f42189n.m15321r(null);
                break;
            case 24:
                C9181U7 c9181u7 = this.f42189n;
                if (!c9181u7.f38660v.remove("Top 10")) {
                    c9181u7.f38660v.add("Top 10");
                }
                break;
            case 25:
                this.f42189n.f38640b.m15353w(false);
                break;
            case 26:
                this.f42189n.f38636E.setValue(null);
                break;
            case 27:
                C9181U7 c9181u72 = this.f42189n;
                c9181u72.f38653o.setValue(Boolean.FALSE);
                break;
            case 28:
                C9181U7 c9181u73 = this.f42189n;
                c9181u73.f38654p.clear();
                c9181u73.f38655q.m8390g(0);
                c9181u73.f38656r.m8390g(0);
                break;
            default:
                C9181U7 c9181u74 = this.f42189n;
                c9181u74.f38653o.setValue(Boolean.FALSE);
                break;
        }
        return C0900B.f3255a;
    }
}
