package p015B6;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.os.Build;
import androidx.compose.p231ui.platform.AndroidCompositionLocals_androidKt;
import com.frogmode.skeleton.R;
import p005A4.C0159g;
import p041E6.EnumC0909h;
import p062H0.AbstractC1382g;
import p062H0.C1353I;
import p070I0.AbstractC1652w0;
import p129P.AbstractC3487a;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p244c1.C6450e;
import p244c1.InterfaceC6447b;
import p350o0.C10333c;
import p359p0.AbstractC10513V;
import p359p0.AbstractC10526e;
import p359p0.C10505M;
import p359p0.C10537m;
import p359p0.C10548x;
import p442z0.AbstractC12295c;

/* renamed from: B6.u */
/* loaded from: classes3.dex */
public abstract class AbstractC0383u {

    /* renamed from: a */
    public static final Object f1306a = AbstractC12295c.m19506A(EnumC0909h.f3266o, new C0159g(10));

    /* renamed from: b */
    public static final ThreadLocal f1307b = new ThreadLocal();

    /* renamed from: a */
    public static final boolean m923a(C1353I c1353i) {
        return Build.VERSION.SDK_INT >= 31 && AbstractC10526e.m17021b(c1353i.f4678m.f45701n.m11306w()).isHardwareAccelerated();
    }

