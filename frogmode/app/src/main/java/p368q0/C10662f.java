package p368q0;

import java.util.Arrays;
import p195W6.AbstractC5444k;
import p359p0.AbstractC10513V;
import p359p0.C10548x;

/* renamed from: q0.f */
/* loaded from: classes3.dex */
public final class C10662f extends C10663g {

    /* renamed from: e */
    public final C10673q f45438e;

    /* renamed from: f */
    public final C10673q f45439f;

    /* renamed from: g */
    public final float[] f45440g;

    public C10662f(C10673q c10673q, C10673q c10673q2) {
        super(c10673q2, c10673q, c10673q2, null);
        float[] m17166h;
        this.f45438e = c10673q;
        this.f45439f = c10673q2;
        C10675s c10675s = c10673q2.f45465d;
        C10675s c10675s2 = c10673q.f45465d;
        boolean m17162d = AbstractC10666j.m17162d(c10675s2, c10675s);
        float[] fArr = c10673q.f45470i;
        float[] fArr2 = c10673q2.f45471j;
        if (m17162d) {
            m17166h = AbstractC10666j.m17166h(fArr2, fArr);
        } else {
            float[] m17168a = c10675s2.m17168a();
            C10675s c10675s3 = c10673q2.f45465d;
            float[] m17168a2 = c10675s3.m17168a();
            C10675s c10675s4 = AbstractC10666j.f45447b;
            boolean m17162d2 = AbstractC10666j.m17162d(c10675s2, c10675s4);
            float[] fArr3 = AbstractC10666j.f45450e;
            float[] fArr4 = C10657a.f45407b.f45408a;
            if (!m17162d2) {
                float[] copyOf = Arrays.copyOf(fArr3, 3);
                AbstractC5444k.m9027g(copyOf, "copyOf(this, size)");
                fArr = AbstractC10666j.m17166h(AbstractC10666j.m17161c(fArr4, m17168a, copyOf), fArr);
            }
            if (!AbstractC10666j.m17162d(c10675s3, c10675s4)) {
                float[] copyOf2 = Arrays.copyOf(fArr3, 3);
                AbstractC5444k.m9027g(copyOf2, "copyOf(this, size)");
                fArr2 = AbstractC10666j.m17165g(AbstractC10666j.m17166h(AbstractC10666j.m17161c(fArr4, m17168a2, copyOf2), c10673q2.f45470i));
            }
            m17166h = AbstractC10666j.m17166h(fArr2, fArr);
        }
        this.f45440g = m17166h;
    }

    @Override // p368q0.C10663g
    /* renamed from: a */
    public final long mo17158a(long j8) {
        float m17067i = C10548x.m17067i(j8);
        float m17066h = C10548x.m17066h(j8);
        float m17064f = C10548x.m17064f(j8);
        float m17063e = C10548x.m17063e(j8);
        C10669m c10669m = this.f45438e.f45477p;
        float mo928c = (float) c10669m.mo928c(m17067i);
        float mo928c2 = (float) c10669m.mo928c(m17066h);
        float mo928c3 = (float) c10669m.mo928c(m17064f);
        float[] fArr = this.f45440g;
        float f8 = (fArr[6] * mo928c3) + (fArr[3] * mo928c2) + (fArr[0] * mo928c);
        float f9 = (fArr[7] * mo928c3) + (fArr[4] * mo928c2) + (fArr[1] * mo928c);
        float f10 = (fArr[8] * mo928c3) + (fArr[5] * mo928c2) + (fArr[2] * mo928c);
        C10673q c10673q = this.f45439f;
        float mo928c4 = (float) c10673q.f45474m.mo928c(f8);
        double d8 = f9;
        C10669m c10669m2 = c10673q.f45474m;
        return AbstractC10513V.m16892b(mo928c4, (float) c10669m2.mo928c(d8), (float) c10669m2.mo928c(f10), m17063e, c10673q);
    }
}
