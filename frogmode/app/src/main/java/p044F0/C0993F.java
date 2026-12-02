package p044F0;

import android.view.ViewGroup;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import p004A3.C0149w;
import p062H0.C1351G;
import p062H0.C1357M;
import p062H0.C1360P;
import p070I0.AbstractC1553J1;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.AbstractC5161t;
import p188W.C5112U;
import p188W.C5155q;
import p188W.C5165v;
import p188W.InterfaceC5141j;
import p195W6.AbstractC5444k;
import p206Y.C5704a;
import p206Y.C5707d;
import p247c4.C6491A;
import p261e0.C6928a;
import p277g0.AbstractC7354g;
import p277g0.AbstractC7361n;
import p277g0.AbstractC7366s;
import p277g0.C7349b;
import p349o.AbstractC10303E;
import p384s.C10812C;
import p384s.C10846z;

/* renamed from: F0.F */
/* loaded from: classes.dex */
public final class C0993F implements InterfaceC5141j {

    /* renamed from: A */
    public int f3611A;

    /* renamed from: m */
    public final C1351G f3613m;

    /* renamed from: n */
    public AbstractC5161t f3614n;

    /* renamed from: o */
    public InterfaceC1034k0 f3615o;

    /* renamed from: p */
    public int f3616p;

    /* renamed from: q */
    public int f3617q;

    /* renamed from: z */
    public int f3626z;

    /* renamed from: r */
    public final HashMap f3618r = new HashMap();

    /* renamed from: s */
    public final HashMap f3619s = new HashMap();

    /* renamed from: t */
    public final C1049z f3620t = new C1049z(this);

    /* renamed from: u */
    public final C1047x f3621u = new C1047x(this);

    /* renamed from: v */
    public final HashMap f3622v = new HashMap();

    /* renamed from: w */
    public final C1032j0 f3623w = new C1032j0();

    /* renamed from: x */
    public final LinkedHashMap f3624x = new LinkedHashMap();

    /* renamed from: y */
    public final C5707d f3625y = new C5707d(new Object[16]);

    /* renamed from: B */
    public final String f3612B = "Asking for intrinsic measurements of SubcomposeLayout layouts is not supported. This includes components that are built on top of SubcomposeLayout, such as lazy lists, BoxWithConstraints, TabRow, etc. To mitigate this:\n- if intrinsic measurements are used to achieve 'match parent' sizing, consider replacing the parent of the component with a custom layout which controls the order in which children are measured, making intrinsic measurement not needed\n- adding a size modifier to the component, in order to fast return the queried intrinsic measurement.";

    public C0993F(C1351G c1351g, InterfaceC1034k0 interfaceC1034k0) {
        this.f3613m = c1351g;
        this.f3615o = interfaceC1034k0;
    }

    /* renamed from: i */
    public static C5165v m2070i(C5165v c5165v, C1351G c1351g, boolean z8, AbstractC5161t abstractC5161t, C6928a c6928a) {
        if (c5165v == null || c5165v.f20806D) {
            ViewGroup.LayoutParams layoutParams = AbstractC1553J1.f5453a;
            c5165v = new C5165v(abstractC5161t, new C6491A(c1351g));
        }
        if (!z8) {
            c5165v.m8616j(c6928a);
            return c5165v;
        }
        C5155q c5155q = c5165v.f20805C;
        c5155q.f20765y = 100;
        c5155q.f20764x = true;
        c5165v.m8616j(c6928a);
        if (c5155q.f20729E || c5155q.f20765y != 100) {
            AbstractC5157r.m8583f0("Cannot disable reuse from root if it was caused by other groups");
            throw null;
        }
        c5155q.f20765y = -1;
        c5155q.f20764x = false;
        return c5165v;
    }

