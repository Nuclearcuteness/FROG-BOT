package p329l5;

import com.frogmode.skeleton.ListeningService;
import org.chromium.net.UrlRequest;
import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p320k5.C9002A7;
import p320k5.C9101L7;
import p320k5.C9132P2;
import p320k5.C9181U7;
import p320k5.C9295g7;
import p320k5.C9301h3;

/* renamed from: l5.t */
/* loaded from: classes3.dex */
public final /* synthetic */ class C9996t implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f42828m;

    /* renamed from: n */
    public final /* synthetic */ C9181U7 f42829n;

    /* renamed from: o */
    public final /* synthetic */ C9132P2 f42830o;

    public /* synthetic */ C9996t(C9181U7 c9181u7, C9132P2 c9132p2, int i8) {
        this.f42828m = i8;
        this.f42829n = c9181u7;
        this.f42830o = c9132p2;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        C0900B c0900b = C0900B.f3255a;
        C9181U7 c9181u7 = this.f42829n;
        C9132P2 c9132p2 = this.f42830o;
        switch (this.f42828m) {
            case 0:
                c9181u7.f38641c.m15212k(c9132p2, 1, 1.0f, false);
                break;
            case 1:
                c9181u7.f38641c.m15212k(c9132p2, 1, 1.0f, false);
                break;
            case 2:
                c9181u7.f38641c.m15215n(c9132p2.f38350a);
                break;
            case 3:
                C9301h3 c9301h3 = ListeningService.f26594y;
                C9301h3.m15457f(c9181u7.f38639a, c9132p2.f38350a);
                c9181u7.m15305b();
                break;
            case 4:
                c9181u7.f38641c.m15215n(c9132p2.f38350a);
                break;
            case 5:
                c9181u7.f38641c.m15215n(c9132p2.f38350a);
                break;
            case 6:
                c9181u7.f38641c.m15215n(c9132p2.f38350a);
                break;
            case 7:
                c9181u7.m15321r(null);
                c9181u7.m15318o(new C9002A7(c9132p2.f38350a));
                break;
            case 8:
                c9181u7.m15318o(new C9002A7(c9132p2.f38350a));
                break;
            case 9:
                c9181u7.m15321r(Integer.valueOf(c9132p2.f38350a));
                break;
            case 10:
                c9181u7.m15318o(new C9002A7(c9132p2.f38350a));
                break;
            case 11:
                c9181u7.m15321r(Integer.valueOf(c9132p2.f38350a));
                break;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                c9181u7.m15318o(new C9002A7(c9132p2.f38350a));
                break;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                int i8 = c9132p2.f38350a;
                C9295g7 c9295g7 = (C9295g7) c9181u7.f38641c.f37998f.get(Integer.valueOf(i8));
                c9181u7.m15318o(new C9101L7(i8, c9295g7 != null ? c9295g7.f39192a : 1));
                break;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                c9181u7.m15318o(new C9002A7(c9132p2.f38350a));
                break;
            default:
                c9181u7.m15318o(new C9002A7(c9132p2.f38350a));
                break;
        }
        return c0900b;
    }
}
