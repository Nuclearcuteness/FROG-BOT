package p368q0;

import java.util.Arrays;
import p016B7.C0385a;
import p195W6.AbstractC5444k;
import p359p0.AbstractC10513V;

/* renamed from: q0.q */
/* loaded from: classes.dex */
public final class C10673q extends AbstractC10659c {

    /* renamed from: r */
    public static final C0385a f45464r = new C0385a(5);

    /* renamed from: d */
    public final C10675s f45465d;

    /* renamed from: e */
    public final float f45466e;

    /* renamed from: f */
    public final float f45467f;

    /* renamed from: g */
    public final C10674r f45468g;

    /* renamed from: h */
    public final float[] f45469h;

    /* renamed from: i */
    public final float[] f45470i;

    /* renamed from: j */
    public final float[] f45471j;

    /* renamed from: k */
    public final InterfaceC10665i f45472k;

    /* renamed from: l */
    public final C10672p f45473l;

    /* renamed from: m */
    public final C10669m f45474m;

    /* renamed from: n */
    public final InterfaceC10665i f45475n;

    /* renamed from: o */
    public final C10672p f45476o;

    /* renamed from: p */
    public final C10669m f45477p;

    /* renamed from: q */
    public final boolean f45478q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0205, code lost:
    
        if (p368q0.AbstractC10666j.m17164f(r1[4] - r1[r28], r1[5] - r1[r29], r10[4], r10[5]) >= 0.0f) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C10673q(String str, float[] fArr, C10675s c10675s, float[] fArr2, InterfaceC10665i interfaceC10665i, InterfaceC10665i interfaceC10665i2, float f8, float f9, C10674r c10674r, int i8) {
        super(str, AbstractC10658b.f45409a, i8);
        float f10;
        char c6;
        char c8;
        float f11;
        boolean z8;
        int i9 = 0;
        int i10 = 1;
        this.f45465d = c10675s;
        this.f45466e = f8;
        this.f45467f = f9;
        this.f45468g = c10674r;
        this.f45472k = interfaceC10665i;
        this.f45473l = new C10672p(this, i10);
        this.f45474m = new C10669m(this, i9);
        this.f45475n = interfaceC10665i2;
        this.f45476o = new C10672p(this, i9);
        this.f45477p = new C10669m(this, i10);
        if (fArr.length != 6 && fArr.length != 9) {
            throw new IllegalArgumentException("The color space's primaries must be defined as an array of 6 floats in xyY or 9 floats in XYZ");
        }
        if (f8 >= f9) {
            throw new IllegalArgumentException("Invalid range: min=" + f8 + ", max=" + f9 + "; min must be strictly < max");
        }
        float[] fArr3 = new float[6];
        if (fArr.length == 9) {
            float f12 = fArr[0];
            float f13 = fArr[1];
            float f14 = f12 + f13 + fArr[2];
            fArr3[0] = f12 / f14;
            fArr3[1] = f13 / f14;
            float f15 = fArr[3];
            float f16 = fArr[4];
            float f17 = f15 + f16 + fArr[5];
            fArr3[2] = f15 / f17;
            fArr3[3] = f16 / f17;
            float f18 = fArr[6];
            float f19 = fArr[7];
            float f20 = f18 + f19 + fArr[8];
            fArr3[4] = f18 / f20;
            fArr3[5] = f19 / f20;
        } else {
            System.arraycopy(fArr, 0, fArr3, 0, 6);
        }
        this.f45469h = fArr3;
        if (fArr2 == null) {
            float f21 = fArr3[0];
            float f22 = fArr3[1];
            float f23 = fArr3[2];
            float f24 = fArr3[3];
            float f25 = fArr3[4];
            float f26 = fArr3[5];
            f10 = 1.0f;
            float f27 = 1;
            float f28 = (f27 - f21) / f22;
            float f29 = (f27 - f23) / f24;
            float f30 = (f27 - f25) / f26;
            c6 = 0;
            float f31 = c10675s.f45486a;
            c8 = 1;
            float f32 = c10675s.f45487b;
            float f33 = (f27 - f31) / f32;
            float f34 = f21 / f22;
            float f35 = (f23 / f24) - f34;
            float f36 = (f31 / f32) - f34;
            float f37 = f29 - f28;
            float f38 = (f25 / f26) - f34;
            float f39 = (((f33 - f28) * f35) - (f36 * f37)) / (((f30 - f28) * f35) - (f37 * f38));
            float f40 = (f36 - (f38 * f39)) / f35;
            float f41 = (1.0f - f40) - f39;
            float f42 = f41 / f22;
            float f43 = f40 / f24;
            float f44 = f39 / f26;
            this.f45470i = new float[]{f42 * f21, f41, ((1.0f - f21) - f22) * f42, f43 * f23, f40, ((1.0f - f23) - f24) * f43, f44 * f25, f39, ((1.0f - f25) - f26) * f44};
        } else {
            f10 = 1.0f;
            c6 = 0;
            c8 = 1;
            if (fArr2.length != 9) {
                throw new IllegalArgumentException("Transform must have 9 entries! Has " + fArr2.length);
            }
            this.f45470i = fArr2;
        }
        this.f45471j = AbstractC10666j.m17165g(this.f45470i);
        float m17160b = AbstractC10666j.m17160b(fArr3);
        float[] fArr4 = C10660d.f45417a;
        if (m17160b / AbstractC10666j.m17160b(C10660d.f45418b) > 0.9f) {
            float[] fArr5 = C10660d.f45417a;
            float f45 = fArr3[c6];
            float f46 = fArr5[c6];
            float f47 = fArr3[c8];
            float f48 = fArr5[c8];
            float f49 = fArr3[2] - fArr5[2];
            float f50 = fArr3[3] - fArr5[3];
            float f51 = fArr3[4];
            float f52 = fArr5[4];
            float f53 = fArr3[5];
            float f54 = fArr5[5];
            f11 = 0.0f;
            float[] fArr6 = new float[6];
            fArr6[c6] = f45 - f46;
            fArr6[c8] = f47 - f48;
            fArr6[2] = f49;
            fArr6[3] = f50;
            fArr6[4] = f51 - f52;
            fArr6[5] = f53 - f54;
            if (AbstractC10666j.m17164f(fArr6[c6], fArr6[c8], f46 - f52, f48 - f54) >= 0.0f) {
                if (AbstractC10666j.m17164f(fArr5[c6] - fArr5[2], fArr5[c8] - fArr5[3], fArr6[c6], fArr6[c8]) >= 0.0f) {
                    if (AbstractC10666j.m17164f(fArr6[2], fArr6[3], fArr5[2] - fArr5[c6], fArr5[3] - fArr5[c8]) >= 0.0f) {
                        if (AbstractC10666j.m17164f(fArr5[2] - fArr5[4], fArr5[3] - fArr5[5], fArr6[2], fArr6[3]) >= 0.0f) {
                            if (AbstractC10666j.m17164f(fArr6[4], fArr6[5], fArr5[4] - fArr5[2], fArr5[5] - fArr5[3]) >= 0.0f) {
                            }
                        }
                    }
                }
            }
        } else {
            f11 = 0.0f;
        }
        int i11 = (f8 > f11 ? 1 : (f8 == f11 ? 0 : -1));
        if (i8 != 0) {
            float[] fArr7 = C10660d.f45417a;
            if (fArr3 != fArr7) {
                for (int i12 = 0; i12 < 6; i12++) {
                    if (Float.compare(fArr3[i12], fArr7[i12]) != 0 && Math.abs(fArr3[i12] - fArr7[i12]) > 0.001f) {
                        break;
                    }
                }
            }
            if (AbstractC10666j.m17162d(c10675s, AbstractC10666j.f45449d) && f8 == f11 && f9 == f10) {
                float[] fArr8 = C10660d.f45417a;
                C10673q c10673q = C10660d.f45419c;
                for (double d8 = 0.0d; d8 <= 1.0d; d8 += 0.00392156862745098d) {
                    if (Math.abs(interfaceC10665i.mo928c(d8) - c10673q.f45472k.mo928c(d8)) <= 0.001d && Math.abs(interfaceC10665i2.mo928c(d8) - c10673q.f45475n.mo928c(d8)) <= 0.001d) {
                    }
                }
            }
            z8 = false;
            this.f45478q = z8;
        }
        z8 = true;
        this.f45478q = z8;
    }