    /* renamed from: a */
    public final void m2071a(int i8) {
        boolean z8;
        boolean z9 = false;
        this.f3626z = 0;
        int i9 = (((C5704a) this.f3613m.m2876p()).f22624m.f22632o - this.f3611A) - 1;
        if (i8 <= i9) {
            this.f3623w.clear();
            if (i8 <= i9) {
                int i10 = i8;
                while (true) {
                    Object obj = this.f3618r.get((C1351G) ((C5704a) this.f3613m.m2876p()).get(i10));
                    AbstractC5444k.m9025e(obj);
                    this.f3623w.f3685m.add(((C1046w) obj).f3701a);
                    if (i10 == i9) {
                        break;
                    } else {
                        i10++;
                    }
                }
            }
            this.f3615o.mo2104b(this.f3623w);
            AbstractC7354g m12742c = AbstractC7366s.m12742c();
            InterfaceC5042c mo12681f = m12742c != null ? m12742c.mo12681f() : null;
            AbstractC7354g m12743d = AbstractC7366s.m12743d(m12742c);
            z8 = false;
            while (i9 >= i8) {
                try {
                    C1351G c1351g = (C1351G) ((C5704a) this.f3613m.m2876p()).get(i9);
                    Object obj2 = this.f3618r.get(c1351g);
                    AbstractC5444k.m9025e(obj2);
                    C1046w c1046w = (C1046w) obj2;
                    Object obj3 = c1046w.f3701a;
                    if (this.f3623w.f3685m.contains(obj3)) {
                        this.f3626z++;
                        if (((Boolean) c1046w.f3706f.getValue()).booleanValue()) {
                            C1360P c1360p = c1351g.f4652K;
                            c1360p.f4757r.f4733w = 3;
                            C1357M c1357m = c1360p.f4758s;
                            if (c1357m != null) {
                                c1357m.f4702u = 3;
                            }
                            c1046w.f3706f.setValue(Boolean.FALSE);
                            z8 = true;
                        }
                    } else {
                        C1351G c1351g2 = this.f3613m;
                        c1351g2.f4676y = true;
                        this.f3618r.remove(c1351g);
                        C5165v c5165v = c1046w.f3703c;
                        if (c5165v != null) {
                            c5165v.m8618l();
                        }
                        this.f3613m.m2854O(i9, 1);
                        c1351g2.f4676y = false;
                    }
                    this.f3619s.remove(obj3);
                    i9--;
                } catch (Throwable th) {
                    AbstractC7366s.m12746g(m12742c, m12743d, mo12681f);
                    throw th;
                }
            }
            AbstractC7366s.m12746g(m12742c, m12743d, mo12681f);
        } else {
            z8 = false;
        }
        if (z8) {
            synchronized (AbstractC7361n.f30185b) {
                C10812C c10812c = ((C7349b) AbstractC7361n.f30192i.get()).f30151h;
                if (c10812c != null) {
                    if (c10812c.m17358h()) {
                        z9 = true;
                    }
                }
            }
            if (z9) {
                AbstractC7361n.m12711a();
            }
        }
        m2072b();
    }

    /* renamed from: b */
    public final void m2072b() {
        int i8 = ((C5704a) this.f3613m.m2876p()).f22624m.f22632o;
        HashMap hashMap = this.f3618r;
        if (hashMap.size() != i8) {
            throw new IllegalArgumentException(("Inconsistency between the count of nodes tracked by the state (" + hashMap.size() + ") and the children count on the SubcomposeLayout (" + i8 + "). Are you trying to use the state of the disposed SubcomposeLayout?").toString());
        }
        if ((i8 - this.f3626z) - this.f3611A < 0) {
            StringBuilder m16470x = AbstractC10303E.m16470x("Incorrect state. Total children ", i8, ". Reusable children ");
            m16470x.append(this.f3626z);
            m16470x.append(". Precomposed children ");
            m16470x.append(this.f3611A);
            throw new IllegalArgumentException(m16470x.toString().toString());
        }
        HashMap hashMap2 = this.f3622v;
        if (hashMap2.size() == this.f3611A) {
            return;
        }
        throw new IllegalArgumentException(("Incorrect state. Precomposed children " + this.f3611A + ". Map size " + hashMap2.size()).toString());
    }

