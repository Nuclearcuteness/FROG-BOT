package p095L;

import android.graphics.Gainmap;
import android.text.GraphemeClusterSegmentFinder;
import android.text.SegmentFinder;
import android.text.TextPaint;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.SelectGesture;

/* renamed from: L.r */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC2765r {
    /* renamed from: h */
    public static /* bridge */ /* synthetic */ Gainmap m4978h(Object obj) {
        return (Gainmap) obj;
    }

    /* renamed from: m */
    public static /* synthetic */ GraphemeClusterSegmentFinder m4983m(CharSequence charSequence, TextPaint textPaint) {
        return new GraphemeClusterSegmentFinder(charSequence, textPaint);
    }

    /* renamed from: n */
    public static /* bridge */ /* synthetic */ SegmentFinder m4984n(Object obj) {
        return (SegmentFinder) obj;
    }

    /* renamed from: o */
    public static /* bridge */ /* synthetic */ HandwritingGesture m4985o(Object obj) {
        return (HandwritingGesture) obj;
    }

    /* renamed from: p */
    public static /* bridge */ /* synthetic */ SelectGesture m4986p(Object obj) {
        return (SelectGesture) obj;
    }

    /* renamed from: s */
    public static /* synthetic */ void m4989s() {
    }

    /* renamed from: u */
    public static /* bridge */ /* synthetic */ boolean m4991u(Object obj) {
        return obj instanceof SelectGesture;
    }
}
