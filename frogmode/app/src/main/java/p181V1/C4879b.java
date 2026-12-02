package p181V1;

import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import p095L.RunnableC2755h;
import p199X1.AbstractC5617G;

/* renamed from: V1.b */
/* loaded from: classes3.dex */
public final class C4879b implements AudioManager.OnAudioFocusChangeListener {

    /* renamed from: a */
    public final Handler f19485a;

    /* renamed from: b */
    public final AudioManager.OnAudioFocusChangeListener f19486b;

    public C4879b(AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, Handler handler) {
        this.f19486b = onAudioFocusChangeListener;
        Looper looper = handler.getLooper();
        String str = AbstractC5617G.f22445a;
        this.f19485a = new Handler(looper, null);
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i8) {
        AbstractC5617G.m9285b0(this.f19485a, new RunnableC2755h(this, i8, 2));
    }
}
