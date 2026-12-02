package p095L;

import android.os.CancellationSignal;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.PreviewableHandwritingGesture;
import java.util.concurrent.Executor;
import java.util.function.IntConsumer;
import p070I0.InterfaceC1614j1;
import p078J.C1860h0;
import p112N.C3117N;
import p186V6.InterfaceC5042c;

/* renamed from: L.i */
/* loaded from: classes3.dex */
public final class C2756i {

    /* renamed from: a */
    public static final C2756i f9783a = new C2756i();

    /* renamed from: a */
    public final void m4940a(C1860h0 c1860h0, C3117N c3117n, HandwritingGesture handwritingGesture, InterfaceC1614j1 interfaceC1614j1, Executor executor, IntConsumer intConsumer, InterfaceC5042c interfaceC5042c) {
        int m5028i = c1860h0 != null ? C2768u.f9795a.m5028i(c1860h0, handwritingGesture, c3117n, interfaceC1614j1, interfaceC5042c) : 3;
        if (intConsumer == null) {
            return;
        }
        if (executor != null) {
            executor.execute(new RunnableC2755h(intConsumer, m5028i, 0));
        } else {
            intConsumer.accept(m5028i);
        }
    }

    /* renamed from: b */
    public final boolean m4941b(C1860h0 c1860h0, C3117N c3117n, PreviewableHandwritingGesture previewableHandwritingGesture, CancellationSignal cancellationSignal) {
        if (c1860h0 != null) {
            return C2768u.f9795a.m5026A(c1860h0, previewableHandwritingGesture, c3117n, cancellationSignal);
        }
        return false;
    }
}
