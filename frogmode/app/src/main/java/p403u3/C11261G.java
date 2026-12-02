package p403u3;

import android.media.session.MediaController;

/* renamed from: u3.G */
/* loaded from: classes3.dex */
public final class C11261G extends C11260F {
    @Override // org.chromium.net.C10375b
    /* renamed from: a0 */
    public final void mo16629a0(float f8) {
        if (f8 == 0.0f) {
            throw new IllegalArgumentException("speed must not be zero");
        }
        ((MediaController.TransportControls) this.f44270n).setPlaybackSpeed(f8);
    }
}
