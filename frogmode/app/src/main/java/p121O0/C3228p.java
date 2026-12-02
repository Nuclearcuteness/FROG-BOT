package p121O0;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p004A3.C0109A;
import p026D.C0505m;
import p044F0.AbstractC1022e0;
import p050F6.AbstractC1147p;
import p050F6.C1157z;
import p062H0.AbstractC1382g;
import p062H0.AbstractC1383g0;
import p062H0.C1351G;
import p062H0.InterfaceC1396n;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p206Y.C5707d;
import p213Y6.AbstractC5779a;
import p295i0.AbstractC7737p;
import p350o0.C10334d;

/* renamed from: O0.p */
/* loaded from: classes.dex */
public final class C3228p {

    /* renamed from: a */
    public final AbstractC7737p f11628a;

    /* renamed from: b */
    public final boolean f11629b;

    /* renamed from: c */
    public final C1351G f11630c;

    /* renamed from: d */
    public final C3223k f11631d;

    /* renamed from: e */
    public boolean f11632e;

    /* renamed from: f */
    public C3228p f11633f;

    /* renamed from: g */
    public final int f11634g;

    public C3228p(AbstractC7737p abstractC7737p, boolean z8, C1351G c1351g, C3223k c3223k) {
        this.f11628a = abstractC7737p;
        this.f11629b = z8;
        this.f11630c = c1351g;
        this.f11631d = c3223k;
        this.f11634g = c1351g.f4665n;
    }

    /* renamed from: h */
    public static /* synthetic */ List m5614h(C3228p c3228p, int i8) {
        return c3228p.m5621g((i8 & 1) != 0 ? !c3228p.f11629b : false, (i8 & 2) == 0);
    }

    /* renamed from: a */
    public final C3228p m5615a(C3220h c3220h, InterfaceC5042c interfaceC5042c) {
        C3223k c3223k = new C3223k();
        c3223k.f11623n = false;
        c3223k.f11624o = false;
        interfaceC5042c.mo350c(c3223k);
        C3228p c3228p = new C3228p(new C3226n(interfaceC5042c), false, new C1351G(this.f11634g + (c3220h != null ? 1000000000 : 2000000000), true), c3223k);
        c3228p.f11632e = true;
        c3228p.f11633f = this;
        return c3228p;
    }

    /* renamed from: b */
    public final void m5616b(C1351G c1351g, ArrayList arrayList) {
        C5707d m2881u = c1351g.m2881u();
        int i8 = m2881u.f22632o;
        if (i8 > 0) {
            Object[] objArr = m2881u.f22630m;
            int i9 = 0;
            do {
                C1351G c1351g2 = (C1351G) objArr[i9];
                if (c1351g2.m2845E() && !c1351g2.f4661T) {
                    if (c1351g2.f4651J.m2986f(8)) {
                        arrayList.add(AbstractC5779a.m9587e(c1351g2, this.f11629b));
                    } else {
                        m5616b(c1351g2, arrayList);
                    }
                }
                i9++;
            } while (i9 < i8);
        }
    }

    /* renamed from: c */
    public final AbstractC1383g0 m5617c() {
        if (this.f11632e) {
            C3228p m5623j = m5623j();
            if (m5623j != null) {
                return m5623j.m5617c();
            }
            return null;
        }
        InterfaceC1396n m9605y = AbstractC5779a.m9605y(this.f11630c);
        if (m9605y == null) {
            m9605y = this.f11628a;
        }
        return AbstractC1382g.m3014o(m9605y, 8);
    }

    /* renamed from: d */
    public final void m5618d(ArrayList arrayList) {
        List m5628o = m5628o(false);
        int size = m5628o.size();
        for (int i8 = 0; i8 < size; i8++) {
            C3228p c3228p = (C3228p) m5628o.get(i8);
            if (c3228p.m5625l()) {
                arrayList.add(c3228p);
            } else if (!c3228p.f11631d.f11624o) {
                c3228p.m5618d(arrayList);
            }
        }
    }

    /* renamed from: e */
    public final C10334d m5619e() {
        AbstractC1383g0 m5617c = m5617c();
        if (m5617c != null) {
            if (!m5617c.mo2825K0().f31637y) {
                m5617c = null;
            }
            if (m5617c != null) {
                return AbstractC1022e0.m2128f(m5617c).mo2082A(m5617c, true);
            }
        }
        return C10334d.f44134e;
    }

    /* renamed from: f */
    public final C10334d m5620f() {
        AbstractC1383g0 m5617c = m5617c();
        if (m5617c != null) {
            if (!m5617c.mo2825K0().f31637y) {
                m5617c = null;
            }
            if (m5617c != null) {
                return AbstractC1022e0.m2127e(m5617c);
            }
        }
        return C10334d.f44134e;
    }

