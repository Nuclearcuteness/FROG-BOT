package p189W0;

import android.os.CancellationSignal;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.PreviewableHandwritingGesture;
import java.util.concurrent.Executor;
import java.util.function.IntConsumer;
import p095L.InputConnectionC2745E;

/* renamed from: W0.s */
/* loaded from: classes3.dex */
public final class C5205s extends C5204r {
    @Override // android.view.inputmethod.InputConnection
    public final void performHandwritingGesture(HandwritingGesture handwritingGesture, Executor executor, IntConsumer intConsumer) {
        InputConnectionC2745E inputConnectionC2745E = this.f20949b;
        if (inputConnectionC2745E != null) {
            inputConnectionC2745E.performHandwritingGesture(handwritingGesture, executor, intConsumer);
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean previewHandwritingGesture(PreviewableHandwritingGesture previewableHandwritingGesture, CancellationSignal cancellationSignal) {
        InputConnectionC2745E inputConnectionC2745E = this.f20949b;
        if (inputConnectionC2745E != null) {
            return inputConnectionC2745E.previewHandwritingGesture(previewableHandwritingGesture, cancellationSignal);
        }
        return false;
    }
}
