package p300i5;

import com.anilili.data.model.EpisodeItem;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p008B.AbstractC0203L;
import p008B.AbstractC0240l;
import p008B.AbstractC0261v0;
import p008B.C0230g;
import p008B.C0265x0;
import p008B.C0269z0;
import p017C.C0404d;
import p039E4.C0799B;
import p041E6.C0900B;
import p041E6.C0911j;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p129P.AbstractC3488b;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5046g;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p241b7.AbstractC6437i;
import p244c1.AbstractC6463r;
import p273f5.C7267i0;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p320k5.C9181U7;
import p320k5.C9243b5;
import p329l5.C9965p4;
import p342n0.C10257p;
import p349o.AbstractC10303E;

/* renamed from: i5.l2 */
/* loaded from: classes3.dex */
public final class C8153l2 extends AbstractC5445l implements InterfaceC5046g {

    /* renamed from: n */
    public final /* synthetic */ int f34749n = 0;

    /* renamed from: o */
    public final /* synthetic */ int f34750o;

    /* renamed from: p */
    public final /* synthetic */ List f34751p;

    /* renamed from: q */
    public final /* synthetic */ Object f34752q;

    /* renamed from: r */
    public final /* synthetic */ Object f34753r;

    /* renamed from: s */
    public final /* synthetic */ Object f34754s;

