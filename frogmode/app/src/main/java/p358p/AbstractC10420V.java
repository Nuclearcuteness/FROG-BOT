package p358p;

import android.widget.TextView;

/* renamed from: p.V */
/* loaded from: classes3.dex */
public abstract class AbstractC10420V {
    /* renamed from: a */
    public static int m16701a(TextView textView) {
        return textView.getAutoSizeStepGranularity();
    }

    /* renamed from: b */
    public static void m16702b(TextView textView, int i8, int i9, int i10, int i11) {
        textView.setAutoSizeTextTypeUniformWithConfiguration(i8, i9, i10, i11);
    }

    /* renamed from: c */
    public static void m16703c(TextView textView, int[] iArr, int i8) {
        textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i8);
    }

    /* renamed from: d */
    public static boolean m16704d(TextView textView, String str) {
        return textView.setFontVariationSettings(str);
    }
}
