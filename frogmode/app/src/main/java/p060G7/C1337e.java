package p060G7;

import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import p016B7.AbstractC0387c;
import p042E7.C0940m;
import p136P7.C3588j;
import p195W6.AbstractC5444k;
import p349o.AbstractC10303E;

/* renamed from: G7.e */
/* loaded from: classes.dex */
public final class C1337e extends AbstractC1334b {

    /* renamed from: p */
    public long f4611p;

    /* renamed from: q */
    public final /* synthetic */ C1340h f4612q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1337e(C1340h c1340h, long j8) {
        super(c1340h);
        this.f4612q = c1340h;
        this.f4611p = j8;
        if (j8 == 0) {
            m2815b();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f4602n) {
            return;
        }
        if (this.f4611p != 0) {
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            if (!AbstractC0387c.m939i(this)) {
                ((C0940m) this.f4612q.f4620c).m2027l();
                m2815b();
            }
        }
        this.f4602n = true;
    }

    @Override // p060G7.AbstractC1334b, p136P7.InterfaceC3575K
    /* renamed from: d */
    public final long mo1177d(C3588j c3588j, long j8) {
        AbstractC5444k.m9028h(c3588j, "sink");
        if (j8 < 0) {
            throw new IllegalArgumentException(AbstractC10303E.m16468v(j8, "byteCount < 0: ").toString());
        }
        if (this.f4602n) {
            throw new IllegalStateException("closed");
        }
        long j9 = this.f4611p;
        if (j9 == 0) {
            return -1L;
        }
        long mo1177d = super.mo1177d(c3588j, Math.min(j9, j8));
        if (mo1177d == -1) {
            ((C0940m) this.f4612q.f4620c).m2027l();
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            m2815b();
            throw protocolException;
        }
        long j10 = this.f4611p - mo1177d;
        this.f4611p = j10;
        if (j10 == 0) {
            m2815b();
        }
        return mo1177d;
    }
}
