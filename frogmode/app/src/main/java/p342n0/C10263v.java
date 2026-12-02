package p342n0;

import androidx.compose.p231ui.focus.C6094b;
import p008B.AbstractC0203L;
import p009B0.C0287d;
import p041E6.C0907f;
import p043F.C0972k;
import p053G0.C1177b;
import p053G0.C1183h;
import p053G0.InterfaceC1180e;
import p062H0.AbstractC1382g;
import p062H0.AbstractC1383g0;
import p062H0.AbstractC1398o;
import p062H0.C1351G;
import p062H0.C1373b0;
import p062H0.C1411u0;
import p062H0.InterfaceC1387i0;
import p062H0.InterfaceC1394m;
import p070I0.C1660z;
import p195W6.AbstractC5444k;
import p195W6.C5457x;
import p206Y.C5707d;
import p213Y6.AbstractC5779a;
import p295i0.AbstractC7737p;
import p316k1.AbstractC8970b;
import p333m0.AbstractC10102f;
import p384s.C10846z;

/* renamed from: n0.v */
/* loaded from: classes.dex */
public final class C10263v extends AbstractC7737p implements InterfaceC1394m, InterfaceC1387i0, InterfaceC1180e {

    /* renamed from: A */
    public boolean f43733A;

    /* renamed from: B */
    public EnumC10262u f43734B;

    /* renamed from: C */
    public int f43735C;

    /* renamed from: z */
    public boolean f43736z;

    /* renamed from: A0 */
    public static final boolean m16369A0(C10263v c10263v) {
        AbstractC7737p abstractC7737p = c10263v.f31625m;
        if (!abstractC7737p.f31637y) {
            AbstractC5779a.m9577U("visitSubtreeIf called on an unattached node");
            throw null;
        }
        C5707d c5707d = new C5707d(new AbstractC7737p[16]);
        AbstractC7737p abstractC7737p2 = abstractC7737p.f31630r;
        if (abstractC7737p2 == null) {
            AbstractC1382g.m3000a(c5707d, abstractC7737p);
        } else {
            c5707d.m9502b(abstractC7737p2);
        }
        while (true) {
            if (!c5707d.m9512l()) {
                break;
            }
            AbstractC7737p abstractC7737p3 = (AbstractC7737p) c5707d.m9514n(c5707d.f22632o - 1);
            if ((abstractC7737p3.f31628p & 1024) != 0) {
                for (AbstractC7737p abstractC7737p4 = abstractC7737p3; abstractC7737p4 != null; abstractC7737p4 = abstractC7737p4.f31630r) {
                    if ((abstractC7737p4.f31627o & 1024) != 0) {
                        C5707d c5707d2 = null;
                        AbstractC7737p abstractC7737p5 = abstractC7737p4;
                        while (abstractC7737p5 != null) {
                            if (abstractC7737p5 instanceof C10263v) {
                                C10263v c10263v2 = (C10263v) abstractC7737p5;
                                if (c10263v2.f43734B != null) {
                                    int ordinal = c10263v2.m16374z0().ordinal();
                                    if (ordinal == 0 || ordinal == 1 || ordinal == 2) {
                                        return true;
                                    }
                                    if (ordinal != 3) {
                                        throw new C0907f();
                                    }
                                }
                            } else if ((abstractC7737p5.f31627o & 1024) != 0 && (abstractC7737p5 instanceof AbstractC1398o)) {
                                int i8 = 0;
                                for (AbstractC7737p abstractC7737p6 = ((AbstractC1398o) abstractC7737p5).f4900A; abstractC7737p6 != null; abstractC7737p6 = abstractC7737p6.f31630r) {
                                    if ((abstractC7737p6.f31627o & 1024) != 0) {
                                        i8++;
                                        if (i8 == 1) {
                                            abstractC7737p5 = abstractC7737p6;
                                        } else {
                                            if (c5707d2 == null) {
                                                c5707d2 = new C5707d(new AbstractC7737p[16]);
                                            }
                                            if (abstractC7737p5 != null) {
                                                c5707d2.m9502b(abstractC7737p5);
                                                abstractC7737p5 = null;
                                            }
                                            c5707d2.m9502b(abstractC7737p6);
                                        }
                                    }
                                }
                                if (i8 == 1) {
                                }
                            }
                            abstractC7737p5 = AbstractC1382g.m3003d(c5707d2);
                        }
                    }
                }
            }
            AbstractC1382g.m3000a(c5707d, abstractC7737p3);
        }
        return false;
    }

