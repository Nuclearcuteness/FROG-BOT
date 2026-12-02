package p068H7;

import p016B7.AbstractC0387c;
import p136P7.C3577M;
import p136P7.C3588j;
import p136P7.InterfaceC3573I;
import p195W6.AbstractC5444k;

/* renamed from: H7.w */
/* loaded from: classes.dex */
public final class C1513w implements InterfaceC3573I, AutoCloseable {

    /* renamed from: m */
    public final boolean f5328m;

    /* renamed from: n */
    public final C3588j f5329n = new C3588j();

    /* renamed from: o */
    public boolean f5330o;

    /* renamed from: p */
    public final /* synthetic */ C1516z f5331p;

    public C1513w(C1516z c1516z, boolean z8) {
        this.f5331p = c1516z;
        this.f5328m = z8;
    }

    @Override // p136P7.InterfaceC3573I
    /* renamed from: a */
    public final C3577M mo2816a() {
        return this.f5331p.f5350l;
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: b */
    public final void m3248b(boolean z8) {
        long min;
        boolean z9;
        C1516z c1516z = this.f5331p;
        synchronized (c1516z) {
            c1516z.f5350l.m6636i();
            while (c1516z.f5343e >= c1516z.f5344f && !this.f5328m && !this.f5330o && c1516z.m3255f() == 0) {
                try {
                    c1516z.m3261l();
                } catch (Throwable th) {
                    c1516z.f5350l.m3249l();
                    throw th;
                }
            }
            c1516z.f5350l.m3249l();
            c1516z.m3251b();
            min = Math.min(c1516z.f5344f - c1516z.f5343e, this.f5329n.f12991n);
            c1516z.f5343e += min;
            z9 = z8 && min == this.f5329n.f12991n;
        }
        this.f5331p.f5350l.m6636i();
        try {
            C1516z c1516z2 = this.f5331p;
            c1516z2.f5340b.m3237q(c1516z2.f5339a, z9, this.f5329n, min);
        } finally {
            this.f5331p.f5350l.m3249l();
        }
    }

    @Override // p136P7.InterfaceC3573I, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        C1516z c1516z = this.f5331p;
        byte[] bArr = AbstractC0387c.f1313a;
        synchronized (c1516z) {
            if (this.f5330o) {
                return;
            }
            boolean z8 = c1516z.m3255f() == 0;
            C1516z c1516z2 = this.f5331p;
            if (!c1516z2.f5348j.f5328m) {
                if (this.f5329n.f12991n > 0) {
                    while (this.f5329n.f12991n > 0) {
                        m3248b(true);
                    }
                } else if (z8) {
                    c1516z2.f5340b.m3237q(c1516z2.f5339a, true, null, 0L);
                }
            }
            synchronized (this.f5331p) {
                this.f5330o = true;
            }
            this.f5331p.f5340b.flush();
            this.f5331p.m3250a();
        }
    }

    @Override // p136P7.InterfaceC3573I, java.io.Flushable
    public final void flush() {
        C1516z c1516z = this.f5331p;
        byte[] bArr = AbstractC0387c.f1313a;
        synchronized (c1516z) {
            c1516z.m3251b();
        }
        while (this.f5329n.f12991n > 0) {
            m3248b(false);
            this.f5331p.f5340b.flush();
        }
    }

    @Override // p136P7.InterfaceC3573I
    /* renamed from: x */
    public final void mo1208x(C3588j c3588j, long j8) {
        AbstractC5444k.m9028h(c3588j, "source");
        byte[] bArr = AbstractC0387c.f1313a;
        C3588j c3588j2 = this.f5329n;
        c3588j2.mo1208x(c3588j, j8);
        while (c3588j2.f12991n >= 16384) {
            m3248b(false);
        }
    }
}
