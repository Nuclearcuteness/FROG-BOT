package p162T;

import p000A.InterfaceC0012m;
import p041E6.C0900B;
import p062H0.AbstractC1382g;
import p154S.AbstractC4003A;
import p154S.AbstractC4028u;
import p154S.AbstractC4030w;
import p154S.C4009b;
import p154S.C4011d;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5445l;
import p407v.C11326B0;

/* renamed from: T.v0 */
/* loaded from: classes.dex */
public final class C4435v0 extends AbstractC5445l implements InterfaceC5040a {

    /* renamed from: n */
    public final /* synthetic */ int f17124n;

    /* renamed from: o */
    public final /* synthetic */ C4440w0 f17125o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4435v0(C4440w0 c4440w0, int i8) {
        super(0);
        this.f17124n = i8;
        this.f17125o = c4440w0;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        C4440w0 c4440w0 = this.f17125o;
        switch (this.f17124n) {
            case 0:
                return AbstractC4362g2.f16698a;
            default:
                if (((C4357f2) AbstractC1382g.m3005f(c4440w0, AbstractC4367h2.f16728b)) == null) {
                    AbstractC4030w abstractC4030w = c4440w0.f17151F;
                    if (abstractC4030w != null) {
                        c4440w0.m3094z0(abstractC4030w);
                    }
                } else if (c4440w0.f17151F == null) {
                    C4430u0 c4430u0 = new C4430u0(c4440w0);
                    C4435v0 c4435v0 = new C4435v0(c4440w0, 0);
                    C11326B0 c11326b0 = AbstractC4028u.f14791a;
                    boolean z8 = AbstractC4003A.f14704a;
                    InterfaceC0012m interfaceC0012m = c4440w0.f17147B;
                    boolean z9 = c4440w0.f17148C;
                    float f8 = c4440w0.f17149D;
                    AbstractC4030w c4011d = z8 ? new C4011d(interfaceC0012m, z9, f8, c4430u0, c4435v0) : new C4009b(interfaceC0012m, z9, f8, c4430u0, c4435v0);
                    c4440w0.m3093y0(c4011d);
                    c4440w0.f17151F = c4011d;
                }
                return C0900B.f3255a;
        }
    }
}
