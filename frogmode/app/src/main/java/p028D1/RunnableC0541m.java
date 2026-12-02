package p028D1;

import java.util.ArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import p129P.AbstractC3487a;
import p166T3.C4491G;
import p166T3.C4521v;
import p174U3.AbstractC4759u;
import p174U3.C4737J;
import p174U3.C4743e;
import p174U3.C4749k;
import p174U3.InterfaceC4740b;
import p213Y6.AbstractC5779a;
import p247c4.C6494c;
import p247c4.C6503l;
import p287h1.C7537k;

/* renamed from: D1.m */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0541m implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f1907m;

    /* renamed from: n */
    public final /* synthetic */ Object f1908n;

    /* renamed from: o */
    public final /* synthetic */ Object f1909o;

    /* renamed from: p */
    public final /* synthetic */ Object f1910p;

    public /* synthetic */ RunnableC0541m(Object obj, Object obj2, Object obj3, int i8) {
        this.f1907m = i8;
        this.f1908n = obj;
        this.f1909o = obj2;
        this.f1910p = obj3;
    }

    /* renamed from: a */
    private final void m1354a() {
        boolean z8;
        C4743e c4743e = (C4743e) this.f1908n;
        C7537k c7537k = (C7537k) this.f1909o;
        C4737J c4737j = (C4737J) this.f1910p;
        c4743e.getClass();
        try {
            z8 = ((Boolean) c7537k.f31026n.get()).booleanValue();
        } catch (InterruptedException | ExecutionException unused) {
            z8 = true;
        }
        synchronized (c4743e.f18780k) {
            try {
                C6503l m6309N = AbstractC3487a.m6309N(c4737j.f18740a);
                String str = m6309N.f26241a;
                if (c4743e.m7836d(str) == c4737j) {
                    c4743e.m7834b(str);
                }
                C4521v.m7575e().m7577a(C4743e.f18769l, C4743e.class.getSimpleName() + " " + str + " executed; reschedule = " + z8);
                ArrayList arrayList = c4743e.f18779j;
                int size = arrayList.size();
                int i8 = 0;
                while (i8 < size) {
                    Object obj = arrayList.get(i8);
                    i8++;
                    ((InterfaceC4740b) obj).mo7831c(m6309N, z8);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1907m) {
            case 0:
                C0543o c0543o = (C0543o) this.f1908n;
                AbstractC5779a abstractC5779a = (AbstractC5779a) this.f1909o;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.f1910p;
                c0543o.getClass();
                try {
                    C0552x m7901x = AbstractC4759u.m7901x(c0543o.f1913a);
                    if (m7901x == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    C0551w c0551w = (C0551w) m7901x.f1936a;
                    synchronized (c0551w.f1930d) {
                        c0551w.f1932f = threadPoolExecutor;
                    }
                    m7901x.f1936a.mo1334a(new C0542n(abstractC5779a, threadPoolExecutor));
                    return;
                } catch (Throwable th) {
                    abstractC5779a.mo1330G(th);
                    threadPoolExecutor.shutdown();
                    return;
                }
            case 1:
                m1354a();
                return;
            default:
                ((C4743e) ((C6494c) this.f1908n).f26220m).m7839h((C4749k) this.f1909o, (C4491G) this.f1910p);
                return;
        }
    }
}
