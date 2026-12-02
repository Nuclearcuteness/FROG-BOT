package p162T;

import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p350o0.C10336f;
import p377r0.InterfaceC10742d;

/* renamed from: T.a2 */
/* loaded from: classes3.dex */
public final class C4332a2 extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f16481n;

    /* renamed from: o */
    public final /* synthetic */ float f16482o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5040a f16483p;

    /* renamed from: q */
    public final /* synthetic */ long f16484q;

    /* renamed from: r */
    public final /* synthetic */ long f16485r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5042c f16486s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4332a2(int i8, float f8, InterfaceC5040a interfaceC5040a, long j8, long j9, InterfaceC5042c interfaceC5042c) {
        super(1);
        this.f16481n = i8;
        this.f16482o = f8;
        this.f16483p = interfaceC5040a;
        this.f16484q = j8;
        this.f16485r = j9;
        this.f16486s = interfaceC5042c;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        InterfaceC10742d interfaceC10742d = (InterfaceC10742d) obj;
        float m16552b = C10336f.m16552b(interfaceC10742d.mo2902c());
        int i8 = this.f16481n;
        float f8 = this.f16482o;
        if (i8 != 0 && C10336f.m16552b(interfaceC10742d.mo2902c()) <= C10336f.m16555e(interfaceC10742d.mo2902c())) {
            f8 += interfaceC10742d.mo624k0(m16552b);
        }
        float mo624k0 = f8 / interfaceC10742d.mo624k0(C10336f.m16555e(interfaceC10742d.mo2902c()));
        float floatValue = ((Number) this.f16483p.mo15a()).floatValue();
        float min = Math.min(floatValue, mo624k0) + floatValue;
        if (min <= 1.0f) {
            AbstractC4352e2.m7460e(interfaceC10742d, min, 1.0f, this.f16484q, m16552b, this.f16481n);
        }
        AbstractC4352e2.m7460e(interfaceC10742d, 0.0f, floatValue, this.f16485r, m16552b, this.f16481n);
        this.f16486s.mo350c(interfaceC10742d);
        return C0900B.f3255a;
    }
}
