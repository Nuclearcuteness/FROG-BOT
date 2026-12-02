package p345n3;

import android.graphics.Rect;
import java.util.Arrays;
import p072I2.C1726K;

/* renamed from: n3.a */
/* loaded from: classes3.dex */
public final class C10291a {

    /* renamed from: b */
    public boolean f43944b;

    /* renamed from: c */
    public boolean f43945c;

    /* renamed from: d */
    public int[] f43946d;

    /* renamed from: e */
    public int f43947e;

    /* renamed from: f */
    public int f43948f;

    /* renamed from: g */
    public Rect f43949g;

    /* renamed from: a */
    public final int[] f43943a = new int[4];

    /* renamed from: h */
    public int f43950h = -1;

    /* renamed from: i */
    public int f43951i = -1;

    /* renamed from: a */
    public static int m16417a(int[] iArr, int i8) {
        return (i8 < 0 || i8 >= iArr.length) ? iArr[0] : iArr[i8];
    }

    /* renamed from: c */
    public static int m16418c(int i8, int i9) {
        return (i8 & 16777215) | ((i9 * 17) << 24);
    }

    /* renamed from: b */
    public final void m16419b(C1726K c1726k, boolean z8, Rect rect, int[] iArr) {
        int i8;
        int i9;
        int width = rect.width();
        int height = rect.height();
        int i10 = !z8 ? 1 : 0;
        int i11 = i10 * width;
        while (true) {
            int i12 = 0;
            do {
                int i13 = 0;
                for (int i14 = 1; i13 < i14 && i14 <= 64; i14 <<= 2) {
                    if (c1726k.m3769b() < 4) {
                        i9 = 0;
                        i8 = -1;
                        break;
                    }
                    i13 = (i13 << 4) | c1726k.m3776i(4);
                }
                i8 = i13 & 3;
                i9 = i13 < 4 ? width : i13 >> 2;
                int min = Math.min(i9, width - i12);
                if (min > 0) {
                    int i15 = i11 + min;
                    Arrays.fill(iArr, i11, i15, this.f43943a[i8]);
                    i12 += min;
                    i11 = i15;
                }
            } while (i12 < width);
            i10 += 2;
            if (i10 >= height) {
                return;
            }
            i11 = i10 * width;
            c1726k.m3770c();
        }
    }
}
