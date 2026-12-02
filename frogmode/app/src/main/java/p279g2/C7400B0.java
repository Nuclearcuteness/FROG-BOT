package p279g2;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import p037E2.RunnableC0732n;
import p172U1.C4673Y;
import p199X1.AbstractC5617G;
import p199X1.C5612B;

/* renamed from: g2.B0 */
/* loaded from: classes3.dex */
public final class C7400B0 implements InterfaceC7416S {

    /* renamed from: m */
    public long f30322m;

    /* renamed from: n */
    public long f30323n;

    /* renamed from: o */
    public boolean f30324o;

    /* renamed from: p */
    public final Object f30325p;

    /* renamed from: q */
    public Object f30326q;

    public C7400B0(RunnableC0732n runnableC0732n) {
        this.f30325p = new Handler(Looper.getMainLooper());
        this.f30326q = runnableC0732n;
    }

    @Override // p279g2.InterfaceC7416S
    /* renamed from: P */
    public long mo1742P() {
        long j8 = this.f30322m;
        if (!this.f30324o) {
            return j8;
        }
        ((C5612B) this.f30325p).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.f30323n;
        return ((C4673Y) this.f30326q).f18258a == 1.0f ? AbstractC5617G.m9277V(elapsedRealtime) + j8 : (elapsedRealtime * r4.f18260c) + j8;
    }

    /* renamed from: a */
    public void m12777a(long j8) {
        this.f30322m = j8;
        if (this.f30324o) {
            ((C5612B) this.f30325p).getClass();
            this.f30323n = SystemClock.elapsedRealtime();
        }
    }

    /* renamed from: b */
    public void m12778b() {
        if (this.f30324o) {
            return;
        }
        ((C5612B) this.f30325p).getClass();
        this.f30323n = SystemClock.elapsedRealtime();
        this.f30324o = true;
    }

    @Override // p279g2.InterfaceC7416S
    /* renamed from: g */
    public void mo1756g(C4673Y c4673y) {
        if (this.f30324o) {
            m12777a(mo1742P());
        }
        this.f30326q = c4673y;
    }

    @Override // p279g2.InterfaceC7416S
    /* renamed from: k */
    public C4673Y mo1758k() {
        return (C4673Y) this.f30326q;
    }

    @Override // p279g2.InterfaceC7416S
    /* renamed from: p */
    public /* synthetic */ boolean mo1761p() {
        return false;
    }

    public C7400B0(C5612B c5612b) {
        this.f30325p = c5612b;
        this.f30326q = C4673Y.f18255d;
    }
}
