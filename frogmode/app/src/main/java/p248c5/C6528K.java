package p248c5;

import java.io.Serializable;
import p041E6.C0900B;
import p074I4.C1777o;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p293h7.AbstractC7635F;
import p320k5.C9021D;
import p320k5.C9278f0;
import p320k5.C9466z1;

/* renamed from: c5.K */
/* loaded from: classes3.dex */
public final class C6528K extends AbstractC3103i implements InterfaceC5042c {

    /* renamed from: q */
    public final /* synthetic */ int f26367q;

    /* renamed from: r */
    public int f26368r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6528K() {
        super(1, null);
        this.f26367q = 11;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        InterfaceC2717d interfaceC2717d = (InterfaceC2717d) obj;
        switch (this.f26367q) {
            case 0:
                return new C6528K(1, interfaceC2717d, 0).mo5p(C0900B.f3255a);
            case 1:
                return new C6528K(1, interfaceC2717d, 1).mo5p(C0900B.f3255a);
            case 2:
                return new C6528K(1, interfaceC2717d, 2).mo5p(C0900B.f3255a);
            case 3:
                return new C6528K(1, interfaceC2717d, 3).mo5p(C0900B.f3255a);
            case 4:
                return new C6528K(1, interfaceC2717d, 4).mo5p(C0900B.f3255a);
            case 5:
                return new C6528K(1, interfaceC2717d, 5).mo5p(C0900B.f3255a);
            case 6:
                return new C6528K(1, interfaceC2717d, 6).mo5p(C0900B.f3255a);
            case 7:
                return new C6528K(1, interfaceC2717d, 7).mo5p(C0900B.f3255a);
            case 8:
                return new C6528K(1, interfaceC2717d, 8).mo5p(C0900B.f3255a);
            case 9:
                return new C6528K(1, interfaceC2717d, 9).mo5p(C0900B.f3255a);
            case 10:
                return new C6528K(1, interfaceC2717d, 10).mo5p(C0900B.f3255a);
            default:
                C6528K c6528k = new C6528K(1, interfaceC2717d, 11);
                C0900B c0900b = C0900B.f3255a;
                c6528k.mo5p(c0900b);
                return c0900b;
        }
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        switch (this.f26367q) {
            case 0:
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                int i8 = this.f26368r;
                if (i8 != 0) {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return obj;
                }
                AbstractC4759u.m7881Y(obj);
                C1777o c1777o = C1777o.f6339a;
                this.f26368r = 1;
                Object m3853f = c1777o.m3853f(12, this);
                return m3853f == enumC2975a ? enumC2975a : m3853f;
            case 1:
                EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
                int i9 = this.f26368r;
                if (i9 != 0) {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return obj;
                }
                AbstractC4759u.m7881Y(obj);
                C9278f0 c9278f0 = C9278f0.f39110a;
                this.f26368r = 1;
                Serializable m15441g = C9278f0.f39110a.m15441g(1, this, "", null);
                return m15441g == enumC2975a2 ? enumC2975a2 : m15441g;
            case 2:
                EnumC2975a enumC2975a3 = EnumC2975a.f10724m;
                int i10 = this.f26368r;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return obj;
                }
                AbstractC4759u.m7881Y(obj);
                C9278f0 c9278f02 = C9278f0.f39110a;
                this.f26368r = 1;
                Object m13230k = AbstractC7635F.m13230k(new C9021D(2, null), this);
                return m13230k == enumC2975a3 ? enumC2975a3 : m13230k;
            case 3:
                EnumC2975a enumC2975a4 = EnumC2975a.f10724m;
                int i11 = this.f26368r;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return obj;
                }
                AbstractC4759u.m7881Y(obj);
                C9278f0 c9278f03 = C9278f0.f39110a;
                this.f26368r = 1;
                Object m15437z = C9278f0.m15437z("", null, this, 6);
                return m15437z == enumC2975a4 ? enumC2975a4 : m15437z;
            case 4:
                EnumC2975a enumC2975a5 = EnumC2975a.f10724m;
                int i12 = this.f26368r;
                if (i12 != 0) {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return obj;
                }
                AbstractC4759u.m7881Y(obj);
                C9278f0 c9278f04 = C9278f0.f39110a;
                this.f26368r = 1;
                Serializable m15415I = C9278f0.m15415I(0, 4, this);
                return m15415I == enumC2975a5 ? enumC2975a5 : m15415I;
            case 5:
                EnumC2975a enumC2975a6 = EnumC2975a.f10724m;
                int i13 = this.f26368r;
                if (i13 != 0) {
                    if (i13 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return obj;
                }
                AbstractC4759u.m7881Y(obj);
                C9278f0 c9278f05 = C9278f0.f39110a;
                this.f26368r = 1;
                Serializable m15441g2 = C9278f0.f39110a.m15441g(1, this, "", null);
                return m15441g2 == enumC2975a6 ? enumC2975a6 : m15441g2;
            case 6:
                EnumC2975a enumC2975a7 = EnumC2975a.f10724m;
                int i14 = this.f26368r;
                if (i14 != 0) {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return obj;
                }
                AbstractC4759u.m7881Y(obj);
                C9278f0 c9278f06 = C9278f0.f39110a;
                this.f26368r = 1;
                Serializable m15442l = C9278f0.f39110a.m15442l(1, this, "", "New", "/");
                return m15442l == enumC2975a7 ? enumC2975a7 : m15442l;
            case 7:
                EnumC2975a enumC2975a8 = EnumC2975a.f10724m;
                int i15 = this.f26368r;
                if (i15 != 0) {
                    if (i15 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return obj;
                }
                AbstractC4759u.m7881Y(obj);
                C9278f0 c9278f07 = C9278f0.f39110a;
                this.f26368r = 1;
                Object m15437z2 = C9278f0.m15437z("", null, this, 2);
                return m15437z2 == enumC2975a8 ? enumC2975a8 : m15437z2;
            case 8:
                EnumC2975a enumC2975a9 = EnumC2975a.f10724m;
                int i16 = this.f26368r;
                if (i16 != 0) {
                    if (i16 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return obj;
                }
                AbstractC4759u.m7881Y(obj);
                C9278f0 c9278f08 = C9278f0.f39110a;
                this.f26368r = 1;
                Serializable m15415I2 = C9278f0.m15415I(0, 4, this);
                return m15415I2 == enumC2975a9 ? enumC2975a9 : m15415I2;
            case 9:
                EnumC2975a enumC2975a10 = EnumC2975a.f10724m;
                int i17 = this.f26368r;
                if (i17 != 0) {
                    if (i17 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return obj;
                }
                AbstractC4759u.m7881Y(obj);
                C9466z1 c9466z1 = C9466z1.f39967a;
                this.f26368r = 1;
                Object m15703a = C9466z1.m15703a("crime-and-mystery-fiction", this);
                return m15703a == enumC2975a10 ? enumC2975a10 : m15703a;
            case 10:
                EnumC2975a enumC2975a11 = EnumC2975a.f10724m;
                int i18 = this.f26368r;
                if (i18 != 0) {
                    if (i18 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return obj;
                }
                AbstractC4759u.m7881Y(obj);
                C9466z1 c9466z12 = C9466z1.f39967a;
                this.f26368r = 1;
                Object m15703a2 = C9466z1.m15703a("science-fiction", this);
                return m15703a2 == enumC2975a11 ? enumC2975a11 : m15703a2;
            default:
                EnumC2975a enumC2975a12 = EnumC2975a.f10724m;
                int i19 = this.f26368r;
                if (i19 == 0) {
                    AbstractC4759u.m7881Y(obj);
                    this.f26368r = 1;
                    throw null;
                }
                if (i19 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                return C0900B.f3255a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6528K(int i8, InterfaceC2717d interfaceC2717d, int i9) {
        super(i8, interfaceC2717d);
        this.f26367q = i9;
    }
}
