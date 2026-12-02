package p300i5;

import com.anilili.data.model.EpisodeItem;
import java.util.List;
import java.util.Map;
import p017C.C0404d;
import p039E4.C0799B;
import p041E6.C0900B;
import p125O4.C3419n0;
import p125O4.C3467y0;
import p129P.AbstractC3488b;
import p150R4.AbstractC3780G1;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5046g;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5445l;

/* renamed from: i5.h7 */
/* loaded from: classes3.dex */
public final class C8118h7 extends AbstractC5445l implements InterfaceC5046g {

    /* renamed from: n */
    public final /* synthetic */ List f34461n;

    /* renamed from: o */
    public final /* synthetic */ Map f34462o;

    /* renamed from: p */
    public final /* synthetic */ List f34463p;

    /* renamed from: q */
    public final /* synthetic */ C7851F6 f34464q;

    /* renamed from: r */
    public final /* synthetic */ C0799B f34465r;

    /* renamed from: s */
    public final /* synthetic */ Map f34466s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5042c f34467t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f34468u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8118h7(List list, Map map, List list2, C7851F6 c7851f6, C0799B c0799b, Map map2, InterfaceC5042c interfaceC5042c, InterfaceC5122Z interfaceC5122Z) {
        super(4);
        this.f34461n = list;
        this.f34462o = map;
        this.f34463p = list2;
        this.f34464q = c7851f6;
        this.f34465r = c0799b;
        this.f34466s = map2;
        this.f34467t = interfaceC5042c;
        this.f34468u = interfaceC5122Z;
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
            EpisodeItem episodeItem = (EpisodeItem) this.f34461n.get(intValue);
            c5155q.m8506Y(-1942252749);
            Integer num = (Integer) this.f34462o.get(episodeItem.getPipeId());
            int intValue3 = num != null ? num.intValue() : -1;
            C7851F6 c7851f6 = this.f34464q;
            String m7016c0 = AbstractC3780G1.m7016c0(c7851f6.f32275m, this.f34463p);
            float f8 = AbstractC7985T7.f33415a;
            boolean booleanValue = ((Boolean) this.f34468u.getValue()).booleanValue();
            boolean z8 = intValue3 == c7851f6.f32264b;
            float m6360A = AbstractC3488b.m6360A(this.f34465r, episodeItem.getNumber());
            C3467y0 c3467y0 = C3467y0.f12539a;
            C3419n0 c3419n0 = (C3419n0) this.f34466s.get(C3467y0.m6264o(c7851f6.f32266d.getApi(), c7851f6.f32269g, episodeItem.getDisplayNumber()));
            c5155q.m8506Y(-1633490746);
            boolean m8516e = c5155q.m8516e(intValue3);
            InterfaceC5042c interfaceC5042c = this.f34467t;
            boolean m8520g = m8516e | c5155q.m8520g(interfaceC5042c);
            Object m8497O = c5155q.m8497O();
            if (m8520g || m8497O == C5145l.f20694a) {
                m8497O = new C8088e7(intValue3, 1, interfaceC5042c);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            AbstractC7985T7.m13652f(episodeItem, m7016c0, booleanValue, z8, (InterfaceC5040a) m8497O, m6360A, c3419n0, c5155q, 0);
            c5155q.m8536q(false);
        }
        return C0900B.f3255a;
    }
}
