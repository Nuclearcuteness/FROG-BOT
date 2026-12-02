package p062H0;

import androidx.compose.p231ui.focus.C6094b;
import p009B0.InterfaceC0270A;
import p027D0.C0519a;
import p035E.C0675d;
import p044F0.InterfaceC1004Q;
import p044F0.InterfaceC1044u;
import p053G0.InterfaceC1178c;
import p053G0.InterfaceC1180e;
import p053G0.InterfaceC1181f;
import p070I0.C1660z;
import p121O0.InterfaceC3224l;
import p206Y.C5707d;
import p213Y6.AbstractC5779a;
import p295i0.AbstractC7737p;
import p295i0.InterfaceC7736o;
import p316k1.AbstractC8970b;
import p333m0.InterfaceC10104h;
import p342n0.C10246e;
import p342n0.C10263v;
import p342n0.InterfaceC10244c;
import p342n0.InterfaceC10254m;
import p384s.AbstractC10813D;
import p384s.C10843w;
import p442z0.InterfaceC12296d;

/* renamed from: H0.h0 */
/* loaded from: classes.dex */
public abstract class AbstractC1385h0 {

    /* renamed from: a */
    public static final C10843w f4879a;

    static {
        C10843w c10843w = AbstractC10813D.f46019a;
        f4879a = new C10843w();
    }

    /* renamed from: a */
    public static final void m3060a(AbstractC7737p abstractC7737p) {
        if (abstractC7737p.f31637y) {
            m3061b(abstractC7737p, -1, 1);
        } else {
            AbstractC5779a.m9577U("autoInvalidateInsertedNode called on unattached node");
            throw null;
        }
    }

