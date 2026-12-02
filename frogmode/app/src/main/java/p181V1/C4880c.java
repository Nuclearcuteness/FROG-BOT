package p181V1;

import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import p055G2.AbstractC1225j;
import p172U1.C4681d;
import p304j$.util.Objects;

/* renamed from: V1.c */
/* loaded from: classes3.dex */
public final class C4880c {

    /* renamed from: a */
    public final int f19487a;

    /* renamed from: b */
    public final AudioManager.OnAudioFocusChangeListener f19488b;

    /* renamed from: c */
    public final Handler f19489c;

    /* renamed from: d */
    public final C4681d f19490d;

    /* renamed from: e */
    public final boolean f19491e;

    /* renamed from: f */
    public final Object f19492f;

    public C4880c(int i8, AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, Handler handler, C4681d c4681d, boolean z8) {
        AudioFocusRequest.Builder audioAttributes;
        AudioFocusRequest.Builder willPauseWhenDucked;
        AudioFocusRequest.Builder onAudioFocusChangeListener2;
        AudioFocusRequest build;
        this.f19487a = i8;
        this.f19489c = handler;
        this.f19490d = c4681d;
        this.f19491e = z8;
        int i9 = Build.VERSION.SDK_INT;
        if (i9 < 26) {
            this.f19488b = new C4879b(onAudioFocusChangeListener, handler);
        } else {
            this.f19488b = onAudioFocusChangeListener;
        }
        if (i9 < 26) {
            this.f19492f = null;
            return;
        }
        audioAttributes = AbstractC1225j.m2536g(i8).setAudioAttributes((AudioAttributes) c4681d.m7761b().f18262a);
        willPauseWhenDucked = audioAttributes.setWillPauseWhenDucked(z8);
        onAudioFocusChangeListener2 = willPauseWhenDucked.setOnAudioFocusChangeListener(onAudioFocusChangeListener, handler);
        build = onAudioFocusChangeListener2.build();
        this.f19492f = build;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4880c)) {
            return false;
        }
        C4880c c4880c = (C4880c) obj;
        return this.f19487a == c4880c.f19487a && this.f19491e == c4880c.f19491e && Objects.equals(this.f19488b, c4880c.f19488b) && Objects.equals(this.f19489c, c4880c.f19489c) && Objects.equals(this.f19490d, c4880c.f19490d);
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f19487a), this.f19488b, this.f19489c, this.f19490d, Boolean.valueOf(this.f19491e));
    }
}
