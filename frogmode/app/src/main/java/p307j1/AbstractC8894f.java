package p307j1;

import android.app.AppOpsManager;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.graphics.drawable.LayerDrawable;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Build;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import android.widget.CompoundButton;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.core.graphics.drawable.IconCompat;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import p343n1.AbstractC10266a;
import p358p.C10379A;
import p358p.C10434b0;

/* renamed from: j1.f */
/* loaded from: classes3.dex */
public abstract class AbstractC8894f {
    /* renamed from: a */
    public static Notification.Action.Builder m14765a(Icon icon, CharSequence charSequence, PendingIntent pendingIntent) {
        return new Notification.Action.Builder(icon, charSequence, pendingIntent);
    }

    /* renamed from: b */
    public static int m14766b(C10434b0 c10434b0) {
        return c10434b0.getBreakStrategy();
    }

    /* renamed from: c */
    public static Drawable m14767c(CompoundButton compoundButton) {
        return compoundButton.getButtonDrawable();
    }

    /* renamed from: d */
    public static int m14768d(C10434b0 c10434b0) {
        return c10434b0.getHyphenationFrequency();
    }

    /* renamed from: e */
    public static int m14769e(Drawable drawable) {
        return drawable.getLayoutDirection();
    }

    /* renamed from: f */
    public static Uri m14770f(MediaDescription mediaDescription) {
        return mediaDescription.getMediaUri();
    }

    /* renamed from: g */
    public static Object m14771g(Context context) {
        return context.getSystemService(AppOpsManager.class);
    }

    /* renamed from: h */
    public static boolean m14772h(TextPaint textPaint, String str) {
        return textPaint.hasGlyph(str);
    }

    /* renamed from: i */
    public static int m14773i(AppOpsManager appOpsManager, String str, String str2) {
        return appOpsManager.noteProxyOpNoThrow(str, str2);
    }

    /* renamed from: j */
    public static String m14774j(String str) {
        return AppOpsManager.permissionToOp(str);
    }

    /* renamed from: k */
    public static void m14775k(C10434b0 c10434b0, int i8) {
        c10434b0.setBreakStrategy(i8);
    }

    /* renamed from: l */
    public static void m14776l(TextView textView, ColorStateList colorStateList) {
        textView.setCompoundDrawableTintList(colorStateList);
    }

    /* renamed from: m */
    public static void m14777m(TextView textView, PorterDuff.Mode mode) {
        textView.setCompoundDrawableTintMode(mode);
    }

    /* renamed from: n */
    public static void m14778n(C10434b0 c10434b0, int i8) {
        c10434b0.setHyphenationFrequency(i8);
    }

    /* renamed from: o */
    public static void m14779o(Notification.Builder builder, Icon icon) {
        builder.setLargeIcon(icon);
    }

    /* renamed from: p */
    public static boolean m14780p(Drawable drawable, int i8) {
        return drawable.setLayoutDirection(i8);
    }

    /* renamed from: q */
    public static void m14781q(MediaDescription.Builder builder, Uri uri) {
        builder.setMediaUri(uri);
    }

    /* renamed from: r */
    public static void m14782r(C10379A c10379a, boolean z8) {
        c10379a.setOverlapAnchor(z8);
    }

