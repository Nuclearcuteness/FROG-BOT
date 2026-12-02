package p060G7;

import p136P7.C3588j;
import p195W6.AbstractC5444k;
import p349o.AbstractC10303E;

/* renamed from: G7.g */
/* loaded from: classes3.dex */
public final class C1339g extends AbstractC1334b {

    /* renamed from: p */
    public boolean f4617p;

    public C1339g(C1340h c1340h) {
        super(c1340h);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f4602n) {
            return;
        }
        if (!this.f4617p) {
            m2815b();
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
        if (this.f4617p) {
            return -1L;
        }
        long mo1177d = super.mo1177d(c3588j, j8);
        if (mo1177d != -1) {
            return mo1177d;
        }
        this.f4617p = true;
        m2815b();
        return -1L;
    }
}
