package p043F;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: F.x */
/* loaded from: classes3.dex */
public final class C0985x extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f3593q;

    /* renamed from: r */
    public final /* synthetic */ C0966e f3594r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0985x(C0966e c0966e, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f3594r = c0966e;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C0985x) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C0985x(this.f3594r, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002b, code lost:
    
        r6 = r6.m2047f(r6.m2050j() + 1, p407v.AbstractC11365d.m18586q(0.0f, 0.0f, 7, null), r5);
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        Object obj2;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f3593q;
        C0900B c0900b = C0900B.f3255a;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return c0900b;
        }
        AbstractC4759u.m7881Y(obj);
        this.f3593q = 1;
        float f8 = AbstractC0959O.f3477a;
        C0966e c0966e = this.f3594r;
        if (c0966e.m2050j() + 1 >= c0966e.mo2052l() || obj2 != enumC2975a) {
            obj2 = c0900b;
        }
        return obj2 == enumC2975a ? enumC2975a : c0900b;
    }
}
