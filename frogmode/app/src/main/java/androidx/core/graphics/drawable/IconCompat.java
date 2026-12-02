package androidx.core.graphics.drawable;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import android.util.Log;
import androidx.versionedparcelable.CustomVersionedParcelable;
import java.lang.reflect.InvocationTargetException;
import p307j1.AbstractC8894f;
import p307j1.AbstractC8902n;

/* loaded from: classes3.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* renamed from: k */
    public static final PorterDuff.Mode f24572k = PorterDuff.Mode.SRC_IN;

    /* renamed from: a */
    public int f24573a;

    /* renamed from: b */
    public Object f24574b;

    /* renamed from: c */
    public byte[] f24575c;

    /* renamed from: d */
    public Parcelable f24576d;

    /* renamed from: e */
    public int f24577e;

    /* renamed from: f */
    public int f24578f;

    /* renamed from: g */
    public ColorStateList f24579g;

    /* renamed from: h */
    public PorterDuff.Mode f24580h;

    /* renamed from: i */
    public String f24581i;

    /* renamed from: j */
    public String f24582j;

    public IconCompat() {
        this.f24573a = -1;
        this.f24575c = null;
        this.f24576d = null;
        this.f24577e = 0;
        this.f24578f = 0;
        this.f24579g = null;
        this.f24580h = f24572k;
        this.f24581i = null;
    }

    /* renamed from: a */
    public static Bitmap m10288a(Bitmap bitmap, boolean z8) {
        int min = (int) (Math.min(bitmap.getWidth(), bitmap.getHeight()) * 0.6666667f);
        Bitmap createBitmap = Bitmap.createBitmap(min, min, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint(3);
        float f8 = min;
        float f9 = 0.5f * f8;
        float f10 = 0.9166667f * f9;
        if (z8) {
            float f11 = 0.010416667f * f8;
            paint.setColor(0);
            paint.setShadowLayer(f11, 0.0f, f8 * 0.020833334f, 1023410176);
            canvas.drawCircle(f9, f9, f10, paint);
            paint.setShadowLayer(f11, 0.0f, 0.0f, 503316480);
            canvas.drawCircle(f9, f9, f10, paint);
            paint.clearShadowLayer();
        }
        paint.setColor(-16777216);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        Matrix matrix = new Matrix();
        matrix.setTranslate((-(bitmap.getWidth() - min)) / 2.0f, (-(bitmap.getHeight() - min)) / 2.0f);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        canvas.drawCircle(f9, f9, f10, paint);
        canvas.setBitmap(null);
        return createBitmap;
    }

    /* renamed from: b */
    public static IconCompat m10289b(Resources resources, String str, int i8) {
        str.getClass();
        if (i8 == 0) {
            throw new IllegalArgumentException("Drawable resource ID must not be 0");
        }
        IconCompat iconCompat = new IconCompat(2);
        iconCompat.f24577e = i8;
        if (resources != null) {
            try {
                iconCompat.f24574b = resources.getResourceName(i8);
            } catch (Resources.NotFoundException unused) {
                throw new IllegalArgumentException("Icon resource cannot be found");
            }
        } else {
            iconCompat.f24574b = str;
        }
        iconCompat.f24582j = str;
        return iconCompat;
    }

    /* renamed from: c */
    public final int m10290c() {
        int i8;
        int i9 = this.f24573a;
        if (i9 != -1 || (i8 = Build.VERSION.SDK_INT) < 23) {
            if (i9 == 2) {
                return this.f24577e;
            }
            throw new IllegalStateException("called getResId() on " + this);
        }
        Object obj = this.f24574b;
        if (i8 >= 28) {
            return AbstractC8902n.m14836c(obj);
        }
        try {
            return ((Integer) obj.getClass().getMethod("getResId", null).invoke(obj, null)).intValue();
        } catch (IllegalAccessException e3) {
            Log.e("IconCompat", "Unable to get icon resource", e3);
            return 0;
        } catch (NoSuchMethodException e8) {
            Log.e("IconCompat", "Unable to get icon resource", e8);
            return 0;
        } catch (InvocationTargetException e9) {
            Log.e("IconCompat", "Unable to get icon resource", e9);
            return 0;
        }
    }

    /* renamed from: d */
    public final Uri m10291d() {
        int i8;
        int i9 = this.f24573a;
        if (i9 != -1 || (i8 = Build.VERSION.SDK_INT) < 23) {
            if (i9 == 4 || i9 == 6) {
                return Uri.parse((String) this.f24574b);
            }
            throw new IllegalStateException("called getUri() on " + this);
        }
        Object obj = this.f24574b;
        if (i8 >= 28) {
            return AbstractC8902n.m14845l(obj);
        }
        try {
            return (Uri) obj.getClass().getMethod("getUri", null).invoke(obj, null);
        } catch (IllegalAccessException e3) {
            Log.e("IconCompat", "Unable to get icon uri", e3);
            return null;
        } catch (NoSuchMethodException e8) {
            Log.e("IconCompat", "Unable to get icon uri", e8);
            return null;
        } catch (InvocationTargetException e9) {
            Log.e("IconCompat", "Unable to get icon uri", e9);
            return null;
        }
    }

    /* renamed from: e */
    public final Icon m10292e(Context context) {
        if (Build.VERSION.SDK_INT >= 23) {
            return AbstractC8894f.m14784t(this, context);
        }
        throw new UnsupportedOperationException("This method is only supported on API level 23+");
    }

    public final String toString() {
        String str;
        if (this.f24573a == -1) {
            return String.valueOf(this.f24574b);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        switch (this.f24573a) {
            case 1:
                str = "BITMAP";
                break;
            case 2:
                str = "RESOURCE";
                break;
            case 3:
                str = "DATA";
                break;
            case 4:
                str = "URI";
                break;
            case 5:
                str = "BITMAP_MASKABLE";
                break;
            case 6:
                str = "URI_MASKABLE";
                break;
            default:
                str = "UNKNOWN";
                break;
        }
        sb.append(str);
        switch (this.f24573a) {
            case 1:
            case 5:
                sb.append(" size=");
                sb.append(((Bitmap) this.f24574b).getWidth());
                sb.append("x");
                sb.append(((Bitmap) this.f24574b).getHeight());
                break;
            case 2:
                sb.append(" pkg=");
                sb.append(this.f24582j);
                sb.append(" id=");
                sb.append(String.format("0x%08x", Integer.valueOf(m10290c())));
                break;
            case 3:
                sb.append(" len=");
                sb.append(this.f24577e);
                if (this.f24578f != 0) {
                    sb.append(" off=");
                    sb.append(this.f24578f);
                    break;
                }
                break;
            case 4:
            case 6:
                sb.append(" uri=");
                sb.append(this.f24574b);
                break;
        }
        if (this.f24579g != null) {
            sb.append(" tint=");
            sb.append(this.f24579g);
        }
        if (this.f24580h != f24572k) {
            sb.append(" mode=");
            sb.append(this.f24580h);
        }
        sb.append(")");
        return sb.toString();
    }

    public IconCompat(int i8) {
        this.f24575c = null;
        this.f24576d = null;
        this.f24577e = 0;
        this.f24578f = 0;
        this.f24579g = null;
        this.f24580h = f24572k;
        this.f24581i = null;
        this.f24573a = i8;
    }
}
