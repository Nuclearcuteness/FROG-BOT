package p297i2;

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import p172U1.C4681d;
import p189W0.C5179E;
import p199X1.AbstractC5617G;
import p270f2.C7103O;

/* renamed from: i2.c */
/* loaded from: classes3.dex */
public final class C7753c extends AudioDeviceCallback {

    /* renamed from: a */
    public final /* synthetic */ C7103O f31706a;

    public C7753c(C7103O c7103o) {
        this.f31706a = c7103o;
    }

    public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
        C7103O c7103o = this.f31706a;
        c7103o.m12439a(C7752b.m13376b(c7103o.f28566a, (C4681d) c7103o.f28575j, (C5179E) c7103o.f28574i));
    }

    public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
        if (AbstractC5617G.m9304l(audioDeviceInfoArr, (C5179E) this.f31706a.f28574i)) {
            this.f31706a.f28574i = null;
        }
        C7103O c7103o = this.f31706a;
        c7103o.m12439a(C7752b.m13376b(c7103o.f28566a, (C4681d) c7103o.f28575j, (C5179E) c7103o.f28574i));
    }
}
