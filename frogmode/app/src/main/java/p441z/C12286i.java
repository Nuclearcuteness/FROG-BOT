package p441z;

import androidx.compose.foundation.gestures.AbstractC6072a;
import p003A2.C0064d0;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;
import p395t2.AbstractC10980c;
import p407v.AbstractC11330D0;
import p407v.AbstractC11365d;
import p407v.C11328C0;
import p407v.C11368e0;
import p407v.C11385n;
import p407v.C11405x;
import p419w3.C11728C;
import p432y.C11949F0;
import p432y.C11951G0;
import p432y.C12029n0;
import p432y.InterfaceC11990a0;

/* renamed from: z.i */
/* loaded from: classes.dex */
public final class C12286i implements InterfaceC11990a0 {

    /* renamed from: a */
    public final InterfaceC12291n f51897a;

    /* renamed from: b */
    public final C11405x f51898b;

    /* renamed from: c */
    public final C11368e0 f51899c;

    /* renamed from: d */
    public final C12029n0 f51900d = AbstractC6072a.f24369b;

    public C12286i(InterfaceC12291n interfaceC12291n, C11405x c11405x, C11368e0 c11368e0) {
        this.f51897a = interfaceC12291n;
        this.f51898b = c11405x;
        this.f51899c = c11368e0;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m19498b(C12286i c12286i, C11949F0 c11949f0, float f8, float f9, C12282e c12282e, AbstractC3097c abstractC3097c) {
        C12285h c12285h;
        int i8;
        C11728C c11728c;
        c12286i.getClass();
        if (abstractC3097c instanceof C12285h) {
            c12285h = (C12285h) abstractC3097c;
            int i9 = c12285h.f51896r;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c12285h.f51896r = i9 - Integer.MIN_VALUE;
                C12285h c12285h2 = c12285h;
                Object obj = c12285h2.f51894p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c12285h2.f51896r;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    if (Math.abs(f8) == 0.0f || Math.abs(f9) == 0.0f) {
                        return AbstractC11365d.m18571b(f8, f9, 28);
                    }
                    c12285h2.f51896r = 1;
                    C11328C0 c11328c0 = AbstractC11330D0.f48070a;
                    C11405x c11405x = c12286i.f51898b;
                    if (Math.abs(((C11385n) new C0064d0(c11405x.f48422a).m224t(new C11385n(0.0f), new C11385n(f9))).f48313a) >= Math.abs(f8)) {
                        c11728c = new C11728C(5, c11405x);
                    } else {
                        c11728c = new C11728C(6, c12286i.f51899c);
                    }
                    obj = c11728c.m18938a(c11949f0, new Float(f8), new Float(f9), c12282e, c12285h2);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                return ((C12278a) obj).m19495c();
            }
        }
        c12285h = new C12285h(c12286i, abstractC3097c);
        C12285h c12285h22 = c12285h;
        Object obj2 = c12285h22.f51894p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c12285h22.f51896r;
        if (i8 != 0) {
        }
        return ((C12278a) obj2).m19495c();
    }

    @Override // p432y.InterfaceC11990a0
    /* renamed from: a */
    public final /* synthetic */ Object mo2061a(C11949F0 c11949f0, float f8, InterfaceC2717d interfaceC2717d) {
        return AbstractC10980c.m17922c(this, c11949f0, f8, (C11951G0) interfaceC2717d);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19499c(C11949F0 c11949f0, float f8, InterfaceC5042c interfaceC5042c, AbstractC3097c abstractC3097c) {
        C12281d c12281d;
        int i8;
        InterfaceC5042c interfaceC5042c2;
        if (abstractC3097c instanceof C12281d) {
            c12281d = (C12281d) abstractC3097c;
            int i9 = c12281d.f51881s;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c12281d.f51881s = i9 - Integer.MIN_VALUE;
                Object obj = c12281d.f51879q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c12281d.f51881s;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C12029n0 c12029n0 = this.f51900d;
                    C12283f c12283f = new C12283f(this, f8, interfaceC5042c, c11949f0, null);
                    c12281d.f51878p = interfaceC5042c;
                    c12281d.f51881s = 1;
                    obj = AbstractC7635F.m13216H(c12029n0, c12283f, c12281d);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                    interfaceC5042c2 = interfaceC5042c;
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC5042c2 = c12281d.f51878p;
                    AbstractC4759u.m7881Y(obj);
                }
                C12278a c12278a = (C12278a) obj;
                interfaceC5042c2.mo350c(new Float(0.0f));
                return c12278a;
            }
        }
        c12281d = new C12281d(this, abstractC3097c);
        Object obj2 = c12281d.f51879q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c12281d.f51881s;
        if (i8 != 0) {
        }
        C12278a c12278a2 = (C12278a) obj2;
        interfaceC5042c2.mo350c(new Float(0.0f));
        return c12278a2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19500d(C11949F0 c11949f0, float f8, InterfaceC5042c interfaceC5042c, AbstractC3097c abstractC3097c) {
        C12284g c12284g;
        int i8;
        if (abstractC3097c instanceof C12284g) {
            c12284g = (C12284g) abstractC3097c;
            int i9 = c12284g.f51893r;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c12284g.f51893r = i9 - Integer.MIN_VALUE;
                Object obj = c12284g.f51891p;
                Object obj2 = EnumC2975a.f10724m;
                i8 = c12284g.f51893r;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    c12284g.f51893r = 1;
                    obj = m19499c(c11949f0, f8, interfaceC5042c, c12284g);
                    if (obj == obj2) {
                        return obj2;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                C12278a c12278a = (C12278a) obj;
                return new Float(((Number) c12278a.m19493a()).floatValue() != 0.0f ? ((Number) c12278a.m19494b().m18605a()).floatValue() : 0.0f);
            }
        }
        c12284g = new C12284g(this, abstractC3097c);
        Object obj3 = c12284g.f51891p;
        Object obj22 = EnumC2975a.f10724m;
        i8 = c12284g.f51893r;
        if (i8 != 0) {
        }
        C12278a c12278a2 = (C12278a) obj3;
        return new Float(((Number) c12278a2.m19493a()).floatValue() != 0.0f ? ((Number) c12278a2.m19494b().m18605a()).floatValue() : 0.0f);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C12286i)) {
            return false;
        }
        C12286i c12286i = (C12286i) obj;
        return c12286i.f51899c.equals(this.f51899c) && AbstractC5444k.m9023c(c12286i.f51898b, this.f51898b) && AbstractC5444k.m9023c(c12286i.f51897a, this.f51897a);
    }

    public final int hashCode() {
        return this.f51897a.hashCode() + ((this.f51898b.hashCode() + (this.f51899c.hashCode() * 31)) * 31);
    }
}
