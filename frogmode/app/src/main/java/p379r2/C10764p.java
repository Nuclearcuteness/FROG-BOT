package p379r2;

import p172U1.C4711s;

/* renamed from: r2.p */
/* loaded from: classes3.dex */
public final class C10764p extends Exception {

    /* renamed from: m */
    public final String f45766m;

    /* renamed from: n */
    public final boolean f45767n;

    /* renamed from: o */
    public final C10762n f45768o;

    /* renamed from: p */
    public final String f45769p;

    public C10764p(C4711s c4711s, C10770v c10770v, boolean z8, int i8) {
        this("Decoder init failed: [" + i8 + "], " + c4711s, c10770v, c4711s.f18564n, z8, null, "androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_" + (i8 < 0 ? "neg_" : "") + Math.abs(i8));
    }

    public C10764p(String str, Throwable th, String str2, boolean z8, C10762n c10762n, String str3) {
        super(str, th);
        this.f45766m = str2;
        this.f45767n = z8;
        this.f45768o = c10762n;
        this.f45769p = str3;
    }
}
