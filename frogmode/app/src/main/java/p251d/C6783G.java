package p251d;

import android.window.OnBackInvokedCallback;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;

/* renamed from: d.G */
/* loaded from: classes.dex */
public final class C6783G {

    /* renamed from: a */
    public static final C6783G f27214a = new C6783G();

    /* renamed from: a */
    public final OnBackInvokedCallback m12110a(InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2) {
        AbstractC5444k.m9028h(interfaceC5042c, "onBackStarted");
        AbstractC5444k.m9028h(interfaceC5042c2, "onBackProgressed");
        AbstractC5444k.m9028h(interfaceC5040a, "onBackInvoked");
        AbstractC5444k.m9028h(interfaceC5040a2, "onBackCancelled");
        return new C6782F(interfaceC5042c, interfaceC5042c2, interfaceC5040a, interfaceC5040a2);
    }
}
