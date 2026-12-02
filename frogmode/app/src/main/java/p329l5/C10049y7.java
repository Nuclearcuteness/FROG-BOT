package p329l5;

import androidx.compose.foundation.layout.AbstractC6075a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p008B.AbstractC0240l;
import p008B.C0183B;
import p008B.C0230g;
import p008B.C0253r0;
import p017C.C0404d;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p150R4.C3934p1;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p244c1.AbstractC6463r;
import p320k5.C9132P2;
import p320k5.C9181U7;
import p442z0.AbstractC12295c;

/* renamed from: l5.y7 */
/* loaded from: classes3.dex */
public final class C10049y7 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f43131m;

    /* renamed from: n */
    public final /* synthetic */ boolean f43132n;

    /* renamed from: o */
    public final /* synthetic */ Object f43133o;

    /* renamed from: p */
    public final /* synthetic */ Object f43134p;

    /* renamed from: q */
    public final /* synthetic */ int f43135q;

    public C10049y7(int i8, C3934p1 c3934p1, boolean z8, InterfaceC5122Z interfaceC5122Z) {
        this.f43131m = 2;
        this.f43135q = i8;
        this.f43133o = c3934p1;
        this.f43132n = z8;
        this.f43134p = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        switch (this.f43131m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0183B) obj, "$this$SectionPanel");
                if ((intValue & 17) == 16 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    boolean z8 = this.f43132n;
                    List list = (List) this.f43134p;
                    if (z8) {
                        c5155q.m8506Y(1503436768);
                        List list2 = list;
                        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list2, 10));
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            arrayList.add((C9132P2) ((C0911j) it.next()).f3268m);
                        }
                        AbstractC9802X7.m16005r((C9181U7) this.f43133o, AbstractC1147p.m2326l1(arrayList, this.f43135q * 3), this.f43135q, true, c5155q, 3072, 0);
                        c5155q.m8536q(false);
                    } else {
                        c5155q.m8506Y(1503568704);
                        C0253r0 m10190a = AbstractC6075a.m10190a(2, 14);
                        C0230g m577h = AbstractC0240l.m577h(12);
                        c5155q.m8506Y(-1633490746);
                        boolean m8524i = c5155q.m8524i(list);
                        C9181U7 c9181u7 = (C9181U7) this.f43133o;
                        boolean m8520g = m8524i | c5155q.m8520g(c9181u7);
                        Object m8497O = c5155q.m8497O();
                        if (m8520g || m8497O == C5145l.f20694a) {
                            m8497O = new C9794X(list, c9181u7, 4);
                            c5155q.m8525i0(m8497O);
                        }
                        c5155q.m8536q(false);
                        AbstractC12295c.m19527d(null, null, m10190a, false, m577h, null, null, false, (InterfaceC5042c) m8497O, c5155q, 24960, 235);
                        c5155q.m8536q(false);
                    }
                }
                break;
            case 1:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0183B) obj, "$this$SectionPanel");
                if ((intValue2 & 17) == 16 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    boolean z9 = this.f43132n;
                    List list3 = (List) this.f43134p;
                    if (z9) {
                        c5155q2.m8506Y(-772601097);
                        AbstractC9802X7.m16005r((C9181U7) this.f43133o, AbstractC1147p.m2326l1(list3, this.f43135q * 3), this.f43135q, false, c5155q2, 0, 8);
                        c5155q2.m8536q(false);
                    } else {
                        c5155q2.m8506Y(-772598204);
                        C0253r0 m10190a2 = AbstractC6075a.m10190a(2, 14);
                        C0230g m577h2 = AbstractC0240l.m577h(12);
                        c5155q2.m8506Y(-1633490746);
                        boolean m8524i2 = c5155q2.m8524i(list3);
                        C9181U7 c9181u72 = (C9181U7) this.f43133o;
                        boolean m8520g2 = m8524i2 | c5155q2.m8520g(c9181u72);
                        Object m8497O2 = c5155q2.m8497O();
                        if (m8520g2 || m8497O2 == C5145l.f20694a) {
                            m8497O2 = new C9794X(list3, c9181u72, 6);
                            c5155q2.m8525i0(m8497O2);
                        }
                        c5155q2.m8536q(false);
                        AbstractC12295c.m19527d(null, null, m10190a2, false, m577h2, null, null, false, (InterfaceC5042c) m8497O2, c5155q2, 24960, 235);
                        c5155q2.m8536q(false);
                    }
                }
                break;
            default:
                C5155q c5155q3 = (C5155q) obj2;
                int intValue3 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue3 & 17) == 16 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    final int i8 = this.f43135q;
                    int i9 = i8 + 1;
                    C3934p1 c3934p1 = (C3934p1) this.f43133o;
                    String str = c3934p1.f14393a;
                    int size = c3934p1.f14394b.size();
                    c5155q3.m8506Y(-1746271574);
                    final InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) this.f43134p;
                    boolean m8520g3 = c5155q3.m8520g(interfaceC5122Z);
                    final boolean z10 = this.f43132n;
                    boolean m8522h = m8520g3 | c5155q3.m8522h(z10) | c5155q3.m8516e(i8);
                    Object m8497O3 = c5155q3.m8497O();
                    if (m8522h || m8497O3 == C5145l.f20694a) {
                        m8497O3 = new InterfaceC5040a() { // from class: i5.h2
                            @Override // p186V6.InterfaceC5040a
                            /* renamed from: a */
                            public final Object mo15a() {
                                interfaceC5122Z.setValue(Integer.valueOf(z10 ? -1 : i8));
                                return C0900B.f3255a;
                            }
                        };
                        c5155q3.m8525i0(m8497O3);
                    }
                    c5155q3.m8536q(false);
                    AbstractC6463r.m11196p(i9, str, size, this.f43132n, (InterfaceC5040a) m8497O3, null, c5155q3, 0);
                }
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C10049y7(boolean z8, C9181U7 c9181u7, List list, int i8, int i9) {
        this.f43131m = i9;
        this.f43132n = z8;
        this.f43133o = c9181u7;
        this.f43134p = list;
        this.f43135q = i8;
    }
}
