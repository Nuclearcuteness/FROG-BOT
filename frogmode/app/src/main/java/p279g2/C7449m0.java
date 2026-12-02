package p279g2;

import java.util.ArrayList;
import p003A2.InterfaceC0038G;
import p055G2.RunnableC1218c;
import p172U1.C4662M;
import p212Y5.CallableC5778b;
import p254d2.C6822a;
import p301i6.AbstractC8318Q;
import p339m6.AbstractC10183h;
import p339m6.C10161A;
import p339m6.C10173M;
import p339m6.C10197v;
import p339m6.EnumC10198w;
import p339m6.RunnableC10201z;

/* renamed from: g2.m0 */
/* loaded from: classes3.dex */
public final class C7449m0 implements AutoCloseable {

    /* renamed from: m */
    public final C4662M f30675m;

    /* renamed from: n */
    public final InterfaceC0038G f30676n;

    /* renamed from: o */
    public final Object f30677o = new Object();

    /* renamed from: p */
    public final ArrayList f30678p = new ArrayList();

    /* renamed from: q */
    public C10173M f30679q;

    /* renamed from: r */
    public C7445k0 f30680r;

    /* renamed from: s */
    public boolean f30681s;

    public C7449m0(InterfaceC0038G interfaceC0038G, C4662M c4662m) {
        this.f30675m = c4662m;
        this.f30676n = interfaceC0038G;
    }

    /* renamed from: b */
    public static AbstractC10183h m12946b(InterfaceC0038G interfaceC0038G, C4662M c4662m) {
        C7449m0 c7449m0 = new C7449m0(interfaceC0038G, c4662m);
        try {
            AbstractC10183h m12947c = c7449m0.m12947c();
            c7449m0.close();
            return m12947c;
        } catch (Throwable th) {
            try {
                c7449m0.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* renamed from: c */
    public final AbstractC10183h m12947c() {
        synchronized (this.f30677o) {
            try {
                if (this.f30681s) {
                    IllegalStateException illegalStateException = new IllegalStateException("Retriever is released.");
                    C10161A c10161a = new C10161A();
                    c10161a.m16291o(illegalStateException);
                    return c10161a;
                }
                m12948e();
                C10173M c10173m = new C10173M();
                this.f30678p.add(c10173m);
                C10173M c10173m2 = this.f30679q;
                c10173m2.getClass();
                C6822a c6822a = new C6822a(c10173m);
                c10173m2.mo11832c(new RunnableC10201z(c10173m2, 0, c6822a), EnumC10198w.f43564m);
                return c10173m;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        synchronized (this.f30677o) {
            try {
                if (this.f30681s) {
                    return;
                }
                this.f30681s = true;
                new C10197v(AbstractC8318Q.m13921o(this.f30678p), new CallableC5778b(1, new RunnableC1218c(24, this)));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: e */
    public final void m12948e() {
        if (this.f30679q == null) {
            this.f30679q = new C10173M();
            C7445k0 c7445k0 = new C7445k0(this.f30676n, this.f30675m, new C7437g0(this), new C7437g0(this));
            this.f30680r = c7445k0;
            C7447l0 c7447l0 = C7445k0.f30661f;
            synchronized (c7447l0) {
                c7447l0.f30669a.addLast(c7445k0);
                c7447l0.m12943a();
            }
        }
    }
}
