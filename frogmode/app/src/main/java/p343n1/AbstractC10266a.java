package p343n1;

import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.ext.SdkExtensions;
import android.view.View;
import android.view.Window;

/* renamed from: n1.a */
/* loaded from: classes3.dex */
public abstract class AbstractC10266a {
    /* renamed from: a */
    public static Icon m16375a(Uri uri) {
        return Icon.createWithAdaptiveBitmapContentUri(uri);
    }

    /* renamed from: b */
    public static void m16376b(int i8) {
        SdkExtensions.getExtensionVersion(i8);
    }

    /* renamed from: c */
    public static void m16377c(Window window, boolean z8) {
        View decorView = window.getDecorView();
        int systemUiVisibility = decorView.getSystemUiVisibility();
        decorView.setSystemUiVisibility(z8 ? systemUiVisibility & (-257) : systemUiVisibility | 256);
        window.setDecorFitsSystemWindows(z8);
    }
}
