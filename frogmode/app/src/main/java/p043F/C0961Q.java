package p043F;

import p008B.C0208P;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p432y.C11949F0;
import p432y.InterfaceC11990a0;
import p441z.C12286i;

/* renamed from: F.Q */
/* loaded from: classes.dex */
public final class C0961Q implements InterfaceC11990a0 {

    /* renamed from: a */
    public final C12286i f3483a;

    /* renamed from: b */
    public final C0966e f3484b;

    public C0961Q(C12286i c12286i, C0966e c0966e) {
        this.f3483a = c12286i;
        this.f3484b = c0966e;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // p432y.InterfaceC11990a0
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo2061a(C11949F0 c11949f0, float f8, InterfaceC2717d interfaceC2717d) {
        C0960P c0960p;
        int i8;
        if (interfaceC2717d instanceof C0960P) {
            c0960p = (C0960P) interfaceC2717d;
            int i9 = c0960p.f3482r;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c0960p.f3482r = i9 - Integer.MIN_VALUE;
                Object obj = c0960p.f3480p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c0960p.f3482r;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C0208P c0208p = new C0208P(this, 4, c11949f0);
                    c0960p.f3482r = 1;
                    obj = this.f3483a.m19500d(c11949f0, f8, c0208p, c0960p);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                return new Float(((Number) obj).floatValue());
            }
        }
        c0960p = new C0960P(this, (AbstractC3097c) interfaceC2717d);
        Object obj2 = c0960p.f3480p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c0960p.f3482r;
        if (i8 != 0) {
        }
        return new Float(((Number) obj2).floatValue());
    }
}
