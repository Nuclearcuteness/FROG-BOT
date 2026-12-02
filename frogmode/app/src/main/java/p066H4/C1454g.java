package p066H4;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import p005A4.C0163k;
import p159S4.AbstractC4069E1;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: H4.g */
/* loaded from: classes3.dex */
public final class C1454g extends InputStream {

    /* renamed from: m */
    public final BufferedInputStream f5085m;

    /* renamed from: n */
    public final long f5086n;

    /* renamed from: o */
    public final C0163k f5087o;

    /* renamed from: p */
    public long f5088p;

    /* renamed from: q */
    public long f5089q;

    /* renamed from: r */
    public boolean f5090r;

    public C1454g(BufferedInputStream bufferedInputStream, long j8, C0163k c0163k) {
        AbstractC5444k.m9028h(bufferedInputStream, "input");
        this.f5085m = bufferedInputStream;
        this.f5086n = j8;
        this.f5087o = c0163k;
    }

    @Override // java.io.InputStream
    public final int read() {
        byte[] bArr = new byte[1];
        if (read(bArr, 0, 1) < 0) {
            return -1;
        }
        return bArr[0] & 255;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i8, int i9) {
        AbstractC5444k.m9028h(bArr, "buffer");
        long j8 = this.f5088p;
        long j9 = this.f5086n;
        if (j8 >= j9) {
            return -1;
        }
        int read = this.f5085m.read(bArr, i8, (int) Math.min(i9, j9 - j8));
        if (read >= 0) {
            long j10 = this.f5088p + read;
            this.f5088p = j10;
            if (j10 - this.f5089q < 32768 && j10 != j9) {
                return read;
            }
            this.f5089q = j10;
            this.f5087o.mo350c(Long.valueOf(j10));
            return read;
        }
        this.f5090r = true;
        throw new IOException(AbstractC4069E1.m7230p(j9, " bytes", AbstractC5147m.m8449t(this.f5088p, "Upload ended after ", " of ")));
    }
}
