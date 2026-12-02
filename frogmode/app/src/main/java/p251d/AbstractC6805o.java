package p251d;

import android.graphics.Color;
import android.os.Build;
import android.view.View;
import android.view.Window;
import p129P.AbstractC3489c;
import p195W6.AbstractC5444k;

/* renamed from: d.o */
/* loaded from: classes.dex */
public abstract class AbstractC6805o {

    /* renamed from: a */
    public static C6806p f27285a;

    static {
        Color.argb(230, 255, 255, 255);
        Color.argb(128, 27, 27, 27);
    }

    /* renamed from: a */
    public static final void m12134a(AbstractActivityC6803m abstractActivityC6803m, C6789M c6789m, C6789M c6789m2) {
        View decorView = abstractActivityC6803m.getWindow().getDecorView();
        AbstractC5444k.m9027g(decorView, "window.decorView");
        AbstractC5444k.m9027g(decorView.getResources(), "view.resources");
        AbstractC5444k.m9027g(decorView.getResources(), "view.resources");
        AbstractC3489c abstractC3489c = f27285a;
        AbstractC3489c abstractC3489c2 = abstractC3489c;
        if (abstractC3489c == null) {
            int i8 = Build.VERSION.SDK_INT;
            if (i8 >= 30) {
                abstractC3489c2 = new C6811u();
            } else if (i8 >= 29) {
                abstractC3489c2 = new C6810t();
            } else if (i8 >= 28) {
                abstractC3489c2 = new C6809s();
            } else if (i8 >= 26) {
                abstractC3489c2 = new C6808r();
            } else if (i8 >= 23) {
                abstractC3489c2 = new C6807q();
            } else {
                C6806p c6806p = new C6806p();
                f27285a = c6806p;
                abstractC3489c2 = c6806p;
            }
        }
        AbstractC3489c abstractC3489c3 = abstractC3489c2;
        Window window = abstractActivityC6803m.getWindow();
        AbstractC5444k.m9027g(window, "window");
        abstractC3489c3.mo6490p0(c6789m, c6789m2, window, decorView, true, true);
        Window window2 = abstractActivityC6803m.getWindow();
        AbstractC5444k.m9027g(window2, "window");
        abstractC3489c3.mo6491r(window2);
    }
}
