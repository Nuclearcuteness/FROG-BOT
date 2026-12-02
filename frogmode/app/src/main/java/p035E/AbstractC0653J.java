package p035E;

import androidx.compose.foundation.lazy.layout.C6081b;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import p001A0.C0020b;
import p004A3.C0109A;
import p004A3.C0149w;
import p004A3.C0151y;
import p008B.C0206N;
import p009B0.C0292i;
import p041E6.C0900B;
import p044F0.AbstractC1005S;
import p050F6.C1157z;
import p129P.AbstractC3489c;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5148m0;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5130d0;
import p188W.C5136g0;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p206Y.C5707d;
import p241b7.C6434f;
import p244c1.EnumC6458m;
import p247c4.C6505n;
import p249c7.InterfaceC6564c;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p268f0.AbstractC7071m;
import p268f0.AbstractC7073o;
import p268f0.InterfaceC7061c;
import p268f0.InterfaceC7069k;
import p277g0.AbstractC7354g;
import p277g0.AbstractC7366s;
import p295i0.InterfaceC7738q;
import p432y.EnumC11999d0;

/* renamed from: E.J */
/* loaded from: classes.dex */
public abstract class AbstractC0653J {

    /* renamed from: a */
    public static final C0647D[] f2322a = new C0647D[0];

    /* renamed from: d */
    public static final void m1517d(InterfaceC6564c interfaceC6564c, InterfaceC7738q interfaceC7738q, C0676d0 c0676d0, InterfaceC5044e interfaceC5044e, C5155q c5155q, int i8) {
        c5155q.m8509a0(2002163445);
        if ((((c5155q.m8524i(interfaceC6564c) ? 4 : 2) | i8 | (c5155q.m8520g(interfaceC7738q) ? 32 : 16) | (c5155q.m8520g(c0676d0) ? 256 : 128) | (c5155q.m8524i(interfaceC5044e) ? 2048 : 1024)) & 1171) == 1170 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            m1519f(AbstractC6929b.m12224b(-1488997347, new C6081b(c0676d0, interfaceC7738q, interfaceC5044e, AbstractC5157r.m8571Z(interfaceC6564c, c5155q)), c5155q), c5155q, 6);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C0662T(interfaceC6564c, interfaceC7738q, c0676d0, interfaceC5044e, i8);
        }
    }

    /* renamed from: e */
    public static final void m1518e(Object obj, int i8, C0670a0 c0670a0, C6928a c6928a, C5155q c5155q, int i9) {
        int i10;
        c5155q.m8509a0(-2079116560);
        if ((i9 & 6) == 0) {
            i10 = (c5155q.m8524i(obj) ? 4 : 2) | i9;
        } else {
            i10 = i9;
        }
        if ((i9 & 48) == 0) {
            i10 |= c5155q.m8516e(i8) ? 32 : 16;
        }
        if ((i9 & 384) == 0) {
            i10 |= c5155q.m8524i(c0670a0) ? 256 : 128;
        }
        if ((i9 & 3072) == 0) {
            i10 |= c5155q.m8524i(c6928a) ? 2048 : 1024;
        }
        if ((i10 & 1171) == 1170 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            boolean m8520g = c5155q.m8520g(obj) | c5155q.m8520g(c0670a0);
            Object m8497O = c5155q.m8497O();
            Object obj2 = C5145l.f20694a;
            if (m8520g || m8497O == obj2) {
                m8497O = new C0667Y(obj, c0670a0);
                c5155q.m8525i0(m8497O);
            }
            C0667Y c0667y = (C0667Y) m8497O;
            C5130d0 c5130d0 = c0667y.f2360c;
            C5136g0 c5136g0 = c0667y.f2362e;
            C5136g0 c5136g02 = c0667y.f2363f;
            c5130d0.m8390g(i8);
            AbstractC5148m0 abstractC5148m0 = AbstractC1005S.f3636a;
            C0667Y c0667y2 = (C0667Y) c5155q.m8530l(abstractC5148m0);
            AbstractC7354g m12742c = AbstractC7366s.m12742c();
            InterfaceC5042c mo12681f = m12742c != null ? m12742c.mo12681f() : null;
            AbstractC7354g m12743d = AbstractC7366s.m12743d(m12742c);
            try {
                if (c0667y2 != ((C0667Y) c5136g02.getValue())) {
                    c5136g02.setValue(c0667y2);
                    if (c0667y.f2361d.m8389f() > 0) {
                        C0667Y c0667y3 = (C0667Y) c5136g0.getValue();
                        if (c0667y3 != null) {
                            c0667y3.m1538b();
                        }
                        if (c0667y2 != null) {
                            c0667y2.m1537a();
                        } else {
                            c0667y2 = null;
                        }
                        c5136g0.setValue(c0667y2);
                    }
                }
                AbstractC7366s.m12746g(m12742c, m12743d, mo12681f);
                boolean m8520g2 = c5155q.m8520g(c0667y);
                Object m8497O2 = c5155q.m8497O();
                if (m8520g2 || m8497O2 == obj2) {
                    m8497O2 = new C0109A(4, c0667y);
                    c5155q.m8525i0(m8497O2);
                }
                AbstractC5157r.m8576c(c0667y, (InterfaceC5042c) m8497O2, c5155q);
                AbstractC5157r.m8572a(abstractC5148m0.mo8381a(c0667y), c6928a, c5155q, ((i10 >> 6) & 112) | 8);
            } catch (Throwable th) {
                AbstractC7366s.m12746g(m12742c, m12743d, mo12681f);
                throw th;
            }
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C0668Z(obj, i8, c0670a0, c6928a, i9);
        }
    }

