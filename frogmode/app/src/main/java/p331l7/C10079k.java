package p331l7;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p322k7.InterfaceC9519i;

/* renamed from: l7.k */
/* loaded from: classes.dex */
public final class C10079k extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f43212q;

    /* renamed from: r */
    public final /* synthetic */ C10083o f43213r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC9519i f43214s;

    /* renamed from: t */
    public final /* synthetic */ Object f43215t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10079k(C10083o c10083o, InterfaceC9519i interfaceC9519i, Object obj, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f43213r = c10083o;
        this.f43214s = interfaceC9519i;
        this.f43215t = obj;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C10079k) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C10079k(this.f43213r, this.f43214s, this.f43215t, interfaceC2717d);
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [M6.i, V6.f] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f43212q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            ?? r42 = this.f43213r.f43229q;
            this.f43212q = 1;
            if (r42.mo360e(this.f43214s, this.f43215t, this) == enumC2975a) {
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
