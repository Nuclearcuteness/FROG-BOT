package p358p;

import android.view.View;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import p303j.C8871o;
import p304j$.util.Objects;

/* renamed from: p.W0 */
/* loaded from: classes3.dex */
public abstract class AbstractC10423W0 {
    /* renamed from: a */
    public static OnBackInvokedDispatcher m16706a(View view) {
        return view.findOnBackInvokedDispatcher();
    }

    /* renamed from: b */
    public static OnBackInvokedCallback m16707b(Runnable runnable) {
        Objects.requireNonNull(runnable);
        return new C8871o(1, runnable);
    }

    /* renamed from: c */
    public static void m16708c(Object obj, Object obj2) {
        ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(1000000, (OnBackInvokedCallback) obj2);
    }

    /* renamed from: d */
    public static void m16709d(Object obj, Object obj2) {
        ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
    }
}
