package p339m6;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;

/* renamed from: m6.O */
/* loaded from: classes3.dex */
public final class RunnableFutureC10175O extends AbstractC10199x implements RunnableFuture {

    /* renamed from: t */
    public volatile C10174N f43516t;

    public RunnableFutureC10175O(Callable callable) {
        this.f43516t = new C10174N(this, callable);
    }

    @Override // p339m6.AbstractC10190o
    /* renamed from: d */
    public final void mo16275d() {
        C10174N c10174n;
        if (m16293q() && (c10174n = this.f43516t) != null) {
            c10174n.m16265c();
        }
        this.f43516t = null;
    }

    @Override // p339m6.AbstractC10190o
    /* renamed from: l */
    public final String mo16273l() {
        C10174N c10174n = this.f43516t;
        if (c10174n == null) {
            return super.mo16273l();
        }
        return "task=[" + c10174n + "]";
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        C10174N c10174n = this.f43516t;
        if (c10174n != null) {
            c10174n.run();
        }
        this.f43516t = null;
    }
}
