package p035E;

import android.os.Bundle;
import p041E6.C0900B;
import p044F0.AbstractC1022e0;
import p044F0.C1028h0;
import p044F0.InterfaceC1041r;
import p050F6.C1157z;
import p186V6.InterfaceC5042c;
import p188W.C5128c0;
import p188W.C5136g0;
import p188W.InterfaceC5113U0;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p195W6.C5453t;
import p195W6.C5454u;
import p206Y.C5707d;
import p247c4.C6491A;
import p293h7.InterfaceC7631D;
import p350o0.C10334d;
import p407v.AbstractC11365d;
import p407v.AbstractC11375i;
import p407v.C11335G;
import p407v.C11341J;
import p407v.C11363c;
import p407v.C11379k;
import p407v.C11383m;
import p407v.C11384m0;
import p445z3.AbstractC12403y;
import p445z3.C12363D;
import p445z3.C12391m;

/* renamed from: E.S */
/* loaded from: classes.dex */
public final class C0661S extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f2340n;

    /* renamed from: o */
    public final /* synthetic */ Object f2341o;

    /* renamed from: p */
    public final /* synthetic */ Object f2342p;

    /* renamed from: q */
    public final /* synthetic */ Object f2343q;

    /* renamed from: r */
    public final /* synthetic */ Object f2344r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0661S(Object obj, Object obj2, Object obj3, Object obj4, int i8) {
        super(1);
        this.f2340n = i8;
        this.f2341o = obj;
        this.f2342p = obj2;
        this.f2343q = obj3;
        this.f2344r = obj4;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        InterfaceC1041r mo2091i;
        boolean z8;
        switch (this.f2340n) {
            case 0:
                C6491A c6491a = new C6491A((C0656M) this.f2342p, (C1028h0) this.f2343q, (InterfaceC0706s0) this.f2344r, 3);
                C0676d0 c0676d0 = (C0676d0) this.f2341o;
                c0676d0.f2388c = c6491a;
                break;
            case 1:
                InterfaceC1041r interfaceC1041r = (InterfaceC1041r) obj;
                C10334d m2127e = AbstractC1022e0.m2127e(interfaceC1041r);
                ((C5128c0) this.f2341o).m8387g(m2127e.f44135a);
                ((C5128c0) this.f2342p).m8387g(m2127e.f44136b);
                InterfaceC1041r mo2091i2 = interfaceC1041r.mo2091i();
                InterfaceC1041r mo2093m = (mo2091i2 == null || (mo2091i = mo2091i2.mo2091i()) == null) ? null : mo2091i.mo2093m();
                if (mo2093m != null) {
                    C10334d m2127e2 = AbstractC1022e0.m2127e(mo2093m);
                    ((C5128c0) this.f2343q).m8387g(m2127e2.f44137c);
                    ((C5128c0) this.f2344r).m8387g(m2127e2.f44136b);
                }
                break;
            case 2:
                C11379k c11379k = (C11379k) obj;
                C11363c c11363c = (C11363c) this.f2341o;
                AbstractC11365d.m18588s(c11379k, c11363c.f48220c);
                C5136g0 c5136g0 = c11379k.f48287e;
                Object m18564a = C11363c.m18564a(c11363c, c5136g0.getValue());
                boolean m9023c = AbstractC5444k.m9023c(m18564a, c5136g0.getValue());
                InterfaceC5042c interfaceC5042c = (InterfaceC5042c) this.f2343q;
                if (!m9023c) {
                    c11363c.f48220c.f48299n.setValue(m18564a);
                    ((C11383m) this.f2342p).f48299n.setValue(m18564a);
                    if (interfaceC5042c != null) {
                        interfaceC5042c.mo350c(c11363c);
                    }
                    c11379k.m18604a();
                    ((C5453t) this.f2344r).f22109m = true;
                } else if (interfaceC5042c != null) {
                    interfaceC5042c.mo350c(c11363c);
                }
                break;
            case 3:
                long longValue = ((Number) obj).longValue();
                InterfaceC5113U0 interfaceC5113U0 = (InterfaceC5113U0) ((InterfaceC5122Z) this.f2341o).getValue();
                long longValue2 = interfaceC5113U0 != null ? ((Number) interfaceC5113U0.getValue()).longValue() : longValue;
                C11341J c11341j = (C11341J) this.f2342p;
                long j8 = c11341j.f48110c;
                C5707d c5707d = c11341j.f48108a;
                InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f2344r;
                int i8 = 0;
                C5454u c5454u = (C5454u) this.f2343q;
                if (j8 == Long.MIN_VALUE || c5454u.f22110m != AbstractC11365d.m18583n(interfaceC7631D.mo3532l())) {
                    c11341j.f48110c = longValue;
                    int i9 = c5707d.f22632o;
                    if (i9 > 0) {
                        Object[] objArr = c5707d.f22630m;
                        int i10 = 0;
                        do {
                            ((C11335G) objArr[i10]).f48093s = true;
                            i10++;
                        } while (i10 < i9);
                    }
                    c5454u.f22110m = AbstractC11365d.m18583n(interfaceC7631D.mo3532l());
                }
                float f8 = c5454u.f22110m;
                if (f8 == 0.0f) {
                    int i11 = c5707d.f22632o;
                    if (i11 > 0) {
                        Object[] objArr2 = c5707d.f22630m;
                        do {
                            C11335G c11335g = (C11335G) objArr2[i8];
                            c11335g.f48090p.setValue(c11335g.f48091q.f48306c);
                            c11335g.f48093s = true;
                            i8++;
                        } while (i8 < i11);
                    }
                } else {
                    long j9 = (long) ((longValue2 - c11341j.f48110c) / f8);
                    int i12 = c5707d.f22632o;
                    if (i12 > 0) {
                        Object[] objArr3 = c5707d.f22630m;
                        int i13 = 0;
                        z8 = true;
                        do {
                            C11335G c11335g2 = (C11335G) objArr3[i13];
                            if (!c11335g2.f48092r) {
                                c11335g2.f48095u.f48109b.setValue(Boolean.FALSE);
                                if (c11335g2.f48093s) {
                                    c11335g2.f48093s = false;
                                    c11335g2.f48094t = j9;
                                }
                                long j10 = j9 - c11335g2.f48094t;
                                c11335g2.f48090p.setValue(c11335g2.f48091q.mo18594c(j10));
                                C11384m0 c11384m0 = c11335g2.f48091q;
                                c11384m0.getClass();
                                c11335g2.f48092r = AbstractC11375i.m18600a(c11384m0, j10);
                            }
                            if (!c11335g2.f48092r) {
                                z8 = false;
                            }
                            i13++;
                        } while (i13 < i12);
                    } else {
                        z8 = true;
                    }
                    c11341j.f48111d.setValue(Boolean.valueOf(!z8));
                }
                break;
            default:
                C12391m c12391m = (C12391m) obj;
                AbstractC5444k.m9028h(c12391m, "it");
                ((C5453t) this.f2341o).f22109m = true;
                ((C12363D) this.f2342p).m19581a((AbstractC12403y) this.f2343q, (Bundle) this.f2344r, c12391m, C1157z.f3959m);
                break;
        }
        return C0900B.f3255a;
    }
}
