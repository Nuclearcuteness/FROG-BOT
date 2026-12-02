package p004A3;

import android.graphics.Canvas;
import java.util.List;
import p008B.C0243m0;
import p008B.C0245n0;
import p041E6.C0900B;
import p041E6.C0907f;
import p044F0.AbstractC1006T;
import p044F0.AbstractC1007U;
import p044F0.InterfaceC0999L;
import p062H0.AbstractC1382g;
import p062H0.C1351G;
import p062H0.EnumC1413v0;
import p062H0.InterfaceC1415w0;
import p070I0.C1660z;
import p070I0.ViewOnDragListenerC1531C0;
import p078J.C1798C;
import p078J.C1825P0;
import p078J.C1832T0;
import p078J.C1860h0;
import p078J.C1864j0;
import p078J.C1882s0;
import p095L.C2770w;
import p137Q0.AbstractC3632m;
import p137Q0.C3608D;
import p137Q0.C3612H;
import p137Q0.C3613I;
import p137Q0.C3614J;
import p137Q0.C3616L;
import p137Q0.C3623d;
import p137Q0.C3625f;
import p137Q0.C3634o;
import p162T.C4221B2;
import p162T.C4366h1;
import p162T.C4371i1;
import p170U.C4634u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5147m;
import p188W.C5130d0;
import p188W.InterfaceC5122Z;
import p189W0.C5176B;
import p189W0.C5179E;
import p189W0.C5183I;
import p189W0.InterfaceC5207u;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p195W6.C5457x;
import p207Y0.AbstractC5718i;
import p213Y6.AbstractC5779a;
import p235b1.C6308j;
import p235b1.C6310l;
import p235b1.InterfaceC6311m;
import p244c1.AbstractC6463r;
import p244c1.C6454i;
import p247c4.AbstractC6513v;
import p269f1.AbstractC7080g;
import p277g0.C7365r;
import p293h7.AbstractC7635F;
import p324l0.C9552c;
import p333m0.AbstractC10102f;
import p333m0.AbstractC10108l;
import p340m7.C10207e;
import p350o0.C10334d;
import p359p0.AbstractC10526e;
import p359p0.AbstractC10543s;
import p359p0.C10519a0;
import p359p0.C10529f0;
import p359p0.C10533i;
import p359p0.C10548x;
import p359p0.InterfaceC10545u;
import p377r0.AbstractC10743e;
import p377r0.C10745g;
import p377r0.InterfaceC10742d;
import p399u.C11160N;
import p399u.C11161O;
import p399u.C11167V;
import p399u.EnumC11149C;
import p432y.EnumC11999d0;
import p445z3.C12391m;

