package p062H0;

import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import p005A4.AbstractC0165m;
import p009B0.C0272C;
import p009B0.C0293j;
import p009B0.EnumC0294k;
import p009B0.InterfaceC0270A;
import p035E.C0675d;
import p041E6.C0900B;
import p041E6.InterfaceC0906e;
import p044F0.InterfaceC0996I;
import p044F0.InterfaceC0998K;
import p044F0.InterfaceC0999L;
import p044F0.InterfaceC1004Q;
import p044F0.InterfaceC1010X;
import p044F0.InterfaceC1041r;
import p044F0.InterfaceC1044u;
import p053G0.C1176a;
import p053G0.C1177b;
import p053G0.C1179d;
import p053G0.C1183h;
import p053G0.InterfaceC1178c;
import p053G0.InterfaceC1180e;
import p053G0.InterfaceC1181f;
import p053G0.InterfaceC1182g;
import p070I0.C1660z;
import p093K6.C2725l;
import p121O0.C3213a;
import p121O0.C3223k;
import p121O0.C3235w;
import p121O0.InterfaceC3224l;
import p129P.AbstractC3487a;
import p195W6.AbstractC5444k;
import p206Y.C5707d;
import p213Y6.AbstractC5779a;
import p244c1.EnumC6458m;
import p244c1.InterfaceC6447b;
import p295i0.AbstractC7737p;
import p295i0.InterfaceC7736o;
import p333m0.InterfaceC10098b;
import p333m0.InterfaceC10104h;
import p342n0.EnumC10262u;
import p342n0.InterfaceC10244c;
import p342n0.InterfaceC10251j;
import p342n0.InterfaceC10254m;
import p342n0.InterfaceC10258q;

/* renamed from: H0.d */
/* loaded from: classes.dex */
public final class C1376d extends AbstractC7737p implements InterfaceC1418y, InterfaceC1400p, InterfaceC1409t0, InterfaceC1405r0, InterfaceC1180e, InterfaceC1182g, InterfaceC1401p0, InterfaceC1416x, InterfaceC1402q, InterfaceC10244c, InterfaceC10254m, InterfaceC10258q, InterfaceC1397n0, InterfaceC10098b {

    /* renamed from: A */
    public C1176a f4817A;

    /* renamed from: B */
    public HashSet f4818B;

    /* renamed from: z */
    public InterfaceC7736o f4819z;

    @Override // p342n0.InterfaceC10244c
    /* renamed from: A */
    public final void mo2992A(EnumC10262u enumC10262u) {
        AbstractC5779a.m9577U("onFocusEvent called on wrong node");
        throw null;
    }

    /* renamed from: A0 */
    public final void m2993A0() {
        if (this.f31637y) {
            this.f4818B.clear();
            ((C1660z) AbstractC1382g.m3017r(this)).getSnapshotObserver().m3095a(this, C1380f.f4829o, new C1374c(this, 1));
        }
    }

