package p170U;

import java.util.Collection;
import java.util.Iterator;
import p008B.C0208P;
import p017C.C0399L;
import p041E6.C0900B;
import p050F6.C1119A;
import p066H4.C1467t;
import p091K4.C2591r3;
import p091K4.C2619t3;
import p093K6.InterfaceC2717d;
import p095L.C2770w;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p129P.AbstractC3487a;
import p162T.EnumC4226C2;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5157r;
import p188W.C5083F;
import p188W.C5112U;
import p188W.C5128c0;
import p188W.C5136g0;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;
import p407v.C11326B0;
import p415w.EnumC11677k0;

/* renamed from: U.s */
/* loaded from: classes3.dex */
public final class C4632s {

    /* renamed from: a */
    public final C0208P f17949a;

    /* renamed from: b */
    public final C0399L f17950b;

    /* renamed from: c */
    public final C11326B0 f17951c;

    /* renamed from: d */
    public final InterfaceC5042c f17952d;

    /* renamed from: e */
    public final C4589A f17953e = new C4589A();

    /* renamed from: f */
    public final C2770w f17954f = new C2770w(this);

    /* renamed from: g */
    public final C5136g0 f17955g;

    /* renamed from: h */
    public final C5083F f17956h;

    /* renamed from: i */
    public final C5083F f17957i;

    /* renamed from: j */
    public final C5128c0 f17958j;

    /* renamed from: k */
    public final C5128c0 f17959k;

    /* renamed from: l */
    public final C5136g0 f17960l;

    /* renamed from: m */
    public final C5136g0 f17961m;

    /* renamed from: n */
    public final C4631r f17962n;

