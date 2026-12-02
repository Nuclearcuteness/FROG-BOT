package p329l5;

import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import java.util.List;
import p017C.C0404d;
import p041E6.C0900B;
import p137Q0.C3617M;
import p162T.AbstractC4237E3;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5046g;
import p188W.C5130d0;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p193W4.C5411w;
import p195W6.AbstractC5445l;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p320k5.C9180U6;
import p320k5.C9442w4;

/* renamed from: l5.q4 */
/* loaded from: classes3.dex */
public final class C9974q4 extends AbstractC5445l implements InterfaceC5046g {

    /* renamed from: n */
    public final /* synthetic */ List f42657n;

    /* renamed from: o */
    public final /* synthetic */ C9180U6 f42658o;

    /* renamed from: p */
    public final /* synthetic */ C5130d0 f42659p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5122Z f42660q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5122Z f42661r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9974q4(List list, C9180U6 c9180u6, C5130d0 c5130d0, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2) {
        super(4);
        this.f42657n = list;
        this.f42658o = c9180u6;
        this.f42659p = c5130d0;
        this.f42660q = interfaceC5122Z;
        this.f42661r = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    public final Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
        int i8;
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
            C9442w4 c9442w4 = (C9442w4) this.f42657n.get(intValue);
            c5155q.m8506Y(-1177780820);
            int i9 = c9442w4.f39868a;
            C5411w c5411w = c9442w4.f39869b;
            C3617M c3617m = AbstractC9820Z7.f41707f;
            C5130d0 c5130d0 = this.f42659p;
            int m8389f = c5130d0.m8389f();
            C9180U6 c9180u6 = this.f42658o;
            long j8 = i9 == m8389f ? c9180u6.f38620a : c9180u6.f38630k;
            InterfaceC7738q m10214e = AbstractC6079e.m10214e(C7735n.f31624m, 1.0f);
            c5155q.m8506Y(-1224400529);
            boolean m8520g = c5155q.m8520g(c5130d0) | c5155q.m8516e(i9) | c5155q.m8520g(this.f42660q) | c5155q.m8520g(c5411w) | c5155q.m8520g(this.f42661r);
            Object m8497O = c5155q.m8497O();
            if (m8520g || m8497O == C5145l.f20694a) {
                C9965p4 c9965p4 = new C9965p4(i9, c5411w, this.f42659p, this.f42660q, this.f42661r);
                c5155q.m8525i0(c9965p4);
                m8497O = c9965p4;
            }
            c5155q.m8536q(false);
            AbstractC4237E3.m7395b(c5411w.f22017a, AbstractC6075a.m10198i(AbstractC6065a.m10179e(m10214e, false, null, null, (InterfaceC5040a) m8497O, 7), 22, 13), j8, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m, c5155q, 0, 1572864, 65528);
            c5155q.m8536q(false);
        }
        return C0900B.f3255a;
    }
}
