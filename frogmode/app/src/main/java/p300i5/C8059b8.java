package p300i5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;

/* renamed from: i5.b8 */
/* loaded from: classes3.dex */
public final class C8059b8 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f33956q;

    /* renamed from: r */
    public final /* synthetic */ C7893J8 f33957r;

    /* renamed from: s */
    public final /* synthetic */ int f33958s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8059b8(int i8, InterfaceC2717d interfaceC2717d, C7893J8 c7893j8) {
        super(2, interfaceC2717d);
        this.f33957r = c7893j8;
        this.f33958s = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8059b8) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C8059b8(this.f33958s, interfaceC2717d, this.f33957r);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f33956q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        C8049a8 c8049a8 = new C8049a8(this.f33958s, null, this.f33957r);
        this.f33956q = 1;
        Object m13230k = AbstractC7635F.m13230k(c8049a8, this);
        return m13230k == enumC2975a ? enumC2975a : m13230k;
    }
}
