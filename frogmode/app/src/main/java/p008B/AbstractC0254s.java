package p008B;

import java.util.HashMap;
import p044F0.AbstractC1006T;
import p044F0.AbstractC1007U;
import p044F0.InterfaceC0996I;
import p044F0.InterfaceC0997J;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p129P.AbstractC3487a;
import p188W.AbstractC5157r;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p244c1.EnumC6458m;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7730i;
import p295i0.InterfaceC7725d;
import p295i0.InterfaceC7738q;
import p349o.AbstractC10303E;

/* renamed from: B.s */
/* loaded from: classes.dex */
public abstract class AbstractC0254s {

    /* renamed from: a */
    public static final HashMap f848a = m585c(true);

    /* renamed from: b */
    public static final HashMap f849b = m585c(false);

    /* renamed from: c */
    public static final C0252r f850c;

    static {
        new C0260v(C7723b.f31599m, false);
        f850c = C0252r.f841b;
    }

    /* renamed from: a */
    public static final void m583a(InterfaceC7738q interfaceC7738q, C5155q c5155q, int i8) {
        int i9;
        c5155q.m8509a0(-211209833);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8520g(interfaceC7738q) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i9 & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            int i10 = c5155q.f20740P;
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, interfaceC7738q);
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, f850c);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q, i10, c1386i);
            }
            c5155q.m8536q(true);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C0248p(interfaceC7738q, i8, 0);
        }
    }

    /* renamed from: b */
    public static final void m584b(AbstractC1006T abstractC1006T, AbstractC1007U abstractC1007U, InterfaceC0996I interfaceC0996I, EnumC6458m enumC6458m, int i8, int i9, InterfaceC7725d interfaceC7725d) {
        InterfaceC7725d interfaceC7725d2;
        Object mo2102h = interfaceC0996I.mo2102h();
        C0246o c0246o = mo2102h instanceof C0246o ? (C0246o) mo2102h : null;
        AbstractC1006T.m2109e(abstractC1006T, abstractC1007U, ((c0246o == null || (interfaceC7725d2 = c0246o.f824z) == null) ? interfaceC7725d : interfaceC7725d2).mo13355a(AbstractC3487a.m6332g(abstractC1007U.f3638m, abstractC1007U.f3639n), AbstractC3487a.m6332g(i8, i9), enumC6458m));
    }

    /* renamed from: c */
    public static final HashMap m585c(boolean z8) {
        HashMap hashMap = new HashMap(9);
        m586d(hashMap, z8, C7723b.f31599m);
        m586d(hashMap, z8, C7723b.f31600n);
        m586d(hashMap, z8, C7723b.f31601o);
        m586d(hashMap, z8, C7723b.f31602p);
        m586d(hashMap, z8, C7723b.f31603q);
        m586d(hashMap, z8, C7723b.f31604r);
        m586d(hashMap, z8, C7723b.f31605s);
        m586d(hashMap, z8, C7723b.f31606t);
        m586d(hashMap, z8, C7723b.f31607u);
        return hashMap;
    }

    /* renamed from: d */
    public static final void m586d(HashMap hashMap, boolean z8, C7730i c7730i) {
        hashMap.put(c7730i, new C0260v(c7730i, z8));
    }

    /* renamed from: e */
    public static final InterfaceC0997J m587e(InterfaceC7725d interfaceC7725d, boolean z8) {
        InterfaceC0997J interfaceC0997J = (InterfaceC0997J) (z8 ? f848a : f849b).get(interfaceC7725d);
        return interfaceC0997J == null ? new C0260v(interfaceC7725d, z8) : interfaceC0997J;
    }
}
