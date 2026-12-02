package p303j;

import android.app.Activity;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import p095L.AbstractC2757j;
import p304j$.util.Objects;

/* renamed from: j.p */
/* loaded from: classes3.dex */
public abstract class AbstractC8872p {
    /* renamed from: a */
    public static OnBackInvokedDispatcher m14712a(Activity activity) {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        onBackInvokedDispatcher = activity.getOnBackInvokedDispatcher();
        return onBackInvokedDispatcher;
    }

    /* renamed from: b */
    public static OnBackInvokedCallback m14713b(Object obj, LayoutInflaterFactory2C8877u layoutInflaterFactory2C8877u) {
        Objects.requireNonNull(layoutInflaterFactory2C8877u);
        C8871o c8871o = new C8871o(0, layoutInflaterFactory2C8877u);
        AbstractC2757j.m4953l(obj).registerOnBackInvokedCallback(1000000, c8871o);
        return c8871o;
    }

    /* renamed from: c */
    public static void m14714c(Object obj, Object obj2) {
        AbstractC2757j.m4953l(obj).unregisterOnBackInvokedCallback(AbstractC2757j.m4950i(obj2));
    }
}