    /* renamed from: c */
    public final void m2073c(boolean z8) {
        this.f3611A = 0;
        this.f3622v.clear();
        C1351G c1351g = this.f3613m;
        int i8 = ((C5704a) c1351g.m2876p()).f22624m.f22632o;
        if (this.f3626z != i8) {
            this.f3626z = i8;
            AbstractC7354g m12742c = AbstractC7366s.m12742c();
            InterfaceC5042c mo12681f = m12742c != null ? m12742c.mo12681f() : null;
            AbstractC7354g m12743d = AbstractC7366s.m12743d(m12742c);
            for (int i9 = 0; i9 < i8; i9++) {
                try {
                    C1351G c1351g2 = (C1351G) ((C5704a) c1351g.m2876p()).get(i9);
                    C1046w c1046w = (C1046w) this.f3618r.get(c1351g2);
                    if (c1046w != null && ((Boolean) c1046w.f3706f.getValue()).booleanValue()) {
                        C1360P c1360p = c1351g2.f4652K;
                        c1360p.f4757r.f4733w = 3;
                        C1357M c1357m = c1360p.f4758s;
                        if (c1357m != null) {
                            c1357m.f4702u = 3;
                        }
                        if (z8) {
                            C5165v c5165v = c1046w.f3703c;
                            if (c5165v != null) {
                                c5165v.m8617k();
                            }
                            c1046w.f3706f = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                        } else {
                            c1046w.f3706f.setValue(Boolean.FALSE);
                        }
                        c1046w.f3701a = AbstractC1022e0.f3668a;
                    }
                } catch (Throwable th) {
                    AbstractC7366s.m12746g(m12742c, m12743d, mo12681f);
                    throw th;
                }
            }
            AbstractC7366s.m12746g(m12742c, m12743d, mo12681f);
            this.f3619s.clear();
        }
        m2072b();
    }

    @Override // p188W.InterfaceC5141j
    /* renamed from: d */
    public final void mo2074d() {
        m2073c(false);
    }

