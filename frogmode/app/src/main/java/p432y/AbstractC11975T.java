package p432y;

import p000A.C0000a;
import p000A.C0001b;
import p000A.C0002c;
import p000A.C0013n;
import p005A4.AbstractC0165m;
import p009B0.AbstractC0276G;
import p009B0.C0283N;
import p009B0.C0293j;
import p009B0.EnumC0294k;
import p041E6.C0900B;
import p062H0.AbstractC1398o;
import p062H0.InterfaceC1394m;
import p062H0.InterfaceC1405r0;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p313j7.C8947e;

/* renamed from: y.T */
/* loaded from: classes.dex */
public abstract class AbstractC11975T extends AbstractC1398o implements InterfaceC1405r0, InterfaceC1394m {

    /* renamed from: B */
    public EnumC11999d0 f50592B;

    /* renamed from: C */
    public AbstractC5445l f50593C;

    /* renamed from: D */
    public boolean f50594D;

    /* renamed from: E */
    public C0013n f50595E;

    /* renamed from: F */
    public C8947e f50596F;

    /* renamed from: G */
    public C0001b f50597G;

    /* renamed from: H */
    public boolean f50598H;

    /* renamed from: I */
    public C0283N f50599I;

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC11975T(InterfaceC5042c interfaceC5042c, boolean z8, C0013n c0013n, EnumC11999d0 enumC11999d0) {
        this.f50592B = enumC11999d0;
        this.f50593C = (AbstractC5445l) interfaceC5042c;
        this.f50594D = z8;
        this.f50595E = c0013n;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* renamed from: B0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m19197B0(AbstractC11975T abstractC11975T, AbstractC3097c abstractC3097c) {
        C11964N c11964n;
        int i8;
        abstractC11975T.getClass();
        if (abstractC3097c instanceof C11964N) {
            c11964n = (C11964N) abstractC3097c;
            int i9 = c11964n.f50553s;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c11964n.f50553s = i9 - Integer.MIN_VALUE;
                Object obj = c11964n.f50551q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c11964n.f50553s;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C0001b c0001b = abstractC11975T.f50597G;
                    if (c0001b != null) {
                        C0013n c0013n = abstractC11975T.f50595E;
                        if (c0013n != null) {
                            C0000a c0000a = new C0000a(c0001b);
                            c11964n.f50550p = abstractC11975T;
                            c11964n.f50553s = 1;
                            if (c0013n.m7b(c0000a, c11964n) == enumC2975a) {
                                return enumC2975a;
                            }
                        }
                    }
                    abstractC11975T.mo19178H0(0L);
                    return C0900B.f3255a;
                }
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                abstractC11975T = c11964n.f50550p;
                AbstractC4759u.m7881Y(obj);
                abstractC11975T.f50597G = null;
                abstractC11975T.mo19178H0(0L);
                return C0900B.f3255a;
            }
        }
        c11964n = new C11964N(abstractC11975T, abstractC3097c);
        Object obj2 = c11964n.f50551q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c11964n.f50553s;
        if (i8 != 0) {
        }
        abstractC11975T.f50597G = null;
        abstractC11975T.mo19178H0(0L);
        return C0900B.f3255a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x005d, code lost:
    
