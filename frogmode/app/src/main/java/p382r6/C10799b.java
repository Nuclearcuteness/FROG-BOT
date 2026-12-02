package p382r6;

import java.io.OutputStream;

/* renamed from: r6.b */
/* loaded from: classes3.dex */
public final class C10799b extends OutputStream {

    /* renamed from: m */
    public long f45975m;

    @Override // java.io.OutputStream
    public final void write(int i8) {
        this.f45975m++;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        this.f45975m += bArr.length;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i8, int i9) {
        int i10;
        if (i8 >= 0 && i8 <= bArr.length && i9 >= 0 && (i10 = i8 + i9) <= bArr.length && i10 >= 0) {
            this.f45975m += i9;
            return;
        }
        throw new IndexOutOfBoundsException();
    }
}
