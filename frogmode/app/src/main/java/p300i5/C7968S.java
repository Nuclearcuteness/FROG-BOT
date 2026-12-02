package p300i5;

import android.content.Context;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import p174U3.AbstractC4759u;
import p188W.C5089I;
import p188W.InterfaceC5087H;
import p199X1.C5640w;
import p279g2.C7428c;

/* renamed from: i5.S */
/* loaded from: classes3.dex */
public final class C7968S implements InterfaceC5087H {

    /* renamed from: a */
    public final /* synthetic */ AudioFocusRequest f33301a;

    /* renamed from: b */
    public final /* synthetic */ AudioManager f33302b;

    /* renamed from: c */
    public final /* synthetic */ C7428c f33303c;

    /* renamed from: d */
    public final /* synthetic */ Context f33304d;

    /* renamed from: e */
    public final /* synthetic */ C5640w f33305e;

    public C7968S(C5089I c5089i, AudioFocusRequest audioFocusRequest, AudioManager audioManager, C7428c c7428c, Context context, C5640w c5640w) {
        this.f33301a = audioFocusRequest;
        this.f33302b = audioManager;
        this.f33303c = c7428c;
        this.f33304d = context;
        this.f33305e = c5640w;
    }

    @Override // p188W.InterfaceC5087H
    /* renamed from: a */
    public final void mo353a() {
        AudioFocusRequest audioFocusRequest;
        try {
            this.f33304d.unregisterReceiver(this.f33305e);
        } catch (Throwable th) {
            AbstractC4759u.m7903z(th);
        }
        int i8 = Build.VERSION.SDK_INT;
        AudioManager audioManager = this.f33302b;
        if (i8 < 26 || (audioFocusRequest = this.f33301a) == null) {
            audioManager.abandonAudioFocus(this.f33303c);
        } else {
            audioManager.abandonAudioFocusRequest(audioFocusRequest);
        }
    }
}
