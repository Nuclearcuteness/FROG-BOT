package p339m6;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import p212Y5.CallableC5778b;

/* renamed from: m6.u */
/* loaded from: classes3.dex */
public final class C10196u extends AbstractRunnableC10165E {

    /* renamed from: o */
    public final EnumC10198w f43557o;

    /* renamed from: p */
    public final /* synthetic */ C10197v f43558p;

    /* renamed from: q */
    public final CallableC5778b f43559q;

    /* renamed from: r */
    public final /* synthetic */ C10197v f43560r;

    public C10196u(C10197v c10197v, CallableC5778b callableC5778b) {
        EnumC10198w enumC10198w = EnumC10198w.f43564m;
        this.f43560r = c10197v;
        this.f43558p = c10197v;
        this.f43557o = enumC10198w;
        this.f43559q = callableC5778b;
    }

    @Override // p339m6.AbstractRunnableC10165E
    /* renamed from: a */
    public final void mo16263a(Throwable th) {
        C10197v c10197v = this.f43558p;
        c10197v.f43563y = null;
        if (th instanceof ExecutionException) {
            c10197v.m16291o(((ExecutionException) th).getCause());
        } else if (th instanceof CancellationException) {
            c10197v.cancel(false);
        } else {
            c10197v.m16291o(th);
        }
    }

    @Override // p339m6.AbstractRunnableC10165E
    /* renamed from: b */
    public final void mo16264b(Object obj) {
        this.f43558p.f43563y = null;
        this.f43560r.m16290n(obj);
    }

    @Override // p339m6.AbstractRunnableC10165E
    /* renamed from: d */
    public final boolean mo16266d() {
        return this.f43558p.isDone();
    }

    @Override // p339m6.AbstractRunnableC10165E
    /* renamed from: e */
    public final Object mo16267e() {
        this.f43559q.call();
        return null;
    }

    @Override // p339m6.AbstractRunnableC10165E
    /* renamed from: f */
    public final String mo16268f() {
        return this.f43559q.toString();
    }
}
