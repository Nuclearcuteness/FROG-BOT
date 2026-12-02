package p411v3;

import p188W.AbstractC5147m;
import p395t2.AbstractC10980c;

/* renamed from: v3.n0 */
/* loaded from: classes3.dex */
public final class C11517n0 {

    /* renamed from: l */
    public static final C11517n0 f49012l = new C11517n0(-1, 1, -1, -1, 1.0f, -1, -1, -1, -1, -1, -1);

    /* renamed from: a */
    public final int f49013a;

    /* renamed from: b */
    public final int f49014b;

    /* renamed from: c */
    public final int f49015c;

    /* renamed from: d */
    public final int f49016d;

    /* renamed from: e */
    public final float f49017e;

    /* renamed from: f */
    public final int f49018f;

    /* renamed from: g */
    public final int f49019g;

    /* renamed from: h */
    public final long f49020h;

    /* renamed from: i */
    public final int f49021i;

    /* renamed from: j */
    public final int f49022j;

    /* renamed from: k */
    public final int f49023k;

    public C11517n0(int i8, int i9, int i10, int i11, float f8, int i12, int i13, long j8, int i14, int i15, int i16) {
        this.f49013a = i8;
        this.f49014b = i9;
        this.f49015c = i10;
        this.f49016d = i11;
        this.f49017e = f8;
        this.f49018f = i12;
        this.f49019g = i13;
        this.f49020h = j8;
        this.f49021i = i14;
        this.f49022j = i15;
        this.f49023k = i16;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11517n0)) {
            return false;
        }
        C11517n0 c11517n0 = (C11517n0) obj;
        return this.f49013a == c11517n0.f49013a && this.f49014b == c11517n0.f49014b && this.f49015c == c11517n0.f49015c && this.f49016d == c11517n0.f49016d && this.f49017e == c11517n0.f49017e && this.f49018f == c11517n0.f49018f && this.f49019g == c11517n0.f49019g && this.f49020h == c11517n0.f49020h && this.f49021i == c11517n0.f49021i && this.f49022j == c11517n0.f49022j && this.f49023k == c11517n0.f49023k;
    }

    public final int hashCode() {
        int m17928j = (((AbstractC10980c.m17928j(this.f49017e, (((((((217 + this.f49013a) * 31) + this.f49014b) * 31) + this.f49015c) * 31) + this.f49016d) * 31, 31) + this.f49018f) * 31) + this.f49019g) * 31;
        long j8 = this.f49020h;
        return ((((((m17928j + ((int) (j8 ^ (j8 >>> 32)))) * 31) + this.f49021i) * 31) + this.f49022j) * 31) + this.f49023k;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VideoEncoderSettings{bitrate=");
        sb.append(this.f49013a);
        sb.append(", bitrateMode=");
        sb.append(this.f49014b);
        sb.append(", profile=");
        sb.append(this.f49015c);
        sb.append(", level=");
        sb.append(this.f49016d);
        sb.append(", iFrameIntervalSeconds=");
        sb.append(this.f49017e);
        sb.append(", operatingRate=");
        sb.append(this.f49018f);
        sb.append(", priority=");
        sb.append(this.f49019g);
        sb.append(", repeatPreviousFrameIntervalUs=");
        sb.append(this.f49020h);
        sb.append(", maxBFrames=");
        sb.append(this.f49021i);
        sb.append(", numNonBidirectionalTemporalLayers=");
        sb.append(this.f49022j);
        sb.append(", numBidirectionalTemporalLayers=");
        return AbstractC5147m.m8446q(sb, this.f49023k, '}');
    }
}
