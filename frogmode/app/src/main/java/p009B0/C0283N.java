package p009B0;

import java.util.ArrayList;
import p008B.C0208P;
import p041E6.C0900B;
import p062H0.AbstractC1382g;
import p062H0.InterfaceC1405r0;
import p093K6.C2725l;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p206Y.C5707d;
import p244c1.InterfaceC6447b;
import p293h7.AbstractC7635F;
import p293h7.C7636F0;
import p293h7.C7691l;
import p293h7.EnumC7633E;
import p295i0.AbstractC7737p;

/* renamed from: B0.N */
/* loaded from: classes.dex */
public final class C0283N extends AbstractC7737p implements InterfaceC6447b, InterfaceC1405r0 {

    /* renamed from: A */
    public Object f919A;

    /* renamed from: B */
    public Object[] f920B;

    /* renamed from: C */
    public InterfaceC5044e f921C;

    /* renamed from: D */
    public C7636F0 f922D;

    /* renamed from: H */
    public C0293j f926H;

    /* renamed from: z */
    public Object f928z;

    /* renamed from: E */
    public C0293j f923E = AbstractC0276G.f900a;

    /* renamed from: F */
    public final C5707d f924F = new C5707d(new C0281L[16]);

    /* renamed from: G */
    public final C5707d f925G = new C5707d(new C0281L[16]);

    /* renamed from: I */
    public long f927I = 0;

    public C0283N(Object obj, Object obj2, Object[] objArr, InterfaceC5044e interfaceC5044e) {
        this.f928z = obj;
        this.f919A = obj2;
        this.f920B = objArr;
        this.f921C = interfaceC5044e;
    }

