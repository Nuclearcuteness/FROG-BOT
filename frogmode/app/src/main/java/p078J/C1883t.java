package p078J;

import android.app.Activity;
import android.os.Build;
import android.view.Window;
import androidx.lifecycle.AbstractC6195S;
import com.anilili.playback.PlaybackService;
import java.util.Set;
import org.chromium.net.UrlRequest;
import p009B0.C0307x;
import p019C1.C0431a;
import p109M4.C3057n0;
import p112N.C3117N;
import p150R4.C3863b0;
import p162T.DialogC4326Z0;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p188W.InterfaceC5087H;
import p188W.InterfaceC5122Z;
import p195W6.C5453t;
import p219Z4.C5841y;
import p278g1.C7392s;
import p278g1.DialogC7390q;
import p291h5.AbstractC7598c;
import p291h5.C7601f;
import p291h5.EnumC7597b;
import p300i5.AbstractC7979T1;
import p300i5.C8065c4;
import p320k5.C9181U7;
import p320k5.C9402s0;
import p339m6.InterfaceFutureC10167G;
import p394t1.C10957n0;
import p394t1.C10959o0;
import p394t1.C10961p0;
import p394t1.C10965r0;
import p394t1.C10967s0;
import p396t3.C11122w;

/* renamed from: J.t */
/* loaded from: classes3.dex */
public final class C1883t implements InterfaceC5087H {

    /* renamed from: a */
    public final /* synthetic */ int f6784a;

    /* renamed from: b */
    public final /* synthetic */ Object f6785b;

    public /* synthetic */ C1883t(int i8, Object obj) {
        this.f6784a = i8;
        this.f6785b = obj;
    }

    @Override // p188W.InterfaceC5087H
    /* renamed from: a */
    public final void mo353a() {
        Window window;
        switch (this.f6784a) {
            case 0:
                ((C3117N) this.f6785b).m5521k();
                break;
            case 1:
                ((C3863b0) this.f6785b).f14052a.m8390g(r1.f14052a.m8389f() - 1);
                break;
            case 2:
                DialogC4326Z0 dialogC4326Z0 = (DialogC4326Z0) this.f6785b;
                dialogC4326Z0.dismiss();
                dialogC4326Z0.f16458s.m3502e();
                break;
            case 3:
                ((C5841y) this.f6785b).m9625j();
                break;
            case 4:
                DialogC7390q dialogC7390q = (DialogC7390q) this.f6785b;
                dialogC7390q.dismiss();
                dialogC7390q.f30283s.m3502e();
                break;
            case 5:
                C7392s c7392s = (C7392s) this.f6785b;
                c7392s.m3502e();
                AbstractC6195S.m10582k(c7392s, null);
                c7392s.f30308z.removeViewImmediate(c7392s);
                break;
            case 6:
                if (AbstractC7598c.f31367d == ((C7601f) this.f6785b)) {
                    AbstractC7598c.f31367d = null;
                    break;
                }
                break;
            case 7:
                AbstractC7598c.f31366c.remove((EnumC7597b) this.f6785b);
                break;
            case 8:
                Set set = AbstractC7979T1.f33363a;
                InterfaceC5042c interfaceC5042c = (InterfaceC5042c) ((InterfaceC5122Z) this.f6785b).getValue();
                if (interfaceC5042c != null) {
                    interfaceC5042c.mo350c(null);
                    break;
                }
                break;
            case 9:
                C0431a c0431a = PlaybackService.f26556M;
                if (PlaybackService.f26567X == ((C8065c4) this.f6785b)) {
                    PlaybackService.f26567X = null;
                }
                C3057n0.f11008a.m5415e("PlayerSurface episode navigator cleared");
                break;
            case 10:
                ((C5453t) this.f6785b).f22109m = false;
                break;
            case 11:
                C11122w.m18385Y0((InterfaceFutureC10167G) this.f6785b);
                break;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                C0431a c0431a2 = PlaybackService.f26556M;
                if (PlaybackService.f26567X == ((C8065c4) this.f6785b)) {
                    PlaybackService.f26567X = null;
                }
                C3057n0.f11008a.m5415e("Embed player episode navigator cleared");
                break;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                ((C9181U7) this.f6785b).f38641c.m15204c();
                break;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                C0431a c0431a3 = PlaybackService.f26556M;
                AbstractC4759u.m7879W();
                Activity activity = (Activity) this.f6785b;
                if (activity != null) {
                    activity.setRequestedOrientation(-1);
                }
                if (activity != null && (window = activity.getWindow()) != null) {
                    C0307x c0307x = new C0307x(window.getDecorView());
                    int i8 = Build.VERSION.SDK_INT;
                    (i8 >= 35 ? new C10967s0(window, c0307x) : i8 >= 30 ? new C10965r0(window, c0307x) : i8 >= 26 ? new C10961p0(window, c0307x) : i8 >= 23 ? new C10959o0(window, c0307x) : new C10957n0(window, c0307x)).mo15046R(7);
                    break;
                }
                break;
            default:
                ((C9402s0) this.f6785b).f39688g.f37924a = 0;
                break;
        }
    }
}
