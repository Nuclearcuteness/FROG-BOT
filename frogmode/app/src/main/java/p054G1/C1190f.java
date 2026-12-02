package p054G1;

import java.io.InputStream;

/* renamed from: G1.f */
/* loaded from: classes.dex */
public final class C1190f extends C1186b {
    public C1190f(byte[] bArr) {
        super(bArr);
        this.f4021m.mark(Integer.MAX_VALUE);
    }

    /* renamed from: c */
    public final void m2402c(long j8) {
        int i8 = this.f4022n;
        if (i8 > j8) {
            this.f4022n = 0;
            this.f4021m.reset();
        } else {
            j8 -= i8;
        }
        m2393b((int) j8);
    }

    public C1190f(InputStream inputStream) {
        super(inputStream);
        if (inputStream.markSupported()) {
            this.f4021m.mark(Integer.MAX_VALUE);
            return;
        }
        throw new IllegalArgumentException("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
    }
}
