package p293h7;

import java.util.concurrent.ScheduledFuture;

/* renamed from: h7.h */
/* loaded from: classes3.dex */
public final class C7683h implements InterfaceC7687j {

    /* renamed from: m */
    public final ScheduledFuture f31513m;

    public C7683h(ScheduledFuture scheduledFuture) {
        this.f31513m = scheduledFuture;
    }

    @Override // p293h7.InterfaceC7687j
    /* renamed from: c */
    public final void mo13290c(Throwable th) {
        if (th != null) {
            this.f31513m.cancel(false);
        }
    }

    public final String toString() {
        return "CancelFutureOnCancel[" + this.f31513m + ']';
    }
}
