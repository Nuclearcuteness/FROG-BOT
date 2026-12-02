package p297i2;

import android.media.AudioTrack;
import android.media.AudioTrack$StreamEventCallback;
import android.support.v4.media.session.C6062z;
import p189W0.C5179E;
import p279g2.C7405G;

/* renamed from: i2.y */
/* loaded from: classes3.dex */
public final class C7775y extends AudioTrack$StreamEventCallback {

    /* renamed from: a */
    public final /* synthetic */ C6062z f31808a;

    public C7775y(C6062z c6062z) {
        this.f31808a = c6062z;
    }

    public final void onDataRequest(AudioTrack audioTrack, int i8) {
        C7776z c7776z;
        C5179E c5179e;
        C7405G c7405g;
        if (audioTrack.equals(((C7776z) this.f31808a.f24123p).f31875x) && (c5179e = (c7776z = (C7776z) this.f31808a.f24123p).f31871t) != null && c7776z.f31835X && (c7405g = ((C7746B) c5179e.f20878n).f45809T) != null) {
            c7405g.m12814a();
        }
    }

    public final void onPresentationEnded(AudioTrack audioTrack) {
        if (audioTrack.equals(((C7776z) this.f31808a.f24123p).f31875x)) {
            ((C7776z) this.f31808a.f24123p).f31834W = true;
        }
    }

    public final void onTearDown(AudioTrack audioTrack) {
        C7776z c7776z;
        C5179E c5179e;
        C7405G c7405g;
        if (audioTrack.equals(((C7776z) this.f31808a.f24123p).f31875x) && (c5179e = (c7776z = (C7776z) this.f31808a.f24123p).f31871t) != null && c7776z.f31835X && (c7405g = ((C7746B) c5179e.f20878n).f45809T) != null) {
            c7405g.m12814a();
        }
    }
}
