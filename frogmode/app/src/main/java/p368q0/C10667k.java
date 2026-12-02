package p368q0;

import p359p0.AbstractC10513V;

/* renamed from: q0.k */
/* loaded from: classes.dex */
public final class C10667k extends AbstractC10659c {

    /* renamed from: d */
    public final /* synthetic */ int f45451d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C10667k(int i8, int i9, long j8, String str) {
        super(str, j8, i8);
        this.f45451d = i9;
    }

    @Override // p368q0.AbstractC10659c
    /* renamed from: a */
    public final float mo17152a(int i8) {
        switch (this.f45451d) {
            case 0:
                return i8 == 0 ? 100.0f : 128.0f;
            default:
                return 2.0f;
        }
    }

    @Override // p368q0.AbstractC10659c
    /* renamed from: b */
    public final float mo17153b(int i8) {
        switch (this.f45451d) {
            case 0:
                return i8 == 0 ? 0.0f : -128.0f;
            default:
                return -2.0f;
        }
    }

    @Override // p368q0.AbstractC10659c
    /* renamed from: d */
    public final long mo17155d(float f8, float f9, float f10) {
        switch (this.f45451d) {
            case 0:
                if (f8 < 0.0f) {
                    f8 = 0.0f;
                }
                if (f8 > 100.0f) {
                    f8 = 100.0f;
                }
                if (f9 < -128.0f) {
                    f9 = -128.0f;
                }
                if (f9 > 128.0f) {
                    f9 = 128.0f;
                }
                float f11 = (f8 + 16.0f) / 116.0f;
                float f12 = (f9 * 0.002f) + f11;
                float f13 = f12 > 0.20689656f ? f12 * f12 * f12 : (f12 - 0.13793103f) * 0.12841855f;
                float f14 = f11 > 0.20689656f ? f11 * f11 * f11 : (f11 - 0.13793103f) * 0.12841855f;
                float f15 = f13 * AbstractC10666j.f45450e[0];
                return (Float.floatToRawIntBits(f14 * r5[1]) & 4294967295L) | (Float.floatToRawIntBits(f15) << 32);
            default:
                if (f8 < -2.0f) {
                    f8 = -2.0f;
                }
                if (f8 > 2.0f) {
                    f8 = 2.0f;
                }
                if (f9 < -2.0f) {
                    f9 = -2.0f;
                }
                return (Float.floatToRawIntBits(f8) << 32) | (Float.floatToRawIntBits(f9 <= 2.0f ? f9 : 2.0f) & 4294967295L);
        }
    }

    @Override // p368q0.AbstractC10659c
    /* renamed from: e */
    public final float mo17156e(float f8, float f9, float f10) {
        switch (this.f45451d) {
            case 0:
                if (f8 < 0.0f) {
                    f8 = 0.0f;
                }
                if (f8 > 100.0f) {
                    f8 = 100.0f;
                }
                if (f10 < -128.0f) {
                    f10 = -128.0f;
                }
                if (f10 > 128.0f) {
                    f10 = 128.0f;
                }
                float f11 = ((f8 + 16.0f) / 116.0f) - (f10 * 0.005f);
                return (f11 > 0.20689656f ? f11 * f11 * f11 : 0.12841855f * (f11 - 0.13793103f)) * AbstractC10666j.f45450e[2];
            default:
                if (f10 < -2.0f) {
                    f10 = -2.0f;
                }
                if (f10 > 2.0f) {
                    return 2.0f;
                }
                return f10;
        }
    }

    @Override // p368q0.AbstractC10659c
    /* renamed from: f */
    public final long mo17157f(float f8, float f9, float f10, float f11, AbstractC10659c abstractC10659c) {
        switch (this.f45451d) {
            case 0:
                float[] fArr = AbstractC10666j.f45450e;
                float f12 = f8 / fArr[0];
                float f13 = f9 / fArr[1];
                float f14 = f10 / fArr[2];
                float cbrt = f12 > 0.008856452f ? (float) Math.cbrt(f12) : (f12 * 7.787037f) + 0.13793103f;
                float cbrt2 = f13 > 0.008856452f ? (float) Math.cbrt(f13) : (f13 * 7.787037f) + 0.13793103f;
                float f15 = (116.0f * cbrt2) - 16.0f;
                float f16 = (cbrt - cbrt2) * 500.0f;
                float cbrt3 = (cbrt2 - (f14 > 0.008856452f ? (float) Math.cbrt(f14) : (f14 * 7.787037f) + 0.13793103f)) * 200.0f;
                if (f15 < 0.0f) {
                    f15 = 0.0f;
                }
                if (f15 > 100.0f) {
                    f15 = 100.0f;
                }
                if (f16 < -128.0f) {
                    f16 = -128.0f;
                }
                if (f16 > 128.0f) {
                    f16 = 128.0f;
                }
                if (cbrt3 < -128.0f) {
                    cbrt3 = -128.0f;
                }
                return AbstractC10513V.m16892b(f15, f16, cbrt3 <= 128.0f ? cbrt3 : 128.0f, f11, abstractC10659c);
            default:
                if (f8 < -2.0f) {
                    f8 = -2.0f;
                }
                if (f8 > 2.0f) {
                    f8 = 2.0f;
                }
                if (f9 < -2.0f) {
                    f9 = -2.0f;
                }
                if (f9 > 2.0f) {
                    f9 = 2.0f;
                }
                if (f10 < -2.0f) {
                    f10 = -2.0f;
                }
                return AbstractC10513V.m16892b(f8, f9, f10 <= 2.0f ? f10 : 2.0f, f11, abstractC10659c);
        }
    }
}
