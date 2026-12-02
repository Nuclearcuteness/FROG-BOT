package p219Z4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.C7703r;
import p293h7.InterfaceC7631D;

/* renamed from: Z4.L */
/* loaded from: classes3.dex */
public final class C5808L extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f22935q;

    /* renamed from: r */
    public final /* synthetic */ C7703r f22936r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5808L(C7703r c7703r, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f22936r = c7703r;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5808L) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C5808L(this.f22936r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f22935q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        this.f22935q = 1;
        Object m13329C = this.f22936r.m13329C(this);
        return m13329C == enumC2975a ? enumC2975a : m13329C;
    }
}
