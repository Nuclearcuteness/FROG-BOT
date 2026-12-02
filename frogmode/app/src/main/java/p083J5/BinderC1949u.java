package p083J5;

import java.util.concurrent.atomic.AtomicReference;
import p040E5.C0876d;
import p040E5.RunnableC0870F;
import p134P5.HandlerC3557t;
import p220Z5.HandlerC5847e;
import p339m6.RunnableC10201z;

/* renamed from: J5.u */
/* loaded from: classes3.dex */
public final class BinderC1949u extends AbstractBinderC1935g {

    /* renamed from: f */
    public final AtomicReference f7026f;

    /* renamed from: g */
    public final HandlerC5847e f7027g;

    public BinderC1949u(C1950v c1950v) {
        this.f7026f = new AtomicReference(c1950v);
        this.f7027g = new HandlerC5847e(c1950v.f26727p, 3);
    }

    @Override // p083J5.InterfaceC1936h
    /* renamed from: A1 */
    public final void mo1938A1(String str, byte[] bArr) {
        if (((C1950v) this.f7026f.get()) == null) {
            return;
        }
        C1950v.f7028e0.m3977b("IGNORING: Receive (type=binary, ns=%s) <%d bytes>", str, Integer.valueOf(bArr.length));
    }

    @Override // p083J5.InterfaceC1936h
    /* renamed from: E1 */
    public final void mo1939E1(long j8) {
        C1950v c1950v = (C1950v) this.f7026f.get();
        if (c1950v == null) {
            return;
        }
        C1950v.m4022o(c1950v, j8);
    }

    @Override // p083J5.InterfaceC1936h
    /* renamed from: F0 */
    public final void mo1940F0(C1932d c1932d) {
        C1950v c1950v = (C1950v) this.f7026f.get();
        if (c1950v == null) {
            return;
        }
        C1950v.f7028e0.m3977b("onDeviceStatusChanged", new Object[0]);
        this.f7027g.post(new RunnableC10201z(c1950v, 3, c1932d));
    }

    @Override // p083J5.InterfaceC1936h
    /* renamed from: d1 */
    public final void mo1943d1(int i8) {
        C1950v c1950v = null;
        C1950v c1950v2 = (C1950v) this.f7026f.getAndSet(null);
        if (c1950v2 != null) {
            c1950v2.f7044Y = -1;
            c1950v2.f7045Z = -1;
            c1950v2.f7031L = null;
            c1950v2.f7038S = null;
            c1950v2.f7042W = 0.0d;
            c1950v2.m4029q();
            c1950v2.f7039T = false;
            c1950v2.f7043X = null;
            c1950v = c1950v2;
        }
        if (c1950v == null) {
            return;
        }
        C1950v.f7028e0.m3977b("ICastDeviceControllerListener.onDisconnected: %d", Integer.valueOf(i8));
        if (i8 != 0) {
            int i9 = c1950v.f26722I.get();
            HandlerC3557t handlerC3557t = c1950v.f26729r;
            handlerC3557t.sendMessage(handlerC3557t.obtainMessage(6, i9, 2));
        }
    }

    @Override // p083J5.InterfaceC1936h
    /* renamed from: g */
    public final void mo1944g(int i8) {
        if (((C1950v) this.f7026f.get()) == null) {
            return;
        }
        synchronized (C1950v.f7030g0) {
        }
    }

    @Override // p083J5.InterfaceC1936h
    /* renamed from: j1 */
    public final void mo1945j1(String str, String str2) {
        int i8 = 1;
        C1950v c1950v = (C1950v) this.f7026f.get();
        if (c1950v == null) {
            return;
        }
        C1950v.f7028e0.m3977b("Receive (type=text, ns=%s) %s", str, str2);
        this.f7027g.post(new RunnableC0870F(c1950v, str, str2, i8));
    }

    @Override // p083J5.InterfaceC1936h
    /* renamed from: k1 */
    public final void mo1946k1() {
        C1950v.f7028e0.m3977b("Deprecated callback: \"onStatusreceived\"", new Object[0]);
    }

    @Override // p083J5.InterfaceC1936h
    /* renamed from: m0 */
    public final void mo1947m0(C1931c c1931c) {
        C1950v c1950v = (C1950v) this.f7026f.get();
        if (c1950v == null) {
            return;
        }
        C1950v.f7028e0.m3977b("onApplicationStatusChanged", new Object[0]);
        this.f7027g.post(new RunnableC10201z(c1950v, 4, c1931c));
    }

    @Override // p083J5.InterfaceC1936h
    /* renamed from: r */
    public final void mo1948r(int i8) {
        if (((C1950v) this.f7026f.get()) == null) {
            return;
        }
        synchronized (C1950v.f7030g0) {
        }
    }

    @Override // p083J5.InterfaceC1936h
    /* renamed from: t */
    public final void mo1949t(C0876d c0876d, String str, String str2, boolean z8) {
        C1950v c1950v = (C1950v) this.f7026f.get();
        if (c1950v == null) {
            return;
        }
        c1950v.f7031L = c0876d;
        c1950v.f7046a0 = c0876d.f3127m;
        c1950v.f7047b0 = str2;
        c1950v.f7038S = str;
        synchronized (C1950v.f7029f0) {
        }
    }

    @Override // p083J5.InterfaceC1936h
    /* renamed from: u1 */
    public final void mo1950u1(int i8, long j8) {
        C1950v c1950v = (C1950v) this.f7026f.get();
        if (c1950v == null) {
            return;
        }
        C1950v.m4022o(c1950v, j8);
    }

    @Override // p083J5.InterfaceC1936h
    /* renamed from: v1 */
    public final void mo1951v1(int i8) {
        if (((C1950v) this.f7026f.get()) == null) {
            return;
        }
        synchronized (C1950v.f7029f0) {
        }
    }

    @Override // p083J5.InterfaceC1936h
    /* renamed from: y */
    public final void mo1952y(int i8) {
        C1950v c1950v = (C1950v) this.f7026f.get();
        if (c1950v == null) {
            return;
        }
        c1950v.f7046a0 = null;
        c1950v.f7047b0 = null;
        synchronized (C1950v.f7030g0) {
        }
        if (c1950v.f7033N != null) {
            this.f7027g.post(new RunnableC1948t(c1950v, i8, 0));
        }
    }

    @Override // p083J5.InterfaceC1936h
    /* renamed from: N */
    public final void mo1941N(int i8) {
    }

    @Override // p083J5.InterfaceC1936h
    /* renamed from: V0 */
    public final void mo1942V0(int i8) {
    }
}