    /* renamed from: b */
    public static final void m3061b(AbstractC7737p abstractC7737p, int i8, int i9) {
        if (!(abstractC7737p instanceof AbstractC1398o)) {
            m3062c(abstractC7737p, i8 & abstractC7737p.f31627o, i9);
            return;
        }
        AbstractC1398o abstractC1398o = (AbstractC1398o) abstractC7737p;
        m3062c(abstractC7737p, abstractC1398o.f4901z & i8, i9);
        int i10 = (~abstractC1398o.f4901z) & i8;
        for (AbstractC7737p abstractC7737p2 = abstractC1398o.f4900A; abstractC7737p2 != null; abstractC7737p2 = abstractC7737p2.f31630r) {
            m3061b(abstractC7737p2, i10, i9);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public static final void m3062c(AbstractC7737p abstractC7737p, int i8, int i9) {
        if (i9 != 0 || abstractC7737p.mo881n0()) {
            if ((i8 & 2) != 0 && (abstractC7737p instanceof InterfaceC1418y)) {
                AbstractC1382g.m3010k((InterfaceC1418y) abstractC7737p);
                if (i9 == 2) {
                    AbstractC1383g0 m3014o = AbstractC1382g.m3014o(abstractC7737p, 2);
                    m3014o.f4857A = true;
                    m3014o.f4870N.mo15a();
                    if (m3014o.f4872P != null) {
                        if (m3014o.f4873Q != null) {
                            m3014o.f4873Q = null;
                        }
                        m3014o.m3048f1(null, false);
                        m3014o.f4874x.m2857S(false);
                    }
                }
            }
            if ((i8 & 128) != 0 && (abstractC7737p instanceof InterfaceC1416x) && i9 != 2) {
                AbstractC1382g.m3016q(abstractC7737p).m2842B();
            }
            if ((i8 & 256) != 0 && (abstractC7737p instanceof InterfaceC1402q) && i9 != 2) {
                C1351G m3016q = AbstractC1382g.m3016q(abstractC7737p);
                C1360P c1360p = m3016q.f4652K;
                if (!c1360p.f4744e && !c1360p.f4743d && !m3016q.f4660S) {
                    C1660z c1660z = (C1660z) AbstractC1354J.m2908a(m3016q);
                    ((C5707d) c1660z.f5785T.f4786e.f26225n).m9502b(m3016q);
                    m3016q.f4660S = true;
                    c1660z.m3581H(null);
                }
            }
            if ((i8 & 4) != 0 && (abstractC7737p instanceof InterfaceC1400p)) {
                AbstractC1382g.m3009j((InterfaceC1400p) abstractC7737p);
            }
            if ((i8 & 8) != 0 && (abstractC7737p instanceof InterfaceC1409t0)) {
                AbstractC1382g.m3011l((InterfaceC1409t0) abstractC7737p);
            }
            if ((i8 & 64) != 0 && (abstractC7737p instanceof InterfaceC1401p0)) {
                C1360P c1360p2 = AbstractC1382g.m3016q((InterfaceC1401p0) abstractC7737p).f4652K;
                c1360p2.f4757r.f4710C = true;
                C1357M c1357m = c1360p2.f4758s;
                if (c1357m != null) {
                    c1357m.f4695H = true;
                }
            }
            if ((i8 & 1024) != 0 && (abstractC7737p instanceof C10263v) && i9 != 2) {
                AbstractC8970b.m15003D((C10263v) abstractC7737p);
            }
            if ((i8 & 2048) != 0 && (abstractC7737p instanceof InterfaceC10254m)) {
                InterfaceC10254m interfaceC10254m = (InterfaceC10254m) abstractC7737p;
                C1384h.f4878b = null;
                interfaceC10254m.mo2996o(C1384h.f4877a);
                if (C1384h.f4878b != null) {
                    if (i9 == 2) {
                        AbstractC7737p abstractC7737p2 = ((AbstractC7737p) interfaceC10254m).f31625m;
                        if (!abstractC7737p2.f31637y) {
                            throw new IllegalStateException("visitChildren called on an unattached node");
                        }
                        C5707d c5707d = new C5707d(new AbstractC7737p[16]);
                        AbstractC7737p abstractC7737p3 = abstractC7737p2.f31630r;
                        if (abstractC7737p3 == null) {
                            AbstractC1382g.m3000a(c5707d, abstractC7737p2);
                        } else {
                            c5707d.m9502b(abstractC7737p3);
                        }
                        while (c5707d.m9512l()) {
                            AbstractC7737p abstractC7737p4 = (AbstractC7737p) c5707d.m9514n(c5707d.f22632o - 1);
                            if ((abstractC7737p4.f31628p & 1024) == 0) {
                                AbstractC1382g.m3000a(c5707d, abstractC7737p4);
                            } else {
                                while (true) {
                                    if (abstractC7737p4 == null) {
                                        break;
                                    }
                                    if ((abstractC7737p4.f31627o & 1024) != 0) {
                                        C5707d c5707d2 = null;
                                        while (abstractC7737p4 != null) {
                                            if (abstractC7737p4 instanceof C10263v) {
                                                AbstractC8970b.m15003D((C10263v) abstractC7737p4);
                                            } else if ((abstractC7737p4.f31627o & 1024) != 0 && (abstractC7737p4 instanceof AbstractC1398o)) {
                                                int i10 = 0;
                                                for (AbstractC7737p abstractC7737p5 = ((AbstractC1398o) abstractC7737p4).f4900A; abstractC7737p5 != null; abstractC7737p5 = abstractC7737p5.f31630r) {
                                                    if ((abstractC7737p5.f31627o & 1024) != 0) {
                                                        i10++;
                                                        if (i10 == 1) {
                                                            abstractC7737p4 = abstractC7737p5;
                                                        } else {
                                                            if (c5707d2 == null) {
                                                                c5707d2 = new C5707d(new AbstractC7737p[16]);
                                                            }
                                                            if (abstractC7737p4 != null) {
                                                                c5707d2.m9502b(abstractC7737p4);
                                                                abstractC7737p4 = null;
                                                            }
                                                            c5707d2.m9502b(abstractC7737p5);
                                                        }
                                                    }
                                                }
                                                if (i10 == 1) {
                                                }
                                            }
                                            abstractC7737p4 = AbstractC1382g.m3003d(c5707d2);
                                        }
                                    } else {
                                        abstractC7737p4 = abstractC7737p4.f31630r;
                                    }
                                }
                            }
                        }
                    } else {
                        C10246e c10246e = ((C6094b) ((C1660z) AbstractC1382g.m3017r(interfaceC10254m)).getFocusOwner()).f24519g;
                        c10246e.m16364b(c10246e.f43694e, interfaceC10254m);
                    }
                }
            }
            if ((i8 & 4096) == 0 || !(abstractC7737p instanceof InterfaceC10244c)) {
                return;
            }
            InterfaceC10244c interfaceC10244c = (InterfaceC10244c) abstractC7737p;
            C10246e c10246e2 = ((C6094b) ((C1660z) AbstractC1382g.m3017r(interfaceC10244c)).getFocusOwner()).f24519g;
            c10246e2.m16364b(c10246e2.f43693d, interfaceC10244c);
        }
    }

    /* renamed from: d */
    public static final void m3063d(AbstractC7737p abstractC7737p) {
        if (abstractC7737p.f31637y) {
            m3061b(abstractC7737p, -1, 0);
        } else {
            AbstractC5779a.m9577U("autoInvalidateUpdatedNode called on unattached node");
            throw null;
        }
    }

    /* renamed from: e */
    public static final int m3064e(InterfaceC7736o interfaceC7736o) {
        int i8 = interfaceC7736o instanceof InterfaceC1044u ? 3 : 1;
        if (interfaceC7736o instanceof InterfaceC10104h) {
            i8 |= 4;
        }
        if (interfaceC7736o instanceof InterfaceC3224l) {
            i8 |= 8;
        }
        if (interfaceC7736o instanceof InterfaceC0270A) {
            i8 |= 16;
        }
        if ((interfaceC7736o instanceof InterfaceC1178c) || (interfaceC7736o instanceof InterfaceC1181f)) {
            i8 |= 32;
        }
        if (interfaceC7736o instanceof C0675d) {
            i8 |= 256;
        }
        return interfaceC7736o instanceof InterfaceC1004Q ? i8 | 64 : i8;
    }

    /* renamed from: f */
    public static final int m3065f(AbstractC7737p abstractC7737p) {
        int i8 = abstractC7737p.f31627o;
        if (i8 != 0) {
            return i8;
        }
        Class<?> cls = abstractC7737p.getClass();
        C10843w c10843w = f4879a;
        int m17449c = c10843w.m17449c(cls);
        if (m17449c >= 0) {
            return c10843w.f46106c[m17449c];
        }
        int i9 = abstractC7737p instanceof InterfaceC1418y ? 3 : 1;
        if (abstractC7737p instanceof InterfaceC1400p) {
            i9 |= 4;
        }
        if (abstractC7737p instanceof InterfaceC1409t0) {
            i9 |= 8;
        }
        if (abstractC7737p instanceof InterfaceC1405r0) {
            i9 |= 16;
        }
        if (abstractC7737p instanceof InterfaceC1180e) {
            i9 |= 32;
        }
        if (abstractC7737p instanceof InterfaceC1401p0) {
            i9 |= 64;
        }
        if (abstractC7737p instanceof InterfaceC1416x) {
            i9 |= 128;
        }
        if (abstractC7737p instanceof InterfaceC1402q) {
            i9 |= 256;
        }
        if (abstractC7737p instanceof C10263v) {
            i9 |= 1024;
        }
        if (abstractC7737p instanceof InterfaceC10254m) {
            i9 |= 2048;
        }
        if (abstractC7737p instanceof InterfaceC10244c) {
            i9 |= 4096;
        }
        if (abstractC7737p instanceof InterfaceC12296d) {
            i9 |= 8192;
        }
        if (abstractC7737p instanceof C0519a) {
            i9 |= 16384;
        }
        if (abstractC7737p instanceof InterfaceC1394m) {
            i9 |= 32768;
        }
        if (abstractC7737p instanceof InterfaceC1415w0) {
            i9 |= 262144;
        }
        c10843w.m17453g(i9, cls);
        return i9;
    }

    /* renamed from: g */
    public static final int m3066g(AbstractC7737p abstractC7737p) {
        if (!(abstractC7737p instanceof AbstractC1398o)) {
            return m3065f(abstractC7737p);
        }
        AbstractC1398o abstractC1398o = (AbstractC1398o) abstractC7737p;
        int i8 = abstractC1398o.f4901z;
        for (AbstractC7737p abstractC7737p2 = abstractC1398o.f4900A; abstractC7737p2 != null; abstractC7737p2 = abstractC7737p2.f31630r) {
            i8 |= m3066g(abstractC7737p2);
        }
        return i8;
    }

    /* renamed from: h */
    public static final boolean m3067h(int i8) {
        return (i8 & 128) != 0;
    }
}
