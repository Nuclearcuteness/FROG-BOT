package p329l5;

import java.util.List;
import p041E6.C0900B;
import p050F6.AbstractC1148q;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p129P.AbstractC3487a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.AbstractC7635F;

/* renamed from: l5.s5 */
/* loaded from: classes3.dex */
public final class C9993s5 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f42816q;

    /* renamed from: r */
    public /* synthetic */ int f42817r;

    /* renamed from: s */
    public final /* synthetic */ List f42818s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f42819t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9993s5(List list, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f42818s = list;
        this.f42819t = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9993s5) mo4m((InterfaceC2717d) obj2, Integer.valueOf(((Number) obj).intValue()))).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C9993s5 c9993s5 = new C9993s5(this.f42818s, this.f42819t, interfaceC2717d);
        c9993s5.f42817r = ((Number) obj).intValue();
        return c9993s5;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        int i8;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i9 = this.f42816q;
        if (i9 == 0) {
            AbstractC4759u.m7881Y(obj);
            int i10 = this.f42817r;
            this.f42817r = i10;
            this.f42816q = 1;
            if (AbstractC7635F.m13231l(250L, this) == enumC2975a) {
                return enumC2975a;
            }
            i8 = i10;
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i8 = this.f42817r;
            AbstractC4759u.m7881Y(obj);
        }
        ((InterfaceC5042c) this.f42819t.getValue()).mo350c(new Integer(AbstractC3487a.m6301E(i8, 0, AbstractC1148q.m2344g0(this.f42818s))));
        return C0900B.f3255a;
    }
}
