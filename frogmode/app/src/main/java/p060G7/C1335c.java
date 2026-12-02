package p060G7;

import p136P7.C3567C;
import p136P7.C3577M;
import p136P7.C3588j;
import p136P7.C3597s;
import p136P7.InterfaceC3573I;
import p195W6.AbstractC5444k;

/* renamed from: G7.c */
/* loaded from: classes3.dex */
public final class C1335c implements InterfaceC3573I, AutoCloseable {

    /* renamed from: m */
    public final C3597s f4604m;

    /* renamed from: n */
    public boolean f4605n;

    /* renamed from: o */
    public final /* synthetic */ C1340h f4606o;

    public C1335c(C1340h c1340h) {
        this.f4606o = c1340h;
        this.f4604m = new C3597s(((C3567C) c1340h.f4622e).f12937m.mo2816a());
    }

    @Override // p136P7.InterfaceC3573I
    /* renamed from: a */
    public final C3577M mo2816a() {
        return this.f4604m;
    }

    @Override // p136P7.InterfaceC3573I, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (this.f4605n) {
            return;
        }
        this.f4605n = true;
        ((C3567C) this.f4606o.f4622e).mo6556K("0\r\n\r\n");
        C1340h c1340h = this.f4606o;
        C3597s c3597s = this.f4604m;
        c1340h.getClass();
        C3577M c3577m = c3597s.f13010e;
        c3597s.f13010e = C3577M.f12957d;
        c3577m.mo6611a();
        c3577m.mo6612b();
        this.f4606o.f4618a = 3;
    }

    @Override // p136P7.InterfaceC3573I, java.io.Flushable
    public final synchronized void flush() {
        if (this.f4605n) {
            return;
        }
        ((C3567C) this.f4606o.f4622e).flush();
    }

    @Override // p136P7.InterfaceC3573I
    /* renamed from: x */
    public final void mo1208x(C3588j c3588j, long j8) {
        AbstractC5444k.m9028h(c3588j, "source");
        if (this.f4605n) {
            throw new IllegalStateException("closed");
        }
        if (j8 == 0) {
            return;
        }
        C1340h c1340h = this.f4606o;
        C3567C c3567c = (C3567C) c1340h.f4622e;
        if (c3567c.f12939o) {
            throw new IllegalStateException("closed");
        }
        c3567c.f12938n.m6660b0(j8);
        c3567c.m6558b();
        C3567C c3567c2 = (C3567C) c1340h.f4622e;
        c3567c2.mo6556K("\r\n");
        c3567c2.mo1208x(c3588j, j8);
        c3567c2.mo6556K("\r\n");
    }
}
