package p307j1;

import android.app.Activity;
import android.content.Context;

/* renamed from: j1.a */
/* loaded from: classes.dex */
public abstract class AbstractC8889a {
    /* renamed from: a */
    public static int m14761a(Context context, int i8) {
        return context.getColor(i8);
    }

    /* renamed from: b */
    public static Object m14762b(Context context, Class cls) {
        return context.getSystemService(cls);
    }

    /* renamed from: c */
    public static String m14763c(Context context, Class cls) {
        return context.getSystemServiceName(cls);
    }

    /* renamed from: d */
    public static void m14764d(Activity activity, String[] strArr, int i8) {
        activity.requestPermissions(strArr, i8);
    }
}
