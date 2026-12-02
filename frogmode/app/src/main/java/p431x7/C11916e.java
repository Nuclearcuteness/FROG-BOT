package p431x7;

import p266e7.AbstractC7056w;

/* renamed from: x7.e */
/* loaded from: classes3.dex */
public final class C11916e implements CharSequence {

    /* renamed from: m */
    public final char[] f50370m;

    /* renamed from: n */
    public int f50371n;

    public C11916e(char[] cArr) {
        this.f50370m = cArr;
        this.f50371n = cArr.length;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i8) {
        return this.f50370m[i8];
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f50371n;
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i8, int i9) {
        return AbstractC7056w.m12396y0(this.f50370m, i8, Math.min(i9, this.f50371n));
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        int i8 = this.f50371n;
        return AbstractC7056w.m12396y0(this.f50370m, 0, Math.min(i8, i8));
    }
}
