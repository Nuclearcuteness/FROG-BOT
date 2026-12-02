package p026D;

import p035E.C0666X;
import p041E6.C0899A;
import p112N.C3113J;
import p134P5.AbstractC3556s;
import p172U1.C4723y;
import p188W.AbstractC5157r;
import p188W.C5130d0;
import p283g6.AbstractC7517e;
import p283g6.C7518f;
import p283g6.InterfaceC7513a;
import p283g6.InterfaceC7515c;

/* renamed from: D.A */
/* loaded from: classes3.dex */
public final class C0478A {

    /* renamed from: a */
    public Object f1698a;

    /* renamed from: b */
    public boolean f1699b;

    /* renamed from: c */
    public final Object f1700c;

    /* renamed from: d */
    public Object f1701d;

    /* renamed from: e */
    public Object f1702e;

    public C0478A() {
        this.f1698a = new Object();
        this.f1700c = new C3113J(1);
    }

    /* renamed from: a */
    public void m1209a(InterfaceC7513a interfaceC7513a) {
        ((C3113J) this.f1700c).m5488e(new C7518f(AbstractC7517e.f30984a, interfaceC7513a));
        m1217i();
    }

    /* renamed from: b */
    public void m1210b(InterfaceC7515c interfaceC7515c) {
        ((C3113J) this.f1700c).m5488e(new C7518f(AbstractC7517e.f30984a, interfaceC7515c));
        m1217i();
    }

    /* renamed from: c */
    public Exception m1211c() {
        Exception exc;
        synchronized (this.f1698a) {
            exc = (Exception) this.f1702e;
        }
        return exc;
    }

    /* renamed from: d */
    public Object m1212d() {
        Object obj;
        synchronized (this.f1698a) {
            try {
                AbstractC3556s.m6546g("Task is not yet complete", this.f1699b);
                Exception exc = (Exception) this.f1702e;
                if (exc != null) {
                    throw new C0899A(exc);
                }
                obj = this.f1701d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    /* renamed from: e */
    public boolean m1213e() {
        boolean z8;
        synchronized (this.f1698a) {
            z8 = false;
            if (this.f1699b && ((Exception) this.f1702e) == null) {
                z8 = true;
            }
        }
        return z8;
    }

    /* renamed from: f */
    public void m1214f(int i8, int i9) {
        if (i8 >= 0.0f) {
            ((C5130d0) this.f1700c).m8390g(i8);
            ((C0666X) this.f1702e).m1536a(i8);
            ((C5130d0) this.f1701d).m8390g(i9);
        } else {
            throw new IllegalArgumentException(("Index should be non-negative (" + i8 + ')').toString());
        }
    }

    /* renamed from: g */
    public void m1215g(Exception exc) {
        synchronized (this.f1698a) {
            m1216h();
            this.f1699b = true;
            this.f1702e = exc;
        }
        ((C3113J) this.f1700c).m5489f(this);
    }

    /* renamed from: h */
    public void m1216h() {
        boolean z8;
        if (this.f1699b) {
            int i8 = C4723y.f18709m;
            synchronized (this.f1698a) {
                z8 = this.f1699b;
            }
            if (!z8) {
                throw new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
            }
            Exception m1211c = m1211c();
        }
    }

    /* renamed from: i */
    public void m1217i() {
        synchronized (this.f1698a) {
            try {
                if (this.f1699b) {
                    ((C3113J) this.f1700c).m5489f(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public C0478A(int i8, int i9) {
        this.f1700c = AbstractC5157r.m8562Q(i8);
        this.f1701d = AbstractC5157r.m8562Q(i9);
        this.f1702e = new C0666X(i8, 90, 200);
    }
}
