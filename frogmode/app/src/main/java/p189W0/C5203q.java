package p189W0;

import android.os.Handler;
import p095L.InputConnectionC2745E;

/* renamed from: W0.q */
/* loaded from: classes3.dex */
public class C5203q extends InputConnectionC5202p {
    @Override // p189W0.InputConnectionC5202p
    /* renamed from: a */
    public final void mo8689a(InputConnectionC2745E inputConnectionC2745E) {
        inputConnectionC2745E.closeConnection();
    }

    @Override // p189W0.InputConnectionC5202p, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i8, int i9) {
        InputConnectionC2745E inputConnectionC2745E = this.f20949b;
        if (inputConnectionC2745E != null) {
            return inputConnectionC2745E.deleteSurroundingTextInCodePoints(i8, i9);
        }
        return false;
    }

    @Override // p189W0.InputConnectionC5202p, android.view.inputmethod.InputConnection
    public final Handler getHandler() {
        return null;
    }
}
