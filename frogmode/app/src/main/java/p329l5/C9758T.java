package p329l5;

import com.anilili.playback.PlaybackService;
import com.frogmode.skeleton.ListeningService;
import org.chromium.net.UrlRequest;
import p019C1.C0431a;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5444k;
import p277g0.C7365r;
import p320k5.C9002A7;
import p320k5.C9071I4;
import p320k5.C9101L7;
import p320k5.C9181U7;
import p320k5.C9295g7;
import p320k5.C9301h3;

/* renamed from: l5.T */
/* loaded from: classes3.dex */
public final /* synthetic */ class C9758T implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f41280m;

    /* renamed from: n */
    public final /* synthetic */ C9181U7 f41281n;

    /* renamed from: o */
    public final /* synthetic */ int f41282o;

    public /* synthetic */ C9758T(int i8, C9181U7 c9181u7) {
        this.f41280m = 11;
        this.f41282o = i8;
        this.f41281n = c9181u7;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        C0900B c0900b = C0900B.f3255a;
        int i8 = this.f41282o;
        C9181U7 c9181u7 = this.f41281n;
        switch (this.f41280m) {
            case 0:
                C9295g7 c9295g7 = (C9295g7) c9181u7.f38641c.f37998f.get(Integer.valueOf(i8));
                c9181u7.m15318o(new C9101L7(i8, c9295g7 != null ? c9295g7.f39192a : 1));
                break;
            case 1:
                c9181u7.f38641c.m15215n(i8);
                break;
            case 2:
                c9181u7.f38663y.m8390g(i8);
                break;
            case 3:
                C9301h3 c9301h3 = ListeningService.f26594y;
                C9301h3.m15457f(c9181u7.f38639a, i8);
                c9181u7.m15305b();
                break;
            case 4:
                c9181u7.f38641c.m15215n(i8);
                break;
            case 5:
                Integer valueOf = Integer.valueOf(i8);
                C9071I4 c9071i4 = c9181u7.f38641c;
                C7365r c7365r = c9071i4.f38000h;
                if (!c7365r.remove(valueOf)) {
                    c7365r.add(0, Integer.valueOf(i8));
                }
                c9071i4.m15205d();
                break;
            case 6:
                c9181u7.f38641c.m15215n(i8);
                break;
            case 7:
                c9181u7.f38641c.m15215n(i8);
                break;
            case 8:
                c9181u7.f38641c.m15215n(i8);
                break;
            case 9:
                Integer valueOf2 = Integer.valueOf(i8);
                C9071I4 c9071i42 = c9181u7.f38641c;
                C7365r c7365r2 = c9071i42.f38000h;
                if (!c7365r2.remove(valueOf2)) {
                    c7365r2.add(0, Integer.valueOf(i8));
                }
                c9071i42.m15205d();
                break;
            case 10:
                c9181u7.f38641c.m15215n(i8);
                break;
            case 11:
                C0431a c0431a = PlaybackService.f26556M;
                AbstractC4759u.m7879W();
                C9002A7 c9002a7 = new C9002A7(i8);
                C7365r c7365r3 = c9181u7.f38650l;
                if (!AbstractC5444k.m9023c(AbstractC1147p.m2302N0(AbstractC1148q.m2344g0(c7365r3) - 1, c7365r3), c9002a7)) {
                    c9181u7.m15319p(c9002a7);
                    break;
                } else {
                    c9181u7.m15305b();
                    break;
                }
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                c9181u7.f38655q.m8390g(i8);
                break;
            default:
                c9181u7.f38663y.m8390g(i8);
                break;
        }
        return c0900b;
    }

    public /* synthetic */ C9758T(C9181U7 c9181u7, int i8, int i9) {
        this.f41280m = i9;
        this.f41281n = c9181u7;
        this.f41282o = i8;
    }
}