    public C4632s(EnumC4226C2 enumC4226C2, C0208P c0208p, C0399L c0399l, C11326B0 c11326b0, InterfaceC5042c interfaceC5042c) {
        this.f17949a = c0208p;
        this.f17950b = c0399l;
        this.f17951c = c11326b0;
        this.f17952d = interfaceC5042c;
        C5112U c5112u = C5112U.f20651r;
        this.f17955g = AbstractC5157r.m8564S(enumC4226C2, c5112u);
        this.f17956h = AbstractC5157r.m8552G(new C4627n(this, 4));
        this.f17957i = AbstractC5157r.m8552G(new C4627n(this, 2));
        this.f17958j = AbstractC5157r.m8561P(Float.NaN);
        AbstractC5157r.m8553H(new C4627n(this, 3), c5112u);
        this.f17959k = AbstractC5157r.m8561P(0.0f);
        this.f17960l = AbstractC5157r.m8564S(null, c5112u);
        this.f17961m = AbstractC5157r.m8564S(new C4590B(C1119A.f3913m), c5112u);
        this.f17962n = new C4631r(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* JADX WARN: Type inference failed for: r15v3, types: [java.lang.Object, java.util.Map] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m7675a(Object obj, EnumC11677k0 enumC11677k0, C4620g c4620g, AbstractC3097c abstractC3097c) {
        C4629p c4629p;
        int i8;
        C4632s c4632s;
        Throwable th;
        C4632s c4632s2;
        Object m7665a;
        Object m7665a2;
        if (abstractC3097c instanceof C4629p) {
            c4629p = (C4629p) abstractC3097c;
            int i9 = c4629p.f17943s;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c4629p.f17943s = i9 - Integer.MIN_VALUE;
                Object obj2 = c4629p.f17941q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c4629p.f17943s;
                InterfaceC2717d interfaceC2717d = null;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj2);
                    if (!m7678d().f17818a.containsKey(obj)) {
                        m7681g(obj);
                        return C0900B.f3255a;
                    }
                    try {
                        C4589A c4589a = this.f17953e;
                        c4632s = this;
                        try {
                            C2591r3 c2591r3 = new C2591r3(c4632s, obj, c4620g, interfaceC2717d, 3);
                            c4629p.f17940p = c4632s;
                            try {
                                c4629p.f17943s = 1;
                                try {
                                    c4589a.getClass();
                                    if (AbstractC7635F.m13230k(new C4639z(enumC11677k0, c4589a, c2591r3, null), c4629p) == enumC2975a) {
                                        return enumC2975a;
                                    }
                                    c4632s2 = c4632s;
                                } catch (Throwable th2) {
                                    th = th2;
                                    c4632s2 = c4632s;
                                    c4632s2.m7682h(null);
                                    C4590B m7678d = c4632s2.m7678d();
                                    C5128c0 c5128c0 = c4632s2.f17958j;
                                    m7665a = m7678d.m7665a(c5128c0.m8386f());
                                    if (m7665a == null) {
                                        throw th;
                                    }
                                    if (Math.abs(c5128c0.m8386f() - c4632s2.m7678d().m7668d(m7665a)) > 0.5f) {
                                        throw th;
                                    }
                                    if (!((Boolean) c4632s2.f17952d.mo350c(m7665a)).booleanValue()) {
                                        throw th;
                                    }
                                    c4632s2.m7681g(m7665a);
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                th = th;
                                c4632s2 = c4632s;
                                c4632s2.m7682h(null);
                                C4590B m7678d2 = c4632s2.m7678d();
                                C5128c0 c5128c02 = c4632s2.f17958j;
                                m7665a = m7678d2.m7665a(c5128c02.m8386f());
                                if (m7665a == null) {
                                }
                            }
                        } catch (Throwable th4) {
                            th = th4;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        c4632s = this;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c4632s2 = c4629p.f17940p;
                    try {
                        AbstractC4759u.m7881Y(obj2);
                    } catch (Throwable th6) {
                        th = th6;
                        c4632s2.m7682h(null);
                        C4590B m7678d22 = c4632s2.m7678d();
                        C5128c0 c5128c022 = c4632s2.f17958j;
                        m7665a = m7678d22.m7665a(c5128c022.m8386f());
                        if (m7665a == null) {
                        }
                    }
                }
                c4632s2.m7682h(null);
                C4590B m7678d3 = c4632s2.m7678d();
                C5128c0 c5128c03 = c4632s2.f17958j;
                m7665a2 = m7678d3.m7665a(c5128c03.m8386f());
                if (m7665a2 != null && Math.abs(c5128c03.m8386f() - c4632s2.m7678d().m7668d(m7665a2)) <= 0.5f && ((Boolean) c4632s2.f17952d.mo350c(m7665a2)).booleanValue()) {
                    c4632s2.m7681g(m7665a2);
                }
                return C0900B.f3255a;
            }
        }
        c4629p = new C4629p(this, abstractC3097c);
        Object obj22 = c4629p.f17941q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c4629p.f17943s;
        InterfaceC2717d interfaceC2717d2 = null;
        if (i8 != 0) {
        }
        c4632s2.m7682h(null);
        C4590B m7678d32 = c4632s2.m7678d();
        C5128c0 c5128c032 = c4632s2.f17958j;
        m7665a2 = m7678d32.m7665a(c5128c032.m8386f());
        if (m7665a2 != null) {
            c4632s2.m7681g(m7665a2);
        }
        return C0900B.f3255a;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m7676b(EnumC11677k0 enumC11677k0, C1467t c1467t, AbstractC3097c abstractC3097c) {
        C4626m c4626m;
        int i8;
        C4632s c4632s;
        Object m7665a;
        Object m7665a2;
        if (abstractC3097c instanceof C4626m) {
            c4626m = (C4626m) abstractC3097c;
            int i9 = c4626m.f17933s;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c4626m.f17933s = i9 - Integer.MIN_VALUE;
                Object obj = c4626m.f17931q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c4626m.f17933s;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    try {
                        C4589A c4589a = this.f17953e;
                        C2619t3 c2619t3 = new C2619t3(this, c1467t, (InterfaceC2717d) null, 3);
                        c4626m.f17930p = this;
                        c4626m.f17933s = 1;
                        try {
                            c4589a.getClass();
                            if (AbstractC7635F.m13230k(new C4639z(enumC11677k0, c4589a, c2619t3, null), c4626m) == enumC2975a) {
                                return enumC2975a;
                            }
                            c4632s = this;
                        } catch (Throwable th) {
                            th = th;
                            c4632s = this;
                            C4590B m7678d = c4632s.m7678d();
                            C5128c0 c5128c0 = c4632s.f17958j;
                            m7665a = m7678d.m7665a(c5128c0.m8386f());
                            if (m7665a != null && Math.abs(c5128c0.m8386f() - c4632s.m7678d().m7668d(m7665a)) <= 0.5f && ((Boolean) c4632s.f17952d.mo350c(m7665a)).booleanValue()) {
                                c4632s.m7681g(m7665a);
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c4632s = c4626m.f17930p;
                    try {
                        AbstractC4759u.m7881Y(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        C4590B m7678d2 = c4632s.m7678d();
                        C5128c0 c5128c02 = c4632s.f17958j;
                        m7665a = m7678d2.m7665a(c5128c02.m8386f());
                        if (m7665a != null) {
                            c4632s.m7681g(m7665a);
                        }
                        throw th;
                    }
                }
                C4590B m7678d3 = c4632s.m7678d();
                C5128c0 c5128c03 = c4632s.f17958j;
                m7665a2 = m7678d3.m7665a(c5128c03.m8386f());
                if (m7665a2 != null && Math.abs(c5128c03.m8386f() - c4632s.m7678d().m7668d(m7665a2)) <= 0.5f && ((Boolean) c4632s.f17952d.mo350c(m7665a2)).booleanValue()) {
                    c4632s.m7681g(m7665a2);
                }
                return C0900B.f3255a;
            }
        }
        c4626m = new C4626m(this, abstractC3097c);
        Object obj2 = c4626m.f17931q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c4626m.f17933s;
        if (i8 != 0) {
        }
        C4590B m7678d32 = c4632s.m7678d();
        C5128c0 c5128c032 = c4632s.f17958j;
        m7665a2 = m7678d32.m7665a(c5128c032.m8386f());
        if (m7665a2 != null) {
            c4632s.m7681g(m7665a2);
        }
        return C0900B.f3255a;
    }

    /* renamed from: c */
    public final Object m7677c(float f8, float f9, Object obj) {
        C4590B m7678d = m7678d();
        float m7668d = m7678d.m7668d(obj);
        float floatValue = ((Number) this.f17950b.mo15a()).floatValue();
        if (m7668d != f8 && !Float.isNaN(m7668d)) {
            C0208P c0208p = this.f17949a;
            if (m7668d < f8) {
                if (f9 >= floatValue) {
                    Object m7666b = m7678d.m7666b(f8, true);
                    AbstractC5444k.m9025e(m7666b);
                    return m7666b;
                }
                Object m7666b2 = m7678d.m7666b(f8, true);
                AbstractC5444k.m9025e(m7666b2);
                if (f8 >= Math.abs(Math.abs(((Number) c0208p.mo350c(Float.valueOf(Math.abs(m7678d.m7668d(m7666b2) - m7668d)))).floatValue()) + m7668d)) {
                    return m7666b2;
                }
            } else {
                if (f9 <= (-floatValue)) {
                    Object m7666b3 = m7678d.m7666b(f8, false);
                    AbstractC5444k.m9025e(m7666b3);
                    return m7666b3;
                }
                Object m7666b4 = m7678d.m7666b(f8, false);
                AbstractC5444k.m9025e(m7666b4);
                float abs = Math.abs(m7668d - Math.abs(((Number) c0208p.mo350c(Float.valueOf(Math.abs(m7668d - m7678d.m7668d(m7666b4))))).floatValue()));
                if (f8 >= 0.0f ? f8 <= abs : Math.abs(f8) >= abs) {
                    return m7666b4;
                }
            }
        }
        return obj;
    }

    /* renamed from: d */
    public final C4590B m7678d() {
        return (C4590B) this.f17961m.getValue();
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, java.util.Map] */
    /* renamed from: e */
    public final float m7679e(float f8) {
        Float valueOf;
        C5128c0 c5128c0 = this.f17958j;
        float m8386f = (Float.isNaN(c5128c0.m8386f()) ? 0.0f : c5128c0.m8386f()) + f8;
        float m7667c = m7678d().m7667c();
        Collection values = m7678d().f17818a.values();
        AbstractC5444k.m9028h(values, "<this>");
        Iterator it = values.iterator();
        if (it.hasNext()) {
            float floatValue = ((Number) it.next()).floatValue();
            while (it.hasNext()) {
                floatValue = Math.max(floatValue, ((Number) it.next()).floatValue());
            }
            valueOf = Float.valueOf(floatValue);
        } else {
            valueOf = null;
        }
        return AbstractC3487a.m6300D(m8386f, m7667c, valueOf != null ? valueOf.floatValue() : Float.NaN);
    }

    /* renamed from: f */
    public final float m7680f() {
        C5128c0 c5128c0 = this.f17958j;
        if (Float.isNaN(c5128c0.m8386f())) {
            throw new IllegalStateException("The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?");
        }
        return c5128c0.m8386f();
    }

    /* renamed from: g */
    public final void m7681g(Object obj) {
        this.f17955g.setValue(obj);
    }

    /* renamed from: h */
    public final void m7682h(Object obj) {
        this.f17960l.setValue(obj);
    }
}
