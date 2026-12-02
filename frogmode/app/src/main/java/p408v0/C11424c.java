package p408v0;

import android.graphics.Bitmap;
import android.graphics.PorterDuffColorFilter;
import android.os.Build;
import android.os.Bundle;
import p004A3.C0113E;
import p009B0.C0307x;
import p041E6.C0900B;
import p041E6.C0907f;
import p041E6.C0925x;
import p044F0.InterfaceC1041r;
import p129P.AbstractC3487a;
import p137Q0.C3633n;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5147m;
import p188W.C5130d0;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p195W6.C5457x;
import p244c1.C6450e;
import p244c1.EnumC6458m;
import p244c1.InterfaceC6447b;
import p247c4.C6491A;
import p316k1.AbstractC8970b;
import p329l5.C9631E6;
import p333m0.AbstractC10102f;
import p333m0.C10101e;
import p349o.AbstractC10303E;
import p350o0.C10333c;
import p350o0.C10334d;
import p350o0.C10335e;
import p350o0.C10336f;
import p359p0.AbstractC10510S;
import p359p0.AbstractC10513V;
import p359p0.AbstractC10543s;
import p359p0.C10504L;
import p359p0.C10507O;
import p359p0.C10508P;
import p359p0.C10509Q;
import p359p0.C10524d;
import p359p0.C10525d0;
import p359p0.C10532h;
import p359p0.C10535k;
import p359p0.C10539o;
import p359p0.C10540p;
import p359p0.C10548x;
import p359p0.InterfaceC10511T;
import p359p0.InterfaceC10545u;
import p377r0.C10739a;
import p377r0.C10740b;
import p377r0.C10745g;
import p377r0.C10746h;
import p415w.C11633D0;
import p415w.C11690r;
import p415w.C11692s;
import p415w.C11694t;
import p415w.C11696u;
import p415w.C11698v;
import p432y.C11943C0;
import p432y.C11959K0;
import p443z1.C12309L;
import p443z1.C12316T;
import p443z1.C12319W;
import p445z3.C12400v;

