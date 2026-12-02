package p251d;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;

/* renamed from: d.F */
/* loaded from: classes.dex */
public final class C6782F implements OnBackAnimationCallback {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC5042c f27210a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC5042c f27211b;

    /* renamed from: c */
    public final /* synthetic */ InterfaceC5040a f27212c;

    /* renamed from: d */
    public final /* synthetic */ InterfaceC5040a f27213d;

    public C6782F(InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2) {
        this.f27210a = interfaceC5042c;
        this.f27211b = interfaceC5042c2;
        this.f27212c = interfaceC5040a;
        this.f27213d = interfaceC5040a2;
    }

    public final void onBackCancelled() {
        this.f27213d.mo15a();
    }

    public final void onBackInvoked() {
        this.f27212c.mo15a();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        AbstractC5444k.m9028h(backEvent, "backEvent");
        this.f27211b.mo350c(new C6792b(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        AbstractC5444k.m9028h(backEvent, "backEvent");
        this.f27210a.mo350c(new C6792b(backEvent));
    }
}
