package p443z1;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: z1.F */
/* loaded from: classes.dex */
public final class C12303F extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f51992q;

    /* renamed from: r */
    public final /* synthetic */ AbstractC3103i f51993r;

    /* renamed from: s */
    public final /* synthetic */ C12331e f51994s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C12303F(InterfaceC5044e interfaceC5044e, C12331e c12331e, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f51993r = (AbstractC3103i) interfaceC5044e;
        this.f51994s = c12331e;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C12303F) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [M6.i, V6.e] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C12303F(this.f51993r, this.f51994s, interfaceC2717d);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [M6.i, V6.e] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f51992q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        Object obj2 = this.f51994s.f52090b;
        this.f51992q = 1;
        Object mo3i = this.f51993r.mo3i(obj2, this);
        return mo3i == enumC2975a ? enumC2975a : mo3i;
    }
}
