package p411v3;

import p129P.AbstractC3489c;
import p172U1.C4662M;
import p172U1.InterfaceC4703o;
import p181V1.InterfaceC4885h;
import p301i6.C8316O;
import p304j$.util.Objects;

/* renamed from: v3.z */
/* loaded from: classes3.dex */
public final class C11534z {

    /* renamed from: a */
    public final C4662M f49111a;

    /* renamed from: b */
    public final boolean f49112b;

    /* renamed from: c */
    public final boolean f49113c;

    /* renamed from: d */
    public final long f49114d;

    /* renamed from: e */
    public final int f49115e;

    /* renamed from: f */
    public final C11469E f49116f;

    public C11534z(C4662M c4662m, boolean z8, boolean z9, long j8, int i8, C11469E c11469e) {
        AbstractC3489c.m6425E("Audio and video cannot both be removed", (z8 && z9) ? false : true);
        if (m18809c(c4662m)) {
            AbstractC3489c.m6489z(j8 != -9223372036854775807L);
            AbstractC3489c.m6489z(!z8 && c11469e.f48709a.isEmpty());
        }
        this.f49111a = c4662m;
        this.f49112b = z8;
        this.f49113c = z9;
        this.f49114d = j8;
        this.f49115e = i8;
        this.f49116f = c11469e;
    }

    /* renamed from: c */
    public static boolean m18809c(C4662M c4662m) {
        return Objects.equals(c4662m.f18120a, "androidx-media3-GapMediaItem");
    }

    /* renamed from: a */
    public final C11533y m18810a() {
        C11533y c11533y = new C11533y();
        c11533y.f49105a = this.f49111a;
        c11533y.f49106b = this.f49112b;
        c11533y.f49107c = this.f49113c;
        c11533y.f49108d = this.f49114d;
        c11533y.f49109e = this.f49115e;
        c11533y.f49110f = this.f49116f;
        return c11533y;
    }

    /* renamed from: b */
    public final long m18811b(long j8) {
        long j9;
        boolean z8 = this.f49112b;
        C11469E c11469e = this.f49116f;
        long j10 = -9223372036854775807L;
        if (z8) {
            j9 = -9223372036854775807L;
        } else {
            C8316O listIterator = c11469e.f48709a.listIterator(0);
            j9 = j8;
            while (listIterator.hasNext()) {
                j9 = ((InterfaceC4885h) listIterator.next()).mo8139i(j9);
            }
        }
        if (!this.f49113c) {
            C8316O listIterator2 = c11469e.f48710b.listIterator(0);
            while (listIterator2.hasNext()) {
                j8 = ((InterfaceC4703o) listIterator2.next()).mo7690d(j8);
            }
            j10 = j8;
        }
        return Math.max(j9, j10);
    }
}
