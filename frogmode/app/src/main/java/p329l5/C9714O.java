package p329l5;

import org.chromium.net.UrlRequest;
import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p320k5.C9002A7;
import p320k5.C9101L7;
import p320k5.C9132P2;
import p320k5.C9181U7;
import p320k5.C9193W1;

/* renamed from: l5.O */
/* loaded from: classes3.dex */
public final class C9714O implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f41041m;

    /* renamed from: n */
    public final /* synthetic */ C9181U7 f41042n;

    /* renamed from: o */
    public final /* synthetic */ C9132P2 f41043o;

    public /* synthetic */ C9714O(C9132P2 c9132p2, C9181U7 c9181u7, int i8) {
        this.f41041m = i8;
        this.f41043o = c9132p2;
        this.f41042n = c9181u7;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f41041m) {
            case 0:
                C9181U7 c9181u7 = this.f41042n;
                C9193W1 c9193w1 = c9181u7.f38640b;
                C9132P2 c9132p2 = this.f41043o;
                c9193w1.m15341f(c9132p2);
                c9181u7.m15318o(new C9101L7(c9132p2.f38350a, 1));
                break;
            case 1:
                this.f41042n.m15318o(new C9002A7(this.f41043o.f38350a));
                break;
            case 2:
                this.f41042n.m15321r(Integer.valueOf(this.f41043o.f38350a));
                break;
            case 3:
                C9181U7 c9181u72 = this.f41042n;
                C9193W1 c9193w12 = c9181u72.f38640b;
                C9132P2 c9132p22 = this.f41043o;
                c9193w12.m15341f(c9132p22);
                c9181u72.m15318o(new C9002A7(c9132p22.f38350a));
                break;
            case 4:
                this.f41042n.m15318o(new C9002A7(this.f41043o.f38350a));
                break;
            case 5:
                this.f41042n.m15321r(Integer.valueOf(this.f41043o.f38350a));
                break;
            case 6:
                C9181U7 c9181u73 = this.f41042n;
                C9193W1 c9193w13 = c9181u73.f38640b;
                C9132P2 c9132p23 = this.f41043o;
                c9193w13.m15341f(c9132p23);
                c9181u73.m15318o(new C9002A7(c9132p23.f38350a));
                break;
            case 7:
                C9181U7 c9181u74 = this.f41042n;
                C9193W1 c9193w14 = c9181u74.f38640b;
                C9132P2 c9132p24 = this.f41043o;
                c9193w14.m15341f(c9132p24);
                c9181u74.m15318o(new C9002A7(c9132p24.f38350a));
                break;
            case 8:
                this.f41042n.m15318o(new C9002A7(this.f41043o.f38350a));
                break;
            case 9:
                this.f41042n.m15318o(new C9002A7(this.f41043o.f38350a));
                break;
            case 10:
                this.f41042n.m15321r(Integer.valueOf(this.f41043o.f38350a));
                break;
            case 11:
                C9181U7 c9181u75 = this.f41042n;
                C9193W1 c9193w15 = c9181u75.f38640b;
                C9132P2 c9132p25 = this.f41043o;
                c9193w15.m15341f(c9132p25);
                c9181u75.m15318o(new C9002A7(c9132p25.f38350a));
                break;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                C9181U7 c9181u76 = this.f41042n;
                C9132P2 c9132p26 = this.f41043o;
                c9181u76.f38640b.m15341f(c9132p26);
                c9181u76.m15321r(Integer.valueOf(c9132p26.f38350a));
                break;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                this.f41042n.m15318o(new C9002A7(this.f41043o.f38350a));
                break;
            default:
                this.f41042n.m15321r(Integer.valueOf(this.f41043o.f38350a));
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C9714O(C9181U7 c9181u7, C9132P2 c9132p2, int i8) {
        this.f41041m = i8;
        this.f41042n = c9181u7;
        this.f41043o = c9132p2;
    }
}
