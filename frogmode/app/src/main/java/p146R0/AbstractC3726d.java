package p146R0;

import android.text.BoringLayout;
import android.text.Layout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import p095L.AbstractC2757j;

/* renamed from: R0.d */
/* loaded from: classes.dex */
public abstract class AbstractC3726d {
    /* renamed from: a */
    public static final BoringLayout m6901a(CharSequence charSequence, TextPaint textPaint, int i8, Layout.Alignment alignment, float f8, float f9, BoringLayout.Metrics metrics, boolean z8, boolean z9, TextUtils.TruncateAt truncateAt, int i9) {
        return AbstractC2757j.m4945d(charSequence, textPaint, i8, alignment, f8, f9, metrics, z8, z9, truncateAt, i9);
    }

    /* renamed from: b */
    public static final BoringLayout.Metrics m6902b(CharSequence charSequence, TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic) {
        BoringLayout.Metrics isBoring;
        isBoring = BoringLayout.isBoring(charSequence, textPaint, textDirectionHeuristic, true, null);
        return isBoring;
    }

    /* renamed from: c */
    public static final boolean m6903c(BoringLayout boringLayout) {
        boolean isFallbackLineSpacingEnabled;
        isFallbackLineSpacingEnabled = boringLayout.isFallbackLineSpacingEnabled();
        return isFallbackLineSpacingEnabled;
    }
}