    @Override // p368q0.AbstractC10659c
    /* renamed from: a */
    public final float mo17152a(int i8) {
        return this.f45467f;
    }

    @Override // p368q0.AbstractC10659c
    /* renamed from: b */
    public final float mo17153b(int i8) {
        return this.f45466e;
    }

    @Override // p368q0.AbstractC10659c
    /* renamed from: c */
    public final boolean mo17154c() {
        return this.f45478q;
    }

    @Override // p368q0.AbstractC10659c
    /* renamed from: d */
    public final long mo17155d(float f8, float f9, float f10) {
        double d8 = f8;
        C10669m c10669m = this.f45477p;
        float mo928c = (float) c10669m.mo928c(d8);
        float mo928c2 = (float) c10669m.mo928c(f9);
        float mo928c3 = (float) c10669m.mo928c(f10);
        float[] fArr = this.f45470i;
        float f11 = (fArr[6] * mo928c3) + (fArr[3] * mo928c2) + (fArr[0] * mo928c);
        float f12 = (fArr[7] * mo928c3) + (fArr[4] * mo928c2) + (fArr[1] * mo928c);
        return (Float.floatToRawIntBits(f12) & 4294967295L) | (Float.floatToRawIntBits(f11) << 32);
    }

    @Override // p368q0.AbstractC10659c
    /* renamed from: e */
    public final float mo17156e(float f8, float f9, float f10) {
        double d8 = f8;
        C10669m c10669m = this.f45477p;
        float mo928c = (float) c10669m.mo928c(d8);
        float mo928c2 = (float) c10669m.mo928c(f9);
        float mo928c3 = (float) c10669m.mo928c(f10);
        float[] fArr = this.f45470i;
        return (fArr[8] * mo928c3) + (fArr[5] * mo928c2) + (fArr[2] * mo928c);
    }

