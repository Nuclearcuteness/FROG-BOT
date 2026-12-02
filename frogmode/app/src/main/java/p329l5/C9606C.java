package p329l5;

import android.app.Activity;
import android.os.Build;
import android.view.Window;
import com.anilili.playback.PlaybackService;
import p009B0.C0307x;
import p019C1.C0431a;
import p174U3.AbstractC4759u;
import p188W.InterfaceC5087H;
import p320k5.C9181U7;
import p394t1.C10957n0;
import p394t1.C10959o0;
import p394t1.C10961p0;
import p394t1.C10965r0;
import p394t1.C10967s0;

/* renamed from: l5.C */
/* loaded from: classes3.dex */
public final class C9606C implements InterfaceC5087H {

    /* renamed from: a */
    public final /* synthetic */ int f40493a;

    /* renamed from: b */
    public final /* synthetic */ Activity f40494b;

    /* renamed from: c */
    public final /* synthetic */ C9181U7 f40495c;

    public /* synthetic */ C9606C(Activity activity, C9181U7 c9181u7, int i8) {
        this.f40493a = i8;
        this.f40494b = activity;
        this.f40495c = c9181u7;
    }

    @Override // p188W.InterfaceC5087H
    /* renamed from: a */
    public final void mo353a() {
        Window window;
        Window window2;
        Window window3;
        Window window4;
        C9181U7 c9181u7 = this.f40495c;
        Activity activity = this.f40494b;
        switch (this.f40493a) {
            case 0:
                C0431a c0431a = PlaybackService.f26556M;
                AbstractC4759u.m7879W();
                if (activity != null) {
                    activity.setRequestedOrientation(-1);
                }
                if (activity != null && (window = activity.getWindow()) != null) {
                    C0307x c0307x = new C0307x(window.getDecorView());
                    int i8 = Build.VERSION.SDK_INT;
                    (i8 >= 35 ? new C10967s0(window, c0307x) : i8 >= 30 ? new C10965r0(window, c0307x) : i8 >= 26 ? new C10961p0(window, c0307x) : i8 >= 23 ? new C10959o0(window, c0307x) : new C10957n0(window, c0307x)).mo15046R(7);
                }
                c9181u7.f38641c.m15204c();
                break;
            case 1:
                C0431a c0431a2 = PlaybackService.f26556M;
                AbstractC4759u.m7879W();
                if (activity != null) {
                    activity.setRequestedOrientation(-1);
                }
                if (activity != null && (window2 = activity.getWindow()) != null) {
                    C0307x c0307x2 = new C0307x(window2.getDecorView());
                    int i9 = Build.VERSION.SDK_INT;
                    (i9 >= 35 ? new C10967s0(window2, c0307x2) : i9 >= 30 ? new C10965r0(window2, c0307x2) : i9 >= 26 ? new C10961p0(window2, c0307x2) : i9 >= 23 ? new C10959o0(window2, c0307x2) : new C10957n0(window2, c0307x2)).mo15046R(7);
                }
                c9181u7.f38641c.m15204c();
                break;
            case 2:
                C0431a c0431a3 = PlaybackService.f26556M;
                AbstractC4759u.m7879W();
                if (activity != null) {
                    activity.setRequestedOrientation(-1);
                }
                if (activity != null && (window3 = activity.getWindow()) != null) {
                    C0307x c0307x3 = new C0307x(window3.getDecorView());
                    int i10 = Build.VERSION.SDK_INT;
                    (i10 >= 35 ? new C10967s0(window3, c0307x3) : i10 >= 30 ? new C10965r0(window3, c0307x3) : i10 >= 26 ? new C10961p0(window3, c0307x3) : i10 >= 23 ? new C10959o0(window3, c0307x3) : new C10957n0(window3, c0307x3)).mo15046R(7);
                }
                c9181u7.f38641c.m15204c();
                break;
            default:
                C0431a c0431a4 = PlaybackService.f26556M;
                AbstractC4759u.m7879W();
                if (activity != null) {
                    activity.setRequestedOrientation(-1);
                }
                if (activity != null && (window4 = activity.getWindow()) != null) {
                    C0307x c0307x4 = new C0307x(window4.getDecorView());
                    int i11 = Build.VERSION.SDK_INT;
                    (i11 >= 35 ? new C10967s0(window4, c0307x4) : i11 >= 30 ? new C10965r0(window4, c0307x4) : i11 >= 26 ? new C10961p0(window4, c0307x4) : i11 >= 23 ? new C10959o0(window4, c0307x4) : new C10957n0(window4, c0307x4)).mo15046R(7);
                }
                c9181u7.f38641c.m15204c();
                break;
        }
    }
}
