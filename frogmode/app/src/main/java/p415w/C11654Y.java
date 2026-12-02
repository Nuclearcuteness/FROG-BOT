package p415w;

import p000A.C0009j;
import p000A.C0010k;
import p000A.C0013n;
import p009B0.C0293j;
import p009B0.EnumC0294k;
import p041E6.C0900B;
import p062H0.InterfaceC1405r0;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p293h7.AbstractC7635F;
import p295i0.AbstractC7737p;

/* renamed from: w.Y */
/* loaded from: classes3.dex */
public final class C11654Y extends AbstractC7737p implements InterfaceC1405r0 {

    /* renamed from: A */
    public C0009j f49371A;

    /* renamed from: z */
    public C0013n f49372z;

    /* JADX WARN: Removed duplicated region for block: B:16:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* renamed from: y0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m18884y0(C11654Y c11654y, AbstractC3097c abstractC3097c) {
        C11650U c11650u;
        int i8;
        C0009j c0009j;
        c11654y.getClass();
        if (abstractC3097c instanceof C11650U) {
            c11650u = (C11650U) abstractC3097c;
            int i9 = c11650u.f49362t;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c11650u.f49362t = i9 - Integer.MIN_VALUE;
                Object obj = c11650u.f49360r;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c11650u.f49362t;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    if (c11654y.f49371A == null) {
                        c0009j = new C0009j();
                        C0013n c0013n = c11654y.f49372z;
                        c11650u.f49358p = c11654y;
                        c11650u.f49359q = c0009j;
                        c11650u.f49362t = 1;
                        if (c0013n.m7b(c0009j, c11650u) == enumC2975a) {
                            return enumC2975a;
                        }
                    }
                    return C0900B.f3255a;
                }
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C0009j c0009j2 = c11650u.f49359q;
                C11654Y c11654y2 = c11650u.f49358p;
                AbstractC4759u.m7881Y(obj);
                c0009j = c0009j2;
                c11654y = c11654y2;
                c11654y.f49371A = c0009j;
                return C0900B.f3255a;
            }
        }
        c11650u = new C11650U(c11654y, abstractC3097c);
        Object obj2 = c11650u.f49360r;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c11650u.f49362t;
        if (i8 != 0) {
        }
        c11654y.f49371A = c0009j;
        return C0900B.f3255a;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* renamed from: z0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m18885z0(C11654Y c11654y, AbstractC3097c abstractC3097c) {
        C11651V c11651v;
        int i8;
        c11654y.getClass();
        if (abstractC3097c instanceof C11651V) {
            c11651v = (C11651V) abstractC3097c;
            int i9 = c11651v.f49366s;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c11651v.f49366s = i9 - Integer.MIN_VALUE;
                Object obj = c11651v.f49364q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c11651v.f49366s;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C0009j c0009j = c11654y.f49371A;
                    if (c0009j != null) {
                        C0010k c0010k = new C0010k(c0009j);
                        C0013n c0013n = c11654y.f49372z;
                        c11651v.f49363p = c11654y;
                        c11651v.f49366s = 1;
                        if (c0013n.m7b(c0010k, c11651v) == enumC2975a) {
                            return enumC2975a;
                        }
                    }
                    return C0900B.f3255a;
                }
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c11654y = c11651v.f49363p;
                AbstractC4759u.m7881Y(obj);
                c11654y.f49371A = null;
                return C0900B.f3255a;
            }
        }
        c11651v = new C11651V(c11654y, abstractC3097c);
        Object obj2 = c11651v.f49364q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c11651v.f49366s;
        if (i8 != 0) {
        }
        c11654y.f49371A = null;
        return C0900B.f3255a;
    }

    /* renamed from: A0 */
    public final void m18886A0() {
        C0009j c0009j = this.f49371A;
        if (c0009j != null) {
            this.f49372z.m8c(new C0010k(c0009j));
            this.f49371A = null;
        }
    }

    @Override // p062H0.InterfaceC1405r0
    /* renamed from: B */
    public final void mo629B(C0293j c0293j, EnumC0294k enumC0294k, long j8) {
        if (enumC0294k == EnumC0294k.f958n) {
            int i8 = c0293j.f956d;
            if (i8 == 4) {
                AbstractC7635F.m13243x(m13357m0(), null, null, new C11652W(this, null), 3);
            } else if (i8 == 5) {
                AbstractC7635F.m13243x(m13357m0(), null, null, new C11653X(this, null), 3);
            }
        }
    }

    @Override // p062H0.InterfaceC1405r0
    /* renamed from: S */
    public final /* synthetic */ boolean mo630S() {
        return false;
    }

    @Override // p062H0.InterfaceC1405r0
    /* renamed from: U */
    public final void mo631U() {
        mo632W();
    }

    @Override // p062H0.InterfaceC1405r0
    /* renamed from: W */
    public final void mo632W() {
        m18886A0();
    }

    @Override // p062H0.InterfaceC1405r0
    /* renamed from: g0 */
    public final /* synthetic */ void mo633g0() {
    }

    @Override // p062H0.InterfaceC1405r0
    /* renamed from: l */
    public final void mo634l() {
        mo632W();
    }

    @Override // p295i0.AbstractC7737p
    /* renamed from: r0 */
    public final void mo21r0() {
        m18886A0();
    }
}
