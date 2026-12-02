package p297i2;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.os.Build;
import p172U1.C4681d;
import p199X1.AbstractC5617G;

/* renamed from: i2.A */
/* loaded from: classes3.dex */
public final class C7745A {

    /* renamed from: a */
    public static final C7745A f31652a = new C7745A();

    /* renamed from: b */
    public static final C7745A f31653b = new C7745A();

    /* renamed from: b */
    public static AudioAttributes m13362b(C4681d c4681d, boolean z8) {
        return z8 ? new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build() : (AudioAttributes) c4681d.m7761b().f18262a;
    }

    /* renamed from: a */
    public AudioTrack m13363a(C7761k c7761k, C4681d c4681d, int i8, Context context) {
        AudioTrack.Builder audioAttributes;
        AudioTrack.Builder audioFormat;
        AudioTrack.Builder transferMode;
        AudioTrack.Builder bufferSizeInBytes;
        AudioTrack.Builder sessionId;
        AudioTrack build;
        int i9 = Build.VERSION.SDK_INT;
        boolean z8 = c7761k.f31729d;
        int i10 = c7761k.f31726a;
        int i11 = c7761k.f31728c;
        int i12 = c7761k.f31727b;
        if (i9 < 23) {
            return new AudioTrack(m13362b(c4681d, z8), AbstractC5617G.m9313s(i12, i11, i10), c7761k.f31731f, 1, i8);
        }
        AudioFormat m9313s = AbstractC5617G.m9313s(i12, i11, i10);
        audioAttributes = AbstractC7771u.m13402f().setAudioAttributes(m13362b(c4681d, z8));
        audioFormat = audioAttributes.setAudioFormat(m9313s);
        transferMode = audioFormat.setTransferMode(1);
        bufferSizeInBytes = transferMode.setBufferSizeInBytes(c7761k.f31731f);
        sessionId = bufferSizeInBytes.setSessionId(i8);
        if (i9 >= 29) {
            sessionId.setOffloadedPlayback(c7761k.f31730e);
        }
        if (i9 >= 34 && context != null) {
            sessionId.setContext(context);
        }
        build = sessionId.build();
        return build;
    }
}
