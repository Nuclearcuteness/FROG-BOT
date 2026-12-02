package p362p3;

import java.util.Arrays;

/* renamed from: p3.i */
/* loaded from: classes3.dex */
public final class C10595i {

    /* renamed from: e */
    public static final byte[] f45056e = {0, 0, 1};

    /* renamed from: a */
    public boolean f45057a;

    /* renamed from: b */
    public int f45058b;

    /* renamed from: c */
    public int f45059c;

    /* renamed from: d */
    public byte[] f45060d;

    /* renamed from: a */
    public final void m17117a(byte[] bArr, int i8, int i9) {
        if (this.f45057a) {
            int i10 = i9 - i8;
            byte[] bArr2 = this.f45060d;
            int length = bArr2.length;
            int i11 = this.f45058b + i10;
            if (length < i11) {
                this.f45060d = Arrays.copyOf(bArr2, i11 * 2);
            }
            System.arraycopy(bArr, i8, this.f45060d, this.f45058b, i10);
            this.f45058b += i10;
        }
    }
}
