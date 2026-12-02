package p260e;

import p009B0.C0287d;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: e.n */
/* loaded from: classes.dex */
public final class C6926n extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ C6925m f27757q;

    /* renamed from: r */
    public final /* synthetic */ boolean f27758r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6926n(C6925m c6925m, boolean z8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f27757q = c6925m;
        this.f27758r = z8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C6926n c6926n = (C6926n) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c6926n.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C6926n(this.f27757q, this.f27758r, interfaceC2717d);
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [V6.a, W6.i] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C0287d c0287d;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C6925m c6925m = this.f27757q;
        boolean z8 = this.f27758r;
        if (!z8 && c6925m.f27202a && (c0287d = c6925m.f27756f) != null) {
            c0287d.m643d();
        }
        c6925m.f27202a = z8;
        ?? r3 = c6925m.f27204c;
        if (r3 != 0) {
            r3.mo15a();
        }
        return C0900B.f3255a;
    }
}