    @Override // p062H0.InterfaceC1405r0
    /* renamed from: B */
    public final void mo629B(C0293j c0293j, EnumC0294k enumC0294k, long j8) {
        InterfaceC7736o interfaceC7736o = this.f4819z;
        AbstractC5444k.m9026f(interfaceC7736o, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        ((C0272C) ((InterfaceC0270A) interfaceC7736o)).m594o().m126x(c0293j, enumC0294k);
    }

    @Override // p062H0.InterfaceC1402q
    /* renamed from: K */
    public final void mo876K(AbstractC1383g0 abstractC1383g0) {
        InterfaceC7736o interfaceC7736o = this.f4819z;
        AbstractC5444k.m9026f(interfaceC7736o, "null cannot be cast to non-null type androidx.compose.ui.layout.OnGloballyPositionedModifier");
        C0675d c0675d = (C0675d) interfaceC7736o;
        if (c0675d.f2384m) {
            return;
        }
        c0675d.f2384m = true;
        C2725l c2725l = c0675d.f2385n;
        if (c2725l != null) {
            c2725l.mo623k(C0900B.f3255a);
        }
        c0675d.f2385n = null;
    }

    @Override // p062H0.InterfaceC1405r0
    /* renamed from: S */
    public final boolean mo630S() {
        InterfaceC7736o interfaceC7736o = this.f4819z;
        AbstractC5444k.m9026f(interfaceC7736o, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        ((C0272C) ((InterfaceC0270A) interfaceC7736o)).m594o().getClass();
        return true;
    }

    @Override // p062H0.InterfaceC1405r0
    /* renamed from: U */
    public final /* synthetic */ void mo631U() {
        AbstractC0165m.m402n(this);
    }

    @Override // p062H0.InterfaceC1405r0
    /* renamed from: W */
    public final void mo632W() {
        InterfaceC7736o interfaceC7736o = this.f4819z;
        AbstractC5444k.m9026f(interfaceC7736o, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        ((C0272C) ((InterfaceC0270A) interfaceC7736o)).m594o().m125w();
    }

    @Override // p062H0.InterfaceC1409t0
    /* renamed from: Y */
    public final /* synthetic */ boolean mo1546Y() {
        return false;
    }

    @Override // p062H0.InterfaceC1418y
    /* renamed from: a */
    public final int mo471a(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        InterfaceC7736o interfaceC7736o = this.f4819z;
        AbstractC5444k.m9026f(interfaceC7736o, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((InterfaceC1044u) interfaceC7736o).mo559a(abstractC1364U, interfaceC0996I, i8);
    }

    @Override // p062H0.InterfaceC1409t0
    /* renamed from: a0 */
    public final /* synthetic */ boolean mo1547a0() {
        return false;
    }

    @Override // p333m0.InterfaceC10098b
    /* renamed from: b */
    public final InterfaceC6447b mo2994b() {
        return AbstractC1382g.m3016q(this).f4646E;
    }

    @Override // p333m0.InterfaceC10098b
    /* renamed from: c */
    public final long mo2995c() {
        return AbstractC3487a.m6335h0(AbstractC1382g.m3014o(this, 128).f3640o);
    }

    @Override // p062H0.InterfaceC1400p
    /* renamed from: d */
    public final void mo877d(C1353I c1353i) {
        InterfaceC7736o interfaceC7736o = this.f4819z;
        AbstractC5444k.m9026f(interfaceC7736o, "null cannot be cast to non-null type androidx.compose.ui.draw.DrawModifier");
        ((InterfaceC10104h) interfaceC7736o).mo16099d(c1353i);
    }

    @Override // p062H0.InterfaceC1418y
    /* renamed from: e */
    public final int mo472e(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        InterfaceC7736o interfaceC7736o = this.f4819z;
        AbstractC5444k.m9026f(interfaceC7736o, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((InterfaceC1044u) interfaceC7736o).mo560e(abstractC1364U, interfaceC0996I, i8);
    }

    @Override // p062H0.InterfaceC1400p
    /* renamed from: e0 */
    public final void mo878e0() {
        AbstractC1382g.m3009j(this);
    }

    @Override // p062H0.InterfaceC1418y
    /* renamed from: f */
    public final int mo473f(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        InterfaceC7736o interfaceC7736o = this.f4819z;
        AbstractC5444k.m9026f(interfaceC7736o, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((InterfaceC1044u) interfaceC7736o).mo561f(abstractC1364U, interfaceC0996I, i8);
    }

    @Override // p062H0.InterfaceC1418y
    /* renamed from: g */
    public final InterfaceC0998K mo474g(InterfaceC0999L interfaceC0999L, InterfaceC0996I interfaceC0996I, long j8) {
        InterfaceC7736o interfaceC7736o = this.f4819z;
        AbstractC5444k.m9026f(interfaceC7736o, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((InterfaceC1044u) interfaceC7736o).mo562g(interfaceC0999L, interfaceC0996I, j8);
    }

    @Override // p062H0.InterfaceC1405r0
    /* renamed from: g0 */
    public final void mo633g0() {
        InterfaceC7736o interfaceC7736o = this.f4819z;
        AbstractC5444k.m9026f(interfaceC7736o, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        ((C0272C) ((InterfaceC0270A) interfaceC7736o)).m594o().getClass();
    }

    @Override // p333m0.InterfaceC10098b
    public final EnumC6458m getLayoutDirection() {
        return AbstractC1382g.m3016q(this).f4647F;
    }

    @Override // p062H0.InterfaceC1418y
    /* renamed from: h */
    public final int mo475h(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        InterfaceC7736o interfaceC7736o = this.f4819z;
        AbstractC5444k.m9026f(interfaceC7736o, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((InterfaceC1044u) interfaceC7736o).mo563h(abstractC1364U, interfaceC0996I, i8);
    }

    @Override // p062H0.InterfaceC1409t0
    /* renamed from: i */
    public final void mo1548i(C3223k c3223k) {
        InterfaceC7736o interfaceC7736o = this.f4819z;
        AbstractC5444k.m9026f(interfaceC7736o, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsModifier");
        C3223k mo5611n = ((InterfaceC3224l) interfaceC7736o).mo5611n();
        AbstractC5444k.m9026f(c3223k, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsConfiguration");
        if (mo5611n.f11623n) {
            c3223k.f11623n = true;
        }
        if (mo5611n.f11624o) {
            c3223k.f11624o = true;
        }
        for (Map.Entry entry : mo5611n.f11622m.entrySet()) {
            C3235w c3235w = (C3235w) entry.getKey();
            Object value = entry.getValue();
            LinkedHashMap linkedHashMap = c3223k.f11622m;
            if (!linkedHashMap.containsKey(c3235w)) {
                linkedHashMap.put(c3235w, value);
            } else if (value instanceof C3213a) {
                Object obj = linkedHashMap.get(c3235w);
                AbstractC5444k.m9026f(obj, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
                C3213a c3213a = (C3213a) obj;
                String str = c3213a.f11578a;
                if (str == null) {
                    str = ((C3213a) value).f11578a;
                }
                InterfaceC0906e interfaceC0906e = c3213a.f11579b;
                if (interfaceC0906e == null) {
                    interfaceC0906e = ((C3213a) value).f11579b;
                }
                linkedHashMap.put(c3235w, new C3213a(str, interfaceC0906e));
            }
        }
    }

    @Override // p053G0.InterfaceC1180e
    /* renamed from: j */
    public final AbstractC5779a mo879j() {
        C1176a c1176a = this.f4817A;
        return c1176a != null ? c1176a : C1177b.f4009g;
    }

    @Override // p062H0.InterfaceC1401p0
    /* renamed from: k */
    public final Object mo489k(InterfaceC6447b interfaceC6447b, Object obj) {
        InterfaceC7736o interfaceC7736o = this.f4819z;
        AbstractC5444k.m9026f(interfaceC7736o, "null cannot be cast to non-null type androidx.compose.ui.layout.ParentDataModifier");
        return ((InterfaceC1004Q) interfaceC7736o).mo2106c();
    }

    @Override // p062H0.InterfaceC1405r0
    /* renamed from: l */
    public final /* synthetic */ void mo634l() {
        AbstractC0165m.m401m(this);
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
    @Override // p053G0.InterfaceC1182g
    /* renamed from: m */
    public final Object mo880m(C1183h c1183h) {
        C1373b0 c1373b0;
        this.f4818B.add(c1183h);
        AbstractC7737p abstractC7737p = this.f31625m;
        if (!abstractC7737p.f31637y) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        AbstractC7737p abstractC7737p2 = abstractC7737p.f31629q;
        C1351G m3016q = AbstractC1382g.m3016q(this);
        while (m3016q != null) {
            if ((((AbstractC7737p) m3016q.f4651J.f4811f).f31628p & 32) != 0) {
                while (abstractC7737p2 != null) {
                    if ((abstractC7737p2.f31627o & 32) != 0) {
                        AbstractC1398o abstractC1398o = abstractC7737p2;
                        ?? r42 = 0;
                        while (abstractC1398o != 0) {
                            if (abstractC1398o instanceof InterfaceC1180e) {
                                InterfaceC1180e interfaceC1180e = (InterfaceC1180e) abstractC1398o;
                                if (interfaceC1180e.mo879j().mo2389m(c1183h)) {
                                    return interfaceC1180e.mo879j().mo2390t(c1183h);
                                }
                            } else if ((abstractC1398o.f31627o & 32) != 0 && (abstractC1398o instanceof AbstractC1398o)) {
                                AbstractC7737p abstractC7737p3 = abstractC1398o.f4900A;
                                int i8 = 0;
                                abstractC1398o = abstractC1398o;
                                r42 = r42;
                                while (abstractC7737p3 != null) {
                                    if ((abstractC7737p3.f31627o & 32) != 0) {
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
                            abstractC1398o = AbstractC1382g.m3003d(r42);
                        }
                    }
                    abstractC7737p2 = abstractC7737p2.f31629q;
                }
            }
            m3016q = m3016q.m2879s();
            abstractC7737p2 = (m3016q == null || (c1373b0 = m3016q.f4651J) == null) ? null : (C1411u0) c1373b0.f4810e;
        }
        return c1183h.f4016a.mo15a();
    }

    @Override // p342n0.InterfaceC10254m
    /* renamed from: o */
    public final void mo2996o(InterfaceC10251j interfaceC10251j) {
        AbstractC5779a.m9577U("applyFocusProperties called on wrong node");
        throw null;
    }

    @Override // p295i0.AbstractC7737p
    /* renamed from: q0 */
    public final void mo20q0() {
        m2997y0(true);
    }

    @Override // p295i0.AbstractC7737p
    /* renamed from: r0 */
    public final void mo21r0() {
        m2998z0();
    }

    public final String toString() {
        return this.f4819z.toString();
    }

    /* renamed from: y0 */
    public final void m2997y0(boolean z8) {
        if (!this.f31637y) {
            AbstractC5779a.m9577U("initializeModifier called on unattached node");
            throw null;
        }
        InterfaceC7736o interfaceC7736o = this.f4819z;
        if ((this.f31627o & 32) != 0) {
            if (interfaceC7736o instanceof InterfaceC1178c) {
                C1374c c1374c = new C1374c(this, 0);
                C5707d c5707d = ((C1660z) AbstractC1382g.m3017r(this)).f5760C0;
                if (!c5707d.m9508h(c1374c)) {
                    c5707d.m9502b(c1374c);
                }
            }
            if (interfaceC7736o instanceof InterfaceC1181f) {
                InterfaceC1181f interfaceC1181f = (InterfaceC1181f) interfaceC7736o;
                C1176a c1176a = this.f4817A;
                if (c1176a == null || !c1176a.mo2389m(interfaceC1181f.getKey())) {
                    C1176a c1176a2 = new C1176a();
                    c1176a2.f4008g = interfaceC1181f;
                    this.f4817A = c1176a2;
                    if (AbstractC1382g.m3002c(this)) {
                        C1179d modifierLocalManager = ((C1660z) AbstractC1382g.m3017r(this)).getModifierLocalManager();
                        C1183h key = interfaceC1181f.getKey();
                        modifierLocalManager.f4011b.m9502b(this);
                        modifierLocalManager.f4012c.m9502b(key);
                        modifierLocalManager.m2392a();
                    }
                } else {
                    c1176a.f4008g = interfaceC1181f;
                    C1179d modifierLocalManager2 = ((C1660z) AbstractC1382g.m3017r(this)).getModifierLocalManager();
                    C1183h key2 = interfaceC1181f.getKey();
                    modifierLocalManager2.f4011b.m9502b(this);
                    modifierLocalManager2.f4012c.m9502b(key2);
                    modifierLocalManager2.m2392a();
                }
            }
        }
        if ((this.f31627o & 4) != 0 && !z8) {
            AbstractC1382g.m3014o(this, 2).m3035Q0();
        }
        if ((this.f31627o & 2) != 0) {
            if (AbstractC1382g.m3002c(this)) {
                AbstractC1383g0 abstractC1383g0 = this.f31632t;
                AbstractC5444k.m9025e(abstractC1383g0);
                ((C1345A) abstractC1383g0).m2828i1(this);
                InterfaceC1393l0 interfaceC1393l0 = abstractC1383g0.f4872P;
                if (interfaceC1393l0 != null) {
                    interfaceC1393l0.invalidate();
                }
            }
            if (!z8) {
                AbstractC1382g.m3014o(this, 2).m3035Q0();
                AbstractC1382g.m3016q(this).m2842B();
            }
        }
        if (interfaceC7736o instanceof InterfaceC1010X) {
            ((InterfaceC1010X) interfaceC7736o).mo957m(AbstractC1382g.m3016q(this));
        }
        if ((this.f31627o & 256) != 0 && (interfaceC7736o instanceof C0675d) && AbstractC1382g.m3002c(this)) {
            AbstractC1382g.m3016q(this).m2842B();
        }
        if ((this.f31627o & 16) != 0 && (interfaceC7736o instanceof InterfaceC0270A)) {
            ((C0272C) ((InterfaceC0270A) interfaceC7736o)).m594o().m100G(this.f31632t);
        }
        if ((this.f31627o & 8) != 0) {
            ((C1660z) AbstractC1382g.m3017r(this)).m3578E();
        }
    }

    @Override // p062H0.InterfaceC1397n0
    /* renamed from: z */
    public final boolean mo2886z() {
        return this.f31637y;
    }

    /* renamed from: z0 */
    public final void m2998z0() {
        if (!this.f31637y) {
            AbstractC5779a.m9577U("unInitializeModifier called on unattached node");
            throw null;
        }
        InterfaceC7736o interfaceC7736o = this.f4819z;
        if ((this.f31627o & 32) != 0) {
            if (interfaceC7736o instanceof InterfaceC1181f) {
                C1179d modifierLocalManager = ((C1660z) AbstractC1382g.m3017r(this)).getModifierLocalManager();
                C1183h key = ((InterfaceC1181f) interfaceC7736o).getKey();
                modifierLocalManager.f4013d.m9502b(AbstractC1382g.m3016q(this));
                modifierLocalManager.f4014e.m9502b(key);
                modifierLocalManager.m2392a();
            }
            if (interfaceC7736o instanceof InterfaceC1178c) {
                ((InterfaceC1178c) interfaceC7736o).mo484k(AbstractC1382g.f4851a);
            }
        }
        if ((this.f31627o & 8) != 0) {
            ((C1660z) AbstractC1382g.m3017r(this)).m3578E();
        }
    }

    @Override // p062H0.InterfaceC1416x
    /* renamed from: r */
    public final void mo882r(InterfaceC1041r interfaceC1041r) {
    }

    @Override // p062H0.InterfaceC1416x
    /* renamed from: s */
    public final void mo883s(long j8) {
    }
}
