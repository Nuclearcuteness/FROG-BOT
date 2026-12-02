package p193W4;

import java.util.List;
import java.util.Map;
import p017C.C0404d;
import p041E6.C0900B;
import p184V4.AbstractC4912E0;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p188W.C5145l;
import p188W.C5155q;
import p195W6.AbstractC5444k;

/* renamed from: W4.k1 */
/* loaded from: classes3.dex */
public final class C5366k1 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ List f21783m;

    /* renamed from: n */
    public final /* synthetic */ Map f21784n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5042c f21785o;

    /* renamed from: p */
    public final /* synthetic */ float f21786p;

    /* renamed from: q */
    public final /* synthetic */ Map f21787q;

    public C5366k1(List list, Map map, InterfaceC5042c interfaceC5042c, float f8, Map map2) {
        this.f21783m = list;
        this.f21784n = map;
        this.f21785o = interfaceC5042c;
        this.f21786p = f8;
        this.f21787q = map2;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h((C0404d) obj, "$this$item");
        if ((intValue & 17) == 16 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            c5155q.m8506Y(-1633490746);
            Map map = this.f21784n;
            boolean m8524i = c5155q.m8524i(map);
            InterfaceC5042c interfaceC5042c = this.f21785o;
            boolean m8520g = m8524i | c5155q.m8520g(interfaceC5042c);
            Object m8497O = c5155q.m8497O();
            if (m8520g || m8497O == C5145l.f20694a) {
                m8497O = new C5362j1(map, interfaceC5042c, 0);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            AbstractC4912E0.m8170g(this.f21783m, (InterfaceC5042c) m8497O, null, this.f21786p, true, this.f21787q, c5155q, 24960, 0);
        }
        return C0900B.f3255a;
    }
}
