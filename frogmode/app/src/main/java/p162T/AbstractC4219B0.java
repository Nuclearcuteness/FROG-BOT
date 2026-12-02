package p162T;

import p179V.AbstractC4830k;
import p188W.C5155q;
import p333m0.AbstractC10108l;
import p359p0.C10548x;
import p415w.C11700w;

/* renamed from: T.B0 */
/* loaded from: classes3.dex */
public abstract class AbstractC4219B0 {

    /* renamed from: a */
    public static final float f15810a = AbstractC4830k.f19289a;

    /* renamed from: a */
    public static C11700w m7372a(boolean z8, long j8, long j9, C5155q c5155q, int i8) {
        if ((i8 & 4) != 0) {
            j8 = AbstractC4380k0.m7493d(AbstractC4830k.f19303o, c5155q);
        }
        if ((i8 & 8) != 0) {
            j9 = C10548x.f44720h;
        }
        C10548x.m17061c(AbstractC4830k.f19293e, AbstractC4380k0.m7493d(AbstractC4830k.f19301m, c5155q));
        int i9 = C10548x.f44722j;
        float f8 = AbstractC4830k.f19298j;
        float f9 = AbstractC4830k.f19296h;
        if (z8) {
            j8 = j9;
        }
        if (z8) {
            f8 = f9;
        }
        return AbstractC10108l.m16105H(f8, j8);
    }

    /* renamed from: b */
    public static C4417r2 m7373b(C5155q c5155q) {
        return m7375d((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a));
    }

    /* renamed from: c */
    public static C4417r2 m7374c(long j8, long j9, long j10, long j11, C5155q c5155q, int i8) {
        long j12 = (i8 & 1) != 0 ? C10548x.f44721i : j8;
        long j13 = (i8 & 2) != 0 ? C10548x.f44721i : j9;
        long j14 = C10548x.f44721i;
        return m7375d((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).m7509a(j12, j13, j14, j14, j14, j14, j14, j14, j10, j14, j11, j14, j14);
    }

    /* renamed from: d */
    public static C4417r2 m7375d(C4370i0 c4370i0) {
        C4417r2 c4417r2 = c4370i0.f16761Q;
        if (c4417r2 != null) {
            return c4417r2;
        }
        long j8 = C10548x.f44720h;
        long m7492c = AbstractC4380k0.m7492c(c4370i0, AbstractC4830k.f19306r);
        int i8 = AbstractC4830k.f19309u;
        long m7492c2 = AbstractC4380k0.m7492c(c4370i0, i8);
        long m7492c3 = AbstractC4380k0.m7492c(c4370i0, i8);
        long m17061c = C10548x.m17061c(0.38f, AbstractC4380k0.m7492c(c4370i0, 18));
        int i9 = AbstractC4830k.f19307s;
        long m7492c4 = AbstractC4380k0.m7492c(c4370i0, i9);
        float f8 = AbstractC4830k.f19299k;
        long m17061c2 = C10548x.m17061c(f8, m7492c4);
        long m17061c3 = C10548x.m17061c(f8, AbstractC4380k0.m7492c(c4370i0, i9));
        long m7492c5 = AbstractC4380k0.m7492c(c4370i0, AbstractC4830k.f19302n);
        long m17061c4 = C10548x.m17061c(AbstractC4830k.f19292d, AbstractC4380k0.m7492c(c4370i0, AbstractC4830k.f19300l));
        long m7492c6 = AbstractC4380k0.m7492c(c4370i0, AbstractC4830k.f19305q);
        int i10 = AbstractC4830k.f19308t;
        C4417r2 c4417r22 = new C4417r2(j8, m7492c, m7492c2, m7492c3, j8, m17061c, m17061c2, m17061c3, m7492c5, m17061c4, m7492c6, AbstractC4380k0.m7492c(c4370i0, i10), AbstractC4380k0.m7492c(c4370i0, i10));
        c4370i0.f16761Q = c4417r22;
        return c4417r22;
    }
}
