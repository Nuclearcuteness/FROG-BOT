package p334m1;

import android.graphics.Path;
import android.util.Log;
import p248c5.AbstractC6537b;

/* renamed from: m1.d */
/* loaded from: classes3.dex */
public final class C10112d {

    /* renamed from: a */
    public char f43295a;

    /* renamed from: b */
    public final float[] f43296b;

    public C10112d(char c6, float[] fArr) {
        this.f43295a = c6;
        this.f43296b = fArr;
    }

    /* renamed from: a */
    public static void m16175a(Path path, float f8, float f9, float f10, float f11, float f12, float f13, float f14, boolean z8, boolean z9) {
        double d8;
        double d9;
        double radians = Math.toRadians(f14);
        double cos = Math.cos(radians);
        double sin = Math.sin(radians);
        double d10 = f8;
        double d11 = f9;
        double d12 = f12;
        double d13 = ((d11 * sin) + (d10 * cos)) / d12;
        double d14 = f13;
        double d15 = ((d11 * cos) + ((-f8) * sin)) / d14;
        double d16 = f11;
        double d17 = ((d16 * sin) + (f10 * cos)) / d12;
        double d18 = ((d16 * cos) + ((-f10) * sin)) / d14;
        double d19 = d13 - d17;
        double d20 = d15 - d18;
        double d21 = (d13 + d17) / 2.0d;
        double d22 = (d15 + d18) / 2.0d;
        double d23 = (d20 * d20) + (d19 * d19);
        if (d23 == 0.0d) {
            Log.w("PathParser", " Points are coincident");
            return;
        }
        double d24 = (1.0d / d23) - 0.25d;
        if (d24 < 0.0d) {
            Log.w("PathParser", "Points are too far apart " + d23);
            float sqrt = (float) (Math.sqrt(d23) / 1.99999d);
            m16175a(path, f8, f9, f10, f11, f12 * sqrt, sqrt * f13, f14, z8, z9);
            return;
        }
        double sqrt2 = Math.sqrt(d24);
        double d25 = sqrt2 * d19;
        double d26 = sqrt2 * d20;
        if (z8 == z9) {
            d8 = d21 - d26;
            d9 = d22 + d25;
        } else {
            d8 = d21 + d26;
            d9 = d22 - d25;
        }
        double atan2 = Math.atan2(d15 - d9, d13 - d8);
        double atan22 = Math.atan2(d18 - d9, d17 - d8) - atan2;
        if (z9 != (atan22 >= 0.0d)) {
            atan22 = atan22 > 0.0d ? atan22 - 6.283185307179586d : atan22 + 6.283185307179586d;
        }
        double d27 = d8 * d12;
        double d28 = d9 * d14;
        double d29 = (d27 * cos) - (d28 * sin);
        double d30 = (d28 * cos) + (d27 * sin);
        int ceil = (int) Math.ceil(Math.abs((atan22 * 4.0d) / 3.141592653589793d));
        double cos2 = Math.cos(radians);
        double sin2 = Math.sin(radians);
        double cos3 = Math.cos(atan2);
        double sin3 = Math.sin(atan2);
        double d31 = d11;
        double d32 = -d12;
        double d33 = d32 * cos2;
        double d34 = d14 * sin2;
        double d35 = (d33 * sin3) - (d34 * cos3);
        double d36 = d32 * sin2;
        double d37 = d14 * cos2;
        double d38 = (cos3 * d37) + (sin3 * d36);
        double d39 = atan22 / ceil;
        double d40 = atan2;
        int i8 = 0;
        while (i8 < ceil) {
            double d41 = d40 + d39;
            double sin4 = Math.sin(d41);
            double cos4 = Math.cos(d41);
            int i9 = ceil;
            double d42 = (((d12 * cos2) * cos4) + d29) - (d34 * sin4);
            double d43 = d36;
            double d44 = (d37 * sin4) + (d12 * sin2 * cos4) + d30;
            double d45 = (d33 * sin4) - (d34 * cos4);
            double d46 = (cos4 * d37) + (sin4 * d43);
            double d47 = d41 - d40;
            double tan = Math.tan(d47 / 2.0d);
            double sqrt3 = ((Math.sqrt(((tan * 3.0d) * tan) + 4.0d) - 1.0d) * Math.sin(d47)) / 3.0d;
            path.rLineTo(0.0f, 0.0f);
            path.cubicTo((float) ((d35 * sqrt3) + d10), (float) ((d38 * sqrt3) + d31), (float) (d42 - (sqrt3 * d45)), (float) (d44 - (sqrt3 * d46)), (float) d42, (float) d44);
            i8++;
            d10 = d42;
            d31 = d44;
            d29 = d29;
            d40 = d41;
            cos2 = cos2;
            d38 = d46;
            d35 = d45;
            ceil = i9;
            d39 = d39;
            d36 = d43;
        }
    }

