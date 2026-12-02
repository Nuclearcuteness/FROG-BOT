package p225a2;

import java.io.InputStream;
import p129P.AbstractC3489c;

/* renamed from: a2.k */
/* loaded from: classes3.dex */
public final class C5887k extends InputStream implements AutoCloseable {

    /* renamed from: m */
    public final InterfaceC5884h f23165m;

    /* renamed from: n */
    public final C5889m f23166n;

    /* renamed from: p */
    public boolean f23168p = false;

    /* renamed from: q */
    public boolean f23169q = false;

    /* renamed from: o */
    public final byte[] f23167o = new byte[1];

    public C5887k(InterfaceC5884h interfaceC5884h, C5889m c5889m) {
        this.f23165m = interfaceC5884h;
        this.f23166n = c5889m;
    }

    /* renamed from: b */
    public final void m9747b() {
        if (this.f23168p) {
            return;
        }
        this.f23165m.mo346w(this.f23166n);
        this.f23168p = true;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f23169q) {
            return;
        }
        this.f23165m.close();
        this.f23169q = true;
    }

    @Override // java.io.InputStream
    public final int read() {
        byte[] bArr = this.f23167o;
        if (read(bArr, 0, bArr.length) == -1) {
            return -1;
        }
        return bArr[0] & 255;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i8, int i9) {
        AbstractC3489c.m6426F(!this.f23169q);
        m9747b();
        int mo343N = this.f23165m.mo343N(bArr, i8, i9);
        if (mo343N == -1) {
            return -1;
        }
        return mo343N;
    }
}
