package p189W0;

import android.os.Bundle;
import android.view.inputmethod.InputContentInfo;
import p095L.InputConnectionC2745E;

/* renamed from: W0.r */
/* loaded from: classes3.dex */
public class C5204r extends C5203q {
    @Override // p189W0.InputConnectionC5202p, android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i8, Bundle bundle) {
        InputConnectionC2745E inputConnectionC2745E = this.f20949b;
        if (inputConnectionC2745E != null) {
            return inputConnectionC2745E.commitContent(inputContentInfo, i8, bundle);
        }
        return false;
    }
}
