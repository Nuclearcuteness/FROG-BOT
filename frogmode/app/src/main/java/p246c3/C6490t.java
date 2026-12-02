package p246c3;

import p129P.AbstractC3489c;
import p199X1.AbstractC5617G;

/* renamed from: c3.t */
/* loaded from: classes3.dex */
public final class C6490t {

    /* renamed from: a */
    public final C6487q f26205a;

    /* renamed from: b */
    public final int f26206b;

    /* renamed from: c */
    public final long[] f26207c;

    /* renamed from: d */
    public final int[] f26208d;

    /* renamed from: e */
    public final int f26209e;

    /* renamed from: f */
    public final long[] f26210f;

    /* renamed from: g */
    public final int[] f26211g;

    /* renamed from: h */
    public final long f26212h;

    public C6490t(C6487q c6487q, long[] jArr, int[] iArr, int i8, long[] jArr2, int[] iArr2, long j8) {
        AbstractC3489c.m6489z(iArr.length == jArr2.length);
        AbstractC3489c.m6489z(jArr.length == jArr2.length);
        AbstractC3489c.m6489z(iArr2.length == jArr2.length);
        this.f26205a = c6487q;
        this.f26207c = jArr;
        this.f26208d = iArr;
        this.f26209e = i8;
        this.f26210f = jArr2;
        this.f26211g = iArr2;
        this.f26212h = j8;
        this.f26206b = jArr.length;
        if (iArr2.length > 0) {
            int length = iArr2.length - 1;
            iArr2[length] = iArr2[length] | 536870912;
        }
    }

    /* renamed from: a */
    public final int m11257a(long j8) {
        long[] jArr = this.f26210f;
        for (int m9282a = AbstractC5617G.m9282a(jArr, j8, true); m9282a < jArr.length; m9282a++) {
            if ((this.f26211g[m9282a] & 1) != 0) {
                return m9282a;
            }
        }
        return -1;
    }
}
