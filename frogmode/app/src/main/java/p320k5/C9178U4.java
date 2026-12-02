package p320k5;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0914m;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p093K6.InterfaceC2717d;
import p195W6.AbstractC5444k;
import p195W6.C5453t;
import p293h7.AbstractC7635F;
import p322k7.C9528m0;
import p322k7.InterfaceC9519i;
import p340m7.C10207e;

/* renamed from: k5.U4 */
/* loaded from: classes3.dex */
public final class C9178U4 implements InterfaceC9519i {

    /* renamed from: m */
    public final /* synthetic */ C9528m0 f38609m;

    /* renamed from: n */
    public final /* synthetic */ Set f38610n;

    /* renamed from: o */
    public final /* synthetic */ C5453t f38611o;

    /* renamed from: p */
    public final /* synthetic */ Long f38612p;

    /* renamed from: q */
    public final /* synthetic */ C10207e f38613q;

    /* renamed from: r */
    public final /* synthetic */ C9196W4 f38614r;

    public C9178U4(C9528m0 c9528m0, Set set, C5453t c5453t, Long l8, C10207e c10207e, C9196W4 c9196w4) {
        this.f38609m = c9528m0;
        this.f38610n = set;
        this.f38611o = c5453t;
        this.f38612p = l8;
        this.f38613q = c10207e;
        this.f38614r = c9196w4;
    }

    @Override // p322k7.InterfaceC9519i
    /* renamed from: j */
    public final Object mo2j(Object obj, InterfaceC2717d interfaceC2717d) {
        C9089K4 m15222a;
        Long l8;
        C9000A5 c9000a5 = (C9000A5) obj;
        C9263d5 c9263d5 = c9000a5.f37682a;
        C9528m0 c9528m0 = this.f38609m;
        C9089K4 c9089k4 = (C9089K4) c9528m0.getValue();
        Object obj2 = c9000a5.f37683b;
        Throwable m1988a = C0914m.m1988a(obj2);
        Set set = this.f38610n;
        String str = c9263d5.f39042a;
        C9196W4 c9196w4 = this.f38614r;
        if (m1988a == null) {
            C9144Q5 c9144q5 = (C9144Q5) obj2;
            set.remove(c9263d5);
            C5453t c5453t = this.f38611o;
            if (!c5453t.f22109m && (l8 = this.f38612p) != null) {
                c5453t.f22109m = true;
                C10207e c10207e = this.f38613q;
                if (c10207e != null) {
                    AbstractC7635F.m13243x(c10207e, null, null, new C9169T4(c9196w4, c9144q5, l8, null), 3);
                }
            }
            List list = c9089k4.f38141a;
            List list2 = list;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    if (AbstractC5444k.m9023c((C9144Q5) it.next(), c9144q5)) {
                        break;
                    }
                }
            }
            list = AbstractC1147p.m2318d1(list, c9144q5);
            m15222a = C9089K4.m15222a(c9089k4, list, AbstractC1125G.m2227f0(str, c9089k4.f38142b), 12);
        } else {
            EnumC9266d8 m15451b = AbstractC9300h2.m15451b(m1988a);
            AbstractC9300h2.m15450a(c9196w4.f38754a.m15198a(), str, m15451b);
            if (!AbstractC9090K5.f38146b.contains(m15451b) || AbstractC9090K5.m15224a(m1988a)) {
                set.remove(c9263d5);
            }
            m15222a = C9089K4.m15222a(c9089k4, null, AbstractC1125G.m2230i0(c9089k4.f38142b, new C0911j(str, m15451b)), 13);
        }
        c9528m0.m15773k(null, m15222a);
        return C0900B.f3255a;
    }
}