/* renamed from: v0.c */
/* loaded from: classes.dex */
public final class C11424c extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f48489n;

    /* renamed from: o */
    public final /* synthetic */ Object f48490o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C11424c(int i8, Object obj) {
        super(1);
        this.f48489n = i8;
        this.f48490o = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:70:0x0267, code lost:
    
        if (r5 != false) goto L89;
     */
    /* JADX WARN: Removed duplicated region for block: B:73:0x028a  */
    /* JADX WARN: Type inference failed for: r2v2, types: [V6.c, W6.l] */
    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo350c(Object obj) {
        C10539o c10539o;
        int i8;
        boolean z8;
        AbstractC10543s abstractC10543s;
        C10740b c10740b;
        float f8;
        float f9;
        C6491A c6491a;
        long m11270B;
        switch (this.f48489n) {
            case 0:
                AbstractC11414D abstractC11414D = (AbstractC11414D) obj;
                C11425d c11425d = (C11425d) this.f48490o;
                c11425d.m18649g(abstractC11414D);
                ?? r22 = c11425d.f48498i;
                if (r22 != 0) {
                    r22.mo350c(abstractC11414D);
                }
                return C0900B.f3255a;
            case 1:
                C10101e c10101e = (C10101e) obj;
                C11698v c11698v = (C11698v) this.f48490o;
                if (c10101e.mo615b() * c11698v.f49523C < 0.0f || C10336f.m16554d(c10101e.f43267m.mo2995c()) <= 0.0f) {
                    return c10101e.m16032a(C11692s.f49506o);
                }
                float f10 = 2;
                float min = Math.min(C6450e.m11067b(c11698v.f49523C, 0.0f) ? 1.0f : (float) Math.ceil(c10101e.mo615b() * c11698v.f49523C), (float) Math.ceil(C10336f.m16554d(c10101e.f43267m.mo2995c()) / f10));
                float f11 = min / f10;
                long m16042I = AbstractC10102f.m16042I(f11, f11);
                long m16043J = AbstractC10102f.m16043J(C10336f.m16555e(c10101e.f43267m.mo2995c()) - min, C10336f.m16552b(c10101e.f43267m.mo2995c()) - min);
                float f12 = min * f10;
                boolean z9 = f12 > C10336f.m16554d(c10101e.f43267m.mo2995c());
                AbstractC10510S mo1084x = c11698v.f49525E.mo1084x(c10101e.f43267m.mo2995c(), c10101e.f43267m.getLayoutDirection(), c10101e);
                if (!(mo1084x instanceof C10507O)) {
                    if (!(mo1084x instanceof C10509Q)) {
                        boolean z10 = z9;
                        if (!(mo1084x instanceof C10508P)) {
                            throw new C0907f();
                        }
                        AbstractC10543s abstractC10543s2 = c11698v.f49524D;
                        if (z10) {
                            m16042I = 0;
                        }
                        long j8 = m16042I;
                        if (z10) {
                            m16043J = c10101e.f43267m.mo2995c();
                        }
                        return c10101e.m16032a(new C11694t(abstractC10543s2, j8, m16043J, z10 ? C10745g.f45705a : new C10746h(min, 0.0f, 0, 0, 30)));
                    }
                    AbstractC10543s abstractC10543s3 = c11698v.f49524D;
                    C10509Q c10509q = (C10509Q) mo1084x;
                    boolean m15008I = AbstractC8970b.m15008I(c10509q.f44624a);
                    C10335e c10335e = c10509q.f44624a;
                    if (m15008I) {
                        return c10101e.m16032a(new C11696u(z9, abstractC10543s3, c10335e.f44143e, f11, min, m16042I, m16043J, new C10746h(min, 0.0f, 0, 0, 30)));
                    }
                    boolean z11 = z9;
                    if (c11698v.f49522B == null) {
                        c11698v.f49522B = new C11690r();
                    }
                    C11690r c11690r = c11698v.f49522B;
                    AbstractC5444k.m9025e(c11690r);
                    C10535k c10535k = c11690r.f49504d;
                    C10535k c10535k2 = c10535k;
                    if (c10535k == null) {
                        C10535k m16899i = AbstractC10513V.m16899i();
                        c11690r.f49504d = m16899i;
                        c10535k2 = m16899i;
                    }
                    c10535k2.m17048f();
                    AbstractC10303E.m16450d(c10535k2, c10335e);
                    if (!z11) {
                        InterfaceC10511T m16899i2 = AbstractC10513V.m16899i();
                        AbstractC10303E.m16450d(m16899i2, new C10335e(min, min, c10335e.m16550b() - min, c10335e.m16549a() - min, AbstractC10102f.m16033A0(min, c10335e.f44143e), AbstractC10102f.m16033A0(min, c10335e.f44144f), AbstractC10102f.m16033A0(min, c10335e.f44145g), AbstractC10102f.m16033A0(min, c10335e.f44146h)));
                        c10535k2.m17047e(c10535k2, m16899i2, 0);
                    }
                    return c10101e.m16032a(new C0113E(c10535k2, 26, abstractC10543s3));
                }
                AbstractC10543s abstractC10543s4 = c11698v.f49524D;
                C10507O c10507o = (C10507O) mo1084x;
                if (z9) {
                    return c10101e.m16032a(new C9631E6(c10507o, 23, abstractC10543s4));
                }
                if (abstractC10543s4 instanceof C10525d0) {
                    long j9 = ((C10525d0) abstractC10543s4).f44680a;
                    c10539o = new C10539o(j9, 5, Build.VERSION.SDK_INT >= 29 ? C10540p.f44706a.m17056a(j9, 5) : new PorterDuffColorFilter(AbstractC10513V.m16884E(j9), AbstractC10513V.m16886G(5)));
                    i8 = 1;
                } else {
                    c10539o = null;
                    i8 = 0;
                }
                C10334d m17044b = c10507o.f44622a.m17044b();
                if (c11698v.f49522B == null) {
                    c11698v.f49522B = new C11690r();
                }
                C11690r c11690r2 = c11698v.f49522B;
                AbstractC5444k.m9025e(c11690r2);
                C10535k c10535k3 = c11690r2.f49504d;
                C10535k c10535k4 = c10535k3;
                if (c10535k3 == null) {
                    C10535k m16899i3 = AbstractC10513V.m16899i();
                    c11690r2.f49504d = m16899i3;
                    c10535k4 = m16899i3;
                }
                c10535k4.m17048f();
                AbstractC10303E.m16449c(c10535k4, m17044b);
                c10535k4.m17047e(c10535k4, c10507o.f44622a, 0);
                C5457x c5457x = new C5457x();
                long m6332g = AbstractC3487a.m6332g((int) Math.ceil(m17044b.m16543d()), (int) Math.ceil(m17044b.m16542c()));
                C11690r c11690r3 = c11698v.f49522B;
                AbstractC5444k.m9025e(c11690r3);
                C10532h c10532h = c11690r3.f49501a;
                C10524d c10524d = c11690r3.f49502b;
                C10504L c10504l = c10532h != null ? new C10504L(c10532h.m17030a()) : null;
                try {
                    try {
                        if (c10504l == null || c10504l.f44616a != 0) {
                            C10504L c10504l2 = c10532h != null ? new C10504L(c10532h.m17030a()) : null;
                            if (!AbstractC5147m.m8426E(c10504l2) || i8 != c10504l2.f44616a) {
                                z8 = false;
                                if (c10532h != null || c10524d == null) {
                                    abstractC10543s = abstractC10543s4;
                                } else {
                                    float m16555e = C10336f.m16555e(c10101e.f43267m.mo2995c());
                                    abstractC10543s = abstractC10543s4;
                                    Bitmap bitmap = c10532h.f44691a;
                                    if (m16555e <= bitmap.getWidth()) {
                                        if (C10336f.m16552b(c10101e.f43267m.mo2995c()) <= bitmap.getHeight()) {
                                        }
                                    }
                                }
                                c10532h = AbstractC10513V.m16897g((int) (m6332g >> 32), (int) (4294967295L & m6332g), i8, 24);
                                c11690r3.f49501a = c10532h;
                                c10524d = AbstractC10513V.m16891a(c10532h);
                                c11690r3.f49502b = c10524d;
                                c10740b = c11690r3.f49503c;
                                if (c10740b == null) {
                                    c10740b = new C10740b();
                                    c11690r3.f49503c = c10740b;
                                }
                                C10539o c10539o2 = c10539o;
                                long m6335h0 = AbstractC3487a.m6335h0(m6332g);
                                EnumC6458m layoutDirection = c10101e.f43267m.getLayoutDirection();
                                C10739a c10739a = c10740b.f45700m;
                                C10740b c10740b2 = c10740b;
                                InterfaceC6447b interfaceC6447b = c10739a.f45696a;
                                EnumC6458m enumC6458m = c10739a.f45697b;
                                C10535k c10535k5 = c10535k4;
                                InterfaceC10545u interfaceC10545u = c10739a.f45698c;
                                long j10 = c10739a.f45699d;
                                c10739a.f45696a = c10101e;
                                c10739a.f45697b = layoutDirection;
                                c10739a.f45698c = c10524d;
                                c10739a.f45699d = m6335h0;
                                c10524d.mo17011m();
                                AbstractC10303E.m16458l(c10740b2, C10548x.f44714b, 0L, m6335h0, 0.0f, null, 0, 58);
                                f8 = -m17044b.f44135a;
                                f9 = -m17044b.f44136b;
                                C10524d c10524d2 = c10524d;
                                c6491a = c10740b2.f45701n;
                                ((C0307x) c6491a.f26214n).m724P(f8, f9);
                                AbstractC10543s abstractC10543s5 = abstractC10543s;
                                AbstractC10303E.m16455i(c10740b2, c10507o.f44622a, abstractC10543s5, 0.0f, new C10746h(f12, 0.0f, 0, 0, 30), 52);
                                float f13 = 1;
                                float m16555e2 = (C10336f.m16555e(c6491a.m11270B()) + f13) / C10336f.m16555e(c6491a.m11270B());
                                float m16552b = (C10336f.m16552b(c6491a.m11270B()) + f13) / C10336f.m16552b(c6491a.m11270B());
                                long mo2898R = c10740b2.mo2898R();
                                m11270B = c6491a.m11270B();
                                c6491a.m11306w().mo17011m();
                                C10532h c10532h2 = c10532h;
                                ((C0307x) c6491a.f26214n).m722N(m16555e2, m16552b, mo2898R);
                                AbstractC10303E.m16455i(c10740b2, c10535k5, abstractC10543s5, 0.0f, null, 28);
                                ((C0307x) c6491a.f26214n).m724P(-f8, -f9);
                                c10524d2.mo17009k();
                                c10739a.f45696a = interfaceC6447b;
                                c10739a.f45697b = enumC6458m;
                                c10739a.f45698c = interfaceC10545u;
                                c10739a.f45699d = j10;
                                c10532h2.f44691a.prepareToDraw();
                                c5457x.f22113m = c10532h2;
                                return c10101e.m16032a(new C3633n(m17044b, c5457x, m6332g, c10539o2));
                            }
                        }
                        ((C0307x) c6491a.f26214n).m722N(m16555e2, m16552b, mo2898R);
                        AbstractC10303E.m16455i(c10740b2, c10535k5, abstractC10543s5, 0.0f, null, 28);
                        ((C0307x) c6491a.f26214n).m724P(-f8, -f9);
                        c10524d2.mo17009k();
                        c10739a.f45696a = interfaceC6447b;
                        c10739a.f45697b = enumC6458m;
                        c10739a.f45698c = interfaceC10545u;
                        c10739a.f45699d = j10;
                        c10532h2.f44691a.prepareToDraw();
                        c5457x.f22113m = c10532h2;
                        return c10101e.m16032a(new C3633n(m17044b, c5457x, m6332g, c10539o2));
                    } finally {
                        c6491a.m11306w().mo17009k();
                        c6491a.m11287X(m11270B);
                    }
                    AbstractC10543s abstractC10543s52 = abstractC10543s;
                    AbstractC10303E.m16455i(c10740b2, c10507o.f44622a, abstractC10543s52, 0.0f, new C10746h(f12, 0.0f, 0, 0, 30), 52);
                    float f132 = 1;
                    float m16555e22 = (C10336f.m16555e(c6491a.m11270B()) + f132) / C10336f.m16555e(c6491a.m11270B());
                    float m16552b2 = (C10336f.m16552b(c6491a.m11270B()) + f132) / C10336f.m16552b(c6491a.m11270B());
                    long mo2898R2 = c10740b2.mo2898R();
                    m11270B = c6491a.m11270B();
                    c6491a.m11306w().mo17011m();
                    C10532h c10532h22 = c10532h;
                } catch (Throwable th) {
                    ((C0307x) c6491a.f26214n).m724P(-f8, -f9);
                    throw th;
                }
                z8 = true;
                if (c10532h != null) {
                }
                abstractC10543s = abstractC10543s4;
                c10532h = AbstractC10513V.m16897g((int) (m6332g >> 32), (int) (4294967295L & m6332g), i8, 24);
                c11690r3.f49501a = c10532h;
                c10524d = AbstractC10513V.m16891a(c10532h);
                c11690r3.f49502b = c10524d;
                c10740b = c11690r3.f49503c;
                if (c10740b == null) {
                }
                C10539o c10539o22 = c10539o;
                long m6335h02 = AbstractC3487a.m6335h0(m6332g);
                EnumC6458m layoutDirection2 = c10101e.f43267m.getLayoutDirection();
                C10739a c10739a2 = c10740b.f45700m;
                C10740b c10740b22 = c10740b;
                InterfaceC6447b interfaceC6447b2 = c10739a2.f45696a;
                EnumC6458m enumC6458m2 = c10739a2.f45697b;
                C10535k c10535k52 = c10535k4;
                InterfaceC10545u interfaceC10545u2 = c10739a2.f45698c;
                long j102 = c10739a2.f45699d;
                c10739a2.f45696a = c10101e;
                c10739a2.f45697b = layoutDirection2;
                c10739a2.f45698c = c10524d;
                c10739a2.f45699d = m6335h02;
                c10524d.mo17011m();
                AbstractC10303E.m16458l(c10740b22, C10548x.f44714b, 0L, m6335h02, 0.0f, null, 0, 58);
                f8 = -m17044b.f44135a;
                f9 = -m17044b.f44136b;
                C10524d c10524d22 = c10524d;
                c6491a = c10740b22.f45701n;
                ((C0307x) c6491a.f26214n).m724P(f8, f9);
                break;
            case 2:
                float floatValue = ((Number) obj).floatValue();
                C11633D0 c11633d0 = (C11633D0) this.f48490o;
                float m8389f = c11633d0.f49301a.m8389f() + floatValue + c11633d0.f49305e;
                float m6300D = AbstractC3487a.m6300D(m8389f, 0.0f, c11633d0.f49304d.m8389f());
                boolean z12 = m8389f == m6300D;
                C5130d0 c5130d0 = c11633d0.f49301a;
                float m8389f2 = m6300D - c5130d0.m8389f();
                int round = Math.round(m8389f2);
                c5130d0.m8390g(c5130d0.m8389f() + round);
                c11633d0.f49305e = m8389f2 - round;
                if (!z12) {
                    floatValue = m8389f2;
                }
                return Float.valueOf(floatValue);
            case 3:
                ((C11943C0) this.f48490o).f50459Q.f50738E = (InterfaceC1041r) obj;
                return C0900B.f3255a;
            case 4:
                long j11 = ((C10333c) obj).f44133a;
                C11959K0 c11959k0 = (C11959K0) this.f48490o;
                return new C10333c(C11959K0.m19190a(c11959k0, c11959k0.f50533h, j11, c11959k0.f50532g));
            case 5:
                Throwable th2 = (Throwable) obj;
                C12309L c12309l = (C12309L) this.f48490o;
                if (th2 != null) {
                    c12309l.f52025t.m19566c(new C12319W(th2));
                }
                if (c12309l.f52027v.f3276n != C0925x.f3290a) {
                    ((C12316T) c12309l.f52027v.getValue()).close();
                }
                return C0900B.f3255a;
            case 6:
                AbstractC5444k.m9028h((String) obj, "argName");
                return Boolean.valueOf(!((Bundle) this.f48490o).containsKey(r0));
            default:
                AbstractC5444k.m9028h((String) obj, "key");
                return Boolean.valueOf(!((C12400v) this.f48490o).m19643c().contains(r0));
        }
    }
}