/* renamed from: A3.m */
/* loaded from: classes3.dex */
public final class C0139m extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f519n;

    /* renamed from: o */
    public final /* synthetic */ Object f520o;

    /* renamed from: p */
    public final /* synthetic */ Object f521p;

    /* renamed from: q */
    public final /* synthetic */ Object f522q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0139m(Object obj, Object obj2, Object obj3, int i8) {
        super(1);
        this.f519n = i8;
        this.f520o = obj;
        this.f521p = obj2;
        this.f522q = obj3;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C3614J mo6750a;
        C3614J mo6750a2;
        C3614J mo6750a3;
        switch (this.f519n) {
            case 0:
                C12391m c12391m = (C12391m) this.f521p;
                C7365r c7365r = (C7365r) this.f520o;
                c7365r.add(c12391m);
                return new C0138l((C0148v) this.f522q, c12391m, c7365r);
            case 1:
                AbstractC1006T abstractC1006T = (AbstractC1006T) obj;
                C0243m0 c0243m0 = (C0243m0) this.f520o;
                boolean z8 = c0243m0.f818B;
                InterfaceC0999L interfaceC0999L = (InterfaceC0999L) this.f522q;
                AbstractC1007U abstractC1007U = (AbstractC1007U) this.f521p;
                if (z8) {
                    AbstractC1006T.m2110f(interfaceC0999L.mo611N(c0243m0.f819z), interfaceC0999L.mo611N(c0243m0.f817A), abstractC1006T, abstractC1007U);
                } else {
                    AbstractC1006T.m2108d(interfaceC0999L.mo611N(c0243m0.f819z), interfaceC0999L.mo611N(c0243m0.f817A), abstractC1006T, abstractC1007U);
                }
                return C0900B.f3255a;
            case 2:
                AbstractC1006T abstractC1006T2 = (AbstractC1006T) obj;
                C0245n0 c0245n0 = (C0245n0) this.f520o;
                long j8 = ((C6454i) c0245n0.f822z.mo350c((InterfaceC0999L) this.f521p)).f25992a;
                boolean z9 = c0245n0.f821A;
                AbstractC1007U abstractC1007U2 = (AbstractC1007U) this.f522q;
                if (z9) {
                    AbstractC1006T.m2111g((int) (j8 >> 32), (int) (j8 & 4294967295L), abstractC1006T2, abstractC1007U2);
                } else {
                    AbstractC1006T.m2113i(abstractC1006T2, abstractC1007U2, (int) (j8 >> 32), (int) (j8 & 4294967295L), null, 12);
                }
                return C0900B.f3255a;
            case 3:
                C5176B c5176b = (C5176B) obj;
                ((InterfaceC5122Z) this.f521p).setValue(c5176b);
                InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) this.f522q;
                boolean m9023c = AbstractC5444k.m9023c((String) interfaceC5122Z.getValue(), c5176b.f20867a.f13147m);
                C3625f c3625f = c5176b.f20867a;
                interfaceC5122Z.setValue(c3625f.f13147m);
                if (!m9023c) {
                    ((InterfaceC5042c) this.f520o).mo350c(c3625f.f13147m);
                }
                return C0900B.f3255a;
            case 4:
                InterfaceC10742d interfaceC10742d = (InterfaceC10742d) obj;
                C1860h0 c1860h0 = (C1860h0) this.f520o;
                C1825P0 m3921d = c1860h0.m3921d();
                if (m3921d != null) {
                    InterfaceC10545u m11306w = interfaceC10742d.mo2890C().m11306w();
                    long j9 = ((C3616L) c1860h0.f6665x.getValue()).f13121a;
                    long j10 = ((C3616L) c1860h0.f6666y.getValue()).f13121a;
                    long j11 = c1860h0.f6664w;
                    boolean m6717b = C3616L.m6717b(j9);
                    InterfaceC5207u interfaceC5207u = (InterfaceC5207u) this.f522q;
                    C3613I c3613i = m3921d.f6542a;
                    C10533i c10533i = c1860h0.f6663v;
                    C3612H c3612h = c3613i.f13105a;
                    if (!m6717b) {
                        c10533i.m17035e(j11);
                        int mo3886e = interfaceC5207u.mo3886e(C3616L.m6720e(j9));
                        int mo3886e2 = interfaceC5207u.mo3886e(C3616L.m6719d(j9));
                        if (mo3886e != mo3886e2) {
                            m11306w.mo17018t(c3613i.m6708k(mo3886e, mo3886e2), c10533i);
                        }
                    } else if (C3616L.m6717b(j10)) {
                        long j12 = ((C5176B) this.f521p).f20868b;
                        if (!C3616L.m6717b(j12)) {
                            c10533i.m17035e(j11);
                            int mo3886e3 = interfaceC5207u.mo3886e(C3616L.m6720e(j12));
                            int mo3886e4 = interfaceC5207u.mo3886e(C3616L.m6719d(j12));
                            if (mo3886e3 != mo3886e4) {
                                m11306w.mo17018t(c3613i.m6708k(mo3886e3, mo3886e4), c10533i);
                            }
                        }
                    } else {
                        long m6725b = c3612h.f13096b.m6725b();
                        C10548x c10548x = new C10548x(m6725b);
                        if (m6725b == 16) {
                            c10548x = null;
                        }
                        long j13 = c10548x != null ? c10548x.f44723a : C10548x.f44714b;
                        c10533i.m17035e(C10548x.m17061c(C10548x.m17063e(j13) * 0.2f, j13));
                        int mo3886e5 = interfaceC5207u.mo3886e(C3616L.m6720e(j10));
                        int mo3886e6 = interfaceC5207u.mo3886e(C3616L.m6719d(j10));
                        if (mo3886e5 != mo3886e6) {
                            m11306w.mo17018t(c3613i.m6708k(mo3886e5, mo3886e6), c10533i);
                        }
                    }
                    boolean z10 = c3613i.m6701d() && c3612h.f13100f != 3;
                    if (z10) {
                        long j14 = c3613i.f13107c;
                        C10334d m16111N = AbstractC10108l.m16111N(0L, AbstractC10102f.m16043J((int) (j14 >> 32), (int) (j14 & 4294967295L)));
                        m11306w.mo17011m();
                        m11306w.mo16999a(m16111N);
                    }
                    C3608D c3608d = c3612h.f13096b.f13123a;
                    C6308j c6308j = c3608d.f13084m;
                    InterfaceC6311m interfaceC6311m = c3608d.f13072a;
                    if (c6308j == null) {
                        c6308j = C6308j.f25491b;
                    }
                    C6308j c6308j2 = c6308j;
                    C10519a0 c10519a0 = c3608d.f13085n;
                    if (c10519a0 == null) {
                        c10519a0 = C10519a0.f44660d;
                    }
                    C10519a0 c10519a02 = c10519a0;
                    AbstractC10743e abstractC10743e = c3608d.f13087p;
                    if (abstractC10743e == null) {
                        abstractC10743e = C10745g.f45705a;
                    }
                    AbstractC10743e abstractC10743e2 = abstractC10743e;
                    try {
                        AbstractC10543s mo10875e = interfaceC6311m.mo10875e();
                        C6310l c6310l = C6310l.f25496a;
                        C3634o c3634o = c3613i.f13106b;
                        if (mo10875e != null) {
                            AbstractC5718i.m9524a(c3634o, m11306w, mo10875e, interfaceC6311m != c6310l ? interfaceC6311m.mo10871a() : 1.0f, c10519a02, c6308j2, abstractC10743e2);
                        } else {
                            C3634o.m6753g(c3634o, m11306w, interfaceC6311m != c6310l ? interfaceC6311m.mo10872b() : C10548x.f44714b, c10519a02, c6308j2, abstractC10743e2);
                        }
                        if (z10) {
                            m11306w.mo17009k();
                        }
                    } catch (Throwable th) {
                        if (z10) {
                            m11306w.mo17009k();
                        }
                        throw th;
                    }
                }
                return C0900B.f3255a;
            case 5:
                C5183I c5183i = (C5183I) ((C5457x) this.f522q).f22113m;
                C5176B m5050h = ((C2770w) this.f520o).m5050h((List) obj);
                if (c5183i != null) {
                    c5183i.m8672a(null, m5050h);
                }
                ((C1798C) this.f521p).mo350c(m5050h);
                return C0900B.f3255a;
            case 6:
                C1882s0 c1882s0 = (C1882s0) obj;
                C3623d c3623d = (C3623d) this.f521p;
                Object obj2 = c3623d.f13143a;
                C3614J mo6750a4 = ((AbstractC3632m) obj2).mo6750a();
                C3608D c3608d2 = null;
                C3608D c3608d3 = mo6750a4 != null ? mo6750a4.f13111a : null;
                C5130d0 c5130d0 = ((C1864j0) this.f522q).f6688a;
                C3608D c3608d4 = (!((c5130d0.m8389f() & 1) != 0) || (mo6750a3 = ((AbstractC3632m) obj2).mo6750a()) == null) ? null : mo6750a3.f13112b;
                ((C1832T0) this.f520o).getClass();
                if (c3608d3 != null) {
                    c3608d4 = c3608d3.m6694c(c3608d4);
                }
                C3608D c3608d5 = ((c5130d0.m8389f() & 2) == 0 || (mo6750a2 = ((AbstractC3632m) obj2).mo6750a()) == null) ? null : mo6750a2.f13113c;
                if (c3608d4 != null) {
                    c3608d5 = c3608d4.m6694c(c3608d5);
                }
                if ((c5130d0.m8389f() & 4) != 0 && (mo6750a = ((AbstractC3632m) obj2).mo6750a()) != null) {
                    c3608d2 = mo6750a.f13114d;
                }
                if (c3608d5 != null) {
                    c3608d2 = c3608d5.m6694c(c3608d2);
                }
                if (c3608d2 != null) {
                    c1882s0.f6783a.m6738a(c3608d2, c3623d.f13144b, c3623d.f13145c);
                }
                return C0900B.f3255a;
            case 7:
                float floatValue = ((Number) obj).floatValue();
                C4221B2 c4221b2 = (C4221B2) this.f521p;
                AbstractC7635F.m13243x((C10207e) this.f520o, null, null, new C4371i1(c4221b2, floatValue, null), 3).mo13205q(new C4366h1(c4221b2, (InterfaceC5040a) this.f522q, 1));
                return C0900B.f3255a;
            case 8:
                AbstractC1006T abstractC1006T3 = (AbstractC1006T) obj;
                boolean mo1535t = ((InterfaceC0999L) this.f520o).mo1535t();
                C4634u c4634u = (C4634u) this.f521p;
                float m7668d = mo1535t ? c4634u.f17967z.m7678d().m7668d(c4634u.f17967z.f17956h.getValue()) : c4634u.f17967z.m7680f();
                EnumC11999d0 enumC11999d0 = c4634u.f17965B;
                float f8 = enumC11999d0 == EnumC11999d0.f50657n ? m7668d : 0.0f;
                if (enumC11999d0 != EnumC11999d0.f50656m) {
                    m7668d = 0.0f;
                }
                AbstractC1006T.m2108d(AbstractC5779a.m9570M(f8), AbstractC5779a.m9570M(m7668d), abstractC1006T3, (AbstractC1007U) this.f522q);
                return C0900B.f3255a;
            case 9:
                InterfaceC10545u m11306w2 = ((InterfaceC10742d) obj).mo2890C().m11306w();
                AbstractC7080g abstractC7080g = (AbstractC7080g) this.f520o;
                if (abstractC7080g.getView().getVisibility() != 8) {
                    abstractC7080g.f28462G = true;
                    C1660z c1660z = ((C1351G) this.f521p).f4673v;
                    if (!AbstractC5147m.m8426E(c1660z)) {
                        c1660z = null;
                    }
                    if (c1660z != null) {
                        Canvas m17021b = AbstractC10526e.m17021b(m11306w2);
                        c1660z.getAndroidViewsHandler$ui_release().getClass();
                        ((AbstractC7080g) this.f522q).draw(m17021b);
                    }
                    abstractC7080g.f28462G = false;
                }
                return C0900B.f3255a;
            case 10:
                InterfaceC1415w0 interfaceC1415w0 = (InterfaceC1415w0) obj;
                C9552c c9552c = (C9552c) interfaceC1415w0;
                if (!((ViewOnDragListenerC1531C0) ((C1660z) AbstractC1382g.m3017r((C9552c) this.f521p)).getDragAndDropManager()).f5383b.contains(c9552c) || !AbstractC6463r.m11199s(c9552c, AbstractC6513v.m11398C((C5179E) this.f522q))) {
                    return EnumC1413v0.f4926m;
                }
                ((C5457x) this.f520o).f22113m = interfaceC1415w0;
                return EnumC1413v0.f4928o;
            default:
                int ordinal = ((EnumC11149C) obj).ordinal();
                C10529f0 c10529f0 = null;
                C11160N c11160n = (C11160N) this.f521p;
                C11161O c11161o = (C11161O) this.f522q;
                if (ordinal == 0) {
                    C11167V c11167v = c11160n.f47501a.f47571d;
                    if (c11167v != null) {
                        c10529f0 = new C10529f0(c11167v.f47513b);
                    } else {
                        C11167V c11167v2 = c11161o.f47504a.f47571d;
                        if (c11167v2 != null) {
                            c10529f0 = new C10529f0(c11167v2.f47513b);
                        }
                    }
                } else if (ordinal == 1) {
                    c10529f0 = (C10529f0) this.f520o;
                } else {
                    if (ordinal != 2) {
                        throw new C0907f();
                    }
                    C11167V c11167v3 = c11161o.f47504a.f47571d;
                    if (c11167v3 != null) {
                        c10529f0 = new C10529f0(c11167v3.f47513b);
                    } else {
                        C11167V c11167v4 = c11160n.f47501a.f47571d;
                        if (c11167v4 != null) {
                            c10529f0 = new C10529f0(c11167v4.f47513b);
                        }
                    }
                }
                return new C10529f0(c10529f0 != null ? c10529f0.f44685a : C10529f0.f44683b);
        }
    }
}