    /* JADX WARN: Type inference failed for: r4v7, types: [E6.g, java.lang.Object] */
    /* renamed from: b */
    public static final C10537m m924b(C0368f c0368f, C0381s c0381s) {
        RenderEffect createBlurEffect;
        RenderEffect createShaderEffect;
        RenderEffect createOffsetEffect;
        RenderEffect createColorFilterEffect;
        Object obj;
        RenderEffect createShaderEffect2;
        AbstractC5444k.m9028h(c0368f, "<this>");
        if (Build.VERSION.SDK_INT < 31) {
            return null;
        }
        float f8 = 0;
        float f9 = c0381s.f1301a;
        if (Float.compare(f9, f8) < 0) {
            throw new IllegalArgumentException("blurRadius needs to be equal or greater than 0.dp");
        }
        if (Float.compare(f9, f8) <= 0) {
            createBlurEffect = RenderEffect.createOffsetEffect(0.0f, 0.0f);
        } else {
            try {
                float mo627y = ((InterfaceC6447b) AbstractC1382g.m3005f(c0368f, AbstractC1652w0.f5726f)).mo627y(f9);
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                createBlurEffect = RenderEffect.createBlurEffect(mo627y, mo627y, Shader.TileMode.CLAMP);
            } catch (IllegalArgumentException e3) {
                throw new IllegalArgumentException(AbstractC5147m.m8443n("Error whilst calling RenderEffect.createBlurEffect. This is likely because this device does not support a blur radius of ", C6450e.m11068c(f9), "dp"), e3);
            }
        }
        AbstractC5444k.m9025e(createBlurEffect);
        Context context = (Context) AbstractC1382g.m3005f(c0368f, AndroidCompositionLocals_androidKt.f24548b);
        float f10 = c0381s.f1302b;
        if (f10 >= 0.005f) {
            int m6301E = AbstractC3487a.m6301E(AbstractC5779a.m9570M(f10 * 255), 0, 255);
            ?? r42 = f1306a;
            C0363a c0363a = (C0363a) ((C0384v) r42.getValue()).f1309b.get(Integer.valueOf(m6301E));
            if (c0363a != null) {
                c0363a.f1245b = System.currentTimeMillis();
                obj = c0363a.f1244a;
            } else {
                obj = null;
            }
            Bitmap bitmap = (Bitmap) obj;
            if (bitmap == null || bitmap.isRecycled()) {
                Bitmap decodeResource = BitmapFactory.decodeResource(context.getResources(), R.drawable.haze_noise);
                AbstractC5444k.m9027g(decodeResource, "decodeResource(...)");
                ThreadLocal threadLocal = f1307b;
                Object obj2 = threadLocal.get();
                if (obj2 == null) {
                    obj2 = new Paint();
                    threadLocal.set(obj2);
                }
                Paint paint = (Paint) obj2;
                paint.reset();
                paint.setAlpha(m6301E);
                bitmap = Bitmap.createBitmap(decodeResource.getWidth(), decodeResource.getHeight(), Bitmap.Config.ARGB_8888);
                AbstractC5444k.m9027g(bitmap, "createBitmap(...)");
                new Canvas(bitmap).drawBitmap(decodeResource, 0.0f, 0.0f, paint);
                ((C0384v) r42.getValue()).m925a(Integer.valueOf(m6301E), bitmap);
            }
            Shader.TileMode tileMode2 = Shader.TileMode.REPEAT;
            createShaderEffect2 = RenderEffect.createShaderEffect(new BitmapShader(bitmap, tileMode2, tileMode2));
            BlendMode blendMode = BlendMode.DST_ATOP;
            createBlurEffect = RenderEffect.createBlendModeEffect(createShaderEffect2, createBlurEffect, BlendMode.DST_ATOP);
            AbstractC5444k.m9025e(createBlurEffect);
        }
        for (C0380r c0380r : c0381s.f1303c) {
            long j8 = c0380r.f1299a;
            if (j8 != 16 && C10548x.m17063e(j8) >= 0.005f) {
                int m16884E = AbstractC10513V.m16884E(j8);
                int i8 = c0380r.f1300b;
                createColorFilterEffect = RenderEffect.createColorFilterEffect(new BlendModeColorFilter(m16884E, i8 == 0 ? BlendMode.CLEAR : i8 == 27 ? BlendMode.COLOR : i8 == 19 ? BlendMode.COLOR_BURN : i8 == 18 ? BlendMode.COLOR_DODGE : i8 == 16 ? BlendMode.DARKEN : i8 == 22 ? BlendMode.DIFFERENCE : i8 == 2 ? BlendMode.DST : i8 == 10 ? BlendMode.DST_ATOP : i8 == 6 ? BlendMode.DST_IN : i8 == 8 ? BlendMode.DST_OUT : i8 == 4 ? BlendMode.DST_OVER : i8 == 23 ? BlendMode.EXCLUSION : i8 == 20 ? BlendMode.HARD_LIGHT : i8 == 25 ? BlendMode.HUE : i8 == 17 ? BlendMode.LIGHTEN : i8 == 28 ? BlendMode.LUMINOSITY : i8 == 13 ? BlendMode.MODULATE : i8 == 24 ? BlendMode.MULTIPLY : i8 == 15 ? BlendMode.OVERLAY : i8 == 26 ? BlendMode.SATURATION : i8 == 14 ? BlendMode.SCREEN : i8 == 21 ? BlendMode.SOFT_LIGHT : i8 == 1 ? BlendMode.SRC : i8 == 9 ? BlendMode.SRC_ATOP : i8 == 5 ? BlendMode.SRC_IN : i8 == 7 ? BlendMode.SRC_OUT : i8 == 3 ? BlendMode.SRC_OVER : BlendMode.SRC_IN), createBlurEffect);
                AbstractC5444k.m9025e(createColorFilterEffect);
                createBlurEffect = createColorFilterEffect;
            }
        }
        BlendMode blendMode2 = BlendMode.DST_IN;
        C10505M c10505m = c0381s.f1305e;
        if (c10505m != null) {
            Shader mo16870b = AbstractC5147m.m8426E(c10505m) ? c10505m.mo16870b(c0381s.f1304d) : null;
            if (mo16870b != null) {
                createShaderEffect = RenderEffect.createShaderEffect(mo16870b);
                AbstractC5444k.m9027g(createShaderEffect, "createShaderEffect(...)");
                createOffsetEffect = RenderEffect.createOffsetEffect(C10333c.m16533f(0L), C10333c.m16534g(0L), createShaderEffect);
                createBlurEffect = RenderEffect.createBlendModeEffect(createBlurEffect, createOffsetEffect, blendMode2);
                AbstractC5444k.m9027g(createBlurEffect, "createBlendModeEffect(...)");
            }
        }
        return new C10537m(createBlurEffect);
    }
}
