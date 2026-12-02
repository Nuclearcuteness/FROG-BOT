package p193W4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;

/* renamed from: W4.x1 */
/* loaded from: classes3.dex */
public final class C5416x1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f22032q;

    /* renamed from: r */
    public /* synthetic */ int f22033r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5042c f22034s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5416x1(InterfaceC5042c interfaceC5042c, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f22034s = interfaceC5042c;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5416x1) mo4m((InterfaceC2717d) obj2, Integer.valueOf(((Number) obj).intValue()))).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C5416x1 c5416x1 = new C5416x1(this.f22034s, interfaceC2717d);
        c5416x1.f22033r = ((Number) obj).intValue();
        return c5416x1;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        int i8;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i9 = this.f22032q;
        if (i9 == 0) {
            AbstractC4759u.m7881Y(obj);
            int i10 = this.f22033r;
            this.f22033r = i10;
            this.f22032q = 1;
            if (AbstractC7635F.m13231l(400L, this) == enumC2975a) {
                return enumC2975a;
            }
            i8 = i10;
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i8 = this.f22033r;
            AbstractC4759u.m7881Y(obj);
        }
        this.f22034s.mo350c(new Integer(i8));
        return C0900B.f3255a;
    }
}
