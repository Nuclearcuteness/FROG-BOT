package p062H0;

import android.view.View;
import p009B0.C0299p;
import p044F0.C1037n;
import p070I0.C1660z;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5148m0;
import p188W.AbstractC5157r;
import p195W6.AbstractC5444k;
import p206Y.C5707d;
import p213Y6.AbstractC5779a;
import p261e0.C6932e;
import p295i0.AbstractC7737p;

/* renamed from: H0.g */
/* loaded from: classes.dex */
public abstract class AbstractC1382g {

    /* renamed from: a */
    public static final C1378e f4851a = new C1378e(0);

    /* renamed from: a */
    public static final void m3000a(C5707d c5707d, AbstractC7737p abstractC7737p) {
        C5707d m2882v = m3016q(abstractC7737p).m2882v();
        int i8 = m2882v.f22632o;
        if (i8 > 0) {
            int i9 = i8 - 1;
            Object[] objArr = m2882v.f22630m;
            do {
                c5707d.m9502b((AbstractC7737p) ((C1351G) objArr[i9]).f4651J.f4811f);
                i9--;
            } while (i9 >= 0);
        }
    }

    /* renamed from: b */
    public static final int m3001b(AbstractC1364U abstractC1364U, C1037n c1037n) {
        AbstractC1364U mo2943p0 = abstractC1364U.mo2943p0();
        if (mo2943p0 == null) {
            AbstractC5779a.m9577U("Child of " + abstractC1364U + " cannot be null when calculating alignment line");
            throw null;
        }
        if (abstractC1364U.mo2947t0().mo971l().containsKey(c1037n)) {
            Integer num = (Integer) abstractC1364U.mo2947t0().mo971l().get(c1037n);
            if (num != null) {
                return num.intValue();
            }
        } else {
            int mo2115Y = mo2943p0.mo2115Y(c1037n);
            if (mo2115Y != Integer.MIN_VALUE) {
                mo2943p0.f4768s = true;
                abstractC1364U.f4769t = true;
                abstractC1364U.mo2950x0();
                mo2943p0.f4768s = false;
                abstractC1364U.f4769t = false;
                return c1037n instanceof C1037n ? mo2115Y + ((int) (mo2943p0.mo2949v0() & 4294967295L)) : mo2115Y + ((int) (mo2943p0.mo2949v0() >> 32));
            }
        }
        return Integer.MIN_VALUE;
    }

    /* renamed from: c */
    public static final boolean m3002c(C1376d c1376d) {
        C1411u0 c1411u0 = (C1411u0) m3016q(c1376d).f4651J.f4810e;
        AbstractC5444k.m9026f(c1411u0, "null cannot be cast to non-null type androidx.compose.ui.node.TailModifierNode");
        return c1411u0.f4923z;
    }

