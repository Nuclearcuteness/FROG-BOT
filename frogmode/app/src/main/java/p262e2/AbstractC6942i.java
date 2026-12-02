package p262e2;

import java.util.ArrayDeque;
import p129P.AbstractC3489c;

/* renamed from: e2.i */
/* loaded from: classes3.dex */
public abstract class AbstractC6942i implements InterfaceC6936c {

    /* renamed from: a */
    public final C6941h f27794a;

    /* renamed from: e */
    public final C6939f[] f27798e;

    /* renamed from: f */
    public final AbstractC6940g[] f27799f;

    /* renamed from: g */
    public int f27800g;

    /* renamed from: h */
    public int f27801h;

    /* renamed from: i */
    public C6939f f27802i;

    /* renamed from: j */
    public AbstractC6937d f27803j;

    /* renamed from: k */
    public boolean f27804k;

    /* renamed from: l */
    public boolean f27805l;

    /* renamed from: b */
    public final Object f27795b = new Object();

    /* renamed from: m */
    public long f27806m = -9223372036854775807L;

    /* renamed from: c */
    public final ArrayDeque f27796c = new ArrayDeque();

    /* renamed from: d */
    public final ArrayDeque f27797d = new ArrayDeque();

    public AbstractC6942i(C6939f[] c6939fArr, AbstractC6940g[] abstractC6940gArr) {
        this.f27798e = c6939fArr;
        this.f27800g = c6939fArr.length;
        for (int i8 = 0; i8 < this.f27800g; i8++) {
            this.f27798e[i8] = mo1046g();
        }
        this.f27799f = abstractC6940gArr;
        this.f27801h = abstractC6940gArr.length;
        for (int i9 = 0; i9 < this.f27801h; i9++) {
            this.f27799f[i9] = mo1047h();
        }
        C6941h c6941h = new C6941h(this);
        this.f27794a = c6941h;
        c6941h.start();
    }

