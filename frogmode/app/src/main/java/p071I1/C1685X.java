package p071I1;

import android.util.Log;
import java.io.Writer;

/* renamed from: I1.X */
/* loaded from: classes3.dex */
public final class C1685X extends Writer implements AutoCloseable {

    /* renamed from: n */
    public final StringBuilder f5950n = new StringBuilder(128);

    /* renamed from: m */
    public final String f5949m = "FragmentManager";

    /* renamed from: b */
    public final void m3699b() {
        StringBuilder sb = this.f5950n;
        if (sb.length() > 0) {
            Log.d(this.f5949m, sb.toString());
            sb.delete(0, sb.length());
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        m3699b();
    }

    @Override // java.io.Writer, java.io.Flushable
    public final void flush() {
        m3699b();
    }

    @Override // java.io.Writer
    public final void write(char[] cArr, int i8, int i9) {
        for (int i10 = 0; i10 < i9; i10++) {
            char c6 = cArr[i8 + i10];
            if (c6 == '\n') {
                m3699b();
            } else {
                this.f5950n.append(c6);
            }
        }
    }
}
