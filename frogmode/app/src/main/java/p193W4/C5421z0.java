package p193W4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;

/* renamed from: W4.z0 */
/* loaded from: classes3.dex */
public final class C5421z0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f22053q;

    /* renamed from: r */
    public final /* synthetic */ C5379n2 f22054r;

    /* renamed from: s */
    public final /* synthetic */ AbstractC3103i f22055s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C5421z0(C5379n2 c5379n2, InterfaceC5044e interfaceC5044e, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f22054r = c5379n2;
        this.f22055s = (AbstractC3103i) interfaceC5044e;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5421z0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [M6.i, V6.e] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C5421z0(this.f22054r, this.f22055s, interfaceC2717d);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [M6.i, V6.e] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f22053q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        C5364k c5364k = C5364k.f21771a;
        this.f22053q = 1;
        Object m13230k = AbstractC7635F.m13230k(new C5352h(this.f22054r, this.f22055s, null), this);
        return m13230k == enumC2975a ? enumC2975a : m13230k;
    }
}
