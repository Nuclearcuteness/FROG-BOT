package p320k5;

import android.content.Context;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Set;
import p017C.C0396I;
import p026D.C0488K;
import p041E6.C0900B;
import p041E6.C0916o;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5130d0;
import p188W.C5136g0;
import p195W6.AbstractC5444k;
import p223a0.AbstractC5855c;
import p264e5.C6971Q;
import p273f5.C7200F0;
import p277g0.C7365r;
import p277g0.C7368u;
import p442z0.AbstractC12295c;

/* renamed from: k5.U7 */
/* loaded from: classes3.dex */
public final class C9181U7 {

    /* renamed from: A */
    public final C5130d0 f38632A;

    /* renamed from: B */
    public final C5130d0 f38633B;

    /* renamed from: C */
    public final C5136g0 f38634C;

    /* renamed from: D */
    public final C5136g0 f38635D;

    /* renamed from: E */
    public final C5136g0 f38636E;

    /* renamed from: F */
    public final C7368u f38637F;

    /* renamed from: G */
    public C9163S7 f38638G;

    /* renamed from: a */
    public final EnumC9062H4 f38639a;

    /* renamed from: b */
    public final C9193W1 f38640b;

    /* renamed from: c */
    public final C9071I4 f38641c;

    /* renamed from: d */
    public final C0916o f38642d;

    /* renamed from: e */
    public final C7368u f38643e;

    /* renamed from: f */
    public final C7368u f38644f;

    /* renamed from: g */
    public final C7368u f38645g;

    /* renamed from: h */
    public final C7368u f38646h;

    /* renamed from: i */
    public final C7368u f38647i;

    /* renamed from: j */
    public final LinkedHashMap f38648j;

    /* renamed from: k */
    public final C5136g0 f38649k;

    /* renamed from: l */
    public final C7365r f38650l;

    /* renamed from: m */
    public final C5136g0 f38651m;

    /* renamed from: n */
    public final C5136g0 f38652n;

    /* renamed from: o */
    public final C5136g0 f38653o;

    /* renamed from: p */
    public final C7365r f38654p;

    /* renamed from: q */
    public final C5130d0 f38655q;

    /* renamed from: r */
    public final C5130d0 f38656r;

    /* renamed from: s */
    public final C0396I f38657s;

    /* renamed from: t */
    public final C0488K f38658t;

    /* renamed from: u */
    public final C0396I f38659u;

    /* renamed from: v */
    public final C7365r f38660v;

    /* renamed from: w */
    public final HashSet f38661w;

    /* renamed from: x */
    public final C5136g0 f38662x;

    /* renamed from: y */
    public final C5130d0 f38663y;

    /* renamed from: z */
    public final C5136g0 f38664z;

    public C9181U7(Context context, EnumC9062H4 enumC9062H4) {
        AbstractC5444k.m9028h(context, "context");
        AbstractC5444k.m9028h(enumC9062H4, "mode");
        this.f38639a = enumC9062H4;
        C9193W1 c9193w1 = new C9193W1(context, enumC9062H4);
        this.f38640b = c9193w1;
        C9071I4 c9071i4 = new C9071I4(context, enumC9062H4, new C7200F0(1, c9193w1, C9193W1.class, "get", "get(I)Lcom/frogmode/skeleton/Item;", 0, 20));
        this.f38641c = c9071i4;
        this.f38642d = AbstractC12295c.m19507B(new C6971Q(context, 23, this));
        c9193w1.f38733g = new C7200F0(1, c9071i4, C9071I4.class, "rememberedItem", "rememberedItem$app_mobileRelease(I)Lcom/frogmode/skeleton/Item;", 0, 19);
        this.f38643e = new C7368u();
        this.f38644f = new C7368u();
        this.f38645g = new C7368u();
        this.f38646h = new C7368u();
        this.f38647i = new C7368u();
        this.f38648j = new LinkedHashMap();
        EnumC9336k8 enumC9336k8 = EnumC9336k8.f39327n;
        C5112U c5112u = C5112U.f20651r;
        this.f38649k = AbstractC5157r.m8564S(enumC9336k8, c5112u);
        this.f38650l = new C7365r();
        Boolean bool = Boolean.FALSE;
        this.f38651m = AbstractC5157r.m8564S(bool, c5112u);
        this.f38652n = AbstractC5157r.m8564S(null, c5112u);
        this.f38653o = AbstractC5157r.m8564S(bool, c5112u);
        this.f38654p = new C7365r();
        this.f38655q = AbstractC5157r.m8562Q(0);
        this.f38656r = AbstractC5157r.m8562Q(0);
        this.f38657s = new C0396I(0, 0);
        this.f38658t = new C0488K(0, 0);
        this.f38659u = new C0396I(0, 0);
        this.f38660v = new C7365r();
        this.f38661w = new HashSet();
        this.f38662x = AbstractC5157r.m8564S(null, c5112u);
        this.f38663y = AbstractC5157r.m8562Q(0);
        this.f38664z = AbstractC5157r.m8564S("", c5112u);
        this.f38632A = AbstractC5157r.m8562Q(0);
        this.f38633B = AbstractC5157r.m8562Q(0);
        this.f38634C = AbstractC5157r.m8564S(EnumC9348m0.f39378n, c5112u);
        this.f38635D = AbstractC5157r.m8564S(EnumC9257d.f39021o, c5112u);
        this.f38636E = AbstractC5157r.m8564S(null, c5112u);
        this.f38637F = new C7368u();
    }

