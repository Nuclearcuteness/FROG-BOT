package p162T;

import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p188W.C5136g0;
import p195W6.AbstractC5445l;
import p350o0.C10336f;
import p377r0.InterfaceC10742d;
import p407v.C11335G;

/* renamed from: T.c2 */
/* loaded from: classes3.dex */
public final class C4342c2 extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f16522n;

    /* renamed from: o */
    public final /* synthetic */ float f16523o;

    /* renamed from: p */
    public final /* synthetic */ C11335G f16524p;

    /* renamed from: q */
    public final /* synthetic */ long f16525q;

    /* renamed from: r */
    public final /* synthetic */ C11335G f16526r;

    /* renamed from: s */
    public final /* synthetic */ long f16527s;

    /* renamed from: t */
    public final /* synthetic */ C11335G f16528t;

    /* renamed from: u */
    public final /* synthetic */ C11335G f16529u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4342c2(int i8, float f8, C11335G c11335g, long j8, C11335G c11335g2, long j9, C11335G c11335g3, C11335G c11335g4) {
        super(1);
        this.f16522n = i8;
        this.f16523o = f8;
        this.f16524p = c11335g;
        this.f16525q = j8;
        this.f16526r = c11335g2;
        this.f16527s = j9;
        this.f16528t = c11335g3;
        this.f16529u = c11335g4;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        InterfaceC10742d interfaceC10742d = (InterfaceC10742d) obj;
        float m16552b = C10336f.m16552b(interfaceC10742d.mo2902c());
        int i8 = this.f16522n;
        float f8 = this.f16523o;
        if (i8 != 0 && C10336f.m16552b(interfaceC10742d.mo2902c()) <= C10336f.m16555e(interfaceC10742d.mo2902c())) {
            f8 += interfaceC10742d.mo624k0(m16552b);
        }
        float mo624k0 = f8 / interfaceC10742d.mo624k0(C10336f.m16555e(interfaceC10742d.mo2902c()));
        C11335G c11335g = this.f16524p;
        float floatValue = ((Number) c11335g.f48090p.getValue()).floatValue();
        float f9 = 1.0f - mo624k0;
        C5136g0 c5136g0 = c11335g.f48090p;
        if (floatValue < f9) {
            AbstractC4352e2.m7460e(interfaceC10742d, ((Number) c5136g0.getValue()).floatValue() > 0.0f ? ((Number) c5136g0.getValue()).floatValue() + mo624k0 : 0.0f, 1.0f, this.f16525q, m16552b, this.f16522n);
        }
        float floatValue2 = ((Number) c5136g0.getValue()).floatValue();
        C11335G c11335g2 = this.f16526r;
        float floatValue3 = floatValue2 - ((Number) c11335g2.f48090p.getValue()).floatValue();
        C5136g0 c5136g02 = c11335g2.f48090p;
        if (floatValue3 > 0.0f) {
            AbstractC4352e2.m7460e(interfaceC10742d, ((Number) c5136g0.getValue()).floatValue(), ((Number) c5136g02.getValue()).floatValue(), this.f16527s, m16552b, this.f16522n);
        }
        float floatValue4 = ((Number) c5136g02.getValue()).floatValue();
        C11335G c11335g3 = this.f16528t;
        if (floatValue4 > mo624k0) {
            AbstractC4352e2.m7460e(interfaceC10742d, ((Number) c11335g3.f48090p.getValue()).floatValue() > 0.0f ? ((Number) c11335g3.f48090p.getValue()).floatValue() + mo624k0 : 0.0f, ((Number) c5136g02.getValue()).floatValue() < 1.0f ? ((Number) c5136g02.getValue()).floatValue() - mo624k0 : 1.0f, this.f16525q, m16552b, this.f16522n);
        }
        float floatValue5 = ((Number) c11335g3.f48090p.getValue()).floatValue();
        C11335G c11335g4 = this.f16529u;
        float floatValue6 = floatValue5 - ((Number) c11335g4.f48090p.getValue()).floatValue();
        C5136g0 c5136g03 = c11335g4.f48090p;
        if (floatValue6 > 0.0f) {
            AbstractC4352e2.m7460e(interfaceC10742d, ((Number) c11335g3.f48090p.getValue()).floatValue(), ((Number) c5136g03.getValue()).floatValue(), this.f16527s, m16552b, this.f16522n);
        }
        if (((Number) c5136g03.getValue()).floatValue() > mo624k0) {
            AbstractC4352e2.m7460e(interfaceC10742d, 0.0f, ((Number) c5136g03.getValue()).floatValue() < 1.0f ? ((Number) c5136g03.getValue()).floatValue() - mo624k0 : 1.0f, this.f16525q, m16552b, this.f16522n);
        }
        return C0900B.f3255a;
    }
}
