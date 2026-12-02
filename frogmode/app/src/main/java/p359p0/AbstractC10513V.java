package p359p0;

import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.os.Build;
import android.util.DisplayMetrics;
import com.google.android.gms.internal.cast.AbstractC6569A;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p041E6.C0907f;
import p050F6.AbstractC1148q;
import p100L4.C2792A;
import p129P.AbstractC3489c;
import p195W6.AbstractC5444k;
import p316k1.AbstractC8970b;
import p333m0.AbstractC10102f;
import p350o0.AbstractC10331a;
import p350o0.C10334d;
import p350o0.C10335e;
import p368q0.AbstractC10658b;
import p368q0.AbstractC10659c;
import p368q0.C10660d;
import p368q0.C10668l;
import p368q0.C10669m;
import p368q0.C10673q;
import p377r0.C10745g;
import p377r0.InterfaceC10742d;
import p407v.AbstractC11375i;

/* renamed from: p0.V */
/* loaded from: classes.dex */
public abstract class AbstractC10513V {

    /* renamed from: a */
    public static final C2792A f44630a = new C2792A(25);

    /* renamed from: b */
    public static Method f44631b;

    /* renamed from: c */
    public static Method f44632c;

    /* renamed from: d */
    public static boolean f44633d;

    /* renamed from: A */
    public static final void m16880A(Matrix matrix, float[] fArr) {
        float f8 = fArr[0];
        float f9 = fArr[1];
        float f10 = fArr[2];
        float f11 = fArr[3];
        float f12 = fArr[4];
        float f13 = fArr[5];
        float f14 = fArr[6];
        float f15 = fArr[7];
        float f16 = fArr[8];
        float f17 = fArr[12];
        float f18 = fArr[13];
        float f19 = fArr[15];
        fArr[0] = f8;
        fArr[1] = f12;
        fArr[2] = f17;
        fArr[3] = f9;
        fArr[4] = f13;
        fArr[5] = f18;
        fArr[6] = f11;
        fArr[7] = f15;
        fArr[8] = f19;
        matrix.setValues(fArr);
        fArr[0] = f8;
        fArr[1] = f9;
        fArr[2] = f10;
        fArr[3] = f11;
        fArr[4] = f12;
        fArr[5] = f13;
        fArr[6] = f14;
        fArr[7] = f15;
        fArr[8] = f16;
    }

    /* renamed from: B */
    public static final void m16881B(Matrix matrix, float[] fArr) {
        matrix.getValues(fArr);
        float f8 = fArr[0];
        float f9 = fArr[1];
        float f10 = fArr[2];
        float f11 = fArr[3];
        float f12 = fArr[4];
        float f13 = fArr[5];
        float f14 = fArr[6];
        float f15 = fArr[7];
        float f16 = fArr[8];
        fArr[0] = f8;
        fArr[1] = f11;
        fArr[2] = 0.0f;
        fArr[3] = f14;
        fArr[4] = f9;
        fArr[5] = f12;
        fArr[6] = 0.0f;
        fArr[7] = f15;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        fArr[10] = 1.0f;
        fArr[11] = 0.0f;
        fArr[12] = f10;
        fArr[13] = f13;
        fArr[14] = 0.0f;
        fArr[15] = f16;
    }

    /* renamed from: C */
    public static final BlendMode m16882C(int i8) {
        BlendMode blendMode;
        BlendMode blendMode2;
        BlendMode blendMode3;
        BlendMode blendMode4;
        BlendMode blendMode5;
        BlendMode blendMode6;
        BlendMode blendMode7;
        BlendMode blendMode8;
        BlendMode blendMode9;
        BlendMode blendMode10;
        BlendMode blendMode11;
        BlendMode blendMode12;
        BlendMode blendMode13;
        BlendMode blendMode14;
        BlendMode blendMode15;
        BlendMode blendMode16;
        BlendMode blendMode17;
        BlendMode blendMode18;
        BlendMode blendMode19;
        BlendMode blendMode20;
        BlendMode blendMode21;
        BlendMode blendMode22;
        BlendMode blendMode23;
        BlendMode blendMode24;
        BlendMode blendMode25;
        BlendMode blendMode26;
        BlendMode blendMode27;
        BlendMode blendMode28;
        BlendMode blendMode29;
        BlendMode blendMode30;
        if (i8 == 0) {
            blendMode30 = BlendMode.CLEAR;
            return blendMode30;
        }
        if (i8 == 1) {
            blendMode29 = BlendMode.SRC;
            return blendMode29;
        }
        if (i8 == 2) {
            blendMode28 = BlendMode.DST;
            return blendMode28;
        }
        if (i8 == 3) {
            blendMode27 = BlendMode.SRC_OVER;
            return blendMode27;
        }
        if (i8 == 4) {
            blendMode26 = BlendMode.DST_OVER;
            return blendMode26;
        }
        if (i8 == 5) {
            blendMode25 = BlendMode.SRC_IN;
            return blendMode25;
        }
        if (i8 == 6) {
            blendMode24 = BlendMode.DST_IN;
            return blendMode24;
        }
        if (i8 == 7) {
            blendMode23 = BlendMode.SRC_OUT;
            return blendMode23;
        }
        if (i8 == 8) {
            blendMode22 = BlendMode.DST_OUT;
            return blendMode22;
        }
        if (i8 == 9) {
            blendMode21 = BlendMode.SRC_ATOP;
            return blendMode21;
        }
        if (i8 == 10) {
            blendMode20 = BlendMode.DST_ATOP;
            return blendMode20;
        }
        if (i8 == 11) {
            blendMode19 = BlendMode.XOR;
            return blendMode19;
        }
        if (i8 == 12) {
            blendMode18 = BlendMode.PLUS;
            return blendMode18;
        }
        if (i8 == 13) {
            blendMode17 = BlendMode.MODULATE;
            return blendMode17;
        }
        if (i8 == 14) {
            blendMode16 = BlendMode.SCREEN;
            return blendMode16;
        }
        if (i8 == 15) {
            blendMode15 = BlendMode.OVERLAY;
            return blendMode15;
        }
        if (i8 == 16) {
            blendMode14 = BlendMode.DARKEN;
            return blendMode14;
        }
        if (i8 == 17) {
            blendMode13 = BlendMode.LIGHTEN;
            return blendMode13;
        }
        if (i8 == 18) {
            blendMode12 = BlendMode.COLOR_DODGE;
            return blendMode12;
        }
        if (i8 == 19) {
            blendMode11 = BlendMode.COLOR_BURN;
            return blendMode11;
        }
        if (i8 == 20) {
            blendMode10 = BlendMode.HARD_LIGHT;
            return blendMode10;
        }
        if (i8 == 21) {
            blendMode9 = BlendMode.SOFT_LIGHT;
            return blendMode9;
        }
        if (i8 == 22) {
            blendMode8 = BlendMode.DIFFERENCE;
            return blendMode8;
        }
        if (i8 == 23) {
            blendMode7 = BlendMode.EXCLUSION;
            return blendMode7;
        }
        if (i8 == 24) {
            blendMode6 = BlendMode.MULTIPLY;
            return blendMode6;
        }
        if (i8 == 25) {
            blendMode5 = BlendMode.HUE;
            return blendMode5;
        }
        if (i8 == 26) {
            blendMode4 = BlendMode.SATURATION;
            return blendMode4;
        }
        if (i8 == 27) {
            blendMode3 = BlendMode.COLOR;
            return blendMode3;
        }
        if (i8 == 28) {
            blendMode2 = BlendMode.LUMINOSITY;
            return blendMode2;
        }
        blendMode = BlendMode.SRC_OVER;
        return blendMode;
    }

