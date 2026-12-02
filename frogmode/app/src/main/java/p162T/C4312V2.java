package p162T;

import p017C.C0399L;
import p041E6.C0900B;
import p102L6.EnumC2975a;
import p129P.AbstractC3487a;
import p129P.AbstractC3489c;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5128c0;
import p188W.C5130d0;
import p188W.C5136g0;
import p241b7.C6429a;
import p293h7.AbstractC7635F;
import p415w.C11685o0;
import p432y.C11973S;
import p432y.C11979V;
import p432y.InterfaceC11987Z;

/* renamed from: T.V2 */
/* loaded from: classes3.dex */
public final class C4312V2 implements InterfaceC11987Z {

    /* renamed from: A */
    public final C4308U2 f16349A;

    /* renamed from: B */
    public final C11685o0 f16350B;

    /* renamed from: m */
    public final int f16351m;

    /* renamed from: n */
    public InterfaceC5040a f16352n;

    /* renamed from: o */
    public final C6429a f16353o;

    /* renamed from: p */
    public final C5128c0 f16354p;

    /* renamed from: q */
    public InterfaceC5042c f16355q;

    /* renamed from: r */
    public final float[] f16356r;

    /* renamed from: s */
    public final C5130d0 f16357s;

    /* renamed from: t */
    public boolean f16358t;

    /* renamed from: u */
    public final C5128c0 f16359u;

    /* renamed from: v */
    public final C5128c0 f16360v;

    /* renamed from: w */
    public final C5136g0 f16361w;

    /* renamed from: x */
    public final C0399L f16362x;

    /* renamed from: y */
    public final C5128c0 f16363y;

    /* renamed from: z */
    public final C5128c0 f16364z;

    public C4312V2(float f8, int i8, InterfaceC5040a interfaceC5040a, C6429a c6429a) {
        float[] fArr;
        this.f16351m = i8;
        this.f16352n = interfaceC5040a;
        this.f16353o = c6429a;
        this.f16354p = AbstractC5157r.m8561P(f8);
        if (i8 == 0) {
            fArr = new float[0];
        } else {
            int i9 = i8 + 2;
            float[] fArr2 = new float[i9];
            for (int i10 = 0; i10 < i9; i10++) {
                fArr2[i10] = i10 / (i8 + 1);
            }
            fArr = fArr2;
        }
        this.f16356r = fArr;
        this.f16357s = AbstractC5157r.m8562Q(0);
        this.f16359u = AbstractC5157r.m8561P(0.0f);
        this.f16360v = AbstractC5157r.m8561P(0.0f);
        this.f16361w = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
        this.f16362x = new C0399L(14, this);
        C6429a c6429a2 = this.f16353o;
        float f9 = c6429a2.f25931a;
        float f10 = c6429a2.f25932b - f9;
        this.f16363y = AbstractC5157r.m8561P(AbstractC3489c.m6458f0(0.0f, 0.0f, AbstractC3487a.m6300D(f10 == 0.0f ? 0.0f : (f8 - f9) / f10, 0.0f, 1.0f)));
        this.f16364z = AbstractC5157r.m8561P(0.0f);
        this.f16349A = new C4308U2(0, this);
        this.f16350B = new C11685o0();
    }

    /* renamed from: a */
    public final void m7448a(float f8) {
        float m8389f = this.f16357s.m8389f();
        C5128c0 c5128c0 = this.f16360v;
        float f9 = 2;
        float max = Math.max(m8389f - (c5128c0.m8386f() / f9), 0.0f);
        float min = Math.min(c5128c0.m8386f() / f9, max);
        C5128c0 c5128c02 = this.f16363y;
        float m8386f = c5128c02.m8386f() + f8;
        C5128c0 c5128c03 = this.f16364z;
        c5128c02.m8387g(c5128c03.m8386f() + m8386f);
        c5128c03.m8387g(0.0f);
        float m7446e = AbstractC4300S2.m7446e(c5128c02.m8386f(), this.f16356r, min, max);
        C6429a c6429a = this.f16353o;
        float f10 = max - min;
        float m6458f0 = AbstractC3489c.m6458f0(c6429a.f25931a, c6429a.f25932b, AbstractC3487a.m6300D(f10 == 0.0f ? 0.0f : (m7446e - min) / f10, 0.0f, 1.0f));
        if (m6458f0 == this.f16354p.m8386f()) {
            return;
        }
        InterfaceC5042c interfaceC5042c = this.f16355q;
        if (interfaceC5042c != null) {
            interfaceC5042c.mo350c(Float.valueOf(m6458f0));
        } else {
            m7450c(m6458f0);
        }
    }

    /* renamed from: b */
    public final float m7449b() {
        C6429a c6429a = this.f16353o;
        float f8 = c6429a.f25931a;
        float f9 = c6429a.f25932b - f8;
        return AbstractC3487a.m6300D(f9 == 0.0f ? 0.0f : (AbstractC3487a.m6300D(this.f16354p.m8386f(), c6429a.f25931a, c6429a.f25932b) - f8) / f9, 0.0f, 1.0f);
    }

    /* renamed from: c */
    public final void m7450c(float f8) {
        C6429a c6429a = this.f16353o;
        this.f16354p.m8387g(AbstractC4300S2.m7446e(AbstractC3487a.m6300D(f8, c6429a.f25931a, c6429a.f25932b), this.f16356r, c6429a.f25931a, c6429a.f25932b));
    }

    @Override // p432y.InterfaceC11987Z
    /* renamed from: d */
    public final Object mo5047d(C11979V c11979v, C11973S c11973s) {
        Object m13230k = AbstractC7635F.m13230k(new C4304T2(this, c11979v, null), c11973s);
        return m13230k == EnumC2975a.f10724m ? m13230k : C0900B.f3255a;
    }
}
