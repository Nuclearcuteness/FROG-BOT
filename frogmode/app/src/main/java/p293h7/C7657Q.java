package p293h7;

import java.util.concurrent.ScheduledFuture;

/* renamed from: h7.Q */
/* loaded from: classes3.dex */
public final class C7657Q implements InterfaceC7660S {

    /* renamed from: m */
    public final ScheduledFuture f31478m;

    public C7657Q(ScheduledFuture scheduledFuture) {
        this.f31478m = scheduledFuture;
    }

    @Override // p293h7.InterfaceC7660S
    /* renamed from: a */
    public final void mo13207a() {
        this.f31478m.cancel(false);
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.f31478m + ']';
    }
}
