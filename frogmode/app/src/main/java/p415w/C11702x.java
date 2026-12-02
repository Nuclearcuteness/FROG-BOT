package p415w;

import p000A.C0013n;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5045f;
import p293h7.AbstractC7635F;
import p350o0.C10333c;
import p432y.C12008g0;

/* renamed from: w.x */
/* loaded from: classes3.dex */
public final class C11702x extends AbstractC3103i implements InterfaceC5045f {

    /* renamed from: q */
    public final /* synthetic */ int f49533q;

    /* renamed from: r */
    public int f49534r;

    /* renamed from: s */
    public /* synthetic */ C12008g0 f49535s;

    /* renamed from: t */
    public /* synthetic */ long f49536t;

    /* renamed from: u */
    public final /* synthetic */ AbstractC11676k f49537u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C11702x(AbstractC11676k abstractC11676k, InterfaceC2717d interfaceC2717d, int i8) {
        super(3, interfaceC2717d);
        this.f49533q = i8;
        this.f49537u = abstractC11676k;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        C12008g0 c12008g0 = (C12008g0) obj;
        C10333c c10333c = (C10333c) obj2;
        switch (this.f49533q) {
            case 0:
                long j8 = c10333c.f44133a;
                C11702x c11702x = new C11702x((C11704y) this.f49537u, (InterfaceC2717d) obj3, 0);
                c11702x.f49535s = c12008g0;
                c11702x.f49536t = j8;
                return c11702x.mo5p(C0900B.f3255a);
            default:
                long j9 = c10333c.f44133a;
                C11702x c11702x2 = new C11702x((C11630C) this.f49537u, (InterfaceC2717d) obj3, 1);
                c11702x2.f49535s = c12008g0;
                c11702x2.f49536t = j9;
                return c11702x2.mo5p(C0900B.f3255a);
        }
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object obj2;
        Object obj3;
        switch (this.f49533q) {
            case 0:
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                int i8 = this.f49534r;
                C0900B c0900b = C0900B.f3255a;
                if (i8 == 0) {
                    AbstractC4759u.m7881Y(obj);
                    C12008g0 c12008g0 = this.f49535s;
                    long j8 = this.f49536t;
                    C11704y c11704y = (C11704y) this.f49537u;
                    if (c11704y.f49430F) {
                        this.f49534r = 1;
                        C0013n c0013n = c11704y.f49426B;
                        if (c0013n == null || (obj2 = AbstractC7635F.m13230k(new C11664e(c12008g0, j8, c0013n, c11704y, null), this)) != enumC2975a) {
                            obj2 = c0900b;
                        }
                        if (obj2 == enumC2975a) {
                            return enumC2975a;
                        }
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                return c0900b;
            default:
                EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
                int i9 = this.f49534r;
                C0900B c0900b2 = C0900B.f3255a;
                if (i9 == 0) {
                    AbstractC4759u.m7881Y(obj);
                    C12008g0 c12008g02 = this.f49535s;
                    long j9 = this.f49536t;
                    C11630C c11630c = (C11630C) this.f49537u;
                    if (c11630c.f49430F) {
                        this.f49534r = 1;
                        C0013n c0013n2 = c11630c.f49426B;
                        if (c0013n2 == null || (obj3 = AbstractC7635F.m13230k(new C11664e(c12008g02, j9, c0013n2, c11630c, null), this)) != enumC2975a2) {
                            obj3 = c0900b2;
                        }
                        if (obj3 == enumC2975a2) {
                            return enumC2975a2;
                        }
                    }
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                return c0900b2;
        }
    }
}
