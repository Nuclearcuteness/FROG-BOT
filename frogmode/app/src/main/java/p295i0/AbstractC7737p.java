package p295i0;

import p062H0.AbstractC1382g;
import p062H0.AbstractC1383g0;
import p062H0.C1389j0;
import p062H0.InterfaceC1396n;
import p070I0.C1660z;
import p188W.C5110T;
import p213Y6.AbstractC5779a;
import p293h7.AbstractC7635F;
import p293h7.C7625A;
import p293h7.C7698o0;
import p293h7.InterfaceC7631D;
import p293h7.InterfaceC7692l0;
import p340m7.C10207e;
import p415w.C11640J;

/* renamed from: i0.p */
/* loaded from: classes.dex */
public abstract class AbstractC7737p implements InterfaceC1396n {

    /* renamed from: n */
    public C10207e f31626n;

    /* renamed from: o */
    public int f31627o;

    /* renamed from: q */
    public AbstractC7737p f31629q;

    /* renamed from: r */
    public AbstractC7737p f31630r;

    /* renamed from: s */
    public C1389j0 f31631s;

    /* renamed from: t */
    public AbstractC1383g0 f31632t;

    /* renamed from: u */
    public boolean f31633u;

    /* renamed from: v */
    public boolean f31634v;

    /* renamed from: w */
    public boolean f31635w;

    /* renamed from: x */
    public boolean f31636x;

    /* renamed from: y */
    public boolean f31637y;

    /* renamed from: m */
    public AbstractC7737p f31625m = this;

    /* renamed from: p */
    public int f31628p = -1;

    /* renamed from: m0 */
    public final InterfaceC7631D m13357m0() {
        C10207e c10207e = this.f31626n;
        if (c10207e != null) {
            return c10207e;
        }
        C10207e m13221b = AbstractC7635F.m13221b(((C1660z) AbstractC1382g.m3017r(this)).getCoroutineContext().mo3362t(new C7698o0((InterfaceC7692l0) ((C1660z) AbstractC1382g.m3017r(this)).getCoroutineContext().mo3363z(C7625A.f31439n))));
        this.f31626n = m13221b;
        return m13221b;
    }

    /* renamed from: n0 */
    public boolean mo881n0() {
        return !(this instanceof C11640J);
    }

    /* renamed from: o0 */
    public void mo3086o0() {
        if (this.f31637y) {
            AbstractC5779a.m9577U("node attached multiple times");
            throw null;
        }
        if (this.f31632t == null) {
            AbstractC5779a.m9577U("attach invoked on a node without a coordinator");
            throw null;
        }
        this.f31637y = true;
        this.f31635w = true;
    }

    /* renamed from: p0 */
    public void mo3087p0() {
        if (!this.f31637y) {
            AbstractC5779a.m9577U("Cannot detach a node that is not attached");
            throw null;
        }
        if (this.f31635w) {
            AbstractC5779a.m9577U("Must run runAttachLifecycle() before markAsDetached()");
            throw null;
        }
        if (this.f31636x) {
            AbstractC5779a.m9577U("Must run runDetachLifecycle() before markAsDetached()");
            throw null;
        }
        this.f31637y = false;
        C10207e c10207e = this.f31626n;
        if (c10207e != null) {
            AbstractC7635F.m13228i(c10207e, new C5110T("The Modifier.Node was detached", 1));
            this.f31626n = null;
        }
    }

    /* renamed from: t0 */
    public void mo3088t0() {
        if (this.f31637y) {
            mo891s0();
        } else {
            AbstractC5779a.m9577U("reset() called on an unattached node");
            throw null;
        }
    }

    /* renamed from: u0 */
    public void mo3089u0() {
        if (!this.f31637y) {
            AbstractC5779a.m9577U("Must run markAsAttached() prior to runAttachLifecycle");
            throw null;
        }
        if (!this.f31635w) {
            AbstractC5779a.m9577U("Must run runAttachLifecycle() only once after markAsAttached()");
            throw null;
        }
        this.f31635w = false;
        mo20q0();
        this.f31636x = true;
    }

    /* renamed from: v0 */
    public void mo3090v0() {
        if (!this.f31637y) {
            AbstractC5779a.m9577U("node detached multiple times");
            throw null;
        }
        if (this.f31632t == null) {
            AbstractC5779a.m9577U("detach invoked on a node without a coordinator");
            throw null;
        }
        if (!this.f31636x) {
            AbstractC5779a.m9577U("Must run runDetachLifecycle() once after runAttachLifecycle() and before markAsDetached()");
            throw null;
        }
        this.f31636x = false;
        mo21r0();
    }

    /* renamed from: w0 */
    public void mo3091w0(AbstractC7737p abstractC7737p) {
        this.f31625m = abstractC7737p;
    }

    /* renamed from: x0 */
    public void mo3092x0(AbstractC1383g0 abstractC1383g0) {
        this.f31632t = abstractC1383g0;
    }

    /* renamed from: q0 */
    public void mo20q0() {
    }

    /* renamed from: r0 */
    public void mo21r0() {
    }

    /* renamed from: s0 */
    public void mo891s0() {
    }
}
