package p017C;

import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import p009B0.C0292i;
import p035E.C0666X;
import p035E.C0698o0;
import p041E6.C0900B;
import p043F.C0986y;
import p050F6.AbstractC1147p;
import p052G.C1174i;
import p062H0.AbstractC1383g0;
import p062H0.C1353I;
import p070I0.AbstractC1585a;
import p070I0.C1608h1;
import p070I0.ViewOnAttachStateChangeListenerC1530C;
import p090K3.C1992i;
import p129P.AbstractC3489c;
import p166T3.C4490F;
import p166T3.C4500a;
import p166T3.EnumC4493I;
import p174U3.AbstractC4748j;
import p174U3.AbstractC4759u;
import p174U3.C4743e;
import p174U3.C4754p;
import p174U3.C4757s;
import p174U3.C4762x;
import p174U3.InterfaceC4745g;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5046g;
import p188W.AbstractC5147m;
import p188W.C5083F;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p195W6.C5457x;
import p206Y.C5707d;
import p241b7.C6434f;
import p244c1.C6457l;
import p247c4.C6491A;
import p247c4.C6501j;
import p247c4.C6508q;
import p247c4.C6510s;
import p247c4.C6516y;
import p256d4.AbstractC6836c;
import p333m0.AbstractC10108l;
import p350o0.C10334d;
import p359p0.C10516Y;
import p359p0.InterfaceC10545u;
import p385s0.C10849c;
import p415w.C11688q;
import p432y.C12010h;
import p432y.C12019k;
import p432y.C12027m1;
import p432y.InterfaceC11998d;
import p449z7.C12480a;
import p449z7.C12490k;
import p449z7.C12502w;

/* renamed from: C.q */
/* loaded from: classes.dex */
public final class C0417q extends AbstractC5445l implements InterfaceC5040a {

    /* renamed from: n */
    public final /* synthetic */ int f1425n;

    /* renamed from: o */
    public final /* synthetic */ Object f1426o;

    /* renamed from: p */
    public final /* synthetic */ Object f1427p;

