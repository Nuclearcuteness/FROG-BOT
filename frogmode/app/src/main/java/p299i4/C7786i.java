package p299i4;

import java.io.InputStream;

/* renamed from: i4.i */
/* loaded from: classes.dex */
public final class C7786i extends InputStream implements AutoCloseable {

    /* renamed from: m */
    public final InputStream f31909m;

    /* renamed from: n */
    public int f31910n = 1073741824;

    public C7786i(InputStream inputStream) {
        this.f31909m = inputStream;
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.f31910n;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f31909m.close();
    }

    @Override // java.io.InputStream
    public final int read() {
        int read = this.f31909m.read();
        if (read == -1) {
            this.f31910n = 0;
        }
        return read;
    }

    @Override // java.io.InputStream
    public final long skip(long j8) {
        return this.f31909m.skip(j8);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) {
        int read = this.f31909m.read(bArr);
        if (read == -1) {
            this.f31910n = 0;
        }
        return read;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i8, int i9) {
        int read = this.f31909m.read(bArr, i8, i9);
        if (read == -1) {
            this.f31910n = 0;
        }
        return read;
    }
}
