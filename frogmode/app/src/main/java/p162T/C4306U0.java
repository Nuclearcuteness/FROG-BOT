package p162T;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import p186V6.InterfaceC5040a;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p407v.C11363c;

/* renamed from: T.U0 */
/* loaded from: classes3.dex */
public final class C4306U0 implements OnBackAnimationCallback {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC7631D f16323a;

    /* renamed from: b */
    public final /* synthetic */ C11363c f16324b;

    /* renamed from: c */
    public final /* synthetic */ InterfaceC5040a f16325c;

    public C4306U0(InterfaceC5040a interfaceC5040a, C11363c c11363c, InterfaceC7631D interfaceC7631D) {
        this.f16323a = interfaceC7631D;
        this.f16324b = c11363c;
        this.f16325c = interfaceC5040a;
    }

    public final void onBackCancelled() {
        AbstractC7635F.m13243x(this.f16323a, null, null, new C4294R0(this.f16324b, null), 3);
    }

    public final void onBackInvoked() {
        this.f16325c.mo15a();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        AbstractC7635F.m13243x(this.f16323a, null, null, new C4298S0(this.f16324b, backEvent, null), 3);
    }

    public final void onBackStarted(BackEvent backEvent) {
        AbstractC7635F.m13243x(this.f16323a, null, null, new C4302T0(this.f16324b, backEvent, null), 3);
    }
}
