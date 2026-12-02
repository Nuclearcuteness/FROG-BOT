package p251d;

import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import p162T.C4287P0;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5444k;

/* renamed from: d.E */
/* loaded from: classes.dex */
public final class C6781E {

    /* renamed from: a */
    public static final C6781E f27209a = new C6781E();

    /* renamed from: a */
    public final OnBackInvokedCallback m12107a(InterfaceC5040a interfaceC5040a) {
        AbstractC5444k.m9028h(interfaceC5040a, "onBackInvoked");
        return new C4287P0(1, interfaceC5040a);
    }

    /* renamed from: b */
    public final void m12108b(Object obj, int i8, Object obj2) {
        AbstractC5444k.m9028h(obj, "dispatcher");
        AbstractC5444k.m9028h(obj2, "callback");
        ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(i8, (OnBackInvokedCallback) obj2);
    }

    /* renamed from: c */
    public final void m12109c(Object obj, Object obj2) {
        AbstractC5444k.m9028h(obj, "dispatcher");
        AbstractC5444k.m9028h(obj2, "callback");
        ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
    }
}