    /* renamed from: a */
    public static String m15304a(C9181U7 c9181u7) {
        EnumC9348m0 m15309f = c9181u7.m15309f();
        EnumC9257d m15308e = c9181u7.m15308e();
        c9181u7.getClass();
        AbstractC5444k.m9028h(m15309f, "section");
        AbstractC5444k.m9028h(m15308e, "hentai");
        Set set = AbstractC9375p0.f39561a;
        return m15309f == EnumC9348m0.f39379o ? AbstractC5147m.m8428G(m15309f.name(), ":", m15308e.name()) : m15309f.name();
    }

    /* renamed from: b */
    public final void m15305b() {
        if (m15311h()) {
            this.f38653o.setValue(Boolean.FALSE);
            return;
        }
        if (((Integer) this.f38652n.getValue()) != null) {
            m15321r(null);
            return;
        }
        if (m15315l()) {
            m15323t(false);
            return;
        }
        C7365r c7365r = this.f38650l;
        if (!c7365r.isEmpty()) {
            c7365r.remove(AbstractC1148q.m2344g0(c7365r));
            this.f38640b.m15351u(c7365r);
            return;
        }
        EnumC9336k8 m15317n = m15317n();
        EnumC9336k8 enumC9336k8 = EnumC9336k8.f39327n;
        if (m15317n != enumC9336k8) {
            m15325v(enumC9336k8);
        }
    }

    /* renamed from: c */
    public final void m15306c(String str) {
        AbstractC5444k.m9028h(str, "value");
        this.f38654p.clear();
        this.f38655q.m8390g(0);
        this.f38656r.m8390g(0);
        this.f38663y.m8390g(0);
        m15324u(str);
        m15326w("");
        m15325v(EnumC9336k8.f39328o);
    }

    /* renamed from: d */
    public final String m15307d() {
        return (String) this.f38636E.getValue();
    }

    /* renamed from: e */
    public final EnumC9257d m15308e() {
        return (EnumC9257d) this.f38635D.getValue();
    }

    /* renamed from: f */
    public final EnumC9348m0 m15309f() {
        return (EnumC9348m0) this.f38634C.getValue();
    }

    /* renamed from: g */
    public final C9193W1 m15310g() {
        return this.f38640b;
    }

    /* renamed from: h */
    public final boolean m15311h() {
        return ((Boolean) this.f38653o.getValue()).booleanValue();
    }

    /* renamed from: i */
    public final C7368u m15312i() {
        return this.f38647i;
    }

    /* renamed from: j */
    public final EnumC9062H4 m15313j() {
        return this.f38639a;
    }

    /* renamed from: k */
    public final String m15314k() {
        return (String) this.f38664z.getValue();
    }

    /* renamed from: l */
    public final boolean m15315l() {
        return ((Boolean) this.f38651m.getValue()).booleanValue();
    }

    /* renamed from: m */
    public final C9071I4 m15316m() {
        return this.f38641c;
    }

    /* renamed from: n */
    public final EnumC9336k8 m15317n() {
        return (EnumC9336k8) this.f38649k.getValue();
    }