    /* renamed from: d */
    public static final AbstractC7737p m3003d(C5707d c5707d) {
        if (c5707d == null || c5707d.m9511k()) {
            return null;
        }
        return (AbstractC7737p) c5707d.m9514n(c5707d.f22632o - 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public static final InterfaceC1418y m3004e(AbstractC7737p abstractC7737p) {
        if ((abstractC7737p.f31627o & 2) != 0) {
            if (abstractC7737p instanceof InterfaceC1418y) {
                return (InterfaceC1418y) abstractC7737p;
            }
            if (abstractC7737p instanceof AbstractC1398o) {
                AbstractC7737p abstractC7737p2 = ((AbstractC1398o) abstractC7737p).f4900A;
                while (abstractC7737p2 != 0) {
                    if (abstractC7737p2 instanceof InterfaceC1418y) {
                        return (InterfaceC1418y) abstractC7737p2;
                    }
                    abstractC7737p2 = (!(abstractC7737p2 instanceof AbstractC1398o) || (abstractC7737p2.f31627o & 2) == 0) ? abstractC7737p2.f31630r : ((AbstractC1398o) abstractC7737p2).f4900A;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: f */
    public static final Object m3005f(InterfaceC1394m interfaceC1394m, AbstractC5148m0 abstractC5148m0) {
        if (!((AbstractC7737p) interfaceC1394m).f31625m.f31637y) {
            AbstractC5779a.m9577U("Cannot read CompositionLocal because the Modifier node is not currently attached.");
            throw null;
        }
        C6932e c6932e = (C6932e) m3016q(interfaceC1394m).f4649H;
        c6932e.getClass();
        return AbstractC5157r.m8569X(c6932e, abstractC5148m0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11, types: [i0.p] */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [i0.p] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [Y.d] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [Y.d] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* renamed from: g */
    public static final InterfaceC1415w0 m3006g(InterfaceC1396n interfaceC1396n, Object obj) {
        C1373b0 c1373b0;
        AbstractC7737p abstractC7737p = ((AbstractC7737p) interfaceC1396n).f31625m;
        if (!abstractC7737p.f31637y) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        AbstractC7737p abstractC7737p2 = abstractC7737p.f31629q;
        C1351G m3016q = m3016q(interfaceC1396n);
        while (m3016q != null) {
            if ((((AbstractC7737p) m3016q.f4651J.f4811f).f31628p & 262144) != 0) {
                while (abstractC7737p2 != null) {
                    if ((abstractC7737p2.f31627o & 262144) != 0) {
                        AbstractC1398o abstractC1398o = abstractC7737p2;
                        ?? r42 = 0;
                        while (abstractC1398o != 0) {
                            if (abstractC1398o instanceof InterfaceC1415w0) {
                                InterfaceC1415w0 interfaceC1415w0 = (InterfaceC1415w0) abstractC1398o;
                                if (obj.equals(interfaceC1415w0.mo19q())) {
                                    return interfaceC1415w0;
                                }
                            } else if ((abstractC1398o.f31627o & 262144) != 0 && (abstractC1398o instanceof AbstractC1398o)) {
                                AbstractC7737p abstractC7737p3 = abstractC1398o.f4900A;
                                int i8 = 0;
                                abstractC1398o = abstractC1398o;
                                r42 = r42;
                                while (abstractC7737p3 != null) {
                                    if ((abstractC7737p3.f31627o & 262144) != 0) {
                                        i8++;
                                        r42 = r42;
                                        if (i8 == 1) {
                                            abstractC1398o = abstractC7737p3;
                                        } else {
                                            if (r42 == 0) {
                                                r42 = new C5707d(new AbstractC7737p[16]);
                                            }
                                            if (abstractC1398o != 0) {
                                                r42.m9502b(abstractC1398o);
                                                abstractC1398o = 0;
                                            }
                                            r42.m9502b(abstractC7737p3);
                                        }
                                    }
                                    abstractC7737p3 = abstractC7737p3.f31630r;
                                    abstractC1398o = abstractC1398o;
                                    r42 = r42;
                                }
                                if (i8 == 1) {
                                }
                            }
                            abstractC1398o = m3003d(r42);
                        }
                    }
                    abstractC7737p2 = abstractC7737p2.f31629q;
                }
            }
            m3016q = m3016q.m2879s();
            abstractC7737p2 = (m3016q == null || (c1373b0 = m3016q.f4651J) == null) ? null : (C1411u0) c1373b0.f4810e;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [H0.n, H0.w0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [i0.p] */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [i0.p] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [Y.d] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [Y.d] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* renamed from: h */
    public static final InterfaceC1415w0 m3007h(InterfaceC1415w0 interfaceC1415w0) {
        C1373b0 c1373b0;
        AbstractC7737p abstractC7737p = ((AbstractC7737p) interfaceC1415w0).f31625m;
        if (!abstractC7737p.f31637y) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        AbstractC7737p abstractC7737p2 = abstractC7737p.f31629q;
        C1351G m3016q = m3016q(interfaceC1415w0);
        while (m3016q != null) {
            if ((((AbstractC7737p) m3016q.f4651J.f4811f).f31628p & 262144) != 0) {
                while (abstractC7737p2 != null) {
                    if ((abstractC7737p2.f31627o & 262144) != 0) {
                        AbstractC1398o abstractC1398o = abstractC7737p2;
                        ?? r52 = 0;
                        while (abstractC1398o != 0) {
                            if (abstractC1398o instanceof InterfaceC1415w0) {
                                InterfaceC1415w0 interfaceC1415w02 = (InterfaceC1415w0) abstractC1398o;
                                if (AbstractC5444k.m9023c(interfaceC1415w0.mo19q(), interfaceC1415w02.mo19q()) && interfaceC1415w0.getClass() == interfaceC1415w02.getClass()) {
                                    return interfaceC1415w02;
                                }
                            } else if ((abstractC1398o.f31627o & 262144) != 0 && (abstractC1398o instanceof AbstractC1398o)) {
                                AbstractC7737p abstractC7737p3 = abstractC1398o.f4900A;
                                int i8 = 0;
                                abstractC1398o = abstractC1398o;
                                r52 = r52;
                                while (abstractC7737p3 != null) {
                                    if ((abstractC7737p3.f31627o & 262144) != 0) {
                                        i8++;
                                        r52 = r52;
                                        if (i8 == 1) {
                                            abstractC1398o = abstractC7737p3;
                                        } else {
                                            if (r52 == 0) {
                                                r52 = new C5707d(new AbstractC7737p[16]);
                                            }
                                            if (abstractC1398o != 0) {
                                                r52.m9502b(abstractC1398o);
                                                abstractC1398o = 0;
                                            }
                                            r52.m9502b(abstractC7737p3);
                                        }
                                    }
                                    abstractC7737p3 = abstractC7737p3.f31630r;
                                    abstractC1398o = abstractC1398o;
                                    r52 = r52;
                                }
                                if (i8 == 1) {
                                }
                            }
                            abstractC1398o = m3003d(r52);
                        }
                    }
                    abstractC7737p2 = abstractC7737p2.f31629q;
                }
            }
            m3016q = m3016q.m2879s();
            abstractC7737p2 = (m3016q == null || (c1373b0 = m3016q.f4651J) == null) ? null : (C1411u0) c1373b0.f4810e;
        }
        return null;
    }

    /* renamed from: i */
    public static final int m3008i(int[] iArr) {
        return Math.min(iArr[2] - iArr[0], iArr[3] - iArr[1]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: j */
    public static final void m3009j(InterfaceC1400p interfaceC1400p) {
        if (((AbstractC7737p) interfaceC1400p).f31625m.f31637y) {
            m3014o(interfaceC1400p, 1).m3035Q0();
        }
    }

    /* renamed from: k */
    public static final void m3010k(InterfaceC1418y interfaceC1418y) {
        m3016q(interfaceC1418y).m2842B();
    }

    /* renamed from: l */
    public static final void m3011l(InterfaceC1409t0 interfaceC1409t0) {
        m3016q(interfaceC1409t0).m2843C();
    }

    /* renamed from: m */
    public static final boolean m3012m(C1351G c1351g) {
        if (c1351g.f4667p == null) {
            return false;
        }
        C1351G m2879s = c1351g.m2879s();
        return (m2879s != null ? m2879s.f4667p : null) == null || c1351g.f4652K.f4741b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: n */
    public static final void m3013n(AbstractC7737p abstractC7737p, InterfaceC5040a interfaceC5040a) {
        C1389j0 c1389j0 = abstractC7737p.f31631s;
        if (c1389j0 == null) {
            c1389j0 = new C1389j0((InterfaceC1387i0) abstractC7737p);
            abstractC7737p.f31631s = c1389j0;
        }
        ((C1660z) m3017r(abstractC7737p)).getSnapshotObserver().m3095a(c1389j0, C1380f.f4833s, interfaceC5040a);
    }

    /* renamed from: o */
    public static final AbstractC1383g0 m3014o(InterfaceC1396n interfaceC1396n, int i8) {
        AbstractC1383g0 abstractC1383g0 = ((AbstractC7737p) interfaceC1396n).f31625m.f31632t;
        AbstractC5444k.m9025e(abstractC1383g0);
        if (abstractC1383g0.mo2825K0() != interfaceC1396n || !AbstractC1385h0.m3067h(i8)) {
            return abstractC1383g0;
        }
        AbstractC1383g0 abstractC1383g02 = abstractC1383g0.f4875y;
        AbstractC5444k.m9025e(abstractC1383g02);
        return abstractC1383g02;
    }

    /* renamed from: p */
    public static final AbstractC1383g0 m3015p(InterfaceC1396n interfaceC1396n) {
        if (!((AbstractC7737p) interfaceC1396n).f31625m.f31637y) {
            AbstractC5779a.m9577U("Cannot get LayoutCoordinates, Modifier.Node is not attached.");
            throw null;
        }
        AbstractC1383g0 m3014o = m3014o(interfaceC1396n, 2);
        if (m3014o.mo2825K0().f31637y) {
            return m3014o;
        }
        AbstractC5779a.m9577U("LayoutCoordinates is not attached.");
        throw null;
    }

    /* renamed from: q */
    public static final C1351G m3016q(InterfaceC1396n interfaceC1396n) {
        AbstractC1383g0 abstractC1383g0 = ((AbstractC7737p) interfaceC1396n).f31625m.f31632t;
        if (abstractC1383g0 != null) {
            return abstractC1383g0.f4874x;
        }
        AbstractC5779a.m9578V("Cannot obtain node coordinator. Is the Modifier.Node attached?");
        throw null;
    }

    /* renamed from: r */
    public static final InterfaceC1395m0 m3017r(InterfaceC1396n interfaceC1396n) {
        C1660z c1660z = m3016q(interfaceC1396n).f4673v;
        if (c1660z != null) {
            return c1660z;
        }
        AbstractC5779a.m9578V("This node does not have an owner.");
        throw null;
    }

    /* renamed from: s */
    public static final View m3018s(InterfaceC1396n interfaceC1396n) {
        if (((AbstractC7737p) interfaceC1396n).f31625m.f31637y) {
            return (View) AbstractC1354J.m2908a(m3016q(interfaceC1396n));
        }
        AbstractC5779a.m9577U("Cannot get View because the Modifier node is not currently attached.");
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [V6.c] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14, types: [i0.p] */
    /* JADX WARN: Type inference failed for: r1v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [i0.p] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [Y.d] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [Y.d] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* renamed from: t */
    public static final void m3019t(C0299p c0299p, InterfaceC5042c interfaceC5042c) {
        C1373b0 c1373b0;
        AbstractC7737p abstractC7737p = c0299p.f31625m;
        if (!abstractC7737p.f31637y) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        AbstractC7737p abstractC7737p2 = abstractC7737p.f31629q;
        C1351G m3016q = m3016q(c0299p);
        while (m3016q != null) {
            if ((((AbstractC7737p) m3016q.f4651J.f4811f).f31628p & 262144) != 0) {
                while (abstractC7737p2 != null) {
                    if ((abstractC7737p2.f31627o & 262144) != 0) {
                        AbstractC1398o abstractC1398o = abstractC7737p2;
                        ?? r42 = 0;
                        while (abstractC1398o != 0) {
                            boolean z8 = true;
                            if (abstractC1398o instanceof InterfaceC1415w0) {
                                InterfaceC1415w0 interfaceC1415w0 = (InterfaceC1415w0) abstractC1398o;
                                if ("androidx.compose.ui.input.pointer.PointerHoverIcon".equals(interfaceC1415w0.mo19q()) && C0299p.class == interfaceC1415w0.getClass()) {
                                    z8 = ((Boolean) interfaceC5042c.mo350c(interfaceC1415w0)).booleanValue();
                                }
                                if (!z8) {
                                    return;
                                }
                            } else {
                                if (((abstractC1398o.f31627o & 262144) != 0) && (abstractC1398o instanceof AbstractC1398o)) {
                                    AbstractC7737p abstractC7737p3 = abstractC1398o.f4900A;
                                    int i8 = 0;
                                    abstractC1398o = abstractC1398o;
                                    r42 = r42;
                                    while (abstractC7737p3 != null) {
                                        if ((abstractC7737p3.f31627o & 262144) != 0) {
                                            i8++;
                                            r42 = r42;
                                            if (i8 == 1) {
                                                abstractC1398o = abstractC7737p3;
                                            } else {
                                                if (r42 == 0) {
                                                    r42 = new C5707d(new AbstractC7737p[16]);
                                                }
                                                if (abstractC1398o != 0) {
                                                    r42.m9502b(abstractC1398o);
                                                    abstractC1398o = 0;
                                                }
                                                r42.m9502b(abstractC7737p3);
                                            }
                                        }
                                        abstractC7737p3 = abstractC7737p3.f31630r;
                                        abstractC1398o = abstractC1398o;
                                        r42 = r42;
                                    }
                                    if (i8 == 1) {
                                    }
                                }
                            }
                            abstractC1398o = m3003d(r42);
                        }
                    }
                    abstractC7737p2 = abstractC7737p2.f31629q;
                }
            }
            m3016q = m3016q.m2879s();
            abstractC7737p2 = (m3016q == null || (c1373b0 = m3016q.f4651J) == null) ? null : (C1411u0) c1373b0.f4810e;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [H0.w0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v0, types: [V6.c] */
    /* JADX WARN: Type inference failed for: r7v10, types: [i0.p] */
    /* JADX WARN: Type inference failed for: r7v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [i0.p] */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [Y.d] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [Y.d] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* renamed from: u */
    public static final void m3020u(InterfaceC1415w0 interfaceC1415w0, InterfaceC5042c interfaceC5042c) {
        AbstractC7737p abstractC7737p = ((AbstractC7737p) interfaceC1415w0).f31625m;
        if (!abstractC7737p.f31637y) {
            AbstractC5779a.m9577U("visitSubtreeIf called on an unattached node");
            throw null;
        }
        C5707d c5707d = new C5707d(new AbstractC7737p[16]);
        AbstractC7737p abstractC7737p2 = abstractC7737p.f31630r;
        if (abstractC7737p2 == null) {
            m3000a(c5707d, abstractC7737p);
        } else {
            c5707d.m9502b(abstractC7737p2);
        }
        while (c5707d.m9512l()) {
            AbstractC7737p abstractC7737p3 = (AbstractC7737p) c5707d.m9514n(c5707d.f22632o - 1);
            if ((abstractC7737p3.f31628p & 262144) != 0) {
                for (AbstractC7737p abstractC7737p4 = abstractC7737p3; abstractC7737p4 != null; abstractC7737p4 = abstractC7737p4.f31630r) {
                    if ((abstractC7737p4.f31627o & 262144) != 0) {
                        ?? r8 = 0;
                        AbstractC1398o abstractC1398o = abstractC7737p4;
                        while (abstractC1398o != 0) {
                            if (abstractC1398o instanceof InterfaceC1415w0) {
                                InterfaceC1415w0 interfaceC1415w02 = (InterfaceC1415w0) abstractC1398o;
                                EnumC1413v0 enumC1413v0 = (AbstractC5444k.m9023c(interfaceC1415w0.mo19q(), interfaceC1415w02.mo19q()) && interfaceC1415w0.getClass() == interfaceC1415w02.getClass()) ? (EnumC1413v0) interfaceC5042c.mo350c(interfaceC1415w02) : EnumC1413v0.f4926m;
                                if (enumC1413v0 == EnumC1413v0.f4928o) {
                                    return;
                                }
                                if (enumC1413v0 == EnumC1413v0.f4927n) {
                                    break;
                                }
                            } else if ((abstractC1398o.f31627o & 262144) != 0 && (abstractC1398o instanceof AbstractC1398o)) {
                                AbstractC7737p abstractC7737p5 = abstractC1398o.f4900A;
                                int i8 = 0;
                                abstractC1398o = abstractC1398o;
                                r8 = r8;
                                while (abstractC7737p5 != null) {
                                    if ((abstractC7737p5.f31627o & 262144) != 0) {
                                        i8++;
                                        r8 = r8;
                                        if (i8 == 1) {
                                            abstractC1398o = abstractC7737p5;
                                        } else {
                                            if (r8 == 0) {
                                                r8 = new C5707d(new AbstractC7737p[16]);
                                            }
                                            if (abstractC1398o != 0) {
                                                r8.m9502b(abstractC1398o);
                                                abstractC1398o = 0;
                                            }
                                            r8.m9502b(abstractC7737p5);
                                        }
                                    }
                                    abstractC7737p5 = abstractC7737p5.f31630r;
                                    abstractC1398o = abstractC1398o;
                                    r8 = r8;
                                }
                                if (i8 == 1) {
                                }
                            }
                            abstractC1398o = m3003d(r8);
                        }
                    }
                }
            }
            m3000a(c5707d, abstractC7737p3);
        }
    }
}
