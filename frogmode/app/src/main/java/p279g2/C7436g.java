package p279g2;

import java.util.Locale;
import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p199X1.AbstractC5617G;

/* renamed from: g2.g */
/* loaded from: classes3.dex */
public final class C7436g {

    /* renamed from: a */
    public int f30607a;

    /* renamed from: b */
    public int f30608b;

    /* renamed from: c */
    public int f30609c;

    /* renamed from: d */
    public int f30610d;

    /* renamed from: e */
    public int f30611e;

    /* renamed from: f */
    public int f30612f;

    /* renamed from: g */
    public int f30613g;

    /* renamed from: h */
    public int f30614h;

    /* renamed from: i */
    public int f30615i;

    /* renamed from: j */
    public int f30616j;

    /* renamed from: k */
    public long f30617k;

    /* renamed from: l */
    public int f30618l;

    public final String toString() {
        int i8 = this.f30607a;
        int i9 = this.f30608b;
        int i10 = this.f30609c;
        int i11 = this.f30610d;
        int i12 = this.f30611e;
        int i13 = this.f30612f;
        int i14 = this.f30613g;
        int i15 = this.f30614h;
        int i16 = this.f30615i;
        int i17 = this.f30616j;
        long j8 = this.f30617k;
        int i18 = this.f30618l;
        String str = AbstractC5617G.f22445a;
        Locale locale = Locale.US;
        StringBuilder m517r = AbstractC0203L.m517r(i8, i9, "DecoderCounters {\n decoderInits=", ",\n decoderReleases=", "\n queuedInputBuffers=");
        AbstractC5147m.m8424C(m517r, i10, "\n skippedInputBuffers=", i11, "\n renderedOutputBuffers=");
        AbstractC5147m.m8424C(m517r, i12, "\n skippedOutputBuffers=", i13, "\n droppedBuffers=");
        AbstractC5147m.m8424C(m517r, i14, "\n droppedInputBuffers=", i15, "\n maxConsecutiveDroppedBuffers=");
        AbstractC5147m.m8424C(m517r, i16, "\n droppedToKeyframeEvents=", i17, "\n totalVideoFrameProcessingOffsetUs=");
        m517r.append(j8);
        m517r.append("\n videoFrameProcessingOffsetCount=");
        m517r.append(i18);
        m517r.append("\n}");
        return m517r.toString();
    }
}
