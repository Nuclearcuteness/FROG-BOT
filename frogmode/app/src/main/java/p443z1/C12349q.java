package p443z1;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;

/* renamed from: z1.q */
/* loaded from: classes.dex */
public final class C12349q extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public /* synthetic */ Object f52144q;

    /* renamed from: r */
    public final /* synthetic */ AbstractC12334f0 f52145r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12349q(AbstractC12334f0 abstractC12334f0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f52145r = abstractC12334f0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C12349q) mo4m((InterfaceC2717d) obj2, (AbstractC12334f0) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C12349q c12349q = new C12349q(this.f52145r, interfaceC2717d);
        c12349q.f52144q = obj;
        return c12349q;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        AbstractC12334f0 abstractC12334f0 = (AbstractC12334f0) this.f52144q;
        return Boolean.valueOf((abstractC12334f0 instanceof C12331e) && abstractC12334f0.f52098a <= this.f52145r.f52098a);
    }
}