    /* renamed from: B0 */
    public static final boolean m16370B0(C10263v c10263v) {
        C1373b0 c1373b0;
        AbstractC7737p abstractC7737p = c10263v.f31625m;
        if (!abstractC7737p.f31637y) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        AbstractC7737p abstractC7737p2 = abstractC7737p.f31629q;
        C1351G m3016q = AbstractC1382g.m3016q(c10263v);
        while (true) {
            if (m3016q == null) {
                break;
            }
            if ((((AbstractC7737p) m3016q.f4651J.f4811f).f31628p & 1024) != 0) {
                while (abstractC7737p2 != null) {
                    if ((abstractC7737p2.f31627o & 1024) != 0) {
                        AbstractC7737p abstractC7737p3 = abstractC7737p2;
                        C5707d c5707d = null;
                        while (abstractC7737p3 != null) {
                            if (abstractC7737p3 instanceof C10263v) {
                                C10263v c10263v2 = (C10263v) abstractC7737p3;
                                if (c10263v2.f43734B != null) {
                                    int ordinal = c10263v2.m16374z0().ordinal();
                                    if (ordinal != 0) {
                                        if (ordinal == 1) {
                                            return true;
                                        }
                                        if (ordinal != 2 && ordinal != 3) {
                                            throw new C0907f();
                                        }
                                    }
                                }
                            } else if ((abstractC7737p3.f31627o & 1024) != 0 && (abstractC7737p3 instanceof AbstractC1398o)) {
                                int i8 = 0;
                                for (AbstractC7737p abstractC7737p4 = ((AbstractC1398o) abstractC7737p3).f4900A; abstractC7737p4 != null; abstractC7737p4 = abstractC7737p4.f31630r) {
                                    if ((abstractC7737p4.f31627o & 1024) != 0) {
                                        i8++;
                                        if (i8 == 1) {
                                            abstractC7737p3 = abstractC7737p4;
                                        } else {
                                            if (c5707d == null) {
                                                c5707d = new C5707d(new AbstractC7737p[16]);
                                            }
                                            if (abstractC7737p3 != null) {
                                                c5707d.m9502b(abstractC7737p3);
                                                abstractC7737p3 = null;
                                            }
                                            c5707d.m9502b(abstractC7737p4);
                                        }
                                    }
                                }
                                if (i8 == 1) {
                                }
                            }
                            abstractC7737p3 = AbstractC1382g.m3003d(c5707d);
                        }
                    }
                    abstractC7737p2 = abstractC7737p2.f31629q;
                }
            }
            m3016q = m3016q.m2879s();
            abstractC7737p2 = (m3016q == null || (c1373b0 = m3016q.f4651J) == null) ? null : (C1411u0) c1373b0.f4810e;
        }
        return false;
    }

    /* renamed from: C0 */
    public final void m16371C0() {
        EnumC10262u enumC10262u = this.f43734B;
        if (enumC10262u == null) {
            if (enumC10262u != null) {
                throw new IllegalStateException("Re-initializing focus target node.");
            }
            C0287d m15010K = AbstractC8970b.m15010K(this);
            try {
                if (m15010K.f934a) {
                    C0287d.m640a(m15010K);
                }
                m15010K.f934a = true;
                m16372D0((m16370B0(this) && m16369A0(this)) ? EnumC10262u.f43730n : EnumC10262u.f43731o);
                C0287d.m641b(m15010K);
            } catch (Throwable th) {
                C0287d.m641b(m15010K);
                throw th;
            }
        }
        int ordinal = m16374z0().ordinal();
        if (ordinal == 0 || ordinal == 2) {
            C5457x c5457x = new C5457x();
            AbstractC1382g.m3013n(this, new C0972k(c5457x, 7, this));
            Object obj = c5457x.f22113m;
            if (obj == null) {
                AbstractC5444k.m9032l("focusProperties");
                throw null;
            }
            if (((InterfaceC10251j) obj).mo3054c()) {
                return;
            }
            ((C6094b) ((C1660z) AbstractC1382g.m3017r(this)).getFocusOwner()).m10259a(8, true, true);
        }
    }

    /* renamed from: D0 */
    public final void m16372D0(EnumC10262u enumC10262u) {
        ((C10846z) AbstractC8970b.m15010K(this).f935b).m17470i(this, enumC10262u);
    }

    @Override // p062H0.InterfaceC1387i0
    /* renamed from: I */
    public final void mo875I() {
        EnumC10262u m16374z0 = m16374z0();
        m16371C0();
        if (m16374z0 != m16374z0()) {
            AbstractC10102f.m16073u0(this);
        }
    }

    @Override // p053G0.InterfaceC1180e
    /* renamed from: j */
    public final /* synthetic */ AbstractC5779a mo879j() {
        return C1177b.f4009g;
    }

    @Override // p053G0.InterfaceC1182g
    /* renamed from: m */
    public final /* synthetic */ Object mo880m(C1183h c1183h) {
        return AbstractC0203L.m500a(this, c1183h);
    }