    @Override // p188W.InterfaceC5141j
    /* renamed from: e */
    public final void mo2075e() {
        C1351G c1351g = this.f3613m;
        c1351g.f4676y = true;
        HashMap hashMap = this.f3618r;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            C5165v c5165v = ((C1046w) it.next()).f3703c;
            if (c5165v != null) {
                c5165v.m8618l();
            }
        }
        c1351g.m2853N();
        c1351g.f4676y = false;
        hashMap.clear();
        this.f3619s.clear();
        this.f3611A = 0;
        this.f3626z = 0;
        this.f3622v.clear();
        m2072b();
    }

    /* renamed from: f */
    public final InterfaceC1024f0 m2076f(Object obj, InterfaceC5044e interfaceC5044e) {
        C1351G c1351g = this.f3613m;
        if (!c1351g.m2845E()) {
            return new C0991D();
        }
        m2072b();
        if (!this.f3619s.containsKey(obj)) {
            this.f3624x.remove(obj);
            HashMap hashMap = this.f3622v;
            Object obj2 = hashMap.get(obj);
            if (obj2 == null) {
                obj2 = m2079j(obj);
                if (obj2 != null) {
                    int m9510j = ((C5704a) c1351g.m2876p()).f22624m.m9510j(obj2);
                    int i8 = ((C5704a) c1351g.m2876p()).f22624m.f22632o;
                    c1351g.f4676y = true;
                    c1351g.m2849I(m9510j, i8, 1);
                    c1351g.f4676y = false;
                    this.f3611A++;
                } else {
                    int i9 = ((C5704a) c1351g.m2876p()).f22624m.f22632o;
                    C1351G c1351g2 = new C1351G(2);
                    c1351g.f4676y = true;
                    c1351g.m2884x(i9, c1351g2);
                    c1351g.f4676y = false;
                    this.f3611A++;
                    obj2 = c1351g2;
                }
                hashMap.put(obj, obj2);
            }
            m2078h((C1351G) obj2, obj, interfaceC5044e);
        }
        return new C0992E(this, obj);
    }

    @Override // p188W.InterfaceC5141j
    /* renamed from: g */
    public final void mo2077g() {
        m2073c(true);
    }

    /* renamed from: h */
    public final void m2078h(C1351G c1351g, Object obj, InterfaceC5044e interfaceC5044e) {
        boolean z8;
        HashMap hashMap = this.f3618r;
        Object obj2 = hashMap.get(c1351g);
        Object obj3 = obj2;
        if (obj2 == null) {
            C6928a c6928a = AbstractC1027h.f3673a;
            C1046w c1046w = new C1046w();
            c1046w.f3701a = obj;
            c1046w.f3702b = c6928a;
            c1046w.f3703c = null;
            c1046w.f3706f = AbstractC5157r.m8564S(Boolean.TRUE, C5112U.f20651r);
            hashMap.put(c1351g, c1046w);
            obj3 = c1046w;
        }
        C1046w c1046w2 = (C1046w) obj3;
        C5165v c5165v = c1046w2.f3703c;
        if (c5165v != null) {
            synchronized (c5165v.f20810p) {
                z8 = ((C10846z) c5165v.f20820z.f990n).f46122e > 0;
            }
        } else {
            z8 = true;
        }
        if (c1046w2.f3702b != interfaceC5044e || z8 || c1046w2.f3704d) {
            c1046w2.f3702b = interfaceC5044e;
            AbstractC7354g m12742c = AbstractC7366s.m12742c();
            InterfaceC5042c mo12681f = m12742c != null ? m12742c.mo12681f() : null;
            AbstractC7354g m12743d = AbstractC7366s.m12743d(m12742c);
            try {
                C1351G c1351g2 = this.f3613m;
                c1351g2.f4676y = true;
                InterfaceC5044e interfaceC5044e2 = c1046w2.f3702b;
                C5165v c5165v2 = c1046w2.f3703c;
                AbstractC5161t abstractC5161t = this.f3614n;
                if (abstractC5161t == null) {
                    throw new IllegalStateException("parent composition reference not set");
                }
                c1046w2.f3703c = m2070i(c5165v2, c1351g, c1046w2.f3705e, abstractC5161t, new C6928a(new C0149w(c1046w2, 8, interfaceC5044e2), true, -1750409193));
                c1046w2.f3705e = false;
                c1351g2.f4676y = false;
                AbstractC7366s.m12746g(m12742c, m12743d, mo12681f);
                c1046w2.f3704d = false;
            } catch (Throwable th) {
                AbstractC7366s.m12746g(m12742c, m12743d, mo12681f);
                throw th;
            }
        }
    }

    /* renamed from: j */
    public final C1351G m2079j(Object obj) {
        HashMap hashMap;
        int i8;
        if (this.f3626z == 0) {
            return null;
        }
        C1351G c1351g = this.f3613m;
        int i9 = ((C5704a) c1351g.m2876p()).f22624m.f22632o - this.f3611A;
        int i10 = i9 - this.f3626z;
        int i11 = i9 - 1;
        int i12 = i11;
        while (true) {
            hashMap = this.f3618r;
            if (i12 < i10) {
                i8 = -1;
                break;
            }
            Object obj2 = hashMap.get((C1351G) ((C5704a) c1351g.m2876p()).get(i12));
            AbstractC5444k.m9025e(obj2);
            if (AbstractC5444k.m9023c(((C1046w) obj2).f3701a, obj)) {
                i8 = i12;
                break;
            }
            i12--;
        }
        if (i8 == -1) {
            while (i11 >= i10) {
                Object obj3 = hashMap.get((C1351G) ((C5704a) c1351g.m2876p()).get(i11));
                AbstractC5444k.m9025e(obj3);
                C1046w c1046w = (C1046w) obj3;
                Object obj4 = c1046w.f3701a;
                if (obj4 == AbstractC1022e0.f3668a || this.f3615o.mo2105c(obj, obj4)) {
                    c1046w.f3701a = obj;
                    i12 = i11;
                    i8 = i12;
                    break;
                }
                i11--;
            }
            i12 = i11;
        }
        if (i8 == -1) {
            return null;
        }
        if (i12 != i10) {
            c1351g.f4676y = true;
            c1351g.m2849I(i12, i10, 1);
            c1351g.f4676y = false;
        }
        this.f3626z--;
        C1351G c1351g2 = (C1351G) ((C5704a) c1351g.m2876p()).get(i10);
        Object obj5 = hashMap.get(c1351g2);
        AbstractC5444k.m9025e(obj5);
        C1046w c1046w2 = (C1046w) obj5;
        c1046w2.f3706f = AbstractC5157r.m8564S(Boolean.TRUE, C5112U.f20651r);
        c1046w2.f3705e = true;
        c1046w2.f3704d = true;
        return c1351g2;
    }
}
