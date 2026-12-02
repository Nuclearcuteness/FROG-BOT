package p174U3;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import p004A3.C0113E;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p166T3.AbstractC4520u;
import p166T3.C4521v;
import p166T3.EnumC4510k;
import p195W6.AbstractC5444k;
import p293h7.C7691l;
import p339m6.InterfaceFutureC10167G;

/* renamed from: U3.K */
/* loaded from: classes.dex */
public abstract class AbstractC4738K {

    /* renamed from: a */
    public static final String f18753a;

    static {
        String m7576g = C4521v.m7576g("WorkerWrapper");
        AbstractC5444k.m9027g(m7576g, "tagWithPrefix(\"WorkerWrapper\")");
        f18753a = m7576g;
    }

    /* renamed from: a */
    public static final Object m7829a(InterfaceFutureC10167G interfaceFutureC10167G, AbstractC4520u abstractC4520u, AbstractC3103i abstractC3103i) {
        try {
            if (interfaceFutureC10167G.isDone()) {
                return m7830b(interfaceFutureC10167G);
            }
            C7691l c7691l = new C7691l(1, AbstractC4759u.m7870L(abstractC3103i));
            c7691l.m13310u();
            interfaceFutureC10167G.mo11832c(new RunnableC4750l(interfaceFutureC10167G, c7691l, 0), EnumC4510k.f17455m);
            c7691l.m13312w(new C0113E(abstractC4520u, 11, interfaceFutureC10167G));
            Object m13309t = c7691l.m13309t();
            EnumC2975a enumC2975a = EnumC2975a.f10724m;
            return m13309t;
        } catch (ExecutionException e3) {
            Throwable cause = e3.getCause();
            AbstractC5444k.m9025e(cause);
            throw cause;
        }
    }

    /* renamed from: b */
    public static final Object m7830b(Future future) {
        Object obj;
        boolean z8 = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z8 = true;
            } catch (Throwable th) {
                if (z8) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z8) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }
}
