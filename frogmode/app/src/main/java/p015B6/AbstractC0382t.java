package p015B6;

import android.graphics.Point;
import android.graphics.Rect;
import android.media.metrics.PlaybackMetrics;
import android.view.ScrollCaptureCallback;
import android.view.ScrollCaptureSession;
import android.view.ScrollCaptureTarget;
import android.view.View;

/* renamed from: B6.t */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC0382t {
    /* renamed from: i */
    public static /* synthetic */ PlaybackMetrics.Builder m905i() {
        return new PlaybackMetrics.Builder();
    }

    /* renamed from: l */
    public static /* bridge */ /* synthetic */ ScrollCaptureSession m908l(Object obj) {
        return (ScrollCaptureSession) obj;
    }

    /* renamed from: m */
    public static /* synthetic */ ScrollCaptureTarget m909m(View view, Rect rect, Point point, ScrollCaptureCallback scrollCaptureCallback) {
        return new ScrollCaptureTarget(view, rect, point, scrollCaptureCallback);
    }
}
