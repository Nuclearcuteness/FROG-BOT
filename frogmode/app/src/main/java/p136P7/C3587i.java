package p136P7;

import java.io.InputStream;
import p195W6.AbstractC5444k;

/* renamed from: P7.i */
/* loaded from: classes3.dex */
public final class C3587i extends InputStream implements AutoCloseable {

    /* renamed from: m */
    public final /* synthetic */ C3588j f12989m;

    public C3587i(C3588j c3588j) {
        this.f12989m = c3588j;
    }

    @Override // java.io.InputStream
    public final int available() {
        return (int) Math.min(this.f12989m.f12991n, Integer.MAX_VALUE);
    }

    @Override // java.io.InputStream
    public final int read() {
        C3588j c3588j = this.f12989m;
        if (c3588j.f12991n > 0) {
            return c3588j.m6674z() & 255;
        }
        return -1;
    }

    public final String toString() {
        return this.f12989m + ".inputStream()";
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i8, int i9) {
        AbstractC5444k.m9028h(bArr, "sink");
        return this.f12989m.m6672t(bArr, i8, i9);
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
