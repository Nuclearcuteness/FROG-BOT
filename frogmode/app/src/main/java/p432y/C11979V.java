package p432y;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p162T.C4308U2;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p329l5.C9631E6;

/* renamed from: y.V */
/* loaded from: classes3.dex */
public final class C11979V extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f50609q;

    /* renamed from: r */
    public /* synthetic */ Object f50610r;

    /* renamed from: s */
    public final /* synthetic */ C11970Q f50611s;

    /* renamed from: t */
    public final /* synthetic */ C11985Y f50612t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11979V(C11970Q c11970q, C11985Y c11985y, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f50611s = c11970q;
        this.f50612t = c11985y;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C11979V) mo4m((InterfaceC2717d) obj2, (C4308U2) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C11979V c11979v = new C11979V(this.f50611s, this.f50612t, interfaceC2717d);
        c11979v.f50610r = obj;
        return c11979v;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f50609q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C9631E6 c9631e6 = new C9631E6((C4308U2) this.f50610r, 25, this.f50612t);
            this.f50609q = 1;
            if (this.f50611s.mo3i(c9631e6, this) == enumC2975a) {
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
