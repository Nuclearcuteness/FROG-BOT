package p257d5;

import java.util.List;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: d5.x */
/* loaded from: classes3.dex */
public final class C6886x extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ boolean f27660q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5042c f27661r;

    /* renamed from: s */
    public final /* synthetic */ List f27662s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6886x(boolean z8, InterfaceC5042c interfaceC5042c, List list, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f27660q = z8;
        this.f27661r = interfaceC5042c;
        this.f27662s = list;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C6886x c6886x = (C6886x) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c6886x.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C6886x(this.f27660q, this.f27661r, this.f27662s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        if (this.f27660q) {
            this.f27661r.mo350c(this.f27662s);
        }
        return C0900B.f3255a;
    }
}