    @Override // p368q0.AbstractC10659c
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C10673q.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        C10673q c10673q = (C10673q) obj;
        if (Float.compare(c10673q.f45466e, this.f45466e) != 0 || Float.compare(c10673q.f45467f, this.f45467f) != 0 || !AbstractC5444k.m9023c(this.f45465d, c10673q.f45465d) || !Arrays.equals(this.f45469h, c10673q.f45469h)) {
            return false;
        }
        C10674r c10674r = c10673q.f45468g;
        C10674r c10674r2 = this.f45468g;
        if (c10674r2 != null) {
            return AbstractC5444k.m9023c(c10674r2, c10674r);
        }
        if (c10674r == null) {
            return true;
        }
        if (AbstractC5444k.m9023c(this.f45472k, c10673q.f45472k)) {
            return AbstractC5444k.m9023c(this.f45475n, c10673q.f45475n);
        }
        return false;
    }

    @Override // p368q0.AbstractC10659c
    /* renamed from: f */
    public final long mo17157f(float f8, float f9, float f10, float f11, AbstractC10659c abstractC10659c) {
        float[] fArr = this.f45471j;
        float f12 = (fArr[6] * f10) + (fArr[3] * f9) + (fArr[0] * f8);
        float f13 = (fArr[7] * f10) + (fArr[4] * f9) + (fArr[1] * f8);
        float f14 = (fArr[8] * f10) + (fArr[5] * f9) + (fArr[2] * f8);
        C10669m c10669m = this.f45474m;
        return AbstractC10513V.m16892b((float) c10669m.mo928c(f12), (float) c10669m.mo928c(f13), (float) c10669m.mo928c(f14), f11, abstractC10659c);
    }

    @Override // p368q0.AbstractC10659c
    public final int hashCode() {
        int hashCode = (Arrays.hashCode(this.f45469h) + ((this.f45465d.hashCode() + (super.hashCode() * 31)) * 31)) * 31;
        float f8 = this.f45466e;
        int floatToIntBits = (hashCode + (f8 == 0.0f ? 0 : Float.floatToIntBits(f8))) * 31;
        float f9 = this.f45467f;
        int floatToIntBits2 = (floatToIntBits + (f9 == 0.0f ? 0 : Float.floatToIntBits(f9))) * 31;
        C10674r c10674r = this.f45468g;
        int hashCode2 = floatToIntBits2 + (c10674r != null ? c10674r.hashCode() : 0);
        if (c10674r == null) {
            return this.f45475n.hashCode() + ((this.f45472k.hashCode() + (hashCode2 * 31)) * 31);
        }
        return hashCode2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C10673q(String str, float[] fArr, C10675s c10675s, final C10674r c10674r, int i8) {
        this(str, fArr, c10675s, null, r0, r1, 0.0f, 1.0f, c10674r, i8);
        InterfaceC10665i interfaceC10665i;
        InterfaceC10665i interfaceC10665i2;
        double d8 = c10674r.f45484f;
        double d9 = c10674r.f45485g;
        if (d8 == 0.0d && d9 == 0.0d) {
            final int i9 = 0;
            interfaceC10665i = new InterfaceC10665i() { // from class: q0.o
                @Override // p368q0.InterfaceC10665i
                /* renamed from: c */
                public final double mo928c(double d10) {
                    switch (i9) {
                        case 0:
                            C10674r c10674r2 = c10674r;
                            double d11 = c10674r2.f45483e;
                            double d12 = c10674r2.f45482d;
                            return d10 >= d11 * d12 ? (Math.pow(d10, 1.0d / c10674r2.f45479a) - c10674r2.f45481c) / c10674r2.f45480b : d10 / d12;
                        case 1:
                            C10674r c10674r3 = c10674r;
                            double d13 = c10674r3.f45480b;
                            double d14 = c10674r3.f45483e;
                            double d15 = c10674r3.f45482d;
                            return d10 >= d14 * d15 ? (Math.pow(d10 - c10674r3.f45484f, 1.0d / c10674r3.f45479a) - c10674r3.f45481c) / d13 : (d10 - c10674r3.f45485g) / d15;
                        case 2:
                            C10674r c10674r4 = c10674r;
                            return d10 >= c10674r4.f45483e ? Math.pow((c10674r4.f45480b * d10) + c10674r4.f45481c, c10674r4.f45479a) : d10 * c10674r4.f45482d;
                        default:
                            C10674r c10674r5 = c10674r;
                            double d16 = c10674r5.f45480b;
                            if (d10 >= c10674r5.f45483e) {
                                return Math.pow((d16 * d10) + c10674r5.f45481c, c10674r5.f45479a) + c10674r5.f45484f;
                            }
                            return c10674r5.f45485g + (c10674r5.f45482d * d10);
                    }
                }
            };
        } else {
            final int i10 = 1;
            interfaceC10665i = new InterfaceC10665i() { // from class: q0.o
                @Override // p368q0.InterfaceC10665i
                /* renamed from: c */
                public final double mo928c(double d10) {
                    switch (i10) {
                        case 0:
                            C10674r c10674r2 = c10674r;
                            double d11 = c10674r2.f45483e;
                            double d12 = c10674r2.f45482d;
                            return d10 >= d11 * d12 ? (Math.pow(d10, 1.0d / c10674r2.f45479a) - c10674r2.f45481c) / c10674r2.f45480b : d10 / d12;
                        case 1:
                            C10674r c10674r3 = c10674r;
                            double d13 = c10674r3.f45480b;
                            double d14 = c10674r3.f45483e;
                            double d15 = c10674r3.f45482d;
                            return d10 >= d14 * d15 ? (Math.pow(d10 - c10674r3.f45484f, 1.0d / c10674r3.f45479a) - c10674r3.f45481c) / d13 : (d10 - c10674r3.f45485g) / d15;
                        case 2:
                            C10674r c10674r4 = c10674r;
                            return d10 >= c10674r4.f45483e ? Math.pow((c10674r4.f45480b * d10) + c10674r4.f45481c, c10674r4.f45479a) : d10 * c10674r4.f45482d;
                        default:
                            C10674r c10674r5 = c10674r;
                            double d16 = c10674r5.f45480b;
                            if (d10 >= c10674r5.f45483e) {
                                return Math.pow((d16 * d10) + c10674r5.f45481c, c10674r5.f45479a) + c10674r5.f45484f;
                            }
                            return c10674r5.f45485g + (c10674r5.f45482d * d10);
                    }
                }
            };
        }
        if (d8 == 0.0d && d9 == 0.0d) {
            final int i11 = 2;
            interfaceC10665i2 = new InterfaceC10665i() { // from class: q0.o
                @Override // p368q0.InterfaceC10665i
                /* renamed from: c */
                public final double mo928c(double d10) {
                    switch (i11) {
                        case 0:
                            C10674r c10674r2 = c10674r;
                            double d11 = c10674r2.f45483e;
                            double d12 = c10674r2.f45482d;
                            return d10 >= d11 * d12 ? (Math.pow(d10, 1.0d / c10674r2.f45479a) - c10674r2.f45481c) / c10674r2.f45480b : d10 / d12;
                        case 1:
                            C10674r c10674r3 = c10674r;
                            double d13 = c10674r3.f45480b;
                            double d14 = c10674r3.f45483e;
                            double d15 = c10674r3.f45482d;
                            return d10 >= d14 * d15 ? (Math.pow(d10 - c10674r3.f45484f, 1.0d / c10674r3.f45479a) - c10674r3.f45481c) / d13 : (d10 - c10674r3.f45485g) / d15;
                        case 2:
                            C10674r c10674r4 = c10674r;
                            return d10 >= c10674r4.f45483e ? Math.pow((c10674r4.f45480b * d10) + c10674r4.f45481c, c10674r4.f45479a) : d10 * c10674r4.f45482d;
                        default:
                            C10674r c10674r5 = c10674r;
                            double d16 = c10674r5.f45480b;
                            if (d10 >= c10674r5.f45483e) {
                                return Math.pow((d16 * d10) + c10674r5.f45481c, c10674r5.f45479a) + c10674r5.f45484f;
                            }
                            return c10674r5.f45485g + (c10674r5.f45482d * d10);
                    }
                }
            };
        } else {
            final int i12 = 3;
            interfaceC10665i2 = new InterfaceC10665i() { // from class: q0.o
                @Override // p368q0.InterfaceC10665i
                /* renamed from: c */
                public final double mo928c(double d10) {
                    switch (i12) {
                        case 0:
                            C10674r c10674r2 = c10674r;
                            double d11 = c10674r2.f45483e;
                            double d12 = c10674r2.f45482d;
                            return d10 >= d11 * d12 ? (Math.pow(d10, 1.0d / c10674r2.f45479a) - c10674r2.f45481c) / c10674r2.f45480b : d10 / d12;
                        case 1:
                            C10674r c10674r3 = c10674r;
                            double d13 = c10674r3.f45480b;
                            double d14 = c10674r3.f45483e;
                            double d15 = c10674r3.f45482d;
                            return d10 >= d14 * d15 ? (Math.pow(d10 - c10674r3.f45484f, 1.0d / c10674r3.f45479a) - c10674r3.f45481c) / d13 : (d10 - c10674r3.f45485g) / d15;
                        case 2:
                            C10674r c10674r4 = c10674r;
                            return d10 >= c10674r4.f45483e ? Math.pow((c10674r4.f45480b * d10) + c10674r4.f45481c, c10674r4.f45479a) : d10 * c10674r4.f45482d;
                        default:
                            C10674r c10674r5 = c10674r;
                            double d16 = c10674r5.f45480b;
                            if (d10 >= c10674r5.f45483e) {
                                return Math.pow((d16 * d10) + c10674r5.f45481c, c10674r5.f45479a) + c10674r5.f45484f;
                            }
                            return c10674r5.f45485g + (c10674r5.f45482d * d10);
                    }
                }
            };
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C10673q(String str, float[] fArr, C10675s c10675s, final double d8, float f8, float f9, int i8) {
        this(str, fArr, c10675s, null, r11, r0, f8, f9, new C10674r(d8, 1.0d, 0.0d, 0.0d, 0.0d), i8);
        InterfaceC10665i interfaceC10665i;
        InterfaceC10665i interfaceC10665i2 = f45464r;
        if (d8 == 1.0d) {
            interfaceC10665i = interfaceC10665i2;
        } else {
            final int i9 = 0;
            interfaceC10665i = new InterfaceC10665i() { // from class: q0.n
                @Override // p368q0.InterfaceC10665i
                /* renamed from: c */
                public final double mo928c(double d9) {
                    switch (i9) {
                        case 0:
                            if (d9 < 0.0d) {
                                d9 = 0.0d;
                            }
                            return Math.pow(d9, 1.0d / d8);
                        default:
                            if (d9 < 0.0d) {
                                d9 = 0.0d;
                            }
                            return Math.pow(d9, d8);
                    }
                }
            };
        }
        if (d8 != 1.0d) {
            final int i10 = 1;
            interfaceC10665i2 = new InterfaceC10665i() { // from class: q0.n
                @Override // p368q0.InterfaceC10665i
                /* renamed from: c */
                public final double mo928c(double d9) {
                    switch (i10) {
                        case 0:
                            if (d9 < 0.0d) {
                                d9 = 0.0d;
                            }
                            return Math.pow(d9, 1.0d / d8);
                        default:
                            if (d9 < 0.0d) {
                                d9 = 0.0d;
                            }
                            return Math.pow(d9, d8);
                    }
                }
            };
        }
    }
}
