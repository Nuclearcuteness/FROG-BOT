package p339m6;

import com.google.android.gms.internal.cast.AbstractC6577C;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import p003A2.C0070g0;
import p188W.AbstractC5147m;

/* renamed from: m6.p */
/* loaded from: classes3.dex */
public final class RunnableC10191p extends AbstractC10199x implements Runnable {

    /* renamed from: t */
    public InterfaceFutureC10167G f43550t;

    /* renamed from: u */
    public C0070g0 f43551u;

    @Override // p339m6.AbstractC10190o
    /* renamed from: d */
    public final void mo16275d() {
        InterfaceFutureC10167G interfaceFutureC10167G = this.f43550t;
        if ((interfaceFutureC10167G != null) & (this.f43547m instanceof C10176a)) {
            interfaceFutureC10167G.cancel(m16293q());
        }
        this.f43550t = null;
        this.f43551u = null;
    }

    @Override // p339m6.AbstractC10190o
    /* renamed from: l */
    public final String mo16273l() {
        String str;
        InterfaceFutureC10167G interfaceFutureC10167G = this.f43550t;
        C0070g0 c0070g0 = this.f43551u;
        String mo16273l = super.mo16273l();
        if (interfaceFutureC10167G != null) {
            str = "inputFuture=[" + interfaceFutureC10167G + "], ";
        } else {
            str = "";
        }
        if (c0070g0 == null) {
            if (mo16273l != null) {
                return AbstractC5147m.m8442m(str, mo16273l);
            }
            return null;
        }
        return str + "function=[" + c0070g0 + "]";
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceFutureC10167G interfaceFutureC10167G = this.f43550t;
        C0070g0 c0070g0 = this.f43551u;
        if (((this.f43547m instanceof C10176a) | (interfaceFutureC10167G == null)) || (c0070g0 == null)) {
            return;
        }
        this.f43550t = null;
        if (interfaceFutureC10167G.isCancelled()) {
            m16292p(interfaceFutureC10167G);
            return;
        }
        try {
            try {
                Object apply = c0070g0.apply(AbstractC6577C.m11691D(interfaceFutureC10167G));
                this.f43551u = null;
                m16290n(apply);
            } catch (Throwable th) {
                try {
                    if (th instanceof InterruptedException) {
                        Thread.currentThread().interrupt();
                    }
                    m16291o(th);
                } finally {
                    this.f43551u = null;
                }
            }
        } catch (Error e3) {
            m16291o(e3);
        } catch (CancellationException unused) {
            cancel(false);
        } catch (ExecutionException e8) {
            m16291o(e8.getCause());
        } catch (Exception e9) {
            m16291o(e9);
        }
    }
}
