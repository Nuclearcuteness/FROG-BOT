package p329l5;

import androidx.compose.foundation.layout.AbstractC6075a;
import java.util.List;
import p017C.C0404d;
import p041E6.C0900B;
import p070I0.InterfaceC1599e1;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5046g;
import p188W.C5145l;
import p188W.C5155q;
import p193W4.C5399s2;
import p193W4.C5411w;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p247c4.AbstractC6513v;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p320k5.C9181U7;
import p320k5.C9295g7;
import p320k5.C9442w4;
import p342n0.InterfaceC10248g;

/* renamed from: l5.I3 */
/* loaded from: classes3.dex */
public final class C9664I3 extends AbstractC5445l implements InterfaceC5046g {

    /* renamed from: n */
    public final /* synthetic */ List f40783n;

    /* renamed from: o */
    public final /* synthetic */ String f40784o;

    /* renamed from: p */
    public final /* synthetic */ C5399s2 f40785p;

    /* renamed from: q */
    public final /* synthetic */ C9295g7 f40786q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC10248g f40787r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC1599e1 f40788s;

    /* renamed from: t */
    public final /* synthetic */ C9181U7 f40789t;

    /* renamed from: u */
    public final /* synthetic */ int f40790u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9664I3(List list, String str, C5399s2 c5399s2, C9295g7 c9295g7, InterfaceC10248g interfaceC10248g, InterfaceC1599e1 interfaceC1599e1, C9181U7 c9181u7, int i8) {
        super(4);
        this.f40783n = list;
        this.f40784o = str;
        this.f40785p = c5399s2;
        this.f40786q = c9295g7;
        this.f40787r = interfaceC10248g;
        this.f40788s = interfaceC1599e1;
        this.f40789t = c9181u7;
        this.f40790u = i8;
    }

    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    public final Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
        int i8;
        C9295g7 c9295g7;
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
            C9442w4 c9442w4 = (C9442w4) this.f40783n.get(intValue);
            c5155q.m8506Y(363279615);
            int i9 = c9442w4.f39868a;
            C5411w c5411w = c9442w4.f39869b;
            String str = this.f40784o;
            boolean m9023c = str != null ? AbstractC5444k.m9023c(c5411w.f22018b, str) : this.f40785p == null && (c9295g7 = this.f40786q) != null && i9 == c9295g7.f39192a - 1;
            InterfaceC7738q m10199j = AbstractC6075a.m10199j(C7735n.f31624m, 20, 0.0f, 2);
            c5155q.m8506Y(-1224400529);
            boolean m8524i = c5155q.m8524i(this.f40787r) | c5155q.m8520g(this.f40788s);
            C9181U7 c9181u7 = this.f40789t;
            boolean m8520g = m8524i | c5155q.m8520g(c9181u7) | c5155q.m8516e(this.f40790u) | c5155q.m8520g(c5411w) | c5155q.m8516e(i9);
            Object m8497O = c5155q.m8497O();
            if (m8520g || m8497O == C5145l.f20694a) {
                C9601B3 c9601b3 = new C9601B3(this.f40787r, this.f40788s, c9181u7, this.f40790u, c5411w, i9);
                c5155q.m8525i0(c9601b3);
                m8497O = c9601b3;
            }
            c5155q.m8536q(false);
            AbstractC6513v.m11418m(c5411w.f22017a, "", m9023c, m10199j, null, (InterfaceC5040a) m8497O, c5155q, 3120, 16);
            c5155q.m8536q(false);
        }
        return C0900B.f3255a;
    }
}
