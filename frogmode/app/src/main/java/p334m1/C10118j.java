package p334m1;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import p325l1.C9557e;
import p325l1.C9558f;
import p333m0.AbstractC10102f;
import p369q1.C10684i;

/* renamed from: m1.j */
/* loaded from: classes.dex */
public final class C10118j extends AbstractC10102f {
    /* renamed from: G0 */
    public static Font m16191G0(FontFamily fontFamily, int i8) {
        FontStyle fontStyle = new FontStyle((i8 & 1) != 0 ? 700 : 400, (i8 & 2) != 0 ? 1 : 0);
        Font font = fontFamily.getFont(0);
        int m16193I0 = m16193I0(fontStyle, font.getStyle());
        for (int i9 = 1; i9 < fontFamily.getSize(); i9++) {
            Font font2 = fontFamily.getFont(i9);
            int m16193I02 = m16193I0(fontStyle, font2.getStyle());
            if (m16193I02 < m16193I0) {
                font = font2;
                m16193I0 = m16193I02;
            }
        }
        return font;
    }

    /* renamed from: H0 */
    public static FontFamily m16192H0(C10684i[] c10684iArr, ContentResolver contentResolver) {
        int i8;
        ParcelFileDescriptor openFileDescriptor;
        int length = c10684iArr.length;
        FontFamily.Builder builder = null;
        while (i8 < length) {
            C10684i c10684i = c10684iArr[i8];
            try {
                openFileDescriptor = contentResolver.openFileDescriptor(c10684i.f45511a, "r", null);
            } catch (IOException e3) {
                Log.w("TypefaceCompatApi29Impl", "Font load failed", e3);
            }
            if (openFileDescriptor == null) {
                i8 = openFileDescriptor == null ? i8 + 1 : 0;
            } else {
                try {
                    Font build = new Font.Builder(openFileDescriptor).setWeight(c10684i.f45513c).setSlant(c10684i.f45514d ? 1 : 0).setTtcIndex(c10684i.f45512b).build();
                    if (builder == null) {
                        builder = new FontFamily.Builder(build);
                    } else {
                        builder.addFont(build);
                    }
                } catch (Throwable th) {
                    try {
                        openFileDescriptor.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
            openFileDescriptor.close();
        }
        if (builder == null) {
            return null;
        }
        return builder.build();
    }

    /* renamed from: I0 */
    public static int m16193I0(FontStyle fontStyle, FontStyle fontStyle2) {
        return (Math.abs(fontStyle.getWeight() - fontStyle2.getWeight()) / 100) + (fontStyle.getSlant() == fontStyle2.getSlant() ? 0 : 2);
    }

    @Override // p333m0.AbstractC10102f
    /* renamed from: Q */
    public final Typeface mo16080Q(Context context, C9557e c9557e, Resources resources, int i8) {
        try {
            FontFamily.Builder builder = null;
            for (C9558f c9558f : c9557e.m15848a()) {
                try {
                    Font build = new Font.Builder(resources, c9558f.m15849a()).setWeight(c9558f.m15852d()).setSlant(c9558f.m15853e() ? 1 : 0).setTtcIndex(c9558f.m15850b()).setFontVariationSettings(c9558f.m15851c()).build();
                    if (builder == null) {
                        builder = new FontFamily.Builder(build);
                    } else {
                        builder.addFont(build);
                    }
                } catch (IOException unused) {
                }
            }
            if (builder == null) {
                return null;
            }
            FontFamily build2 = builder.build();
            return new Typeface.CustomFallbackBuilder(build2).setStyle(m16191G0(build2, i8).getStyle()).build();
        } catch (Exception e3) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e3);
            return null;
        }
    }

    @Override // p333m0.AbstractC10102f
    /* renamed from: R */
    public final Typeface mo16081R(Context context, C10684i[] c10684iArr, int i8) {
        try {
            FontFamily m16192H0 = m16192H0(c10684iArr, context.getContentResolver());
            if (m16192H0 == null) {
                return null;
            }
            return new Typeface.CustomFallbackBuilder(m16192H0).setStyle(m16191G0(m16192H0, i8).getStyle()).build();
        } catch (Exception e3) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e3);
            return null;
        }
    }

    @Override // p333m0.AbstractC10102f
    /* renamed from: S */
    public final Typeface mo16082S(Context context, List list, int i8) {
        ContentResolver contentResolver = context.getContentResolver();
        try {
            FontFamily m16192H0 = m16192H0((C10684i[]) list.get(0), contentResolver);
            if (m16192H0 == null) {
                return null;
            }
            Typeface.CustomFallbackBuilder customFallbackBuilder = new Typeface.CustomFallbackBuilder(m16192H0);
            for (int i9 = 1; i9 < list.size(); i9++) {
                FontFamily m16192H02 = m16192H0((C10684i[]) list.get(i9), contentResolver);
                if (m16192H02 != null) {
                    customFallbackBuilder.addCustomFallback(m16192H02);
                }
            }
            return customFallbackBuilder.setStyle(m16191G0(m16192H0, i8).getStyle()).build();
        } catch (Exception e3) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e3);
            return null;
        }
    }

    @Override // p333m0.AbstractC10102f
    /* renamed from: T */
    public final Typeface mo16083T(Context context, InputStream inputStream) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }

    @Override // p333m0.AbstractC10102f
    /* renamed from: U */
    public final Typeface mo16084U(Context context, Resources resources, int i8, String str, int i9) {
        try {
            Font build = new Font.Builder(resources, i8).build();
            return new Typeface.CustomFallbackBuilder(new FontFamily.Builder(build).build()).setStyle(build.getStyle()).build();
        } catch (Exception e3) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e3);
            return null;
        }
    }

    @Override // p333m0.AbstractC10102f
    /* renamed from: Y */
    public final C10684i mo16086Y(C10684i[] c10684iArr, int i8) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }
}
