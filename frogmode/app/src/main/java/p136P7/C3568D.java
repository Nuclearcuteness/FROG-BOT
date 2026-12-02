package p136P7;

import java.io.IOException;
import java.io.InputStream;
import p195W6.AbstractC5444k;

/* renamed from: P7.D */
/* loaded from: classes.dex */
public final class C3568D extends InputStream implements AutoCloseable {

    /* renamed from: m */
    public final /* synthetic */ C3569E f12940m;

    public C3568D(C3569E c3569e) {
        this.f12940m = c3569e;
    }

    @Override // java.io.InputStream
    public final int available() {
        C3569E c3569e = this.f12940m;
        if (c3569e.f12943o) {
            throw new IOException("closed");
        }
        return (int) Math.min(c3569e.f12942n.f12991n, Integer.MAX_VALUE);
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f12940m.close();
    }

    @Override // java.io.InputStream
    public final int read() {
        C3569E c3569e = this.f12940m;
        if (c3569e.f12943o) {
            throw new IOException("closed");
        }
        C3588j c3588j = c3569e.f12942n;
        if (c3588j.f12991n == 0 && c3569e.f12941m.mo1177d(c3588j, 8192L) == -1) {
            return -1;
        }
        return c3588j.m6674z() & 255;
    }

    public final String toString() {
        return this.f12940m + ".inputStream()";
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i8, int i9) {
        AbstractC5444k.m9028h(bArr, "data");
        C3569E c3569e = this.f12940m;
        if (!c3569e.f12943o) {
            AbstractC3580b.m6627e(bArr.length, i8, i9);
            C3588j c3588j = c3569e.f12942n;
            if (c3588j.f12991n == 0 && c3569e.f12941m.mo1177d(c3588j, 8192L) == -1) {
                return -1;
            }
            return c3588j.m6672t(bArr, i8, i9);
        }
        throw new IOException("closed");
    }
}
