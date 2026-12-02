package p368q0;

import p359p0.C10548x;

/* renamed from: q0.g */
/* loaded from: classes.dex */
public class C10663g {

    /* renamed from: a */
    public final AbstractC10659c f45441a;

    /* renamed from: b */
    public final AbstractC10659c f45442b;

    /* renamed from: c */
    public final AbstractC10659c f45443c;

    /* renamed from: d */
    public final float[] f45444d;

    public C10663g(AbstractC10659c abstractC10659c, AbstractC10659c abstractC10659c2, AbstractC10659c abstractC10659c3, float[] fArr) {
        this.f45441a = abstractC10659c;
        this.f45442b = abstractC10659c2;
        this.f45443c = abstractC10659c3;
        this.f45444d = fArr;
    }

    /* renamed from: a */
    public long mo17158a(long j8) {
        float m17067i = C10548x.m17067i(j8);
        float m17066h = C10548x.m17066h(j8);
        float m17064f = C10548x.m17064f(j8);
        float m17063e = C10548x.m17063e(j8);
        AbstractC10659c abstractC10659c = this.f45442b;
        long mo17155d = abstractC10659c.mo17155d(m17067i, m17066h, m17064f);
        float intBitsToFloat = Float.intBitsToFloat((int) (mo17155d >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (mo17155d & 4294967295L));
        float mo17156e = abstractC10659c.mo17156e(m17067i, m17066h, m17064f);
        float[] fArr = this.f45444d;
        if (fArr != null) {
            intBitsToFloat *= fArr[0];
            intBitsToFloat2 *= fArr[1];
            mo17156e *= fArr[2];
        }
        float f8 = intBitsToFloat;
        float f9 = intBitsToFloat2;
        return this.f45443c.mo17157f(f8, f9, mo17156e, m17063e, this.f45441a);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C10663g(AbstractC10659c abstractC10659c, AbstractC10659c abstractC10659c2, int i8) {
        this(abstractC10659c2, r4, r5, r3);
        float[] fArr;
        long j8 = abstractC10659c.f45415b;
        long j9 = AbstractC10658b.f45409a;
        AbstractC10659c m17159a = AbstractC10658b.m17150a(j8, j9) ? AbstractC10666j.m17159a(abstractC10659c) : abstractC10659c;
        AbstractC10659c m17159a2 = AbstractC10658b.m17150a(abstractC10659c2.f45415b, j9) ? AbstractC10666j.m17159a(abstractC10659c2) : abstractC10659c2;
        if (i8 == 3) {
            boolean m17150a = AbstractC10658b.m17150a(abstractC10659c.f45415b, j9);
            boolean m17150a2 = AbstractC10658b.m17150a(abstractC10659c2.f45415b, j9);
            if ((!m17150a || !m17150a2) && (m17150a || m17150a2)) {
                abstractC10659c = m17150a ? abstractC10659c : abstractC10659c2;
                float[] fArr2 = AbstractC10666j.f45450e;
                C10675s c10675s = ((C10673q) abstractC10659c).f45465d;
                float[] m17168a = m17150a ? c10675s.m17168a() : fArr2;
                fArr2 = m17150a2 ? c10675s.m17168a() : fArr2;
                fArr = new float[]{m17168a[0] / fArr2[0], m17168a[1] / fArr2[1], m17168a[2] / fArr2[2]};
            }
        }
        fArr = null;
    }
}
