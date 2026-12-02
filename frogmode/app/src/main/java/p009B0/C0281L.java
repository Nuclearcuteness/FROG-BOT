package p009B0;

import p062H0.AbstractC1382g;
import p070I0.InterfaceC1614j1;
import p093K6.C2724k;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2723j;
import p102L6.EnumC2975a;
import p111M6.AbstractC3095a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p244c1.InterfaceC6447b;
import p293h7.AbstractC7635F;
import p293h7.C7636F0;
import p293h7.C7691l;
import p333m0.AbstractC10102f;
import p350o0.C10336f;

/* renamed from: B0.L */
/* loaded from: classes.dex */
public final class C0281L implements InterfaceC6447b, InterfaceC2717d {

    /* renamed from: m */
    public final C7691l f912m;

    /* renamed from: n */
    public final /* synthetic */ C0283N f913n;

    /* renamed from: o */
    public C7691l f914o;

    /* renamed from: p */
    public EnumC0294k f915p = EnumC0294k.f958n;

    /* renamed from: q */
    public final /* synthetic */ C0283N f916q;

    public C0281L(C0283N c0283n, C7691l c7691l) {
        this.f916q = c0283n;
        this.f912m = c7691l;
        this.f913n = c0283n;
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: F */
    public final int mo609F(long j8) {
        return this.f913n.mo609F(j8);
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: H */
    public final float mo610H(long j8) {
        C0283N c0283n = this.f913n;
        c0283n.getClass();
        return AbstractC5147m.m8435f(j8, c0283n);
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: N */
    public final int mo611N(float f8) {
        C0283N c0283n = this.f913n;
        c0283n.getClass();
        return AbstractC5147m.m8433d(f8, c0283n);
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: T */
    public final long mo612T(long j8) {
        C0283N c0283n = this.f913n;
        c0283n.getClass();
        return AbstractC5147m.m8438i(j8, c0283n);
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: V */
    public final float mo613V(long j8) {
        C0283N c0283n = this.f913n;
        c0283n.getClass();
        return AbstractC5147m.m8437h(j8, c0283n);
    }

    /* renamed from: a */
    public final Object m614a(EnumC0294k enumC0294k, AbstractC3095a abstractC3095a) {
        C7691l c7691l = new C7691l(1, AbstractC4759u.m7870L(abstractC3095a));
        c7691l.m13310u();
        this.f915p = enumC0294k;
        this.f914o = c7691l;
        Object m13309t = c7691l.m13309t();
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        return m13309t;
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: b */
    public final float mo615b() {
        return this.f913n.mo615b();
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: c0 */
    public final long mo616c0(float f8) {
        return this.f913n.mo616c0(f8);
    }

    /* renamed from: d */
    public final long m617d() {
        C0283N c0283n = this.f916q;
        c0283n.getClass();
        long m8438i = AbstractC5147m.m8438i(AbstractC1382g.m3016q(c0283n).f4648G.mo2836g(), c0283n);
        long j8 = c0283n.f927I;
        return AbstractC10102f.m16043J(Math.max(0.0f, C10336f.m16555e(m8438i) - ((int) (j8 >> 32))) / 2.0f, Math.max(0.0f, C10336f.m16552b(m8438i) - ((int) (j8 & 4294967295L))) / 2.0f);
    }

    /* renamed from: e */
    public final InterfaceC1614j1 m618e() {
        C0283N c0283n = this.f916q;
        c0283n.getClass();
        return AbstractC1382g.m3016q(c0283n).f4648G;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /* JADX WARN: Type inference failed for: r7v0, types: [long] */
    /* JADX WARN: Type inference failed for: r7v1, types: [h7.l0] */
    /* JADX WARN: Type inference failed for: r7v4, types: [h7.l0] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r9v0, types: [V6.e] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m619f(long j8, InterfaceC5044e interfaceC5044e, AbstractC3095a abstractC3095a) {
        C0278I c0278i;
        int i8;
        C7691l c7691l;
        try {
            if (abstractC3095a instanceof C0278I) {
                c0278i = (C0278I) abstractC3095a;
                int i9 = c0278i.f905s;
                if ((i9 & Integer.MIN_VALUE) != 0) {
                    c0278i.f905s = i9 - Integer.MIN_VALUE;
                    Object obj = c0278i.f903q;
                    EnumC2975a enumC2975a = EnumC2975a.f10724m;
                    i8 = c0278i.f905s;
                    if (i8 != 0) {
                        AbstractC4759u.m7881Y(obj);
                        if (j8 <= 0 && (c7691l = this.f914o) != null) {
                            c7691l.mo623k(AbstractC4759u.m7903z(new C0295l(j8)));
                        }
                        C7636F0 m13243x = AbstractC7635F.m13243x(this.f916q.m13357m0(), null, null, new C0279J(j8, this, null), 3);
                        c0278i.f902p = m13243x;
                        c0278i.f905s = 1;
                        obj = interfaceC5044e.mo3i(this, c0278i);
                        j8 = m13243x;
                        if (obj == enumC2975a) {
                            return enumC2975a;
                        }
                    } else {
                        if (i8 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C7636F0 c7636f0 = c0278i.f902p;
                        AbstractC4759u.m7881Y(obj);
                        j8 = c7636f0;
                    }
                    return obj;
                }
            }
            if (i8 != 0) {
            }
            return obj;
        } finally {
            j8.mo13203c(C0285b.f930m);
        }
        c0278i = new C0278I(this, abstractC3095a);
        Object obj2 = c0278i.f903q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c0278i.f905s;
    }

    @Override // p093K6.InterfaceC2717d
    /* renamed from: h */
    public final InterfaceC2723j mo620h() {
        return C2724k.f9706m;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m621i(long j8, InterfaceC5044e interfaceC5044e, AbstractC3095a abstractC3095a) {
        C0280K c0280k;
        int i8;
        try {
            if (abstractC3095a instanceof C0280K) {
                c0280k = (C0280K) abstractC3095a;
                int i9 = c0280k.f911r;
                if ((i9 & Integer.MIN_VALUE) != 0) {
                    c0280k.f911r = i9 - Integer.MIN_VALUE;
                    Object obj = c0280k.f909p;
                    Object obj2 = EnumC2975a.f10724m;
                    i8 = c0280k.f911r;
                    if (i8 == 0) {
                        if (i8 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    }
                    AbstractC4759u.m7881Y(obj);
                    c0280k.f911r = 1;
                    Object m619f = m619f(j8, interfaceC5044e, c0280k);
                    return m619f == obj2 ? obj2 : m619f;
                }
            }
            if (i8 == 0) {
            }
        } catch (C0295l unused) {
            return null;
        }
        c0280k = new C0280K(this, abstractC3095a);
        Object obj3 = c0280k.f909p;
        Object obj22 = EnumC2975a.f10724m;
        i8 = c0280k.f911r;
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: i0 */
    public final float mo622i0(int i8) {
        return this.f913n.mo622i0(i8);
    }

    @Override // p093K6.InterfaceC2717d
    /* renamed from: k */
    public final void mo623k(Object obj) {
        C0283N c0283n = this.f916q;
        synchronized (c0283n.f924F) {
            c0283n.f924F.m9513m(this);
        }
        this.f912m.mo623k(obj);
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: k0 */
    public final float mo624k0(float f8) {
        return f8 / this.f913n.mo615b();
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: p */
    public final float mo625p() {
        return this.f913n.mo625p();
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: v */
    public final long mo626v(long j8) {
        C0283N c0283n = this.f913n;
        c0283n.getClass();
        return AbstractC5147m.m8436g(j8, c0283n);
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: y */
    public final float mo627y(float f8) {
        return this.f913n.mo615b() * f8;
    }
}
