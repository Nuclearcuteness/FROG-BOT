package p028D1;

import android.media.session.MediaSessionManager;
import android.text.PrecomputedText;
import android.text.TextPaint;

/* renamed from: D1.F */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC0526F {
    /* renamed from: k */
    public static /* synthetic */ PrecomputedText.Params.Builder m1296k(TextPaint textPaint) {
        return new PrecomputedText.Params.Builder(textPaint);
    }

    /* renamed from: p */
    public static /* synthetic */ void m1301p(int i8, int i9, String str) {
        new MediaSessionManager.RemoteUserInfo(str, i8, i9);
    }

    /* renamed from: x */
    public static /* bridge */ /* synthetic */ boolean m1309x(CharSequence charSequence) {
        return charSequence instanceof PrecomputedText;
    }
}
