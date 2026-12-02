package p368q0;

/* renamed from: q0.j */
/* loaded from: classes.dex */
public abstract class AbstractC10666j {

    /* renamed from: a */
    public static final C10675s f45446a = new C10675s(0.31006f, 0.31616f);

    /* renamed from: b */
    public static final C10675s f45447b = new C10675s(0.34567f, 0.3585f);

    /* renamed from: c */
    public static final C10675s f45448c = new C10675s(0.32168f, 0.33767f);

    /* renamed from: d */
    public static final C10675s f45449d = new C10675s(0.31271f, 0.32902f);

    /* renamed from: e */
    public static final float[] f45450e = {0.964212f, 1.0f, 0.825188f};

    /* renamed from: a */
    public static AbstractC10659c m17159a(AbstractC10659c abstractC10659c) {
        C10675s c10675s = f45447b;
        C10657a c10657a = C10657a.f45407b;
        if (AbstractC10658b.m17150a(abstractC10659c.f45415b, AbstractC10658b.f45409a)) {
            C10673q c10673q = (C10673q) abstractC10659c;
            C10675s c10675s2 = c10673q.f45465d;
            if (!m17162d(c10675s2, c10675s)) {
                return new C10673q(c10673q.f45414a, c10673q.f45469h, c10675s, m17166h(m17161c(c10657a.f45408a, c10675s2.m17168a(), c10675s.m17168a()), c10673q.f45470i), c10673q.f45472k, c10673q.f45475n, c10673q.f45466e, c10673q.f45467f, c10673q.f45468g, -1);
            }
        }
        return abstractC10659c;
    }

    /* renamed from: b */
    public static float m17160b(float[] fArr) {
        float f8 = fArr[0];
        float f9 = fArr[1];
        float f10 = fArr[2];
        float f11 = fArr[3];
        float f12 = fArr[4];
        float f13 = fArr[5];
        float f14 = (((((f10 * f13) + ((f9 * f12) + (f8 * f11))) - (f11 * f12)) - (f9 * f10)) - (f8 * f13)) * 0.5f;
        return f14 < 0.0f ? -f14 : f14;
    }

    /* renamed from: c */
    public static final float[] m17161c(float[] fArr, float[] fArr2, float[] fArr3) {
        m17167i(fArr, fArr2);
        m17167i(fArr, fArr3);
        float[] fArr4 = {fArr3[0] / fArr2[0], fArr3[1] / fArr2[1], fArr3[2] / fArr2[2]};
        float[] m17165g = m17165g(fArr);
        float f8 = fArr4[0];
        float f9 = fArr[0] * f8;
        float f10 = fArr4[1];
        float f11 = fArr[1] * f10;
        float f12 = fArr4[2];
        return m17166h(m17165g, new float[]{f9, f11, fArr[2] * f12, fArr[3] * f8, fArr[4] * f10, fArr[5] * f12, f8 * fArr[6], f10 * fArr[7], f12 * fArr[8]});
    }

    /* renamed from: d */
    public static final boolean m17162d(C10675s c10675s, C10675s c10675s2) {
        if (c10675s == c10675s2) {
            return true;
        }
        return Math.abs(c10675s.f45486a - c10675s2.f45486a) < 0.001f && Math.abs(c10675s.f45487b - c10675s2.f45487b) < 0.001f;
    }

    /* renamed from: e */
    public static final C10663g m17163e(AbstractC10659c abstractC10659c, AbstractC10659c abstractC10659c2) {
        if (abstractC10659c == abstractC10659c2) {
            return new C10661e(abstractC10659c, abstractC10659c, 1);
        }
        long j8 = AbstractC10658b.f45409a;
        return (AbstractC10658b.m17150a(abstractC10659c.f45415b, j8) && AbstractC10658b.m17150a(abstractC10659c2.f45415b, j8)) ? new C10662f((C10673q) abstractC10659c, (C10673q) abstractC10659c2) : new C10663g(abstractC10659c, abstractC10659c2, 0);
    }

    /* renamed from: f */
    public static float m17164f(float f8, float f9, float f10, float f11) {
        return (f8 * f11) - (f9 * f10);
    }

    /* renamed from: g */
    public static final float[] m17165g(float[] fArr) {
        float f8 = fArr[0];
        float f9 = fArr[3];
        float f10 = fArr[6];
        float f11 = fArr[1];
        float f12 = fArr[4];
        float f13 = fArr[7];
        float f14 = fArr[2];
        float f15 = fArr[5];
        float f16 = fArr[8];
        float f17 = (f12 * f16) - (f13 * f15);
        float f18 = (f13 * f14) - (f11 * f16);
        float f19 = (f11 * f15) - (f12 * f14);
        float f20 = (f10 * f19) + (f9 * f18) + (f8 * f17);
        float[] fArr2 = new float[fArr.length];
        fArr2[0] = f17 / f20;
        fArr2[1] = f18 / f20;
        fArr2[2] = f19 / f20;
        fArr2[3] = ((f10 * f15) - (f9 * f16)) / f20;
        fArr2[4] = ((f16 * f8) - (f10 * f14)) / f20;
        fArr2[5] = ((f14 * f9) - (f15 * f8)) / f20;
        fArr2[6] = ((f9 * f13) - (f10 * f12)) / f20;
        fArr2[7] = ((f10 * f11) - (f13 * f8)) / f20;
        fArr2[8] = ((f8 * f12) - (f9 * f11)) / f20;
        return fArr2;
    }

    /* renamed from: h */
    public static final float[] m17166h(float[] fArr, float[] fArr2) {
        float f8 = fArr[0];
        float f9 = fArr2[0];
        float f10 = fArr[3];
        float f11 = fArr2[1];
        float f12 = fArr[6];
        float f13 = fArr2[2];
        float f14 = (f12 * f13) + (f10 * f11) + (f8 * f9);
        float f15 = fArr[1];
        float f16 = fArr[4];
        float f17 = fArr[7];
        float f18 = (f17 * f13) + (f16 * f11) + (f15 * f9);
        float f19 = fArr[2];
        float f20 = fArr[5];
        float f21 = fArr[8];
        float f22 = (f13 * f21) + (f11 * f20) + (f9 * f19);
        float f23 = fArr2[3];
        float f24 = fArr2[4];
        float f25 = fArr2[5];
        float f26 = (f12 * f25) + (f10 * f24) + (f8 * f23);
        float f27 = (f17 * f25) + (f16 * f24) + (f15 * f23);
        float f28 = (f25 * f21) + (f24 * f20) + (f23 * f19);
        float f29 = fArr2[6];
        float f30 = fArr2[7];
        float f31 = (f10 * f30) + (f8 * f29);
        float f32 = fArr2[8];
        return new float[]{f14, f18, f22, f26, f27, f28, (f12 * f32) + f31, (f17 * f32) + (f16 * f30) + (f15 * f29), (f21 * f32) + (f20 * f30) + (f19 * f29)};
    }

    /* renamed from: i */
    public static final void m17167i(float[] fArr, float[] fArr2) {
        float f8 = fArr2[0];
        float f9 = fArr2[1];
        float f10 = fArr2[2];
        fArr2[0] = (fArr[6] * f10) + (fArr[3] * f9) + (fArr[0] * f8);
        fArr2[1] = (fArr[7] * f10) + (fArr[4] * f9) + (fArr[1] * f8);
        fArr2[2] = (fArr[8] * f10) + (fArr[5] * f9) + (fArr[2] * f8);
    }
}
