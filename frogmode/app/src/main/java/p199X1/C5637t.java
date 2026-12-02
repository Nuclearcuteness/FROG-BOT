package p199X1;

import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import p021C3.RunnableC0450b;
import p129P.AbstractC3489c;
import p172U1.C4707q;
import p172U1.InterfaceC4680c0;

/* renamed from: X1.t */
/* loaded from: classes3.dex */
public final class C5637t {

    /* renamed from: a */
    public final C5612B f22511a;

    /* renamed from: b */
    public final C5614D f22512b;

    /* renamed from: c */
    public final InterfaceC5635r f22513c;

    /* renamed from: d */
    public final CopyOnWriteArraySet f22514d;

    /* renamed from: e */
    public final ArrayDeque f22515e;

    /* renamed from: f */
    public final ArrayDeque f22516f;

    /* renamed from: g */
    public final Object f22517g;

    /* renamed from: h */
    public boolean f22518h;

    /* renamed from: i */
    public final boolean f22519i;

    public C5637t(Looper looper, C5612B c5612b, InterfaceC5635r interfaceC5635r) {
        this(new CopyOnWriteArraySet(), looper, c5612b, interfaceC5635r, true);
    }

    /* renamed from: a */
    public final void m9382a(Object obj) {
        obj.getClass();
        synchronized (this.f22517g) {
            try {
                if (this.f22518h) {
                    return;
                }
                this.f22514d.add(new C5636s(obj));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: b */
    public final void m9383b() {
        m9388g();
        ArrayDeque arrayDeque = this.f22516f;
        if (arrayDeque.isEmpty()) {
            return;
        }
        C5614D c5614d = this.f22512b;
        if (!c5614d.f22438a.hasMessages(1)) {
            C5613C m9241a = c5614d.m9241a(1);
            c5614d.getClass();
            Message message = m9241a.f22436a;
            message.getClass();
            c5614d.f22438a.sendMessageAtFrontOfQueue(message);
            m9241a.m9238a();
        }
        ArrayDeque arrayDeque2 = this.f22515e;
        boolean isEmpty = arrayDeque2.isEmpty();
        arrayDeque2.addAll(arrayDeque);
        arrayDeque.clear();
        if (isEmpty) {
            while (!arrayDeque2.isEmpty()) {
                ((Runnable) arrayDeque2.peekFirst()).run();
                arrayDeque2.removeFirst();
            }
        }
    }

    /* renamed from: c */
    public final void m9384c(int i8, InterfaceC5634q interfaceC5634q) {
        m9388g();
        this.f22516f.add(new RunnableC0450b(new CopyOnWriteArraySet(this.f22514d), i8, interfaceC5634q, 2));
    }

    /* renamed from: d */
    public final void m9385d() {
        m9388g();
        synchronized (this.f22517g) {
            this.f22518h = true;
        }
        Iterator it = this.f22514d.iterator();
        while (it.hasNext()) {
            C5636s c5636s = (C5636s) it.next();
            InterfaceC5635r interfaceC5635r = this.f22513c;
            c5636s.f22510d = true;
            if (c5636s.f22509c) {
                c5636s.f22509c = false;
                interfaceC5635r.mo321l(c5636s.f22507a, c5636s.f22508b.m815d());
            }
        }
        this.f22514d.clear();
    }

    /* renamed from: e */
    public final void m9386e(InterfaceC4680c0 interfaceC4680c0) {
        m9388g();
        CopyOnWriteArraySet copyOnWriteArraySet = this.f22514d;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            C5636s c5636s = (C5636s) it.next();
            if (c5636s.f22507a.equals(interfaceC4680c0)) {
                c5636s.f22510d = true;
                if (c5636s.f22509c) {
                    c5636s.f22509c = false;
                    C4707q m815d = c5636s.f22508b.m815d();
                    this.f22513c.mo321l(c5636s.f22507a, m815d);
                }
                copyOnWriteArraySet.remove(c5636s);
            }
        }
    }

    /* renamed from: f */
    public final void m9387f(int i8, InterfaceC5634q interfaceC5634q) {
        m9384c(i8, interfaceC5634q);
        m9383b();
    }

    /* renamed from: g */
    public final void m9388g() {
        if (this.f22519i) {
            AbstractC3489c.m6426F(Thread.currentThread() == this.f22512b.f22438a.getLooper().getThread());
        }
    }

    public C5637t(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, C5612B c5612b, InterfaceC5635r interfaceC5635r, boolean z8) {
        this.f22511a = c5612b;
        this.f22514d = copyOnWriteArraySet;
        this.f22513c = interfaceC5635r;
        this.f22517g = new Object();
        this.f22515e = new ArrayDeque();
        this.f22516f = new ArrayDeque();
        this.f22512b = c5612b.m9237a(looper, new C5633p(0, this));
        this.f22519i = z8;
    }
}
