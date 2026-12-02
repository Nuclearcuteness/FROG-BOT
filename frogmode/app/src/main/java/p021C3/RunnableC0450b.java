package p021C3;

import android.content.pm.PackageManager;
import android.os.RemoteException;
import android.util.Pair;
import java.io.Serializable;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ExecutionException;
import p003A2.C0039H;
import p009B0.C0307x;
import p129P.AbstractC3489c;
import p199X1.AbstractC5622e;
import p199X1.C5636s;
import p199X1.InterfaceC5634q;
import p279g2.C7429c0;
import p288h2.C7547h;
import p335m2.C10132m;
import p339m6.InterfaceFutureC10167G;
import p396t3.C11046V;
import p396t3.C11124w1;
import p396t3.InterfaceC11095n;

/* renamed from: C3.b */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC0450b implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f1574m;

    /* renamed from: n */
    public final /* synthetic */ int f1575n;

    /* renamed from: o */
    public final /* synthetic */ Object f1576o;

    /* renamed from: p */
    public final /* synthetic */ Object f1577p;

    public /* synthetic */ RunnableC0450b(Object obj, int i8, Object obj2, int i9) {
        this.f1574m = i9;
        this.f1576o = obj;
        this.f1575n = i8;
        this.f1577p = obj2;
    }

    /* JADX WARN: Type inference failed for: r2v13, types: [java.lang.Object, m2.n] */
    @Override // java.lang.Runnable
    public final void run() {
        C11124w1 c11124w1;
        switch (this.f1574m) {
            case 0:
                ((C0451c) this.f1576o).f1580c.mo34e(this.f1575n, (Serializable) this.f1577p);
                break;
            case 1:
                ((C0307x) this.f1576o).mo34e(this.f1575n, (PackageManager.NameNotFoundException) this.f1577p);
                break;
            case 2:
                Iterator it = ((CopyOnWriteArraySet) this.f1576o).iterator();
                while (it.hasNext()) {
                    C5636s c5636s = (C5636s) it.next();
                    if (!c5636s.f22510d) {
                        int i8 = this.f1575n;
                        if (i8 != -1) {
                            c5636s.f22508b.m812a(i8);
                        }
                        c5636s.f22509c = true;
                        ((InterfaceC5634q) this.f1577p).mo87c(c5636s.f22507a);
                    }
                }
                break;
            case 3:
                C7547h c7547h = ((C7429c0) this.f1576o).f30558n.f30602h;
                Pair pair = (Pair) this.f1577p;
                c7547h.mo272f(((Integer) pair.first).intValue(), (C0039H) pair.second, this.f1575n);
                break;
            case 4:
                C10132m c10132m = (C10132m) this.f1576o;
                int i9 = c10132m.f43383a;
                this.f1577p.mo272f(i9, c10132m.f43384b, this.f1575n);
                break;
            default:
                InterfaceFutureC10167G interfaceFutureC10167G = (InterfaceFutureC10167G) this.f1577p;
                int i10 = this.f1575n;
                C11046V c11046v = (C11046V) this.f1576o;
                c11046v.getClass();
                try {
                    c11124w1 = (C11124w1) interfaceFutureC10167G.get();
                    AbstractC3489c.m6424D(c11124w1, "SessionResult must not be null");
                } catch (InterruptedException e3) {
                    e = e3;
                    AbstractC5622e.m9365l("MCImplBase", "Session operation failed", e);
                    c11124w1 = new C11124w1(-1);
                } catch (CancellationException e8) {
                    AbstractC5622e.m9365l("MCImplBase", "Session operation cancelled", e8);
                    c11124w1 = new C11124w1(1);
                } catch (ExecutionException e9) {
                    e = e9;
                    AbstractC5622e.m9365l("MCImplBase", "Session operation failed", e);
                    c11124w1 = new C11124w1(-1);
                }
                InterfaceC11095n interfaceC11095n = c11046v.f46939D;
                if (interfaceC11095n != null) {
                    try {
                        interfaceC11095n.mo18249U(c11046v.f46947c, i10, c11124w1.m18393b());
                        break;
                    } catch (RemoteException unused) {
                        AbstractC5622e.m9364k("MCImplBase", "Error in sending");
                    }
                }
                break;
        }
    }

    public /* synthetic */ RunnableC0450b(Object obj, Object obj2, int i8, int i9) {
        this.f1574m = i9;
        this.f1576o = obj;
        this.f1577p = obj2;
        this.f1575n = i8;
    }
}
