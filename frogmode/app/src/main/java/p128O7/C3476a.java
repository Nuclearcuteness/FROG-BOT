package p128O7;

import java.io.Closeable;
import java.util.zip.Deflater;
import p060G7.C1338f;
import p136P7.AbstractC3580b;
import p136P7.C3586h;
import p136P7.C3588j;

/* renamed from: O7.a */
/* loaded from: classes3.dex */
public final class C3476a implements Closeable, AutoCloseable {

    /* renamed from: m */
    public final boolean f12590m;

    /* renamed from: n */
    public final C3588j f12591n;

    /* renamed from: o */
    public final Deflater f12592o;

    /* renamed from: p */
    public final C1338f f12593p;

    public C3476a(boolean z8) {
        this.f12590m = z8;
        C3588j c3588j = new C3588j();
        this.f12591n = c3588j;
        Deflater deflater = new Deflater(-1, true);
        this.f12592o = deflater;
        this.f12593p = new C1338f(c3588j, deflater);
    }

    /* renamed from: b */
    public final void m6282b(C3588j c3588j) {
        C3588j c3588j2 = this.f12591n;
        if (c3588j2.f12991n != 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (this.f12590m) {
            this.f12592o.reset();
        }
        long j8 = c3588j.f12991n;
        C1338f c1338f = this.f12593p;
        c1338f.mo1208x(c3588j, j8);
        c1338f.flush();
        if (c3588j2.m6671q(c3588j2.f12991n - r1.f12993m.length, AbstractC3477b.f12594a)) {
            long j9 = c3588j2.f12991n - 4;
            C3586h m6673u = c3588j2.m6673u(AbstractC3580b.f12967a);
            try {
                m6673u.m6638b(j9);
                m6673u.close();
            } finally {
            }
        } else {
            c3588j2.m6657Z(0);
        }
        c3588j.mo1208x(c3588j2, c3588j2.f12991n);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f12593p.close();
    }
}
