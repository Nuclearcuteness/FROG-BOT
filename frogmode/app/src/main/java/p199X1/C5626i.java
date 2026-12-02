package p199X1;

import p129P.AbstractC3489c;

/* renamed from: X1.i */
/* loaded from: classes3.dex */
public final class C5626i {

    /* renamed from: a */
    public final float f22479a;

    /* renamed from: b */
    public final double f22480b;

    /* renamed from: c */
    public final int f22481c;

    /* renamed from: d */
    public final long f22482d;

    /* renamed from: e */
    public int f22483e;

    public C5626i(float f8, int i8, long j8) {
        AbstractC3489c.m6489z(j8 > 0);
        AbstractC3489c.m6489z(f8 > 0.0f);
        AbstractC3489c.m6489z(0 < j8);
        this.f22482d = j8;
        this.f22479a = f8;
        this.f22481c = Math.max(Math.round((j8 / 1000000.0f) * f8), 1);
        this.f22480b = 1000000.0f / f8;
    }

    /* renamed from: a */
    public final C5626i m9378a() {
        return new C5626i(this.f22479a, 0, this.f22482d);
    }

    /* renamed from: b */
    public final boolean m9379b() {
        return this.f22483e < this.f22481c;
    }
}
