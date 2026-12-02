package p174U3;

import java.util.concurrent.ExecutionException;
import p047F3.ExecutorC1083v;
import p093K6.C2724k;
import p166T3.C4521v;
import p183V3.C4895a;
import p195W6.AbstractC5444k;
import p247c4.C6510s;
import p248c5.AbstractC6537b;
import p293h7.AbstractC7719z;
import p293h7.C7691l;
import p339m6.InterfaceFutureC10167G;
import p340m7.C10211i;

/* renamed from: U3.l */
/* loaded from: classes.dex */
public final class RunnableC4750l implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f18793m;

    /* renamed from: n */
    public Object f18794n;

    /* renamed from: o */
    public final Object f18795o;

    public /* synthetic */ RunnableC4750l(Object obj, int i8, Object obj2) {
        this.f18793m = i8;
        this.f18795o = obj;
        this.f18794n = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i8 = 0;
        switch (this.f18793m) {
            case 0:
                InterfaceFutureC10167G interfaceFutureC10167G = (InterfaceFutureC10167G) this.f18794n;
                boolean isCancelled = interfaceFutureC10167G.isCancelled();
                C7691l c7691l = (C7691l) this.f18795o;
                if (isCancelled) {
                    c7691l.mo13292o(null);
                    return;
                }
                try {
                    c7691l.mo623k(AbstractC4738K.m7830b(interfaceFutureC10167G));
                    return;
                } catch (ExecutionException e3) {
                    Throwable cause = e3.getCause();
                    AbstractC5444k.m9025e(cause);
                    c7691l.mo623k(AbstractC4759u.m7903z(cause));
                    return;
                }
            case 1:
                C4521v m7575e = C4521v.m7575e();
                String str = C4895a.f19581e;
                StringBuilder sb = new StringBuilder("Scheduling work ");
                C6510s c6510s = (C6510s) this.f18794n;
                sb.append(c6510s.f26274a);
                m7575e.m7577a(str, sb.toString());
                ((C4895a) this.f18795o).f19582a.mo7842d(c6510s);
                return;
            case 2:
                try {
                    ((Runnable) this.f18795o).run();
                    synchronized (((ExecutorC1083v) this.f18794n).f3837p) {
                        ((ExecutorC1083v) this.f18794n).m2176c();
                    }
                    return;
                } catch (Throwable th) {
                    synchronized (((ExecutorC1083v) this.f18794n).f3837p) {
                        ((ExecutorC1083v) this.f18794n).m2176c();
                        throw th;
                    }
                }
        }
        while (true) {
            try {
                ((Runnable) this.f18794n).run();
            } catch (Throwable th2) {
                AbstractC6537b.m11487F(C2724k.f9706m, th2);
            }
            C10211i c10211i = (C10211i) this.f18795o;
            Runnable m16317U = c10211i.m16317U();
            if (m16317U == null) {
                return;
            }
            this.f18794n = m16317U;
            i8++;
            if (i8 >= 16) {
                AbstractC7719z abstractC7719z = c10211i.f43589o;
                if (abstractC7719z.mo7558S(c10211i)) {
                    abstractC7719z.mo3539Q(c10211i, this);
                    return;
                }
            }
        }
    }

    public /* synthetic */ RunnableC4750l(Object obj, Runnable runnable, int i8) {
        this.f18793m = i8;
        this.f18794n = obj;
        this.f18795o = runnable;
    }
}
