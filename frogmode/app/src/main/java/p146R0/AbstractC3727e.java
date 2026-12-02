package p146R0;

import android.text.BoringLayout;
import android.text.Layout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;

/* renamed from: R0.e */
/* loaded from: classes3.dex */
public abstract class AbstractC3727e {
    /* renamed from: a */
    public static final BoringLayout m6904a(CharSequence charSequence, TextPaint textPaint, int i8, Layout.Alignment alignment, float f8, float f9, BoringLayout.Metrics metrics, boolean z8, TextUtils.TruncateAt truncateAt, int i9) {
        return new BoringLayout(charSequence, textPaint, i8, alignment, f8, f9, metrics, z8, truncateAt, i9);
    }

    /* renamed from: b */
    public static final BoringLayout.Metrics m6905b(CharSequence charSequence, TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic) {
        if (textDirectionHeuristic.isRtl(charSequence, 0, charSequence.length())) {
            return null;
        }
        return BoringLayout.isBoring(charSequence, textPaint, null);
    }
}
