package p293h7;

import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p041E6.C0914m;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2723j;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p177U6.C4805a;
import p195W6.AbstractC5444k;
import p248c5.AbstractC6537b;
import p300i5.AbstractC7972S3;
import p340m7.AbstractC10203a;
import p340m7.C10210h;
import p357o7.AbstractC10370l;
import p357o7.AbstractRunnableC10367i;
import p357o7.C10368j;

/* renamed from: h7.N */
/* loaded from: classes.dex */
public abstract class AbstractC7651N extends AbstractRunnableC10367i {

    /* renamed from: o */
    public int f31470o;

    public AbstractC7651N(int i8) {
        super(0L, AbstractC10370l.f44254g);
        this.f31470o = i8;
    }

    /* renamed from: b */
    public abstract void mo13263b(Object obj, CancellationException cancellationException);

    /* renamed from: c */
    public abstract InterfaceC2717d mo13264c();

    /* renamed from: d */
    public Throwable mo13265d(Object obj) {
        C7707t c7707t = obj instanceof C7707t ? (C7707t) obj : null;
        if (c7707t != null) {
            return c7707t.f31547a;
        }
        return null;
    }

    /* renamed from: i */
    public final void m13267i(Throwable th, Throwable th2) {
        if (th == null && th2 == null) {
            return;
        }
        if (th != null && th2 != null) {
            AbstractC7972S3.m13597l(th, th2);
        }
        if (th == null) {
            th = th2;
        }
        AbstractC5444k.m9025e(th);
        AbstractC6537b.m11487F(mo13264c().mo620h(), new C4805a("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    /* renamed from: j */
    public abstract Object mo13268j();

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0043, code lost:
    
        r7 = (p293h7.InterfaceC7692l0) r7.mo3363z(p293h7.C7625A.f31439n);
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Object obj = C0900B.f3255a;
        C10368j c10368j = this.f44245n;
        try {
            InterfaceC2717d mo13264c = mo13264c();
            AbstractC5444k.m9026f(mo13264c, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");
            C10210h c10210h = (C10210h) mo13264c;
            AbstractC3097c abstractC3097c = c10210h.f43585q;
            Object obj2 = c10210h.f43587s;
            InterfaceC2723j mo620h = abstractC3097c.mo620h();
            Object m16311l = AbstractC10203a.m16311l(mo620h, obj2);
            C7656P0 m13215G = m16311l != AbstractC10203a.f43575e ? AbstractC7635F.m13215G(abstractC3097c, mo620h, m16311l) : null;
            try {
                InterfaceC2723j mo620h2 = abstractC3097c.mo620h();
                Object mo13268j = mo13268j();
                Throwable mo13265d = mo13265d(mo13268j);
                if (mo13265d == null) {
                    int i8 = this.f31470o;
                    boolean z8 = true;
                    if (i8 != 1 && i8 != 2) {
                        z8 = false;
                    }
                }
                InterfaceC7692l0 interfaceC7692l0 = null;
                if (interfaceC7692l0 != null && !interfaceC7692l0.mo13202b()) {
                    CancellationException mo13200B = interfaceC7692l0.mo13200B();
                    mo13263b(mo13268j, mo13200B);
                    abstractC3097c.mo623k(AbstractC4759u.m7903z(mo13200B));
                } else if (mo13265d != null) {
                    abstractC3097c.mo623k(AbstractC4759u.m7903z(mo13265d));
                } else {
                    abstractC3097c.mo623k(mo13266e(mo13268j));
                }
                if (m13215G == null || m13215G.m13269q0()) {
                    AbstractC10203a.m16305f(mo620h, m16311l);
                }
                try {
                    c10368j.getClass();
                } catch (Throwable th) {
                    obj = AbstractC4759u.m7903z(th);
                }
                m13267i(null, C0914m.m1988a(obj));
            } catch (Throwable th2) {
                if (m13215G == null || m13215G.m13269q0()) {
                    AbstractC10203a.m16305f(mo620h, m16311l);
                }
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                c10368j.getClass();
            } catch (Throwable th4) {
                obj = AbstractC4759u.m7903z(th4);
            }
            m13267i(th3, C0914m.m1988a(obj));
        }
    }

    /* renamed from: e */
    public Object mo13266e(Object obj) {
        return obj;
    }
}
