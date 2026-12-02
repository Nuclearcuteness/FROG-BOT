package p042E7;

import java.io.IOException;
import java.net.ProtocolException;
import p136P7.AbstractC3596r;
import p136P7.C3588j;
import p136P7.InterfaceC3575K;
import p195W6.AbstractC5444k;
import p449z7.AbstractC12500u;

/* renamed from: E7.d */
/* loaded from: classes.dex */
public final class C0931d extends AbstractC3596r {

    /* renamed from: n */
    public final long f3303n;

    /* renamed from: o */
    public long f3304o;

    /* renamed from: p */
    public boolean f3305p;

    /* renamed from: q */
    public boolean f3306q;

    /* renamed from: r */
    public boolean f3307r;

    /* renamed from: s */
    public final /* synthetic */ C0932e f3308s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0931d(C0932e c0932e, InterfaceC3575K interfaceC3575K, long j8) {
        super(interfaceC3575K);
        AbstractC5444k.m9028h(interfaceC3575K, "delegate");
        this.f3308s = c0932e;
        this.f3303n = j8;
        this.f3305p = true;
        if (j8 == 0) {
            m1995b(null);
        }
    }

    /* renamed from: b */
    public final IOException m1995b(IOException iOException) {
        if (this.f3306q) {
            return iOException;
        }
        this.f3306q = true;
        if (iOException == null && this.f3305p) {
            this.f3305p = false;
            C0932e c0932e = this.f3308s;
            ((AbstractC12500u) c0932e.f3311c).getClass();
            AbstractC5444k.m9028h((C0937j) c0932e.f3310b, "call");
        }
        return this.f3308s.m1996a(this.f3304o, true, false, iOException);
    }

    @Override // p136P7.AbstractC3596r, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f3307r) {
            return;
        }
        this.f3307r = true;
        try {
            super.close();
            m1995b(null);
        } catch (IOException e3) {
            throw m1995b(e3);
        }
    }

    @Override // p136P7.AbstractC3596r, p136P7.InterfaceC3575K
    /* renamed from: d */
    public final long mo1177d(C3588j c3588j, long j8) {
        AbstractC5444k.m9028h(c3588j, "sink");
        if (this.f3307r) {
            throw new IllegalStateException("closed");
        }
        try {
            long mo1177d = this.f13009m.mo1177d(c3588j, j8);
            if (this.f3305p) {
                this.f3305p = false;
                C0932e c0932e = this.f3308s;
                AbstractC12500u abstractC12500u = (AbstractC12500u) c0932e.f3311c;
                C0937j c0937j = (C0937j) c0932e.f3310b;
                abstractC12500u.getClass();
                AbstractC5444k.m9028h(c0937j, "call");
            }
            if (mo1177d == -1) {
                m1995b(null);
                return -1L;
            }
            long j9 = this.f3304o + mo1177d;
            long j10 = this.f3303n;
            if (j10 == -1 || j9 <= j10) {
                this.f3304o = j9;
                if (j9 == j10) {
                    m1995b(null);
                }
                return mo1177d;
            }
            throw new ProtocolException("expected " + j10 + " bytes but received " + j9);
        } catch (IOException e3) {
            throw m1995b(e3);
        }
    }
}
