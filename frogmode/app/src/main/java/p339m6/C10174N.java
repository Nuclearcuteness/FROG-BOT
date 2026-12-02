package p339m6;

import java.util.concurrent.Callable;

/* renamed from: m6.N */
/* loaded from: classes3.dex */
public final class C10174N extends AbstractRunnableC10165E {

    /* renamed from: o */
    public final Callable f43514o;

    /* renamed from: p */
    public final /* synthetic */ RunnableFutureC10175O f43515p;

    public C10174N(RunnableFutureC10175O runnableFutureC10175O, Callable callable) {
        this.f43515p = runnableFutureC10175O;
        callable.getClass();
        this.f43514o = callable;
    }

    @Override // p339m6.AbstractRunnableC10165E
    /* renamed from: a */
    public final void mo16263a(Throwable th) {
        this.f43515p.m16291o(th);
    }

    @Override // p339m6.AbstractRunnableC10165E
    /* renamed from: b */
    public final void mo16264b(Object obj) {
        this.f43515p.m16290n(obj);
    }

    @Override // p339m6.AbstractRunnableC10165E
    /* renamed from: d */
    public final boolean mo16266d() {
        return this.f43515p.isDone();
    }

    @Override // p339m6.AbstractRunnableC10165E
    /* renamed from: e */
    public final Object mo16267e() {
        return this.f43514o.call();
    }

    @Override // p339m6.AbstractRunnableC10165E
    /* renamed from: f */
    public final String mo16268f() {
        return this.f43514o.toString();
    }
}
