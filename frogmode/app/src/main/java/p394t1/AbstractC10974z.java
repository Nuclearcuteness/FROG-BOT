package p394t1;

import android.view.View;
import android.view.WindowInsets;

/* renamed from: t1.z */
/* loaded from: classes3.dex */
public abstract class AbstractC10974z {
    /* renamed from: a */
    public static WindowInsets m17894a(View view, WindowInsets windowInsets) {
        return view.dispatchApplyWindowInsets(windowInsets);
    }

    /* renamed from: b */
    public static WindowInsets m17895b(View view, WindowInsets windowInsets) {
        return view.onApplyWindowInsets(windowInsets);
    }

    /* renamed from: c */
    public static void m17896c(View view) {
        view.requestApplyInsets();
    }
}