    /* renamed from: o */
    public final void m15318o(InterfaceC9110M7 interfaceC9110M7) {
        int i8;
        C9132P2 m15345m;
        boolean z8 = interfaceC9110M7 instanceof C9101L7;
        C9193W1 c9193w1 = this.f38640b;
        if (z8 && (m15345m = c9193w1.m15345m((i8 = ((C9101L7) interfaceC9110M7).f38193a))) != null && m15345m.f38368s) {
            interfaceC9110M7 = new C9002A7(i8);
        }
        C7365r c7365r = this.f38650l;
        if (AbstractC5444k.m9023c(AbstractC1147p.m2308T0(c7365r), interfaceC9110M7)) {
            return;
        }
        c7365r.add(interfaceC9110M7);
        c9193w1.m15351u(c7365r);
    }

    /* renamed from: p */
    public final void m15319p(InterfaceC9110M7 interfaceC9110M7) {
        C7365r c7365r = this.f38650l;
        if (c7365r.isEmpty()) {
            c7365r.add(interfaceC9110M7);
        } else {
            c7365r.set(AbstractC1148q.m2344g0(c7365r), interfaceC9110M7);
        }
        this.f38640b.m15351u(c7365r);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15320q(AbstractC3097c abstractC3097c) {
        C9172T7 c9172t7;
        int i8;
        C9163S7 c9163s7;
        if (abstractC3097c instanceof C9172T7) {
            c9172t7 = (C9172T7) abstractC3097c;
            int i9 = c9172t7.f38582s;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c9172t7.f38582s = i9 - Integer.MIN_VALUE;
                Object obj = c9172t7.f38580q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c9172t7.f38582s;
                C0900B c0900b = C0900B.f3255a;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    String m15314k = m15314k();
                    String str = (String) this.f38662x.getValue();
                    int m8389f = this.f38663y.m8389f();
                    AbstractC5855c abstractC5855c = this.f38654p.m12737k().f30197c;
                    int m8389f2 = this.f38655q.m8389f();
                    int m8389f3 = this.f38656r.m8389f();
                    String m15304a = m15304a(this);
                    if (this.f38639a != EnumC9062H4.f37942w) {
                        m15304a = null;
                    }
                    C9163S7 c9163s72 = new C9163S7(m15314k, str, m8389f, abstractC5855c, m8389f2, m8389f3, m15304a);
                    if (AbstractC5444k.m9023c(this.f38638G, c9163s72)) {
                        return c0900b;
                    }
                    c9172t7.f38579p = c9163s72;
                    c9172t7.f38582s = 1;
                    if (C0488K.m1259i(this.f38658t, 0, c9172t7) == enumC2975a) {
                        return enumC2975a;
                    }
                    c9163s7 = c9163s72;
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c9163s7 = c9172t7.f38579p;
                    AbstractC4759u.m7881Y(obj);
                }
                this.f38638G = c9163s7;
                return c0900b;
            }
        }
        c9172t7 = new C9172T7(this, abstractC3097c);
        Object obj2 = c9172t7.f38580q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c9172t7.f38582s;
        C0900B c0900b2 = C0900B.f3255a;
        if (i8 != 0) {
        }
        this.f38638G = c9163s7;
        return c0900b2;
    }

    /* renamed from: r */
    public final void m15321r(Integer num) {
        this.f38652n.setValue(num);
    }

    /* renamed from: s */
    public final void m15322s(String str) {
        AbstractC5444k.m9028h(str, "<set-?>");
        this.f38664z.setValue(str);
    }

    /* renamed from: t */
    public final void m15323t(boolean z8) {
        this.f38651m.setValue(Boolean.valueOf(z8));
    }

    /* renamed from: u */
    public final void m15324u(String str) {
        this.f38662x.setValue(str);
    }

    /* renamed from: v */
    public final void m15325v(EnumC9336k8 enumC9336k8) {
        AbstractC5444k.m9028h(enumC9336k8, "<set-?>");
        this.f38649k.setValue(enumC9336k8);
    }

    /* renamed from: w */
    public final void m15326w(String str) {
        AbstractC5444k.m9028h(str, "value");
        m15322s(str);
        if (this.f38639a == EnumC9062H4.f37942w) {
            this.f38637F.put(m15304a(this), str);
        }
    }
}
