package p415w;

import p041E6.C0900B;
import p062H0.C1353I;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p350o0.C10333c;
import p408v0.C11424c;
import p432y.C11955I0;
import p432y.C11959K0;

/* renamed from: w.p0 */
/* loaded from: classes3.dex */
public final class C11687p0 implements InterfaceC11659b0, InterfaceC11693s0 {

    /* renamed from: m */
    public static final C11687p0 f49489m = new C11687p0();

    /* renamed from: n */
    public static final C11687p0 f49490n = new C11687p0();

    @Override // p415w.InterfaceC11659b0
    /* renamed from: a */
    public void mo7190a(C1353I c1353i) {
        c1353i.m2900a();
    }

    @Override // p415w.InterfaceC11693s0
    /* renamed from: b */
    public Object mo18898b(long j8, C11955I0 c11955i0, InterfaceC2717d interfaceC2717d) {
        C11955I0 c11955i02 = new C11955I0(c11955i0.f50511t, interfaceC2717d);
        c11955i02.f50510s = j8;
        C0900B c0900b = C0900B.f3255a;
        Object mo5p = c11955i02.mo5p(c0900b);
        return mo5p == EnumC2975a.f10724m ? mo5p : c0900b;
    }

    @Override // p415w.InterfaceC11693s0
    /* renamed from: c */
    public boolean mo18899c() {
        return false;
    }

    @Override // p415w.InterfaceC11693s0
    /* renamed from: d */
    public InterfaceC7738q mo18900d() {
        return C7735n.f31624m;
    }

    @Override // p415w.InterfaceC11693s0
    /* renamed from: e */
    public long mo18901e(long j8, int i8, C11424c c11424c) {
        c11424c.getClass();
        C11959K0 c11959k0 = (C11959K0) c11424c.f48490o;
        return new C10333c(C11959K0.m19190a(c11959k0, c11959k0.f50533h, j8, c11959k0.f50532g)).f44133a;
    }
}
