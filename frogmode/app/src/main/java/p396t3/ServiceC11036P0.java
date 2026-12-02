package p396t3;

import p003A2.C0064d0;
import p339m6.RunnableC10201z;
import p403u3.AbstractServiceC11307z;
import p403u3.C11271Q;
import p403u3.C11277X;

/* renamed from: t3.P0 */
/* loaded from: classes3.dex */
public final class ServiceC11036P0 extends AbstractServiceC11307z {

    /* renamed from: v */
    public final C11277X f46914v;

    /* renamed from: w */
    public final C11008B0 f46915w;

    /* renamed from: x */
    public final C0064d0 f46916x;

    public ServiceC11036P0(C11008B0 c11008b0) {
        this.f46914v = C11277X.m18523a(c11008b0.f46793f);
        this.f46915w = c11008b0;
        this.f46916x = new C0064d0(c11008b0);
    }

    /* renamed from: a */
    public final void m18039a(C11271Q c11271q) {
        attachBaseContext(this.f46915w.f46793f);
        onCreate();
        if (c11271q == null) {
            throw new IllegalArgumentException("Session token may not be null");
        }
        if (this.f48026t != null) {
            throw new IllegalStateException("The session token has already been set");
        }
        this.f48026t = c11271q;
        C0064d0 c0064d0 = this.f48019m;
        c0064d0.getClass();
        AbstractServiceC11307z abstractServiceC11307z = (AbstractServiceC11307z) c0064d0.f166q;
        abstractServiceC11307z.f48025s.m10014c(new RunnableC10201z((Object) c0064d0, false, (Object) c11271q, 21));
    }
}
