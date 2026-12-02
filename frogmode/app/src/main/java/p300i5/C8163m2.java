package p300i5;

import com.anilili.data.model.EpisodeItem;
import java.util.List;
import java.util.Map;
import p008B.AbstractC0203L;
import p017C.C0404d;
import p039E4.C0799B;
import p041E6.C0900B;
import p129P.AbstractC3488b;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5046g;
import p188W.C5145l;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p244c1.AbstractC6463r;
import p273f5.C7267i0;
import p342n0.C10257p;

/* renamed from: i5.m2 */
/* loaded from: classes3.dex */
public final class C8163m2 extends AbstractC5445l implements InterfaceC5046g {

    /* renamed from: n */
    public final /* synthetic */ List f34799n;

    /* renamed from: o */
    public final /* synthetic */ Map f34800o;

    /* renamed from: p */
    public final /* synthetic */ int f34801p;

    /* renamed from: q */
    public final /* synthetic */ C0799B f34802q;

    /* renamed from: r */
    public final /* synthetic */ String f34803r;

    /* renamed from: s */
    public final /* synthetic */ boolean f34804s;

    /* renamed from: t */
    public final /* synthetic */ C10257p f34805t;

    /* renamed from: u */
    public final /* synthetic */ C7267i0 f34806u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8163m2(List list, Map map, int i8, C0799B c0799b, String str, boolean z8, C10257p c10257p, C7267i0 c7267i0) {
        super(4);
        this.f34799n = list;
        this.f34800o = map;
        this.f34801p = i8;
        this.f34802q = c0799b;
        this.f34803r = str;
        this.f34804s = z8;
        this.f34805t = c10257p;
        this.f34806u = c7267i0;
    }

    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    public final Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
        int i8;
        C10257p c10257p;
        Object obj5 = (C0404d) obj;
        int intValue = ((Number) obj2).intValue();
        C5155q c5155q = (C5155q) obj3;
        int intValue2 = ((Number) obj4).intValue();
        if ((intValue2 & 6) == 0) {
            i8 = (c5155q.m8520g(obj5) ? 4 : 2) | intValue2;
        } else {
            i8 = intValue2;
        }
        if ((intValue2 & 48) == 0) {
            i8 |= c5155q.m8516e(intValue) ? 32 : 16;
        }
        if ((i8 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            EpisodeItem episodeItem = (EpisodeItem) this.f34799n.get(intValue);
            c5155q.m8506Y(1095423813);
            Integer num = (Integer) this.f34800o.get(episodeItem.getPipeId());
            boolean z8 = num != null && num.intValue() == this.f34801p;
            float m6360A = AbstractC3488b.m6360A(this.f34802q, episodeItem.getNumber());
            c5155q.m8506Y(-2042860555);
            Object obj6 = C5145l.f20694a;
            if (z8) {
                c10257p = this.f34805t;
            } else {
                c5155q.m8506Y(1849434622);
                Object m8497O = c5155q.m8497O();
                if (m8497O == obj6) {
                    m8497O = AbstractC0203L.m520u(c5155q);
                }
                c10257p = (C10257p) m8497O;
                c5155q.m8536q(false);
            }
            C10257p c10257p2 = c10257p;
            c5155q.m8536q(false);
            c5155q.m8506Y(-1633490746);
            C7267i0 c7267i0 = this.f34806u;
            boolean m8520g = c5155q.m8520g(c7267i0) | c5155q.m8520g(episodeItem);
            Object m8497O2 = c5155q.m8497O();
            if (m8520g || m8497O2 == obj6) {
                m8497O2 = new C8173n2(c7267i0, episodeItem, 1);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            AbstractC6463r.m11188h(episodeItem, this.f34803r, this.f34804s, z8, m6360A, c10257p2, (InterfaceC5040a) m8497O2, null, c5155q, 0);
            c5155q.m8536q(false);
        }
        return C0900B.f3255a;
    }
}
