package p199X1;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* renamed from: X1.a */
/* loaded from: classes3.dex */
public final class C5618a extends OutputStream implements AutoCloseable {

    /* renamed from: m */
    public final FileOutputStream f22458m;

    /* renamed from: n */
    public boolean f22459n = false;

    public C5618a(File file) {
        this.f22458m = new FileOutputStream(file);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        FileOutputStream fileOutputStream = this.f22458m;
        if (this.f22459n) {
            return;
        }
        this.f22459n = true;
        flush();
        try {
            fileOutputStream.getFD().sync();
        } catch (IOException e3) {
            AbstractC5622e.m9365l("AtomicFile", "Failed to sync file descriptor:", e3);
        }
        fileOutputStream.close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() {
        this.f22458m.flush();
    }

    @Override // java.io.OutputStream
    public final void write(int i8) {
        this.f22458m.write(i8);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        this.f22458m.write(bArr);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i8, int i9) {
        this.f22458m.write(bArr, i8, i9);
    }
}
