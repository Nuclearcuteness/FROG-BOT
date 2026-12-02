package p394t1;

import android.view.View;

/* renamed from: t1.E */
/* loaded from: classes3.dex */
public abstract class AbstractC10909E {
    /* renamed from: a */
    public static CharSequence m17751a(View view) {
        return view.getAccessibilityPaneTitle();
    }

    /* renamed from: b */
    public static boolean m17752b(View view) {
        return view.isAccessibilityHeading();
    }

    /* renamed from: c */
    public static boolean m17753c(View view) {
        return view.isScreenReaderFocusable();
    }

    /* renamed from: d */
    public static void m17754d(View view, boolean z8) {
        view.setAccessibilityHeading(z8);
    }

    /* renamed from: e */
    public static void m17755e(View view, CharSequence charSequence) {
        view.setAccessibilityPaneTitle(charSequence);
    }

    /* renamed from: f */
    public static void m17756f(View view, boolean z8) {
        view.setScreenReaderFocusable(z8);
    }
}
