package p366p7;

import p186V6.InterfaceC5044e;
import p293h7.C7712v0;
import p293h7.C7714w0;
import p293h7.C7716x0;
import p293h7.InterfaceC7660S;
import p340m7.AbstractC10223u;

/* renamed from: p7.a */
/* loaded from: classes3.dex */
public final class C10647a {

    /* renamed from: a */
    public final C7716x0 f45375a;

    /* renamed from: b */
    public final InterfaceC5044e f45376b;

    /* renamed from: c */
    public Object f45377c;

    /* renamed from: d */
    public int f45378d;

    /* renamed from: e */
    public final /* synthetic */ C10649c f45379e;

    public C10647a(C10649c c10649c, C7716x0 c7716x0, InterfaceC5044e interfaceC5044e) {
        C7712v0 c7712v0 = C7712v0.f31556u;
        C7714w0 c7714w0 = C7714w0.f31558u;
        this.f45379e = c10649c;
        this.f45375a = c7716x0;
        this.f45376b = interfaceC5044e;
        this.f45378d = -1;
    }

    /* renamed from: a */
    public final void m17137a() {
        Object obj = this.f45377c;
        if (obj instanceof AbstractC10223u) {
            ((AbstractC10223u) obj).mo14953h(this.f45378d, this.f45379e.f45385m);
            return;
        }
        InterfaceC7660S interfaceC7660S = obj instanceof InterfaceC7660S ? (InterfaceC7660S) obj : null;
        if (interfaceC7660S != null) {
            interfaceC7660S.mo13207a();
        }
    }
}
