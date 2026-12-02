package p162T;

import androidx.compose.foundation.layout.AbstractC6075a;
import p008B.C0253r0;
import p179V.AbstractC4827h;
import p179V.AbstractC4835p;
import p188W.C5155q;
import p359p0.C10548x;

/* renamed from: T.E */
/* loaded from: classes.dex */
public abstract class AbstractC4233E {

    /* renamed from: a */
    public static final C0253r0 f15900a;

    /* renamed from: b */
    public static final C0253r0 f15901b;

    /* renamed from: c */
    public static final float f15902c;

    /* renamed from: d */
    public static final float f15903d;

    static {
        float f8 = 24;
        float f9 = 8;
        f15900a = new C0253r0(f8, f9, f8, f9);
        float f10 = 16;
        AbstractC6075a.m10191b(f10, f9, f8, f9);
        float f11 = 12;
        f15901b = new C0253r0(f11, f9, f11, f9);
        AbstractC6075a.m10191b(f11, f9, f10, f9);
        f15902c = 58;
        f15903d = 40;
        float f12 = AbstractC4827h.f19263a;
    }

    /* renamed from: a */
    public static C4228D m7386a(C5155q c5155q) {
        return m7388c((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a));
    }

    /* renamed from: b */
    public static C4228D m7387b(long j8, long j9, long j10, long j11, C5155q c5155q, int i8) {
        return m7388c((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).m7384a(j8, j9, (i8 & 4) != 0 ? C10548x.f44721i : j10, (i8 & 8) != 0 ? C10548x.f44721i : j11);
    }

    /* renamed from: c */
    public static C4228D m7388c(C4370i0 c4370i0) {
        C4228D c4228d = c4370i0.f16755K;
        if (c4228d != null) {
            return c4228d;
        }
        float f8 = AbstractC4827h.f19263a;
        C4228D c4228d2 = new C4228D(AbstractC4380k0.m7492c(c4370i0, 26), AbstractC4380k0.m7492c(c4370i0, AbstractC4827h.f19270h), C10548x.m17061c(0.12f, AbstractC4380k0.m7492c(c4370i0, AbstractC4827h.f19265c)), C10548x.m17061c(0.38f, AbstractC4380k0.m7492c(c4370i0, AbstractC4827h.f19267e)));
        c4370i0.f16755K = c4228d2;
        return c4228d2;
    }

    /* renamed from: d */
    public static C4228D m7389d(C4370i0 c4370i0) {
        C4228D c4228d = c4370i0.f16757M;
        if (c4228d != null) {
            return c4228d;
        }
        long j8 = C10548x.f44720h;
        float f8 = AbstractC4835p.f19334a;
        C4228D c4228d2 = new C4228D(j8, AbstractC4380k0.m7492c(c4370i0, 26), j8, C10548x.m17061c(0.38f, AbstractC4380k0.m7492c(c4370i0, 18)));
        c4370i0.f16757M = c4228d2;
        return c4228d2;
    }

    /* renamed from: e */
    public static C4228D m7390e(C4370i0 c4370i0) {
        C4228D c4228d = c4370i0.f16758N;
        if (c4228d != null) {
            return c4228d;
        }
        long j8 = C10548x.f44720h;
        C4228D c4228d2 = new C4228D(j8, AbstractC4380k0.m7492c(c4370i0, 26), j8, C10548x.m17061c(0.38f, AbstractC4380k0.m7492c(c4370i0, 18)));
        c4370i0.f16758N = c4228d2;
        return c4228d2;
    }

    /* renamed from: f */
    public static C4228D m7391f(C5155q c5155q) {
        return m7389d((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a));
    }

    /* renamed from: g */
    public static C4228D m7392g(long j8, long j9, C5155q c5155q) {
        long j10 = C10548x.f44721i;
        return m7389d((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).m7384a(j8, j9, j10, j10);
    }

    /* renamed from: h */
    public static C4228D m7393h(C5155q c5155q) {
        return m7390e((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a));
    }
}