    /* renamed from: D */
    public static final Shader.TileMode m16883D(int i8) {
        return i8 == 0 ? Shader.TileMode.CLAMP : i8 == 1 ? Shader.TileMode.REPEAT : i8 == 2 ? Shader.TileMode.MIRROR : i8 == 3 ? Build.VERSION.SDK_INT >= 31 ? C10527e0.f44682a.m17023b() : Shader.TileMode.CLAMP : Shader.TileMode.CLAMP;
    }

    /* renamed from: E */
    public static final int m16884E(long j8) {
        float[] fArr = C10660d.f45417a;
        return (int) (C10548x.m17060b(j8, C10660d.f45419c) >>> 32);
    }

    /* renamed from: F */
    public static final Bitmap.Config m16885F(int i8) {
        Bitmap.Config config;
        Bitmap.Config config2;
        if (i8 == 0) {
            return Bitmap.Config.ARGB_8888;
        }
        if (i8 == 1) {
            return Bitmap.Config.ALPHA_8;
        }
        if (i8 == 2) {
            return Bitmap.Config.RGB_565;
        }
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 26 && i8 == 3) {
            config2 = Bitmap.Config.RGBA_F16;
            return config2;
        }
        if (i9 < 26 || i8 != 4) {
            return Bitmap.Config.ARGB_8888;
        }
        config = Bitmap.Config.HARDWARE;
        return config;
    }

    /* renamed from: G */
    public static final PorterDuff.Mode m16886G(int i8) {
        return i8 == 0 ? PorterDuff.Mode.CLEAR : i8 == 1 ? PorterDuff.Mode.SRC : i8 == 2 ? PorterDuff.Mode.DST : i8 == 3 ? PorterDuff.Mode.SRC_OVER : i8 == 4 ? PorterDuff.Mode.DST_OVER : i8 == 5 ? PorterDuff.Mode.SRC_IN : i8 == 6 ? PorterDuff.Mode.DST_IN : i8 == 7 ? PorterDuff.Mode.SRC_OUT : i8 == 8 ? PorterDuff.Mode.DST_OUT : i8 == 9 ? PorterDuff.Mode.SRC_ATOP : i8 == 10 ? PorterDuff.Mode.DST_ATOP : i8 == 11 ? PorterDuff.Mode.XOR : i8 == 12 ? PorterDuff.Mode.ADD : i8 == 14 ? PorterDuff.Mode.SCREEN : i8 == 15 ? PorterDuff.Mode.OVERLAY : i8 == 16 ? PorterDuff.Mode.DARKEN : i8 == 17 ? PorterDuff.Mode.LIGHTEN : i8 == 13 ? PorterDuff.Mode.MULTIPLY : PorterDuff.Mode.SRC_OVER;
    }

    /* renamed from: H */
    public static String m16887H(int i8) {
        return i8 == 0 ? "Clear" : i8 == 1 ? "Src" : i8 == 2 ? "Dst" : i8 == 3 ? "SrcOver" : i8 == 4 ? "DstOver" : i8 == 5 ? "SrcIn" : i8 == 6 ? "DstIn" : i8 == 7 ? "SrcOut" : i8 == 8 ? "DstOut" : i8 == 9 ? "SrcAtop" : i8 == 10 ? "DstAtop" : i8 == 11 ? "Xor" : i8 == 12 ? "Plus" : i8 == 13 ? "Modulate" : i8 == 14 ? "Screen" : i8 == 15 ? "Overlay" : i8 == 16 ? "Darken" : i8 == 17 ? "Lighten" : i8 == 18 ? "ColorDodge" : i8 == 19 ? "ColorBurn" : i8 == 20 ? "HardLight" : i8 == 21 ? "Softlight" : i8 == 22 ? "Difference" : i8 == 23 ? "Exclusion" : i8 == 24 ? "Multiply" : i8 == 25 ? "Hue" : i8 == 26 ? "Saturation" : i8 == 27 ? "Color" : i8 == 28 ? "Luminosity" : "Unknown";
    }

    /* renamed from: I */
    public static String m16888I(int i8) {
        return i8 == 0 ? "Clamp" : i8 == 1 ? "Repeated" : i8 == 2 ? "Mirror" : i8 == 3 ? "Decal" : "Unknown";
    }

    /* renamed from: J */
    public static final void m16889J(List list, ArrayList arrayList) {
        if (arrayList == null) {
            if (list.size() < 2) {
                throw new IllegalArgumentException("colors must have length of at least 2 if colorStops is omitted.");
            }
        } else if (list.size() != arrayList.size()) {
            throw new IllegalArgumentException("colors and colorStops arguments must have equal length.");
        }
    }

    /* renamed from: K */
    public static final int m16890K(float f8, float[] fArr, int i8) {
        if (f8 < 0.0f) {
            if (f8 >= -8.34465E-7f) {
                f8 = 0.0f;
            }
            f8 = Float.NaN;
        } else if (f8 > 1.0f) {
            if (f8 <= 1.0000008f) {
                f8 = 1.0f;
            }
            f8 = Float.NaN;
        }
        fArr[i8] = f8;
        return !Float.isNaN(f8) ? 1 : 0;
    }

    /* renamed from: a */
    public static final C10524d m16891a(C10532h c10532h) {
        Canvas canvas = AbstractC10526e.f44681a;
        C10524d c10524d = new C10524d();
        c10524d.f44677a = new Canvas(m16904n(c10532h));
        return c10524d;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0111  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long m16892b(float f8, float f9, float f10, float f11, AbstractC10659c abstractC10659c) {
        int i8;
        int i9;
        int i10;
        float mo17153b;
        float mo17152a;
        int i11;
        int i12;
        int i13;
        int i14;
        float mo17153b2;
        float mo17152a2;
        int i15;
        int i16;
        int i17;
        int i18 = 31;
        if (abstractC10659c.mo17154c()) {
            float f12 = f11 < 0.0f ? 0.0f : f11;
            if (f12 > 1.0f) {
                f12 = 1.0f;
            }
            int i19 = ((int) ((f12 * 255.0f) + 0.5f)) << 24;
            float f13 = f8 < 0.0f ? 0.0f : f8;
            if (f13 > 1.0f) {
                f13 = 1.0f;
            }
            int i20 = i19 | (((int) ((f13 * 255.0f) + 0.5f)) << 16);
            float f14 = f9 < 0.0f ? 0.0f : f9;
            if (f14 > 1.0f) {
                f14 = 1.0f;
            }
            int i21 = i20 | (((int) ((f14 * 255.0f) + 0.5f)) << 8);
            long j8 = (i21 | ((int) ((((f10 >= 0.0f ? f10 : 0.0f) <= 1.0f ? r8 : 1.0f) * 255.0f) + 0.5f))) << 32;
            int i22 = C10548x.f44722j;
            return j8;
        }
        int i23 = AbstractC10658b.f45413e;
        if (((int) (abstractC10659c.f45415b >> 32)) != 3) {
            AbstractC6569A.m11646Y("Color only works with ColorSpaces with 3 components");
            throw null;
        }
        int i24 = abstractC10659c.f45416c;
        if (i24 == -1) {
            AbstractC6569A.m11646Y("Unknown color space, please use a color space in ColorSpaces");
            throw null;
        }
        float mo17153b3 = abstractC10659c.mo17153b(0);
        float mo17152a3 = abstractC10659c.mo17152a(0);
        if (f8 >= mo17153b3) {
            mo17153b3 = f8;
        }
        if (mo17153b3 <= mo17152a3) {
            mo17152a3 = mo17153b3;
        }
        int floatToRawIntBits = Float.floatToRawIntBits(mo17152a3);
        int i25 = floatToRawIntBits >>> 31;
        int i26 = (floatToRawIntBits >>> 23) & 255;
        int i27 = floatToRawIntBits & 8388607;
        if (i26 == 255) {
            i9 = i27 != 0 ? Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN : 0;
            i8 = 31;
        } else {
            i8 = i26 - 112;
            if (i8 >= 31) {
                i9 = 0;
                i8 = 49;
            } else if (i8 <= 0) {
                if (i8 >= -10) {
                    int i28 = (i27 | 8388608) >> (1 - i8);
                    if ((i28 & 4096) != 0) {
                        i28 += 8192;
                    }
                    i9 = i28 >> 13;
                } else {
                    i9 = 0;
                }
                i8 = 0;
            } else {
                int i29 = i27 >> 13;
                if ((floatToRawIntBits & 4096) != 0) {
                    i10 = (((i8 << 10) | i29) + 1) | (i25 << 15);
                    short s7 = (short) i10;
                    mo17153b = abstractC10659c.mo17153b(1);
                    mo17152a = abstractC10659c.mo17152a(1);
                    if (f9 >= mo17153b) {
                        mo17153b = f9;
                    }
                    if (mo17153b <= mo17152a) {
                        mo17152a = mo17153b;
                    }
                    int floatToRawIntBits2 = Float.floatToRawIntBits(mo17152a);
                    int i30 = floatToRawIntBits2 >>> 31;
                    i11 = (floatToRawIntBits2 >>> 23) & 255;
                    int i31 = floatToRawIntBits2 & 8388607;
                    if (i11 != 255) {
                        i13 = i31 != 0 ? Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN : 0;
                        i12 = 31;
                    } else {
                        i12 = i11 - 112;
                        if (i12 >= 31) {
                            i13 = 0;
                            i12 = 49;
                        } else if (i12 <= 0) {
                            if (i12 >= -10) {
                                int i32 = (i31 | 8388608) >> (1 - i12);
                                if ((i32 & 4096) != 0) {
                                    i32 += 8192;
                                }
                                i13 = i32 >> 13;
                            } else {
                                i13 = 0;
                            }
                            i12 = 0;
                        } else {
                            int i33 = i31 >> 13;
                            if ((floatToRawIntBits2 & 4096) != 0) {
                                i14 = (((i12 << 10) | i33) + 1) | (i30 << 15);
                                short s8 = (short) i14;
                                mo17153b2 = abstractC10659c.mo17153b(2);
                                mo17152a2 = abstractC10659c.mo17152a(2);
                                if (f10 >= mo17153b2) {
                                    mo17153b2 = f10;
                                }
                                if (mo17153b2 <= mo17152a2) {
                                    mo17152a2 = mo17153b2;
                                }
                                int floatToRawIntBits3 = Float.floatToRawIntBits(mo17152a2);
                                int i34 = floatToRawIntBits3 >>> 31;
                                i15 = (floatToRawIntBits3 >>> 23) & 255;
                                int i35 = 8388607 & floatToRawIntBits3;
                                if (i15 == 255) {
                                    if (i35 != 0) {
                                        i16 = Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
                                        i17 = (i34 << 15) | (i18 << 10) | i16;
                                        short s9 = (short) i17;
                                        long j9 = ((((int) ((((f11 >= 0.0f ? f11 : 0.0f) <= 1.0f ? r8 : 1.0f) * 1023.0f) + 0.5f)) & 1023) << 6) | ((s7 & 65535) << 48) | ((s8 & 65535) << 32) | ((65535 & s9) << 16) | (i24 & 63);
                                        int i36 = C10548x.f44722j;
                                        return j9;
                                    }
                                    i16 = 0;
                                    i17 = (i34 << 15) | (i18 << 10) | i16;
                                    short s92 = (short) i17;
                                    if (f11 >= 0.0f) {
                                    }
                                    long j92 = ((((int) ((((f11 >= 0.0f ? f11 : 0.0f) <= 1.0f ? r8 : 1.0f) * 1023.0f) + 0.5f)) & 1023) << 6) | ((s7 & 65535) << 48) | ((s8 & 65535) << 32) | ((65535 & s92) << 16) | (i24 & 63);
                                    int i362 = C10548x.f44722j;
                                    return j92;
                                }
                                int i37 = i15 - 112;
                                if (i37 < 31) {
                                    if (i37 > 0) {
                                        i16 = i35 >> 13;
                                        if ((floatToRawIntBits3 & 4096) != 0) {
                                            i17 = (((i37 << 10) | i16) + 1) | (i34 << 15);
                                            short s922 = (short) i17;
                                            if (f11 >= 0.0f) {
                                            }
                                            long j922 = ((((int) ((((f11 >= 0.0f ? f11 : 0.0f) <= 1.0f ? r8 : 1.0f) * 1023.0f) + 0.5f)) & 1023) << 6) | ((s7 & 65535) << 48) | ((s8 & 65535) << 32) | ((65535 & s922) << 16) | (i24 & 63);
                                            int i3622 = C10548x.f44722j;
                                            return j922;
                                        }
                                        i18 = i37;
                                    } else if (i37 >= -10) {
                                        int i38 = (i35 | 8388608) >> (1 - i37);
                                        if ((i38 & 4096) != 0) {
                                            i38 += 8192;
                                        }
                                        i16 = i38 >> 13;
                                        i18 = 0;
                                    } else {
                                        i18 = 0;
                                    }
                                    i17 = (i34 << 15) | (i18 << 10) | i16;
                                    short s9222 = (short) i17;
                                    if (f11 >= 0.0f) {
                                    }
                                    long j9222 = ((((int) ((((f11 >= 0.0f ? f11 : 0.0f) <= 1.0f ? r8 : 1.0f) * 1023.0f) + 0.5f)) & 1023) << 6) | ((s7 & 65535) << 48) | ((s8 & 65535) << 32) | ((65535 & s9222) << 16) | (i24 & 63);
                                    int i36222 = C10548x.f44722j;
                                    return j9222;
                                }
                                i18 = 49;
                                i16 = 0;
                                i17 = (i34 << 15) | (i18 << 10) | i16;
                                short s92222 = (short) i17;
                                if (f11 >= 0.0f) {
                                }
                                long j92222 = ((((int) ((((f11 >= 0.0f ? f11 : 0.0f) <= 1.0f ? r8 : 1.0f) * 1023.0f) + 0.5f)) & 1023) << 6) | ((s7 & 65535) << 48) | ((s8 & 65535) << 32) | ((65535 & s92222) << 16) | (i24 & 63);
                                int i362222 = C10548x.f44722j;
                                return j92222;
                            }
                            i13 = i33;
                        }
                    }
                    i14 = i13 | (i30 << 15) | (i12 << 10);
                    short s82 = (short) i14;
                    mo17153b2 = abstractC10659c.mo17153b(2);
                    mo17152a2 = abstractC10659c.mo17152a(2);
                    if (f10 >= mo17153b2) {
                    }
                    if (mo17153b2 <= mo17152a2) {
                    }
                    int floatToRawIntBits32 = Float.floatToRawIntBits(mo17152a2);
                    int i342 = floatToRawIntBits32 >>> 31;
                    i15 = (floatToRawIntBits32 >>> 23) & 255;
                    int i352 = 8388607 & floatToRawIntBits32;
                    if (i15 == 255) {
                    }
                } else {
                    i9 = i29;
                }
            }
        }
        i10 = i9 | (i25 << 15) | (i8 << 10);
        short s72 = (short) i10;
        mo17153b = abstractC10659c.mo17153b(1);
        mo17152a = abstractC10659c.mo17152a(1);
        if (f9 >= mo17153b) {
        }
        if (mo17153b <= mo17152a) {
        }
        int floatToRawIntBits22 = Float.floatToRawIntBits(mo17152a);
        int i302 = floatToRawIntBits22 >>> 31;
        i11 = (floatToRawIntBits22 >>> 23) & 255;
        int i312 = floatToRawIntBits22 & 8388607;
        if (i11 != 255) {
        }
        i14 = i13 | (i302 << 15) | (i12 << 10);
        short s822 = (short) i14;
        mo17153b2 = abstractC10659c.mo17153b(2);
        mo17152a2 = abstractC10659c.mo17152a(2);
        if (f10 >= mo17153b2) {
        }
        if (mo17153b2 <= mo17152a2) {
        }
        int floatToRawIntBits322 = Float.floatToRawIntBits(mo17152a2);
        int i3422 = floatToRawIntBits322 >>> 31;
        i15 = (floatToRawIntBits322 >>> 23) & 255;
        int i3522 = 8388607 & floatToRawIntBits322;
        if (i15 == 255) {
        }
    }

    /* renamed from: c */
    public static final long m16893c(int i8) {
        long j8 = i8 << 32;
        int i9 = C10548x.f44722j;
        return j8;
    }

    /* renamed from: d */
    public static final long m16894d(int i8, int i9, int i10, int i11) {
        return m16893c(((i8 & 255) << 16) | ((i11 & 255) << 24) | ((i9 & 255) << 8) | (i10 & 255));
    }

    /* renamed from: e */
    public static final long m16895e(long j8) {
        long j9 = j8 << 32;
        int i8 = C10548x.f44722j;
        return j9;
    }

    /* renamed from: g */
    public static C10532h m16897g(int i8, int i9, int i10, int i11) {
        Bitmap createBitmap;
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        C10673q c10673q = C10660d.f45419c;
        Bitmap.Config m16885F = m16885F(i10);
        if (Build.VERSION.SDK_INT >= 26) {
            createBitmap = AbstractC10538n.m17055b(i8, i9, i10, true, c10673q);
        } else {
            createBitmap = Bitmap.createBitmap((DisplayMetrics) null, i8, i9, m16885F);
            createBitmap.setHasAlpha(true);
        }
        return new C10532h(createBitmap);
    }

    /* renamed from: h */
    public static final C10533i m16898h() {
        return new C10533i(new Paint(7));
    }

    /* renamed from: i */
    public static final C10535k m16899i() {
        return new C10535k(new Path());
    }

    /* renamed from: j */
    public static final long m16900j(float f8, float f9) {
        long floatToRawIntBits = (Float.floatToRawIntBits(f9) & 4294967295L) | (Float.floatToRawIntBits(f8) << 32);
        int i8 = C10529f0.f44684c;
        return floatToRawIntBits;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x009e  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long m16901k(float f8, float f9, float f10, float f11, AbstractC10659c abstractC10659c) {
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17 = 31;
        if (abstractC10659c.mo17154c()) {
            long j8 = ((((((int) ((f11 * 255.0f) + 0.5f)) << 24) | (((int) ((f8 * 255.0f) + 0.5f)) << 16)) | (((int) ((f9 * 255.0f) + 0.5f)) << 8)) | ((int) ((255.0f * f10) + 0.5f))) << 32;
            int i18 = C10548x.f44722j;
            return j8;
        }
        int floatToRawIntBits = Float.floatToRawIntBits(f8);
        int i19 = floatToRawIntBits >>> 31;
        int i20 = (floatToRawIntBits >>> 23) & 255;
        int i21 = floatToRawIntBits & 8388607;
        int i22 = Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
        int i23 = 0;
        if (i20 == 255) {
            i9 = i21 != 0 ? Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN : 0;
            i8 = 31;
        } else {
            i8 = i20 - 112;
            if (i8 >= 31) {
                i9 = 0;
                i8 = 49;
            } else if (i8 <= 0) {
                if (i8 >= -10) {
                    int i24 = (i21 | 8388608) >> (1 - i8);
                    if ((i24 & 4096) != 0) {
                        i24 += 8192;
                    }
                    i9 = i24 >> 13;
                } else {
                    i9 = 0;
                }
                i8 = 0;
            } else {
                int i25 = i21 >> 13;
                if ((floatToRawIntBits & 4096) != 0) {
                    i10 = (((i8 << 10) | i25) + 1) | (i19 << 15);
                    short s7 = (short) i10;
                    int floatToRawIntBits2 = Float.floatToRawIntBits(f9);
                    int i26 = floatToRawIntBits2 >>> 31;
                    i11 = (floatToRawIntBits2 >>> 23) & 255;
                    int i27 = floatToRawIntBits2 & 8388607;
                    if (i11 != 255) {
                        i13 = i27 != 0 ? Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN : 0;
                        i12 = 31;
                    } else {
                        i12 = i11 - 112;
                        if (i12 >= 31) {
                            i13 = 0;
                            i12 = 49;
                        } else if (i12 <= 0) {
                            if (i12 >= -10) {
                                int i28 = (i27 | 8388608) >> (1 - i12);
                                if ((i28 & 4096) != 0) {
                                    i28 += 8192;
                                }
                                i13 = i28 >> 13;
                            } else {
                                i13 = 0;
                            }
                            i12 = 0;
                        } else {
                            int i29 = i27 >> 13;
                            if ((floatToRawIntBits2 & 4096) != 0) {
                                i14 = (((i12 << 10) | i29) + 1) | (i26 << 15);
                                short s8 = (short) i14;
                                int floatToRawIntBits3 = Float.floatToRawIntBits(f10);
                                int i30 = floatToRawIntBits3 >>> 31;
                                i15 = (floatToRawIntBits3 >>> 23) & 255;
                                int i31 = 8388607 & floatToRawIntBits3;
                                if (i15 == 255) {
                                    if (i31 == 0) {
                                        i22 = 0;
                                    }
                                    i23 = i22;
                                } else {
                                    int i32 = i15 - 112;
                                    if (i32 >= 31) {
                                        i17 = 49;
                                    } else if (i32 <= 0) {
                                        if (i32 >= -10) {
                                            int i33 = (i31 | 8388608) >> (1 - i32);
                                            if ((i33 & 4096) != 0) {
                                                i33 += 8192;
                                            }
                                            i23 = i33 >> 13;
                                        }
                                        i17 = 0;
                                    } else {
                                        i23 = i31 >> 13;
                                        if ((floatToRawIntBits3 & 4096) != 0) {
                                            i16 = (((i32 << 10) | i23) + 1) | (i30 << 15);
                                            long max = ((((int) ((Math.max(0.0f, Math.min(f11, 1.0f)) * 1023.0f) + 0.5f)) & 1023) << 6) | ((s7 & 65535) << 48) | ((s8 & 65535) << 32) | ((((short) i16) & 65535) << 16) | (abstractC10659c.f45416c & 63);
                                            int i34 = C10548x.f44722j;
                                            return max;
                                        }
                                        i17 = i32;
                                    }
                                }
                                i16 = (i17 << 10) | (i30 << 15) | i23;
                                long max2 = ((((int) ((Math.max(0.0f, Math.min(f11, 1.0f)) * 1023.0f) + 0.5f)) & 1023) << 6) | ((s7 & 65535) << 48) | ((s8 & 65535) << 32) | ((((short) i16) & 65535) << 16) | (abstractC10659c.f45416c & 63);
                                int i342 = C10548x.f44722j;
                                return max2;
                            }
                            i13 = i29;
                        }
                    }
                    i14 = i13 | (i26 << 15) | (i12 << 10);
                    short s82 = (short) i14;
                    int floatToRawIntBits32 = Float.floatToRawIntBits(f10);
                    int i302 = floatToRawIntBits32 >>> 31;
                    i15 = (floatToRawIntBits32 >>> 23) & 255;
                    int i312 = 8388607 & floatToRawIntBits32;
                    if (i15 == 255) {
                    }
                    i16 = (i17 << 10) | (i302 << 15) | i23;
                    long max22 = ((((int) ((Math.max(0.0f, Math.min(f11, 1.0f)) * 1023.0f) + 0.5f)) & 1023) << 6) | ((s7 & 65535) << 48) | ((s82 & 65535) << 32) | ((((short) i16) & 65535) << 16) | (abstractC10659c.f45416c & 63);
                    int i3422 = C10548x.f44722j;
                    return max22;
                }
                i9 = i25;
            }
        }
        i10 = i9 | (i19 << 15) | (i8 << 10);
        short s72 = (short) i10;
        int floatToRawIntBits22 = Float.floatToRawIntBits(f9);
        int i262 = floatToRawIntBits22 >>> 31;
        i11 = (floatToRawIntBits22 >>> 23) & 255;
        int i272 = floatToRawIntBits22 & 8388607;
        if (i11 != 255) {
        }
        i14 = i13 | (i262 << 15) | (i12 << 10);
        short s822 = (short) i14;
        int floatToRawIntBits322 = Float.floatToRawIntBits(f10);
        int i3022 = floatToRawIntBits322 >>> 31;
        i15 = (floatToRawIntBits322 >>> 23) & 255;
        int i3122 = 8388607 & floatToRawIntBits322;
        if (i15 == 255) {
        }
        i16 = (i17 << 10) | (i3022 << 15) | i23;
        long max222 = ((((int) ((Math.max(0.0f, Math.min(f11, 1.0f)) * 1023.0f) + 0.5f)) & 1023) << 6) | ((s72 & 65535) << 48) | ((s822 & 65535) << 32) | ((((short) i16) & 65535) << 16) | (abstractC10659c.f45416c & 63);
        int i34222 = C10548x.f44722j;
        return max222;
    }

    /* renamed from: l */
    public static final float m16902l(int i8, int i9, float[] fArr, float[] fArr2) {
        int i10 = i8 * 4;
        return (fArr[i10 + 3] * fArr2[12 + i9]) + (fArr[i10 + 2] * fArr2[8 + i9]) + (fArr[i10 + 1] * fArr2[4 + i9]) + (fArr[i10] * fArr2[i9]);
    }

    /* renamed from: m */
    public static final Path.Direction m16903m(int i8) {
        int m18602c = AbstractC11375i.m18602c(i8);
        if (m18602c == 0) {
            return Path.Direction.CCW;
        }
        if (m18602c == 1) {
            return Path.Direction.CW;
        }
        throw new C0907f();
    }

    /* renamed from: n */
    public static final Bitmap m16904n(C10532h c10532h) {
        if (c10532h instanceof C10532h) {
            return c10532h.f44691a;
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Bitmap");
    }

    /* renamed from: o */
    public static final long m16905o(long j8, long j9) {
        float f8;
        float f9;
        long m17060b = C10548x.m17060b(j8, C10548x.m17065g(j9));
        float m17063e = C10548x.m17063e(j9);
        float m17063e2 = C10548x.m17063e(m17060b);
        float f10 = 1.0f - m17063e2;
        float f11 = (m17063e * f10) + m17063e2;
        float m17067i = C10548x.m17067i(m17060b);
        float m17067i2 = C10548x.m17067i(j9);
        float f12 = 0.0f;
        if (f11 == 0.0f) {
            f8 = 0.0f;
        } else {
            f8 = (((m17067i2 * m17063e) * f10) + (m17067i * m17063e2)) / f11;
        }
        float m17066h = C10548x.m17066h(m17060b);
        float m17066h2 = C10548x.m17066h(j9);
        if (f11 == 0.0f) {
            f9 = 0.0f;
        } else {
            f9 = (((m17066h2 * m17063e) * f10) + (m17066h * m17063e2)) / f11;
        }
        float m17064f = C10548x.m17064f(m17060b);
        float m17064f2 = C10548x.m17064f(j9);
        if (f11 != 0.0f) {
            f12 = (((m17064f2 * m17063e) * f10) + (m17064f * m17063e2)) / f11;
        }
        return m16901k(f8, f9, f12, f11, C10548x.m17065g(j9));
    }

    /* renamed from: p */
    public static final int m16906p(List list) {
        int i8 = 0;
        if (Build.VERSION.SDK_INT >= 26) {
            return 0;
        }
        int m2344g0 = AbstractC1148q.m2344g0(list);
        for (int i9 = 1; i9 < m2344g0; i9++) {
            if (C10548x.m17063e(((C10548x) list.get(i9)).f44723a) == 0.0f) {
                i8++;
            }
        }
        return i8;
    }

    /* renamed from: q */
    public static void m16907q(InterfaceC10742d interfaceC10742d, AbstractC10510S abstractC10510S, long j8) {
        C10745g c10745g = C10745g.f45705a;
        if (abstractC10510S instanceof C10508P) {
            C10334d c10334d = ((C10508P) abstractC10510S).f44623a;
            interfaceC10742d.mo2899X(j8, AbstractC10102f.m16042I(c10334d.f44135a, c10334d.f44136b), AbstractC10102f.m16043J(c10334d.m16543d(), c10334d.m16542c()), 1.0f, c10745g, 3);
        } else {
            if (!(abstractC10510S instanceof C10509Q)) {
                if (!(abstractC10510S instanceof C10507O)) {
                    throw new C0907f();
                }
                interfaceC10742d.mo2891D(((C10507O) abstractC10510S).f44622a, j8, c10745g);
                return;
            }
            C10509Q c10509q = (C10509Q) abstractC10510S;
            C10535k c10535k = c10509q.f44625b;
            if (c10535k != null) {
                interfaceC10742d.mo2891D(c10535k, j8, c10745g);
                return;
            }
            C10335e c10335e = c10509q.f44624a;
            float m16523b = AbstractC10331a.m16523b(c10335e.f44146h);
            interfaceC10742d.mo2896P(j8, AbstractC10102f.m16042I(c10335e.f44139a, c10335e.f44140b), AbstractC10102f.m16043J(c10335e.m16550b(), c10335e.m16549a()), AbstractC8970b.m15017b(m16523b, m16523b), c10745g, 3);
        }
    }

    /* renamed from: r */
    public static void m16908r(Canvas canvas, boolean z8) {
        Method method;
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 29) {
            C10547w.f44713a.m17058a(canvas, z8);
            return;
        }
        if (!f44633d) {
            try {
                if (i8 == 28) {
                    Method declaredMethod = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, new Class[0].getClass());
                    f44631b = (Method) declaredMethod.invoke(Canvas.class, "insertReorderBarrier", new Class[0]);
                    f44632c = (Method) declaredMethod.invoke(Canvas.class, "insertInorderBarrier", new Class[0]);
                } else {
                    f44631b = Canvas.class.getDeclaredMethod("insertReorderBarrier", null);
                    f44632c = Canvas.class.getDeclaredMethod("insertInorderBarrier", null);
                }
                Method method2 = f44631b;
                if (method2 != null) {
                    method2.setAccessible(true);
                }
                Method method3 = f44632c;
                if (method3 != null) {
                    method3.setAccessible(true);
                }
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            }
            f44633d = true;
        }
        if (z8) {
            try {
                Method method4 = f44631b;
                if (method4 != null) {
                    method4.invoke(canvas, null);
                }
            } catch (IllegalAccessException | InvocationTargetException unused2) {
                return;
            }
        }
        if (z8 || (method = f44632c) == null) {
            return;
        }
        method.invoke(canvas, null);
    }

    /* renamed from: s */
    public static long m16909s() {
        return C10548x.f44714b;
    }

    /* renamed from: t */
    public static long m16910t() {
        return C10548x.f44720h;
    }

    /* renamed from: u */
    public static long m16911u() {
        return C10548x.f44717e;
    }

    /* renamed from: v */
    public static float m16912v(float f8, float f9, float f10, int i8) {
        float f11 = ((f8 / 60.0f) + i8) % 6.0f;
        return f10 - (Math.max(0.0f, Math.min(f11, Math.min(4 - f11, 1.0f))) * (f9 * f10));
    }

    /* renamed from: w */
    public static final long m16913w(long j8, long j9, float f8) {
        C10668l c10668l = C10660d.f45436t;
        long m17060b = C10548x.m17060b(j8, c10668l);
        long m17060b2 = C10548x.m17060b(j9, c10668l);
        float m17063e = C10548x.m17063e(m17060b);
        float m17067i = C10548x.m17067i(m17060b);
        float m17066h = C10548x.m17066h(m17060b);
        float m17064f = C10548x.m17064f(m17060b);
        float m17063e2 = C10548x.m17063e(m17060b2);
        float m17067i2 = C10548x.m17067i(m17060b2);
        float m17066h2 = C10548x.m17066h(m17060b2);
        float m17064f2 = C10548x.m17064f(m17060b2);
        if (f8 < 0.0f) {
            f8 = 0.0f;
        }
        if (f8 > 1.0f) {
            f8 = 1.0f;
        }
        return C10548x.m17060b(m16901k(AbstractC3489c.m6458f0(m17067i, m17067i2, f8), AbstractC3489c.m6458f0(m17066h, m17066h2, f8), AbstractC3489c.m6458f0(m17064f, m17064f2, f8), AbstractC3489c.m6458f0(m17063e, m17063e2, f8), c10668l), C10548x.m17065g(j9));
    }

    /* renamed from: x */
    public static final float m16914x(long j8) {
        AbstractC10659c m17065g = C10548x.m17065g(j8);
        if (!AbstractC10658b.m17150a(m17065g.f45415b, AbstractC10658b.f45409a)) {
            AbstractC6569A.m11646Y("The specified color must be encoded in an RGB color space. The supplied color space is " + ((Object) AbstractC10658b.m17151b(m17065g.f45415b)));
            throw null;
        }
        double m17067i = C10548x.m17067i(j8);
        C10669m c10669m = ((C10673q) m17065g).f45477p;
        double mo928c = c10669m.mo928c(m17067i);
        float mo928c2 = (float) ((c10669m.mo928c(C10548x.m17064f(j8)) * 0.0722d) + (c10669m.mo928c(C10548x.m17066h(j8)) * 0.7152d) + (mo928c * 0.2126d));
        if (mo928c2 < 0.0f) {
            mo928c2 = 0.0f;
        }
        if (mo928c2 > 1.0f) {
            return 1.0f;
        }
        return mo928c2;
    }

    /* renamed from: y */
    public static final int[] m16915y(int i8, List list) {
        int i9;
        int i10 = 0;
        if (Build.VERSION.SDK_INT >= 26) {
            int size = list.size();
            int[] iArr = new int[size];
            while (i10 < size) {
                iArr[i10] = m16884E(((C10548x) list.get(i10)).f44723a);
                i10++;
            }
            return iArr;
        }
        int[] iArr2 = new int[list.size() + i8];
        int m2344g0 = AbstractC1148q.m2344g0(list);
        int size2 = list.size();
        int i11 = 0;
        while (i10 < size2) {
            long j8 = ((C10548x) list.get(i10)).f44723a;
            if (C10548x.m17063e(j8) == 0.0f) {
                if (i10 == 0) {
                    i9 = i11 + 1;
                    iArr2[i11] = m16884E(C10548x.m17061c(0.0f, ((C10548x) list.get(1)).f44723a));
                } else if (i10 == m2344g0) {
                    i9 = i11 + 1;
                    iArr2[i11] = m16884E(C10548x.m17061c(0.0f, ((C10548x) list.get(i10 - 1)).f44723a));
                } else {
                    int i12 = i11 + 1;
                    iArr2[i11] = m16884E(C10548x.m17061c(0.0f, ((C10548x) list.get(i10 - 1)).f44723a));
                    i11 += 2;
                    iArr2[i12] = m16884E(C10548x.m17061c(0.0f, ((C10548x) list.get(i10 + 1)).f44723a));
                }
                i11 = i9;
            } else {
                iArr2[i11] = m16884E(j8);
                i11++;
            }
            i10++;
        }
        return iArr2;
    }

    /* renamed from: z */
    public static final float[] m16916z(ArrayList arrayList, List list, int i8) {
        if (i8 == 0) {
            if (arrayList == null) {
                return null;
            }
            AbstractC5444k.m9028h(arrayList, "<this>");
            float[] fArr = new float[arrayList.size()];
            Iterator it = arrayList.iterator();
            int i9 = 0;
            while (it.hasNext()) {
                fArr[i9] = ((Number) it.next()).floatValue();
                i9++;
            }
            return fArr;
        }
        float[] fArr2 = new float[list.size() + i8];
        fArr2[0] = arrayList != null ? ((Number) arrayList.get(0)).floatValue() : 0.0f;
        int m2344g0 = AbstractC1148q.m2344g0(list);
        int i10 = 1;
        for (int i11 = 1; i11 < m2344g0; i11++) {
            long j8 = ((C10548x) list.get(i11)).f44723a;
            float floatValue = arrayList != null ? ((Number) arrayList.get(i11)).floatValue() : i11 / AbstractC1148q.m2344g0(list);
            int i12 = i10 + 1;
            fArr2[i10] = floatValue;
            if (C10548x.m17063e(j8) == 0.0f) {
                i10 += 2;
                fArr2[i12] = floatValue;
            } else {
                i10 = i12;
            }
        }
        fArr2[i10] = arrayList != null ? ((Number) arrayList.get(AbstractC1148q.m2344g0(list))).floatValue() : 1.0f;
        return fArr2;
    }
}
