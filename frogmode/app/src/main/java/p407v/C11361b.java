package p407v;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;

/* renamed from: v.b */
/* loaded from: classes.dex */
public final class C11361b extends AbstractC3103i implements InterfaceC5042c {

    /* renamed from: q */
    public final /* synthetic */ C11363c f48198q;

    /* renamed from: r */
    public final /* synthetic */ Object f48199r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11361b(C11363c c11363c, Object obj, InterfaceC2717d interfaceC2717d) {
        super(1, interfaceC2717d);
        this.f48198q = c11363c;
        this.f48199r = obj;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C11361b c11361b = new C11361b(this.f48198q, this.f48199r, (InterfaceC2717d) obj);
        C0900B c0900b = C0900B.f3255a;
        c11361b.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C11363c c11363c = this.f48198q;
        C11363c.m18565b(c11363c);
        Object m18564a = C11363c.m18564a(c11363c, this.f48199r);
        c11363c.f48220c.f48299n.setValue(m18564a);
        c11363c.f48222e.setValue(m18564a);
        return C0900B.f3255a;
    }
}
