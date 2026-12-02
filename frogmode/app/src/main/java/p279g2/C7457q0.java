package p279g2;

import android.os.Looper;
import p129P.AbstractC3489c;
import p172U1.AbstractC4706p0;
import p199X1.AbstractC5622e;

/* renamed from: g2.q0 */
/* loaded from: classes3.dex */
public final class C7457q0 {

    /* renamed from: a */
    public final InterfaceC7455p0 f30738a;

    /* renamed from: b */
    public final InterfaceC7453o0 f30739b;

    /* renamed from: c */
    public int f30740c;

    /* renamed from: d */
    public Object f30741d;

    /* renamed from: e */
    public final Looper f30742e;

    /* renamed from: f */
    public boolean f30743f;

    public C7457q0(InterfaceC7453o0 interfaceC7453o0, InterfaceC7455p0 interfaceC7455p0, AbstractC4706p0 abstractC4706p0, int i8, Looper looper) {
        this.f30739b = interfaceC7453o0;
        this.f30738a = interfaceC7455p0;
        this.f30742e = looper;
    }

    /* renamed from: a */
    public final synchronized void m12970a(boolean z8) {
        notifyAll();
    }

    /* renamed from: b */
    public final void m12971b() {
        AbstractC3489c.m6426F(!this.f30743f);
        this.f30743f = true;
        C7410L c7410l = (C7410L) this.f30739b;
        if (!c7410l.f30439U && c7410l.f30471v.getThread().isAlive()) {
            c7410l.f30469t.m9243c(14, this).m9239b();
        } else {
            AbstractC5622e.m9364k("ExoPlayerImplInternal", "Ignoring messages sent after release.");
            m12970a(false);
        }
    }
}
