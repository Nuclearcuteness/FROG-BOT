package p091K4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p293h7.InterfaceC7641I;

/* renamed from: K4.Z9 */
/* loaded from: classes3.dex */
public final class C2346Z9 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f8448q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC7641I f8449r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2346Z9(InterfaceC7641I interfaceC7641I, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f8449r = interfaceC7641I;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2346Z9) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C2346Z9(this.f8449r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f8448q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        this.f8448q = 1;
        Object mo13253A = this.f8449r.mo13253A(this);
        return mo13253A == enumC2975a ? enumC2975a : mo13253A;
    }
}
