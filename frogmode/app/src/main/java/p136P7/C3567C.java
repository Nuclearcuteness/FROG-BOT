package p136P7;

import java.nio.ByteBuffer;
import p195W6.AbstractC5444k;

/* renamed from: P7.C */
/* loaded from: classes.dex */
public final class C3567C implements InterfaceC3589k, AutoCloseable {

    /* renamed from: m */
    public final InterfaceC3573I f12937m;

    /* renamed from: n */
    public final C3588j f12938n;

    /* renamed from: o */
    public boolean f12939o;

    public C3567C(InterfaceC3573I interfaceC3573I) {
        AbstractC5444k.m9028h(interfaceC3573I, "sink");
        this.f12937m = interfaceC3573I;
        this.f12938n = new C3588j();
    }

    @Override // p136P7.InterfaceC3589k
    /* renamed from: K */
    public final InterfaceC3589k mo6556K(String str) {
        AbstractC5444k.m9028h(str, "string");
        if (this.f12939o) {
            throw new IllegalStateException("closed");
        }
        this.f12938n.m6666f0(str);
        m6558b();
        return this;
    }

    @Override // p136P7.InterfaceC3589k
    /* renamed from: L */
    public final InterfaceC3589k mo6557L(long j8) {
        if (this.f12939o) {
            throw new IllegalStateException("closed");
        }
        this.f12938n.m6658a0(j8);
        m6558b();
        return this;
    }

    @Override // p136P7.InterfaceC3573I
    /* renamed from: a */
    public final C3577M mo2816a() {
        return this.f12937m.mo2816a();
    }

    /* renamed from: b */
    public final InterfaceC3589k m6558b() {
        if (this.f12939o) {
            throw new IllegalStateException("closed");
        }
        C3588j c3588j = this.f12938n;
        long m6661c = c3588j.m6661c();
        if (m6661c > 0) {
            this.f12937m.mo1208x(c3588j, m6661c);
        }
        return this;
    }

    /* renamed from: c */
    public final InterfaceC3589k m6559c(int i8) {
        if (this.f12939o) {
            throw new IllegalStateException("closed");
        }
        this.f12938n.m6662c0(i8);
        m6558b();
        return this;
    }

    @Override // p136P7.InterfaceC3573I, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        InterfaceC3573I interfaceC3573I = this.f12937m;
        if (this.f12939o) {
            return;
        }
        try {
            C3588j c3588j = this.f12938n;
            long j8 = c3588j.f12991n;
            if (j8 > 0) {
                interfaceC3573I.mo1208x(c3588j, j8);
            }
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            interfaceC3573I.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.f12939o = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // p136P7.InterfaceC3573I, java.io.Flushable
    public final void flush() {
        if (this.f12939o) {
            throw new IllegalStateException("closed");
        }
        C3588j c3588j = this.f12938n;
        long j8 = c3588j.f12991n;
        InterfaceC3573I interfaceC3573I = this.f12937m;
        if (j8 > 0) {
            interfaceC3573I.mo1208x(c3588j, j8);
        }
        interfaceC3573I.flush();
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.f12939o;
    }

    @Override // p136P7.InterfaceC3589k
    /* renamed from: s */
    public final InterfaceC3589k mo6560s(int i8) {
        if (this.f12939o) {
            throw new IllegalStateException("closed");
        }
        this.f12938n.m6657Z(i8);
        m6558b();
        return this;
    }

    public final String toString() {
        return "buffer(" + this.f12937m + ')';
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        AbstractC5444k.m9028h(byteBuffer, "source");
        if (this.f12939o) {
            throw new IllegalStateException("closed");
        }
        int write = this.f12938n.write(byteBuffer);
        m6558b();
        return write;
    }

    @Override // p136P7.InterfaceC3573I
    /* renamed from: x */
    public final void mo1208x(C3588j c3588j, long j8) {
        AbstractC5444k.m9028h(c3588j, "source");
        if (this.f12939o) {
            throw new IllegalStateException("closed");
        }
        this.f12938n.mo1208x(c3588j, j8);
        m6558b();
    }
}
