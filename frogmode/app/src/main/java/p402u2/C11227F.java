package p402u2;

import android.net.Uri;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import p008B.AbstractC0203L;
import p129P.AbstractC3489c;
import p199X1.AbstractC5617G;
import p225a2.AbstractC5879c;
import p225a2.C5889m;

/* renamed from: u2.F */
/* loaded from: classes3.dex */
public final class C11227F extends AbstractC5879c implements InterfaceC11232d {

    /* renamed from: q */
    public final LinkedBlockingQueue f47705q;

    /* renamed from: r */
    public final long f47706r;

    /* renamed from: s */
    public byte[] f47707s;

    /* renamed from: t */
    public int f47708t;

    public C11227F() {
        super(true);
        this.f47706r = 8000L;
        this.f47705q = new LinkedBlockingQueue();
        this.f47707s = new byte[0];
        this.f47708t = -1;
    }

    @Override // p402u2.InterfaceC11232d
    /* renamed from: A */
    public final boolean mo18439A() {
        return false;
    }

    @Override // p225a2.InterfaceC5884h
    /* renamed from: D */
    public final Uri mo342D() {
        return null;
    }

    @Override // p172U1.InterfaceC4691i
    /* renamed from: N */
    public final int mo343N(byte[] bArr, int i8, int i9) {
        if (i9 == 0) {
            return 0;
        }
        int min = Math.min(i9, this.f47707s.length);
        System.arraycopy(this.f47707s, 0, bArr, i8, min);
        byte[] bArr2 = this.f47707s;
        this.f47707s = Arrays.copyOfRange(bArr2, min, bArr2.length);
        if (min == i9) {
            return min;
        }
        try {
            byte[] bArr3 = (byte[]) this.f47705q.poll(this.f47706r, TimeUnit.MILLISECONDS);
            if (bArr3 == null) {
                return -1;
            }
            int min2 = Math.min(i9 - min, bArr3.length);
            System.arraycopy(bArr3, 0, bArr, i8 + min, min2);
            if (min2 < bArr3.length) {
                this.f47707s = Arrays.copyOfRange(bArr3, min2, bArr3.length);
            }
            return min + min2;
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            return -1;
        }
    }

    @Override // p402u2.InterfaceC11232d
    /* renamed from: h */
    public final String mo18441h() {
        AbstractC3489c.m6426F(this.f47708t != -1);
        int i8 = this.f47708t;
        int i9 = this.f47708t + 1;
        String str = AbstractC5617G.f22445a;
        Locale locale = Locale.US;
        return AbstractC0203L.m509j(i8, i9, "RTP/AVP/TCP;unicast;interleaved=", "-");
    }

    @Override // p402u2.InterfaceC11232d
    /* renamed from: n */
    public final int mo18442n() {
        return this.f47708t;
    }

    @Override // p225a2.InterfaceC5884h
    /* renamed from: w */
    public final long mo346w(C5889m c5889m) {
        this.f47708t = c5889m.f23179a.getPort();
        return -1L;
    }

    @Override // p402u2.InterfaceC11232d
    /* renamed from: I */
    public final C11227F mo18440I() {
        return this;
    }

    @Override // p225a2.InterfaceC5884h
    public final void close() {
    }
}
