package p396t3;

import android.app.PendingIntent;
import android.os.Looper;
import p129P.AbstractC3489c;
import p304j$.util.Objects;

/* renamed from: t3.e0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C11069e0 implements InterfaceC11072f0, InterfaceC11005A0 {

    /* renamed from: m */
    public final /* synthetic */ PendingIntent f47069m;

    public /* synthetic */ C11069e0(int i8, PendingIntent pendingIntent) {
        this.f47069m = pendingIntent;
    }

    @Override // p396t3.InterfaceC11005A0
    /* renamed from: e */
    public void mo255e(InterfaceC11111s0 interfaceC11111s0, int i8) {
        interfaceC11111s0.mo15111f(i8, this.f47069m);
    }

    @Override // p396t3.InterfaceC11072f0
    /* renamed from: j */
    public void mo259j(C11046V c11046v) {
        if (c11046v.mo18156v()) {
            PendingIntent pendingIntent = c11046v.f46961q;
            PendingIntent pendingIntent2 = this.f47069m;
            if (Objects.equals(pendingIntent, pendingIntent2)) {
                return;
            }
            c11046v.f46961q = pendingIntent2;
            C11122w c11122w = c11046v.f46945a;
            c11122w.getClass();
            AbstractC3489c.m6426F(Looper.myLooper() == c11122w.f47355q.getLooper());
            c11122w.f47354p.getClass();
        }
    }

    public /* synthetic */ C11069e0(PendingIntent pendingIntent) {
        this.f47069m = pendingIntent;
    }
}
