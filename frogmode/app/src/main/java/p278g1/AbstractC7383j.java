package p278g1;

import android.view.View;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import p162T.C4287P0;
import p186V6.InterfaceC5040a;

/* renamed from: g1.j */
/* loaded from: classes3.dex */
public abstract class AbstractC7383j {
    /* renamed from: a */
    public static final OnBackInvokedCallback m12763a(InterfaceC5040a interfaceC5040a) {
        return new C4287P0(2, interfaceC5040a);
    }

    /* renamed from: b */
    public static final void m12764b(View view, Object obj) {
        OnBackInvokedDispatcher findOnBackInvokedDispatcher;
        if (!(obj instanceof OnBackInvokedCallback) || (findOnBackInvokedDispatcher = view.findOnBackInvokedDispatcher()) == null) {
            return;
        }
        findOnBackInvokedDispatcher.registerOnBackInvokedCallback(1000000, (OnBackInvokedCallback) obj);
    }

    /* renamed from: c */
    public static final void m12765c(View view, Object obj) {
        OnBackInvokedDispatcher findOnBackInvokedDispatcher;
        if (!(obj instanceof OnBackInvokedCallback) || (findOnBackInvokedDispatcher = view.findOnBackInvokedDispatcher()) == null) {
            return;
        }
        findOnBackInvokedDispatcher.unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj);
    }
}
