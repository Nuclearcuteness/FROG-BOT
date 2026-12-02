package p320k5;

import p041E6.C0900B;
import p091K4.C2619t3;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: k5.t1 */
/* loaded from: classes3.dex */
public final class C9412t1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f39746q;

    /* renamed from: r */
    public final /* synthetic */ C9132P2 f39747r;

    /* renamed from: s */
    public final /* synthetic */ String f39748s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9412t1(C9132P2 c9132p2, String str, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f39747r = c9132p2;
        this.f39748s = str;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9412t1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9412t1(this.f39747r, this.f39748s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f39746q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        C9466z1 c9466z1 = C9466z1.f39967a;
        C2619t3 c2619t3 = new C2619t3(this.f39747r, this.f39748s, (InterfaceC2717d) null, 5);
        this.f39746q = 1;
        Object m15704b = C9466z1.m15704b(c2619t3, this);
        return m15704b == enumC2975a ? enumC2975a : m15704b;
    }
}
