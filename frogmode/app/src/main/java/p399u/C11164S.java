package p399u;

import p244c1.InterfaceC6447b;

/* renamed from: u.S */
/* loaded from: classes.dex */
public final class C11164S {

    /* renamed from: a */
    public final float f47509a;

    /* renamed from: b */
    public final float f47510b;

    public C11164S(float f8, InterfaceC6447b interfaceC6447b) {
        this.f47509a = f8;
        float mo615b = interfaceC6447b.mo615b();
        float f9 = AbstractC11165T.f47511a;
        this.f47510b = mo615b * 386.0878f * 160.0f * 0.84f;
    }

    /* renamed from: a */
    public final C11163Q m18407a(float f8) {
        float[] fArr = AbstractC11174b.f47534a;
        double m18409a = AbstractC11174b.m18409a(f8, this.f47509a * this.f47510b);
        double d8 = AbstractC11165T.f47511a;
        double d9 = d8 - 1.0d;
        return new C11163Q(f8, (float) (Math.exp((d8 / d9) * m18409a) * r0 * r1), (long) (Math.exp(m18409a / d9) * 1000.0d));
    }
}