    /* renamed from: t */
    public final /* synthetic */ Object f34755t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8153l2(ArrayList arrayList, Map map, int i8, C0799B c0799b, C10257p c10257p, C7267i0 c7267i0) {
        super(4);
        this.f34751p = arrayList;
        this.f34752q = map;
        this.f34750o = i8;
        this.f34753r = c0799b;
        this.f34754s = c10257p;
        this.f34755t = c7267i0;
    }

    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    public final Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
        C10257p c10257p;
        switch (this.f34749n) {
            case 0:
                C0404d c0404d = (C0404d) obj;
                int intValue = ((Number) obj2).intValue();
                C5155q c5155q = (C5155q) obj3;
                int intValue2 = ((Number) obj4).intValue();
                int i8 = (intValue2 & 6) == 0 ? (c5155q.m8520g(c0404d) ? 4 : 2) | intValue2 : intValue2;
                if ((intValue2 & 48) == 0) {
                    i8 |= c5155q.m8516e(intValue) ? 32 : 16;
                }
                if ((i8 & 147) == 146 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    List<EpisodeItem> list = (List) ((ArrayList) this.f34751p).get(intValue);
                    c5155q.m8506Y(-840877703);
                    C0230g m577h = AbstractC0240l.m577h(8);
                    C7735n c7735n = C7735n.f31624m;
                    C0265x0 m589b = AbstractC0261v0.m589b(m577h, C7723b.f31608v, c5155q, 6);
                    int i9 = c5155q.f20740P;
                    InterfaceC5142j0 m8533n = c5155q.m8533n();
                    InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, c7735n);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j = C1390k.f4891b;
                    c5155q.m8513c0();
                    if (c5155q.f20739O) {
                        c5155q.m8532m(c1388j);
                    } else {
                        c5155q.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m589b);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
                    C1386i c1386i = C1390k.f4896g;
                    if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i9))) {
                        AbstractC10303E.m16437A(i9, c5155q, i9, c1386i);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
                    C0269z0 c0269z0 = C0269z0.f889a;
                    c5155q.m8506Y(-1064825351);
                    for (EpisodeItem episodeItem : list) {
                        Integer num = (Integer) ((Map) this.f34752q).get(episodeItem.getPipeId());
                        boolean z8 = num != null && num.intValue() == this.f34750o;
                        float m6360A = AbstractC3488b.m6360A((C0799B) this.f34753r, episodeItem.getNumber());
                        c5155q.m8506Y(-1064812080);
                        C5112U c5112u = C5145l.f20694a;
                        if (z8) {
                            c10257p = (C10257p) this.f34754s;
                        } else {
                            c5155q.m8506Y(1849434622);
                            Object m8497O = c5155q.m8497O();
                            if (m8497O == c5112u) {
                                m8497O = AbstractC0203L.m520u(c5155q);
                            }
                            c10257p = (C10257p) m8497O;
                            c5155q.m8536q(false);
                        }
                        c5155q.m8536q(false);
                        c5155q.m8506Y(-1633490746);
                        C7267i0 c7267i0 = (C7267i0) this.f34755t;
                        boolean m8520g = c5155q.m8520g(c7267i0) | c5155q.m8520g(episodeItem);
                        Object m8497O2 = c5155q.m8497O();
                        if (m8520g || m8497O2 == c5112u) {
                            m8497O2 = new C8173n2(c7267i0, episodeItem, 0);
                            c5155q.m8525i0(m8497O2);
                        }
                        c5155q.m8536q(false);
                        AbstractC6463r.m11189i(episodeItem, z8, m6360A, c10257p, (InterfaceC5040a) m8497O2, c0269z0.mo536a(c7735n, 1.0f, true), c5155q, 0);
                    }
                    c5155q.m8536q(false);
                    c5155q.m8506Y(-1064801552);
                    int size = 5 - list.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        AbstractC4759u.m7893n(c5155q, c0269z0.mo536a(c7735n, 1.0f, true));
                    }
                    AbstractC5147m.m8422A(c5155q, false, true, false);
                }
                break;
            default:
                C0404d c0404d2 = (C0404d) obj;
                int intValue3 = ((Number) obj2).intValue();
                C5155q c5155q2 = (C5155q) obj3;
                int intValue4 = ((Number) obj4).intValue();
                int i11 = (intValue4 & 6) == 0 ? (c5155q2.m8520g(c0404d2) ? 4 : 2) | intValue4 : intValue4;
                if ((intValue4 & 48) == 0) {
                    i11 |= c5155q2.m8516e(intValue3) ? 32 : 16;
                }
                if ((i11 & 147) == 146 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    C9243b5 c9243b5 = (C9243b5) this.f34751p.get(intValue3);
                    c5155q2.m8506Y(-541123935);
                    int i12 = c9243b5.f38964a;
                    C0911j c0911j = (C0911j) this.f34752q;
                    boolean z9 = i12 == ((Number) c0911j.f3269n).intValue();
                    boolean m11035k = AbstractC6437i.m11035k((InterfaceC5122Z) this.f34755t);
                    c5155q2.m8506Y(-1224400529);
                    boolean m8520g2 = c5155q2.m8520g(c0911j);
                    InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) this.f34753r;
                    boolean m8520g3 = m8520g2 | c5155q2.m8520g(interfaceC5122Z) | c5155q2.m8520g((C9181U7) this.f34754s) | c5155q2.m8516e(this.f34750o) | c5155q2.m8520g(c9243b5);
                    Object m8497O3 = c5155q2.m8497O();
                    if (m8520g3 || m8497O3 == C5145l.f20694a) {
                        C9965p4 c9965p4 = new C9965p4(c9243b5, c0911j, (C9181U7) this.f34754s, this.f34750o, interfaceC5122Z);
                        c5155q2.m8525i0(c9965p4);
                        m8497O3 = c9965p4;
                    }
                    c5155q2.m8536q(false);
                    AbstractC6437i.m11040p(c9243b5, z9, m11035k, (InterfaceC5040a) m8497O3, c5155q2, 0);
                    c5155q2.m8536q(false);
                }
                break;
        }
        return C0900B.f3255a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8153l2(List list, C0911j c0911j, InterfaceC5122Z interfaceC5122Z, C9181U7 c9181u7, int i8, InterfaceC5122Z interfaceC5122Z2) {
        super(4);
        this.f34751p = list;
        this.f34752q = c0911j;
        this.f34753r = interfaceC5122Z;
        this.f34754s = c9181u7;
        this.f34750o = i8;
        this.f34755t = interfaceC5122Z2;
    }
}
