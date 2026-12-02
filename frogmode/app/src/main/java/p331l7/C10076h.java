package p331l7;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p322k7.InterfaceC9519i;

/* renamed from: l7.h */
/* loaded from: classes3.dex */
public final class C10076h extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f43208q;

    /* renamed from: r */
    public /* synthetic */ Object f43209r;

    /* renamed from: s */
    public final /* synthetic */ AbstractC10077i f43210s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10076h(AbstractC10077i abstractC10077i, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f43210s = abstractC10077i;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C10076h) mo4m((InterfaceC2717d) obj2, (InterfaceC9519i) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C10076h c10076h = new C10076h(this.f43210s, interfaceC2717d);
        c10076h.f43209r = obj;
        return c10076h;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f43208q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC9519i interfaceC9519i = (InterfaceC9519i) this.f43209r;
            this.f43208q = 1;
            if (this.f43210s.mo16027h(interfaceC9519i, this) == enumC2975a) {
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
