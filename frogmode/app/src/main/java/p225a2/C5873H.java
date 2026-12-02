package p225a2;

import android.net.Uri;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Map;
import p199X1.AbstractC5617G;
import p236b2.C6317c;
import p236b2.C6318d;

/* renamed from: a2.H */
/* loaded from: classes3.dex */
public final class C5873H implements InterfaceC5884h {

    /* renamed from: m */
    public final InterfaceC5884h f23126m;

    /* renamed from: n */
    public final C6318d f23127n;

    /* renamed from: o */
    public boolean f23128o;

    /* renamed from: p */
    public long f23129p;

    public C5873H(InterfaceC5884h interfaceC5884h, C6318d c6318d) {
        interfaceC5884h.getClass();
        this.f23126m = interfaceC5884h;
        c6318d.getClass();
        this.f23127n = c6318d;
    }

    @Override // p225a2.InterfaceC5884h
    /* renamed from: D */
    public final Uri mo342D() {
        return this.f23126m.mo342D();
    }

    @Override // p172U1.InterfaceC4691i
    /* renamed from: N */
    public final int mo343N(byte[] bArr, int i8, int i9) {
        if (this.f23129p == 0) {
            return -1;
        }
        int mo343N = this.f23126m.mo343N(bArr, i8, i9);
        if (mo343N > 0) {
            C6318d c6318d = this.f23127n;
            C5889m c5889m = c6318d.f25510d;
            if (c5889m != null) {
                int i10 = 0;
                while (i10 < mo343N) {
                    try {
                        if (c6318d.f25514h == c6318d.f25511e) {
                            c6318d.m10881a();
                            c6318d.m10882b(c5889m);
                        }
                        int min = (int) Math.min(mo343N - i10, c6318d.f25511e - c6318d.f25514h);
                        OutputStream outputStream = c6318d.f25513g;
                        String str = AbstractC5617G.f22445a;
                        outputStream.write(bArr, i8 + i10, min);
                        i10 += min;
                        long j8 = min;
                        c6318d.f25514h += j8;
                        c6318d.f25515i += j8;
                    } catch (IOException e3) {
                        throw new C6317c(e3);
                    }
                }
            }
            long j9 = this.f23129p;
            if (j9 != -1) {
                this.f23129p = j9 - mo343N;
            }
        }
        return mo343N;
    }

    @Override // p225a2.InterfaceC5884h
    public final void close() {
        C6318d c6318d = this.f23127n;
        try {
            this.f23126m.close();
            if (this.f23128o) {
                this.f23128o = false;
                if (c6318d.f25510d == null) {
                    return;
                }
                try {
                    c6318d.m10881a();
                } catch (IOException e3) {
                    throw new C6317c(e3);
                }
            }
        } catch (Throwable th) {
            if (this.f23128o) {
                this.f23128o = false;
                if (c6318d.f25510d != null) {
                    try {
                        c6318d.m10881a();
                    } catch (IOException e8) {
                        throw new C6317c(e8);
                    }
                }
            }
            throw th;
        }
    }

    @Override // p225a2.InterfaceC5884h
    /* renamed from: r */
    public final Map mo344r() {
        return this.f23126m.mo344r();
    }

    @Override // p225a2.InterfaceC5884h
    /* renamed from: s */
    public final void mo345s(InterfaceC5874I interfaceC5874I) {
        interfaceC5874I.getClass();
        this.f23126m.mo345s(interfaceC5874I);
    }

    @Override // p225a2.InterfaceC5884h
    /* renamed from: w */
    public final long mo346w(C5889m c5889m) {
        long mo346w = this.f23126m.mo346w(c5889m);
        this.f23129p = mo346w;
        if (mo346w == 0) {
            return 0L;
        }
        if (c5889m.f23185g == -1 && mo346w != -1) {
            c5889m = c5889m.m9752d(0L, mo346w);
        }
        this.f23128o = true;
        C6318d c6318d = this.f23127n;
        c6318d.getClass();
        c5889m.f23186h.getClass();
        long j8 = c5889m.f23185g;
        int i8 = c5889m.f23187i;
        if (j8 == -1 && (i8 & 2) == 2) {
            c6318d.f25510d = null;
        } else {
            c6318d.f25510d = c5889m;
            c6318d.f25511e = (i8 & 4) == 4 ? c6318d.f25508b : Long.MAX_VALUE;
            c6318d.f25515i = 0L;
            try {
                c6318d.m10882b(c5889m);
            } catch (IOException e3) {
                throw new C6317c(e3);
            }
        }
        return this.f23129p;
    }
}