    /* renamed from: s */
    public static void m14783s(PopupWindow popupWindow, int i8) {
        popupWindow.setWindowLayoutType(i8);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0097  */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Icon m14784t(IconCompat iconCompat, Context context) {
        Icon createWithBitmap;
        String str;
        int i8;
        ColorStateList colorStateList;
        PorterDuff.Mode mode;
        InputStream openInputStream;
        switch (iconCompat.f24573a) {
            case -1:
                return (Icon) iconCompat.f24574b;
            case 0:
            default:
                throw new IllegalArgumentException("Unknown type");
            case 1:
                createWithBitmap = Icon.createWithBitmap((Bitmap) iconCompat.f24574b);
                break;
            case 2:
                int i9 = iconCompat.f24573a;
                if (i9 == -1 && (i8 = Build.VERSION.SDK_INT) >= 23) {
                    Object obj = iconCompat.f24574b;
                    if (i8 >= 28) {
                        str = AbstractC8902n.m14837d(obj);
                    } else {
                        try {
                            str = (String) obj.getClass().getMethod("getResPackage", null).invoke(obj, null);
                        } catch (IllegalAccessException e3) {
                            Log.e("IconCompat", "Unable to get icon package", e3);
                            str = null;
                            createWithBitmap = Icon.createWithResource(str, iconCompat.f24577e);
                            colorStateList = iconCompat.f24579g;
                            if (colorStateList != null) {
                            }
                            mode = iconCompat.f24580h;
                            if (mode != IconCompat.f24572k) {
                            }
                            return createWithBitmap;
                        } catch (NoSuchMethodException e8) {
                            Log.e("IconCompat", "Unable to get icon package", e8);
                            str = null;
                            createWithBitmap = Icon.createWithResource(str, iconCompat.f24577e);
                            colorStateList = iconCompat.f24579g;
                            if (colorStateList != null) {
                            }
                            mode = iconCompat.f24580h;
                            if (mode != IconCompat.f24572k) {
                            }
                            return createWithBitmap;
                        } catch (InvocationTargetException e9) {
                            Log.e("IconCompat", "Unable to get icon package", e9);
                            str = null;
                            createWithBitmap = Icon.createWithResource(str, iconCompat.f24577e);
                            colorStateList = iconCompat.f24579g;
                            if (colorStateList != null) {
                            }
                            mode = iconCompat.f24580h;
                            if (mode != IconCompat.f24572k) {
                            }
                            return createWithBitmap;
                        }
                    }
                } else {
                    if (i9 != 2) {
                        throw new IllegalStateException("called getResPackage() on " + iconCompat);
                    }
                    String str2 = iconCompat.f24582j;
                    str = (str2 == null || TextUtils.isEmpty(str2)) ? ((String) iconCompat.f24574b).split(":", -1)[0] : iconCompat.f24582j;
                }
                createWithBitmap = Icon.createWithResource(str, iconCompat.f24577e);
                break;
            case 3:
                createWithBitmap = Icon.createWithData((byte[]) iconCompat.f24574b, iconCompat.f24577e, iconCompat.f24578f);
                break;
            case 4:
                createWithBitmap = Icon.createWithContentUri((String) iconCompat.f24574b);
                break;
            case 5:
                if (Build.VERSION.SDK_INT < 26) {
                    createWithBitmap = Icon.createWithBitmap(IconCompat.m10288a((Bitmap) iconCompat.f24574b, false));
                    break;
                } else {
                    createWithBitmap = AbstractC8901m.m14819c((Bitmap) iconCompat.f24574b);
                    break;
                }
            case 6:
                int i10 = Build.VERSION.SDK_INT;
                if (i10 >= 30) {
                    createWithBitmap = AbstractC10266a.m16375a(iconCompat.m10291d());
                    break;
                } else {
                    if (context == null) {
                        throw new IllegalArgumentException("Context is required to resolve the file uri of the icon: " + iconCompat.m10291d());
                    }
                    Uri m10291d = iconCompat.m10291d();
                    String scheme = m10291d.getScheme();
                    if ("content".equals(scheme) || "file".equals(scheme)) {
                        try {
                            openInputStream = context.getContentResolver().openInputStream(m10291d);
                        } catch (Exception e10) {
                            Log.w("IconCompat", "Unable to load image from URI: " + m10291d, e10);
                            openInputStream = null;
                            if (openInputStream == null) {
                            }
                        }
                    } else {
                        try {
                            openInputStream = new FileInputStream(new File((String) iconCompat.f24574b));
                        } catch (FileNotFoundException e11) {
                            Log.w("IconCompat", "Unable to load image from path: " + m10291d, e11);
                            openInputStream = null;
                            if (openInputStream == null) {
                            }
                        }
                    }
                    if (openInputStream == null) {
                        throw new IllegalStateException("Cannot load adaptive icon from uri: " + iconCompat.m10291d());
                    }
                    if (i10 < 26) {
                        createWithBitmap = Icon.createWithBitmap(IconCompat.m10288a(BitmapFactory.decodeStream(openInputStream), false));
                        break;
                    } else {
                        createWithBitmap = AbstractC8901m.m14819c(BitmapFactory.decodeStream(openInputStream));
                        break;
                    }
                }
                break;
        }
        colorStateList = iconCompat.f24579g;
        if (colorStateList != null) {
            createWithBitmap.setTintList(colorStateList);
        }
        mode = iconCompat.f24580h;
        if (mode != IconCompat.f24572k) {
            createWithBitmap.setTintMode(mode);
        }
        return createWithBitmap;
    }

    /* renamed from: u */
    public static void m14785u(LayerDrawable layerDrawable, LayerDrawable layerDrawable2, int i8) {
        layerDrawable2.setLayerGravity(i8, layerDrawable.getLayerGravity(i8));
        layerDrawable2.setLayerWidth(i8, layerDrawable.getLayerWidth(i8));
        layerDrawable2.setLayerHeight(i8, layerDrawable.getLayerHeight(i8));
        layerDrawable2.setLayerInsetLeft(i8, layerDrawable.getLayerInsetLeft(i8));
        layerDrawable2.setLayerInsetRight(i8, layerDrawable.getLayerInsetRight(i8));
        layerDrawable2.setLayerInsetTop(i8, layerDrawable.getLayerInsetTop(i8));
        layerDrawable2.setLayerInsetBottom(i8, layerDrawable.getLayerInsetBottom(i8));
        layerDrawable2.setLayerInsetStart(i8, layerDrawable.getLayerInsetStart(i8));
        layerDrawable2.setLayerInsetEnd(i8, layerDrawable.getLayerInsetEnd(i8));
    }
}
