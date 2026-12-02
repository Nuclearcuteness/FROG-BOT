package p125O4;

import java.io.BufferedOutputStream;
import java.io.FilterOutputStream;
import java.util.concurrent.atomic.AtomicLong;
import p195W6.AbstractC5444k;

/* renamed from: O4.t2 */
/* loaded from: classes3.dex */
public final class C3449t2 extends FilterOutputStream {

    /* renamed from: m */
    public final AtomicLong f12448m;

    public C3449t2(BufferedOutputStream bufferedOutputStream) {
        super(bufferedOutputStream);
        this.f12448m = new AtomicLong(System.currentTimeMillis());
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
    public final void flush() {
        ((FilterOutputStream) this).out.flush();
        this.f12448m.set(System.currentTimeMillis());
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(int i8) {
        ((FilterOutputStream) this).out.write(i8);
        this.f12448m.set(System.currentTimeMillis());
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr, int i8, int i9) {
        AbstractC5444k.m9028h(bArr, "buffer");
        ((FilterOutputStream) this).out.write(bArr, i8, i9);
        this.f12448m.set(System.currentTimeMillis());
    }
}
