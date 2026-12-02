package p329l5;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p050F6.AbstractC1149r;
import p159S4.AbstractC4069E1;
import p186V6.InterfaceC5042c;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p273f5.C7267i0;
import p295i0.InterfaceC7738q;
import p316k1.AbstractC8970b;
import p320k5.EnumC9062H4;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p350o0.C10334d;
import p359p0.AbstractC10513V;
import p359p0.C10535k;
import p359p0.C10550z;
import p359p0.InterfaceC10511T;
import p408v0.AbstractC11419I;
import p408v0.C11421K;
import p408v0.C11428g;

/* renamed from: l5.j3 */
/* loaded from: classes3.dex */
public abstract class AbstractC9910j3 {

    /* renamed from: a */
    public static final C10550z f42275a = new C10550z(new float[]{0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.9f, 0.1f, 0.0f, 0.0f, 0.0f, 0.0f, 0.78f, 0.22000003f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});

    /* renamed from: b */
    public static final C10550z f42276b = new C10550z(new float[]{1.12f, 0.0f, -0.12f, 0.0f, 0.0f, -0.43f, 1.0f, 0.43f, 0.0f, 0.0f, -0.24f, 0.0f, 1.24f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});

    /* renamed from: a */
    public static final void m16016a(EnumC9062H4 enumC9062H4, C11428g c11428g, InterfaceC7738q interfaceC7738q, C5155q c5155q, int i8) {
        AbstractC5444k.m9028h(enumC9062H4, "mode");
        c5155q.m8509a0(-301986770);
        int i9 = (c5155q.m8516e(enumC9062H4.ordinal()) ? 4 : 2) | i8 | (c5155q.m8520g(c11428g) ? 32 : 16) | (c5155q.m8520g(interfaceC7738q) ? 256 : 128);
        if ((i9 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            c5155q.m8506Y(5004770);
            boolean z8 = (i9 & 112) == 32;
            Object m8497O = c5155q.m8497O();
            Object obj = C5145l.f20694a;
            Object obj2 = m8497O;
            if (z8 || m8497O == obj) {
                ArrayList arrayList = new ArrayList();
                Iterator it = c11428g.f48537f.f48459v.iterator();
                while (it.hasNext()) {
                    AbstractC11419I abstractC11419I = (AbstractC11419I) it.next();
                    if (abstractC11419I instanceof C11421K) {
                        arrayList.add(abstractC11419I);
                    }
                }
                ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(arrayList, 10));
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj3 = arrayList.get(i10);
                    i10++;
                    C11421K c11421k = (C11421K) obj3;
                    Object obj4 = c11421k.f48469n;
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.addAll((Collection) obj4);
                    C10535k m16037E0 = AbstractC10102f.m16037E0(arrayList3, AbstractC10513V.m16899i());
                    m16037E0.m17049g(c11421k.f48470o);
                    arrayList2.add(m16037E0);
                }
                c5155q.m8525i0(arrayList2);
                obj2 = arrayList2;
            }
            List list = (List) obj2;
            boolean m7239y = AbstractC4069E1.m7239y(c5155q, false, 5004770, list);
            Object m8497O2 = c5155q.m8497O();
            if (m7239y || m8497O2 == obj) {
                C10535k m16899i = AbstractC10513V.m16899i();
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    AbstractC10303E.m16448b(m16899i, (InterfaceC10511T) it2.next());
                }
                m8497O2 = m16899i.m17044b();
                c5155q.m8525i0(m8497O2);
            }
            Object obj5 = (C10334d) m8497O2;
            c5155q.m8536q(false);
            c5155q.m8506Y(-1746271574);
            boolean m8520g = c5155q.m8520g(obj5) | ((i9 & 14) == 4) | c5155q.m8524i(list);
            Object m8497O3 = c5155q.m8497O();
            if (m8520g || m8497O3 == obj) {
                m8497O3 = new C7267i0(enumC9062H4, obj5, list, 22);
                c5155q.m8525i0(m8497O3);
            }
            c5155q.m8536q(false);
            AbstractC8970b.m15016a((i9 >> 6) & 14, (InterfaceC5042c) m8497O3, c5155q, interfaceC7738q);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C9963p2(enumC9062H4, c11428g, interfaceC7738q, i8);
        }
    }

    /* renamed from: b */
    public static final C10550z m16017b(EnumC9062H4 enumC9062H4) {
        AbstractC5444k.m9028h(enumC9062H4, "<this>");
        int ordinal = enumC9062H4.ordinal();
        if (ordinal == 6) {
            return f42275a;
        }
        if (ordinal != 7) {
            return null;
        }
        return f42276b;
    }
}
