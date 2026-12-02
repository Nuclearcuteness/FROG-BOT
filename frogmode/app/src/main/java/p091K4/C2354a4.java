package p091K4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: K4.a4 */
/* loaded from: classes3.dex */
public final class C2354a4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f8480q;

    /* renamed from: r */
    public final /* synthetic */ C2382c4 f8481r;

    /* renamed from: s */
    public final /* synthetic */ int f8482s;

    /* renamed from: t */
    public final /* synthetic */ int f8483t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2354a4(C2382c4 c2382c4, int i8, int i9, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f8481r = c2382c4;
        this.f8482s = i8;
        this.f8483t = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2354a4) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C2354a4(this.f8481r, this.f8482s, this.f8483t, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f8480q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        C2382c4 c2382c4 = this.f8481r;
        C2340Z3 c2340z3 = new C2340Z3(c2382c4, this.f8483t, null);
        this.f8480q = 1;
        Object m4539b = C2382c4.m4539b(c2382c4, this.f8482s, c2340z3, this);
        return m4539b == enumC2975a ? enumC2975a : m4539b;
    }
}
