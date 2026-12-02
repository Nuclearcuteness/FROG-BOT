package p334m1;

import android.graphics.Color;

/* renamed from: m1.a */
/* loaded from: classes3.dex */
public abstract class AbstractC10109a {

    /* renamed from: a */
    public static final ThreadLocal f43288a = new ThreadLocal();

    /* renamed from: a */
    public static void m16162a(int i8, int i9, int i10, float[] fArr) {
        float f8;
        float abs;
        float f9 = i8 / 255.0f;
        float f10 = i9 / 255.0f;
        float f11 = i10 / 255.0f;
        float max = Math.max(f9, Math.max(f10, f11));
        float min = Math.min(f9, Math.min(f10, f11));
        float f12 = max - min;
        float f13 = (max + min) / 2.0f;
        if (max == min) {
            f8 = 0.0f;
            abs = 0.0f;
        } else {
            f8 = max == f9 ? ((f10 - f11) / f12) % 6.0f : max == f10 ? ((f11 - f9) / f12) + 2.0f : 4.0f + ((f9 - f10) / f12);
            abs = f12 / (1.0f - Math.abs((2.0f * f13) - 1.0f));
        }
        float f14 = (f8 * 60.0f) % 360.0f;
        if (f14 < 0.0f) {
            f14 += 360.0f;
        }
        fArr[0] = f14 < 0.0f ? 0.0f : Math.min(f14, 360.0f);
        fArr[1] = abs < 0.0f ? 0.0f : Math.min(abs, 1.0f);
        fArr[2] = f13 >= 0.0f ? Math.min(f13, 1.0f) : 0.0f;
    }

    /* renamed from: b */
    public static int m16163b(double d8, double d9, double d10) {
        double d11 = (((-0.4986d) * d10) + (((-1.5372d) * d9) + (3.2406d * d8))) / 100.0d;
        double d12 = ((0.0415d * d10) + ((1.8758d * d9) + ((-0.9689d) * d8))) / 100.0d;
        double d13 = ((1.057d * d10) + (((-0.204d) * d9) + (0.0557d * d8))) / 100.0d;
        double pow = d11 > 0.0031308d ? (Math.pow(d11, 0.4166666666666667d) * 1.055d) - 0.055d : d11 * 12.92d;
        double pow2 = d12 > 0.0031308d ? (Math.pow(d12, 0.4166666666666667d) * 1.055d) - 0.055d : d12 * 12.92d;
        double pow3 = d13 > 0.0031308d ? (Math.pow(d13, 0.4166666666666667d) * 1.055d) - 0.055d : 12.92d * d13;
        int round = (int) Math.round(pow * 255.0d);
        int min = round < 0 ? 0 : Math.min(round, 255);
        int round2 = (int) Math.round(pow2 * 255.0d);
        int min2 = round2 < 0 ? 0 : Math.min(round2, 255);
        int round3 = (int) Math.round(pow3 * 255.0d);
        return Color.rgb(min, min2, round3 >= 0 ? Math.min(round3, 255) : 0);
    }

    /* renamed from: c */
    public static double m16164c(int i8, int i9) {
        if (Color.alpha(i9) != 255) {
            throw new IllegalArgumentException("background can not be translucent: #" + Integer.toHexString(i9));
        }
        if (Color.alpha(i8) < 255) {
            i8 = m16167f(i8, i9);
        }
        double m16165d = m16165d(i8) + 0.05d;
        double m16165d2 = m16165d(i9) + 0.05d;
        return Math.max(m16165d, m16165d2) / Math.min(m16165d, m16165d2);
    }

    /* renamed from: d */
    public static double m16165d(int i8) {
        ThreadLocal threadLocal = f43288a;
        double[] dArr = (double[]) threadLocal.get();
        if (dArr == null) {
            dArr = new double[3];
            threadLocal.set(dArr);
        }
        int red = Color.red(i8);
        int green = Color.green(i8);
        int blue = Color.blue(i8);
        if (dArr.length != 3) {
            throw new IllegalArgumentException("outXyz must have a length of 3.");
        }
        double d8 = red / 255.0d;
        double pow = d8 < 0.04045d ? d8 / 12.92d : Math.pow((d8 + 0.055d) / 1.055d, 2.4d);
        double d9 = green / 255.0d;
        double pow2 = d9 < 0.04045d ? d9 / 12.92d : Math.pow((d9 + 0.055d) / 1.055d, 2.4d);
        double d10 = blue / 255.0d;
        double pow3 = d10 < 0.04045d ? d10 / 12.92d : Math.pow((d10 + 0.055d) / 1.055d, 2.4d);
        dArr[0] = ((0.1805d * pow3) + (0.3576d * pow2) + (0.4124d * pow)) * 100.0d;
        double d11 = ((0.0722d * pow3) + (0.7152d * pow2) + (0.2126d * pow)) * 100.0d;
        dArr[1] = d11;
        dArr[2] = ((pow3 * 0.9505d) + (pow2 * 0.1192d) + (pow * 0.0193d)) * 100.0d;
        return d11 / 100.0d;
    }

    /* renamed from: e */
    public static int m16166e(float f8, int i8, int i9) {
        int i10 = 255;
        if (Color.alpha(i9) != 255) {
            throw new IllegalArgumentException("background can not be translucent: #" + Integer.toHexString(i9));
        }
        double d8 = f8;
        if (m16164c(m16169h(i8, 255), i9) < d8) {
            return -1;
        }
        int i11 = 0;
        for (int i12 = 0; i12 <= 10 && i10 - i11 > 1; i12++) {
            int i13 = (i11 + i10) / 2;
            if (m16164c(m16169h(i8, i13), i9) < d8) {
                i11 = i13;
            } else {
                i10 = i13;
            }
        }
        return i10;
    }

    /* renamed from: f */
    public static int m16167f(int i8, int i9) {
        int alpha = Color.alpha(i9);
        int alpha2 = Color.alpha(i8);
        int i10 = 255 - (((255 - alpha2) * (255 - alpha)) / 255);
        return Color.argb(i10, m16168g(Color.red(i8), alpha2, Color.red(i9), alpha, i10), m16168g(Color.green(i8), alpha2, Color.green(i9), alpha, i10), m16168g(Color.blue(i8), alpha2, Color.blue(i9), alpha, i10));
    }

    /* renamed from: g */
    public static int m16168g(int i8, int i9, int i10, int i11, int i12) {
        if (i12 == 0) {
            return 0;
        }
        return (((255 - i9) * (i10 * i11)) + ((i8 * 255) * i9)) / (i12 * 255);
    }

    /* renamed from: h */
    public static int m16169h(int i8, int i9) {
        if (i9 < 0 || i9 > 255) {
            throw new IllegalArgumentException("alpha must be between 0 and 255.");
        }
        return (i8 & 16777215) | (i9 << 24);
    }
}
