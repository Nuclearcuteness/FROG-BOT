package p412v4;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.webkit.MimeTypeMap;
import java.io.Closeable;
import java.util.ArrayList;
import p041E6.C0907f;
import p050F6.AbstractC1147p;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p333m0.AbstractC10102f;
import p389s4.C10879a;
import p389s4.EnumC10885g;
import p449z7.C12503x;

/* renamed from: v4.e */
/* loaded from: classes.dex */
public abstract class AbstractC11539e {

    /* renamed from: a */
    public static final Bitmap.Config[] f49124a;

    /* renamed from: b */
    public static final Bitmap.Config f49125b;

    /* renamed from: c */
    public static final C12503x f49126c;

    static {
        Bitmap.Config[] configArr;
        Bitmap.Config config;
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 26) {
            config = Bitmap.Config.RGBA_F16;
            configArr = new Bitmap.Config[]{Bitmap.Config.ARGB_8888, config};
        } else {
            configArr = new Bitmap.Config[]{Bitmap.Config.ARGB_8888};
        }
        f49124a = configArr;
        f49125b = i8 >= 26 ? Bitmap.Config.HARDWARE : Bitmap.Config.ARGB_8888;
        f49126c = new C12503x((String[]) new ArrayList(20).toArray(new String[0]));
    }

    /* renamed from: a */
    public static final void m18813a(Closeable closeable) {
        try {
            closeable.close();
        } catch (RuntimeException e3) {
            throw e3;
        } catch (Exception unused) {
        }
    }

    /* renamed from: b */
    public static final String m18814b(MimeTypeMap mimeTypeMap, String str) {
        if (str == null || AbstractC7049p.m12354c1(str)) {
            return null;
        }
        String m12330B1 = AbstractC7049p.m12330B1('#', str, str);
        String m12330B12 = AbstractC7049p.m12330B1('?', m12330B1, m12330B1);
        return mimeTypeMap.getMimeTypeFromExtension(AbstractC7049p.m12375x1('.', AbstractC7049p.m12375x1('/', m12330B12, m12330B12), ""));
    }

    /* renamed from: c */
    public static final boolean m18815c(Uri uri) {
        return AbstractC5444k.m9023c(uri.getScheme(), "file") && AbstractC5444k.m9023c((String) AbstractC1147p.m2301M0(uri.getPathSegments()), "android_asset");
    }

    /* renamed from: d */
    public static final int m18816d(AbstractC10102f abstractC10102f, EnumC10885g enumC10885g) {
        if (abstractC10102f instanceof C10879a) {
            return ((C10879a) abstractC10102f).f46281j;
        }
        int ordinal = enumC10885g.ordinal();
        if (ordinal == 0) {
            return Integer.MIN_VALUE;
        }
        if (ordinal == 1) {
            return Integer.MAX_VALUE;
        }
        throw new C0907f();
    }
}
