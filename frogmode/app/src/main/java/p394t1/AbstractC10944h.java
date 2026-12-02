package p394t1;

import android.graphics.Insets;
import android.view.DisplayCutout;
import android.view.Window;
import android.view.accessibility.AccessibilityNodeInfo;

/* renamed from: t1.h */
/* loaded from: classes.dex */
public abstract class AbstractC10944h {
    /* renamed from: a */
    public static CharSequence m17856a(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getStateDescription();
    }

    /* renamed from: b */
    public static Insets m17857b(DisplayCutout displayCutout) {
        return displayCutout.getWaterfallInsets();
    }

    /* renamed from: c */
    public static void m17858c(Window window, boolean z8) {
        window.setDecorFitsSystemWindows(z8);
    }

    /* renamed from: d */
    public static void m17859d(AccessibilityNodeInfo accessibilityNodeInfo, CharSequence charSequence) {
        accessibilityNodeInfo.setStateDescription(charSequence);
    }
}
