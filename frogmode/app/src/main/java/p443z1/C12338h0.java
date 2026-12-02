package p443z1;

import java.io.FileOutputStream;
import java.io.OutputStream;
import p195W6.AbstractC5444k;

/* renamed from: z1.h0 */
/* loaded from: classes.dex */
public final class C12338h0 extends OutputStream implements AutoCloseable {

    /* renamed from: m */
    public final FileOutputStream f52110m;

    public C12338h0(FileOutputStream fileOutputStream) {
        this.f52110m = fileOutputStream;
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() {
        this.f52110m.flush();
    }

    @Override // java.io.OutputStream
    public final void write(int i8) {
        this.f52110m.write(i8);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        AbstractC5444k.m9028h(bArr, "b");
        this.f52110m.write(bArr);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i8, int i9) {
        AbstractC5444k.m9028h(bArr, "bytes");
        this.f52110m.write(bArr, i8, i9);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
