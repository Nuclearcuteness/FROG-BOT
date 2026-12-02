package p443z1;

import java.util.List;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p316k1.AbstractC8970b;

/* renamed from: z1.f */
/* loaded from: classes.dex */
public final class C12333f extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f52095q;

    /* renamed from: r */
    public /* synthetic */ Object f52096r;

    /* renamed from: s */
    public final /* synthetic */ List f52097s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12333f(List list, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f52097s = list;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C12333f) mo4m((InterfaceC2717d) obj2, (C12344l) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C12333f c12333f = new C12333f(this.f52097s, interfaceC2717d);
        c12333f.f52096r = obj;
        return c12333f;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f52095q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C12344l c12344l = (C12344l) this.f52096r;
            this.f52095q = 1;
            if (AbstractC8970b.m15018c(this.f52097s, c12344l, this) == enumC2975a) {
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