    @Override // p295i0.AbstractC7737p
    /* renamed from: n0 */
    public final boolean mo881n0() {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x000e, code lost:
    
        if (r0 != 2) goto L19;
     */
    @Override // p295i0.AbstractC7737p
    /* renamed from: r0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo21r0() {
        int ordinal = m16374z0().ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                C0287d m15010K = AbstractC8970b.m15010K(this);
                try {
                    if (m15010K.f934a) {
                        C0287d.m640a(m15010K);
                    }
                    m15010K.f934a = true;
                    m16372D0(EnumC10262u.f43731o);
                    C0287d.m641b(m15010K);
                } catch (Throwable th) {
                    C0287d.m641b(m15010K);
                    throw th;
                }
            }
            this.f43734B = null;
        }
        ((C6094b) ((C1660z) AbstractC1382g.m3017r(this)).getFocusOwner()).m10259a(8, true, false);
        AbstractC8970b.m15003D(this);
        this.f43734B = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11, types: [i0.p] */
    /* JADX WARN: Type inference failed for: r5v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [i0.p] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [Y.d] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [Y.d] */
    /* renamed from: y0 */
    public final C10252k m16373y0() {
        C1373b0 c1373b0;
        C10252k c10252k = new C10252k();
        c10252k.f43704a = true;
        C10257p c10257p = C10257p.f43720b;
        c10252k.f43705b = c10257p;
        c10252k.f43706c = c10257p;
        c10252k.f43707d = c10257p;
        c10252k.f43708e = c10257p;
        c10252k.f43709f = c10257p;
        c10252k.f43710g = c10257p;
        c10252k.f43711h = c10257p;
        c10252k.f43712i = c10257p;
        c10252k.f43713j = C10249h.f43700p;
        c10252k.f43714k = C10249h.f43701q;
        AbstractC7737p abstractC7737p = this.f31625m;
        if (!abstractC7737p.f31637y) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        C1351G m3016q = AbstractC1382g.m3016q(this);
        AbstractC7737p abstractC7737p2 = abstractC7737p;
        loop0: while (m3016q != null) {
            if ((((AbstractC7737p) m3016q.f4651J.f4811f).f31628p & 3072) != 0) {
                while (abstractC7737p2 != null) {
                    int i8 = abstractC7737p2.f31627o;
                    if ((i8 & 3072) != 0) {
                        if (abstractC7737p2 != abstractC7737p && (i8 & 1024) != 0) {
                            break loop0;
                        }
                        if ((i8 & 2048) != 0) {
                            AbstractC1398o abstractC1398o = abstractC7737p2;
                            ?? r72 = 0;
                            while (abstractC1398o != 0) {
                                if (abstractC1398o instanceof InterfaceC10254m) {
                                    ((InterfaceC10254m) abstractC1398o).mo2996o(c10252k);
                                } else if ((abstractC1398o.f31627o & 2048) != 0 && (abstractC1398o instanceof AbstractC1398o)) {
                                    AbstractC7737p abstractC7737p3 = abstractC1398o.f4900A;
                                    int i9 = 0;
                                    abstractC1398o = abstractC1398o;
                                    r72 = r72;
                                    while (abstractC7737p3 != null) {
                                        if ((abstractC7737p3.f31627o & 2048) != 0) {
                                            i9++;
                                            r72 = r72;
                                            if (i9 == 1) {
                                                abstractC1398o = abstractC7737p3;
                                            } else {
                                                if (r72 == 0) {
                                                    r72 = new C5707d(new AbstractC7737p[16]);
                                                }
                                                if (abstractC1398o != 0) {
                                                    r72.m9502b(abstractC1398o);
                                                    abstractC1398o = 0;
                                                }
                                                r72.m9502b(abstractC7737p3);
                                            }
                                        }
                                        abstractC7737p3 = abstractC7737p3.f31630r;
                                        abstractC1398o = abstractC1398o;
                                        r72 = r72;
                                    }
                                    if (i9 == 1) {
                                    }
                                }
                                abstractC1398o = AbstractC1382g.m3003d(r72);
                            }
                        }
                    }
                    abstractC7737p2 = abstractC7737p2.f31629q;
                }
            }
            m3016q = m3016q.m2879s();
            abstractC7737p2 = (m3016q == null || (c1373b0 = m3016q.f4651J) == null) ? null : (C1411u0) c1373b0.f4810e;
        }
        return c10252k;
    }

    /* renamed from: z0 */
    public final EnumC10262u m16374z0() {
        EnumC10262u enumC10262u;
        C1351G c1351g;
        C1660z c1660z;
        InterfaceC10248g focusOwner;
        AbstractC1383g0 abstractC1383g0 = this.f31625m.f31632t;
        C0287d c0287d = (abstractC1383g0 == null || (c1351g = abstractC1383g0.f4874x) == null || (c1660z = c1351g.f4673v) == null || (focusOwner = c1660z.getFocusOwner()) == null) ? null : ((C6094b) focusOwner).f24520h;
        if (c0287d != null && (enumC10262u = (EnumC10262u) ((C10846z) c0287d.f935b).m17466e(this)) != null) {
            return enumC10262u;
        }
        EnumC10262u enumC10262u2 = this.f43734B;
        return enumC10262u2 == null ? EnumC10262u.f43731o : enumC10262u2;
    }
}
