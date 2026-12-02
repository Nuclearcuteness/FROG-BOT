package p320k5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5046g;

/* renamed from: k5.Y7 */
/* loaded from: classes3.dex */
public final class C9217Y7 extends AbstractC3103i implements InterfaceC5046g {

    /* renamed from: q */
    public int f38846q;

    /* renamed from: r */
    public /* synthetic */ String f38847r;

    /* renamed from: s */
    public /* synthetic */ String f38848s;

    /* renamed from: t */
    public /* synthetic */ int f38849t;

    /* renamed from: u */
    public final /* synthetic */ EnumC9062H4 f38850u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9217Y7(EnumC9062H4 enumC9062H4, InterfaceC2717d interfaceC2717d) {
        super(4, interfaceC2717d);
        this.f38850u = enumC9062H4;
    }

    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    public final Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
        int intValue = ((Number) obj3).intValue();
        C9217Y7 c9217y7 = new C9217Y7(this.f38850u, (InterfaceC2717d) obj4);
        c9217y7.f38847r = (String) obj;
        c9217y7.f38848s = (String) obj2;
        c9217y7.f38849t = intValue;
        return c9217y7.mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f38846q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        String str = this.f38847r;
        String str2 = this.f38848s;
        int i9 = this.f38849t;
        C9466z1 c9466z1 = C9466z1.f39967a;
        this.f38847r = null;
        this.f38846q = 1;
        Object m15714g = c9466z1.m15714g(this.f38850u, str, str2, i9, this);
        return m15714g == enumC2975a ? enumC2975a : m15714g;
    }
}
