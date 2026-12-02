package p320k5;

import p041E6.C0900B;
import p050F6.C1119A;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p293h7.InterfaceC7631D;

/* renamed from: k5.m5 */
/* loaded from: classes3.dex */
public final class C9353m5 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f39436q;

    /* renamed from: r */
    public final /* synthetic */ EnumC9062H4 f39437r;

    /* renamed from: s */
    public final /* synthetic */ String f39438s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9353m5(EnumC9062H4 enumC9062H4, String str, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f39437r = enumC9062H4;
        this.f39438s = str;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9353m5) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9353m5(this.f39437r, this.f39438s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m15686y;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f39436q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        C9443w5 c9443w5 = C9443w5.f39873a;
        String m8448s = AbstractC5147m.m8448s(new StringBuilder("trending/"), this.f39438s, "/week");
        this.f39436q = 1;
        m15686y = C9443w5.f39873a.m15686y(this.f39437r, m8448s, C1119A.f3913m, this);
        return m15686y == enumC2975a ? enumC2975a : m15686y;
    }
}
