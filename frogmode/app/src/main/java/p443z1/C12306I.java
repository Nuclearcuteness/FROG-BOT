package p443z1;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;

/* renamed from: z1.I */
/* loaded from: classes.dex */
public final class C12306I extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f52004q;

    /* renamed from: r */
    public /* synthetic */ Object f52005r;

    /* renamed from: s */
    public final /* synthetic */ C12309L f52006s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12306I(C12309L c12309l, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f52006s = c12309l;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C12306I) mo4m((InterfaceC2717d) obj2, (C12320X) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C12306I c12306i = new C12306I(this.f52006s, interfaceC2717d);
        c12306i.f52005r = obj;
        return c12306i;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f52004q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C12320X c12320x = (C12320X) this.f52005r;
            this.f52004q = 1;
            if (C12309L.m19551b(this.f52006s, c12320x, this) == enumC2975a) {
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
