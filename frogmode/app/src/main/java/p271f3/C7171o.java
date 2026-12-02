package p271f3;

import java.io.EOFException;
import p005A4.AbstractC0165m;
import p072I2.C1723H;
import p072I2.InterfaceC1724I;
import p129P.AbstractC3489c;
import p172U1.AbstractC4668T;
import p172U1.C4709r;
import p172U1.C4711s;
import p172U1.InterfaceC4691i;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p199X1.C5642y;

/* renamed from: f3.o */
/* loaded from: classes3.dex */
public final class C7171o implements InterfaceC1724I {

    /* renamed from: a */
    public final InterfaceC1724I f28851a;

    /* renamed from: b */
    public final InterfaceC7167k f28852b;

    /* renamed from: g */
    public InterfaceC7169m f28857g;

    /* renamed from: h */
    public C4711s f28858h;

    /* renamed from: i */
    public boolean f28859i;

    /* renamed from: d */
    public int f28854d = 0;

    /* renamed from: e */
    public int f28855e = 0;

    /* renamed from: f */
    public byte[] f28856f = AbstractC5617G.f22446b;

    /* renamed from: c */
    public final C5642y f28853c = new C5642y();

    public C7171o(InterfaceC1724I interfaceC1724I, InterfaceC7167k interfaceC7167k) {
        this.f28851a = interfaceC1724I;
        this.f28852b = interfaceC7167k;
    }

    @Override // p072I2.InterfaceC1724I
    /* renamed from: a */
    public final int mo293a(InterfaceC4691i interfaceC4691i, int i8, boolean z8) {
        return mo297e(interfaceC4691i, i8, z8);
    }

    @Override // p072I2.InterfaceC1724I
    /* renamed from: b */
    public final void mo294b(long j8, int i8, int i9, int i10, C1723H c1723h) {
        if (this.f28857g == null) {
            this.f28851a.mo294b(j8, i8, i9, i10, c1723h);
            return;
        }
        AbstractC3489c.m6488y("DRM on subtitles is not supported", c1723h == null);
        int i11 = (this.f28855e - i10) - i9;
        try {
            this.f28857g.mo216l(this.f28856f, i11, i9, C7168l.f28845c, new C7170n(this, j8, i8));
        } catch (RuntimeException e3) {
            if (!this.f28859i) {
                throw e3;
            }
            AbstractC5622e.m9365l("SubtitleTranscodingTO", "Parsing subtitles failed, ignoring sample.", e3);
        }
        int i12 = i11 + i9;
        this.f28854d = i12;
        if (i12 == this.f28855e) {
            this.f28854d = 0;
            this.f28855e = 0;
        }
    }

    @Override // p072I2.InterfaceC1724I
    /* renamed from: c */
    public final void mo295c(C5642y c5642y, int i8, int i9) {
        if (this.f28857g == null) {
            this.f28851a.mo295c(c5642y, i8, i9);
            return;
        }
        m12534g(i8);
        c5642y.m9418l(this.f28856f, this.f28855e, i8);
        this.f28855e += i8;
    }

    @Override // p072I2.InterfaceC1724I
    /* renamed from: d */
    public final /* synthetic */ void mo296d(int i8, C5642y c5642y) {
        AbstractC0165m.m403o(this, c5642y, i8);
    }

    @Override // p072I2.InterfaceC1724I
    /* renamed from: e */
    public final int mo297e(InterfaceC4691i interfaceC4691i, int i8, boolean z8) {
        if (this.f28857g == null) {
            return this.f28851a.mo297e(interfaceC4691i, i8, z8);
        }
        m12534g(i8);
        int mo343N = interfaceC4691i.mo343N(this.f28856f, this.f28855e, i8);
        if (mo343N != -1) {
            this.f28855e += mo343N;
            return mo343N;
        }
        if (z8) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // p072I2.InterfaceC1724I
    /* renamed from: f */
    public final void mo298f(C4711s c4711s) {
        c4711s.f18564n.getClass();
        String str = c4711s.f18564n;
        AbstractC3489c.m6489z(AbstractC4668T.m7734i(str) == 3);
        boolean equals = c4711s.equals(this.f28858h);
        InterfaceC7167k interfaceC7167k = this.f28852b;
        if (!equals) {
            this.f28858h = c4711s;
            this.f28857g = interfaceC7167k.mo8988j(c4711s) ? interfaceC7167k.mo8969O(c4711s) : null;
        }
        InterfaceC7169m interfaceC7169m = this.f28857g;
        InterfaceC1724I interfaceC1724I = this.f28851a;
        if (interfaceC7169m == null) {
            interfaceC1724I.mo298f(c4711s);
            return;
        }
        C4709r m7810a = c4711s.m7810a();
        m7810a.f18480m = AbstractC4668T.m7742q("application/x-media3-cues");
        m7810a.f18477j = str;
        m7810a.f18485r = Long.MAX_VALUE;
        m7810a.f18464K = interfaceC7167k.mo8996v(c4711s);
        AbstractC7166j.m12523q(m7810a, interfaceC1724I);
    }

    /* renamed from: g */
    public final void m12534g(int i8) {
        int length = this.f28856f.length;
        int i9 = this.f28855e;
        if (length - i9 >= i8) {
            return;
        }
        int i10 = i9 - this.f28854d;
        int max = Math.max(i10 * 2, i8 + i10);
        byte[] bArr = this.f28856f;
        byte[] bArr2 = max <= bArr.length ? bArr : new byte[max];
        System.arraycopy(bArr, this.f28854d, bArr2, 0, i10);
        this.f28854d = 0;
        this.f28855e = i10;
        this.f28856f = bArr2;
    }
}
