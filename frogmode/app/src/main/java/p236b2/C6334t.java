package p236b2;

import java.io.BufferedOutputStream;
import java.io.OutputStream;
import p129P.AbstractC3489c;
import p199X1.AbstractC5617G;
import p199X1.C5618a;

/* renamed from: b2.t */
/* loaded from: classes3.dex */
public final class C6334t extends BufferedOutputStream implements AutoCloseable {

    /* renamed from: m */
    public boolean f25577m;

    public C6334t(C5618a c5618a) {
        super(c5618a);
    }

    /* renamed from: b */
    public final void m10913b(OutputStream outputStream) {
        AbstractC3489c.m6426F(this.f25577m);
        ((BufferedOutputStream) this).out = outputStream;
        ((BufferedOutputStream) this).count = 0;
        this.f25577m = false;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f25577m = true;
        try {
            flush();
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            ((BufferedOutputStream) this).out.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        if (th == null) {
            return;
        }
        String str = AbstractC5617G.f22445a;
        throw th;
    }
}
