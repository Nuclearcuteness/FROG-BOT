package p003A2;

import p172U1.AbstractC4706p0;
import p172U1.C4700m0;
import p172U1.C4704o0;
import p199X1.AbstractC5617G;

/* renamed from: A2.g */
/* loaded from: classes3.dex */
public final class C0069g extends AbstractC0101w {

    /* renamed from: f */
    public final long f227f;

    /* renamed from: g */
    public final long f228g;

    /* renamed from: h */
    public final long f229h;

    /* renamed from: i */
    public final boolean f230i;

    public C0069g(AbstractC4706p0 abstractC4706p0, long j8, long j9, boolean z8) {
        super(abstractC4706p0);
        if (j9 != Long.MIN_VALUE && j9 < j8) {
            throw new C0071h(2, j8, j9);
        }
        boolean z9 = false;
        if (abstractC4706p0.mo41h() != 1) {
            throw new C0071h(0);
        }
        C4704o0 mo40m = abstractC4706p0.mo40m(0, new C4704o0(), 0L);
        long max = Math.max(0L, j8);
        if (!z8 && !mo40m.f18436k && max != 0 && !mo40m.f18433h) {
            throw new C0071h(1);
        }
        long max2 = j9 == Long.MIN_VALUE ? mo40m.f18438m : Math.max(0L, j9);
        long j10 = mo40m.f18438m;
        if (j10 != -9223372036854775807L) {
            max2 = max2 > j10 ? j10 : max2;
            if (max > max2) {
                max = max2;
            }
        }
        this.f227f = max;
        this.f228g = max2;
        this.f229h = max2 != -9223372036854775807L ? max2 - max : -9223372036854775807L;
        if (mo40m.f18434i && (max2 == -9223372036854775807L || (j10 != -9223372036854775807L && max2 == j10))) {
            z9 = true;
        }
        this.f230i = z9;
    }

    @Override // p003A2.AbstractC0101w, p172U1.AbstractC4706p0
    /* renamed from: f */
    public final C4700m0 mo38f(int i8, C4700m0 c4700m0, boolean z8) {
        this.f377e.mo38f(0, c4700m0, z8);
        long j8 = c4700m0.f18399e - this.f227f;
        long j9 = this.f229h;
        c4700m0.m7787i(c4700m0.f18395a, c4700m0.f18396b, 0, j9 != -9223372036854775807L ? j9 - j8 : -9223372036854775807L, j8);
        return c4700m0;
    }

    @Override // p003A2.AbstractC0101w, p172U1.AbstractC4706p0
    /* renamed from: m */
    public final C4704o0 mo40m(int i8, C4704o0 c4704o0, long j8) {
        this.f377e.mo40m(0, c4704o0, 0L);
        long j9 = c4704o0.f18441p;
        long j10 = this.f227f;
        c4704o0.f18441p = j9 + j10;
        c4704o0.f18438m = this.f229h;
        c4704o0.f18434i = this.f230i;
        long j11 = c4704o0.f18437l;
        if (j11 != -9223372036854775807L) {
            long max = Math.max(j11, j10);
            c4704o0.f18437l = max;
            long j12 = this.f228g;
            if (j12 != -9223372036854775807L) {
                max = Math.min(max, j12);
            }
            c4704o0.f18437l = max - j10;
        }
        long m9307m0 = AbstractC5617G.m9307m0(j10);
        long j13 = c4704o0.f18430e;
        if (j13 != -9223372036854775807L) {
            c4704o0.f18430e = j13 + m9307m0;
        }
        long j14 = c4704o0.f18431f;
        if (j14 != -9223372036854775807L) {
            c4704o0.f18431f = j14 + m9307m0;
        }
        return c4704o0;
    }
}
