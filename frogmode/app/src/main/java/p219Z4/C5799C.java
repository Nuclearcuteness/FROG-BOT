package p219Z4;

import android.content.Context;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: Z4.C */
/* loaded from: classes3.dex */
public final class C5799C extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ C5816U f22922q;

    /* renamed from: r */
    public final /* synthetic */ Context f22923r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5799C(C5816U c5816u, Context context, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f22922q = c5816u;
        this.f22923r = context;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C5799C c5799c = (C5799C) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c5799c.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C5799C(this.f22922q, this.f22923r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        this.f22922q.m9619i(this.f22923r);
        return C0900B.f3255a;
    }
}
