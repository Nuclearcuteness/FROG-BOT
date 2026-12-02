package p162T;

import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p350o0.C10336f;
import p377r0.C10746h;
import p377r0.InterfaceC10742d;

/* renamed from: T.T1 */
/* loaded from: classes3.dex */
public final class C4303T1 extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5040a f16307n;

    /* renamed from: o */
    public final /* synthetic */ int f16308o;

    /* renamed from: p */
    public final /* synthetic */ float f16309p;

    /* renamed from: q */
    public final /* synthetic */ float f16310q;

    /* renamed from: r */
    public final /* synthetic */ long f16311r;

    /* renamed from: s */
    public final /* synthetic */ C10746h f16312s;

    /* renamed from: t */
    public final /* synthetic */ long f16313t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4303T1(InterfaceC5040a interfaceC5040a, int i8, float f8, float f9, long j8, C10746h c10746h, long j9) {
        super(1);
        this.f16307n = interfaceC5040a;
        this.f16308o = i8;
        this.f16309p = f8;
        this.f16310q = f9;
        this.f16311r = j8;
        this.f16312s = c10746h;
        this.f16313t = j9;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        InterfaceC10742d interfaceC10742d = (InterfaceC10742d) obj;
        float floatValue = ((Number) this.f16307n.mo15a()).floatValue() * 360.0f;
        int i8 = this.f16308o;
        float f8 = this.f16309p;
        if (i8 != 0 && C10336f.m16552b(interfaceC10742d.mo2902c()) <= C10336f.m16555e(interfaceC10742d.mo2902c())) {
            f8 += this.f16310q;
        }
        float mo624k0 = (f8 / ((float) (interfaceC10742d.mo624k0(C10336f.m16555e(interfaceC10742d.mo2902c())) * 3.141592653589793d))) * 360.0f;
        float min = Math.min(floatValue, mo624k0) + 270.0f + floatValue;
        float min2 = (360.0f - floatValue) - (Math.min(floatValue, mo624k0) * 2);
        long j8 = this.f16311r;
        C10746h c10746h = this.f16312s;
        AbstractC4352e2.m7461f(interfaceC10742d, min, min2, j8, c10746h);
        AbstractC4352e2.m7461f(interfaceC10742d, 270.0f, floatValue, this.f16313t, c10746h);
        return C0900B.f3255a;
    }
}
