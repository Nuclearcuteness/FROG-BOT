package p162T;

import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p377r0.C10746h;
import p377r0.InterfaceC10742d;
import p407v.C11335G;

/* renamed from: T.V1 */
/* loaded from: classes3.dex */
public final class C4311V1 extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ long f16341n;

    /* renamed from: o */
    public final /* synthetic */ C10746h f16342o;

    /* renamed from: p */
    public final /* synthetic */ C11335G f16343p;

    /* renamed from: q */
    public final /* synthetic */ C11335G f16344q;

    /* renamed from: r */
    public final /* synthetic */ C11335G f16345r;

    /* renamed from: s */
    public final /* synthetic */ C11335G f16346s;

    /* renamed from: t */
    public final /* synthetic */ float f16347t;

    /* renamed from: u */
    public final /* synthetic */ long f16348u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4311V1(long j8, C10746h c10746h, C11335G c11335g, C11335G c11335g2, C11335G c11335g3, C11335G c11335g4, float f8, long j9) {
        super(1);
        this.f16341n = j8;
        this.f16342o = c10746h;
        this.f16343p = c11335g;
        this.f16344q = c11335g2;
        this.f16345r = c11335g3;
        this.f16346s = c11335g4;
        this.f16347t = f8;
        this.f16348u = j9;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        float f8;
        InterfaceC10742d interfaceC10742d = (InterfaceC10742d) obj;
        C10746h c10746h = this.f16342o;
        AbstractC4352e2.m7461f(interfaceC10742d, 0.0f, 360.0f, this.f16341n, c10746h);
        float floatValue = (((Number) this.f16343p.f48090p.getValue()).floatValue() * 216.0f) % 360.0f;
        float floatValue2 = ((Number) this.f16344q.f48090p.getValue()).floatValue();
        C11335G c11335g = this.f16345r;
        float abs = Math.abs(floatValue2 - ((Number) c11335g.f48090p.getValue()).floatValue());
        float floatValue3 = ((Number) c11335g.f48090p.getValue()).floatValue() + ((Number) this.f16346s.f48090p.getValue()).floatValue() + (floatValue - 90.0f);
        if (c10746h.f45708c == 0) {
            f8 = 0.0f;
        } else {
            f8 = ((this.f16347t / (AbstractC4352e2.f16611e / 2)) * 57.29578f) / 2.0f;
        }
        AbstractC4352e2.m7461f(interfaceC10742d, floatValue3 + f8, Math.max(abs, 0.1f), this.f16348u, c10746h);
        return C0900B.f3255a;
    }
}
