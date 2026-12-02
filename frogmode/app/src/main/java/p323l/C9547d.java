package p323l;

import android.animation.TimeInterpolator;

/* renamed from: l.d */
/* loaded from: classes3.dex */
public final class C9547d implements TimeInterpolator {

    /* renamed from: a */
    public int[] f40242a;

    /* renamed from: b */
    public int f40243b;

    /* renamed from: c */
    public int f40244c;

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f8) {
        int i8 = (int) ((f8 * this.f40244c) + 0.5f);
        int i9 = this.f40243b;
        int[] iArr = this.f40242a;
        int i10 = 0;
        while (i10 < i9) {
            int i11 = iArr[i10];
            if (i8 < i11) {
                break;
            }
            i8 -= i11;
            i10++;
        }
        return (i10 / i9) + (i10 < i9 ? i8 / this.f40244c : 0.0f);
    }
}