        if (r2.m7b(r5, r0) == r1) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* renamed from: C0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m19198C0(AbstractC11975T abstractC11975T, C12040t c12040t, AbstractC3097c abstractC3097c) {
        C11966O c11966o;
        int i8;
        C0001b c0001b;
        C0013n c0013n;
        AbstractC11975T abstractC11975T2;
        C0001b c0001b2;
        abstractC11975T.getClass();
        if (abstractC3097c instanceof C11966O) {
            c11966o = (C11966O) abstractC3097c;
            int i9 = c11966o.f50562u;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c11966o.f50562u = i9 - Integer.MIN_VALUE;
                Object obj = c11966o.f50560s;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c11966o.f50562u;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C0001b c0001b3 = abstractC11975T.f50597G;
                    if (c0001b3 != null && (r2 = abstractC11975T.f50595E) != null) {
                        C0000a c0000a = new C0000a(c0001b3);
                        c11966o.f50557p = abstractC11975T;
                        c11966o.f50558q = c12040t;
                        c11966o.f50562u = 1;
                    }
                } else {
                    if (i8 != 1) {
                        if (i8 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c0001b2 = c11966o.f50559r;
                        c12040t = c11966o.f50558q;
                        abstractC11975T2 = c11966o.f50557p;
                        AbstractC4759u.m7881Y(obj);
                        c0001b = c0001b2;
                        abstractC11975T = abstractC11975T2;
                        abstractC11975T.f50597G = c0001b;
                        abstractC11975T.mo19177G0(c12040t.m19218a());
                        return C0900B.f3255a;
                    }
                    c12040t = c11966o.f50558q;
                    abstractC11975T = c11966o.f50557p;
                    AbstractC4759u.m7881Y(obj);
                }
                c0001b = new C0001b();
                c0013n = abstractC11975T.f50595E;
                if (c0013n != null) {
                    c11966o.f50557p = abstractC11975T;
                    c11966o.f50558q = c12040t;
                    c11966o.f50559r = c0001b;
                    c11966o.f50562u = 2;
                    if (c0013n.m7b(c0001b, c11966o) != enumC2975a) {
                        abstractC11975T2 = abstractC11975T;
                        c0001b2 = c0001b;
                        c0001b = c0001b2;
                        abstractC11975T = abstractC11975T2;
                    }
                    return enumC2975a;
                }
                abstractC11975T.f50597G = c0001b;
                abstractC11975T.mo19177G0(c12040t.m19218a());
                return C0900B.f3255a;
            }
        }
        c11966o = new C11966O(abstractC11975T, abstractC3097c);
        Object obj2 = c11966o.f50560s;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c11966o.f50562u;
        if (i8 != 0) {
        }
        c0001b = new C0001b();
        c0013n = abstractC11975T.f50595E;
        if (c0013n != null) {
        }
        abstractC11975T.f50597G = c0001b;
        abstractC11975T.mo19177G0(c12040t.m19218a());
        return C0900B.f3255a;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* renamed from: D0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m19199D0(AbstractC11975T abstractC11975T, C12042u c12042u, AbstractC3097c abstractC3097c) {
        C11968P c11968p;
        int i8;
        abstractC11975T.getClass();
        if (abstractC3097c instanceof C11968P) {
            c11968p = (C11968P) abstractC3097c;
            int i9 = c11968p.f50569t;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c11968p.f50569t = i9 - Integer.MIN_VALUE;
                Object obj = c11968p.f50567r;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c11968p.f50569t;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C0001b c0001b = abstractC11975T.f50597G;
                    if (c0001b != null) {
                        C0013n c0013n = abstractC11975T.f50595E;
                        if (c0013n != null) {
                            C0002c c0002c = new C0002c(c0001b);
                            c11968p.f50565p = abstractC11975T;
                            c11968p.f50566q = c12042u;
                            c11968p.f50569t = 1;
                            if (c0013n.m7b(c0002c, c11968p) == enumC2975a) {
                                return enumC2975a;
                            }
                        }
                    }
                    abstractC11975T.mo19178H0(c12042u.m19219a());
                    return C0900B.f3255a;
                }
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c12042u = c11968p.f50566q;
                abstractC11975T = c11968p.f50565p;
                AbstractC4759u.m7881Y(obj);
                abstractC11975T.f50597G = null;
                abstractC11975T.mo19178H0(c12042u.m19219a());
                return C0900B.f3255a;
            }
        }
        c11968p = new C11968P(abstractC11975T, abstractC3097c);
        Object obj2 = c11968p.f50567r;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c11968p.f50569t;
        if (i8 != 0) {
        }
        abstractC11975T.f50597G = null;
        abstractC11975T.mo19178H0(c12042u.m19219a());
        return C0900B.f3255a;
    }

    /* renamed from: B */
    public void mo629B(C0293j c0293j, EnumC0294k enumC0294k, long j8) {
        if (this.f50594D && this.f50599I == null) {
            C11962M c11962m = new C11962M(this, null);
            C0293j c0293j2 = AbstractC0276G.f900a;
            C0283N c0283n = new C0283N(null, null, null, c11962m);
            m3093y0(c0283n);
            this.f50599I = c0283n;
        }
        C0283N c0283n2 = this.f50599I;
        if (c0283n2 != null) {
            c0283n2.mo629B(c0293j, enumC0294k, j8);
        }
    }

    /* renamed from: E0 */
    public final void m19200E0() {
        C0001b c0001b = this.f50597G;
        if (c0001b != null) {
            C0013n c0013n = this.f50595E;
            if (c0013n != null) {
                c0013n.m8c(new C0000a(c0001b));
            }
            this.f50597G = null;
        }
    }

    /* renamed from: F0 */
    public abstract Object mo19176F0(C11970Q c11970q, C11973S c11973s);

    /* renamed from: G0 */
    public abstract void mo19177G0(long j8);

    /* renamed from: H0 */
    public abstract void mo19178H0(long j8);

    /* renamed from: I0 */
    public abstract boolean mo19179I0();

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: J0 */
    public final void m19201J0(InterfaceC5042c interfaceC5042c, boolean z8, C0013n c0013n, EnumC11999d0 enumC11999d0, boolean z9) {
        C0283N c0283n;
        this.f50593C = (AbstractC5445l) interfaceC5042c;
        boolean z10 = true;
        if (this.f50594D != z8) {
            this.f50594D = z8;
            if (!z8) {
                m19200E0();
                C0283N c0283n2 = this.f50599I;
                if (c0283n2 != null) {
                    m3094z0(c0283n2);
                }
                this.f50599I = null;
            }
            z9 = true;
        }
        if (!AbstractC5444k.m9023c(this.f50595E, c0013n)) {
            m19200E0();
            this.f50595E = c0013n;
        }
        if (this.f50592B != enumC11999d0) {
            this.f50592B = enumC11999d0;
        } else {
            z10 = z9;
        }
        if (!z10 || (c0283n = this.f50599I) == null) {
            return;
        }
        c0283n.m628A0();
    }

    @Override // p062H0.InterfaceC1405r0
    /* renamed from: S */
    public final /* synthetic */ boolean mo630S() {
        return false;
    }

    @Override // p062H0.InterfaceC1405r0
    /* renamed from: U */
    public final /* synthetic */ void mo631U() {
        AbstractC0165m.m402n(this);
    }

    @Override // p062H0.InterfaceC1405r0
    /* renamed from: W */
    public final void mo632W() {
        C0283N c0283n = this.f50599I;
        if (c0283n != null) {
            c0283n.mo632W();
        }
    }

    @Override // p062H0.InterfaceC1405r0
    /* renamed from: g0 */
    public final /* synthetic */ void mo633g0() {
    }

    @Override // p062H0.InterfaceC1405r0
    /* renamed from: l */
    public final /* synthetic */ void mo634l() {
        AbstractC0165m.m401m(this);
    }

    @Override // p295i0.AbstractC7737p
    /* renamed from: r0 */
    public final void mo21r0() {
        this.f50598H = false;
        m19200E0();
    }
}
