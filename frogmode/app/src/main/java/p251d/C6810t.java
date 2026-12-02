package p251d;

import android.os.Build;
import android.view.View;
import android.view.Window;
import p009B0.C0307x;
import p195W6.AbstractC5444k;
import p316k1.AbstractC8970b;
import p333m0.AbstractC10102f;
import p394t1.C10957n0;
import p394t1.C10959o0;
import p394t1.C10961p0;
import p394t1.C10965r0;
import p394t1.C10967s0;

/* renamed from: d.t */
/* loaded from: classes.dex */
public class C6810t extends C6809s {
    @Override // p251d.C6808r, p129P.AbstractC3489c
    /* renamed from: p0 */
    public void mo6490p0(C6789M c6789m, C6789M c6789m2, Window window, View view, boolean z8, boolean z9) {
        AbstractC5444k.m9028h(c6789m, "statusBarStyle");
        AbstractC5444k.m9028h(c6789m2, "navigationBarStyle");
        AbstractC5444k.m9028h(window, "window");
        AbstractC5444k.m9028h(view, "view");
        AbstractC10102f.m16078z0(window, false);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        window.setStatusBarContrastEnforced(false);
        window.setNavigationBarContrastEnforced(false);
        C0307x c0307x = new C0307x(view);
        int i8 = Build.VERSION.SDK_INT;
        AbstractC8970b c10967s0 = i8 >= 35 ? new C10967s0(window, c0307x) : i8 >= 30 ? new C10965r0(window, c0307x) : i8 >= 26 ? new C10961p0(window, c0307x) : i8 >= 23 ? new C10959o0(window, c0307x) : new C10957n0(window, c0307x);
        c10967s0.mo15044O(!z8);
        c10967s0.mo15043N(!z9);
    }
}