    @Override // p262e2.InterfaceC6936c
    /* renamed from: a */
    public final void mo12229a() {
        synchronized (this.f27795b) {
            this.f27805l = true;
            this.f27795b.notify();
        }
        try {
            this.f27794a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    @Override // p262e2.InterfaceC6936c
    /* renamed from: c */
    public final void mo12231c(long j8) {
        boolean z8;
        synchronized (this.f27795b) {
            try {
                if (this.f27800g != this.f27798e.length && !this.f27804k) {
                    z8 = false;
                    AbstractC3489c.m6426F(z8);
                    this.f27806m = j8;
                }
                z8 = true;
                AbstractC3489c.m6426F(z8);
                this.f27806m = j8;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p262e2.InterfaceC6936c
    /* renamed from: f */
    public final Object mo12233f() {
        C6939f c6939f;
        synchronized (this.f27795b) {
            try {
                AbstractC6937d abstractC6937d = this.f27803j;
                if (abstractC6937d != null) {
                    throw abstractC6937d;
                }
                AbstractC3489c.m6426F(this.f27802i == null);
                int i8 = this.f27800g;
                if (i8 == 0) {
                    c6939f = null;
                } else {
                    C6939f[] c6939fArr = this.f27798e;
                    int i9 = i8 - 1;
                    this.f27800g = i9;
                    c6939f = c6939fArr[i9];
                }
                this.f27802i = c6939f;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c6939f;
    }

    @Override // p262e2.InterfaceC6936c
    public final void flush() {
        synchronized (this.f27795b) {
            try {
                this.f27804k = true;
                C6939f c6939f = this.f27802i;
                if (c6939f != null) {
                    c6939f.mo12234f();
                    int i8 = this.f27800g;
                    this.f27800g = i8 + 1;
                    this.f27798e[i8] = c6939f;
                    this.f27802i = null;
                }
                while (!this.f27796c.isEmpty()) {
                    C6939f c6939f2 = (C6939f) this.f27796c.removeFirst();
                    c6939f2.mo12234f();
                    int i9 = this.f27800g;
                    this.f27800g = i9 + 1;
                    this.f27798e[i9] = c6939f2;
                }
                while (!this.f27797d.isEmpty()) {
                    ((AbstractC6940g) this.f27797d.removeFirst()).mo12239g();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: g */
    public abstract C6939f mo1046g();

    /* renamed from: h */
    public abstract AbstractC6940g mo1047h();

    /* renamed from: i */
    public abstract AbstractC6937d mo1048i(Throwable th);

    /* renamed from: j */
    public abstract AbstractC6937d mo1049j(C6939f c6939f, AbstractC6940g abstractC6940g, boolean z8);

    /* renamed from: k */
    public final boolean m12240k() {
        AbstractC6937d mo1048i;
        synchronized (this.f27795b) {
            while (!this.f27805l) {
                try {
                    if (!this.f27796c.isEmpty() && this.f27801h > 0) {
                        break;
                    }
                    this.f27795b.wait();
                } finally {
                }
            }
            if (this.f27805l) {
                return false;
            }
            C6939f c6939f = (C6939f) this.f27796c.removeFirst();
            AbstractC6940g[] abstractC6940gArr = this.f27799f;
            int i8 = this.f27801h - 1;
            this.f27801h = i8;
            AbstractC6940g abstractC6940g = abstractC6940gArr[i8];
            boolean z8 = this.f27804k;
            this.f27804k = false;
            if (c6939f.m9532d(4)) {
                abstractC6940g.m9531b(4);
            } else {
                abstractC6940g.f27791o = c6939f.f27788s;
                if (c6939f.m9532d(134217728)) {
                    abstractC6940g.m9531b(134217728);
                }
                if (!m12242m(c6939f.f27788s)) {
                    abstractC6940g.f27792p = true;
                }
                try {
                    mo1048i = mo1049j(c6939f, abstractC6940g, z8);
                } catch (OutOfMemoryError e3) {
                    mo1048i = mo1048i(e3);
                } catch (RuntimeException e8) {
                    mo1048i = mo1048i(e8);
                }
                if (mo1048i != null) {
                    synchronized (this.f27795b) {
                        this.f27803j = mo1048i;
                    }
                    return false;
                }
            }
            synchronized (this.f27795b) {
                try {
                    if (this.f27804k) {
                        abstractC6940g.mo12239g();
                    } else if (abstractC6940g.f27792p) {
                        abstractC6940g.mo12239g();
                    } else {
                        this.f27797d.addLast(abstractC6940g);
                    }
                    c6939f.mo12234f();
                    int i9 = this.f27800g;
                    this.f27800g = i9 + 1;
                    this.f27798e[i9] = c6939f;
                } finally {
                }
            }
            return true;
        }
    }

    @Override // p262e2.InterfaceC6936c
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public final AbstractC6940g mo12232e() {
        synchronized (this.f27795b) {
            try {
                AbstractC6937d abstractC6937d = this.f27803j;
                if (abstractC6937d != null) {
                    throw abstractC6937d;
                }
                if (this.f27797d.isEmpty()) {
                    return null;
                }
                return (AbstractC6940g) this.f27797d.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: m */
    public final boolean m12242m(long j8) {
        boolean z8;
        synchronized (this.f27795b) {
            long j9 = this.f27806m;
            z8 = j9 == -9223372036854775807L || j8 >= j9;
        }
        return z8;
    }

    @Override // p262e2.InterfaceC6936c
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public final void mo12230b(C6939f c6939f) {
        synchronized (this.f27795b) {
            try {
                AbstractC6937d abstractC6937d = this.f27803j;
                if (abstractC6937d != null) {
                    throw abstractC6937d;
                }
                AbstractC3489c.m6489z(c6939f == this.f27802i);
                this.f27796c.addLast(c6939f);
                if (!this.f27796c.isEmpty() && this.f27801h > 0) {
                    this.f27795b.notify();
                }
                this.f27802i = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: o */
    public final void m12244o(AbstractC6940g abstractC6940g) {
        synchronized (this.f27795b) {
            abstractC6940g.mo12238f();
            int i8 = this.f27801h;
            this.f27801h = i8 + 1;
            this.f27799f[i8] = abstractC6940g;
            if (!this.f27796c.isEmpty() && this.f27801h > 0) {
                this.f27795b.notify();
            }
        }
    }
}