    /* renamed from: q */
    public final /* synthetic */ Object f1428q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0417q(C1174i c1174i, AbstractC1383g0 abstractC1383g0, InterfaceC5040a interfaceC5040a) {
        super(0);
        this.f1425n = 3;
        this.f1426o = c1174i;
        this.f1427p = abstractC1383g0;
        this.f1428q = (AbstractC5445l) interfaceC5040a;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005c  */
    /* JADX WARN: Type inference failed for: r4v7, types: [V6.a, W6.l] */
    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo15a() {
        C0900B c0900b = C0900B.f3255a;
        Object obj = this.f1427p;
        Object obj2 = this.f1428q;
        Object obj3 = this.f1426o;
        switch (this.f1425n) {
            case 0:
                C0412l c0412l = (C0412l) ((C5083F) obj3).getValue();
                C0396I c0396i = (C0396I) obj;
                return new C0415o(c0396i, c0412l, (C0404d) obj2, new C0698o0((C6434f) ((C0666X) c0396i.f1344d.f1006e).getValue(), c0412l));
            case 1:
                AbstractC4759u abstractC4759u = ((C12490k) obj3).f52672b;
                AbstractC5444k.m9025e(abstractC4759u);
                return abstractC4759u.mo4920w(((C12480a) obj2).f52631h.f52735d, ((C12502w) obj).m19767a());
            case 2:
                return new C0986y((InterfaceC5046g) ((InterfaceC5122Z) obj3).getValue(), (InterfaceC5042c) ((InterfaceC5122Z) obj).getValue(), ((Number) ((InterfaceC5040a) obj2).mo15a()).intValue());
            case 3:
                C1174i c1174i = (C1174i) obj3;
                C10334d m2387y0 = C1174i.m2387y0(c1174i, (AbstractC1383g0) obj, (AbstractC5445l) obj2);
                if (m2387y0 == null) {
                    return null;
                }
                C12019k c12019k = c1174i.f4006z;
                if (C6457l.m11147a(c12019k.f50741H, 0L)) {
                    throw new IllegalStateException("Expected BringIntoViewRequester to not be used before parents are placed.");
                }
                return m2387y0.m16548i(c12019k.m19215C0(m2387y0, c12019k.f50741H) ^ (-9223372034707292160L));
            case 4:
                C10516Y c10516y = AbstractC1383g0.f4852R;
                ((AbstractC1383g0) obj3).m3026E0((InterfaceC10545u) obj, (C10849c) obj2);
                return c0900b;
            case 5:
                AbstractC1585a abstractC1585a = (AbstractC1585a) obj3;
                abstractC1585a.removeOnAttachStateChangeListener((ViewOnAttachStateChangeListenerC1530C) obj);
                C1608h1 c1608h1 = (C1608h1) obj2;
                AbstractC5444k.m9028h(c1608h1, "listener");
                AbstractC10108l.m16128g0(abstractC1585a).f50226a.remove(c1608h1);
                return c0900b;
            case 6:
                String str = (String) obj;
                C4757s c4757s = (C4757s) obj3;
                C6516y mo10831v = c4757s.f18820c.mo10831v();
                ArrayList m11449k = mo10831v.m11449k(str);
                if (m11449k.size() > 1) {
                    throw new UnsupportedOperationException("Can't apply UPDATE policy to the chains of work.");
                }
                C6508q c6508q = (C6508q) AbstractC1147p.m2301M0(m11449k);
                C4490F c4490f = (C4490F) obj2;
                if (c6508q == null) {
                    AbstractC6836c.m12154a(new C4754p(c4757s, str, 2, AbstractC4759u.m7871M(c4490f)));
                } else {
                    String str2 = c6508q.f26253a;
                    C6510s m11448j = mo10831v.m11448j(str2);
                    if (m11448j == null) {
                        throw new IllegalStateException(AbstractC5147m.m8445p("WorkSpec with ", str2, ", that matches a name \"", str, "\", wasn't found"));
                    }
                    if (!m11448j.m11395d()) {
                        throw new UnsupportedOperationException("Can't update OneTimeWorker to Periodic Worker. Update operation must preserve worker's type.");
                    }
                    if (c6508q.f26254b == EnumC4493I.f17394r) {
                        mo10831v.m11441c(str2);
                        AbstractC6836c.m12154a(new C4754p(c4757s, str, 2, AbstractC4759u.m7871M(c4490f)));
                    } else {
                        final C6510s m11392b = C6510s.m11392b(c4490f.f17413b, c6508q.f26253a, null, null, null, 0, 0L, 0, 0, 0L, 0, 16777214);
                        C4743e c4743e = c4757s.f18823f;
                        AbstractC5444k.m9027g(c4743e, "processor");
                        final WorkDatabase workDatabase = c4757s.f18820c;
                        AbstractC5444k.m9027g(workDatabase, "workDatabase");
                        C4500a c4500a = c4757s.f18819b;
                        AbstractC5444k.m9027g(c4500a, "configuration");
                        final List list = c4757s.f18822e;
                        AbstractC5444k.m9027g(list, "schedulers");
                        C6516y mo10831v2 = workDatabase.mo10831v();
                        final String str3 = m11392b.f26274a;
                        final C6510s m11448j2 = mo10831v2.m11448j(str3);
                        if (m11448j2 == null) {
                            throw new IllegalArgumentException(AbstractC5147m.m8443n("Worker with ", str3, " doesn't exist"));
                        }
                        if (!m11448j2.f26275b.m7548a()) {
                            if (m11448j2.m11395d() ^ m11392b.m11395d()) {
                                C4762x c4762x = C4762x.f18838n;
                                StringBuilder sb = new StringBuilder("Can't update ");
                                sb.append((String) c4762x.mo350c(m11448j2));
                                sb.append(" Worker to ");
                                throw new UnsupportedOperationException(AbstractC5147m.m8448s(sb, (String) c4762x.mo350c(m11392b), " Worker. Update operation must preserve worker's type."));
                            }
                            final boolean m7837f = c4743e.m7837f(str3);
                            if (!m7837f) {
                                Iterator it = list.iterator();
                                while (it.hasNext()) {
                                    ((InterfaceC4745g) it.next()).mo7841b(str3);
                                }
                            }
                            final Set set = c4490f.f17414c;
                            workDatabase.m10826p(new Runnable() { // from class: U3.w
                                @Override // java.lang.Runnable
                                public final void run() {
                                    WorkDatabase workDatabase2 = WorkDatabase.this;
                                    C6516y mo10831v3 = workDatabase2.mo10831v();
                                    C6491A mo10832w = workDatabase2.mo10832w();
                                    C6510s c6510s = m11448j2;
                                    EnumC4493I enumC4493I = c6510s.f26275b;
                                    long j8 = c6510s.f26287n;
                                    int i8 = c6510s.f26293t + 1;
                                    long j9 = c6510s.f26294u;
                                    int i9 = c6510s.f26295v;
                                    C6510s c6510s2 = m11392b;
                                    C6510s m11392b2 = C6510s.m11392b(c6510s2, null, enumC4493I, null, null, c6510s.f26284k, j8, c6510s.f26292s, i8, j9, i9, 12835837);
                                    if (c6510s2.f26295v == 1) {
                                        m11392b2.f26294u = c6510s2.f26294u;
                                        m11392b2.f26295v++;
                                    }
                                    C6510s m6482s0 = AbstractC3489c.m6482s0(list, m11392b2);
                                    WorkDatabase_Impl workDatabase_Impl = mo10831v3.f26307a;
                                    workDatabase_Impl.m10812b();
                                    workDatabase_Impl.m10813c();
                                    try {
                                        C6501j c6501j = mo10831v3.f26309c;
                                        C1992i m2170a = c6501j.m2170a();
                                        try {
                                            c6501j.m11350e(m2170a, m6482s0);
                                            m2170a.m4152b();
                                            c6501j.m2173d(m2170a);
                                            workDatabase_Impl.m10827q();
                                            workDatabase_Impl.m10821k();
                                            WorkDatabase_Impl workDatabase_Impl2 = (WorkDatabase_Impl) mo10832w.f26214n;
                                            workDatabase_Impl2.m10812b();
                                            C6501j c6501j2 = (C6501j) mo10832w.f26216p;
                                            C1992i m2170a2 = c6501j2.m2170a();
                                            String str4 = str3;
                                            m2170a2.mo2166h(1, str4);
                                            try {
                                                workDatabase_Impl2.m10813c();
                                                try {
                                                    m2170a2.m4152b();
                                                    workDatabase_Impl2.m10827q();
                                                    c6501j2.m2173d(m2170a2);
                                                    mo10832w.m11274G(str4, set);
                                                    if (m7837f) {
                                                        return;
                                                    }
                                                    mo10831v3.m11450l(-1L, str4);
                                                    workDatabase2.mo10830u().m11372d(str4);
                                                } finally {
                                                    workDatabase_Impl2.m10821k();
                                                }
                                            } catch (Throwable th) {
                                                c6501j2.m2173d(m2170a2);
                                                throw th;
                                            }
                                        } catch (Throwable th2) {
                                            c6501j.m2173d(m2170a);
                                            throw th2;
                                        }
                                    } catch (Throwable th3) {
                                        workDatabase_Impl.m10821k();
                                        throw th3;
                                    }
                                }
                            });
                            if (!m7837f) {
                                AbstractC4748j.m7845b(c4500a, workDatabase, list);
                            }
                        }
                    }
                }
                return c0900b;
            case 7:
                C1353I c1353i = (C1353I) obj2;
                ((C5457x) obj3).f22113m = ((C11688q) obj).f49493C.mo1084x(c1353i.f4678m.f45701n.m11270B(), c1353i.getLayoutDirection(), c1353i);
                return c0900b;
            default:
                C12019k c12019k2 = (C12019k) obj3;
                C0292i c0292i = c12019k2.f50737D;
                while (c0292i.f952a.m9512l()) {
                    C5707d c5707d = c0292i.f952a;
                    if (c5707d.m9511k()) {
                        throw new NoSuchElementException("MutableVector is empty.");
                    }
                    C10334d c10334d = (C10334d) ((C12010h) c5707d.f22630m[c5707d.f22632o - 1]).f50698a.mo15a();
                    if (!(c10334d == null ? true : c12019k2.m19213A0(c10334d, c12019k2.f50741H))) {
                        if (c12019k2.f50740G) {
                            C10334d m19216z0 = c12019k2.m19216z0();
                            if (m19216z0 != null && c12019k2.m19213A0(m19216z0, c12019k2.f50741H)) {
                                c12019k2.f50740G = false;
                            }
                        }
                        ((C12027m1) obj).f50772e = C12019k.m19212y0(c12019k2, (InterfaceC11998d) obj2);
                        return c0900b;
                    }
                    ((C12010h) c5707d.m9514n(c5707d.f22632o - 1)).f50699b.mo623k(c0900b);
                }
                if (c12019k2.f50740G) {
                }
                ((C12027m1) obj).f50772e = C12019k.m19212y0(c12019k2, (InterfaceC11998d) obj2);
                return c0900b;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0417q(Object obj, Object obj2, Object obj3, int i8) {
        super(0);
        this.f1425n = i8;
        this.f1426o = obj;
        this.f1427p = obj2;
        this.f1428q = obj3;
    }
}
