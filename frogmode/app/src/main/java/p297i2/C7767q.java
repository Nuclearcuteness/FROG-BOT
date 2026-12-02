package p297i2;

import android.media.AudioTrack;
import p189W0.C5179E;

/* renamed from: i2.q */
/* loaded from: classes3.dex */
public final class C7767q {

    /* renamed from: a */
    public final C7766p f31745a;

    /* renamed from: b */
    public final int f31746b;

    /* renamed from: c */
    public final C5179E f31747c;

    /* renamed from: d */
    public int f31748d;

    /* renamed from: e */
    public long f31749e;

    /* renamed from: f */
    public long f31750f;

    /* renamed from: g */
    public long f31751g;

    /* renamed from: h */
    public long f31752h;

    /* renamed from: i */
    public long f31753i;

    public C7767q(AudioTrack audioTrack, C5179E c5179e) {
        this.f31745a = new C7766p(audioTrack);
        this.f31746b = audioTrack.getSampleRate();
        this.f31747c = c5179e;
        m13379a(0);
    }

    /* renamed from: a */
    public final void m13379a(int i8) {
        this.f31748d = i8;
        if (i8 == 0) {
            this.f31751g = 0L;
            this.f31752h = -1L;
            this.f31753i = -9223372036854775807L;
            this.f31749e = System.nanoTime() / 1000;
            this.f31750f = 10000L;
            return;
        }
        if (i8 == 1) {
            this.f31750f = 10000L;
            return;
        }
        if (i8 == 2 || i8 == 3) {
            this.f31750f = 10000000L;
        } else {
            if (i8 != 4) {
                throw new IllegalStateException();
            }
            this.f31750f = 500000L;
        }
    }
}
