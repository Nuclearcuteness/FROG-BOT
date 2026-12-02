package p403u3;

import android.media.session.MediaController;
import android.net.Uri;
import android.os.Bundle;

/* renamed from: u3.F */
/* loaded from: classes3.dex */
public class C11260F extends C11259E {
    @Override // org.chromium.net.C10375b
    /* renamed from: U */
    public final void mo16623U() {
        ((MediaController.TransportControls) this.f44270n).prepare();
    }

    @Override // org.chromium.net.C10375b
    /* renamed from: V */
    public final void mo16624V(String str, Bundle bundle) {
        ((MediaController.TransportControls) this.f44270n).prepareFromMediaId(str, bundle);
    }

    @Override // org.chromium.net.C10375b
    /* renamed from: W */
    public final void mo16625W(String str, Bundle bundle) {
        ((MediaController.TransportControls) this.f44270n).prepareFromSearch(str, bundle);
    }

    @Override // org.chromium.net.C10375b
    /* renamed from: X */
    public final void mo16626X(Uri uri, Bundle bundle) {
        ((MediaController.TransportControls) this.f44270n).prepareFromUri(uri, bundle);
    }
}
