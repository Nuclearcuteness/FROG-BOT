package p159S4;

import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.C6077c;
import p017C.C0404d;
import p041E6.C0900B;
import p070I0.AbstractC1652w0;
import p129P.AbstractC3488b;
import p137Q0.C3617M;
import p162T.AbstractC4237E3;
import p162T.AbstractC4277M3;
import p162T.AbstractC4380k0;
import p162T.C4272L3;
import p162T.C4370i0;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5147m;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p244c1.C6446a;
import p244c1.C6460o;
import p244c1.InterfaceC6447b;
import p295i0.C7735n;
import p300i5.AbstractC7985T7;
import p359p0.C10548x;

/* renamed from: S4.F1 */
/* loaded from: classes3.dex */
public final class C4072F1 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f14921m;

    /* renamed from: n */
    public final /* synthetic */ float f14922n;

    /* renamed from: o */
    public final /* synthetic */ Object f14923o;

    public /* synthetic */ C4072F1(float f8, int i8, Object obj) {
        this.f14921m = i8;
        this.f14922n = f8;
        this.f14923o = obj;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        long m6380U;
        C0900B c0900b = C0900B.f3255a;
        float f8 = this.f14922n;
        Object obj4 = this.f14923o;
        switch (this.f14921m) {
            case 0:
                C6077c c6077c = (C6077c) obj;
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h(c6077c, "$this$BoxWithConstraints");
                if ((intValue & 6) == 0) {
                    intValue |= c5155q.m8520g(c6077c) ? 4 : 2;
                }
                if ((intValue & 19) != 18 || !c5155q.m8487E()) {
                    C3617M c3617m = ((C4272L3) c5155q.m8530l(AbstractC4277M3.f16205a)).f16150k;
                    InterfaceC6447b interfaceC6447b = (InterfaceC6447b) c5155q.m8530l(AbstractC1652w0.f5726f);
                    if (AbstractC3488b.m6375P(c3617m.f13124b.f13197c)) {
                        long j8 = c3617m.f13123a.f13073b;
                        AbstractC3488b.m6407r(j8);
                        m6380U = AbstractC3488b.m6380U(C6460o.m11153c(j8) * 1.4f, 1095216660480L & j8);
                    } else {
                        m6380U = c3617m.f13124b.f13197c;
                    }
                    float mo613V = interfaceC6447b.mo613V(m6380U);
                    float mo627y = interfaceC6447b.mo627y(f8);
                    int min = C6446a.m11056c(c6077c.f24405b) ? Math.min(2, (int) ((C6446a.m11060g(r10) - mo627y) / mo613V)) : 2;
                    if (min > 0) {
                        AbstractC4237E3.m7395b((String) obj4, AbstractC6075a.m10201l(C7735n.f31624m, 0.0f, this.f14922n, 0.0f, 0.0f, 13), C10548x.m17061c(0.78f, C10548x.f44717e), 0L, null, null, 0L, null, 0L, 2, false, min, 0, null, c3617m, c5155q, 384, 48, 55288);
                        break;
                    }
                } else {
                    c5155q.m8500S();
                    break;
                }
                break;
            default:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue2 & 17) != 16 || !c5155q2.m8487E()) {
                    float f9 = AbstractC7985T7.f33415a;
                    AbstractC4237E3.m7395b(AbstractC5147m.m8443n("No episode matches “", (String) ((InterfaceC5122Z) obj4).getValue(), "”."), AbstractC6075a.m10198i(C7735n.f31624m, f8, 12), ((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16786s, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q2.m8530l(AbstractC4277M3.f16205a)).f16150k, c5155q2, 0, 0, 65528);
                    break;
                } else {
                    c5155q2.m8500S();
                    break;
                }
                break;
        }
        return c0900b;
    }
}