    /* renamed from: g */
    public final List m5621g(boolean z8, boolean z9) {
        if (!z8 && this.f11631d.f11624o) {
            return C1157z.f3959m;
        }
        if (!m5625l()) {
            return m5628o(z9);
        }
        ArrayList arrayList = new ArrayList();
        m5618d(arrayList);
        return arrayList;
    }

    /* renamed from: i */
    public final C3223k m5622i() {
        boolean m5625l = m5625l();
        C3223k c3223k = this.f11631d;
        if (!m5625l) {
            return c3223k;
        }
        C3223k c3223k2 = new C3223k();
        c3223k2.f11623n = c3223k.f11623n;
        c3223k2.f11624o = c3223k.f11624o;
        c3223k2.f11622m.putAll(c3223k.f11622m);
        m5627n(c3223k2);
        return c3223k2;
    }

    /* renamed from: j */
    public final C3228p m5623j() {
        C1351G c1351g;
        C3228p c3228p = this.f11633f;
        if (c3228p != null) {
            return c3228p;
        }
        C1351G c1351g2 = this.f11630c;
        boolean z8 = this.f11629b;
        if (z8) {
            C3227o c3227o = C3227o.f11627n;
            c1351g = c1351g2.m2879s();
            while (c1351g != null) {
                if (((Boolean) c3227o.mo350c(c1351g)).booleanValue()) {
                    break;
                }
                c1351g = c1351g.m2879s();
            }
        }
        c1351g = null;
        if (c1351g == null) {
            C1351G m2879s = c1351g2.m2879s();
            while (true) {
                if (m2879s == null) {
                    c1351g = null;
                    break;
                }
                if (m2879s.f4651J.m2986f(8)) {
                    c1351g = m2879s;
                    break;
                }
                m2879s = m2879s.m2879s();
            }
        }
        if (c1351g == null) {
            return null;
        }
        return AbstractC5779a.m9587e(c1351g, z8);
    }

    /* renamed from: k */
    public final C3223k m5624k() {
        return this.f11631d;
    }

    /* renamed from: l */
    public final boolean m5625l() {
        return this.f11629b && this.f11631d.f11623n;
    }

    /* renamed from: m */
    public final boolean m5626m() {
        if (this.f11632e || !m5614h(this, 4).isEmpty()) {
            return false;
        }
        C1351G m2879s = this.f11630c.m2879s();
        while (true) {
            if (m2879s == null) {
                m2879s = null;
                break;
            }
            C3223k m2875o = m2879s.m2875o();
            if (m2875o != null && m2875o.f11623n) {
                break;
            }
            m2879s = m2879s.m2879s();
        }
        return m2879s == null;
    }

    /* renamed from: n */
    public final void m5627n(C3223k c3223k) {
        if (this.f11631d.f11624o) {
            return;
        }
        List m5628o = m5628o(false);
        int size = m5628o.size();
        for (int i8 = 0; i8 < size; i8++) {
            C3228p c3228p = (C3228p) m5628o.get(i8);
            if (!c3228p.m5625l()) {
                for (Map.Entry entry : c3228p.f11631d.f11622m.entrySet()) {
                    C3235w c3235w = (C3235w) entry.getKey();
                    Object value = entry.getValue();
                    LinkedHashMap linkedHashMap = c3223k.f11622m;
                    Object obj = linkedHashMap.get(c3235w);
                    AbstractC5444k.m9026f(c3235w, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsPropertyKey<kotlin.Any?>");
                    Object mo3i = c3235w.f11686b.mo3i(obj, value);
                    if (mo3i != null) {
                        linkedHashMap.put(c3235w, mo3i);
                    }
                }
                c3228p.m5627n(c3223k);
            }
        }
    }

    /* renamed from: o */
    public final List m5628o(boolean z8) {
        if (this.f11632e) {
            return C1157z.f3959m;
        }
        ArrayList arrayList = new ArrayList();
        m5616b(this.f11630c, arrayList);
        if (z8) {
            C3235w c3235w = C3231s.f11674s;
            C3223k c3223k = this.f11631d;
            LinkedHashMap linkedHashMap = c3223k.f11622m;
            Object obj = linkedHashMap.get(c3235w);
            if (obj == null) {
                obj = null;
            }
            C3220h c3220h = (C3220h) obj;
            if (c3220h != null && c3223k.f11623n && !arrayList.isEmpty()) {
                arrayList.add(m5615a(c3220h, new C0109A(14, c3220h)));
            }
            C3235w c3235w2 = C3231s.f11656a;
            if (linkedHashMap.containsKey(c3235w2) && !arrayList.isEmpty() && c3223k.f11623n) {
                Object obj2 = linkedHashMap.get(c3235w2);
                if (obj2 == null) {
                    obj2 = null;
                }
                List list = (List) obj2;
                String str = list != null ? (String) AbstractC1147p.m2301M0(list) : null;
                if (str != null) {
                    arrayList.add(0, m5615a(null, new C0505m(str, 1)));
                }
            }
        }
        return arrayList;
    }
}
