package p219Z4;

import java.util.Arrays;
import java.util.List;
import p017C.C0404d;
import p041E6.C0900B;
import p057G4.AbstractC1258P;
import p057G4.C1257O;
import p129P.AbstractC3488b;
import p162T.AbstractC4237E3;
import p162T.AbstractC4380k0;
import p162T.C4370i0;
import p180V0.AbstractC4860i;
import p180V0.C4871t;
import p180V0.C4873v;
import p186V6.InterfaceC5046g;
import p188W.AbstractC5147m;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p266e7.AbstractC7049p;
import p322k7.C9528m0;

/* renamed from: Z4.f */
/* loaded from: classes3.dex */
public final class C5822f extends AbstractC5445l implements InterfaceC5046g {

    /* renamed from: n */
    public final /* synthetic */ List f22988n;

    /* renamed from: o */
    public final /* synthetic */ boolean f22989o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5822f(boolean z8, List list) {
        super(4);
        this.f22988n = list;
        this.f22989o = z8;
    }

    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    public final Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
        int i8;
        long j8;
        C0404d c0404d = (C0404d) obj;
        int intValue = ((Number) obj2).intValue();
        C5155q c5155q = (C5155q) obj3;
        int intValue2 = ((Number) obj4).intValue();
        if ((intValue2 & 6) == 0) {
            i8 = (c5155q.m8520g(c0404d) ? 4 : 2) | intValue2;
        } else {
            i8 = intValue2;
        }
        if ((intValue2 & 48) == 0) {
            i8 |= c5155q.m8516e(intValue) ? 32 : 16;
        }
        if ((i8 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C1257O c1257o = (C1257O) this.f22988n.get(intValue);
            c5155q.m8506Y(-241285994);
            boolean m12340O0 = AbstractC7049p.m12340O0(c1257o.f4354b, "FAIL", true);
            String str = c1257o.f4354b;
            boolean z8 = m12340O0 || AbstractC7049p.m12340O0(str, "WARNING", false) || AbstractC7049p.m12340O0(str, "threw", false);
            C9528m0 c9528m0 = AbstractC1258P.f4355a;
            long j9 = 1000;
            long j10 = c1257o.f4353a;
            long j11 = j10 / j9;
            long j12 = 60;
            String m8428G = AbstractC5147m.m8428G(String.format("%02d:%02d.%d", Arrays.copyOf(new Object[]{Long.valueOf((j11 / j12) % j12), Long.valueOf(j11 % j12), Long.valueOf((j10 % j9) / 100)}, 3)), "  ", str);
            C4873v c4873v = AbstractC4860i.f19449o;
            long m6368I = AbstractC3488b.m6368I(this.f22989o ? 10 : 13);
            C4871t c4871t = z8 ? C4871t.f19475v : C4871t.f19472s;
            if (z8) {
                c5155q.m8506Y(-240788879);
                j8 = ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16790w;
                c5155q.m8536q(false);
            } else {
                c5155q.m8506Y(-240704218);
                j8 = ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16786s;
                c5155q.m8536q(false);
            }
            AbstractC4237E3.m7395b(m8428G, null, j8, m6368I, c4871t, c4873v, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q, 0, 0, 130962);
            c5155q.m8536q(false);
        }
        return C0900B.f3255a;
    }
}
