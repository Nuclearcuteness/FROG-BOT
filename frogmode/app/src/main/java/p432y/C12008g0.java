package p432y;

import p041E6.C0900B;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p244c1.InterfaceC6447b;
import p375q7.C10725c;

/* renamed from: y.g0 */
/* loaded from: classes3.dex */
public final class C12008g0 implements InterfaceC6447b {

    /* renamed from: m */
    public final /* synthetic */ InterfaceC6447b f50682m;

    /* renamed from: n */
    public boolean f50683n;

    /* renamed from: o */
    public boolean f50684o;

    /* renamed from: p */
    public final C10725c f50685p = new C10725c();

    public C12008g0(InterfaceC6447b interfaceC6447b) {
        this.f50682m = interfaceC6447b;
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: F */
    public final int mo609F(long j8) {
        return this.f50682m.mo609F(j8);
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: H */
    public final float mo610H(long j8) {
        return this.f50682m.mo610H(j8);
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: N */
    public final int mo611N(float f8) {
        return this.f50682m.mo611N(f8);
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: T */
    public final long mo612T(long j8) {
        return this.f50682m.mo612T(j8);
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: V */
    public final float mo613V(long j8) {
        return this.f50682m.mo613V(j8);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19203a(AbstractC3097c abstractC3097c) {
        C12002e0 c12002e0;
        int i8;
        C12008g0 c12008g0;
        if (abstractC3097c instanceof C12002e0) {
            c12002e0 = (C12002e0) abstractC3097c;
            int i9 = c12002e0.f50666s;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c12002e0.f50666s = i9 - Integer.MIN_VALUE;
                Object obj = c12002e0.f50664q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c12002e0.f50666s;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    c12002e0.f50663p = this;
                    c12002e0.f50666s = 1;
                    if (this.f50685p.m17199d(c12002e0) == enumC2975a) {
                        return enumC2975a;
                    }
                    c12008g0 = this;
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c12008g0 = c12002e0.f50663p;
                    AbstractC4759u.m7881Y(obj);
                }
                c12008g0.f50683n = false;
                c12008g0.f50684o = false;
                return C0900B.f3255a;
            }
        }
        c12002e0 = new C12002e0(this, abstractC3097c);
        Object obj2 = c12002e0.f50664q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c12002e0.f50666s;
        if (i8 != 0) {
        }
        c12008g0.f50683n = false;
        c12008g0.f50684o = false;
        return C0900B.f3255a;
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: b */
    public final float mo615b() {
        return this.f50682m.mo615b();
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: c0 */
    public final long mo616c0(float f8) {
        return this.f50682m.mo616c0(f8);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19204d(AbstractC3097c abstractC3097c) {
        C12005f0 c12005f0;
        int i8;
        C12008g0 c12008g0;
        if (abstractC3097c instanceof C12005f0) {
            c12005f0 = (C12005f0) abstractC3097c;
            int i9 = c12005f0.f50672s;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c12005f0.f50672s = i9 - Integer.MIN_VALUE;
                Object obj = c12005f0.f50670q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c12005f0.f50672s;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    if (this.f50683n || this.f50684o) {
                        c12008g0 = this;
                        return Boolean.valueOf(c12008g0.f50683n);
                    }
                    c12005f0.f50669p = this;
                    c12005f0.f50672s = 1;
                    if (this.f50685p.m17199d(c12005f0) == enumC2975a) {
                        return enumC2975a;
                    }
                    c12008g0 = this;
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c12008g0 = c12005f0.f50669p;
                    AbstractC4759u.m7881Y(obj);
                }
                c12008g0.f50685p.m17201f(null);
                return Boolean.valueOf(c12008g0.f50683n);
            }
        }
        c12005f0 = new C12005f0(this, abstractC3097c);
        Object obj2 = c12005f0.f50670q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c12005f0.f50672s;
        if (i8 != 0) {
        }
        c12008g0.f50685p.m17201f(null);
        return Boolean.valueOf(c12008g0.f50683n);
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: i0 */
    public final float mo622i0(int i8) {
        return this.f50682m.mo622i0(i8);
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: k0 */
    public final float mo624k0(float f8) {
        return this.f50682m.mo624k0(f8);
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: p */
    public final float mo625p() {
        return this.f50682m.mo625p();
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: v */
    public final long mo626v(long j8) {
        return this.f50682m.mo626v(j8);
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: y */
    public final float mo627y(float f8) {
        return this.f50682m.mo627y(f8);
    }
}
