package p432y;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p300i5.C8214r3;

/* renamed from: y.W */
/* loaded from: classes3.dex */
public final class C11981W extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f50615q;

    /* renamed from: r */
    public /* synthetic */ Object f50616r;

    /* renamed from: s */
    public final /* synthetic */ C11985Y f50617s;

    /* renamed from: t */
    public final /* synthetic */ long f50618t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11981W(C11985Y c11985y, long j8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f50617s = c11985y;
        this.f50618t = j8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C11981W) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C11981W c11981w = new C11981W(this.f50617s, this.f50618t, interfaceC2717d);
        c11981w.f50616r = obj;
        return c11981w;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f50615q;
        C0900B c0900b = C0900B.f3255a;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C8214r3 c8214r3 = this.f50617s.f50632M;
            this.f50615q = 1;
            c8214r3.getClass();
            new C8214r3(3, this, 1).mo5p(c0900b);
            if (c0900b == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        return c0900b;
    }
}
