package p409v1;

import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;
import org.chromium.net.C10375b;
import p396t3.C11053Y0;

/* renamed from: v1.e */
/* loaded from: classes3.dex */
public final class C11452e extends InputConnectionWrapper {

    /* renamed from: a */
    public final /* synthetic */ C11053Y0 f48622a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11452e(InputConnection inputConnection, C11053Y0 c11053y0) {
        super(inputConnection, false);
        this.f48622a = c11053y0;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i8, Bundle bundle) {
        C10375b c10375b = null;
        if (inputContentInfo != null && Build.VERSION.SDK_INT >= 25) {
            c10375b = new C10375b(25, new C11454g(inputContentInfo));
        }
        if (this.f48622a.m18170c(c10375b, i8, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i8, bundle);
    }
}
