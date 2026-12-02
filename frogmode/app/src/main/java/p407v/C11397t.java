package p407v;

import java.util.Arrays;
import p358p.C10463l;

/* renamed from: v.t */
/* loaded from: classes3.dex */
public final class C11397t {

    /* renamed from: s */
    public static float[] f48349s;

    /* renamed from: a */
    public final float f48350a;

    /* renamed from: b */
    public final float f48351b;

    /* renamed from: c */
    public final float f48352c;

    /* renamed from: d */
    public final float f48353d;

    /* renamed from: e */
    public final float f48354e;

    /* renamed from: f */
    public final float f48355f;

    /* renamed from: g */
    public final float f48356g;

    /* renamed from: h */
    public float f48357h;

    /* renamed from: i */
    public float f48358i;

    /* renamed from: j */
    public final float[] f48359j;

    /* renamed from: k */
    public final float f48360k;

    /* renamed from: l */
    public final float f48361l;

    /* renamed from: m */
    public final float f48362m;

    /* renamed from: n */
    public final float f48363n;

    /* renamed from: o */
    public final float f48364o;

    /* renamed from: p */
    public final float f48365p;

    /* renamed from: q */
    public final boolean f48366q;

    /* renamed from: r */
    public final boolean f48367r;

    public C11397t(int i8, float f8, float f9, float f10, float f11, float f12, float f13) {
        boolean z8;
        float f14;
        float f15;
        float f16 = f10;
        this.f48350a = f8;
        this.f48351b = f9;
        this.f48352c = f16;
        this.f48353d = f11;
        this.f48354e = f12;
        this.f48355f = f13;
        float f17 = f12 - f16;
        float f18 = f13 - f11;
        boolean z9 = i8 == 1 || (i8 == 4 ? f18 > 0.0f : !(i8 != 5 || f18 >= 0.0f));
        this.f48366q = z9;
        float f19 = f9 - f8;
        float f20 = 1 / f19;
        this.f48360k = f20;
        boolean z10 = 3 == i8;
        if (z10 || Math.abs(f17) < 0.001f || Math.abs(f18) < 0.001f) {
            float hypot = (float) Math.hypot(f18, f17);
            this.f48356g = hypot;
            this.f48365p = hypot * f20;
            this.f48363n = f17 / f19;
            this.f48364o = f18 / f19;
            this.f48359j = new float[101];
            this.f48361l = Float.NaN;
            this.f48362m = Float.NaN;
            z8 = true;
        } else {
            this.f48359j = new float[101];
            this.f48361l = (z9 ? -1 : 1) * f17;
            this.f48362m = f18 * (z9 ? 1 : -1);
            this.f48363n = z9 ? f12 : f16;
            this.f48364o = z9 ? f11 : f13;
            float f21 = f11 - f13;
            int length = C10463l.m16759I().length;
            int i9 = 0;
            float f22 = 0.0f;
            float f23 = 0.0f;
            float f24 = 0.0f;
            while (i9 < length) {
                double radians = (float) Math.toRadians((i9 * 90.0d) / (C10463l.m16759I().length - 1));
                float sin = ((float) Math.sin(radians)) * f17;
                float cos = ((float) Math.cos(radians)) * f21;
                if (i9 > 0) {
                    f14 = f21;
                    f15 = sin;
                    f22 += (float) Math.hypot(sin - f23, cos - f24);
                    C10463l.m16759I()[i9] = f22;
                } else {
                    f14 = f21;
                    f15 = sin;
                }
                i9++;
                f21 = f14;
                f23 = f15;
                f24 = cos;
            }
            this.f48356g = f22;
            int length2 = C10463l.m16759I().length;
            for (int i10 = 0; i10 < length2; i10++) {
                float[] m16759I = C10463l.m16759I();
                m16759I[i10] = m16759I[i10] / f22;
            }
            float[] fArr = this.f48359j;
            int length3 = fArr.length;
            for (int i11 = 0; i11 < length3; i11++) {
                float length4 = i11 / (fArr.length - 1);
                float[] m16759I2 = C10463l.m16759I();
                int binarySearch = Arrays.binarySearch(m16759I2, 0, m16759I2.length, length4);
                if (binarySearch >= 0) {
                    fArr[i11] = binarySearch / (C10463l.m16759I().length - 1);
                } else if (binarySearch == -1) {
                    fArr[i11] = 0.0f;
                } else {
                    int i12 = -binarySearch;
                    int i13 = i12 - 2;
                    fArr[i11] = (((length4 - C10463l.m16759I()[i13]) / (C10463l.m16759I()[i12 - 1] - C10463l.m16759I()[i13])) + i13) / (C10463l.m16759I().length - 1);
                }
            }
            this.f48365p = this.f48356g * this.f48360k;
            z8 = z10;
        }
        this.f48367r = z8;
    }

    /* renamed from: a */
    public final float m18622a() {
        float f8 = this.f48361l * this.f48358i;
        float hypot = this.f48365p / ((float) Math.hypot(f8, (-this.f48362m) * this.f48357h));
        return this.f48366q ? (-f8) * hypot : f8 * hypot;
    }

    /* renamed from: b */
    public final float m18623b() {
        float f8 = this.f48361l * this.f48358i;
        float f9 = (-this.f48362m) * this.f48357h;
        float hypot = this.f48365p / ((float) Math.hypot(f8, f9));
        return this.f48366q ? (-f9) * hypot : f9 * hypot;
    }

    /* renamed from: c */
    public final void m18624c(float f8) {
        float f9 = (this.f48366q ? this.f48351b - f8 : f8 - this.f48350a) * this.f48360k;
        float f10 = 0.0f;
        if (f9 > 0.0f) {
            f10 = 1.0f;
            if (f9 < 1.0f) {
                float[] fArr = this.f48359j;
                float length = f9 * (fArr.length - 1);
                int i8 = (int) length;
                float f11 = fArr[i8];
                f10 = ((fArr[i8 + 1] - f11) * (length - i8)) + f11;
            }
        }
        double d8 = f10 * 1.5707964f;
        this.f48357h = (float) Math.sin(d8);
        this.f48358i = (float) Math.cos(d8);
    }
}
