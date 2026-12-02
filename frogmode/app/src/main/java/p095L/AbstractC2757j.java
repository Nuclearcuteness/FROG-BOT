package p095L;

import android.text.BoringLayout;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.inputmethod.EditorBoundsInfo;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;

/* renamed from: L.j */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC2757j {
    /* renamed from: d */
    public static /* synthetic */ BoringLayout m4945d(CharSequence charSequence, TextPaint textPaint, int i8, Layout.Alignment alignment, float f8, float f9, BoringLayout.Metrics metrics, boolean z8, boolean z9, TextUtils.TruncateAt truncateAt, int i9) {
        return new BoringLayout(charSequence, textPaint, i8, alignment, f8, f9, metrics, z8, truncateAt, i9, z9);
    }

    /* renamed from: f */
    public static /* synthetic */ EditorBoundsInfo.Builder m4947f() {
        return new EditorBoundsInfo.Builder();
    }

    /* renamed from: i */
    public static /* bridge */ /* synthetic */ OnBackInvokedCallback m4950i(Object obj) {
        return (OnBackInvokedCallback) obj;
    }

    /* renamed from: l */
    public static /* bridge */ /* synthetic */ OnBackInvokedDispatcher m4953l(Object obj) {
        return (OnBackInvokedDispatcher) obj;
    }
}
