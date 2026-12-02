package p300i5;

import android.app.Activity;
import android.os.Build;
import android.view.Window;
import p009B0.C0307x;
import p141Q4.C3679c;
import p188W.InterfaceC5087H;
import p394t1.C10957n0;
import p394t1.C10959o0;
import p394t1.C10961p0;
import p394t1.C10965r0;
import p394t1.C10967s0;

/* renamed from: i5.O */
/* loaded from: classes3.dex */
public final class C7933O implements InterfaceC5087H {

    /* renamed from: a */
    public final /* synthetic */ int f33113a;

    /* renamed from: b */
    public final /* synthetic */ Activity f33114b;

    /* renamed from: c */
    public final /* synthetic */ C3679c f33115c;

    /* renamed from: d */
    public final /* synthetic */ boolean f33116d;

    public /* synthetic */ C7933O(Activity activity, C3679c c3679c, boolean z8, int i8) {
        this.f33113a = i8;
        this.f33114b = activity;
        this.f33115c = c3679c;
        this.f33116d = z8;
    }

    @Override // p188W.InterfaceC5087H
    /* renamed from: a */
    public final void mo353a() {
        switch (this.f33113a) {
            case 0:
                Activity activity = this.f33114b;
                Window window = activity != null ? activity.getWindow() : null;
                if (activity != null && window != null) {
                    if (!this.f33115c.m6847i() && !this.f33116d) {
                        activity.setRequestedOrientation(-1);
                    }
                    C0307x c0307x = new C0307x(window.getDecorView());
                    int i8 = Build.VERSION.SDK_INT;
                    (i8 >= 35 ? new C10967s0(window, c0307x) : i8 >= 30 ? new C10965r0(window, c0307x) : i8 >= 26 ? new C10961p0(window, c0307x) : i8 >= 23 ? new C10959o0(window, c0307x) : new C10957n0(window, c0307x)).mo15046R(7);
                    break;
                }
                break;
            default:
                Activity activity2 = this.f33114b;
                Window window2 = activity2 != null ? activity2.getWindow() : null;
                if (activity2 != null && window2 != null) {
                    if (!this.f33115c.m6847i() && !this.f33116d) {
                        activity2.setRequestedOrientation(-1);
                    }
                    C0307x c0307x2 = new C0307x(window2.getDecorView());
                    int i9 = Build.VERSION.SDK_INT;
                    (i9 >= 35 ? new C10967s0(window2, c0307x2) : i9 >= 30 ? new C10965r0(window2, c0307x2) : i9 >= 26 ? new C10961p0(window2, c0307x2) : i9 >= 23 ? new C10959o0(window2, c0307x2) : new C10957n0(window2, c0307x2)).mo15046R(7);
                    break;
                }
                break;
        }
    }
}
