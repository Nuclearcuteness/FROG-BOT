package p091K4;

import java.util.Map;
import java.util.Set;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p349o.AbstractC10303E;

/* renamed from: K4.n3 */
/* loaded from: classes3.dex */
public final class C2535n3 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f9138q;

    /* renamed from: r */
    public /* synthetic */ Object f9139r;

    /* renamed from: s */
    public final /* synthetic */ C2382c4 f9140s;

    /* renamed from: t */
    public final /* synthetic */ String f9141t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2535n3(C2382c4 c2382c4, String str, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f9140s = c2382c4;
        this.f9141t = str;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2535n3) mo4m((InterfaceC2717d) obj2, (String) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C2535n3 c2535n3 = new C2535n3(this.f9140s, this.f9141t, interfaceC2717d);
        c2535n3.f9139r = obj;
        return c2535n3;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f9138q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        String str = (String) this.f9139r;
        Map m16471y = AbstractC10303E.m16471y("Referer", AbstractC5147m.m8448s(new StringBuilder(), this.f9141t, "/"));
        this.f9138q = 1;
        Set set = C2382c4.f8607J;
        Object m4553F = this.f9140s.m4553F(this, str, m16471y);
        return m4553F == enumC2975a ? enumC2975a : m4553F;
    }
}
