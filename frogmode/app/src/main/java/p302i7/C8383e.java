package p302i7;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
import p093K6.InterfaceC2723j;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.AbstractC7719z;
import p293h7.C7630C0;
import p293h7.C7691l;
import p293h7.InterfaceC7645K;
import p293h7.InterfaceC7660S;
import p293h7.RunnableC7650M0;
import p339m6.RunnableC10201z;
import p340m7.AbstractC10217o;
import p357o7.C10363e;

/* renamed from: i7.e */
/* loaded from: classes.dex */
public final class C8383e extends AbstractC7719z implements InterfaceC7645K {

    /* renamed from: o */
    public final Handler f36046o;

    /* renamed from: p */
    public final String f36047p;

    /* renamed from: q */
    public final boolean f36048q;

    /* renamed from: r */
    public final C8383e f36049r;

    public C8383e(Handler handler, String str, boolean z8) {
        this.f36046o = handler;
        this.f36047p = str;
        this.f36048q = z8;
        this.f36049r = z8 ? this : new C8383e(handler, str, true);
    }

    @Override // p293h7.InterfaceC7645K
    /* renamed from: J */
    public final void mo13256J(long j8, C7691l c7691l) {
        RunnableC10201z runnableC10201z = new RunnableC10201z(c7691l, 14, this);
        if (j8 > 4611686018427387903L) {
            j8 = 4611686018427387903L;
        }
        if (this.f36046o.postDelayed(runnableC10201z, j8)) {
            c7691l.m13312w(new C8382d(this, 0, runnableC10201z));
        } else {
            m14011U(c7691l.f31525q, runnableC10201z);
        }
    }

    @Override // p293h7.AbstractC7719z
    /* renamed from: Q */
    public final void mo3539Q(InterfaceC2723j interfaceC2723j, Runnable runnable) {
        if (this.f36046o.post(runnable)) {
            return;
        }
        m14011U(interfaceC2723j, runnable);
    }

    @Override // p293h7.AbstractC7719z
    /* renamed from: S */
    public final boolean mo7558S(InterfaceC2723j interfaceC2723j) {
        return (this.f36048q && AbstractC5444k.m9023c(Looper.myLooper(), this.f36046o.getLooper())) ? false : true;
    }

    /* renamed from: U */
    public final void m14011U(InterfaceC2723j interfaceC2723j, Runnable runnable) {
        AbstractC7635F.m13227h(interfaceC2723j, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        AbstractC7655P.f31476b.mo3539Q(interfaceC2723j, runnable);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C8383e)) {
            return false;
        }
        C8383e c8383e = (C8383e) obj;
        return c8383e.f36046o == this.f36046o && c8383e.f36048q == this.f36048q;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f36046o) ^ (this.f36048q ? 1231 : 1237);
    }

    @Override // p293h7.InterfaceC7645K
    /* renamed from: l */
    public final InterfaceC7660S mo13251l(long j8, final RunnableC7650M0 runnableC7650M0, InterfaceC2723j interfaceC2723j) {
        if (j8 > 4611686018427387903L) {
            j8 = 4611686018427387903L;
        }
        if (this.f36046o.postDelayed(runnableC7650M0, j8)) {
            return new InterfaceC7660S() { // from class: i7.c
                @Override // p293h7.InterfaceC7660S
                /* renamed from: a */
                public final void mo13207a() {
                    C8383e.this.f36046o.removeCallbacks(runnableC7650M0);
                }
            };
        }
        m14011U(interfaceC2723j, runnableC7650M0);
        return C7630C0.f31442m;
    }

    @Override // p293h7.AbstractC7719z
    public final String toString() {
        C8383e c8383e;
        String str;
        C10363e c10363e = AbstractC7655P.f31475a;
        C8383e c8383e2 = AbstractC10217o.f43607a;
        if (this == c8383e2) {
            str = "Dispatchers.Main";
        } else {
            try {
                c8383e = c8383e2.f36049r;
            } catch (UnsupportedOperationException unused) {
                c8383e = null;
            }
            str = this == c8383e ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String str2 = this.f36047p;
        if (str2 == null) {
            str2 = this.f36046o.toString();
        }
        return this.f36048q ? AbstractC5147m.m8442m(str2, ".immediate") : str2;
    }

    public C8383e(Handler handler) {
        this(handler, null, false);
    }
}
