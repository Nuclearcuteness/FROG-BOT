package p407v;

import p041E6.C0900B;
import p091K4.C2071F7;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p129P.AbstractC3487a;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5136g0;
import p195W6.AbstractC5444k;

/* renamed from: v.c */
/* loaded from: classes.dex */
public final class C11363c {

    /* renamed from: a */
    public final C11328C0 f48218a;

    /* renamed from: b */
    public final Object f48219b;

    /* renamed from: c */
    public final C11383m f48220c;

    /* renamed from: d */
    public final C5136g0 f48221d;

    /* renamed from: e */
    public final C5136g0 f48222e;

    /* renamed from: f */
    public final C11350Q f48223f;

    /* renamed from: g */
    public final C11368e0 f48224g;

    /* renamed from: h */
    public final AbstractC11393r f48225h;

    /* renamed from: i */
    public final AbstractC11393r f48226i;

    /* renamed from: j */
    public final AbstractC11393r f48227j;

    /* renamed from: k */
    public final AbstractC11393r f48228k;

    public C11363c(Object obj, C11328C0 c11328c0, Object obj2) {
        this.f48218a = c11328c0;
        this.f48219b = obj2;
        C11383m c11383m = new C11383m(c11328c0, obj, null, 60);
        this.f48220c = c11383m;
        Boolean bool = Boolean.FALSE;
        C5112U c5112u = C5112U.f20651r;
        this.f48221d = AbstractC5157r.m8564S(bool, c5112u);
        this.f48222e = AbstractC5157r.m8564S(obj, c5112u);
        this.f48223f = new C11350Q();
        this.f48224g = new C11368e0(3, obj2);
        AbstractC11393r abstractC11393r = c11383m.f48300o;
        boolean z8 = abstractC11393r instanceof C11385n;
        AbstractC11393r abstractC11393r2 = z8 ? AbstractC11365d.f48233e : abstractC11393r instanceof C11387o ? AbstractC11365d.f48234f : abstractC11393r instanceof C11389p ? AbstractC11365d.f48235g : AbstractC11365d.f48236h;
        this.f48225h = abstractC11393r2;
        AbstractC11393r abstractC11393r3 = z8 ? AbstractC11365d.f48229a : abstractC11393r instanceof C11387o ? AbstractC11365d.f48230b : abstractC11393r instanceof C11389p ? AbstractC11365d.f48231c : AbstractC11365d.f48232d;
        this.f48226i = abstractC11393r3;
        this.f48227j = abstractC11393r2;
        this.f48228k = abstractC11393r3;
    }

    /* renamed from: a */
    public static final Object m18564a(C11363c c11363c, Object obj) {
        AbstractC11393r abstractC11393r = c11363c.f48225h;
        AbstractC11393r abstractC11393r2 = c11363c.f48227j;
        boolean m9023c = AbstractC5444k.m9023c(abstractC11393r2, abstractC11393r);
        AbstractC11393r abstractC11393r3 = c11363c.f48228k;
        if (!m9023c || !AbstractC5444k.m9023c(abstractC11393r3, c11363c.f48226i)) {
            C11328C0 c11328c0 = c11363c.f48218a;
            AbstractC11393r abstractC11393r4 = (AbstractC11393r) c11328c0.f48066a.mo350c(obj);
            int mo18609b = abstractC11393r4.mo18609b();
            boolean z8 = false;
            for (int i8 = 0; i8 < mo18609b; i8++) {
                if (abstractC11393r4.mo18608a(i8) < abstractC11393r2.mo18608a(i8) || abstractC11393r4.mo18608a(i8) > abstractC11393r3.mo18608a(i8)) {
                    abstractC11393r4.mo18612e(i8, AbstractC3487a.m6300D(abstractC11393r4.mo18608a(i8), abstractC11393r2.mo18608a(i8), abstractC11393r3.mo18608a(i8)));
                    z8 = true;
                }
            }
            if (z8) {
                return c11328c0.f48067b.mo350c(abstractC11393r4);
            }
        }
        return obj;
    }

    /* renamed from: b */
    public static final void m18565b(C11363c c11363c) {
        C11383m c11383m = c11363c.f48220c;
        c11383m.f48300o.mo18611d();
        c11383m.f48301p = Long.MIN_VALUE;
        c11363c.f48221d.setValue(Boolean.FALSE);
    }

    /* renamed from: c */
    public static Object m18566c(C11363c c11363c, Object obj, InterfaceC11381l interfaceC11381l, InterfaceC5042c interfaceC5042c, InterfaceC2717d interfaceC2717d, int i8) {
        if ((i8 & 2) != 0) {
            interfaceC11381l = c11363c.f48224g;
        }
        InterfaceC11381l interfaceC11381l2 = interfaceC11381l;
        Object mo350c = c11363c.f48218a.f48067b.mo350c(c11363c.f48220c.f48300o);
        if ((i8 & 8) != 0) {
            interfaceC5042c = null;
        }
        Object m18567d = c11363c.m18567d();
        C11328C0 c11328c0 = c11363c.f48218a;
        return C11350Q.m18553a(c11363c.f48223f, new C11359a(c11363c, mo350c, new C11384m0(interfaceC11381l2, c11328c0, m18567d, obj, (AbstractC11393r) c11328c0.f48066a.mo350c(mo350c)), c11363c.f48220c.f48301p, interfaceC5042c, null), interfaceC2717d);
    }

    /* renamed from: d */
    public final Object m18567d() {
        return this.f48220c.f48299n.getValue();
    }

    /* renamed from: e */
    public final Object m18568e(InterfaceC2717d interfaceC2717d, Object obj) {
        Object m18553a = C11350Q.m18553a(this.f48223f, new C11361b(this, obj, null), interfaceC2717d);
        return m18553a == EnumC2975a.f10724m ? m18553a : C0900B.f3255a;
    }

    /* renamed from: f */
    public final Object m18569f(AbstractC3103i abstractC3103i) {
        Object m18553a = C11350Q.m18553a(this.f48223f, new C2071F7(this, null, 2), abstractC3103i);
        return m18553a == EnumC2975a.f10724m ? m18553a : C0900B.f3255a;
    }

    public /* synthetic */ C11363c(Object obj, C11328C0 c11328c0, Object obj2, int i8) {
        this(obj, c11328c0, (i8 & 4) != 0 ? null : obj2);
    }
}
