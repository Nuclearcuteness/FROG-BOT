package p096L0;

import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;

/* renamed from: L0.c */
/* loaded from: classes3.dex */
public abstract class AbstractC2776c {
    /* renamed from: a */
    public static AutofillId m5068a(ContentCaptureSession contentCaptureSession, AutofillId autofillId, long j8) {
        return contentCaptureSession.newAutofillId(autofillId, j8);
    }

    /* renamed from: b */
    public static ViewStructure m5069b(ContentCaptureSession contentCaptureSession, View view) {
        return contentCaptureSession.newViewStructure(view);
    }

    /* renamed from: c */
    public static ViewStructure m5070c(ContentCaptureSession contentCaptureSession, AutofillId autofillId, long j8) {
        return contentCaptureSession.newVirtualViewStructure(autofillId, j8);
    }

    /* renamed from: d */
    public static void m5071d(ContentCaptureSession contentCaptureSession, ViewStructure viewStructure) {
        contentCaptureSession.notifyViewAppeared(viewStructure);
    }

    /* renamed from: e */
    public static void m5072e(ContentCaptureSession contentCaptureSession, AutofillId autofillId, CharSequence charSequence) {
        contentCaptureSession.notifyViewTextChanged(autofillId, charSequence);
    }

    /* renamed from: f */
    public static void m5073f(ContentCaptureSession contentCaptureSession, AutofillId autofillId, long[] jArr) {
        contentCaptureSession.notifyViewsDisappeared(autofillId, jArr);
    }
}
