package p042E7;

import java.io.IOException;
import java.net.ProtocolException;
import p136P7.AbstractC3595q;
import p136P7.C3588j;
import p136P7.InterfaceC3573I;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: E7.c */
/* loaded from: classes.dex */
public final class C0930c extends AbstractC3595q {

    /* renamed from: n */
    public final long f3298n;

    /* renamed from: o */
    public boolean f3299o;

    /* renamed from: p */
    public long f3300p;

    /* renamed from: q */
    public boolean f3301q;

    /* renamed from: r */
    public final /* synthetic */ C0932e f3302r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0930c(C0932e c0932e, InterfaceC3573I interfaceC3573I, long j8) {
        super(interfaceC3573I);
        AbstractC5444k.m9028h(interfaceC3573I, "delegate");
        this.f3302r = c0932e;
        this.f3298n = j8;
    }

    /* renamed from: b */
    public final IOException m1994b(IOException iOException) {
        if (this.f3299o) {
            return iOException;
        }
        this.f3299o = true;
        return this.f3302r.m1996a(this.f3300p, false, true, iOException);
    }

    @Override // p136P7.AbstractC3595q, p136P7.InterfaceC3573I, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f3301q) {
            return;
        }
        this.f3301q = true;
        long j8 = this.f3298n;
        if (j8 != -1 && this.f3300p != j8) {
            throw new ProtocolException("unexpected end of stream");
        }
        try {
            super.close();
            m1994b(null);
        } catch (IOException e3) {
            throw m1994b(e3);
        }
    }

    @Override // p136P7.AbstractC3595q, p136P7.InterfaceC3573I, java.io.Flushable
    public final void flush() {
        try {
            super.flush();
        } catch (IOException e3) {
            throw m1994b(e3);
        }
    }

    @Override // p136P7.AbstractC3595q, p136P7.InterfaceC3573I
    /* renamed from: x */
    public final void mo1208x(C3588j c3588j, long j8) {
        AbstractC5444k.m9028h(c3588j, "source");
        if (this.f3301q) {
            throw new IllegalStateException("closed");
        }
        long j9 = this.f3298n;
        if (j9 != -1 && this.f3300p + j8 > j9) {
            StringBuilder m8449t = AbstractC5147m.m8449t(j9, "expected ", " bytes but received ");
            m8449t.append(this.f3300p + j8);
            throw new ProtocolException(m8449t.toString());
        }
        try {
            super.mo1208x(c3588j, j8);
            this.f3300p += j8;
        } catch (IOException e3) {
            throw m1994b(e3);
        }
    }
}
