package p162T;

import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5445l;
import p333m0.AbstractC10102f;
import p350o0.C10333c;
import p350o0.C10336f;
import p359p0.C10548x;
import p377r0.InterfaceC10742d;

/* renamed from: T.I2 */
/* loaded from: classes3.dex */
public final class C4256I2 extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ C4312V2 f16016n;

    /* renamed from: o */
    public final /* synthetic */ long f16017o;

    /* renamed from: p */
    public final /* synthetic */ long f16018p;

    /* renamed from: q */
    public final /* synthetic */ long f16019q;

    /* renamed from: r */
    public final /* synthetic */ long f16020r;

    /* renamed from: s */
    public final /* synthetic */ float f16021s;

    /* renamed from: t */
    public final /* synthetic */ float f16022t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5044e f16023u;

    /* renamed from: v */
    public final /* synthetic */ C4323Y1 f16024v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4256I2(C4312V2 c4312v2, long j8, long j9, long j10, long j11, float f8, float f9, InterfaceC5044e interfaceC5044e, C4323Y1 c4323y1) {
        super(1);
        this.f16016n = c4312v2;
        this.f16017o = j8;
        this.f16018p = j9;
        this.f16019q = j10;
        this.f16020r = j11;
        this.f16021s = f8;
        this.f16022t = f9;
        this.f16023u = interfaceC5044e;
        this.f16024v = c4323y1;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        float f8;
        float f9;
        InterfaceC5044e interfaceC5044e;
        float f10;
        InterfaceC10742d interfaceC10742d = (InterfaceC10742d) obj;
        C4266K2 c4266k2 = C4266K2.f16088a;
        C4312V2 c4312v2 = this.f16016n;
        float[] fArr = c4312v2.f16356r;
        float m7449b = c4312v2.m7449b();
        float mo624k0 = interfaceC10742d.mo624k0(c4312v2.f16359u.m8386f());
        float mo622i0 = interfaceC10742d.mo622i0(0);
        float mo624k02 = interfaceC10742d.mo624k0(c4312v2.f16360v.m8386f());
        long m16042I = AbstractC10102f.m16042I(0.0f, C10333c.m16534g(interfaceC10742d.mo2898R()));
        long m16042I2 = AbstractC10102f.m16042I(C10336f.m16555e(interfaceC10742d.mo2902c()), C10333c.m16534g(interfaceC10742d.mo2898R()));
        float mo627y = interfaceC10742d.mo627y(mo624k0);
        long m16042I3 = AbstractC10102f.m16042I(((C10333c.m16533f(m16042I2) - C10333c.m16533f(m16042I)) * m7449b) + C10333c.m16533f(m16042I), C10333c.m16534g(interfaceC10742d.mo2898R()));
        long m16042I4 = AbstractC10102f.m16042I(((C10333c.m16533f(m16042I2) - C10333c.m16533f(m16042I)) * 0.0f) + C10333c.m16533f(m16042I), C10333c.m16534g(interfaceC10742d.mo2898R()));
        float f11 = 2;
        float f12 = mo627y / f11;
        float mo627y2 = interfaceC10742d.mo627y(this.f16022t);
        float f13 = this.f16021s;
        if (Float.compare(f13, 0) > 0) {
            interfaceC10742d.mo627y(mo622i0);
            interfaceC10742d.mo627y(f13);
            f8 = interfaceC10742d.mo627y(f13) + (interfaceC10742d.mo627y(mo624k02) / f11);
        } else {
            f8 = 0.0f;
        }
        float m16533f = C10333c.m16533f(m16042I3);
        float m16533f2 = (C10333c.m16533f(m16042I2) - f8) - f12;
        InterfaceC5044e interfaceC5044e2 = this.f16023u;
        if (m16533f < m16533f2) {
            float m16533f3 = C10333c.m16533f(m16042I3) + f8;
            float m16533f4 = C10333c.m16533f(m16042I2);
            f9 = mo627y;
            interfaceC5044e = interfaceC5044e2;
            C4266K2.m7408d(interfaceC10742d, AbstractC10102f.m16042I(m16533f3, 0.0f), AbstractC10102f.m16043J(m16533f4 - m16533f3, mo627y), this.f16017o, mo627y2, f12);
            mo627y2 = mo627y2;
            f12 = f12;
            if (interfaceC5044e != null) {
                interfaceC5044e.mo3i(interfaceC10742d, new C10333c(AbstractC10102f.m16042I(m16533f4 - f12, C10333c.m16534g(interfaceC10742d.mo2898R()))));
            }
        } else {
            f9 = mo627y;
            interfaceC5044e = interfaceC5044e2;
        }
        float m16533f5 = (C10333c.m16533f(m16042I3) - f8) - 0.0f;
        if (m16533f5 > f12) {
            C4266K2.m7408d(interfaceC10742d, AbstractC10102f.m16042I(0.0f, 0.0f), AbstractC10102f.m16043J(m16533f5, f9), this.f16018p, f12, mo627y2);
        }
        long m16042I5 = AbstractC10102f.m16042I(C10333c.m16533f(m16042I) + f12, C10333c.m16534g(m16042I));
        long m16042I6 = AbstractC10102f.m16042I(C10333c.m16533f(m16042I2) - f12, C10333c.m16534g(m16042I2));
        C10333c.m16533f(m16042I4);
        C10333c.m16533f(m16042I4);
        float m16533f6 = C10333c.m16533f(m16042I3) - f8;
        float m16533f7 = C10333c.m16533f(m16042I3) + f8;
        int length = fArr.length;
        int i8 = 0;
        int i9 = 0;
        while (i8 < length) {
            float f14 = fArr[i8];
            int i10 = i9 + 1;
            if (interfaceC5044e == null || i9 != fArr.length - 1) {
                boolean z8 = f14 > m7449b || f14 < 0.0f;
                long m16042I7 = AbstractC10102f.m16042I(C10333c.m16533f(AbstractC10102f.m16066n0(m16042I5, m16042I6, f14)), C10333c.m16534g(interfaceC10742d.mo2898R()));
                float m16533f8 = C10333c.m16533f(m16042I7);
                if (m16533f8 < m16533f6 || m16533f8 > m16533f7) {
                    f10 = m16533f6;
                    this.f16024v.mo360e(interfaceC10742d, new C10333c(m16042I7), new C10548x(z8 ? this.f16019q : this.f16020r));
                    i8++;
                    i9 = i10;
                    m16533f6 = f10;
                }
            }
            f10 = m16533f6;
            i8++;
            i9 = i10;
            m16533f6 = f10;
        }
        return C0900B.f3255a;
    }
}
