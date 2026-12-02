package p283g6;

import java.util.concurrent.Executor;
import p026D.C0478A;
import p118N5.ExecutorC3194n;
import p339m6.RunnableC10201z;

/* renamed from: g6.f */
/* loaded from: classes3.dex */
public final class C7518f {

    /* renamed from: a */
    public final /* synthetic */ int f30985a = 1;

    /* renamed from: b */
    public final Object f30986b = new Object();

    /* renamed from: c */
    public final Executor f30987c;

    /* renamed from: d */
    public final Object f30988d;

    public C7518f(ExecutorC3194n executorC3194n, InterfaceC7514b interfaceC7514b) {
        this.f30987c = executorC3194n;
        this.f30988d = interfaceC7514b;
    }

    /* renamed from: b */
    private final void m13038b(C0478A c0478a) {
        synchronized (this.f30986b) {
        }
        this.f30987c.execute(new RunnableC10201z((Object) this, false, (Object) c0478a, 9));
    }

    /* renamed from: c */
    private final void m13039c(C0478A c0478a) {
        if (c0478a.m1213e()) {
            return;
        }
        synchronized (this.f30986b) {
        }
        ((ExecutorC3194n) this.f30987c).execute(new RunnableC10201z((Object) this, false, (Object) c0478a, 10));
    }

    /* renamed from: a */
    public final void m13040a(C0478A c0478a) {
        switch (this.f30985a) {
            case 0:
                m13038b(c0478a);
                return;
            case 1:
                m13039c(c0478a);
                return;
            default:
                if (c0478a.m1213e()) {
                    synchronized (this.f30986b) {
                    }
                    ((ExecutorC3194n) this.f30987c).execute(new RunnableC10201z((Object) this, false, (Object) c0478a, 11));
                    return;
                }
                return;
        }
    }

    public C7518f(ExecutorC3194n executorC3194n, InterfaceC7515c interfaceC7515c) {
        this.f30987c = executorC3194n;
        this.f30988d = interfaceC7515c;
    }

    public C7518f(Executor executor, InterfaceC7513a interfaceC7513a) {
        this.f30987c = executor;
        this.f30988d = interfaceC7513a;
    }
}