    /* renamed from: f */
    public static final void m1519f(C6928a c6928a, C5155q c5155q, int i8) {
        C5155q c5155q2;
        c5155q.m8509a0(674185128);
        if ((i8 & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
            c5155q2 = c5155q;
        } else {
            AbstractC5148m0 abstractC5148m0 = AbstractC7071m.f28433a;
            InterfaceC7069k interfaceC7069k = (InterfaceC7069k) c5155q.m8530l(abstractC5148m0);
            Object[] objArr = {interfaceC7069k};
            C0692l0 c0692l0 = C0692l0.f2443n;
            C0690k0 c0690k0 = new C0690k0(interfaceC7069k, 1);
            C6505n c6505n = AbstractC7073o.f28434a;
            C6505n c6505n2 = new C6505n(c0692l0, c0690k0);
            boolean m8524i = c5155q.m8524i(interfaceC7069k);
            Object m8497O = c5155q.m8497O();
            if (m8524i || m8497O == C5145l.f20694a) {
                m8497O = new C0020b(4, interfaceC7069k);
                c5155q.m8525i0(m8497O);
            }
            InterfaceC5040a interfaceC5040a = (InterfaceC5040a) m8497O;
            c5155q2 = c5155q;
            Object obj = (C0696n0) AbstractC3489c.m6472m0(objArr, c6505n2, interfaceC5040a, c5155q2, 0, 4);
            AbstractC5157r.m8572a(abstractC5148m0.mo8381a(obj), AbstractC6929b.m12224b(1863926504, new C0149w(obj, 6, c6928a), c5155q2), c5155q2, 56);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C0206N(c6928a, i8, 1);
        }
    }

    /* renamed from: g */
    public static final void m1520g(InterfaceC0658O interfaceC0658O, Object obj, int i8, Object obj2, C5155q c5155q, int i9) {
        int i10;
        c5155q.m8509a0(1439843069);
        if ((i9 & 6) == 0) {
            i10 = (c5155q.m8520g(interfaceC0658O) ? 4 : 2) | i9;
        } else {
            i10 = i9;
        }
        if ((i9 & 48) == 0) {
            i10 |= c5155q.m8520g(obj) ? 32 : 16;
        }
        if ((i9 & 384) == 0) {
            i10 |= c5155q.m8516e(i8) ? 256 : 128;
        }
        if ((i9 & 3072) == 0) {
            i10 |= c5155q.m8520g(obj2) ? 2048 : 1024;
        }
        if ((i10 & 1171) == 1170 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            ((InterfaceC7061c) obj).mo1554b(obj2, AbstractC6929b.m12224b(980966366, new C0151y(i8, interfaceC0658O, obj2), c5155q), c5155q, 48);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C0657N(interfaceC0658O, obj, i8, obj2, i9);
        }
    }

    /* renamed from: h */
    public static final int m1521h(int i8, C5707d c5707d) {
        int i9 = c5707d.f22632o - 1;
        int i10 = 0;
        while (i10 < i9) {
            int i11 = ((i9 - i10) / 2) + i10;
            Object[] objArr = c5707d.f22630m;
            int i12 = ((C0683h) objArr[i11]).f2395a;
            if (i12 != i8) {
                if (i12 < i8) {
                    i10 = i11 + 1;
                    if (i8 < ((C0683h) objArr[i10]).f2395a) {
                    }
                } else {
                    i9 = i11 - 1;
                }
            }
            return i11;
        }
        return i10;
    }

    /* renamed from: i */
    public static final List m1522i(InterfaceC0658O interfaceC0658O, C0670a0 c0670a0, C0292i c0292i) {
        C6434f c6434f;
        if (!c0292i.f952a.m9512l() && c0670a0.f2370m.isEmpty()) {
            return C1157z.f3959m;
        }
        ArrayList arrayList = new ArrayList();
        C5707d c5707d = c0292i.f952a;
        if (!c5707d.m9512l()) {
            c6434f = C6434f.f25942p;
        } else {
            if (c5707d.m9511k()) {
                throw new NoSuchElementException("MutableVector is empty.");
            }
            Object[] objArr = c5707d.f22630m;
            int i8 = ((C0699p) objArr[0]).f2460a;
            int i9 = c5707d.f22632o;
            if (i9 > 0) {
                int i10 = 0;
                do {
                    int i11 = ((C0699p) objArr[i10]).f2460a;
                    if (i11 < i8) {
                        i8 = i11;
                    }
                    i10++;
                } while (i10 < i9);
            }
            if (i8 < 0) {
                throw new IllegalArgumentException("negative minIndex");
            }
            if (c5707d.m9511k()) {
                throw new NoSuchElementException("MutableVector is empty.");
            }
            Object[] objArr2 = c5707d.f22630m;
            int i12 = ((C0699p) objArr2[0]).f2461b;
            int i13 = c5707d.f22632o;
            if (i13 > 0) {
                int i14 = 0;
                do {
                    int i15 = ((C0699p) objArr2[i14]).f2461b;
                    if (i15 > i12) {
                        i12 = i15;
                    }
                    i14++;
                } while (i14 < i13);
            }
            c6434f = new C6434f(i8, Math.min(i12, interfaceC0658O.mo990a() - 1), 1);
        }
        int size = c0670a0.f2370m.size();
        for (int i16 = 0; i16 < size; i16++) {
            C0667Y c0667y = (C0667Y) c0670a0.get(i16);
            int m1524k = m1524k(c0667y.f2360c.m8389f(), interfaceC0658O, c0667y.f2358a);
            int i17 = c6434f.f25935m;
            if ((m1524k > c6434f.f25936n || i17 > m1524k) && m1524k >= 0 && m1524k < interfaceC0658O.mo990a()) {
                arrayList.add(Integer.valueOf(m1524k));
            }
        }
        int i18 = c6434f.f25935m;
        int i19 = c6434f.f25936n;
        if (i18 <= i19) {
            while (true) {
                arrayList.add(Integer.valueOf(i18));
                if (i18 == i19) {
                    break;
                }
                i18++;
            }
        }
        return arrayList;
    }

    /* renamed from: j */
    public static InterfaceC5122Z m1523j() {
        return AbstractC5157r.m8564S(C0900B.f3255a, C5112U.f20648o);
    }

    /* renamed from: k */
    public static final int m1524k(int i8, InterfaceC0658O interfaceC0658O, Object obj) {
        int mo991b;
        return (obj == null || interfaceC0658O.mo990a() == 0 || (i8 < interfaceC0658O.mo990a() && obj.equals(interfaceC0658O.mo992c(i8))) || (mo991b = interfaceC0658O.mo991b(obj)) == -1) ? i8 : mo991b;
    }

    /* renamed from: o */
    public static final void m1525o(InterfaceC5122Z interfaceC5122Z) {
        interfaceC5122Z.setValue(C0900B.f3255a);
    }

    /* renamed from: p */
    public static final InterfaceC7738q m1526p(InterfaceC7738q interfaceC7738q, InterfaceC0707t interfaceC0707t, C0292i c0292i, boolean z8, EnumC6458m enumC6458m, EnumC11999d0 enumC11999d0, boolean z9, C5155q c5155q, int i8) {
        if (!z9) {
            c5155q.m8506Y(-1890658823);
            c5155q.m8536q(false);
            return interfaceC7738q;
        }
        c5155q.m8506Y(-1890632411);
        boolean z10 = true;
        boolean z11 = ((((i8 & 112) ^ 48) > 32 && c5155q.m8520g(interfaceC0707t)) || (i8 & 48) == 32) | ((((i8 & 896) ^ 384) > 256 && c5155q.m8520g(c0292i)) || (i8 & 384) == 256) | ((((i8 & 7168) ^ 3072) > 2048 && c5155q.m8522h(z8)) || (i8 & 3072) == 2048) | ((((57344 & i8) ^ 24576) > 16384 && c5155q.m8520g(enumC6458m)) || (i8 & 24576) == 16384);
        if ((((458752 & i8) ^ 196608) <= 131072 || !c5155q.m8520g(enumC11999d0)) && (i8 & 196608) != 131072) {
            z10 = false;
        }
        boolean z12 = z11 | z10;
        Object m8497O = c5155q.m8497O();
        if (z12 || m8497O == C5145l.f20694a) {
            C0705s c0705s = new C0705s(interfaceC0707t, c0292i, z8, enumC6458m, enumC11999d0);
            c5155q.m8525i0(c0705s);
            m8497O = c0705s;
        }
        InterfaceC7738q mo483j = interfaceC7738q.mo483j((C0705s) m8497O);
        c5155q.m8536q(false);
        return mo483j;
    }

    /* renamed from: l */
    public Object m1527l(int i8) {
        C0683h m1561e = mo989m().m1561e(i8);
        return m1561e.f2397c.getType().mo350c(Integer.valueOf(i8 - m1561e.f2395a));
    }

    /* renamed from: m */
    public abstract C0698o0 mo989m();

    /* renamed from: n */
    public Object m1528n(int i8) {
        Object mo350c;
        C0683h m1561e = mo989m().m1561e(i8);
        int i9 = i8 - m1561e.f2395a;
        InterfaceC5042c key = m1561e.f2397c.getKey();
        return (key == null || (mo350c = key.mo350c(Integer.valueOf(i9))) == null) ? new C0679f(i8) : mo350c;
    }
}
