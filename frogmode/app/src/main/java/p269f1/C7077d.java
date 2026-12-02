package p269f1;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: f1.d */
/* loaded from: classes3.dex */
public final class C7077d extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f28447q;

    /* renamed from: r */
    public final /* synthetic */ AbstractC7080g f28448r;

    /* renamed from: s */
    public final /* synthetic */ long f28449s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7077d(AbstractC7080g abstractC7080g, long j8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f28448r = abstractC7080g;
        this.f28449s = j8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7077d) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C7077d(this.f28448r, this.f28449s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f28447q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            AbstractC7080g abstractC7080g = this.f28448r;
            this.f28447q = 1;
            if (abstractC7080g.f28464m.m17b(this.f28449s, this) == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        return C0900B.f3255a;
    }
}
