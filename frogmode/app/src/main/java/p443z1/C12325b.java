package p443z1;

import java.net.Socket;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import p016B7.AbstractC0387c;
import p034D7.C0643d;
import p041E6.C0907f;
import p042E7.C0940m;
import p042E7.C0941n;
import p195W6.AbstractC5444k;
import p322k7.AbstractC9502Z;
import p322k7.C9528m0;

/* renamed from: z1.b */
/* loaded from: classes.dex */
public final class C12325b {

    /* renamed from: a */
    public final Object f52079a;

    public C12325b(int i8) {
        switch (i8) {
            case 1:
                this.f52079a = AbstractC9502Z.m15748b(C12336g0.f52103b);
                break;
            case 2:
                AbstractC5444k.m9028h(TimeUnit.MINUTES, "timeUnit");
                this.f52079a = new C0941n(C0643d.f2275h);
                break;
            default:
                this.f52079a = new AtomicInteger(0);
                break;
        }
    }

    /* renamed from: a */
    public void m19564a() {
        Socket socket;
        C0941n c0941n = (C0941n) this.f52079a;
        Iterator it = c0941n.f3371d.iterator();
        AbstractC5444k.m9027g(it, "connections.iterator()");
        while (it.hasNext()) {
            C0940m c0940m = (C0940m) it.next();
            AbstractC5444k.m9027g(c0940m, "connection");
            synchronized (c0940m) {
                if (c0940m.f3366p.isEmpty()) {
                    it.remove();
                    c0940m.f3360j = true;
                    socket = c0940m.f3354d;
                    AbstractC5444k.m9025e(socket);
                } else {
                    socket = null;
                }
            }
            if (socket != null) {
                AbstractC0387c.m935e(socket);
            }
        }
        if (c0941n.f3371d.isEmpty()) {
            c0941n.f3369b.m1497a();
        }
    }

    /* renamed from: b */
    public AbstractC12334f0 m19565b() {
        return (AbstractC12334f0) ((C9528m0) this.f52079a).getValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0027, code lost:
    
        if (r6.f52098a > r2.f52098a) goto L13;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m19566c(AbstractC12334f0 abstractC12334f0) {
        C9528m0 c9528m0;
        Object value;
        AbstractC12334f0 abstractC12334f02;
        AbstractC5444k.m9028h(abstractC12334f0, "newState");
        do {
            c9528m0 = (C9528m0) this.f52079a;
            value = c9528m0.getValue();
            abstractC12334f02 = (AbstractC12334f0) value;
            if (!(abstractC12334f02 instanceof C12321Y ? true : AbstractC5444k.m9023c(abstractC12334f02, C12336g0.f52103b))) {
                if (!(abstractC12334f02 instanceof C12331e)) {
                    if (!(abstractC12334f02 instanceof C12319W)) {
                        throw new C0907f();
                    }
                }
            }
            abstractC12334f02 = abstractC12334f0;
        } while (!c9528m0.m15771h(value, abstractC12334f02));
    }
}
