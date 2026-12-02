package p228a5;

import com.google.android.gms.internal.cast.AbstractC6689e;
import java.util.Iterator;
import java.util.List;
import p008B.C0183B;
import p041E6.C0900B;
import p043F.C0948D;
import p043F.C0966e;
import p091K4.C2492k2;
import p150R4.AbstractC3780G1;
import p150R4.C3855Z1;
import p162T.AbstractC4283O0;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5046g;
import p188W.C5112U;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p300i5.C7829D4;
import p320k5.C9132P2;
import p320k5.C9181U7;

/* renamed from: a5.j0 */
/* loaded from: classes3.dex */
public final class C5991j0 implements InterfaceC5046g {

    /* renamed from: m */
    public final /* synthetic */ int f23769m = 0;

    /* renamed from: n */
    public final /* synthetic */ Object f23770n;

    /* renamed from: o */
    public final /* synthetic */ Object f23771o;

    /* renamed from: p */
    public final /* synthetic */ Object f23772p;

    /* renamed from: q */
    public final /* synthetic */ Object f23773q;

    public C5991j0(EnumC6010t enumC6010t, InterfaceC5042c interfaceC5042c, String str, InterfaceC5042c interfaceC5042c2) {
        this.f23770n = enumC6010t;
        this.f23771o = interfaceC5042c;
        this.f23773q = str;
        this.f23772p = interfaceC5042c2;
    }

    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    public final Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
        switch (this.f23769m) {
            case 0:
                InterfaceC5040a interfaceC5040a = (InterfaceC5040a) obj2;
                C5155q c5155q = (C5155q) obj3;
                int intValue = ((Number) obj4).intValue();
                AbstractC5444k.m9028h((C0183B) obj, "$this$PageSortControl");
                AbstractC5444k.m9028h(interfaceC5040a, "dismiss");
                if ((intValue & 48) == 0) {
                    intValue |= c5155q.m8524i(interfaceC5040a) ? 32 : 16;
                }
                int i8 = intValue;
                if ((i8 & 145) == 144 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    AbstractC3780G1.m6993I("Sort by", c5155q, 6);
                    c5155q.m8506Y(-725551686);
                    Iterator it = EnumC6010t.f23889p.iterator();
                    while (true) {
                        boolean hasNext = it.hasNext();
                        C5112U c5112u = C5145l.f20694a;
                        if (hasNext) {
                            EnumC6010t enumC6010t = (EnumC6010t) it.next();
                            String str = enumC6010t.f23890m;
                            boolean z8 = enumC6010t == ((EnumC6010t) this.f23770n);
                            c5155q.m8506Y(-1746271574);
                            boolean z9 = (i8 & 112) == 32;
                            InterfaceC5042c interfaceC5042c = (InterfaceC5042c) this.f23771o;
                            boolean m8520g = c5155q.m8520g(interfaceC5042c) | z9 | c5155q.m8516e(enumC6010t.ordinal());
                            Object m8497O = c5155q.m8497O();
                            if (m8520g || m8497O == c5112u) {
                                m8497O = new C2492k2(interfaceC5040a, interfaceC5042c, enumC6010t, 13);
                                c5155q.m8525i0(m8497O);
                            }
                            c5155q.m8536q(false);
                            AbstractC3780G1.m6992H(0, (InterfaceC5040a) m8497O, c5155q, str, z8);
                        } else {
                            c5155q.m8536q(false);
                            AbstractC4283O0.m7421c(null, 0.0f, 0L, c5155q, 0, 7);
                            AbstractC3780G1.m6993I("Airing status", c5155q, 6);
                            for (C3855Z1 c3855z1 : AbstractC5927D0.f23409b) {
                                String str2 = c3855z1.f14024b;
                                boolean m9023c = AbstractC5444k.m9023c(c3855z1.f14023a, (String) this.f23773q);
                                c5155q.m8506Y(-1746271574);
                                boolean z10 = (i8 & 112) == 32;
                                InterfaceC5042c interfaceC5042c2 = (InterfaceC5042c) this.f23772p;
                                boolean m8520g2 = z10 | c5155q.m8520g(interfaceC5042c2) | c5155q.m8520g(c3855z1);
                                Object m8497O2 = c5155q.m8497O();
                                if (m8520g2 || m8497O2 == c5112u) {
                                    m8497O2 = new C2492k2(interfaceC5040a, interfaceC5042c2, c3855z1, 14);
                                    c5155q.m8525i0(m8497O2);
                                }
                                c5155q.m8536q(false);
                                AbstractC3780G1.m6992H(0, (InterfaceC5040a) m8497O2, c5155q, str2, m9023c);
                            }
                        }
                    }
                }
                break;
            default:
                int intValue2 = ((Number) obj2).intValue();
                C5155q c5155q2 = (C5155q) obj3;
                ((Number) obj4).intValue();
                AbstractC5444k.m9028h((C0948D) obj, "$this$VerticalPager");
                C9132P2 c9132p2 = (C9132P2) ((List) ((InterfaceC5122Z) this.f23773q).getValue()).get(intValue2);
                boolean z11 = intValue2 == ((C0966e) this.f23771o).m2050j();
                InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) this.f23772p;
                boolean booleanValue = ((Boolean) interfaceC5122Z.getValue()).booleanValue();
                c5155q2.m8506Y(5004770);
                boolean m8520g3 = c5155q2.m8520g(interfaceC5122Z);
                Object m8497O3 = c5155q2.m8497O();
                if (m8520g3 || m8497O3 == C5145l.f20694a) {
                    m8497O3 = new C7829D4(20, interfaceC5122Z);
                    c5155q2.m8525i0(m8497O3);
                }
                c5155q2.m8536q(false);
                AbstractC6689e.m11959b((C9181U7) this.f23770n, c9132p2, z11, booleanValue, (InterfaceC5040a) m8497O3, c5155q2, 0);
                break;
        }
        return C0900B.f3255a;
    }

    public C5991j0(C9181U7 c9181u7, C0966e c0966e, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2) {
        this.f23770n = c9181u7;
        this.f23771o = c0966e;
        this.f23772p = interfaceC5122Z;
        this.f23773q = interfaceC5122Z2;
    }
}
