package p054G1;

import android.media.MediaDataSource;
import java.io.IOException;

/* renamed from: G1.a */
/* loaded from: classes3.dex */
public final class C1185a extends MediaDataSource implements AutoCloseable {

    /* renamed from: m */
    public long f4019m;

    /* renamed from: n */
    public final /* synthetic */ C1190f f4020n;

    public C1185a(C1190f c1190f) {
        this.f4020n = c1190f;
    }

    public final long getSize() {
        return -1L;
    }

    public final int readAt(long j8, byte[] bArr, int i8, int i9) {
        if (i9 == 0) {
            return 0;
        }
        if (j8 < 0) {
            return -1;
        }
        try {
            long j9 = this.f4019m;
            if (j9 != j8) {
                if (j9 >= 0 && j8 >= j9 + this.f4020n.f4021m.available()) {
                    return -1;
                }
                this.f4020n.m2402c(j8);
                this.f4019m = j8;
            }
            if (i9 > this.f4020n.f4021m.available()) {
                i9 = this.f4020n.f4021m.available();
            }
            int read = this.f4020n.read(bArr, i8, i9);
            if (read >= 0) {
                this.f4019m += read;
                return read;
            }
        } catch (IOException unused) {
        }
        this.f4019m = -1L;
        return -1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
