package p170U;

import p041E6.C0900B;
import p041E6.C0907f;
import p129P.AbstractC3487a;
import p129P.AbstractC3489c;
import p137Q0.AbstractC3610F;
import p137Q0.AbstractC3641v;
import p137Q0.C3608D;
import p137Q0.C3617M;
import p137Q0.C3629j;
import p137Q0.C3640u;
import p137Q0.C3642w;
import p137Q0.C3643x;
import p180V0.AbstractC4860i;
import p180V0.C4867p;
import p180V0.C4868q;
import p180V0.C4871t;
import p186V6.InterfaceC5044e;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p198X0.C5608b;
import p222a.AbstractC5852a;
import p235b1.C6299a;
import p235b1.C6300b;
import p235b1.C6301c;
import p235b1.C6302d;
import p235b1.C6303e;
import p235b1.C6305g;
import p235b1.C6307i;
import p235b1.C6308j;
import p235b1.C6309k;
import p235b1.C6310l;
import p235b1.C6312n;
import p235b1.C6313o;
import p235b1.C6314p;
import p235b1.InterfaceC6311m;
import p333m0.AbstractC10102f;
import p359p0.AbstractC10513V;
import p359p0.AbstractC10517Z;
import p359p0.AbstractC10543s;
import p359p0.C10519a0;
import p359p0.C10525d0;
import p359p0.C10548x;
import p377r0.AbstractC10743e;
import p407v.C11394r0;