    /* renamed from: A0 */
    public final void m628A0() {
        C7636F0 c7636f0 = this.f922D;
        if (c7636f0 != null) {
            c7636f0.mo13331G(new C0271B(0));
            this.f922D = null;
        }
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Object, java.util.List] */
    @Override // p062H0.InterfaceC1405r0
    /* renamed from: B */
    public final void mo629B(C0293j c0293j, EnumC0294k enumC0294k, long j8) {
        this.f927I = j8;
        if (enumC0294k == EnumC0294k.f957m) {
            this.f923E = c0293j;
        }
        if (this.f922D == null) {
            this.f922D = AbstractC7635F.m13243x(m13357m0(), null, EnumC7633E.f31446p, new C0282M(this, null), 1);
        }
        m636z0(c0293j, enumC0294k);
        ?? r52 = c0293j.f953a;
        int size = r52.size();
        int i8 = 0;
        while (true) {
            if (i8 >= size) {
                c0293j = null;
                break;
            } else if (!AbstractC0277H.m599d((C0305v) r52.get(i8))) {
                break;
            } else {
                i8++;
            }
        }
        this.f926H = c0293j;
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: F */
    public final int mo609F(long j8) {
        return Math.round(mo613V(j8));
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: H */
    public final /* synthetic */ float mo610H(long j8) {
        return AbstractC5147m.m8435f(j8, this);
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: N */
    public final /* synthetic */ int mo611N(float f8) {
        return AbstractC5147m.m8433d(f8, this);
    }

    @Override // p062H0.InterfaceC1405r0
    /* renamed from: S */
    public final /* synthetic */ boolean mo630S() {
        return false;
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: T */
    public final /* synthetic */ long mo612T(long j8) {
        return AbstractC5147m.m8438i(j8, this);
    }

    @Override // p062H0.InterfaceC1405r0
    /* renamed from: U */
    public final void mo631U() {
        m628A0();
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: V */
    public final /* synthetic */ float mo613V(long j8) {
        return AbstractC5147m.m8437h(j8, this);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
    @Override // p062H0.InterfaceC1405r0
    /* renamed from: W */
    public final void mo632W() {
        C0293j c0293j = this.f926H;
        if (c0293j == null) {
            return;
        }
        ?? r12 = c0293j.f953a;
        int size = r12.size();
        for (int i8 = 0; i8 < size; i8++) {
            if (((C0305v) r12.get(i8)).m699f()) {
                ArrayList arrayList = new ArrayList(r12.size());
                int size2 = r12.size();
                for (int i9 = 0; i9 < size2; i9++) {
                    C0305v c0305v = (C0305v) r12.get(i9);
                    long m697d = c0305v.m697d();
                    long m698e = c0305v.m698e();
                    arrayList.add(new C0305v(m697d, c0305v.m705l(), m698e, c0305v.m700g(), c0305v.m705l(), c0305v.m698e(), c0305v.m699f(), c0305v.m699f()));
                }
                C0293j c0293j2 = new C0293j(arrayList, null);
                this.f923E = c0293j2;
                m636z0(c0293j2, EnumC0294k.f957m);
                m636z0(c0293j2, EnumC0294k.f958n);
                m636z0(c0293j2, EnumC0294k.f959o);
                this.f926H = null;
                return;
            }
        }
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: b */
    public final float mo615b() {
        return AbstractC1382g.m3016q(this).f4646E.mo615b();
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: c0 */
    public final long mo616c0(float f8) {
        return AbstractC5147m.m8439j(mo624k0(f8), this);
    }

    @Override // p062H0.InterfaceC1405r0
    /* renamed from: g0 */
    public final /* synthetic */ void mo633g0() {
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: i0 */
    public final float mo622i0(int i8) {
        return i8 / mo615b();
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: k0 */
    public final float mo624k0(float f8) {
        return f8 / mo615b();
    }

    @Override // p062H0.InterfaceC1405r0
    /* renamed from: l */
    public final void mo634l() {
        m628A0();
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: p */
    public final float mo625p() {
        return AbstractC1382g.m3016q(this).f4646E.mo625p();
    }

    @Override // p295i0.AbstractC7737p
    /* renamed from: r0 */
    public final void mo21r0() {
        m628A0();
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: v */
    public final /* synthetic */ long mo626v(long j8) {
        return AbstractC5147m.m8436g(j8, this);
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: y */
    public final float mo627y(float f8) {
        return mo615b() * f8;
    }

    /* renamed from: y0 */
    public final Object m635y0(InterfaceC5044e interfaceC5044e, InterfaceC2717d interfaceC2717d) {
        C7691l c7691l = new C7691l(1, AbstractC4759u.m7870L(interfaceC2717d));
        c7691l.m13310u();
        C0281L c0281l = new C0281L(this, c7691l);
        synchronized (this.f924F) {
            this.f924F.m9502b(c0281l);
            new C2725l(AbstractC4759u.m7870L(AbstractC4759u.m7902y(c0281l, c0281l, interfaceC5044e)), EnumC2975a.f10724m).mo623k(C0900B.f3255a);
        }
        c7691l.m13312w(new C0208P(1, c0281l));
        return c7691l.m13309t();
    }

    /* renamed from: z0 */
    public final void m636z0(C0293j c0293j, EnumC0294k enumC0294k) {
        C7691l c7691l;
        C7691l c7691l2;
        synchronized (this.f924F) {
            C5707d c5707d = this.f925G;
            c5707d.m9503c(c5707d.f22632o, this.f924F);
        }
        try {
            int ordinal = enumC0294k.ordinal();
            if (ordinal != 0) {
                if (ordinal == 1) {
                    C5707d c5707d2 = this.f925G;
                    int i8 = c5707d2.f22632o;
                    if (i8 > 0) {
                        int i9 = i8 - 1;
                        Object[] objArr = c5707d2.f22630m;
                        do {
                            C0281L c0281l = (C0281L) objArr[i9];
                            if (enumC0294k == c0281l.f915p && (c7691l2 = c0281l.f914o) != null) {
                                c0281l.f914o = null;
                                c7691l2.mo623k(c0293j);
                            }
                            i9--;
                        } while (i9 >= 0);
                    }
                } else if (ordinal != 2) {
                }
            }
            C5707d c5707d3 = this.f925G;
            int i10 = c5707d3.f22632o;
            if (i10 > 0) {
                Object[] objArr2 = c5707d3.f22630m;
                int i11 = 0;
                do {
                    C0281L c0281l2 = (C0281L) objArr2[i11];
                    if (enumC0294k == c0281l2.f915p && (c7691l = c0281l2.f914o) != null) {
                        c0281l2.f914o = null;
                        c7691l.mo623k(c0293j);
                    }
                    i11++;
                } while (i11 < i10);
            }
        } finally {
            this.f925G.m9507g();
        }
    }
}
