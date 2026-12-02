package p362p3;

import java.util.Arrays;

/* renamed from: p3.k */
/* loaded from: classes3.dex */
public final class C10597k {

    /* renamed from: f */
    public static final byte[] f45079f = {0, 0, 1};

    /* renamed from: a */
    public boolean f45080a;

    /* renamed from: b */
    public int f45081b;

    /* renamed from: c */
    public int f45082c;

    /* renamed from: d */
    public int f45083d;

    /* renamed from: e */
    public byte[] f45084e;

    /* renamed from: a */
    public final void m17118a(byte[] bArr, int i8, int i9) {
        if (this.f45080a) {
            int i10 = i9 - i8;
            byte[] bArr2 = this.f45084e;
            int length = bArr2.length;
            int i11 = this.f45082c + i10;
            if (length < i11) {
                this.f45084e = Arrays.copyOf(bArr2, i11 * 2);
            }
            System.arraycopy(bArr, i8, this.f45084e, this.f45082c, i10);
            this.f45082c += i10;
        }
    }
}