    /* renamed from: b */
    public static void m16176b(C10112d[] c10112dArr, Path path) {
        int i8;
        int i9;
        C10112d c10112d;
        int i10;
        char c6;
        float f8;
        float f9;
        float f10;
        float f11;
        C10112d c10112d2;
        boolean z8;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        float f18;
        float f19;
        Path path2 = path;
        float[] fArr = new float[6];
        int length = c10112dArr.length;
        char c8 = 'm';
        char c9 = 0;
        char c10 = 'm';
        int i11 = 0;
        while (i11 < length) {
            C10112d c10112d3 = c10112dArr[i11];
            char c11 = c10112d3.f43295a;
            float f20 = fArr[c9];
            float f21 = fArr[1];
            float f22 = fArr[2];
            float f23 = fArr[3];
            float f24 = fArr[4];
            float f25 = fArr[5];
            switch (c11) {
                case 'A':
                case 'a':
                    i8 = 7;
                    break;
                case 'C':
                case 'c':
                    i8 = 6;
                    break;
                case 'H':
                case 'V':
                case 'h':
                case 'v':
                    i8 = 1;
                    break;
                case 'Q':
                case 'S':
                case 'q':
                case 's':
                    i8 = 4;
                    break;
                case 'Z':
                case 'z':
                    path2.close();
                    path2.moveTo(f24, f25);
                    f20 = f24;
                    f22 = f20;
                    f21 = f25;
                    f23 = f21;
                default:
                    i8 = 2;
                    break;
            }
            float f26 = f21;
            float f27 = f24;
            float f28 = f25;
            float f29 = f20;
            int i12 = 0;
            while (true) {
                float[] fArr2 = c10112d3.f43296b;
                if (i12 < fArr2.length) {
                    if (c11 == 'A') {
                        i9 = i12;
                        c10112d = c10112d3;
                        float f30 = f29;
                        float f31 = f26;
                        i10 = i11;
                        c6 = c11;
                        int i13 = i9 + 5;
                        int i14 = i9 + 6;
                        m16175a(path, f30, f31, fArr2[i13], fArr2[i14], fArr2[i9], fArr2[i9 + 1], fArr2[i9 + 2], fArr2[i9 + 3] != 0.0f, fArr2[i9 + 4] != 0.0f);
                        f22 = fArr2[i13];
                        f8 = fArr2[i14];
                        f23 = f8;
                        f9 = f22;
                    } else if (c11 == 'C') {
                        i9 = i12;
                        i10 = i11;
                        c10112d = c10112d3;
                        c6 = c11;
                        int i15 = i9 + 2;
                        int i16 = i9 + 3;
                        int i17 = i9 + 4;
                        int i18 = i9 + 5;
                        path2.cubicTo(fArr2[i9], fArr2[i9 + 1], fArr2[i15], fArr2[i16], fArr2[i17], fArr2[i18]);
                        float f32 = fArr2[i17];
                        float f33 = fArr2[i18];
                        f22 = fArr2[i15];
                        f23 = fArr2[i16];
                        f8 = f33;
                        f9 = f32;
                    } else if (c11 != 'H') {
                        if (c11 == 'Q') {
                            i9 = i12;
                            i10 = i11;
                            c10112d = c10112d3;
                            c6 = c11;
                            int i19 = i9 + 1;
                            int i20 = i9 + 2;
                            int i21 = i9 + 3;
                            path2.quadTo(fArr2[i9], fArr2[i19], fArr2[i20], fArr2[i21]);
                            f10 = fArr2[i9];
                            float f34 = fArr2[i19];
                            f11 = fArr2[i20];
                            f23 = f34;
                            f8 = fArr2[i21];
                        } else if (c11 == 'V') {
                            i9 = i12;
                            i10 = i11;
                            c10112d = c10112d3;
                            f9 = f29;
                            c6 = c11;
                            path2.lineTo(f9, fArr2[i9]);
                            f8 = fArr2[i9];
                        } else if (c11 != 'a') {
                            if (c11 == 'c') {
                                i9 = i12;
                                int i22 = i9 + 2;
                                int i23 = i9 + 3;
                                int i24 = i9 + 4;
                                int i25 = i9 + 5;
                                path2.rCubicTo(fArr2[i9], fArr2[i9 + 1], fArr2[i22], fArr2[i23], fArr2[i24], fArr2[i25]);
                                float f35 = fArr2[i22] + f29;
                                float f36 = f26 + fArr2[i23];
                                f29 += fArr2[i24];
                                f26 += fArr2[i25];
                                f22 = f35;
                                f23 = f36;
                            } else if (c11 != 'h') {
                                if (c11 != 'q') {
                                    if (c11 != 'v') {
                                        if (c11 == 'L') {
                                            i9 = i12;
                                            int i26 = i9 + 1;
                                            path2.lineTo(fArr2[i9], fArr2[i26]);
                                            f9 = fArr2[i9];
                                            f8 = fArr2[i26];
                                        } else if (c11 == 'M') {
                                            i9 = i12;
                                            f9 = fArr2[i9];
                                            f8 = fArr2[i9 + 1];
                                            if (i9 > 0) {
                                                path2.lineTo(f9, f8);
                                            } else {
                                                path2.moveTo(f9, f8);
                                                f27 = f9;
                                                f28 = f8;
                                            }
                                        } else if (c11 == 'S') {
                                            i9 = i12;
                                            if (c10 == 'c' || c10 == 's' || c10 == 'C' || c10 == 'S') {
                                                f29 = (f29 * 2.0f) - f22;
                                                f26 = (f26 * 2.0f) - f23;
                                            }
                                            float f37 = f29;
                                            float f38 = f26;
                                            int i27 = i9 + 1;
                                            int i28 = i9 + 2;
                                            int i29 = i9 + 3;
                                            path2.cubicTo(f37, f38, fArr2[i9], fArr2[i27], fArr2[i28], fArr2[i29]);
                                            f10 = fArr2[i9];
                                            float f39 = fArr2[i27];
                                            f11 = fArr2[i28];
                                            f23 = f39;
                                            f8 = fArr2[i29];
                                            i10 = i11;
                                            c10112d = c10112d3;
                                            c6 = c11;
                                        } else if (c11 == 'T') {
                                            i9 = i12;
                                            if (c10 == 'q' || c10 == 't' || c10 == 'Q' || c10 == 'T') {
                                                f29 = (f29 * 2.0f) - f22;
                                                f26 = (f26 * 2.0f) - f23;
                                            }
                                            float f40 = f26;
                                            float f41 = fArr2[i9];
                                            int i30 = i9 + 1;
                                            path2.quadTo(f29, f40, f41, fArr2[i30]);
                                            f23 = f40;
                                            f9 = fArr2[i9];
                                            f8 = fArr2[i30];
                                            i10 = i11;
                                            c10112d = c10112d3;
                                            f22 = f29;
                                            c6 = c11;
                                        } else if (c11 == 'l') {
                                            i9 = i12;
                                            int i31 = i9 + 1;
                                            path2.rLineTo(fArr2[i9], fArr2[i31]);
                                            f29 += fArr2[i9];
                                            f15 = fArr2[i31];
                                        } else if (c11 == c8) {
                                            i9 = i12;
                                            float f42 = fArr2[i9];
                                            f29 += f42;
                                            float f43 = fArr2[i9 + 1];
                                            f26 += f43;
                                            if (i9 > 0) {
                                                path2.rLineTo(f42, f43);
                                            } else {
                                                path2.rMoveTo(f42, f43);
                                                c10112d = c10112d3;
                                                f9 = f29;
                                                f27 = f9;
                                                f8 = f26;
                                                f28 = f8;
                                                i10 = i11;
                                                c6 = c11;
                                            }
                                        } else if (c11 == 's') {
                                            if (c10 == 'c' || c10 == 's' || c10 == 'C' || c10 == 'S') {
                                                f16 = f26 - f23;
                                                f17 = f29 - f22;
                                            } else {
                                                f17 = 0.0f;
                                                f16 = 0.0f;
                                            }
                                            int i32 = i12 + 1;
                                            int i33 = i12 + 2;
                                            int i34 = i12 + 3;
                                            i9 = i12;
                                            path2.rCubicTo(f17, f16, fArr2[i12], fArr2[i32], fArr2[i33], fArr2[i34]);
                                            f12 = fArr2[i9] + f29;
                                            f13 = f26 + fArr2[i32];
                                            f29 += fArr2[i33];
                                            f14 = fArr2[i34];
                                        } else if (c11 != 't') {
                                            i9 = i12;
                                        } else {
                                            if (c10 == 'q' || c10 == 't' || c10 == 'Q' || c10 == 'T') {
                                                f18 = f29 - f22;
                                                f19 = f26 - f23;
                                            } else {
                                                f19 = 0.0f;
                                                f18 = 0.0f;
                                            }
                                            int i35 = i12 + 1;
                                            path2.rQuadTo(f18, f19, fArr2[i12], fArr2[i35]);
                                            float f44 = f18 + f29;
                                            float f45 = f26 + f19;
                                            float f46 = f29 + fArr2[i12];
                                            f26 += fArr2[i35];
                                            f23 = f45;
                                            i9 = i12;
                                            c10112d = c10112d3;
                                            f9 = f46;
                                            f22 = f44;
                                            f8 = f26;
                                            i10 = i11;
                                            c6 = c11;
                                        }
                                        i10 = i11;
                                        c10112d = c10112d3;
                                        c6 = c11;
                                    } else {
                                        i9 = i12;
                                        path2.rLineTo(0.0f, fArr2[i9]);
                                        f15 = fArr2[i9];
                                    }
                                    f26 += f15;
                                } else {
                                    i9 = i12;
                                    int i36 = i9 + 1;
                                    int i37 = i9 + 2;
                                    int i38 = i9 + 3;
                                    path2.rQuadTo(fArr2[i9], fArr2[i36], fArr2[i37], fArr2[i38]);
                                    f12 = fArr2[i9] + f29;
                                    f13 = f26 + fArr2[i36];
                                    f29 += fArr2[i37];
                                    f14 = fArr2[i38];
                                }
                                f26 += f14;
                                f22 = f12;
                                f23 = f13;
                            } else {
                                i9 = i12;
                                path2.rLineTo(fArr2[i9], 0.0f);
                                f29 += fArr2[i9];
                            }
                            c10112d = c10112d3;
                            f9 = f29;
                            f8 = f26;
                            i10 = i11;
                            c6 = c11;
                        } else {
                            i9 = i12;
                            int i39 = i9 + 5;
                            float f47 = fArr2[i39] + f29;
                            int i40 = i9 + 6;
                            float f48 = fArr2[i40] + f26;
                            float f49 = fArr2[i9];
                            float f50 = fArr2[i9 + 1];
                            float f51 = fArr2[i9 + 2];
                            if (fArr2[i9 + 3] != 0.0f) {
                                c10112d2 = c10112d3;
                                z8 = true;
                            } else {
                                c10112d2 = c10112d3;
                                z8 = false;
                            }
                            c10112d = c10112d2;
                            float f52 = f29;
                            c6 = c11;
                            float f53 = f26;
                            i10 = i11;
                            m16175a(path, f52, f53, f47, f48, f49, f50, f51, z8, fArr2[i9 + 4] != 0.0f);
                            f9 = f52 + fArr2[i39];
                            f8 = f53 + fArr2[i40];
                            f22 = f9;
                            f23 = f8;
                        }
                        f22 = f10;
                        f9 = f11;
                    } else {
                        i9 = i12;
                        c10112d = c10112d3;
                        c6 = c11;
                        f8 = f26;
                        i10 = i11;
                        path2.lineTo(fArr2[i9], f8);
                        f9 = fArr2[i9];
                    }
                    c11 = c6;
                    c10112d3 = c10112d;
                    i11 = i10;
                    c8 = 'm';
                    f29 = f9;
                    f26 = f8;
                    c10 = c11;
                    i12 = i9 + i8;
                    path2 = path;
                }
            }
            fArr[0] = f29;
            fArr[1] = f26;
            fArr[2] = f22;
            fArr[3] = f23;
            fArr[4] = f27;
            fArr[5] = f28;
            c10 = c10112d3.f43295a;
            i11++;
            path2 = path;
            c8 = 'm';
            c9 = 0;
        }
    }

    public C10112d(C10112d c10112d) {
        this.f43295a = c10112d.f43295a;
        float[] fArr = c10112d.f43296b;
        this.f43296b = AbstractC6537b.m11518w(fArr, fArr.length);
    }
}
