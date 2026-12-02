package p162T;

import android.view.View;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import p186V6.InterfaceC5040a;

/* renamed from: T.Q0 */
/* loaded from: classes3.dex */
public abstract class AbstractC4291Q0 {
    /* renamed from: a */
    public static final OnBackInvokedCallback m7437a(InterfaceC5040a interfaceC5040a) {
        return new C4287P0(0, interfaceC5040a);
    }

    /* renamed from: b */
    public static final void m7438b(View view, Object obj) {
        OnBackInvokedDispatcher findOnBackInvokedDispatcher;
        if (!(obj instanceof OnBackInvokedCallback) || (findOnBackInvokedDispatcher = view.findOnBackInvokedDispatcher()) == null) {
            return;
        }
        findOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, (OnBackInvokedCallback) obj);
    }

    /* renamed from: c */
    public static final void m7439c(View view, Object obj) {
        OnBackInvokedDispatcher findOnBackInvokedDispatcher;
        if (!(obj instanceof OnBackInvokedCallback) || (findOnBackInvokedDispatcher = view.findOnBackInvokedDispatcher()) == null) {
            return;
        }
        findOnBackInvokedDispatcher.unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj);
    }
}
