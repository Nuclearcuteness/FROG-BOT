package p150R4;

import p041E6.C0900B;
import p041E6.C0911j;
import p100L4.C2792A;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p350o0.C10336f;
import p359p0.C10505M;
import p359p0.C10532h;
import p359p0.C10548x;
import p377r0.InterfaceC10742d;
import p407v.C11363c;

/* renamed from: R4.j0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3903j0 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f14250m = 1;

    /* renamed from: n */
    public final /* synthetic */ long f14251n;

    /* renamed from: o */
    public final /* synthetic */ boolean f14252o;

    /* renamed from: p */
    public final /* synthetic */ float f14253p;

    /* renamed from: q */
    public final /* synthetic */ long f14254q;

    /* renamed from: r */
    public final /* synthetic */ Object f14255r;

    public /* synthetic */ C3903j0(C10532h c10532h, long j8, boolean z8, float f8, long j9) {
        this.f14255r = c10532h;
        this.f14251n = j8;
        this.f14252o = z8;
        this.f14253p = f8;
        this.f14254q = j9;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C0900B c0900b = C0900B.f3255a;
        float f8 = this.f14253p;
        boolean z8 = this.f14252o;
        Object obj2 = this.f14255r;
        switch (this.f14250m) {
            case 0:
                InterfaceC10742d interfaceC10742d = (InterfaceC10742d) obj;
                AbstractC5444k.m9028h(interfaceC10742d, "$this$Canvas");
                if (z8) {
                    C11363c c11363c = (C11363c) obj2;
                    if (((Number) c11363c.m18567d()).floatValue() < 0.995f) {
                        float mo627y = interfaceC10742d.mo627y(90) + interfaceC10742d.mo627y(f8);
                        float m16552b = C10336f.m16552b(interfaceC10742d.mo2902c()) - interfaceC10742d.mo627y(46);
                        if (m16552b > mo627y) {
                            float floatValue = (((Number) c11363c.m18567d()).floatValue() * (m16552b - mo627y)) + mo627y;
                            float mo627y2 = interfaceC10742d.mo627y(52);
                            float f9 = floatValue - mo627y2;
                            C10505M m5119z = C2792A.m5119z(new C0911j[]{new C0911j(Float.valueOf(0.0f), new C10548x(C10548x.f44720h)), new C0911j(Float.valueOf(1.0f), new C10548x(C10548x.m17061c(0.16f, this.f14251n)))}, f9, floatValue, 8);
                            if (f9 < 0.0f) {
                                f9 = 0.0f;
                            }
                            AbstractC10303E.m16457k(interfaceC10742d, m5119z, AbstractC10102f.m16042I(0.0f, f9), AbstractC10102f.m16043J(C10336f.m16555e(interfaceC10742d.mo2902c()), Math.min(mo627y2, floatValue)), 0.0f, null, null, 120);
                            interfaceC10742d.mo2897Q(C10548x.m17061c(0.66f, this.f14254q), AbstractC10102f.m16042I(0.0f, floatValue), AbstractC10102f.m16042I(C10336f.m16555e(interfaceC10742d.mo2902c()), floatValue), interfaceC10742d.mo627y((float) 1.5d), (r19 & 16) != 0 ? 0 : 0);
                            break;
                        }
                    }
                }
                break;
            default:
                InterfaceC10742d interfaceC10742d2 = (InterfaceC10742d) obj;
                AbstractC5444k.m9028h(interfaceC10742d2, "$this$onDrawBehind");
                AbstractC10303E.m16452f(interfaceC10742d2, (C10532h) obj2, 0L, 0L, this.f14251n, 0.0f, null, 1, 494);
                if (z8) {
                    float f10 = f8;
                    while (true) {
                        float m16555e = C10336f.m16555e(interfaceC10742d2.mo2902c());
                        long j8 = this.f14254q;
                        if (f10 >= m16555e) {
                            for (float f11 = f8; f11 < C10336f.m16552b(interfaceC10742d2.mo2902c()); f11 += f8) {
                                interfaceC10742d2.mo2897Q(j8, AbstractC10102f.m16042I(0.0f, f11), AbstractC10102f.m16042I(C10336f.m16555e(interfaceC10742d2.mo2902c()), f11), 1.0f, (r19 & 16) != 0 ? 0 : 0);
                            }
                            break;
                        } else {
                            interfaceC10742d2.mo2897Q(j8, AbstractC10102f.m16042I(f10, 0.0f), AbstractC10102f.m16042I(f10, C10336f.m16552b(interfaceC10742d2.mo2902c())), 1.0f, (r19 & 16) != 0 ? 0 : 0);
                            f10 += f8;
                        }
                    }
                }
                break;
        }
        return c0900b;
    }

    public /* synthetic */ C3903j0(boolean z8, C11363c c11363c, float f8, long j8, long j9) {
        this.f14252o = z8;
        this.f14255r = c11363c;
        this.f14253p = f8;
        this.f14251n = j8;
        this.f14254q = j9;
    }
}