/* renamed from: U.M */
/* loaded from: classes3.dex */
public final class C4601M extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ C3617M f17836n;

    /* renamed from: o */
    public final /* synthetic */ C3617M f17837o;

    /* renamed from: p */
    public final /* synthetic */ float f17838p;

    /* renamed from: q */
    public final /* synthetic */ C11394r0 f17839q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5044e f17840r;

    /* renamed from: s */
    public final /* synthetic */ boolean f17841s;

    /* renamed from: t */
    public final /* synthetic */ C11394r0 f17842t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4601M(C3617M c3617m, C3617M c3617m2, float f8, C11394r0 c11394r0, InterfaceC5044e interfaceC5044e, boolean z8, C11394r0 c11394r02) {
        super(2);
        this.f17836n = c3617m;
        this.f17837o = c3617m2;
        this.f17838p = f8;
        this.f17839q = c11394r0;
        this.f17840r = interfaceC5044e;
        this.f17841s = z8;
        this.f17842t = c11394r02;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C3643x c3643x;
        C3642w c3642w;
        C5155q c5155q = (C5155q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C3617M c3617m = this.f17836n;
            C3617M c3617m2 = this.f17837o;
            InterfaceC6311m interfaceC6311m = AbstractC3610F.f13092d;
            C3608D c3608d = c3617m.f13123a;
            InterfaceC6311m interfaceC6311m2 = c3608d.f13072a;
            C3608D c3608d2 = c3617m2.f13123a;
            InterfaceC6311m interfaceC6311m3 = c3608d2.f13072a;
            boolean z8 = interfaceC6311m2 instanceof C6300b;
            InterfaceC6311m interfaceC6311m4 = C6310l.f25496a;
            float f8 = this.f17838p;
            if (!z8 && !(interfaceC6311m3 instanceof C6300b)) {
                long m16913w = AbstractC10513V.m16913w(interfaceC6311m2.mo10872b(), interfaceC6311m3.mo10872b(), f8);
                if (m16913w != 16) {
                    interfaceC6311m4 = new C6301c(m16913w);
                }
            } else if (z8 && (interfaceC6311m3 instanceof C6300b)) {
                AbstractC10543s abstractC10543s = (AbstractC10543s) AbstractC3610F.m6696b(f8, ((C6300b) interfaceC6311m2).f25475a, ((C6300b) interfaceC6311m3).f25475a);
                float m6458f0 = AbstractC3489c.m6458f0(((C6300b) interfaceC6311m2).f25476b, ((C6300b) interfaceC6311m3).f25476b, f8);
                if (abstractC10543s != null) {
                    if (abstractC10543s instanceof C10525d0) {
                        long m9650M = AbstractC5852a.m9650M(m6458f0, ((C10525d0) abstractC10543s).f44680a);
                        if (m9650M != 16) {
                            interfaceC6311m4 = new C6301c(m9650M);
                        }
                    } else {
                        if (!(abstractC10543s instanceof AbstractC10517Z)) {
                            throw new C0907f();
                        }
                        interfaceC6311m4 = new C6300b((AbstractC10517Z) abstractC10543s, m6458f0);
                    }
                }
            } else {
                interfaceC6311m4 = (InterfaceC6311m) AbstractC3610F.m6696b(f8, interfaceC6311m2, interfaceC6311m3);
            }
            InterfaceC6311m interfaceC6311m5 = interfaceC6311m4;
            AbstractC4860i abstractC4860i = (AbstractC4860i) AbstractC3610F.m6696b(f8, c3608d.f13077f, c3608d2.f13077f);
            long m6697c = AbstractC3610F.m6697c(c3608d.f13073b, c3608d2.f13073b, f8);
            C4871t c4871t = c3608d.f13074c;
            if (c4871t == null) {
                c4871t = C4871t.f19472s;
            }
            C4871t c4871t2 = c3608d2.f13074c;
            if (c4871t2 == null) {
                c4871t2 = C4871t.f19472s;
            }
            C4871t c4871t3 = new C4871t(AbstractC3487a.m6301E(AbstractC3489c.m6460g0(f8, c4871t.f19477m, c4871t2.f19477m), 1, 1000));
            C4867p c4867p = (C4867p) AbstractC3610F.m6696b(f8, c3608d.f13075d, c3608d2.f13075d);
            C4868q c4868q = (C4868q) AbstractC3610F.m6696b(f8, c3608d.f13076e, c3608d2.f13076e);
            String str = (String) AbstractC3610F.m6696b(f8, c3608d.f13078g, c3608d2.f13078g);
            long m6697c2 = AbstractC3610F.m6697c(c3608d.f13079h, c3608d2.f13079h, f8);
            C6299a c6299a = c3608d.f13080i;
            float f9 = c6299a != null ? c6299a.f25474a : 0.0f;
            C6299a c6299a2 = c3608d2.f13080i;
            float m6458f02 = AbstractC3489c.m6458f0(f9, c6299a2 != null ? c6299a2.f25474a : 0.0f, f8);
            C6312n c6312n = C6312n.f25497c;
            C6312n c6312n2 = c3608d.f13081j;
            if (c6312n2 == null) {
                c6312n2 = c6312n;
            }
            C6312n c6312n3 = c3608d2.f13081j;
            if (c6312n3 != null) {
                c6312n = c6312n3;
            }
            C6312n c6312n4 = new C6312n(AbstractC3489c.m6458f0(c6312n2.f25498a, c6312n.f25498a, f8), AbstractC3489c.m6458f0(c6312n2.f25499b, c6312n.f25499b, f8));
            C5608b c5608b = (C5608b) AbstractC3610F.m6696b(f8, c3608d.f13082k, c3608d2.f13082k);
            long m16913w2 = AbstractC10513V.m16913w(c3608d.f13083l, c3608d2.f13083l, f8);
            C6308j c6308j = (C6308j) AbstractC3610F.m6696b(f8, c3608d.f13084m, c3608d2.f13084m);
            C10519a0 c10519a0 = c3608d.f13085n;
            if (c10519a0 == null) {
                c10519a0 = new C10519a0(7, 0L);
            }
            C10519a0 c10519a02 = c3608d2.f13085n;
            if (c10519a02 == null) {
                c10519a02 = new C10519a0(7, 0L);
            }
            C10519a0 c10519a03 = new C10519a0(AbstractC10513V.m16913w(c10519a0.f44661a, c10519a02.f44661a, f8), AbstractC10102f.m16066n0(c10519a0.f44662b, c10519a02.f44662b, f8), AbstractC3489c.m6458f0(c10519a0.f44663c, c10519a02.f44663c, f8));
            C3643x c3643x2 = c3608d.f13086o;
            if (c3643x2 == null && c3608d2.f13086o == null) {
                c3643x = null;
            } else {
                if (c3643x2 == null) {
                    c3643x2 = C3643x.f13208a;
                }
                c3643x = c3643x2;
            }
            C3608D c3608d3 = new C3608D(interfaceC6311m5, m6697c, c4871t3, c4867p, c4868q, abstractC4860i, str, m6697c2, new C6299a(m6458f02), c6312n4, c5608b, m16913w2, c6308j, c10519a03, c3643x, (AbstractC10743e) AbstractC3610F.m6696b(f8, c3608d.f13087p, c3608d2.f13087p));
            int i8 = AbstractC3641v.f13205b;
            C3640u c3640u = c3617m.f13124b;
            C6307i c6307i = new C6307i(c3640u.f13195a);
            C3640u c3640u2 = c3617m2.f13124b;
            int i9 = ((C6307i) AbstractC3610F.m6696b(f8, c6307i, new C6307i(c3640u2.f13195a))).f25490a;
            int i10 = ((C6309k) AbstractC3610F.m6696b(f8, new C6309k(c3640u.f13196b), new C6309k(c3640u2.f13196b))).f25495a;
            long m6697c3 = AbstractC3610F.m6697c(c3640u.f13197c, c3640u2.f13197c, f8);
            C6313o c6313o = c3640u.f13198d;
            if (c6313o == null) {
                c6313o = C6313o.f25500c;
            }
            C6313o c6313o2 = c3640u2.f13198d;
            if (c6313o2 == null) {
                c6313o2 = C6313o.f25500c;
            }
            C6313o c6313o3 = new C6313o(AbstractC3610F.m6697c(c6313o.f25501a, c6313o2.f25501a, f8), AbstractC3610F.m6697c(c6313o.f25502b, c6313o2.f25502b, f8));
            C3642w c3642w2 = c3640u.f13199e;
            C3642w c3642w3 = c3640u2.f13199e;
            if (c3642w2 == null && c3642w3 == null) {
                c3642w = null;
            } else {
                C3642w c3642w4 = C3642w.f13206b;
                if (c3642w2 == null) {
                    c3642w2 = c3642w4;
                }
                if (c3642w3 == null) {
                    c3642w3 = c3642w4;
                }
                boolean z9 = c3642w2.f13207a;
                boolean z10 = c3642w3.f13207a;
                if (z9 != z10) {
                    ((C3629j) AbstractC3610F.m6696b(f8, new C3629j(), new C3629j())).getClass();
                    c3642w2 = new C3642w(((Boolean) AbstractC3610F.m6696b(f8, Boolean.valueOf(z9), Boolean.valueOf(z10))).booleanValue());
                }
                c3642w = c3642w2;
            }
            C3617M c3617m3 = new C3617M(c3608d3, new C3640u(i9, i10, m6697c3, c6313o3, c3642w, (C6305g) AbstractC3610F.m6696b(f8, c3640u.f13200f, c3640u2.f13200f), ((C6303e) AbstractC3610F.m6696b(f8, new C6303e(c3640u.f13201g), new C6303e(c3640u2.f13201g))).f25480a, ((C6302d) AbstractC3610F.m6696b(f8, new C6302d(c3640u.f13202h), new C6302d(c3640u2.f13202h))).f25478a, (C6314p) AbstractC3610F.m6696b(f8, c3640u.f13203i, c3640u2.f13203i)));
            if (this.f17841s) {
                c3617m3 = C3617M.m6723a(c3617m3, ((C10548x) this.f17842t.f48342v.getValue()).f44723a, 0L, null, null, 0L, null, null, 0, 0L, null, 16777214);
            }
            AbstractC4610W.m7672b(((C10548x) this.f17839q.f48342v.getValue()).f44723a, c3617m3, this.f17840r, c5155q, 0);
        }
        return C0900B.f3255a;
    }
}
